package oOOO0O0O.oO0O0O;

import io.ktor.http.IllegalHeaderNameException;
import io.ktor.http.IllegalHeaderValueException;
import io.ktor.util.cWbN6pumKk;
import java.util.Map;
import oOOO0O0O.oO0O0o0O.C7723OooO0o0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;

/* renamed from: oOOO0O0O.oO0O0O.OooO0oo  reason: case insensitive filesystem */
public final class C7702OooO0oo extends cWbN6pumKk {
    public C7702OooO0oo() {
        super(8);
    }

    public final void OooO0OO(String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        int i = OooOO0.HISPj7KHQ7;
        int i2 = 0;
        int i3 = 0;
        while (i2 < str.length()) {
            char charAt = str.charAt(i2);
            int i4 = i3 + 1;
            if (C8255OooO0o0.OooOOo(charAt, 32) <= 0 || OooOO0.o0OO00O("\"(),/:;<=>?@[\\]{}", charAt)) {
                throw new IllegalHeaderNameException(str, i3);
            }
            i2++;
            i3 = i4;
        }
    }

    public final void OooO0Oo(String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        int i = OooOO0.HISPj7KHQ7;
        int i2 = 0;
        int i3 = 0;
        while (i2 < str.length()) {
            char charAt = str.charAt(i2);
            int i4 = i3 + 1;
            if (C8255OooO0o0.OooOOo(charAt, 32) >= 0 || charAt == 9) {
                i2++;
                i3 = i4;
            } else {
                throw new IllegalHeaderValueException(str, i3);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0O0O.OooO, oOOO0O0O.oO0O0o0O.OooO0o0] */
    public final OooO OooO0o0() {
        Map OyIbF7L6XB = OyIbF7L6XB();
        C8255OooO0o0.OooOOO0(OyIbF7L6XB, "values");
        return new C7723OooO0o0(OyIbF7L6XB);
    }
}
