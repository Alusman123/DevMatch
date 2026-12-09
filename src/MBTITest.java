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

public class MBTITest {

    public static Question getQuestion(int number) {
        switch (number) {
            case 1:
                return new EIQuestion("You enjoy meeting new people at parties.", true);
            case 5:
                return new EIQuestion("You prefer to think quietly before you speak.", false);
            case 9:
                return new EIQuestion("You feel energized after spending time with a crowd.", true);
            case 13:
                return new EIQuestion("You usually wait for others to start a conversation.", false);
            case 17:
                return new EIQuestion("You like talking through ideas out loud.", true);
            case 21:
                return new EIQuestion("You need quiet alone time to recharge.", false);
            case 25:
                return new EIQuestion("You easily strike up chats with strangers.", true);
            case 29:
                return new EIQuestion("You keep your personal thoughts mostly private.", false);
            case 2:
                return new SNQuestion("You focus on concrete facts rather than abstract theories.", true);
            case 6:
                return new SNQuestion("You often daydream about future possibilities.", false);
            case 10:
                return new SNQuestion("You prefer step-by-step instructions over big-picture hints.", true);
            case 14:
                return new SNQuestion("You notice patterns and hidden meanings easily.", false);
            case 18:
                return new SNQuestion("You trust practical experience more than hunches.", true);
            case 22:
                return new SNQuestion("You enjoy exploring novel, unconventional ideas.", false);
            case 26:
                return new SNQuestion("You pay close attention to immediate details.", true);
            case 30:
                return new SNQuestion("You like imagining what could be rather than what is.", false);
            default:
                return null;
        }
    }
}

case 3:
    return new TFQuestion("You make decisions based on objective logic first.", true);
case 7:
    return new TFQuestion("You weigh how choices affect people's feelings.", false);
case 11:
    return new TFQuestion("You value fairness and consistency over harmony.", true);
case 15:
    return new TFQuestion("You naturally empathize when others are upset.", false);
case 19:
    return new TFQuestion("You critique arguments calmly and directly.", true);
case 23:
    return new TFQuestion("You try to keep peace and avoid hurt feelings.", false);
case 27:
    return new TFQuestion("You prioritize efficiency and clear criteria.", true);
case 4:
    return new JPQuestion("You like having a clear plan and schedule.", true);
case 8:
    return new JPQuestion("You prefer keeping your options open and adapting.", false);
case 12:
    return new JPQuestion("You finish tasks well ahead of deadlines.", true);
case 16:
    return new JPQuestion("You enjoy spontaneous plans and last-minute changes.", false);
case 20:
    return new JPQuestion("You like neat routines and settled decisions.", true);
case 24:
    return new JPQuestion("You often work best in bursts close to deadlines.", false);
case 28:
    return new JPQuestion("You feel unsettled when things are left open-ended.", true);