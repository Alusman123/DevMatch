import java.util.Scanner;

interface Displayable {
    void display();
}

abstract class Question implements Displayable {
    private static int totalQuestions = 0;

    private int number;
    private String text;
    private boolean agreeIsFirst;

    public Question(String text, boolean agreeIsFirst) {
        totalQuestions++;
        this.number = totalQuestions;
        this.text = text;
        this.agreeIsFirst = agreeIsFirst;
    }

    public abstract char getTrait1();
    public abstract char getTrait2();

    public char getAgreeTrait() {
        return agreeIsFirst ? getTrait1() : getTrait2();
    }

    public char getDisagreeTrait() {
        return agreeIsFirst ? getTrait2() : getTrait1();
    }

    public int getNumber() {
        return number;
    }

    public String getText() {
        return text;
    }

    public static int getTotalQuestions() {
        return totalQuestions;
    }

    @Override
    public void display() {
        System.out.println("Question " + number + " of 30");
        System.out.println(text);
        System.out.println("  (A) Strongly Agree");
        System.out.println("  (B) Agree");
        System.out.println("  (C) Disagree");
        System.out.println("  (D) Strongly Disagree");
    }
}

class EIQuestion extends Question {
    public EIQuestion(String text, boolean agreeIsFirst) {
        super(text, agreeIsFirst);
    }

    @Override public char getTrait1() { return 'E'; }
    @Override public char getTrait2() { return 'I'; }
}

class SNQuestion extends Question {
    public SNQuestion(String text, boolean agreeIsFirst) {
        super(text, agreeIsFirst);
    }

    @Override public char getTrait1() { return 'S'; }
    @Override public char getTrait2() { return 'N'; }
}

class TFQuestion extends Question {
    public TFQuestion(String text, boolean agreeIsFirst) {
        super(text, agreeIsFirst);
    }

    @Override public char getTrait1() { return 'T'; }
    @Override public char getTrait2() { return 'F'; }
}

class JPQuestion extends Question {
    public JPQuestion(String text, boolean agreeIsFirst) {
        super(text, agreeIsFirst);
    }

    @Override public char getTrait1() { return 'J'; }
    @Override public char getTrait2() { return 'P'; }
}