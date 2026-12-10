class SNQuestion extends Question {
    public SNQuestion(String text, boolean agreeIsFirst) {
        super(text, agreeIsFirst);
    }

    @Override public char getTrait1() { return 'S'; }
    @Override public char getTrait2() { return 'N'; }
}
