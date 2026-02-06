package oOOO0O0O.o00000o0;

/* renamed from: oOOO0O0O.o00000o0.cWbN6pumKk  reason: case insensitive filesystem */
public class C1133cWbN6pumKk {
    private final C1125DxDJysLV5r destination;
    private final int renderIntent;
    private final C1125DxDJysLV5r source;
    private final float[] transform;
    private final C1125DxDJysLV5r transformDestination;
    private final C1125DxDJysLV5r transformSource;

    public C1133cWbN6pumKk(C1125DxDJysLV5r dxDJysLV5r, C1125DxDJysLV5r dxDJysLV5r2, C1125DxDJysLV5r dxDJysLV5r3, C1125DxDJysLV5r dxDJysLV5r4, int i, float[] fArr) {
        this.source = dxDJysLV5r;
        this.destination = dxDJysLV5r2;
        this.transformSource = dxDJysLV5r3;
        this.transformDestination = dxDJysLV5r4;
        this.renderIntent = i;
        this.transform = fArr;
    }

    public void HISPj7KHQ7(float[] fArr) {
        float[] OyIbF7L6XB = this.transformSource.OyIbF7L6XB(fArr);
        float[] fArr2 = this.transform;
        if (fArr2 != null) {
            OyIbF7L6XB[0] = OyIbF7L6XB[0] * fArr2[0];
            OyIbF7L6XB[1] = OyIbF7L6XB[1] * fArr2[1];
            OyIbF7L6XB[2] = OyIbF7L6XB[2] * fArr2[2];
        }
        this.transformDestination.HISPj7KHQ7(OyIbF7L6XB);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1133cWbN6pumKk(oOOO0O0O.o00000o0.C1125DxDJysLV5r r12, oOOO0O0O.o00000o0.C1125DxDJysLV5r r13, int r14) {
        /*
            r11 = this;
            r0 = 2
            r1 = 1
            r2 = 0
            long r3 = r12.R7N8DF4OVS()
            long r5 = oOOO0O0O.o00000o0.C1134eyd3OXAZgV.Rgb
            boolean r3 = oOOO0O0O.o00000o0.C1134eyd3OXAZgV.DxDJysLV5r(r3, r5)
            if (r3 == 0) goto L_0x001b
            oOOO0O0O.o00000o0.OooO0Oo r3 = oOOO0O0O.o00000o0.C1131SJowARcXwM.Wja3o2vx62()
            oOOO0O0O.o00000o0.DxDJysLV5r r3 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.SJowARcXwM(r12, r3)
            r7 = r3
            goto L_0x001c
        L_0x001b:
            r7 = r12
        L_0x001c:
            long r3 = r13.R7N8DF4OVS()
            long r5 = oOOO0O0O.o00000o0.C1134eyd3OXAZgV.Rgb
            boolean r3 = oOOO0O0O.o00000o0.C1134eyd3OXAZgV.DxDJysLV5r(r3, r5)
            if (r3 == 0) goto L_0x0034
            oOOO0O0O.o00000o0.OooO0Oo r3 = oOOO0O0O.o00000o0.C1131SJowARcXwM.Wja3o2vx62()
            oOOO0O0O.o00000o0.DxDJysLV5r r3 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.SJowARcXwM(r13, r3)
            r8 = r3
            goto L_0x0035
        L_0x0034:
            r8 = r13
        L_0x0035:
            int r3 = oOOO0O0O.o00000o0.OooO0O0.Absolute
            r4 = 0
            if (r14 != r3) goto L_0x0058
            long r5 = r12.R7N8DF4OVS()
            long r9 = oOOO0O0O.o00000o0.C1134eyd3OXAZgV.Rgb
            boolean r3 = oOOO0O0O.o00000o0.C1134eyd3OXAZgV.DxDJysLV5r(r5, r9)
            long r5 = r13.R7N8DF4OVS()
            long r9 = oOOO0O0O.o00000o0.C1134eyd3OXAZgV.Rgb
            boolean r5 = oOOO0O0O.o00000o0.C1134eyd3OXAZgV.DxDJysLV5r(r5, r9)
            if (r3 == 0) goto L_0x005a
            if (r5 == 0) goto L_0x005a
        L_0x0058:
            r10 = r4
            goto L_0x009c
        L_0x005a:
            if (r3 != 0) goto L_0x005e
            if (r5 == 0) goto L_0x0058
        L_0x005e:
            if (r3 == 0) goto L_0x0062
            r4 = r12
            goto L_0x0063
        L_0x0062:
            r4 = r13
        L_0x0063:
            androidx.compose.ui.graphics.colorspace.Wja3o2vx62 r4 = (androidx.compose.ui.graphics.colorspace.Wja3o2vx62) r4
            if (r3 == 0) goto L_0x0070
            oOOO0O0O.o00000o0.OooO0Oo r3 = r4.OooO()
            float[] r3 = r3.eyd3OXAZgV()
            goto L_0x0074
        L_0x0070:
            float[] r3 = oOOO0O0O.o00000o0.C1131SJowARcXwM.eyd3OXAZgV()
        L_0x0074:
            if (r5 == 0) goto L_0x007f
            oOOO0O0O.o00000o0.OooO0Oo r4 = r4.OooO()
            float[] r4 = r4.eyd3OXAZgV()
            goto L_0x0083
        L_0x007f:
            float[] r4 = oOOO0O0O.o00000o0.C1131SJowARcXwM.eyd3OXAZgV()
        L_0x0083:
            r5 = r3[r2]
            r6 = r4[r2]
            float r5 = r5 / r6
            r6 = r3[r1]
            r9 = r4[r1]
            float r6 = r6 / r9
            r3 = r3[r0]
            r4 = r4[r0]
            float r3 = r3 / r4
            r4 = 3
            float[] r4 = new float[r4]
            r4[r2] = r5
            r4[r1] = r6
            r4[r0] = r3
            goto L_0x0058
        L_0x009c:
            r4 = r11
            r5 = r12
            r6 = r13
            r9 = r14
            r4.<init>(r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00000o0.C1133cWbN6pumKk.<init>(oOOO0O0O.o00000o0.DxDJysLV5r, oOOO0O0O.o00000o0.DxDJysLV5r, int):void");
    }
}
