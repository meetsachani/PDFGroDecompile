package oOOO0O0O.o0000oo0;

import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oo0.OooO0oo  reason: case insensitive filesystem */
public final class C1378OooO0oo {
    private int bufEnd = -1;
    private int bufStart = -1;
    private C1390SJowARcXwM buffer;
    private String text;

    public C1378OooO0oo(String str) {
        C8255OooO0o0.OooOOO0(str, "text");
        this.text = str;
    }

    public final char HISPj7KHQ7(int i) {
        C1390SJowARcXwM sJowARcXwM = this.buffer;
        if (sJowARcXwM == null) {
            return this.text.charAt(i);
        }
        if (i < this.bufStart) {
            return this.text.charAt(i);
        }
        int DxDJysLV5r = sJowARcXwM.DxDJysLV5r();
        int i2 = this.bufStart;
        return i < DxDJysLV5r + i2 ? sJowARcXwM.eyd3OXAZgV(i - i2) : this.text.charAt(i - ((DxDJysLV5r - this.bufEnd) + i2));
    }

    public final int Wja3o2vx62() {
        C1390SJowARcXwM sJowARcXwM = this.buffer;
        if (sJowARcXwM == null) {
            return this.text.length();
        }
        return sJowARcXwM.DxDJysLV5r() + (this.text.length() - (this.bufEnd - this.bufStart));
    }

    public final void eyd3OXAZgV(int i, int i2, String str) {
        C8255OooO0o0.OooOOO0(str, "text");
        C1390SJowARcXwM sJowARcXwM = this.buffer;
        if (sJowARcXwM == null) {
            int max = Math.max(255, str.length() + 128);
            char[] cArr = new char[max];
            int min = Math.min(i, 64);
            int min2 = Math.min(this.text.length() - i2, 64);
            int i3 = i - min;
            DxDJysLV5r.OooOoo(this.text, cArr, 0, i3, i);
            int i4 = max - min2;
            int i5 = min2 + i2;
            DxDJysLV5r.OooOoo(this.text, cArr, i4, i2, i5);
            DxDJysLV5r.OooOoo(str, cArr, min, 0, str.length());
            this.buffer = new C1390SJowARcXwM(cArr, str.length() + min, i4);
            this.bufStart = i3;
            this.bufEnd = i5;
            return;
        }
        int i6 = this.bufStart;
        int i7 = i - i6;
        int i8 = i2 - i6;
        if (i7 < 0 || i8 > sJowARcXwM.DxDJysLV5r()) {
            this.text = toString();
            this.buffer = null;
            this.bufStart = -1;
            this.bufEnd = -1;
            eyd3OXAZgV(i, i2, str);
            return;
        }
        sJowARcXwM.BsUTWEAMAI(i7, i8, str);
    }

    public final String toString() {
        C1390SJowARcXwM sJowARcXwM = this.buffer;
        if (sJowARcXwM == null) {
            return this.text;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.text, 0, this.bufStart);
        sJowARcXwM.HISPj7KHQ7(sb);
        String str = this.text;
        sb.append(str, this.bufEnd, str.length());
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "sb.toString()");
        return sb2;
    }
}
