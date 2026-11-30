package com.giapvantrang;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class PassCounterTest {
    @Test
    void countPassingScoresExecutesBothConditionOutcomes() {
        assertEquals(1, PassCounter.countPassingScores(70, 40));
    }

    @Test
    void mainPrintsThePassingScoreCount() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            PassCounter.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }

        assertEquals("Passing scores: 1" + System.lineSeparator(),
                output.toString(StandardCharsets.UTF_8));
    }
}
