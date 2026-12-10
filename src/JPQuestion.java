class JPQuestion extends Question {
    public JPQuestion(String text, boolean agreeIsFirst) {
        super(text, agreeIsFirst);
    }

    @Override public char getTrait1() { return 'J'; }
    @Override public char getTrait2() { return 'P'; }
}
