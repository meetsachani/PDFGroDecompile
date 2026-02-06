package oOOO0O0O.o00000Oo;

import android.graphics.Shader;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00000Oo.Oooo0OO  reason: case insensitive filesystem */
public abstract class C1112Oooo0OO extends C1089OooO0Oo {
    private long createdSize = R7N8DF4OVS.Unspecified;
    private Shader internalShader;

    public final void HISPj7KHQ7(float f, long j, OooOo oooOo) {
        Shader shader = this.internalShader;
        if (shader == null || !R7N8DF4OVS.DxDJysLV5r(this.createdSize, j)) {
            shader = ((C1090OooO0o0) this).HISPj7KHQ7;
            this.internalShader = shader;
            this.createdSize = j;
        }
        C1086BsUTWEAMAI bsUTWEAMAI = (C1086BsUTWEAMAI) oooOo;
        if (!OooOO0O.OooO00o(bsUTWEAMAI.DxDJysLV5r(), OooOO0O.Black)) {
            bsUTWEAMAI.OooO0o0(OooOO0O.Black);
        }
        if (!C8255OooO0o0.OooO0o(bsUTWEAMAI.cWbN6pumKk(), shader)) {
            bsUTWEAMAI.OooO(shader);
        }
        if (bsUTWEAMAI.Wja3o2vx62() != f) {
            bsUTWEAMAI.OooO0OO(f);
        }
    }
}
