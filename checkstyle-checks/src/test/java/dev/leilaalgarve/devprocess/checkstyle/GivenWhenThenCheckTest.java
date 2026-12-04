package dev.leilaalgarve.devprocess.checkstyle;

import static org.assertj.core.api.Assertions.assertThat;

import dev.leilaalgarve.devprocess.checkstyle.CheckRunner.Violation;
import java.util.List;
import org.junit.jupiter.api.Test;

/** Tests from spec 05-067 tests.md (lalgarve/jogo-acoes), requirement 5 and error paths E8-E14. */
class GivenWhenThenCheckTest {

    @Test
    void acceptsGivenWhenThenInOrder() throws Exception {
        // when
        List<Violation> violations = CheckRunner.check("InputInOrder.java");
        // then
        assertThat(violations).isEmpty();
    }

    @Test
    void acceptsMissingGivenWhenNothingToPrepare() throws Exception {
        // when
        List<Violation> violations = CheckRunner.check("InputWithoutGiven.java");
        // then
        assertThat(violations).isEmpty();
    }

    @Test
    void checksEveryKindOfTestMethod() throws Exception {
        // when
        List<Violation> violations = CheckRunner.check("InputEveryKindOfTest.java");
        // then
        assertThat(violations).extracting(Violation::line).containsExactly(10, 14, 18, 22);
        assertThat(violations).extracting(Violation::key).containsOnly("gwt.missing.when");
    }

    @Test
    void ignoresNonTestMethods() throws Exception {
        // when
        List<Violation> violations = CheckRunner.check("InputNonTestMethods.java");
        // then
        assertThat(violations).isEmpty();
    }

    @Test
    void ignoresArchUnitRules() throws Exception {
        // when
        List<Violation> violations = CheckRunner.check("InputArchUnitRules.java");
        // then
        assertThat(violations).isEmpty();
    }

    @Test
    void ignoresCucumberStepDefinitions() throws Exception {
        // when
        List<Violation> violations = CheckRunner.check("InputCucumberSteps.java");
        // then
        assertThat(violations).isEmpty();
    }

    @Test
    void reportsMissingWhen() throws Exception {
        // when
        List<Violation> violations = CheckRunner.check("InputMissingWhen.java");
        // then
        assertThat(violations).extracting(Violation::key).containsExactly("gwt.missing.when");
    }

    @Test
    void reportsMissingThen() throws Exception {
        // when
        List<Violation> violations = CheckRunner.check("InputMissingThen.java");
        // then
        assertThat(violations).extracting(Violation::key).containsExactly("gwt.missing.then");
    }

    @Test
    void reportsMoreThanOneWhen() throws Exception {
        // when
        List<Violation> violations = CheckRunner.check("InputMoreThanOneWhen.java");
        // then
        assertThat(violations).extracting(Violation::key).containsExactly("gwt.multiple.when");
    }

    @Test
    void reportsSectionsOutOfOrder() throws Exception {
        // when
        List<Violation> violations = CheckRunner.check("InputOutOfOrder.java");
        // then
        assertThat(violations).extracting(Violation::line).containsExactly(8, 16);
        assertThat(violations).extracting(Violation::key).containsOnly("gwt.out.of.order");
    }

    @Test
    void reportsCombinedWhenThenComment() throws Exception {
        // when
        List<Violation> violations = CheckRunner.check("InputCombinedWhenThen.java");
        // then
        assertThat(violations).extracting(Violation::key).containsExactly("gwt.combined");
    }

    @Test
    void reportsCapitalizedMarker() throws Exception {
        // when
        List<Violation> violations = CheckRunner.check("InputCapitalizedMarker.java");
        // then
        assertThat(violations).extracting(Violation::key).containsExactly("gwt.capitalized");
    }

    @Test
    void reportsViolationAtTestMethodLine() throws Exception {
        // when
        List<Violation> violations = CheckRunner.check("InputMissingWhen.java");
        // then
        assertThat(violations).singleElement().satisfies(violation -> {
            assertThat(violation.line()).isEqualTo(8);
            assertThat(violation.message())
                    .isEqualTo("Test method 'sendsTheEmail' has no '// when' comment: mark the action under test.");
        });
    }
}
