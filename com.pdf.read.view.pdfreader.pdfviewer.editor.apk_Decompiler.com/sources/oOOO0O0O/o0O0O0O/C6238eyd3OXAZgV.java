package oOOO0O0O.o0o0O0O;

import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.charset.StandardCharsets;
import oOOO0O0O.o0o00ooo.C6201HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0o0O0O.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C6238eyd3OXAZgV {
    public int HISPj7KHQ7;
    private final StringBuilder codewords;
    private C6201HISPj7KHQ7 maxSize;
    private C6201HISPj7KHQ7 minSize;
    private final String msg;
    private int newEncoding;
    private SymbolShapeHint shape;
    private int skipAtEnd;
    private C6235R7N8DF4OVS symbolInfo;

    public C6238eyd3OXAZgV(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb = new StringBuilder(bytes.length);
        int length = bytes.length;
        int i = 0;
        while (i < length) {
            char c = (char) (bytes[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            if (c != '?' || str.charAt(i) == '?') {
                sb.append(c);
                i++;
            } else {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
        }
        this.msg = sb.toString();
        this.shape = SymbolShapeHint.FORCE_NONE;
        this.codewords = new StringBuilder(str.length());
        this.newEncoding = -1;
    }

    public final int BsUTWEAMAI() {
        return this.newEncoding;
    }

    public final String DxDJysLV5r() {
        return this.msg;
    }

    public final int HISPj7KHQ7() {
        return this.codewords.length();
    }

    public final void OooO00o() {
        this.symbolInfo = null;
    }

    public final void OooO0O0() {
        this.skipAtEnd = 2;
    }

    public final void OooO0OO(SymbolShapeHint symbolShapeHint) {
        this.shape = symbolShapeHint;
    }

    public final void OooO0Oo(int i) {
        this.newEncoding = i;
    }

    public final void OooO0o(int i) {
        C6235R7N8DF4OVS r7n8df4ovs = this.symbolInfo;
        if (r7n8df4ovs == null || i > r7n8df4ovs.HISPj7KHQ7()) {
            this.symbolInfo = C6235R7N8DF4OVS.SJowARcXwM(i, this.shape);
        }
    }

    public final void OooO0o0() {
        OooO0o(this.codewords.length());
    }

    public final void OooO0oO(char c) {
        this.codewords.append(c);
    }

    public final void OooO0oo(String str) {
        this.codewords.append(str);
    }

    public final void OyIbF7L6XB() {
        this.newEncoding = -1;
    }

    public final int R7N8DF4OVS() {
        return (this.msg.length() - this.skipAtEnd) - this.HISPj7KHQ7;
    }

    public final boolean SJowARcXwM() {
        return this.HISPj7KHQ7 < this.msg.length() - this.skipAtEnd;
    }

    public final StringBuilder Wja3o2vx62() {
        return this.codewords;
    }

    public final C6235R7N8DF4OVS cWbN6pumKk() {
        return this.symbolInfo;
    }

    public final char eyd3OXAZgV() {
        return this.msg.charAt(this.HISPj7KHQ7);
    }
}
