package com.askattest.interview.models;

public class RespondentData {

    private final int id;
    private final int questionsAnswered;
    private final long totalPayout;

    public RespondentData(int id, int questionsAnswered, long totalPayout) {
        this.id = id;
        this.questionsAnswered = questionsAnswered;
        this.totalPayout = totalPayout;
    }

    public int getId() {
        return id;
    }

    public int getQuestionsAnswered() {
        return questionsAnswered;
    }

    public long getTotalPayout() {
        return totalPayout;
    }
}
