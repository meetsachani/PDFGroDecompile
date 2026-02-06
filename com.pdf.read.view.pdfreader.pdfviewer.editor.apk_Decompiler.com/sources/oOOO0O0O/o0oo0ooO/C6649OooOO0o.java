package oOOO0O0O.o0oo0ooo;

import com.itextpdf.text.DocumentException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: oOOO0O0O.o0oo0ooo.OooOO0o  reason: case insensitive filesystem */
public final class C6649OooOO0o implements C6660R7N8DF4OVS {
    private final StringBuffer content;
    private final int type;

    public C6649OooOO0o(int i, String str) {
        this.type = i;
        this.content = new StringBuffer(str);
    }

    public final String HISPj7KHQ7() {
        return this.content.toString();
    }

    public final String Wja3o2vx62() {
        switch (this.type) {
            case 1:
                return "title";
            case 2:
                return "subject";
            case 3:
                return "keywords";
            case 4:
                return "author";
            case 5:
                return "producer";
            case 6:
                return "creationdate";
            default:
                return "unknown";
        }
    }

    public final List getChunks() {
        return new ArrayList();
    }

    public final boolean isContent() {
        return false;
    }

    public final boolean isNestable() {
        return false;
    }

    public final boolean process(C6663cWbN6pumKk cwbn6pumkk) {
        try {
            return cwbn6pumkk.BsUTWEAMAI(this);
        } catch (DocumentException unused) {
            return false;
        }
    }

    public final int type() {
        return this.type;
    }
}
