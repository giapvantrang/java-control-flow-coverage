package com.giapvantrang;

public final class PassCounter {
    private PassCounter() {
    }

    public static int countPassingScores(int firstScore, int secondScore) {
        int[] scores = {firstScore, secondScore};
        int passingCount = 0;

        for (int score : scores) {
            if (score >= 50) {
                passingCount++;
            }
        }

        return passingCount;
    }

    public static void main(String[] args) {
        System.out.println("Passing scores: " + countPassingScores(72, 45));
    }
}
