package com.askattest.interview;

import com.askattest.interview.models.Choice;
import com.askattest.interview.models.Question;
import com.askattest.interview.models.Survey;
import org.junit.jupiter.api.Test;

import java.util.List;


public class RespondentTest {

    //Find the number of questions that each respondent has answered so far as part of survey 1 (id: 200)
    @Test
    public void testGetAnswersByRespondent() {
        Survey survey = createSurvey();


    }

    private Survey createSurvey() {
        Question question1 = new Question();
        question1.id = 10;
        question1.text = "what is your favourite fruit";

        Choice c1 = new Choice();
        c1.id = 100;
        c1.text = "apple";
        c1.route = 1;

        Choice c2 = new Choice();
        c2.id = 101;
        c2.text = "banana";
        c2.route = 2;

        Choice c3 = new Choice();
        c3.id = 102;
        c3.text = "orange";
        c3.route = 3;

        question1.options = List.of(c1, c2, c3);


        Question question2 = new Question();
        question2.id = 10;
        question2.text = "what is your favourite vegetable";

        c1 = new Choice();
        c1.id = 200;
        c1.text = "carrots";
        c1.route = 1;

        c2 = new Choice();
        c2.id = 201;
        c2.text = "cauliflour";
        c2.route = 2;

        c3 = new Choice();
        c3.id = 202;
        c3.text = "peas";

        Survey survey = new Survey();
        List questions = List.of(question1, question2);

        survey.questions = questions;
        return survey;
    }
}
