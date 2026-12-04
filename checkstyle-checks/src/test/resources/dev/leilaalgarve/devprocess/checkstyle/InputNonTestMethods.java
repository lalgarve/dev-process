package dev.leilaalgarve.devprocess.checkstyle;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

class InputNonTestMethods {

    @BeforeEach
    void setUp() {
        int a = 1;
    }

    @AfterEach
    void tearDown() {
        int a = 1;
    }

    private int helper() {
        return 1;
    }
}
