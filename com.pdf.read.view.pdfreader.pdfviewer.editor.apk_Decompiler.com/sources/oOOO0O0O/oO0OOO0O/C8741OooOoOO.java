package oOOO0O0O.oO0ooO0O;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0O.OooOoOO  reason: case insensitive filesystem */
public final class C8741OooOoOO extends C8716HISPj7KHQ7 {
    @NotNull
    private final String source;

    public C8741OooOoOO(String str) {
        C8255OooO0o0.OooOOO0(str, "source");
        this.source = str;
    }

    public final byte BsUTWEAMAI() {
        byte HISPj7KHQ7;
        String str = this.source;
        do {
            int i = this.HISPj7KHQ7;
            if (i == -1 || i >= str.length()) {
                return 10;
            }
            int i2 = this.HISPj7KHQ7;
            this.HISPj7KHQ7 = i2 + 1;
            HISPj7KHQ7 = C8746Wja3o2vx62.HISPj7KHQ7(str.charAt(i2));
        } while (HISPj7KHQ7 == 3);
        return HISPj7KHQ7;
    }

    public final String DxDJysLV5r() {
        cWbN6pumKk('\"');
        int i = this.HISPj7KHQ7;
        int o00000OO = OooOO0.o00000OO(this.source, '\"', i, false, 4);
        if (o00000OO != -1) {
            for (int i2 = i; i2 < o00000OO; i2++) {
                if (this.source.charAt(i2) == '\\') {
                    return OooO00o(this.HISPj7KHQ7, i2, this.source);
                }
            }
            this.HISPj7KHQ7 = o00000OO + 1;
            String substring = this.source.substring(i, o00000OO);
            C8255OooO0o0.OooOO0o(substring, "substring(...)");
            return substring;
        }
        OooO0O0();
        OooO0oo((byte) 1, false);
        throw null;
    }

    public final String OooOO0() {
        return this.source;
    }

    public final String OooOO0O(String str, boolean z) {
        C8255OooO0o0.OooOOO0(str, "keyToMatch");
        int i = this.HISPj7KHQ7;
        try {
            if (BsUTWEAMAI() == 6) {
                if (C8255OooO0o0.OooO0o(OooOOO0(z), str)) {
                    OooO0o0();
                    if (BsUTWEAMAI() == 5) {
                        String OooOOO0 = OooOOO0(z);
                        this.HISPj7KHQ7 = i;
                        OooO0o0();
                        return OooOOO0;
                    }
                }
            }
            return null;
        } finally {
            this.HISPj7KHQ7 = i;
            OooO0o0();
        }
    }

    public final int OooOOO(int i) {
        if (i < this.source.length()) {
            return i;
        }
        return -1;
    }

    public final int OooOOOO() {
        int i = this.HISPj7KHQ7;
        if (i == -1) {
            return i;
        }
        while (i < this.source.length() && ((r1 = this.source.charAt(i)) == ' ' || r1 == 10 || r1 == 13 || r1 == 9)) {
            i++;
        }
        this.HISPj7KHQ7 = i;
        return i;
    }

    public final boolean OooOOOo() {
        int OooOOOO = OooOOOO();
        if (OooOOOO == this.source.length() || OooOOOO == -1 || this.source.charAt(OooOOOO) != ',') {
            return false;
        }
        this.HISPj7KHQ7++;
        return true;
    }

    public final boolean Wja3o2vx62() {
        int i = this.HISPj7KHQ7;
        boolean z = false;
        if (i == -1) {
            return false;
        }
        while (i < this.source.length()) {
            char charAt = this.source.charAt(i);
            if (charAt == ' ' || charAt == 10 || charAt == 13 || charAt == 9) {
                i++;
            } else {
                this.HISPj7KHQ7 = i;
                if (charAt == '}' || charAt == ']' || charAt == ':' || charAt == ',') {
                    z = true;
                }
                return !z;
            }
        }
        this.HISPj7KHQ7 = i;
        return false;
    }

    public final void cWbN6pumKk(char c) {
        if (this.HISPj7KHQ7 != -1) {
            String str = this.source;
            while (this.HISPj7KHQ7 < str.length()) {
                int i = this.HISPj7KHQ7;
                this.HISPj7KHQ7 = i + 1;
                char charAt = str.charAt(i);
                if (charAt != ' ' && charAt != 10 && charAt != 13 && charAt != 9) {
                    if (charAt != c) {
                        OooOOo(c);
                        throw null;
                    }
                    return;
                }
            }
            this.HISPj7KHQ7 = -1;
            OooOOo(c);
            throw null;
        }
        OooOOo(c);
        throw null;
    }
}
