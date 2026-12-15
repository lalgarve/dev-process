package dev.leilaalgarve.devprocess.checkstyle;

import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;
import org.junit.jupiter.params.ParameterizedTest;

class InputEveryKindOfTest {
    @Test
    void plainTest() {
        // then
    }
    @ParameterizedTest
    void parameterized(int value) {
        // then
    }
    @RepeatedTest(3)
    void repeated() {
        // then
    }
    @org.junit.jupiter.api.TestFactory
    Object factory() {
        // then
        return null;
    }
}
