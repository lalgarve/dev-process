package dev.leilaalgarve.devprocess.checkstyle;

import org.junit.jupiter.api.Test;

class InputCapitalizedMarker {

    @Test
    void sendsTheEmail() {
        // Given
        int attempts = 0;
        // when
        attempts++;
        // then
        assert attempts == 1;
    }
}
