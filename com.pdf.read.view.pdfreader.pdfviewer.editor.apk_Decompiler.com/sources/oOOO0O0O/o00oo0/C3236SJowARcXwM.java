package oOOO0O0O.o00oo0;

import android.graphics.Color;
import android.graphics.Matrix;
import oOOO0O0O.o00oo0o.C3292eyd3OXAZgV;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;
import oOOO0O0O.o00ooO00.C3324Wja3o2vx62;
import oOOO0O0O.o0O0o.OyIbF7L6XB;

/* renamed from: oOOO0O0O.o00oo0.SJowARcXwM  reason: case insensitive filesystem */
public final class C3236SJowARcXwM implements C3219HISPj7KHQ7 {
    private static final float AFTER_EFFECT_SOFTNESS_SCALE_FACTOR = 0.33f;
    private static final float DEG_TO_RAD = 0.017453292f;
    private final C3217BsUTWEAMAI color;
    private final C3234OyIbF7L6XB direction;
    private final C3234OyIbF7L6XB distance;
    private final C3292eyd3OXAZgV layer;
    private Matrix layerInvMatrix;
    private final C3219HISPj7KHQ7 listener;
    private final C3234OyIbF7L6XB opacity;
    private final C3234OyIbF7L6XB radius;

    public C3236SJowARcXwM(C3219HISPj7KHQ7 hISPj7KHQ7, C3292eyd3OXAZgV eyd3oxazgv, OyIbF7L6XB oyIbF7L6XB) {
        this.listener = hISPj7KHQ7;
        this.layer = eyd3oxazgv;
        C3217BsUTWEAMAI eyd3OXAZgV = oyIbF7L6XB.HISPj7KHQ7().eyd3OXAZgV();
        this.color = eyd3OXAZgV;
        eyd3OXAZgV.HISPj7KHQ7(this);
        eyd3oxazgv.SJowARcXwM(eyd3OXAZgV);
        C3234OyIbF7L6XB OooOOoo = oyIbF7L6XB.DxDJysLV5r().eyd3OXAZgV();
        this.opacity = OooOOoo;
        OooOOoo.HISPj7KHQ7(this);
        eyd3oxazgv.SJowARcXwM(OooOOoo);
        C3234OyIbF7L6XB OooOOoo2 = oyIbF7L6XB.Wja3o2vx62().eyd3OXAZgV();
        this.direction = OooOOoo2;
        OooOOoo2.HISPj7KHQ7(this);
        eyd3oxazgv.SJowARcXwM(OooOOoo2);
        C3234OyIbF7L6XB OooOOoo3 = oyIbF7L6XB.eyd3OXAZgV().eyd3OXAZgV();
        this.distance = OooOOoo3;
        OooOOoo3.HISPj7KHQ7(this);
        eyd3oxazgv.SJowARcXwM(OooOOoo3);
        C3234OyIbF7L6XB OooOOoo4 = oyIbF7L6XB.BsUTWEAMAI().eyd3OXAZgV();
        this.radius = OooOOoo4;
        OooOOoo4.HISPj7KHQ7(this);
        eyd3oxazgv.SJowARcXwM(OooOOoo4);
    }

    public final void BsUTWEAMAI(C3314eyd3OXAZgV eyd3oxazgv) {
        this.distance.OooO0OO(eyd3oxazgv);
    }

    public final void DxDJysLV5r(C3314eyd3OXAZgV eyd3oxazgv) {
        this.direction.OooO0OO(eyd3oxazgv);
    }

    public final void HISPj7KHQ7() {
        this.listener.HISPj7KHQ7();
    }

    public final void R7N8DF4OVS(C3314eyd3OXAZgV eyd3oxazgv) {
        if (eyd3oxazgv == null) {
            this.opacity.OooO0OO((C3314eyd3OXAZgV) null);
        } else {
            this.opacity.OooO0OO(new C3238cWbN6pumKk(eyd3oxazgv));
        }
    }

    public final C3324Wja3o2vx62 Wja3o2vx62(Matrix matrix, int i) {
        float OooO0o0 = this.direction.OooO0o0() * DEG_TO_RAD;
        float floatValue = ((Float) this.distance.R7N8DF4OVS()).floatValue();
        double d = (double) OooO0o0;
        float sin = ((float) Math.sin(d)) * floatValue;
        float cos = ((float) Math.cos(d + 3.141592653589793d)) * floatValue;
        float floatValue2 = ((Float) this.radius.R7N8DF4OVS()).floatValue();
        int intValue = ((Integer) this.color.R7N8DF4OVS()).intValue();
        C3324Wja3o2vx62 wja3o2vx62 = new C3324Wja3o2vx62(floatValue2 * AFTER_EFFECT_SOFTNESS_SCALE_FACTOR, sin, Color.argb(Math.round((((Float) this.opacity.R7N8DF4OVS()).floatValue() * ((float) i)) / 255.0f), Color.red(intValue), Color.green(intValue), Color.blue(intValue)), cos);
        wja3o2vx62.OooO00o(matrix);
        if (this.layerInvMatrix == null) {
            this.layerInvMatrix = new Matrix();
        }
        this.layer.DxDJysLV5r.R7N8DF4OVS().invert(this.layerInvMatrix);
        wja3o2vx62.OooO00o(this.layerInvMatrix);
        return wja3o2vx62;
    }

    public final void cWbN6pumKk(C3314eyd3OXAZgV eyd3oxazgv) {
        this.radius.OooO0OO(eyd3oxazgv);
    }

    public final void eyd3OXAZgV(C3314eyd3OXAZgV eyd3oxazgv) {
        this.color.OooO0OO(eyd3oxazgv);
    }
}
