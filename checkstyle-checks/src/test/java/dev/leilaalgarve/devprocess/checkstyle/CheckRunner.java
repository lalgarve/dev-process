package dev.leilaalgarve.devprocess.checkstyle;

import com.puppycrawl.tools.checkstyle.Checker;
import com.puppycrawl.tools.checkstyle.DefaultConfiguration;
import com.puppycrawl.tools.checkstyle.api.AuditEvent;
import com.puppycrawl.tools.checkstyle.api.AuditListener;
import com.puppycrawl.tools.checkstyle.api.CheckstyleException;
import java.io.File;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/** Runs the real Checkstyle {@link Checker} with only {@link GivenWhenThenCheck} on one input file. */
final class CheckRunner {

    record Violation(int line, String key, String message) {
    }

    private CheckRunner() {
    }

    static List<Violation> check(String inputFile) throws CheckstyleException, URISyntaxException {
        Locale.setDefault(Locale.ENGLISH);
        DefaultConfiguration treeWalker = new DefaultConfiguration("TreeWalker");
        treeWalker.addChild(new DefaultConfiguration(GivenWhenThenCheck.class.getName()));
        DefaultConfiguration root = new DefaultConfiguration("Checker");
        root.addChild(treeWalker);

        Checker checker = new Checker();
        checker.setModuleClassLoader(CheckRunner.class.getClassLoader());
        checker.configure(root);
        List<Violation> violations = new ArrayList<>();
        checker.addListener(new Collector(violations));
        File file = new File(Objects.requireNonNull(CheckRunner.class.getResource(inputFile)).toURI());
        try {
            checker.process(List.of(file));
        } finally {
            checker.destroy();
        }
        return violations;
    }

    private record Collector(List<Violation> violations) implements AuditListener {
        @Override
        public void addError(AuditEvent event) {
            violations.add(new Violation(event.getLine(), event.getViolation().getKey(), event.getMessage()));
        }

        @Override
        public void addException(AuditEvent event, Throwable throwable) {
            throw new IllegalStateException("Checkstyle failed on " + event.getFileName(), throwable);
        }

        @Override
        public void auditStarted(AuditEvent event) {
        }

        @Override
        public void auditFinished(AuditEvent event) {
        }

        @Override
        public void fileStarted(AuditEvent event) {
        }

        @Override
        public void fileFinished(AuditEvent event) {
        }
    }
}
