package dev.leilaalgarve.devprocess.checkstyle;

import org.junit.jupiter.api.Test;

class InputInOrder {

    @Test
    void sendsTheEmail() {
        // given
        int attempts = 0;
        // when
        attempts++;
        // then
        assert attempts == 1;
    }
}
