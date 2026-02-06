package oOOO0O0O.o00oo0;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;
import oOOO0O0O.o00ooO0.C3312HISPj7KHQ7;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00oo0.OooOO0  reason: case insensitive filesystem */
public final class C3229OooOO0 extends C3217BsUTWEAMAI {
    public C3314eyd3OXAZgV BsUTWEAMAI;
    public C3314eyd3OXAZgV DxDJysLV5r;
    private final PointF point = new PointF();
    private final PointF pointWithCallbackValues = new PointF();
    private final C3217BsUTWEAMAI xAnimation;
    private final C3217BsUTWEAMAI yAnimation;

    public C3229OooOO0(C3234OyIbF7L6XB oyIbF7L6XB, C3234OyIbF7L6XB oyIbF7L6XB2) {
        super(Collections.emptyList());
        this.xAnimation = oyIbF7L6XB;
        this.yAnimation = oyIbF7L6XB2;
        OooO0O0(this.Wja3o2vx62);
    }

    public final void OooO0O0(float f) {
        this.xAnimation.OooO0O0(f);
        this.yAnimation.OooO0O0(f);
        this.point.set(((Float) this.xAnimation.R7N8DF4OVS()).floatValue(), ((Float) this.yAnimation.R7N8DF4OVS()).floatValue());
        int i = 0;
        while (true) {
            ArrayList arrayList = this.HISPj7KHQ7;
            if (i < arrayList.size()) {
                ((C3219HISPj7KHQ7) arrayList.get(i)).HISPj7KHQ7();
                i++;
            } else {
                return;
            }
        }
    }

    public final PointF OooO0o0() {
        Float f;
        C3312HISPj7KHQ7 Wja3o2vx62;
        C3312HISPj7KHQ7 Wja3o2vx622;
        Float f2 = null;
        if (this.DxDJysLV5r == null || (Wja3o2vx622 = this.xAnimation.Wja3o2vx62()) == null) {
            f = null;
        } else {
            Float f3 = Wja3o2vx622.cWbN6pumKk;
            C3314eyd3OXAZgV eyd3oxazgv = this.DxDJysLV5r;
            float f4 = Wja3o2vx622.R7N8DF4OVS;
            f = (Float) eyd3oxazgv.Wja3o2vx62(f4, f3 == null ? f4 : f3.floatValue(), (Float) Wja3o2vx622.HISPj7KHQ7, (Float) Wja3o2vx622.Wja3o2vx62, this.xAnimation.DxDJysLV5r(), this.xAnimation.BsUTWEAMAI(), this.xAnimation.Wja3o2vx62);
        }
        if (!(this.BsUTWEAMAI == null || (Wja3o2vx62 = this.yAnimation.Wja3o2vx62()) == null)) {
            Float f5 = Wja3o2vx62.cWbN6pumKk;
            C3314eyd3OXAZgV eyd3oxazgv2 = this.BsUTWEAMAI;
            float f6 = Wja3o2vx62.R7N8DF4OVS;
            f2 = (Float) eyd3oxazgv2.Wja3o2vx62(f6, f5 == null ? f6 : f5.floatValue(), (Float) Wja3o2vx62.HISPj7KHQ7, (Float) Wja3o2vx62.Wja3o2vx62, this.yAnimation.DxDJysLV5r(), this.yAnimation.BsUTWEAMAI(), this.yAnimation.Wja3o2vx62);
        }
        if (f == null) {
            this.pointWithCallbackValues.set(this.point.x, 0.0f);
        } else {
            this.pointWithCallbackValues.set(f.floatValue(), 0.0f);
        }
        if (f2 == null) {
            PointF pointF = this.pointWithCallbackValues;
            pointF.set(pointF.x, this.point.y);
        } else {
            PointF pointF2 = this.pointWithCallbackValues;
            pointF2.set(pointF2.x, f2.floatValue());
        }
        return this.pointWithCallbackValues;
    }

    public final Object R7N8DF4OVS() {
        return OooO0o0();
    }

    public final /* bridge */ /* synthetic */ Object cWbN6pumKk(C3312HISPj7KHQ7 hISPj7KHQ7, float f) {
        return OooO0o0();
    }
}
