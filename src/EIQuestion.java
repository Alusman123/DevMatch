class EIQuestion extends Question {
    public EIQuestion(String text, boolean agreeIsFirst) {
        super(text, agreeIsFirst);
    }

    @Override public char getTrait1() { return 'E'; }
    @Override public char getTrait2() { return 'I'; }
}
