package oOOO0O0O.o0o0O0O;

import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.vungle.ads.internal.protos.Sdk$SDKError;

/* renamed from: oOOO0O0O.o0o0O0O.R7N8DF4OVS  reason: case insensitive filesystem */
public class C6235R7N8DF4OVS {
    private static C6235R7N8DF4OVS[] symbols = {new C6235R7N8DF4OVS(3, 5, 8, 8, 1, 3, 5, false), new C6235R7N8DF4OVS(5, 7, 10, 10, 1, 5, 7, false), new C6235R7N8DF4OVS(5, 7, 16, 6, 1, 5, 7, true), new C6235R7N8DF4OVS(8, 10, 12, 12, 1, 8, 10, false), new C6235R7N8DF4OVS(10, 11, 14, 6, 2, 10, 11, true), new C6235R7N8DF4OVS(12, 12, 14, 14, 1, 12, 12, false), new C6235R7N8DF4OVS(16, 14, 24, 10, 1, 16, 14, true), new C6235R7N8DF4OVS(18, 14, 16, 16, 1, 18, 14, false), new C6235R7N8DF4OVS(22, 18, 18, 18, 1, 22, 18, false), new C6235R7N8DF4OVS(22, 18, 16, 10, 2, 22, 18, true), new C6235R7N8DF4OVS(30, 20, 20, 20, 1, 30, 20, false), new C6235R7N8DF4OVS(32, 24, 16, 14, 2, 32, 24, true), new C6235R7N8DF4OVS(36, 24, 22, 22, 1, 36, 24, false), new C6235R7N8DF4OVS(44, 28, 24, 24, 1, 44, 28, false), new C6235R7N8DF4OVS(49, 28, 22, 14, 2, 49, 28, true), new C6235R7N8DF4OVS(62, 36, 14, 14, 4, 62, 36, false), new C6235R7N8DF4OVS(86, 42, 16, 16, 4, 86, 42, false), new C6235R7N8DF4OVS(114, 48, 18, 18, 4, 114, 48, false), new C6235R7N8DF4OVS(144, 56, 20, 20, 4, 144, 56, false), new C6235R7N8DF4OVS(174, 68, 22, 22, 4, 174, 68, false), new C6235R7N8DF4OVS(204, 84, 24, 24, 4, 102, 42, false), new C6235R7N8DF4OVS(280, 112, 14, 14, 16, 140, 56, false), new C6235R7N8DF4OVS(368, 144, 16, 16, 16, 92, 36, false), new C6235R7N8DF4OVS(456, PsExtractor.AUDIO_STREAM, 18, 18, 16, 114, 48, false), new C6235R7N8DF4OVS(576, 224, 20, 20, 16, 144, 56, false), new C6235R7N8DF4OVS(696, 272, 22, 22, 16, 174, 68, false), new C6235R7N8DF4OVS(816, 336, 24, 24, 16, Sdk$SDKError.Reason.PRIVACY_URL_ERROR_VALUE, 56, false), new C6235R7N8DF4OVS(1050, 408, 18, 18, 36, 175, 68, false), new C6235R7N8DF4OVS(1304, 496, 20, 20, 36, 163, 62, false), new C6235R7N8DF4OVS(1558, IronSourceError.ERROR_DO_BN_LOAD_DURING_SHOW, 22, 22, 36, -1, 62, false)};
    public final int HISPj7KHQ7;
    public final int Wja3o2vx62;
    private final int dataCapacity;
    private final int dataRegions;
    private final int errorCodewords;
    private final boolean rectangular;
    private final int rsBlockData;
    private final int rsBlockError;

    public C6235R7N8DF4OVS(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z) {
        this.rectangular = z;
        this.dataCapacity = i;
        this.errorCodewords = i2;
        this.HISPj7KHQ7 = i3;
        this.Wja3o2vx62 = i4;
        this.dataRegions = i5;
        this.rsBlockData = i6;
        this.rsBlockError = i7;
    }

    public static C6235R7N8DF4OVS SJowARcXwM(int i, SymbolShapeHint symbolShapeHint) {
        for (C6235R7N8DF4OVS r7n8df4ovs : symbols) {
            if ((symbolShapeHint != SymbolShapeHint.FORCE_SQUARE || !r7n8df4ovs.rectangular) && ((symbolShapeHint != SymbolShapeHint.FORCE_RECTANGLE || r7n8df4ovs.rectangular) && i <= r7n8df4ovs.dataCapacity)) {
                return r7n8df4ovs;
            }
        }
        throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: ".concat(String.valueOf(i)));
    }

    public final int BsUTWEAMAI() {
        int i = this.dataRegions;
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (!(i == 2 || i == 4)) {
                if (i == 16) {
                    return 4;
                }
                if (i == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i2;
    }

    public final int DxDJysLV5r() {
        return this.rsBlockError;
    }

    public final int HISPj7KHQ7() {
        return this.dataCapacity;
    }

    public int R7N8DF4OVS() {
        return this.dataCapacity / this.rsBlockData;
    }

    public int Wja3o2vx62(int i) {
        return this.rsBlockData;
    }

    public final int cWbN6pumKk() {
        int i = this.dataRegions;
        if (i == 1 || i == 2) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    public final int eyd3OXAZgV() {
        return this.errorCodewords;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.rectangular ? "Rectangular Symbol:" : "Square Symbol:");
        sb.append(" data region ");
        int i = this.HISPj7KHQ7;
        sb.append(i);
        sb.append('x');
        int i2 = this.Wja3o2vx62;
        sb.append(i2);
        sb.append(", symbol size ");
        sb.append((BsUTWEAMAI() * i) + (BsUTWEAMAI() << 1));
        sb.append('x');
        sb.append((cWbN6pumKk() * i2) + (cWbN6pumKk() << 1));
        sb.append(", symbol data size ");
        sb.append(BsUTWEAMAI() * i);
        sb.append('x');
        sb.append(cWbN6pumKk() * i2);
        sb.append(", codewords ");
        sb.append(this.dataCapacity);
        sb.append('+');
        sb.append(this.errorCodewords);
        return sb.toString();
    }
}
