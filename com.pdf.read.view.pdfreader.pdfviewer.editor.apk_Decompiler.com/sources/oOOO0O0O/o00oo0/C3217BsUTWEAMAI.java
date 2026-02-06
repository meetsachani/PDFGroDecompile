package oOOO0O0O.o00oo0;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00OO0o.C2264OooO0o0;
import oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV;
import oOOO0O0O.o00ooO0.C3312HISPj7KHQ7;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00oo0.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C3217BsUTWEAMAI {
    public final ArrayList HISPj7KHQ7 = new ArrayList(1);
    public float Wja3o2vx62 = 0.0f;
    private float cachedEndProgress = -1.0f;
    private Object cachedGetValue = null;
    private float cachedStartDelayProgress = -1.0f;
    public C3314eyd3OXAZgV eyd3OXAZgV;
    private boolean isDiscrete = false;
    private final C3237Wja3o2vx62 keyframesWrapper;

    public C3217BsUTWEAMAI(List list) {
        C3237Wja3o2vx62 wja3o2vx62;
        if (list.isEmpty()) {
            wja3o2vx62 = new C2264OooO0o0(17);
        } else {
            wja3o2vx62 = list.size() == 1 ? new C3218DxDJysLV5r(list) : new C3239eyd3OXAZgV(list);
        }
        this.keyframesWrapper = wja3o2vx62;
    }

    public final float BsUTWEAMAI() {
        if (this.isDiscrete) {
            return 0.0f;
        }
        C3312HISPj7KHQ7 Wja3o2vx622 = Wja3o2vx62();
        if (Wja3o2vx622.cWbN6pumKk()) {
            return 0.0f;
        }
        return (this.Wja3o2vx62 - Wja3o2vx622.DxDJysLV5r()) / (Wja3o2vx622.HISPj7KHQ7() - Wja3o2vx622.DxDJysLV5r());
    }

    public final float DxDJysLV5r() {
        Interpolator interpolator;
        C3312HISPj7KHQ7 Wja3o2vx622 = Wja3o2vx62();
        if (Wja3o2vx622 == null || Wja3o2vx622.cWbN6pumKk() || (interpolator = Wja3o2vx622.eyd3OXAZgV) == null) {
            return 0.0f;
        }
        return interpolator.getInterpolation(BsUTWEAMAI());
    }

    public final void HISPj7KHQ7(C3219HISPj7KHQ7 hISPj7KHQ7) {
        this.HISPj7KHQ7.add(hISPj7KHQ7);
    }

    public final void OooO00o() {
        this.isDiscrete = true;
    }

    public void OooO0O0(float f) {
        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.HISPj7KHQ7("BaseKeyframeAnimation#setProgress");
        }
        if (!this.keyframesWrapper.isEmpty()) {
            if (this.cachedStartDelayProgress == -1.0f) {
                this.cachedStartDelayProgress = this.keyframesWrapper.OooOO0();
            }
            float f2 = this.cachedStartDelayProgress;
            if (f < f2) {
                if (f2 == -1.0f) {
                    this.cachedStartDelayProgress = this.keyframesWrapper.OooOO0();
                }
                f = this.cachedStartDelayProgress;
            } else if (f > eyd3OXAZgV()) {
                f = eyd3OXAZgV();
            }
            if (f != this.Wja3o2vx62) {
                this.Wja3o2vx62 = f;
                if (this.keyframesWrapper.OooO0oO(f)) {
                    OyIbF7L6XB();
                }
                if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                    C3204eyd3OXAZgV.Wja3o2vx62("BaseKeyframeAnimation#setProgress");
                }
            } else if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                C3204eyd3OXAZgV.Wja3o2vx62("BaseKeyframeAnimation#setProgress");
            }
        } else if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.Wja3o2vx62("BaseKeyframeAnimation#setProgress");
        }
    }

    public final void OooO0OO(C3314eyd3OXAZgV eyd3oxazgv) {
        C3314eyd3OXAZgV eyd3oxazgv2 = this.eyd3OXAZgV;
        if (eyd3oxazgv2 != null) {
            eyd3oxazgv2.eyd3OXAZgV((C3217BsUTWEAMAI) null);
        }
        this.eyd3OXAZgV = eyd3oxazgv;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.eyd3OXAZgV(this);
        }
    }

    public boolean OooO0Oo() {
        return false;
    }

    public void OyIbF7L6XB() {
        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.HISPj7KHQ7("BaseKeyframeAnimation#notifyListeners");
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.HISPj7KHQ7;
            if (i >= arrayList.size()) {
                break;
            }
            ((C3219HISPj7KHQ7) arrayList.get(i)).HISPj7KHQ7();
            i++;
        }
        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.Wja3o2vx62("BaseKeyframeAnimation#notifyListeners");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0021, code lost:
        r3 = r1.BsUTWEAMAI;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object R7N8DF4OVS() {
        /*
            r4 = this;
            float r0 = r4.BsUTWEAMAI()
            oOOO0O0O.o00ooO0.eyd3OXAZgV r1 = r4.eyd3OXAZgV
            if (r1 != 0) goto L_0x0019
            oOOO0O0O.o00oo0.Wja3o2vx62 r1 = r4.keyframesWrapper
            boolean r1 = r1.OooO0Oo(r0)
            if (r1 == 0) goto L_0x0019
            boolean r1 = r4.OooO0Oo()
            if (r1 != 0) goto L_0x0019
            java.lang.Object r0 = r4.cachedGetValue
            return r0
        L_0x0019:
            oOOO0O0O.o00ooO0.HISPj7KHQ7 r1 = r4.Wja3o2vx62()
            android.view.animation.Interpolator r2 = r1.DxDJysLV5r
            if (r2 == 0) goto L_0x0032
            android.view.animation.Interpolator r3 = r1.BsUTWEAMAI
            if (r3 == 0) goto L_0x0032
            float r2 = r2.getInterpolation(r0)
            float r3 = r3.getInterpolation(r0)
            java.lang.Object r0 = r4.SJowARcXwM(r1, r0, r2, r3)
            goto L_0x003a
        L_0x0032:
            float r0 = r4.DxDJysLV5r()
            java.lang.Object r0 = r4.cWbN6pumKk(r1, r0)
        L_0x003a:
            r4.cachedGetValue = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oo0.C3217BsUTWEAMAI.R7N8DF4OVS():java.lang.Object");
    }

    public Object SJowARcXwM(C3312HISPj7KHQ7 hISPj7KHQ7, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public final C3312HISPj7KHQ7 Wja3o2vx62() {
        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.HISPj7KHQ7("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        C3312HISPj7KHQ7 OooO0o0 = this.keyframesWrapper.OooO0o0();
        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.Wja3o2vx62("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        return OooO0o0;
    }

    public abstract Object cWbN6pumKk(C3312HISPj7KHQ7 hISPj7KHQ7, float f);

    public float eyd3OXAZgV() {
        if (this.cachedEndProgress == -1.0f) {
            this.cachedEndProgress = this.keyframesWrapper.OooOOOo();
        }
        return this.cachedEndProgress;
    }
}
