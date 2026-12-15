package dev.leilaalgarve.devprocess.checkstyle;

import org.junit.jupiter.api.Test;

class InputMoreThanOneWhen {

    @Test
    void sendsTheEmailTwice() {
        // given
        int attempts = 0;
        // when
        attempts++;
        // when
        attempts++;
        // then
        assert attempts == 2;
    }
}
