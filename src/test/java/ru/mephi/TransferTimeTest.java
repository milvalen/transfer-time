package ru.mephi;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static ru.mephi.TransferTime.getSeconds;

class TransferTimeTest {
    @Test
    void calculatesSeconds() {
        assertEquals(40, getSeconds(500, 100));
    }

    @Test
    void roundsUp() {
        assertEquals(3, getSeconds(1, 3));
    }

    @Test
    void handlesEmptyFile() {
        assertEquals(0, getSeconds(0, 10));
    }

    @Test
    void handlesLargeFile() {
        assertEquals(8000000000L, getSeconds(1000000000, 1));
    }

    @Test
    void rejectsNegativeSize() {
        assertThrows(IllegalArgumentException.class, () -> getSeconds(-1, 10));
    }

    @Test
    void rejectsZeroSpeed() {
        assertThrows(IllegalArgumentException.class, () -> getSeconds(10, 0));
    }
}
