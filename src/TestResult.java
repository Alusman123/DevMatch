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
