package oOOO0O0O.oOOoOOO0;

import java.io.IOException;
import org.slf4j.Marker;

/* renamed from: oOOO0O0O.oOOoOOO0.OooO0OO  reason: case insensitive filesystem */
public abstract class C9561OooO0OO extends C9574Wja3o2vx62 {
    static {
        C9571OyIbF7L6XB oyIbF7L6XB = C9571OyIbF7L6XB.o0000OO0;
        C9571OyIbF7L6XB oyIbF7L6XB2 = C9571OyIbF7L6XB.o0000OO0;
    }

    public static C9561OooO0OO OooOo0o(String str) {
        if (str.length() == 1) {
            char charAt = str.charAt(0);
            if ('0' <= charAt && charAt <= '9') {
                return C9571OyIbF7L6XB.Oooo00O(((long) charAt) - 48);
            }
            if (charAt == '-' || charAt == '.') {
                return C9571OyIbF7L6XB.o0000OO0;
            }
            throw new IOException("Not a number: ".concat(str));
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt2 = str.charAt(i);
            if (charAt2 == '.' || charAt2 == 'e') {
                return new C9572R7N8DF4OVS(str);
            }
        }
        try {
            return str.charAt(0) == '+' ? C9571OyIbF7L6XB.Oooo00O(Long.parseLong(str.substring(1))) : C9571OyIbF7L6XB.Oooo00O(Long.parseLong(str));
        } catch (NumberFormatException unused) {
            if (((str.startsWith(Marker.ANY_NON_NULL_MARKER) || str.startsWith("-")) ? str.substring(1) : str).matches("[0-9]*")) {
                return str.startsWith("-") ? C9571OyIbF7L6XB.o0000OOo : C9571OyIbF7L6XB.o0000OOO;
            }
            throw new IOException("Not a number: ".concat(str));
        }
    }

    public abstract float OooOOOo();

    public abstract int OooOoOO();

    public abstract long Oooo000();
}
