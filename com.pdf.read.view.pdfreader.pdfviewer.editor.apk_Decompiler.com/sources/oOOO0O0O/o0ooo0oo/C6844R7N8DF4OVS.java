package oOOO0O0O.o0ooo0oo;

import com.itextpdf.xmp.XMPException;

/* renamed from: oOOO0O0O.o0ooo0oo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C6844R7N8DF4OVS {
    private int pos = 0;
    private String str;

    public C6844R7N8DF4OVS(String str2) {
        this.str = str2;
    }

    public final int BsUTWEAMAI() {
        return this.pos;
    }

    public final boolean DxDJysLV5r() {
        return this.pos < this.str.length();
    }

    public final char HISPj7KHQ7() {
        if (this.pos < this.str.length()) {
            return this.str.charAt(this.pos);
        }
        return 0;
    }

    public final void R7N8DF4OVS() {
        this.pos++;
    }

    public final char Wja3o2vx62(int i) {
        if (i < this.str.length()) {
            return this.str.charAt(i);
        }
        return 0;
    }

    public final int eyd3OXAZgV(int i, String str2) {
        char Wja3o2vx62 = Wja3o2vx62(this.pos);
        int i2 = 0;
        boolean z = false;
        while ('0' <= Wja3o2vx62 && Wja3o2vx62 <= '9') {
            i2 = (i2 * 10) + (Wja3o2vx62 - '0');
            z = true;
            int i3 = this.pos + 1;
            this.pos = i3;
            Wja3o2vx62 = Wja3o2vx62(i3);
        }
        if (!z) {
            throw new XMPException(str2, 5);
        } else if (i2 > i) {
            return i;
        } else {
            if (i2 < 0) {
                return 0;
            }
            return i2;
        }
    }
}
