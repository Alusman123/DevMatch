class TFQuestion extends Question {
    public TFQuestion(String text, boolean agreeIsFirst) {
        super(text, agreeIsFirst);
    }

    @Override public char getTrait1() { return 'T'; }
    @Override public char getTrait2() { return 'F'; }
}
