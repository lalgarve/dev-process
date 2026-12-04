package dev.leilaalgarve.devprocess.checkstyle;

import com.puppycrawl.tools.checkstyle.api.AbstractCheck;
import com.puppycrawl.tools.checkstyle.api.DetailAST;
import com.puppycrawl.tools.checkstyle.api.FullIdent;
import com.puppycrawl.tools.checkstyle.api.TokenTypes;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * Checks that every test method marks its sections with {@code // given}, {@code // when} and
 * {@code // then} line comments, in that order.
 *
 * <p>Rules (spec 05-067 of lalgarve/jogo-acoes, requirement 5):
 * <ul>
 *   <li>a test method is one annotated {@code @Test}, {@code @ParameterizedTest},
 *       {@code @RepeatedTest} or {@code @TestFactory}, by simple or qualified name;</li>
 *   <li>classes annotated {@code @AnalyzeClasses} (ArchUnit) are skipped, nested ones too;</li>
 *   <li>a marker is a line comment whose whole text is {@code given}, {@code when} or
 *       {@code then}, in lowercase; block comments do not count;</li>
 *   <li>{@code // given} is optional; {@code // when} appears exactly once; {@code // then}
 *       appears at least once; no {@code // given} after the {@code // when} and no
 *       {@code // then} before it.</li>
 * </ul>
 *
 * <p>Each test method gets at most one violation, the first rule it breaks, reported on the
 * line of its return type.
 */
public class GivenWhenThenCheck extends AbstractCheck {

    static final String MSG_MISSING_WHEN = "gwt.missing.when";
    static final String MSG_MISSING_THEN = "gwt.missing.then";
    static final String MSG_MULTIPLE_WHEN = "gwt.multiple.when";
    static final String MSG_OUT_OF_ORDER = "gwt.out.of.order";
    static final String MSG_COMBINED = "gwt.combined";
    static final String MSG_CAPITALIZED = "gwt.capitalized";

    private static final Set<String> TEST_ANNOTATIONS =
            Set.of("Test", "ParameterizedTest", "RepeatedTest", "TestFactory");
    private static final String ARCHUNIT_CLASS_ANNOTATION = "AnalyzeClasses";
    private static final Set<String> MARKERS = Set.of("given", "when", "then");
    private static final Pattern COMBINED = Pattern.compile(
            "(?i)(given|when|then)\\s*(/|&|,|\\+|and)\\s*(given|when|then)");

    @Override
    public int[] getDefaultTokens() {
        return getRequiredTokens();
    }

    @Override
    public int[] getAcceptableTokens() {
        return getRequiredTokens();
    }

    @Override
    public int[] getRequiredTokens() {
        return new int[] {TokenTypes.METHOD_DEF};
    }

    @Override
    public boolean isCommentNodesRequired() {
        return true;
    }

    @Override
    public void visitToken(DetailAST method) {
        DetailAST body = method.findFirstToken(TokenTypes.SLIST);
        if (body == null || !hasAnnotation(method, TEST_ANNOTATIONS) || insideArchUnitClass(method)) {
            return;
        }
        String name = method.findFirstToken(TokenTypes.IDENT).getText();
        DetailAST at = method.findFirstToken(TokenTypes.TYPE);
        List<String> markers = new ArrayList<>();
        for (DetailAST comment : lineComments(body)) {
            String text = comment.getFirstChild().getText().trim();
            String lower = text.toLowerCase(Locale.ROOT);
            if (MARKERS.contains(lower)) {
                if (!text.equals(lower)) {
                    log(at, MSG_CAPITALIZED, name, "// " + text);
                    return;
                }
                markers.add(lower);
            } else if (COMBINED.matcher(text).matches()) {
                log(at, MSG_COMBINED, name, "// " + text);
                return;
            }
        }
        String problem = sectionProblem(markers);
        if (problem != null) {
            log(at, problem, name);
        }
    }

    private static String sectionProblem(List<String> markers) {
        int whens = (int) markers.stream().filter("when"::equals).count();
        if (whens == 0) {
            return MSG_MISSING_WHEN;
        }
        if (whens > 1) {
            return MSG_MULTIPLE_WHEN;
        }
        int when = markers.indexOf("when");
        if (markers.subList(0, when).contains("then")
                || markers.subList(when + 1, markers.size()).contains("given")) {
            return MSG_OUT_OF_ORDER;
        }
        if (!markers.contains("then")) {
            return MSG_MISSING_THEN;
        }
        return null;
    }

    private static List<DetailAST> lineComments(DetailAST body) {
        List<DetailAST> comments = new ArrayList<>();
        collectLineComments(body, comments);
        comments.sort(Comparator.comparingInt(DetailAST::getLineNo)
                .thenComparingInt(DetailAST::getColumnNo));
        return comments;
    }

    private static void collectLineComments(DetailAST node, List<DetailAST> comments) {
        for (DetailAST child = node.getFirstChild(); child != null; child = child.getNextSibling()) {
            if (child.getType() == TokenTypes.SINGLE_LINE_COMMENT) {
                comments.add(child);
            } else {
                collectLineComments(child, comments);
            }
        }
    }

    private static boolean insideArchUnitClass(DetailAST method) {
        for (DetailAST node = method.getParent(); node != null; node = node.getParent()) {
            if (node.getType() == TokenTypes.CLASS_DEF
                    && hasAnnotation(node, Set.of(ARCHUNIT_CLASS_ANNOTATION))) {
                return true;
            }
        }
        return false;
    }

    private static boolean hasAnnotation(DetailAST definition, Set<String> simpleNames) {
        DetailAST modifiers = definition.findFirstToken(TokenTypes.MODIFIERS);
        if (modifiers == null) {
            return false;
        }
        for (DetailAST child = modifiers.getFirstChild(); child != null; child = child.getNextSibling()) {
            if (child.getType() == TokenTypes.ANNOTATION && simpleNames.contains(simpleName(child))) {
                return true;
            }
        }
        return false;
    }

    private static String simpleName(DetailAST annotation) {
        DetailAST name = annotation.getFirstChild().getNextSibling();
        String full = FullIdent.createFullIdent(name).getText();
        return full.substring(full.lastIndexOf('.') + 1);
    }
}
