package oOOO0O0O.o00oo00O;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import com.airbnb.lottie.Wja3o2vx62;
import oOOO0O0O.o00oOoo0.C3191OooOOOo;
import oOOO0O0O.o00oOooo.C3211HISPj7KHQ7;
import oOOO0O0O.o00oo0.C3217BsUTWEAMAI;
import oOOO0O0O.o00oo0.C3232OooOOO;
import oOOO0O0O.o00oo0.C3235R7N8DF4OVS;
import oOOO0O0O.o00oo0o.C3292eyd3OXAZgV;
import oOOO0O0O.o00oo0o0.C3299OooO0oo;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;
import oOOO0O0O.o00ooO00.C3324Wja3o2vx62;

public final class OooOOO0 extends C3252Wja3o2vx62 {
    private final C3217BsUTWEAMAI colorAnimation;
    private C3217BsUTWEAMAI colorFilterAnimation;
    private final boolean hidden;
    private final C3292eyd3OXAZgV layer;
    private final String name;

    public OooOOO0(Wja3o2vx62 wja3o2vx62, C3292eyd3OXAZgV eyd3oxazgv, C3299OooO0oo oooO0oo) {
        super(wja3o2vx62, eyd3oxazgv, oooO0oo.Wja3o2vx62().toPaintCap(), oooO0oo.BsUTWEAMAI().toPaintJoin(), oooO0oo.cWbN6pumKk(), oooO0oo.OyIbF7L6XB(), oooO0oo.OooO00o(), oooO0oo.R7N8DF4OVS(), oooO0oo.DxDJysLV5r());
        this.layer = eyd3oxazgv;
        this.name = oooO0oo.SJowARcXwM();
        this.hidden = oooO0oo.OooO0O0();
        C3217BsUTWEAMAI eyd3OXAZgV = oooO0oo.eyd3OXAZgV().eyd3OXAZgV();
        this.colorAnimation = eyd3OXAZgV;
        eyd3OXAZgV.HISPj7KHQ7(this);
        eyd3oxazgv.SJowARcXwM(eyd3OXAZgV);
    }

    public final void cWbN6pumKk(Canvas canvas, Matrix matrix, int i, C3324Wja3o2vx62 wja3o2vx62) {
        if (!this.hidden) {
            C3235R7N8DF4OVS r7n8df4ovs = (C3235R7N8DF4OVS) this.colorAnimation;
            int OooO0o0 = r7n8df4ovs.OooO0o0(r7n8df4ovs.Wja3o2vx62(), r7n8df4ovs.DxDJysLV5r());
            C3211HISPj7KHQ7 hISPj7KHQ7 = this.Wja3o2vx62;
            hISPj7KHQ7.setColor(OooO0o0);
            C3217BsUTWEAMAI bsUTWEAMAI = this.colorFilterAnimation;
            if (bsUTWEAMAI != null) {
                hISPj7KHQ7.setColorFilter((ColorFilter) bsUTWEAMAI.R7N8DF4OVS());
            }
            super.cWbN6pumKk(canvas, matrix, i, wja3o2vx62);
        }
    }

    public final void eyd3OXAZgV(Object obj, C3314eyd3OXAZgV eyd3oxazgv) {
        super.eyd3OXAZgV(obj, eyd3oxazgv);
        PointF pointF = C3191OooOOOo.HISPj7KHQ7;
        if (obj == 2) {
            this.colorAnimation.OooO0OO(eyd3oxazgv);
        } else if (obj == C3191OooOOOo.OooOo0o) {
            C3217BsUTWEAMAI bsUTWEAMAI = this.colorFilterAnimation;
            if (bsUTWEAMAI != null) {
                this.layer.OooO0o0(bsUTWEAMAI);
            }
            if (eyd3oxazgv == null) {
                this.colorFilterAnimation = null;
                return;
            }
            C3232OooOOO oooOOO = new C3232OooOOO((Object) null, eyd3oxazgv);
            this.colorFilterAnimation = oooOOO;
            oooOOO.HISPj7KHQ7(this);
            this.layer.SJowARcXwM(this.colorAnimation);
        }
    }

    public final String getName() {
        return this.name;
    }
}
