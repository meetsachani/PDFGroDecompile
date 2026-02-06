package androidx.constraintlayout.core.parser;

import oOOO0O0O.o000OO0O.HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class CLParsingException extends Exception {
    private final String mElementClass = "unknown";
    private final int mLineNumber = 0;
    private final String mReason;

    public CLParsingException(String str, HISPj7KHQ7 hISPj7KHQ7) {
        super(str);
        this.mReason = str;
    }

    public String reason() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.mReason);
        sb.append(" (");
        sb.append(this.mElementClass);
        sb.append(" at line ");
        return C2371HISPj7KHQ7.OooO0o0(sb, this.mLineNumber, ")");
    }

    public String toString() {
        return "CLParsingException (" + hashCode() + ") : " + reason();
    }
}
