package androidx.compose.ui.graphics.painter;

import androidx.compose.ui.unit.LayoutDirection;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000Oo.C1086BsUTWEAMAI;
import oOOO0O0O.o00000Oo.C1093OooOO0o;
import oOOO0O0O.o00000Oo.OooO0o;
import oOOO0O0O.o00000Oo.OooOo;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o0000Ooo.C1287Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class HISPj7KHQ7 {
    private float alpha = 1.0f;
    private C1093OooOO0o colorFilter;
    private final Function1<C1286SJowARcXwM, Unit> drawLambda = new Painter$drawLambda$1(this);
    private OooOo layerPaint;
    private LayoutDirection layoutDirection = LayoutDirection.Ltr;
    private boolean useLayer;

    public abstract void BsUTWEAMAI(C1093OooOO0o oooOO0o);

    public abstract void OyIbF7L6XB(C1286SJowARcXwM sJowARcXwM);

    public void R7N8DF4OVS(LayoutDirection layoutDirection2) {
        C8255OooO0o0.OooOOO0(layoutDirection2, "layoutDirection");
    }

    public abstract long SJowARcXwM();

    public final void cWbN6pumKk(C1286SJowARcXwM sJowARcXwM, long j, float f, C1093OooOO0o oooOO0o) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "$this$draw");
        if (this.alpha != f) {
            eyd3OXAZgV(f);
            this.alpha = f;
        }
        if (!C8255OooO0o0.OooO0o(this.colorFilter, oooOO0o)) {
            BsUTWEAMAI(oooOO0o);
            this.colorFilter = oooOO0o;
        }
        LayoutDirection layoutDirection2 = sJowARcXwM.getLayoutDirection();
        if (this.layoutDirection != layoutDirection2) {
            R7N8DF4OVS(layoutDirection2);
            this.layoutDirection = layoutDirection2;
        }
        float cWbN6pumKk = R7N8DF4OVS.cWbN6pumKk(sJowARcXwM.SJowARcXwM()) - R7N8DF4OVS.cWbN6pumKk(j);
        float BsUTWEAMAI = R7N8DF4OVS.BsUTWEAMAI(sJowARcXwM.SJowARcXwM()) - R7N8DF4OVS.BsUTWEAMAI(j);
        ((eyd3OXAZgV) ((C1287Wja3o2vx62) sJowARcXwM.OoooO0()).eyd3OXAZgV()).OooOOO0(0.0f, 0.0f, cWbN6pumKk, BsUTWEAMAI);
        if (f > 0.0f && R7N8DF4OVS.cWbN6pumKk(j) > 0.0f && R7N8DF4OVS.BsUTWEAMAI(j) > 0.0f) {
            if (this.useLayer) {
                DxDJysLV5r Wja3o2vx62 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.Wja3o2vx62(oOOO0O0O.o00000OO.eyd3OXAZgV.Zero, oOOO0O0O.o00O00O.HISPj7KHQ7.SJowARcXwM(R7N8DF4OVS.cWbN6pumKk(j), R7N8DF4OVS.BsUTWEAMAI(j)));
                OooO0o HISPj7KHQ7 = ((C1287Wja3o2vx62) sJowARcXwM.OoooO0()).HISPj7KHQ7();
                OooOo oooOo = this.layerPaint;
                if (oooOo == null) {
                    oooOo = new C1086BsUTWEAMAI();
                    this.layerPaint = oooOo;
                }
                try {
                    HISPj7KHQ7.OooO(Wja3o2vx62, oooOo);
                    OyIbF7L6XB(sJowARcXwM);
                } finally {
                    HISPj7KHQ7.OyIbF7L6XB();
                }
            } else {
                OyIbF7L6XB(sJowARcXwM);
            }
        }
        ((eyd3OXAZgV) ((C1287Wja3o2vx62) sJowARcXwM.OoooO0()).eyd3OXAZgV()).OooOOO0(-0.0f, -0.0f, -cWbN6pumKk, -BsUTWEAMAI);
    }

    public abstract void eyd3OXAZgV(float f);
}
