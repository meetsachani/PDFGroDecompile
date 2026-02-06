package oOOO0O0O.o0oooO0;

import com.itextpdf.xmp.XMPException;

/* renamed from: oOOO0O0O.o0oooO0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C6849DxDJysLV5r extends C6851Wja3o2vx62 {
    private static final int ENCODING_MASK = 3;
    private static final int LITTLEENDIAN_BIT = 1;
    private static final int UTF16_BIT = 2;
    private int baseIndent = 0;
    private String indent = "  ";
    private String newline = "\n";
    private boolean omitVersionAttribute = false;
    private int padding = 2048;

    public final String OooO00o() {
        return this.indent;
    }

    public final String OooO0O0() {
        return this.newline;
    }

    public final boolean OooO0OO() {
        return this.omitVersionAttribute;
    }

    public final int OooO0Oo() {
        return this.padding;
    }

    public final void OooO0o0() {
        this.padding = 2000;
    }

    public final int OyIbF7L6XB() {
        return this.baseIndent;
    }

    public final int R7N8DF4OVS() {
        return 13168;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.o0oooO0.DxDJysLV5r, oOOO0O0O.o0oooO0.Wja3o2vx62, java.lang.Object] */
    public final Object clone() {
        try {
            ? wja3o2vx62 = new C6851Wja3o2vx62(BsUTWEAMAI());
            wja3o2vx62.padding = 2048;
            wja3o2vx62.newline = "\n";
            wja3o2vx62.indent = "  ";
            wja3o2vx62.baseIndent = 0;
            wja3o2vx62.omitVersionAttribute = false;
            wja3o2vx62.baseIndent = this.baseIndent;
            wja3o2vx62.indent = this.indent;
            wja3o2vx62.newline = this.newline;
            wja3o2vx62.padding = this.padding;
            return wja3o2vx62;
        } catch (XMPException unused) {
            return null;
        }
    }
}
