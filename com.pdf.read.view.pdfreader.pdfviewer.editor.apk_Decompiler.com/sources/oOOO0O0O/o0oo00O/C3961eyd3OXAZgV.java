package oOOO0O0O.o0OO00o;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser$Feature;
import com.fasterxml.jackson.core.JsonToken;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OoOoO.C4736DxDJysLV5r;

/* renamed from: oOOO0O0O.o0OO00o.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C3961eyd3OXAZgV extends C4736DxDJysLV5r {
    public JsonToken o0000OO;

    public static final String OooO0oo(int i) {
        char c = (char) i;
        if (Character.isISOControl(c)) {
            return OooOOO0.SJowARcXwM("(CTRL-CHAR, code ", i, ")");
        }
        if (i > 255) {
            return "'" + c + "' (code " + i + " / 0x" + Integer.toHexString(i) + ")";
        }
        return "'" + c + "' (code " + i + ")";
    }

    public final C3961eyd3OXAZgV OooO0O0() {
        JsonToken jsonToken = this.o0000OO;
        if (jsonToken != JsonToken.START_OBJECT && jsonToken != JsonToken.START_ARRAY) {
            return this;
        }
        int i = 1;
        while (true) {
            JsonToken OyIbF7L6XB = OyIbF7L6XB();
            if (OyIbF7L6XB == null) {
                OooOOO();
                return this;
            } else if (OyIbF7L6XB.isStructStart()) {
                i++;
            } else if (OyIbF7L6XB.isStructEnd() && i - 1 == 0) {
                return this;
            }
        }
    }

    public abstract void OooOOO();

    public final void OooOOOo(char c) {
        JsonParser$Feature jsonParser$Feature = JsonParser$Feature.ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER;
        int i = this.o0000OO0;
        if (!jsonParser$Feature.enabledIn(i)) {
            if (c != '\'' || !JsonParser$Feature.ALLOW_SINGLE_QUOTES.enabledIn(i)) {
                OooOOoo("Unrecognized character escape " + OooO0oo(c));
                throw null;
            }
        }
    }

    public final void OooOOoo(String str) {
        throw new JsonParseException((C4736DxDJysLV5r) this, str);
    }

    public final void OooOo0o(String str) {
        OooOOoo("Unexpected end-of-input" + str);
        throw null;
    }

    public final void OooOoOO(int i, String str) {
        if (i >= 0) {
            String str2 = "Unexpected character (" + OooO0oo(i) + ")";
            if (str != null) {
                str2 = C0810OooO0o.OooO0oo(str2, ": ", str);
            }
            OooOOoo(str2);
            throw null;
        }
        OooOo0o(" in " + this.o0000OO);
        throw null;
    }

    public final void Oooo000(int i) {
        OooOOoo("Illegal character (" + OooO0oo((char) i) + "): only regular white space (\\r, \\n, \\t) is allowed between tokens");
        throw null;
    }

    public final void Oooo00O(int i, String str) {
        if (!JsonParser$Feature.ALLOW_UNQUOTED_CONTROL_CHARS.enabledIn(this.o0000OO0) || i > 32) {
            OooOOoo("Illegal unquoted character (" + OooO0oo((char) i) + "): has to be escaped using backslash to be included in " + str);
            throw null;
        }
    }
}
