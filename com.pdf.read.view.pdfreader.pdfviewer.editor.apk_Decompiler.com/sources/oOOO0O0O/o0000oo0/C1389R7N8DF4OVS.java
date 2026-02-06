package oOOO0O0O.o0000oo0;

import java.util.List;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o0000o0O.DxDJysLV5r;
import oOOO0O0O.o0000o0O.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0000oo0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C1389R7N8DF4OVS {
    private int compositionEnd = -1;
    private int compositionStart = -1;
    private final C1378OooO0oo gapBuffer;
    private int selectionEnd;
    private int selectionStart;

    public C1389R7N8DF4OVS(DxDJysLV5r dxDJysLV5r, long j) {
        this.gapBuffer = new C1378OooO0oo(dxDJysLV5r.BsUTWEAMAI());
        this.selectionStart = OooOOO0.BsUTWEAMAI(j);
        this.selectionEnd = OooOOO0.DxDJysLV5r(j);
        int BsUTWEAMAI = OooOOO0.BsUTWEAMAI(j);
        int DxDJysLV5r = OooOOO0.DxDJysLV5r(j);
        if (BsUTWEAMAI < 0 || BsUTWEAMAI > dxDJysLV5r.length()) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(BsUTWEAMAI, "start (", ") offset is outside of text region ");
            OooOO0.append(dxDJysLV5r.length());
            throw new IndexOutOfBoundsException(OooOO0.toString());
        } else if (DxDJysLV5r < 0 || DxDJysLV5r > dxDJysLV5r.length()) {
            StringBuilder OooOO02 = C2371HISPj7KHQ7.OooOO0(DxDJysLV5r, "end (", ") offset is outside of text region ");
            OooOO02.append(dxDJysLV5r.length());
            throw new IndexOutOfBoundsException(OooOO02.toString());
        } else if (BsUTWEAMAI > DxDJysLV5r) {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.eyd3OXAZgV(BsUTWEAMAI, DxDJysLV5r, "Do not set reversed range: ", " > "));
        }
    }

    public final int BsUTWEAMAI() {
        return this.compositionEnd;
    }

    public final OooOOO0 DxDJysLV5r() {
        if (OooO0OO()) {
            return new OooOOO0(C8368OooOo0o.OooO0o0(this.compositionStart, this.compositionEnd));
        }
        return null;
    }

    public final void HISPj7KHQ7() {
        this.compositionStart = -1;
        this.compositionEnd = -1;
    }

    public final int OooO00o() {
        return this.selectionEnd;
    }

    public final int OooO0O0() {
        return this.selectionStart;
    }

    public final boolean OooO0OO() {
        return this.compositionStart != -1;
    }

    public final void OooO0Oo(int i, int i2, String str) {
        C8255OooO0o0.OooOOO0(str, "text");
        if (i < 0 || i > this.gapBuffer.Wja3o2vx62()) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "start (", ") offset is outside of text region ");
            OooOO0.append(this.gapBuffer.Wja3o2vx62());
            throw new IndexOutOfBoundsException(OooOO0.toString());
        } else if (i2 < 0 || i2 > this.gapBuffer.Wja3o2vx62()) {
            StringBuilder OooOO02 = C2371HISPj7KHQ7.OooOO0(i2, "end (", ") offset is outside of text region ");
            OooOO02.append(this.gapBuffer.Wja3o2vx62());
            throw new IndexOutOfBoundsException(OooOO02.toString());
        } else if (i <= i2) {
            this.gapBuffer.eyd3OXAZgV(i, i2, str);
            this.selectionStart = str.length() + i;
            this.selectionEnd = str.length() + i;
            this.compositionStart = -1;
            this.compositionEnd = -1;
        } else {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.eyd3OXAZgV(i, i2, "Do not set reversed range: ", " > "));
        }
    }

    public final void OooO0o(int i, int i2) {
        if (i < 0 || i > this.gapBuffer.Wja3o2vx62()) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "start (", ") offset is outside of text region ");
            OooOO0.append(this.gapBuffer.Wja3o2vx62());
            throw new IndexOutOfBoundsException(OooOO0.toString());
        } else if (i2 < 0 || i2 > this.gapBuffer.Wja3o2vx62()) {
            StringBuilder OooOO02 = C2371HISPj7KHQ7.OooOO0(i2, "end (", ") offset is outside of text region ");
            OooOO02.append(this.gapBuffer.Wja3o2vx62());
            throw new IndexOutOfBoundsException(OooOO02.toString());
        } else if (i <= i2) {
            this.selectionStart = i;
            this.selectionEnd = i2;
        } else {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.eyd3OXAZgV(i, i2, "Do not set reversed range: ", " > "));
        }
    }

    public final void OooO0o0(int i, int i2) {
        if (i < 0 || i > this.gapBuffer.Wja3o2vx62()) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "start (", ") offset is outside of text region ");
            OooOO0.append(this.gapBuffer.Wja3o2vx62());
            throw new IndexOutOfBoundsException(OooOO0.toString());
        } else if (i2 < 0 || i2 > this.gapBuffer.Wja3o2vx62()) {
            StringBuilder OooOO02 = C2371HISPj7KHQ7.OooOO0(i2, "end (", ") offset is outside of text region ");
            OooOO02.append(this.gapBuffer.Wja3o2vx62());
            throw new IndexOutOfBoundsException(OooOO02.toString());
        } else if (i < i2) {
            this.compositionStart = i;
            this.compositionEnd = i2;
        } else {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.eyd3OXAZgV(i, i2, "Do not set reversed or empty range: ", " > "));
        }
    }

    public final DxDJysLV5r OooO0oO() {
        return new DxDJysLV5r(this.gapBuffer.toString(), (List) null, 6);
    }

    public final long OyIbF7L6XB() {
        return C8368OooOo0o.OooO0o0(this.selectionStart, this.selectionEnd);
    }

    public final int R7N8DF4OVS() {
        return this.compositionStart;
    }

    public final int SJowARcXwM() {
        return this.gapBuffer.Wja3o2vx62();
    }

    public final void Wja3o2vx62(int i, int i2) {
        long OooO0o0 = C8368OooOo0o.OooO0o0(i, i2);
        this.gapBuffer.eyd3OXAZgV(i, i2, "");
        long OooOo = eyd3OXAZgV.OooOo(C8368OooOo0o.OooO0o0(this.selectionStart, this.selectionEnd), OooO0o0);
        this.selectionStart = OooOOO0.BsUTWEAMAI(OooOo);
        this.selectionEnd = OooOOO0.DxDJysLV5r(OooOo);
        if (OooO0OO()) {
            long OooOo2 = eyd3OXAZgV.OooOo(C8368OooOo0o.OooO0o0(this.compositionStart, this.compositionEnd), OooO0o0);
            if (OooOOO0.eyd3OXAZgV(OooOo2)) {
                HISPj7KHQ7();
                return;
            }
            this.compositionStart = OooOOO0.BsUTWEAMAI(OooOo2);
            this.compositionEnd = OooOOO0.DxDJysLV5r(OooOo2);
        }
    }

    public final int cWbN6pumKk() {
        int i = this.selectionStart;
        int i2 = this.selectionEnd;
        if (i == i2) {
            return i2;
        }
        return -1;
    }

    public final char eyd3OXAZgV(int i) {
        return this.gapBuffer.HISPj7KHQ7(i);
    }

    public final String toString() {
        return this.gapBuffer.toString();
    }
}
