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
                return new EIQuestion("You prefer working in a group rather than alone.", true);
            case 21:
                return new EIQuestion("You prefer a few deep friendships over many friends.", false);
            case 25:
                return new EIQuestion("You like being the center of attention.", true);
            case 29:
                return new EIQuestion("You prefer to let calls go to voicemail and reply later.", false);

            case 2:
                return new SNQuestion("You focus more on facts and details than on possibilities.", true);
            case 6:
                return new SNQuestion("You trust your hunches more than your experience.", false);
            case 10:
                return new SNQuestion("You prefer practical, hands-on tasks.", true);
            case 14:
                return new SNQuestion("You like figuring things out your own way instead of following steps.", false);
            case 18:
                return new SNQuestion("You describe things literally and precisely.", true);
            case 22:
                return new SNQuestion("You often think about the future more than the present.", false);
            case 26:
                return new SNQuestion("You prefer proven, familiar methods.", true);

            case 3:
                return new TFQuestion("You make decisions with logic rather than feelings.", true);
            case 7:
                return new TFQuestion("You value tact even if it bends the truth.", false);
            case 11:
                return new TFQuestion("You are more convinced by facts than by personal stories.", true);
            case 15:
                return new TFQuestion("You tend to take criticism personally.", false);
            case 19:
                return new TFQuestion("Fairness means the same rules for everyone.", true);
            case 23:
                return new TFQuestion("In an argument, you aim to keep the peace rather than be right.", false);
            case 27:
                return new TFQuestion("You would rather be seen as firm-minded than warm-hearted.", true);
            case 30:
                return new TFQuestion("When a friend has a problem, you listen and comfort rather than give solutions.", false);

            case 4:
                return new JPQuestion("You make plans and follow them.", true);
            case 8:
                return new JPQuestion("You work best under last-minute pressure.", false);
            case 12:
                return new JPQuestion("You keep your space neat and organized.", true);
            case 16:
                return new JPQuestion("You like to keep your options open.", false);
            case 20:
                return new JPQuestion("You prefer a fixed daily schedule.", true);
            case 24:
                return new JPQuestion("You rarely make to-do lists.", false);
            case 28:
                return new JPQuestion("You plan trips in detail.", true);

            default:
                return null;
        }
    }

    public static String describe(String type) {
    switch (type) {
        case "ISTJ": return "Inspector - Practical, dependable, and detail-oriented.";
        case "ISFJ": return "Protector - Warm, loyal, and attentive to others' needs.";
        case "INFJ": return "Advocate - Insightful, principled, and purpose-driven.";
        case "INTJ": return "Architect - Strategic, independent, and systems-minded.";
        case "ISTP": return "Craftsman - Adaptable, hands-on, and calm under pressure.";
        case "ISFP": return "Artist - Gentle, observant, and grounded in the moment.";
        case "INFP": return "Mediator - Idealistic, empathetic, and guided by core values.";
        case "INTP": return "Thinker - Analytical, curious, and drawn to abstract models.";
        case "ESTP": return "Dynamo - Energetic, pragmatic, and quick to act.";
        case "ESFP": return "Performer - Sociable, spontaneous, and fun-loving.";
        case "ENFP": return "Campaigner - Imaginative, enthusiastic, and people-focused.";
        case "ENTP": return "Debater - Inventive, quick-witted, and eager to explore possibilities.";
        case "ESTJ": return "Supervisor - Organized, decisive, and focused on results.";
        case "ESFJ": return "Provider - Supportive, cooperative, and community-minded.";
        case "ENFJ": return "Teacher - Charismatic, encouraging, and skilled at guiding groups.";
        case "ENTJ": return "Commander - Bold, structured, and natural at leading projects.";
        default:     return "Unknown type.";
    }
}

private static void applyAnswer(TestResult result, Question q, String choice) {
    if (choice.equals("A")) {
        result.addPoint(q.getAgreeTrait(), 2);
    } else if (choice.equals("B")) {
        result.addPoint(q.getAgreeTrait(), 1);
    } else if (choice.equals("C")) {
        result.addPoint(q.getDisagreeTrait(), 1);
    } else if (choice.equals("D")) {
        result.addPoint(q.getDisagreeTrait(), 2);
    }
}

public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter your name: ");
    String name = scanner.nextLine().trim();
    TestResult result = name.isEmpty() ? new TestResult() : new TestResult(name);

    for (int num = 1; num <= 30; num++) {
        Question q = getQuestion(num);
        if (q == null) continue;
        q.display();

        String choice;
        while (true) {
            System.out.print("Answer (A/B/C/D): ");
            choice = scanner.nextLine().trim().toUpperCase();
            if (choice.equals("A") || choice.equals("B") || choice.equals("C") || choice.equals("D")) {
                break;
            }
            System.out.println("Invalid input. Enter A, B, C, or D.");
        }

        applyAnswer(result, q, choice);
    }

    result.display();
    scanner.close();
}
}