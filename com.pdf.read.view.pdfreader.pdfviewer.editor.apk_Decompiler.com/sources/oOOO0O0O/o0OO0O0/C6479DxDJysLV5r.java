package oOOO0O0O.o0oo0O0;

import android.util.Log;
import androidx.recyclerview.widget.C0372OooOO0o;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0oo0O0O.C6486BsUTWEAMAI;
import oOOO0O0O.o0oo0O0O.C6491OyIbF7L6XB;
import oOOO0O0O.o0oo0O0O.C6493SJowARcXwM;
import oOOO0O0O.o0oo0O0O.C6495cWbN6pumKk;
import oOOO0O0O.o0oo0O0O.C6496eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0oo0O0.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C6479DxDJysLV5r extends C6483Wja3o2vx62 {
    private static final String TAG = "ARVGeneralItemAnimator";
    private C6486BsUTWEAMAI mAddAnimationsManager;
    private C6495cWbN6pumKk mChangeAnimationsManager;
    private boolean mDebug;
    private C6493SJowARcXwM mMoveAnimationsManager;
    private C6491OyIbF7L6XB mRemoveAnimationManager;

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.o0oo0O0O.BsUTWEAMAI, oOOO0O0O.o0oo0O0O.eyd3OXAZgV] */
    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.o0oo0O0O.eyd3OXAZgV, oOOO0O0O.o0oo0O0O.OyIbF7L6XB] */
    /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.o0oo0O0O.eyd3OXAZgV, oOOO0O0O.o0oo0O0O.cWbN6pumKk] */
    /* JADX WARNING: type inference failed for: r1v3, types: [oOOO0O0O.o0oo0O0O.eyd3OXAZgV, oOOO0O0O.o0oo0O0O.SJowARcXwM] */
    public C6479DxDJysLV5r() {
        C6485eyd3OXAZgV eyd3oxazgv = (C6485eyd3OXAZgV) this;
        eyd3oxazgv.mAddAnimationsManager = new C6496eyd3OXAZgV(eyd3oxazgv);
        eyd3oxazgv.mRemoveAnimationManager = new C6496eyd3OXAZgV(eyd3oxazgv);
        eyd3oxazgv.mChangeAnimationsManager = new C6496eyd3OXAZgV(eyd3oxazgv);
        eyd3oxazgv.mMoveAnimationsManager = new C6496eyd3OXAZgV(eyd3oxazgv);
        eyd3oxazgv.HISPj7KHQ7 = false;
        if (this.mRemoveAnimationManager == null || this.mAddAnimationsManager == null || this.mChangeAnimationsManager == null || this.mMoveAnimationsManager == null) {
            throw new IllegalStateException("setup incomplete");
        }
    }

    public final boolean OooO(C0372OooOO0o oooOO0o, int i, int i2, int i3, int i4) {
        if (this.mDebug) {
            Log.d(TAG, "animateMove(id = " + oooOO0o.getItemId() + ", position = " + oooOO0o.getLayoutPosition() + ", fromX = " + i + ", fromY = " + i2 + ", toX = " + i3 + ", toY = " + i4 + ")");
        }
        return this.mMoveAnimationsManager.OooO0oO(oooOO0o, i, i2, i3, i4);
    }

    public final boolean OooO0Oo() {
        return this.mRemoveAnimationManager.SJowARcXwM() || this.mAddAnimationsManager.SJowARcXwM() || this.mChangeAnimationsManager.SJowARcXwM() || this.mMoveAnimationsManager.SJowARcXwM();
    }

    public final void OooO0o0() {
        if (this.mRemoveAnimationManager.cWbN6pumKk() || this.mMoveAnimationsManager.cWbN6pumKk() || this.mChangeAnimationsManager.cWbN6pumKk() || this.mAddAnimationsManager.cWbN6pumKk()) {
            ((C6485eyd3OXAZgV) this).OooOOO0();
        }
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, oOOO0O0O.o0oo0O0O.HISPj7KHQ7] */
    public final void OooO0oO(C0372OooOO0o oooOO0o) {
        if (this.mDebug) {
            Log.d(TAG, "animateAdd(id = " + oooOO0o.getItemId() + ", position = " + oooOO0o.getLayoutPosition() + ")");
        }
        C6478BsUTWEAMAI bsUTWEAMAI = (C6478BsUTWEAMAI) this.mAddAnimationsManager;
        bsUTWEAMAI.OooO0Oo(oooOO0o);
        oooOO0o.itemView.setAlpha(0.0f);
        ? obj = new Object();
        obj.HISPj7KHQ7 = oooOO0o;
        bsUTWEAMAI.Wja3o2vx62.add(obj);
    }

    /* JADX WARNING: type inference failed for: r1v4, types: [oOOO0O0O.o0oo0O0O.DxDJysLV5r, java.lang.Object] */
    public boolean OooO0oo(C0372OooOO0o oooOO0o, C0372OooOO0o oooOO0o2, int i, int i2, int i3, int i4) {
        if (oooOO0o == oooOO0o2) {
            return this.mMoveAnimationsManager.OooO0oO(oooOO0o, i, i2, i3, i4);
        }
        if (this.mDebug) {
            String str = "-";
            String l = oooOO0o != null ? Long.toString(oooOO0o.getItemId()) : str;
            String l2 = oooOO0o != null ? Long.toString((long) oooOO0o.getLayoutPosition()) : str;
            String l3 = oooOO0o2 != null ? Long.toString(oooOO0o2.getItemId()) : str;
            if (oooOO0o2 != null) {
                str = Long.toString((long) oooOO0o2.getLayoutPosition());
            }
            StringBuilder OooO0oo = OooOOO0.OooO0oo("animateChange(old.id = ", l, ", old.position = ", l2, ", new.id = ");
            C0810OooO0o.OooOo00(OooO0oo, l3, ", new.position = ", str, ", fromX = ");
            OooOOO0.OooOOOo(OooO0oo, i, ", fromY = ", i2, ", toX = ");
            OooO0oo.append(i3);
            OooO0oo.append(", toY = ");
            OooO0oo.append(i4);
            OooO0oo.append(")");
            Log.d(TAG, OooO0oo.toString());
        }
        C6481R7N8DF4OVS r7n8df4ovs = (C6481R7N8DF4OVS) this.mChangeAnimationsManager;
        r7n8df4ovs.getClass();
        float translationX = oooOO0o.itemView.getTranslationX();
        float translationY = oooOO0o.itemView.getTranslationY();
        float alpha = oooOO0o.itemView.getAlpha();
        r7n8df4ovs.OooO0Oo(oooOO0o);
        int i5 = (int) (((float) (i3 - i)) - translationX);
        int i6 = (int) (((float) (i4 - i2)) - translationY);
        oooOO0o.itemView.setTranslationX(translationX);
        oooOO0o.itemView.setTranslationY(translationY);
        oooOO0o.itemView.setAlpha(alpha);
        if (oooOO0o2 != null) {
            r7n8df4ovs.OooO0Oo(oooOO0o2);
            oooOO0o2.itemView.setTranslationX((float) (-i5));
            oooOO0o2.itemView.setTranslationY((float) (-i6));
            oooOO0o2.itemView.setAlpha(0.0f);
        }
        ? obj = new Object();
        obj.Wja3o2vx62 = oooOO0o;
        obj.HISPj7KHQ7 = oooOO0o2;
        obj.eyd3OXAZgV = i;
        obj.DxDJysLV5r = i2;
        obj.BsUTWEAMAI = i3;
        obj.R7N8DF4OVS = i4;
        r7n8df4ovs.Wja3o2vx62.add(obj);
        return true;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.o0oo0O0O.OooO0O0, java.lang.Object] */
    public final void OooOO0(C0372OooOO0o oooOO0o) {
        if (this.mDebug) {
            Log.d(TAG, "animateRemove(id = " + oooOO0o.getItemId() + ", position = " + oooOO0o.getLayoutPosition() + ")");
        }
        C6482SJowARcXwM sJowARcXwM = (C6482SJowARcXwM) this.mRemoveAnimationManager;
        sJowARcXwM.OooO0Oo(oooOO0o);
        ? obj = new Object();
        obj.HISPj7KHQ7 = oooOO0o;
        sJowARcXwM.Wja3o2vx62.add(obj);
    }

    public final boolean OooOO0O() {
        return this.mDebug;
    }

    public final boolean OooOO0o() {
        if (this.mDebug && !OooO0Oo()) {
            Log.d(TAG, "dispatchFinishedWhenDone()");
        }
        if (OooO0Oo()) {
            return false;
        }
        BsUTWEAMAI();
        return true;
    }

    public final void OooOOO0() {
        boolean cWbN6pumKk = this.mRemoveAnimationManager.cWbN6pumKk();
        boolean cWbN6pumKk2 = this.mMoveAnimationsManager.cWbN6pumKk();
        boolean cWbN6pumKk3 = this.mChangeAnimationsManager.cWbN6pumKk();
        boolean cWbN6pumKk4 = this.mAddAnimationsManager.cWbN6pumKk();
        long j = 0;
        long OooO0OO = cWbN6pumKk ? OooO0OO() : 0;
        long OooO0O0 = cWbN6pumKk2 ? OooO0O0() : 0;
        long OooO00o = cWbN6pumKk3 ? OooO00o() : 0;
        boolean z = false;
        if (cWbN6pumKk) {
            this.mRemoveAnimationManager.OooO0o0(0, false);
        }
        if (cWbN6pumKk2) {
            this.mMoveAnimationsManager.OooO0o0(OooO0OO, cWbN6pumKk);
        }
        if (cWbN6pumKk3) {
            this.mChangeAnimationsManager.OooO0o0(OooO0OO, cWbN6pumKk);
        }
        if (cWbN6pumKk4) {
            if (cWbN6pumKk || cWbN6pumKk2 || cWbN6pumKk3) {
                z = true;
            }
            long max = Math.max(OooO0O0, OooO00o) + OooO0OO;
            if (z) {
                j = max;
            }
            this.mAddAnimationsManager.OooO0o0(j, z);
        }
    }

    public final void SJowARcXwM() {
        this.mMoveAnimationsManager.R7N8DF4OVS((C0372OooOO0o) null);
        this.mRemoveAnimationManager.R7N8DF4OVS((C0372OooOO0o) null);
        this.mAddAnimationsManager.R7N8DF4OVS((C0372OooOO0o) null);
        this.mChangeAnimationsManager.R7N8DF4OVS((C0372OooOO0o) null);
        if (OooO0Oo()) {
            this.mMoveAnimationsManager.DxDJysLV5r((C0372OooOO0o) null);
            this.mAddAnimationsManager.DxDJysLV5r((C0372OooOO0o) null);
            this.mChangeAnimationsManager.DxDJysLV5r((C0372OooOO0o) null);
            this.mRemoveAnimationManager.HISPj7KHQ7();
            this.mMoveAnimationsManager.HISPj7KHQ7();
            this.mAddAnimationsManager.HISPj7KHQ7();
            this.mChangeAnimationsManager.HISPj7KHQ7();
            BsUTWEAMAI();
        }
    }

    public final void cWbN6pumKk(C0372OooOO0o oooOO0o) {
        C1550OoooOo0.Wja3o2vx62(oooOO0o.itemView).Wja3o2vx62();
        this.mMoveAnimationsManager.R7N8DF4OVS(oooOO0o);
        this.mChangeAnimationsManager.R7N8DF4OVS(oooOO0o);
        this.mRemoveAnimationManager.R7N8DF4OVS(oooOO0o);
        this.mAddAnimationsManager.R7N8DF4OVS(oooOO0o);
        this.mMoveAnimationsManager.DxDJysLV5r(oooOO0o);
        this.mChangeAnimationsManager.DxDJysLV5r(oooOO0o);
        this.mRemoveAnimationManager.DxDJysLV5r(oooOO0o);
        this.mAddAnimationsManager.DxDJysLV5r(oooOO0o);
        if (this.mRemoveAnimationManager.DxDJysLV5r.remove(oooOO0o) && this.mDebug) {
            throw new IllegalStateException("after animation is cancelled, item should not be in the active animation list [remove]");
        } else if (this.mAddAnimationsManager.DxDJysLV5r.remove(oooOO0o) && this.mDebug) {
            throw new IllegalStateException("after animation is cancelled, item should not be in the active animation list [add]");
        } else if (this.mChangeAnimationsManager.DxDJysLV5r.remove(oooOO0o) && this.mDebug) {
            throw new IllegalStateException("after animation is cancelled, item should not be in the active animation list [change]");
        } else if (!this.mMoveAnimationsManager.DxDJysLV5r.remove(oooOO0o) || !this.mDebug) {
            OooOO0o();
        } else {
            throw new IllegalStateException("after animation is cancelled, item should not be in the active animation list [move]");
        }
    }
}
