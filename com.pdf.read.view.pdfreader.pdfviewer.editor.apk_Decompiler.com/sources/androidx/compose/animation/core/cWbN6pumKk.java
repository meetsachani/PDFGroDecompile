package androidx.compose.animation.core;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.snapshots.DxDJysLV5r;
import java.util.ListIterator;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.Ooooo00.C0853OooOo0;
import oOOO0O0O.Ooooo00.C0862OooOooO;
import oOOO0O0O.Ooooo00.C0863OooOooo;
import oOOO0O0O.Ooooo00.Oooo000;
import oOOO0O0O.o000000.OooOOO;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class cWbN6pumKk {
    /* access modifiers changed from: private */
    public final DxDJysLV5r _animations = new DxDJysLV5r();
    /* access modifiers changed from: private */
    public final DxDJysLV5r _transitions = new DxDJysLV5r();
    private final C3036Oooo0oO isSeeking$delegate;
    private final String label;
    private long lastSeekedTimeNanos;
    private final C3036Oooo0oO playTimeNanos$delegate;
    private final C3036Oooo0oO segment$delegate;
    private final C3036Oooo0oO startTimeNanos$delegate;
    private final C3036Oooo0oO targetState$delegate;
    private final o00000O totalDurationNanos$delegate;
    private final C0853OooOo0 transitionState;
    private final C3036Oooo0oO updateChildrenNeeded$delegate;

    public cWbN6pumKk(C0853OooOo0 oooOo0, String str) {
        C8255OooO0o0.OooOOO0(oooOo0, "transitionState");
        this.transitionState = oooOo0;
        this.label = str;
        Object HISPj7KHQ7 = oooOo0.HISPj7KHQ7();
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        this.targetState$delegate = BsUTWEAMAI.cWbN6pumKk(HISPj7KHQ7, oooo00o);
        this.segment$delegate = BsUTWEAMAI.cWbN6pumKk(new C0863OooOooo(oooOo0.HISPj7KHQ7(), oooOo0.HISPj7KHQ7()), oooo00o);
        this.playTimeNanos$delegate = BsUTWEAMAI.cWbN6pumKk(0L, oooo00o);
        this.startTimeNanos$delegate = BsUTWEAMAI.cWbN6pumKk(Long.MIN_VALUE, oooo00o);
        this.updateChildrenNeeded$delegate = BsUTWEAMAI.cWbN6pumKk(Boolean.TRUE, oooo00o);
        this.isSeeking$delegate = BsUTWEAMAI.cWbN6pumKk(Boolean.FALSE, oooo00o);
        this.totalDurationNanos$delegate = BsUTWEAMAI.BsUTWEAMAI(new Transition$totalDurationNanos$2(this));
    }

    public static final void eyd3OXAZgV(cWbN6pumKk cwbn6pumkk) {
        cwbn6pumkk.updateChildrenNeeded$delegate.setValue(Boolean.TRUE);
        if (cwbn6pumkk.OooO0o0()) {
            ListIterator listIterator = cwbn6pumkk._animations.listIterator();
            long j = 0;
            while (true) {
                OooOOO oooOOO = (OooOOO) listIterator;
                if (oooOOO.hasNext()) {
                    Oooo000 oooo000 = (Oooo000) oooOOO.next();
                    j = Math.max(j, oooo000.Wja3o2vx62().DxDJysLV5r());
                    oooo000.BsUTWEAMAI(cwbn6pumkk.lastSeekedTimeNanos);
                } else {
                    cwbn6pumkk.updateChildrenNeeded$delegate.setValue(Boolean.FALSE);
                    return;
                }
            }
        }
    }

    public final void BsUTWEAMAI(cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "transition");
        this._transitions.add(cwbn6pumkk);
    }

    public final void DxDJysLV5r(Oooo000 oooo000) {
        C8255OooO0o0.OooOOO0(oooo000, "animation");
        this._animations.add(oooo000);
    }

    public final void OooO(cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "transition");
        this._transitions.remove((Object) cwbn6pumkk);
    }

    public final long OooO00o() {
        return ((Number) this.playTimeNanos$delegate.getValue()).longValue();
    }

    public final C0862OooOooO OooO0O0() {
        return (C0862OooOooO) this.segment$delegate.getValue();
    }

    public final Object OooO0OO() {
        return this.targetState$delegate.getValue();
    }

    public final long OooO0Oo() {
        return ((Number) this.totalDurationNanos$delegate.getValue()).longValue();
    }

    public final void OooO0o(long j, float f) {
        boolean z = true;
        if (((Number) this.startTimeNanos$delegate.getValue()).longValue() == Long.MIN_VALUE) {
            this.startTimeNanos$delegate.setValue(Long.valueOf(j));
            this.transitionState.DxDJysLV5r(true);
        }
        this.updateChildrenNeeded$delegate.setValue(Boolean.FALSE);
        this.playTimeNanos$delegate.setValue(Long.valueOf(j - ((Number) this.startTimeNanos$delegate.getValue()).longValue()));
        ListIterator listIterator = this._animations.listIterator();
        while (true) {
            OooOOO oooOOO = (OooOOO) listIterator;
            if (!oooOOO.hasNext()) {
                break;
            }
            Oooo000 oooo000 = (Oooo000) oooOOO.next();
            if (!oooo000.eyd3OXAZgV()) {
                oooo000.DxDJysLV5r(OooO00o(), f);
            }
            if (!oooo000.eyd3OXAZgV()) {
                z = false;
            }
        }
        ListIterator listIterator2 = this._transitions.listIterator();
        while (true) {
            OooOOO oooOOO2 = (OooOOO) listIterator2;
            if (!oooOOO2.hasNext()) {
                break;
            }
            cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) oooOOO2.next();
            if (!C8255OooO0o0.OooO0o(cwbn6pumkk.targetState$delegate.getValue(), cwbn6pumkk.transitionState.HISPj7KHQ7())) {
                cwbn6pumkk.OooO0o(OooO00o(), f);
            }
            if (!C8255OooO0o0.OooO0o(cwbn6pumkk.targetState$delegate.getValue(), cwbn6pumkk.transitionState.HISPj7KHQ7())) {
                z = false;
            }
        }
        if (z) {
            OooO0oO();
        }
    }

    public final boolean OooO0o0() {
        return ((Boolean) this.isSeeking$delegate.getValue()).booleanValue();
    }

    public final void OooO0oO() {
        this.startTimeNanos$delegate.setValue(Long.MIN_VALUE);
        this.transitionState.eyd3OXAZgV(this.targetState$delegate.getValue());
        this.playTimeNanos$delegate.setValue(0L);
        this.transitionState.DxDJysLV5r(false);
    }

    public final void OooO0oo(Oooo000 oooo000) {
        C8255OooO0o0.OooOOO0(oooo000, "animation");
        this._animations.remove((Object) oooo000);
    }

    public final void OooOO0(Object obj, long j, Object obj2) {
        this.startTimeNanos$delegate.setValue(Long.MIN_VALUE);
        this.transitionState.DxDJysLV5r(false);
        if (!OooO0o0() || !C8255OooO0o0.OooO0o(this.transitionState.HISPj7KHQ7(), obj) || !C8255OooO0o0.OooO0o(this.targetState$delegate.getValue(), obj2)) {
            this.transitionState.eyd3OXAZgV(obj);
            this.targetState$delegate.setValue(obj2);
            OooOO0O(true);
            this.segment$delegate.setValue(new C0863OooOooo(obj, obj2));
        }
        ListIterator listIterator = this._transitions.listIterator();
        while (true) {
            OooOOO oooOOO = (OooOOO) listIterator;
            if (!oooOOO.hasNext()) {
                break;
            }
            cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) oooOOO.next();
            if (cwbn6pumkk.OooO0o0()) {
                cwbn6pumkk.OooOO0(cwbn6pumkk.transitionState.HISPj7KHQ7(), j, cwbn6pumkk.targetState$delegate.getValue());
            }
        }
        ListIterator listIterator2 = this._animations.listIterator();
        while (true) {
            OooOOO oooOOO2 = (OooOOO) listIterator2;
            if (oooOOO2.hasNext()) {
                ((Oooo000) oooOOO2.next()).BsUTWEAMAI(j);
            } else {
                this.lastSeekedTimeNanos = j;
                return;
            }
        }
    }

    public final void OooOO0O(boolean z) {
        this.isSeeking$delegate.setValue(Boolean.valueOf(z));
    }

    public final void OooOO0o(Object obj, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-583974681);
        if ((i & 14) == 0) {
            i2 = (dxDJysLV5r.OooO0oO(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(this) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && dxDJysLV5r.OoooO0()) {
            dxDJysLV5r.o0OoOo0();
        } else if (!OooO0o0() && !C8255OooO0o0.OooO0o(this.targetState$delegate.getValue(), obj)) {
            this.segment$delegate.setValue(new C0863OooOooo(this.targetState$delegate.getValue(), obj));
            this.transitionState.eyd3OXAZgV(this.targetState$delegate.getValue());
            this.targetState$delegate.setValue(obj);
            if (!(((Number) this.startTimeNanos$delegate.getValue()).longValue() != Long.MIN_VALUE)) {
                this.updateChildrenNeeded$delegate.setValue(Boolean.TRUE);
            }
            ListIterator listIterator = this._animations.listIterator();
            while (true) {
                OooOOO oooOOO = (OooOOO) listIterator;
                if (!oooOOO.hasNext()) {
                    break;
                }
                ((Oooo000) oooOOO.next()).R7N8DF4OVS(true);
            }
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new Transition$updateTarget$2(this, obj, i));
        }
    }

    public final long OyIbF7L6XB() {
        return this.lastSeekedTimeNanos;
    }

    public final void R7N8DF4OVS(Object obj, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-1493585151);
        if ((i & 14) == 0) {
            i2 = (dxDJysLV5r.OooO0oO(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(this) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && dxDJysLV5r.OoooO0()) {
            dxDJysLV5r.o0OoOo0();
        } else if (!OooO0o0()) {
            OooOO0o(obj, dxDJysLV5r, i2 & 126);
            if (!C8255OooO0o0.OooO0o(obj, this.transitionState.HISPj7KHQ7()) || ((Number) this.startTimeNanos$delegate.getValue()).longValue() != Long.MIN_VALUE || ((Boolean) this.updateChildrenNeeded$delegate.getValue()).booleanValue()) {
                dxDJysLV5r.o0ooOO0(1157296644);
                boolean OooO0oO = dxDJysLV5r.OooO0oO(this);
                Object OooooOo = dxDJysLV5r.OooooOo();
                if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                    OooooOo = new Transition$animateTo$1$1(this, (C9872eyd3OXAZgV<? super Transition$animateTo$1$1>) null);
                    dxDJysLV5r.o000000(OooooOo);
                }
                dxDJysLV5r.OooOo(false);
                C3017OooOo.BsUTWEAMAI(this, (Function2) OooooOo, dxDJysLV5r);
            }
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new Transition$animateTo$2(this, obj, i));
        }
    }

    public final String SJowARcXwM() {
        return this.label;
    }

    public final Object cWbN6pumKk() {
        return this.transitionState.HISPj7KHQ7();
    }
}
