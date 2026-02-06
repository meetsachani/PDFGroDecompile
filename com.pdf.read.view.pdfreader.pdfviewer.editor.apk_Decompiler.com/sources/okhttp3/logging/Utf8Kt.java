package okhttp3.logging;

import java.io.EOFException;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class Utf8Kt {
    /* JADX WARNING: type inference failed for: r7v0, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public static final boolean isProbablyUtf8(@NotNull C8803OyIbF7L6XB oyIbF7L6XB) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "<this>");
        try {
            ? obj = new Object();
            oyIbF7L6XB.OyIbF7L6XB(0, obj, C6676OooO0o.Oooo0oO(oyIbF7L6XB.o000oOoO(), 64));
            int i = 0;
            while (i < 16) {
                i++;
                if (obj.Oooooo0()) {
                    return true;
                }
                int Oooo0o = obj.Oooo0o();
                if (Character.isISOControl(Oooo0o) && !Character.isWhitespace(Oooo0o)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
