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