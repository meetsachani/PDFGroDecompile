package oOOO0O0O.o0ooo;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import oOOO0O0O.oO0Oo.eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0ooo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C6813cWbN6pumKk {
    private ErrorCorrectionLevel ecLevel;
    private int maskPattern = -1;
    private C6812Wja3o2vx62 matrix;
    private Mode mode;
    private eyd3OXAZgV version;

    public final void BsUTWEAMAI(Mode mode2) {
        this.mode = mode2;
    }

    public final void DxDJysLV5r(C6812Wja3o2vx62 wja3o2vx62) {
        this.matrix = wja3o2vx62;
    }

    public final C6812Wja3o2vx62 HISPj7KHQ7() {
        return this.matrix;
    }

    public final void R7N8DF4OVS(eyd3OXAZgV eyd3oxazgv) {
        this.version = eyd3oxazgv;
    }

    public final void Wja3o2vx62(ErrorCorrectionLevel errorCorrectionLevel) {
        this.ecLevel = errorCorrectionLevel;
    }

    public final void eyd3OXAZgV(int i) {
        this.maskPattern = i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n mode: ");
        sb.append(this.mode);
        sb.append("\n ecLevel: ");
        sb.append(this.ecLevel);
        sb.append("\n version: ");
        sb.append(this.version);
        sb.append("\n maskPattern: ");
        sb.append(this.maskPattern);
        if (this.matrix == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.matrix);
        }
        sb.append(">>\n");
        return sb.toString();
    }
}
