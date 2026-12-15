package dev.leilaalgarve.devprocess.checkstyle;

import org.junit.jupiter.api.Test;

class InputWithoutGiven {

    @Test
    void returnsEmptyList() {
        // when
        java.util.List<String> list = java.util.List.of();
        // then
        assert list.isEmpty();
    }
}
