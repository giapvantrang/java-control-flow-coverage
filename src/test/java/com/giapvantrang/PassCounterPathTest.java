package com.giapvantrang;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class PassCounterPathTest {
    @ParameterizedTest
    @CsvSource({
            "70, 60, 2",
            "70, 40, 1",
            "40, 70, 1",
            "40, 30, 0"
    })
    void countPassingScoresCoversEveryBranchPath(int firstScore, int secondScore, int expectedCount) {
        assertEquals(expectedCount, PassCounter.countPassingScores(firstScore, secondScore));
    }
}
