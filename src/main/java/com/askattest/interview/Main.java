package com.askattest.interview;

import com.askattest.interview.models.Question;
import com.askattest.interview.models.RespondentData;
import com.askattest.interview.models.Response;
import com.askattest.interview.repository.ResponseRepo;
import com.askattest.interview.repository.SurveyRepo;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toMap;

public class Main {

    private static final int SURVEY_ID = 200;

    public static void main(String[] args) {
        SurveyRepo surveys;
        ResponseRepo responses;
        try {
            surveys = new SurveyRepo();
            responses = new ResponseRepo();

            Map<Integer, RespondentData> numberAnsweredPerRespondent = dataPerRespondent(responses, surveys);

            StringBuffer logString = new StringBuffer();
            numberAnsweredPerRespondent.forEach((respondentId, data) -> {
                    logString.append("Respondent Id: " + respondentId);
                    logString.append(", Number of questions answered: " + data.getQuestionsAnswered());
                    logString.append(", Total Payout: " + data.getTotalPayout());
                    logString.append( System.lineSeparator());
                }
            );
            Logger.getGlobal().log(Level.INFO, logString.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


        Logger.getGlobal().log(Level.INFO, surveys.surveyById(200).toString());
        Logger.getGlobal().log(Level.INFO, responses.responsesByRespondent(300).toString());
    }


    private static Map<Integer, RespondentData> dataPerRespondent(ResponseRepo responseRepo, SurveyRepo surveyRepo) {

        // Group responses by respondent
        Map<Integer, List<Response>> responsesByRespondent = responseRepo.responses.stream()
                .collect(Collectors.groupingBy(response -> response.respondent));

        // For each respondent, calculate questions answered and total payout
        return responsesByRespondent.entrySet().stream()
                .collect(toMap(
                        Map.Entry::getKey,
                        entry -> {
                            int respondentId = entry.getKey();
                            List<Response> respondentResponses = entry.getValue();

                            int questionsAnswered = 0;
                            long totalPayout = 0;
                            for (Response response : respondentResponses) {
                                Question question = surveyRepo.findQuestion(SURVEY_ID, response.question);
                                if (question != null) {
                                    questionsAnswered++;
                                    totalPayout += question.payout;
                                }
                            }
                            return new RespondentData(respondentId, questionsAnswered, totalPayout);
                        }
                ));
    }
}