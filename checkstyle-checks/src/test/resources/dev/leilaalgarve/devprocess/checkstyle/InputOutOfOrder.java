package dev.leilaalgarve.devprocess.checkstyle;

import org.junit.jupiter.api.Test;

class InputOutOfOrder {

    @Test
    void thenBeforeWhen() {
        // then
        int a = 1;
        // when
        a++;
    }

    @Test
    void givenAfterWhen() {
        // when
        int a = 1;
        // given
        a++;
        // then
    }
}
