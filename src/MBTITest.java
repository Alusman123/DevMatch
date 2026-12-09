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

class TestResult implements Displayable {
    private String name;
    private int e, i, s, n, t, f, j, p;

    public TestResult() {
        this("No name yet.");
    }

    public TestResult(String name) {
        this.name = name;
        e = 0; i = 0; s = 0; n = 0;
        t = 0; f = 0; j = 0; p = 0;
    }

    public String getName() {
        return name;
    }

    public void addPoint(char trait) {
        addPoint(trait, 1);
    }

    public void addPoint(char trait, int points) {
        if (trait == 'E') e += points;
        else if (trait == 'I') i += points;
        else if (trait == 'S') s += points;
        else if (trait == 'N') n += points;
        else if (trait == 'T') t += points;
        else if (trait == 'F') f += points;
        else if (trait == 'J') j += points;
        else if (trait == 'P') p += points;
    }

    public String getType() {
        String type = "";
        type += (e >= i) ? "E" : "I";
        type += (s >= n) ? "S" : "N";
        type += (t >= f) ? "T" : "F";
        type += (j >= p) ? "J" : "P";
        return type;
    }

    @Override
    public void display() {
        String type = getType();
        System.out.println();
        System.out.println("========== YOUR RESULT ==========");
        System.out.println("Name: " + name);
        System.out.println("---------------------------------");
        System.out.println("E = " + e + "   I = " + i);
        System.out.println("S = " + s + "   N = " + n);
        System.out.println("T = " + t + "   F = " + f);
        System.out.println("J = " + j + "   P = " + p);
        System.out.println("---------------------------------");
        System.out.println(name + ", your MBTI type is: " + type);
        System.out.println(MBTITest.describe(type));
        System.out.println("=================================");
    }
}