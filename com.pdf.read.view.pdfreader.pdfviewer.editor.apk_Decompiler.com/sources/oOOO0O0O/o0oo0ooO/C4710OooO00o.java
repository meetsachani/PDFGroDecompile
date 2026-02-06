package oOOO0O0O.o0Oo0oOo;

import java.nio.FloatBuffer;
import oOOO0O0O.o0Oo0Oo.OooO;

/* renamed from: oOOO0O0O.o0Oo0oOo.OooO00o  reason: case insensitive filesystem */
public final class C4710OooO00o {
    /* access modifiers changed from: private */
    public final int drawMode;
    /* access modifiers changed from: private */
    public final FloatBuffer textureBuffer;
    /* access modifiers changed from: private */
    public final FloatBuffer vertexBuffer;
    /* access modifiers changed from: private */
    public final int vertexCount;

    public C4710OooO00o(C4722cWbN6pumKk cwbn6pumkk) {
        float[] fArr = cwbn6pumkk.eyd3OXAZgV;
        this.vertexCount = fArr.length / 3;
        this.vertexBuffer = OooO.eyd3OXAZgV(fArr);
        this.textureBuffer = OooO.eyd3OXAZgV(cwbn6pumkk.DxDJysLV5r);
        int i = cwbn6pumkk.Wja3o2vx62;
        if (i == 1) {
            this.drawMode = 5;
        } else if (i != 2) {
            this.drawMode = 4;
        } else {
            this.drawMode = 6;
        }
    }
}
