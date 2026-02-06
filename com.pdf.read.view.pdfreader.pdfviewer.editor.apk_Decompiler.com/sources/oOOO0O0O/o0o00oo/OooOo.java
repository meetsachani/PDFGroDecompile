package oOOO0O0O.o0O00OO;

public final class OooOo implements Appendable {
    private static final String EMPTY_SEQUENCE = "";
    private static final String INDENT = "  ";
    private final Appendable appendable;
    private boolean printedNewLine = true;

    public OooOo(Appendable appendable2) {
        this.appendable = appendable2;
    }

    public final Appendable append(char c) {
        boolean z = false;
        if (this.printedNewLine) {
            this.printedNewLine = false;
            this.appendable.append(INDENT);
        }
        if (c == 10) {
            z = true;
        }
        this.printedNewLine = z;
        this.appendable.append(c);
        return this;
    }

    public final Appendable append(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }

    public final Appendable append(CharSequence charSequence, int i, int i2) {
        if (charSequence == null) {
            charSequence = "";
        }
        boolean z = false;
        if (this.printedNewLine) {
            this.printedNewLine = false;
            this.appendable.append(INDENT);
        }
        if (charSequence.length() > 0 && charSequence.charAt(i2 - 1) == 10) {
            z = true;
        }
        this.printedNewLine = z;
        this.appendable.append(charSequence, i, i2);
        return this;
    }
}
