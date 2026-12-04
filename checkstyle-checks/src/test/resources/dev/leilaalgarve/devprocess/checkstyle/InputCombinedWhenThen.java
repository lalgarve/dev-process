package dev.leilaalgarve.devprocess.checkstyle;

import org.junit.jupiter.api.Test;

class InputCombinedWhenThen {

    @Test
    void rejectsEmptyOrder() {
        // given
        int items = 0;
        // when / then
        assert items == 0;
    }
}
