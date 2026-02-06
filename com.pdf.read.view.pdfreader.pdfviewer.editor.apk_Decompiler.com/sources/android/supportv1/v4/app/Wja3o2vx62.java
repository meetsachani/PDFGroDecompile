package android.supportv1.v4.app;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.ScaleAnimation;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.OooOO0.C0404OooO0Oo;
import oOOO0O0O.OooOO0.C0408OooOO0o;
import oOOO0O0O.OooOO0.C0410OooOOo;
import oOOO0O0O.OooOO0.C0418OooOoOO;
import oOOO0O0O.OooOO0.OooO0OO;
import oOOO0O0O.OooOO0.OooOO0;
import oOOO0O0O.OooOO0.OyIbF7L6XB;
import oOOO0O0O.OooOO0.R7N8DF4OVS;
import oOOO0O0O.OooOO0.cWbN6pumKk;
import oOOO0O0O.OooOO0.eyd3OXAZgV;
import oOOO0O0O.OooOo0.C0435BsUTWEAMAI;
import oOOO0O0O.OooOo0.C0436DxDJysLV5r;
import oOOO0O0O.OooOo0.C0448R7N8DF4OVS;
import oOOO0O0O.R7N8DF4OVS.OooO00o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class Wja3o2vx62 extends OooOO0 implements LayoutInflater.Factory2 {
    public static Field o000O0O0;
    public static final DecelerateInterpolator o000O0Oo = new DecelerateInterpolator(1.5f);
    public static final DecelerateInterpolator o000OO0O = new DecelerateInterpolator(2.5f);
    private final CopyOnWriteArrayList<Object> mLifecycleCallbacks = new CopyOnWriteArrayList<>();
    public ArrayList o000;
    public SparseArray o0000OO;
    public final ArrayList o0000OOO = new ArrayList();
    public ArrayList o0000OOo;
    public ArrayList o0000Oo;
    public ArrayList o0000Oo0;
    public OooOO0 o0000OoO;
    public final C0404OooO0Oo o0000o = new C0404OooO0Oo((Object) this, 0);
    public ArrayList o0000o0;
    public int o0000o0O = 0;
    public boolean o0000o0o;
    public boolean o0000oO0;
    public boolean o0000oOO;
    public OooO0OO o0000oOo;
    public int o0000oo0 = 0;
    public cWbN6pumKk o0000ooO;
    public ArrayList o000O0;
    public ArrayList o000O00;
    public cWbN6pumKk o000O000;
    public ArrayList o000O00O;
    public boolean o000O0O;
    public SparseArray o000O0o = null;
    public boolean o000Oo0;
    public C0408OooOO0o o000OoO;
    public Bundle o000Ooo = null;

    static {
        new AccelerateInterpolator(2.5f);
        new AccelerateInterpolator(1.5f);
    }

    public static Animation.AnimationListener OooOooo(Animation animation) {
        String str;
        try {
            if (o000O0O0 == null) {
                Field declaredField = Animation.class.getDeclaredField("mListener");
                o000O0O0 = declaredField;
                declaredField.setAccessible(true);
            }
            return (Animation.AnimationListener) o000O0O0.get(animation);
        } catch (NoSuchFieldException e) {
            e = e;
            str = "No field with the name mListener is found in Animation class";
            Log.e("FragmentManager", str, e);
            return null;
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Cannot access Animation's mListener field";
            Log.e("FragmentManager", str, e);
            return null;
        }
    }

    public static boolean Oooo0(Animator animator) {
        if (animator == null) {
            return false;
        }
        if (animator instanceof ValueAnimator) {
            PropertyValuesHolder[] values = ((ValueAnimator) animator).getValues();
            for (PropertyValuesHolder propertyName : values) {
                if ("alpha".equals(propertyName.getPropertyName())) {
                    return true;
                }
            }
        } else if (animator instanceof AnimatorSet) {
            ArrayList<Animator> childAnimations = ((AnimatorSet) animator).getChildAnimations();
            for (int i = 0; i < childAnimations.size(); i++) {
                if (Oooo0(childAnimations.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 Oooo00o(float f, float f2, float f3, float f4) {
        AnimationSet animationSet = new AnimationSet(false);
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f, f2, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setInterpolator(o000OO0O);
        scaleAnimation.setDuration(220);
        animationSet.addAnimation(scaleAnimation);
        AlphaAnimation alphaAnimation = new AlphaAnimation(f3, f4);
        alphaAnimation.setInterpolator(o000O0Oo);
        alphaAnimation.setDuration(220);
        animationSet.addAnimation(alphaAnimation);
        return new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62((Animation) animationSet);
    }

    public static void OoooOOo(C0408OooOO0o oooOO0o) {
        if (oooOO0o != null) {
            List<cWbN6pumKk> Wja3o2vx62 = oooOO0o.Wja3o2vx62();
            if (Wja3o2vx62 != null) {
                for (cWbN6pumKk cwbn6pumkk : Wja3o2vx62) {
                    cwbn6pumkk.o000O0o0 = true;
                }
            }
            List<C0408OooOO0o> HISPj7KHQ7 = oooOO0o.HISPj7KHQ7();
            if (HISPj7KHQ7 != null) {
                for (C0408OooOO0o OoooOOo : HISPj7KHQ7) {
                    OoooOOo(OoooOOo);
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.OooOO0.OooO0oo, oOOO0O0O.OooOO0.OooO0oO, android.view.animation.Animation$AnimationListener] */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0043, code lost:
        if (r1 == false) goto L_0x0046;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void o000oOoO(android.view.View r6, com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r7) {
        /*
            r0 = 1
            if (r6 == 0) goto L_0x0069
            int r1 = r6.getLayerType()
            java.lang.Object r2 = r7.o0000OOO
            android.animation.Animator r2 = (android.animation.Animator) r2
            java.lang.Object r7 = r7.o0000OO
            android.view.animation.Animation r7 = (android.view.animation.Animation) r7
            r3 = 0
            if (r1 != 0) goto L_0x0046
            int r1 = oOOO0O0O.OooOo0O.C0456R7N8DF4OVS.HISPj7KHQ7
            boolean r1 = r6.hasOverlappingRendering()
            if (r1 == 0) goto L_0x0046
            boolean r1 = r7 instanceof android.view.animation.AlphaAnimation
            if (r1 == 0) goto L_0x0020
        L_0x001e:
            r1 = r0
            goto L_0x0043
        L_0x0020:
            boolean r1 = r7 instanceof android.view.animation.AnimationSet
            if (r1 == 0) goto L_0x003f
            r1 = r7
            android.view.animation.AnimationSet r1 = (android.view.animation.AnimationSet) r1
            java.util.List r1 = r1.getAnimations()
            r4 = r3
        L_0x002c:
            int r5 = r1.size()
            if (r4 >= r5) goto L_0x003d
            java.lang.Object r5 = r1.get(r4)
            boolean r5 = r5 instanceof android.view.animation.AlphaAnimation
            if (r5 == 0) goto L_0x003b
            goto L_0x001e
        L_0x003b:
            int r4 = r4 + r0
            goto L_0x002c
        L_0x003d:
            r1 = r3
            goto L_0x0043
        L_0x003f:
            boolean r1 = Oooo0(r2)
        L_0x0043:
            if (r1 == 0) goto L_0x0046
            goto L_0x0047
        L_0x0046:
            r0 = r3
        L_0x0047:
            if (r0 == 0) goto L_0x0069
            if (r2 == 0) goto L_0x0056
            oOOO0O0O.OooO.OooOo0O r7 = new oOOO0O0O.OooO.OooOo0O
            r7.<init>()
            r7.o0000OO = r6
            r2.addListener(r7)
            goto L_0x0069
        L_0x0056:
            android.view.animation.Animation$AnimationListener r0 = OooOooo(r7)
            r1 = 2
            r2 = 0
            r6.setLayerType(r1, r2)
            oOOO0O0O.OooOO0.OooO0oO r1 = new oOOO0O0O.OooOO0.OooO0oO
            r1.<init>(r0)
            r1.o0000OO0 = r6
            r7.setAnimationListener(r1)
        L_0x0069:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.supportv1.v4.app.Wja3o2vx62.o000oOoO(android.view.View, com.moloco.sdk.acm.eventprocessing.Wja3o2vx62):void");
    }

    public final void BsUTWEAMAI(cWbN6pumKk cwbn6pumkk, boolean z) {
        Oooo00O(cwbn6pumkk);
        if (cwbn6pumkk.o0000o) {
            return;
        }
        if (!this.o0000OOO.contains(cwbn6pumkk)) {
            synchronized (this.o0000OOO) {
                this.o0000OOO.add(cwbn6pumkk);
            }
            cwbn6pumkk.o0000OO0 = true;
            cwbn6pumkk.o000O0Oo = false;
            if (cwbn6pumkk.o000OOoO == null) {
                cwbn6pumkk.o0000ooO = false;
            }
            if (z) {
                Oooo0o0(cwbn6pumkk, this.o0000o0O, 0, 0, false);
                return;
            }
            return;
        }
        throw new IllegalStateException("Fragment already added: " + cwbn6pumkk);
    }

    public final void DxDJysLV5r(C0436DxDJysLV5r dxDJysLV5r) {
        int i = this.o0000o0O;
        if (i >= 1) {
            int min = Math.min(i, 3);
            ArrayList arrayList = this.o0000OOO;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) arrayList.get(i2);
                if (cwbn6pumkk.o000O < min) {
                    R7N8DF4OVS r7n8df4ovs = cwbn6pumkk.o0000OO;
                    Oooo0o0(cwbn6pumkk, min, r7n8df4ovs == null ? 0 : r7n8df4ovs.DxDJysLV5r, r7n8df4ovs == null ? 0 : r7n8df4ovs.BsUTWEAMAI, false);
                    if (cwbn6pumkk.o000OOoO != null && !cwbn6pumkk.o0000oo0 && cwbn6pumkk.o000O0O) {
                        dxDJysLV5r.add(cwbn6pumkk);
                    }
                }
            }
        }
    }

    public final void OooO(boolean z) {
        cWbN6pumKk cwbn6pumkk = this.o0000ooO;
        if (cwbn6pumkk != null) {
            Wja3o2vx62 wja3o2vx62 = cwbn6pumkk.o0000oOO;
            if (wja3o2vx62 instanceof Wja3o2vx62) {
                wja3o2vx62.OooO(true);
            }
        }
        Iterator<Object> it2 = this.mLifecycleCallbacks.iterator();
        if (it2.hasNext()) {
            C2371HISPj7KHQ7.OooOo00(it2.next());
            throw null;
        }
    }

    public final void OooO00o(cWbN6pumKk cwbn6pumkk) {
        if (!cwbn6pumkk.o0000o) {
            cwbn6pumkk.o0000o = true;
            if (cwbn6pumkk.o0000OO0) {
                synchronized (this.o0000OOO) {
                    this.o0000OOO.remove(cwbn6pumkk);
                }
                cwbn6pumkk.o0000OO0 = false;
            }
        }
    }

    public final boolean OooO0O0() {
        if (this.o0000o0O < 1) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.o0000OOO;
            if (i >= arrayList.size()) {
                return false;
            }
            cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) arrayList.get(i);
            if (cwbn6pumkk != null && cwbn6pumkk.OooO0o()) {
                return true;
            }
            i++;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001e, code lost:
        r6 = r5.o0000Oo;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooO0OO() {
        /*
            r7 = this;
            int r0 = r7.o0000o0O
            r1 = 0
            r2 = 1
            if (r0 >= r2) goto L_0x0007
            return r1
        L_0x0007:
            r0 = 0
            r3 = r1
            r4 = r3
        L_0x000a:
            java.util.ArrayList r5 = r7.o0000OOO
            int r6 = r5.size()
            if (r3 >= r6) goto L_0x0038
            java.lang.Object r5 = r5.get(r3)
            oOOO0O0O.OooOO0.cWbN6pumKk r5 = (oOOO0O0O.OooOO0.cWbN6pumKk) r5
            if (r5 == 0) goto L_0x0035
            boolean r6 = r5.o0000oo0
            if (r6 != 0) goto L_0x0027
            android.supportv1.v4.app.Wja3o2vx62 r6 = r5.o0000Oo
            if (r6 == 0) goto L_0x0027
            boolean r6 = r6.OooO0OO()
            goto L_0x0028
        L_0x0027:
            r6 = r1
        L_0x0028:
            if (r6 == 0) goto L_0x0035
            if (r0 != 0) goto L_0x0031
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L_0x0031:
            r0.add(r5)
            r4 = r2
        L_0x0035:
            int r3 = r3 + 1
            goto L_0x000a
        L_0x0038:
            java.util.ArrayList r2 = r7.o0000o0
            if (r2 == 0) goto L_0x005a
        L_0x003c:
            java.util.ArrayList r2 = r7.o0000o0
            int r2 = r2.size()
            if (r1 >= r2) goto L_0x005a
            java.util.ArrayList r2 = r7.o0000o0
            java.lang.Object r2 = r2.get(r1)
            oOOO0O0O.OooOO0.cWbN6pumKk r2 = (oOOO0O0O.OooOO0.cWbN6pumKk) r2
            if (r0 == 0) goto L_0x0054
            boolean r3 = r0.contains(r2)
            if (r3 != 0) goto L_0x0057
        L_0x0054:
            r2.getClass()
        L_0x0057:
            int r1 = r1 + 1
            goto L_0x003c
        L_0x005a:
            r7.o0000o0 = r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: android.supportv1.v4.app.Wja3o2vx62.OooO0OO():boolean");
    }

    public final void OooO0Oo() {
        this.o0000o0o = true;
        OooOoO0();
        OooOo0O(0);
        this.o0000oOo = null;
        this.o0000OoO = null;
        this.o0000ooO = null;
    }

    public final void OooO0o(boolean z) {
        cWbN6pumKk cwbn6pumkk = this.o0000ooO;
        if (cwbn6pumkk != null) {
            Wja3o2vx62 wja3o2vx62 = cwbn6pumkk.o0000oOO;
            if (wja3o2vx62 instanceof Wja3o2vx62) {
                wja3o2vx62.OooO0o(true);
            }
        }
        Iterator<Object> it2 = this.mLifecycleCallbacks.iterator();
        if (it2.hasNext()) {
            C2371HISPj7KHQ7.OooOo00(it2.next());
            throw null;
        }
    }

    public final void OooO0o0(boolean z) {
        cWbN6pumKk cwbn6pumkk = this.o0000ooO;
        if (cwbn6pumkk != null) {
            Wja3o2vx62 wja3o2vx62 = cwbn6pumkk.o0000oOO;
            if (wja3o2vx62 instanceof Wja3o2vx62) {
                wja3o2vx62.OooO0o0(true);
            }
        }
        Iterator<Object> it2 = this.mLifecycleCallbacks.iterator();
        if (it2.hasNext()) {
            C2371HISPj7KHQ7.OooOo00(it2.next());
            throw null;
        }
    }

    public final void OooO0oO(boolean z) {
        cWbN6pumKk cwbn6pumkk = this.o0000ooO;
        if (cwbn6pumkk != null) {
            Wja3o2vx62 wja3o2vx62 = cwbn6pumkk.o0000oOO;
            if (wja3o2vx62 instanceof Wja3o2vx62) {
                wja3o2vx62.OooO0oO(true);
            }
        }
        Iterator<Object> it2 = this.mLifecycleCallbacks.iterator();
        if (it2.hasNext()) {
            C2371HISPj7KHQ7.OooOo00(it2.next());
            throw null;
        }
    }

    public final void OooO0oo(boolean z) {
        cWbN6pumKk cwbn6pumkk = this.o0000ooO;
        if (cwbn6pumkk != null) {
            Wja3o2vx62 wja3o2vx62 = cwbn6pumkk.o0000oOO;
            if (wja3o2vx62 instanceof Wja3o2vx62) {
                wja3o2vx62.OooO0oo(true);
            }
        }
        Iterator<Object> it2 = this.mLifecycleCallbacks.iterator();
        if (it2.hasNext()) {
            C2371HISPj7KHQ7.OooOo00(it2.next());
            throw null;
        }
    }

    public final void OooOO0(boolean z) {
        cWbN6pumKk cwbn6pumkk = this.o0000ooO;
        if (cwbn6pumkk != null) {
            Wja3o2vx62 wja3o2vx62 = cwbn6pumkk.o0000oOO;
            if (wja3o2vx62 instanceof Wja3o2vx62) {
                wja3o2vx62.OooOO0(true);
            }
        }
        Iterator<Object> it2 = this.mLifecycleCallbacks.iterator();
        if (it2.hasNext()) {
            C2371HISPj7KHQ7.OooOo00(it2.next());
            throw null;
        }
    }

    public final void OooOO0O(boolean z) {
        cWbN6pumKk cwbn6pumkk = this.o0000ooO;
        if (cwbn6pumkk != null) {
            Wja3o2vx62 wja3o2vx62 = cwbn6pumkk.o0000oOO;
            if (wja3o2vx62 instanceof Wja3o2vx62) {
                wja3o2vx62.OooOO0O(true);
            }
        }
        Iterator<Object> it2 = this.mLifecycleCallbacks.iterator();
        if (it2.hasNext()) {
            C2371HISPj7KHQ7.OooOo00(it2.next());
            throw null;
        }
    }

    public final void OooOO0o(boolean z) {
        cWbN6pumKk cwbn6pumkk = this.o0000ooO;
        if (cwbn6pumkk != null) {
            Wja3o2vx62 wja3o2vx62 = cwbn6pumkk.o0000oOO;
            if (wja3o2vx62 instanceof Wja3o2vx62) {
                wja3o2vx62.OooOO0o(true);
            }
        }
        Iterator<Object> it2 = this.mLifecycleCallbacks.iterator();
        if (it2.hasNext()) {
            C2371HISPj7KHQ7.OooOo00(it2.next());
            throw null;
        }
    }

    public final void OooOOO(boolean z) {
        cWbN6pumKk cwbn6pumkk = this.o0000ooO;
        if (cwbn6pumkk != null) {
            Wja3o2vx62 wja3o2vx62 = cwbn6pumkk.o0000oOO;
            if (wja3o2vx62 instanceof Wja3o2vx62) {
                wja3o2vx62.OooOOO(true);
            }
        }
        Iterator<Object> it2 = this.mLifecycleCallbacks.iterator();
        if (it2.hasNext()) {
            C2371HISPj7KHQ7.OooOo00(it2.next());
            throw null;
        }
    }

    public final void OooOOO0(boolean z) {
        cWbN6pumKk cwbn6pumkk = this.o0000ooO;
        if (cwbn6pumkk != null) {
            Wja3o2vx62 wja3o2vx62 = cwbn6pumkk.o0000oOO;
            if (wja3o2vx62 instanceof Wja3o2vx62) {
                wja3o2vx62.OooOOO0(true);
            }
        }
        Iterator<Object> it2 = this.mLifecycleCallbacks.iterator();
        if (it2.hasNext()) {
            C2371HISPj7KHQ7.OooOo00(it2.next());
            throw null;
        }
    }

    public final void OooOOOO(boolean z) {
        cWbN6pumKk cwbn6pumkk = this.o0000ooO;
        if (cwbn6pumkk != null) {
            Wja3o2vx62 wja3o2vx62 = cwbn6pumkk.o0000oOO;
            if (wja3o2vx62 instanceof Wja3o2vx62) {
                wja3o2vx62.OooOOOO(true);
            }
        }
        Iterator<Object> it2 = this.mLifecycleCallbacks.iterator();
        if (it2.hasNext()) {
            C2371HISPj7KHQ7.OooOo00(it2.next());
            throw null;
        }
    }

    public final void OooOOOo(boolean z) {
        cWbN6pumKk cwbn6pumkk = this.o0000ooO;
        if (cwbn6pumkk != null) {
            Wja3o2vx62 wja3o2vx62 = cwbn6pumkk.o0000oOO;
            if (wja3o2vx62 instanceof Wja3o2vx62) {
                wja3o2vx62.OooOOOo(true);
            }
        }
        Iterator<Object> it2 = this.mLifecycleCallbacks.iterator();
        if (it2.hasNext()) {
            C2371HISPj7KHQ7.OooOo00(it2.next());
            throw null;
        }
    }

    public final void OooOOo(boolean z) {
        cWbN6pumKk cwbn6pumkk = this.o0000ooO;
        if (cwbn6pumkk != null) {
            Wja3o2vx62 wja3o2vx62 = cwbn6pumkk.o0000oOO;
            if (wja3o2vx62 instanceof Wja3o2vx62) {
                wja3o2vx62.OooOOo(true);
            }
        }
        Iterator<Object> it2 = this.mLifecycleCallbacks.iterator();
        if (it2.hasNext()) {
            C2371HISPj7KHQ7.OooOo00(it2.next());
            throw null;
        }
    }

    public final void OooOOo0(boolean z) {
        cWbN6pumKk cwbn6pumkk = this.o0000ooO;
        if (cwbn6pumkk != null) {
            Wja3o2vx62 wja3o2vx62 = cwbn6pumkk.o0000oOO;
            if (wja3o2vx62 instanceof Wja3o2vx62) {
                wja3o2vx62.OooOOo0(true);
            }
        }
        Iterator<Object> it2 = this.mLifecycleCallbacks.iterator();
        if (it2.hasNext()) {
            C2371HISPj7KHQ7.OooOo00(it2.next());
            throw null;
        }
    }

    public final boolean OooOOoo() {
        if (this.o0000o0O < 1) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.o0000OOO;
            if (i >= arrayList.size()) {
                return false;
            }
            cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) arrayList.get(i);
            if (cwbn6pumkk != null && cwbn6pumkk.OooOO0O()) {
                return true;
            }
            i++;
        }
    }

    public final void OooOo() {
        if (this.o0000oO0) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        } else if (this.o0000oOo == null) {
            throw new IllegalStateException("Fragment host has been destroyed");
        } else if (Looper.myLooper() == this.o0000oOo.R7N8DF4OVS().getLooper()) {
            if (this.o000O0 == null) {
                this.o000O0 = new ArrayList();
                this.o000O00O = new ArrayList();
            }
            this.o0000oO0 = true;
            try {
                OooOoOO((ArrayList) null, (ArrayList) null);
            } finally {
                this.o0000oO0 = false;
            }
        } else {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
    }

    public final boolean OooOo0() {
        int i = 0;
        if (this.o0000o0O < 1) {
            return false;
        }
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.o0000OOO;
            if (i >= arrayList.size()) {
                return z;
            }
            cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) arrayList.get(i);
            if (cwbn6pumkk != null && cwbn6pumkk.OooOOO()) {
                z = true;
            }
            i++;
        }
    }

    public final void OooOo00() {
        if (this.o0000o0O >= 1) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.o0000OOO;
                if (i < arrayList.size()) {
                    cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) arrayList.get(i);
                    if (cwbn6pumkk != null) {
                        cwbn6pumkk.OooOO0o();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    /* JADX INFO: finally extract failed */
    public final void OooOo0O(int i) {
        try {
            this.o0000oO0 = true;
            Oooo0OO(i, false);
            this.o0000oO0 = false;
            OooOoO0();
        } catch (Throwable th) {
            this.o0000oO0 = false;
            throw th;
        }
    }

    public final void OooOo0o(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        int size3;
        int size4;
        int size5;
        String OyIbF7L6XB = C2371HISPj7KHQ7.OyIbF7L6XB(str, "    ");
        SparseArray sparseArray = this.o0000OO;
        if (sparseArray != null && (size5 = sparseArray.size()) > 0) {
            printWriter.print(str);
            printWriter.print("Active Fragments in ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(":");
            for (int i = 0; i < size5; i++) {
                cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) this.o0000OO.valueAt(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(cwbn6pumkk);
                if (cwbn6pumkk != null) {
                    printWriter.print(OyIbF7L6XB);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(cwbn6pumkk.o0000oO0));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(cwbn6pumkk.o0000o0O));
                    printWriter.print(" mTag=");
                    printWriter.println(cwbn6pumkk.o000OO00);
                    printWriter.print(OyIbF7L6XB);
                    printWriter.print("mState=");
                    printWriter.print(cwbn6pumkk.o000O);
                    printWriter.print(" mIndex=");
                    printWriter.print(cwbn6pumkk.o000OoO);
                    printWriter.print(" mWho=");
                    printWriter.print(cwbn6pumkk.o000OoOO);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(cwbn6pumkk.o0000OOo);
                    printWriter.print(OyIbF7L6XB);
                    printWriter.print("mAdded=");
                    printWriter.print(cwbn6pumkk.o0000OO0);
                    printWriter.print(" mRemoving=");
                    printWriter.print(cwbn6pumkk.o000O0Oo);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(cwbn6pumkk.o0000oOo);
                    printWriter.print(" mInLayout=");
                    printWriter.println(cwbn6pumkk.o000O000);
                    printWriter.print(OyIbF7L6XB);
                    printWriter.print("mHidden=");
                    printWriter.print(cwbn6pumkk.o0000oo0);
                    printWriter.print(" mDetached=");
                    printWriter.print(cwbn6pumkk.o0000o);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(true);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(false);
                    printWriter.print(OyIbF7L6XB);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(cwbn6pumkk.o000O0O0);
                    printWriter.print(" mRetaining=");
                    printWriter.print(cwbn6pumkk.o000O0o0);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(cwbn6pumkk.o000OOo0);
                    if (cwbn6pumkk.o0000oOO != null) {
                        printWriter.print(OyIbF7L6XB);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(cwbn6pumkk.o0000oOO);
                    }
                    if (cwbn6pumkk.o000 != null) {
                        printWriter.print(OyIbF7L6XB);
                        printWriter.print("mHost=");
                        printWriter.println(cwbn6pumkk.o000);
                    }
                    if (cwbn6pumkk.o000O00 != null) {
                        printWriter.print(OyIbF7L6XB);
                        printWriter.print("mParentFragment=");
                        printWriter.println(cwbn6pumkk.o000O00);
                    }
                    if (cwbn6pumkk.o0000OOO != null) {
                        printWriter.print(OyIbF7L6XB);
                        printWriter.print("mArguments=");
                        printWriter.println(cwbn6pumkk.o0000OOO);
                    }
                    if (cwbn6pumkk.o000O0oO != null) {
                        printWriter.print(OyIbF7L6XB);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(cwbn6pumkk.o000O0oO);
                    }
                    if (cwbn6pumkk.o000O0oo != null) {
                        printWriter.print(OyIbF7L6XB);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(cwbn6pumkk.o000O0oo);
                    }
                    if (cwbn6pumkk.o0OoO0o != null) {
                        printWriter.print(OyIbF7L6XB);
                        printWriter.print("mTarget=");
                        printWriter.print(cwbn6pumkk.o0OoO0o);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(cwbn6pumkk.o000OOO);
                    }
                    R7N8DF4OVS r7n8df4ovs = cwbn6pumkk.o0000OO;
                    if ((r7n8df4ovs == null ? 0 : r7n8df4ovs.DxDJysLV5r) != 0) {
                        printWriter.print(OyIbF7L6XB);
                        printWriter.print("mNextAnim=");
                        R7N8DF4OVS r7n8df4ovs2 = cwbn6pumkk.o0000OO;
                        printWriter.println(r7n8df4ovs2 == null ? 0 : r7n8df4ovs2.DxDJysLV5r);
                    }
                    if (cwbn6pumkk.o0000o0 != null) {
                        printWriter.print(OyIbF7L6XB);
                        printWriter.print("mContainer=");
                        printWriter.println(cwbn6pumkk.o0000o0);
                    }
                    if (cwbn6pumkk.o000OOoO != null) {
                        printWriter.print(OyIbF7L6XB);
                        printWriter.print("mView=");
                        printWriter.println(cwbn6pumkk.o000OOoO);
                    }
                    if (cwbn6pumkk.o000O0o != null) {
                        printWriter.print(OyIbF7L6XB);
                        printWriter.print("mInnerView=");
                        printWriter.println(cwbn6pumkk.o000OOoO);
                    }
                    if (cwbn6pumkk.Wja3o2vx62() != null) {
                        printWriter.print(OyIbF7L6XB);
                        printWriter.print("mAnimatingAway=");
                        printWriter.println(cwbn6pumkk.Wja3o2vx62());
                        printWriter.print(OyIbF7L6XB);
                        printWriter.print("mStateAfterAnimating=");
                        R7N8DF4OVS r7n8df4ovs3 = cwbn6pumkk.o0000OO;
                        printWriter.println(r7n8df4ovs3 == null ? 0 : r7n8df4ovs3.OooO00o);
                    }
                    if (cwbn6pumkk.DxDJysLV5r() != null) {
                        new C0418OooOoOO(cwbn6pumkk, cwbn6pumkk.getViewModelStore()).HISPj7KHQ7(OyIbF7L6XB, fileDescriptor, printWriter, strArr);
                    }
                    if (cwbn6pumkk.o0000Oo != null) {
                        printWriter.print(OyIbF7L6XB);
                        printWriter.println("Child " + cwbn6pumkk.o0000Oo + ":");
                        cwbn6pumkk.o0000Oo.OooOo0o(C2371HISPj7KHQ7.OyIbF7L6XB(OyIbF7L6XB, "  "), fileDescriptor, printWriter, strArr);
                    }
                }
            }
        }
        int size6 = this.o0000OOO.size();
        if (size6 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i2 = 0; i2 < size6; i2++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(((cWbN6pumKk) this.o0000OOO.get(i2)).toString());
            }
        }
        ArrayList arrayList = this.o0000o0;
        if (arrayList != null && (size4 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i3 = 0; i3 < size4; i3++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(((cWbN6pumKk) this.o0000o0.get(i3)).toString());
            }
        }
        ArrayList arrayList2 = this.o0000Oo0;
        if (arrayList2 != null && (size3 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i4 = 0; i4 < size3; i4++) {
                eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) this.o0000Oo0.get(i4);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i4);
                printWriter.print(": ");
                printWriter.println(eyd3oxazgv.toString());
                eyd3oxazgv.BsUTWEAMAI(OyIbF7L6XB, printWriter);
            }
        }
        synchronized (this) {
            try {
                ArrayList arrayList3 = this.o0000Oo;
                if (arrayList3 != null && (size2 = arrayList3.size()) > 0) {
                    printWriter.print(str);
                    printWriter.println("Back Stack Indices:");
                    for (int i5 = 0; i5 < size2; i5++) {
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i5);
                        printWriter.print(": ");
                        printWriter.println((eyd3OXAZgV) this.o0000Oo.get(i5));
                    }
                }
                ArrayList arrayList4 = this.o0000OOo;
                if (arrayList4 != null && arrayList4.size() > 0) {
                    printWriter.print(str);
                    printWriter.print("mAvailBackStackIndices: ");
                    printWriter.println(Arrays.toString(this.o0000OOo.toArray()));
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        ArrayList arrayList5 = this.o000;
        if (arrayList5 != null && (size = arrayList5.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Pending Actions:");
            for (int i6 = 0; i6 < size; i6++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println((eyd3OXAZgV) this.o000.get(i6));
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.o0000oOo);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.o0000OoO);
        if (this.o0000ooO != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.o0000ooO);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.o0000o0O);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.o000O0O);
        printWriter.print(" mStopped=");
        printWriter.print(this.o000Oo0);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.o0000o0o);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v0, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v9, resolved type: oOOO0O0O.OooOO0.cWbN6pumKk} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOoO(int r20, int r21, java.util.ArrayList r22, java.util.ArrayList r23) {
        /*
            r19 = this;
            r7 = r19
            r0 = r20
            r8 = r21
            r9 = r22
            r10 = r23
            java.lang.Object r1 = r9.get(r0)
            oOOO0O0O.OooOO0.eyd3OXAZgV r1 = (oOOO0O0O.OooOO0.eyd3OXAZgV) r1
            boolean r11 = r1.OooO0o
            java.util.ArrayList r1 = r7.o000O00
            if (r1 != 0) goto L_0x001e
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r7.o000O00 = r1
            goto L_0x0021
        L_0x001e:
            r1.clear()
        L_0x0021:
            java.util.ArrayList r1 = r7.o000O00
            java.util.ArrayList r2 = r7.o0000OOO
            r1.addAll(r2)
            oOOO0O0O.OooOO0.cWbN6pumKk r1 = r7.o000O000
            r2 = r0
            r3 = 0
        L_0x002c:
            r13 = 1
            if (r2 >= r8) goto L_0x0153
            java.lang.Object r4 = r9.get(r2)
            oOOO0O0O.OooOO0.eyd3OXAZgV r4 = (oOOO0O0O.OooOO0.eyd3OXAZgV) r4
            java.lang.Object r5 = r10.get(r2)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L_0x010e
            java.util.ArrayList r5 = r7.o000O00
            r15 = 0
        L_0x0044:
            java.util.ArrayList r12 = r4.OooO0OO
            int r14 = r12.size()
            if (r15 >= r14) goto L_0x013f
            java.lang.Object r14 = r12.get(r15)
            oOOO0O0O.OooOO0.Wja3o2vx62 r14 = (oOOO0O0O.OooOO0.Wja3o2vx62) r14
            int r6 = r14.HISPj7KHQ7
            if (r6 == r13) goto L_0x00fe
            r13 = 2
            r0 = 9
            if (r6 == r13) goto L_0x0091
            r13 = 3
            if (r6 == r13) goto L_0x007c
            r13 = 6
            if (r6 == r13) goto L_0x007c
            r13 = 7
            if (r6 == r13) goto L_0x0079
            r13 = 8
            if (r6 == r13) goto L_0x0069
            goto L_0x0076
        L_0x0069:
            oOOO0O0O.OooOO0.Wja3o2vx62 r6 = new oOOO0O0O.OooOO0.Wja3o2vx62
            r6.<init>(r0, r1)
            r12.add(r15, r6)
            int r15 = r15 + 1
            oOOO0O0O.OooOO0.cWbN6pumKk r0 = r14.DxDJysLV5r
            r1 = r0
        L_0x0076:
            r9 = 1
            goto L_0x0104
        L_0x0079:
            r9 = 1
            goto L_0x00ff
        L_0x007c:
            oOOO0O0O.OooOO0.cWbN6pumKk r6 = r14.DxDJysLV5r
            r5.remove(r6)
            oOOO0O0O.OooOO0.cWbN6pumKk r6 = r14.DxDJysLV5r
            if (r6 != r1) goto L_0x0076
            oOOO0O0O.OooOO0.Wja3o2vx62 r1 = new oOOO0O0O.OooOO0.Wja3o2vx62
            r1.<init>(r0, r6)
            r12.add(r15, r1)
            int r15 = r15 + 1
            r1 = 0
            goto L_0x0076
        L_0x0091:
            oOOO0O0O.OooOO0.cWbN6pumKk r6 = r14.DxDJysLV5r
            int r13 = r6.o0000o0O
            int r17 = r5.size()
            r16 = 1
            int r17 = r17 + -1
            r0 = r17
            r17 = 0
        L_0x00a1:
            if (r0 < 0) goto L_0x00ef
            java.lang.Object r18 = r5.get(r0)
            r10 = r18
            oOOO0O0O.OooOO0.cWbN6pumKk r10 = (oOOO0O0O.OooOO0.cWbN6pumKk) r10
            int r9 = r10.o0000o0O
            if (r9 != r13) goto L_0x00e7
            if (r10 != r6) goto L_0x00b5
            r9 = 1
            r17 = 1
            goto L_0x00e8
        L_0x00b5:
            if (r10 != r1) goto L_0x00c4
            oOOO0O0O.OooOO0.Wja3o2vx62 r1 = new oOOO0O0O.OooOO0.Wja3o2vx62
            r9 = 9
            r1.<init>(r9, r10)
            r12.add(r15, r1)
            int r15 = r15 + 1
            r1 = 0
        L_0x00c4:
            oOOO0O0O.OooOO0.Wja3o2vx62 r9 = new oOOO0O0O.OooOO0.Wja3o2vx62
            r18 = r1
            r1 = 3
            r9.<init>(r1, r10)
            int r1 = r14.Wja3o2vx62
            r9.Wja3o2vx62 = r1
            int r1 = r14.BsUTWEAMAI
            r9.BsUTWEAMAI = r1
            int r1 = r14.eyd3OXAZgV
            r9.eyd3OXAZgV = r1
            int r1 = r14.R7N8DF4OVS
            r9.R7N8DF4OVS = r1
            r12.add(r15, r9)
            r5.remove(r10)
            r9 = 1
            int r15 = r15 + r9
            r1 = r18
            goto L_0x00e8
        L_0x00e7:
            r9 = 1
        L_0x00e8:
            int r0 = r0 + -1
            r9 = r22
            r10 = r23
            goto L_0x00a1
        L_0x00ef:
            r9 = 1
            if (r17 == 0) goto L_0x00f8
            r12.remove(r15)
            int r15 = r15 + -1
            goto L_0x0104
        L_0x00f8:
            r14.HISPj7KHQ7 = r9
            r5.add(r6)
            goto L_0x0104
        L_0x00fe:
            r9 = r13
        L_0x00ff:
            oOOO0O0O.OooOO0.cWbN6pumKk r0 = r14.DxDJysLV5r
            r5.add(r0)
        L_0x0104:
            int r15 = r15 + r9
            r0 = r20
            r10 = r23
            r13 = r9
            r9 = r22
            goto L_0x0044
        L_0x010e:
            java.util.ArrayList r0 = r7.o000O00
            r5 = 0
        L_0x0111:
            java.util.ArrayList r6 = r4.OooO0OO
            int r9 = r6.size()
            if (r5 >= r9) goto L_0x013f
            java.lang.Object r6 = r6.get(r5)
            oOOO0O0O.OooOO0.Wja3o2vx62 r6 = (oOOO0O0O.OooOO0.Wja3o2vx62) r6
            int r9 = r6.HISPj7KHQ7
            r10 = 1
            if (r9 == r10) goto L_0x0136
            r10 = 3
            if (r9 == r10) goto L_0x0130
            switch(r9) {
                case 6: goto L_0x0130;
                case 7: goto L_0x0137;
                case 8: goto L_0x012e;
                case 9: goto L_0x012b;
                default: goto L_0x012a;
            }
        L_0x012a:
            goto L_0x013c
        L_0x012b:
            oOOO0O0O.OooOO0.cWbN6pumKk r1 = r6.DxDJysLV5r
            goto L_0x013c
        L_0x012e:
            r1 = 0
            goto L_0x013c
        L_0x0130:
            oOOO0O0O.OooOO0.cWbN6pumKk r6 = r6.DxDJysLV5r
            r0.add(r6)
            goto L_0x013c
        L_0x0136:
            r10 = 3
        L_0x0137:
            oOOO0O0O.OooOO0.cWbN6pumKk r6 = r6.DxDJysLV5r
            r0.remove(r6)
        L_0x013c:
            int r5 = r5 + 1
            goto L_0x0111
        L_0x013f:
            if (r3 != 0) goto L_0x0148
            boolean r0 = r4.HISPj7KHQ7
            if (r0 == 0) goto L_0x0146
            goto L_0x0148
        L_0x0146:
            r3 = 0
            goto L_0x0149
        L_0x0148:
            r3 = 1
        L_0x0149:
            int r2 = r2 + 1
            r0 = r20
            r9 = r22
            r10 = r23
            goto L_0x002c
        L_0x0153:
            java.util.ArrayList r0 = r7.o000O00
            r0.clear()
            if (r11 != 0) goto L_0x0168
            r6 = 0
            r1 = r19
            r2 = r22
            r3 = r23
            r4 = r20
            r5 = r21
            oOOO0O0O.OooOO0.C0410OooOOo.OooO0OO(r1, r2, r3, r4, r5, r6)
        L_0x0168:
            r0 = r20
        L_0x016a:
            r9 = -1
            if (r0 >= r8) goto L_0x019b
            r10 = r22
            java.lang.Object r1 = r10.get(r0)
            oOOO0O0O.OooOO0.eyd3OXAZgV r1 = (oOOO0O0O.OooOO0.eyd3OXAZgV) r1
            r12 = r23
            java.lang.Object r2 = r12.get(r0)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x0191
            r1.Wja3o2vx62(r9)
            int r2 = r8 + -1
            if (r0 != r2) goto L_0x018c
            r2 = 1
            goto L_0x018d
        L_0x018c:
            r2 = 0
        L_0x018d:
            r1.cWbN6pumKk(r2)
            goto L_0x0198
        L_0x0191:
            r2 = 1
            r1.Wja3o2vx62(r2)
            r1.R7N8DF4OVS()
        L_0x0198:
            int r0 = r0 + 1
            goto L_0x016a
        L_0x019b:
            r10 = r22
            r12 = r23
            if (r11 == 0) goto L_0x01f3
            oOOO0O0O.OooOo0.DxDJysLV5r r0 = new oOOO0O0O.OooOo0.DxDJysLV5r
            r0.<init>()
            r7.DxDJysLV5r(r0)
            int r1 = r8 + -1
            r13 = r20
        L_0x01ad:
            if (r1 < r13) goto L_0x01d5
            java.lang.Object r2 = r10.get(r1)
            oOOO0O0O.OooOO0.eyd3OXAZgV r2 = (oOOO0O0O.OooOO0.eyd3OXAZgV) r2
            java.lang.Object r3 = r12.get(r1)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            r3.getClass()
            r3 = 0
        L_0x01bf:
            java.util.ArrayList r4 = r2.OooO0OO
            int r5 = r4.size()
            if (r3 >= r5) goto L_0x01d2
            java.lang.Object r4 = r4.get(r3)
            oOOO0O0O.OooOO0.Wja3o2vx62 r4 = (oOOO0O0O.OooOO0.Wja3o2vx62) r4
            oOOO0O0O.OooOO0.cWbN6pumKk r4 = r4.DxDJysLV5r
            int r3 = r3 + 1
            goto L_0x01bf
        L_0x01d2:
            int r1 = r1 + -1
            goto L_0x01ad
        L_0x01d5:
            int r1 = r0.o0000OO
            r2 = 0
        L_0x01d8:
            if (r2 >= r1) goto L_0x01f5
            java.lang.Object[] r3 = r0.o0000OO0
            r3 = r3[r2]
            oOOO0O0O.OooOO0.cWbN6pumKk r3 = (oOOO0O0O.OooOO0.cWbN6pumKk) r3
            boolean r4 = r3.o0000OO0
            if (r4 != 0) goto L_0x01f0
            android.view.View r4 = r3.o000OOoO
            float r5 = r4.getAlpha()
            r3.o000O0 = r5
            r3 = 0
            r4.setAlpha(r3)
        L_0x01f0:
            int r2 = r2 + 1
            goto L_0x01d8
        L_0x01f3:
            r13 = r20
        L_0x01f5:
            if (r8 == r13) goto L_0x020d
            if (r11 == 0) goto L_0x020d
            r6 = 1
            r1 = r19
            r2 = r22
            r3 = r23
            r4 = r20
            r5 = r21
            oOOO0O0O.OooOO0.C0410OooOOo.OooO0OO(r1, r2, r3, r4, r5, r6)
            int r0 = r7.o0000o0O
            r1 = 1
            r7.Oooo0OO(r0, r1)
        L_0x020d:
            if (r13 >= r8) goto L_0x0250
            java.lang.Object r0 = r10.get(r13)
            oOOO0O0O.OooOO0.eyd3OXAZgV r0 = (oOOO0O0O.OooOO0.eyd3OXAZgV) r0
            java.lang.Object r1 = r12.get(r13)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x0249
            int r1 = r0.OyIbF7L6XB
            if (r1 < 0) goto L_0x0249
            monitor-enter(r19)
            java.util.ArrayList r2 = r7.o0000Oo     // Catch:{ all -> 0x0238 }
            r3 = 0
            r2.set(r1, r3)     // Catch:{ all -> 0x0238 }
            java.util.ArrayList r2 = r7.o0000OOo     // Catch:{ all -> 0x0238 }
            if (r2 != 0) goto L_0x023a
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x0238 }
            r2.<init>()     // Catch:{ all -> 0x0238 }
            r7.o0000OOo = r2     // Catch:{ all -> 0x0238 }
            goto L_0x023a
        L_0x0238:
            r0 = move-exception
            goto L_0x0247
        L_0x023a:
            java.util.ArrayList r2 = r7.o0000OOo     // Catch:{ all -> 0x0238 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0238 }
            r2.add(r1)     // Catch:{ all -> 0x0238 }
            monitor-exit(r19)     // Catch:{ all -> 0x0238 }
            r0.OyIbF7L6XB = r9
            goto L_0x024a
        L_0x0247:
            monitor-exit(r19)     // Catch:{ all -> 0x0238 }
            throw r0
        L_0x0249:
            r3 = 0
        L_0x024a:
            r0.getClass()
            int r13 = r13 + 1
            goto L_0x020d
        L_0x0250:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.supportv1.v4.app.Wja3o2vx62.OooOoO(int, int, java.util.ArrayList, java.util.ArrayList):void");
    }

    /* JADX INFO: finally extract failed */
    public final boolean OooOoO0() {
        boolean z;
        OooOo();
        boolean z2 = false;
        while (true) {
            ArrayList arrayList = this.o000O0;
            ArrayList arrayList2 = this.o000O00O;
            synchronized (this) {
                try {
                    ArrayList arrayList3 = this.o000;
                    if (arrayList3 != null) {
                        if (arrayList3.size() != 0) {
                            int size = this.o000.size();
                            int i = 0;
                            z = false;
                            while (i < size) {
                                eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) this.o000.get(i);
                                eyd3oxazgv.getClass();
                                arrayList.add(eyd3oxazgv);
                                arrayList2.add(Boolean.FALSE);
                                if (eyd3oxazgv.HISPj7KHQ7) {
                                    Wja3o2vx62 wja3o2vx62 = eyd3oxazgv.OooO00o;
                                    if (wja3o2vx62.o0000Oo0 == null) {
                                        wja3o2vx62.o0000Oo0 = new ArrayList();
                                    }
                                    wja3o2vx62.o0000Oo0.add(eyd3oxazgv);
                                }
                                i++;
                                z = true;
                            }
                            this.o000.clear();
                            this.o0000oOo.R7N8DF4OVS().removeCallbacks(this.o0000o);
                        }
                    }
                    z = false;
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            if (!z) {
                break;
            }
            this.o0000oO0 = true;
            try {
                Oooo(this.o000O0, this.o000O00O);
                SJowARcXwM();
                z2 = true;
            } catch (Throwable th2) {
                SJowARcXwM();
                throw th2;
            }
        }
        if (this.o0000oOO) {
            this.o0000oOO = false;
            OoooOo0();
        }
        cWbN6pumKk();
        return z2;
    }

    public final void OooOoOO(ArrayList arrayList, ArrayList arrayList2) {
    }

    public final cWbN6pumKk OooOoo(String str) {
        ArrayList arrayList = this.o0000OOO;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) arrayList.get(size);
            if (cwbn6pumkk != null && str.equals(cwbn6pumkk.o000OO00)) {
                return cwbn6pumkk;
            }
        }
        SparseArray sparseArray = this.o0000OO;
        if (sparseArray == null) {
            return null;
        }
        for (int size2 = sparseArray.size() - 1; size2 >= 0; size2--) {
            cWbN6pumKk cwbn6pumkk2 = (cWbN6pumKk) this.o0000OO.valueAt(size2);
            if (cwbn6pumkk2 != null && str.equals(cwbn6pumkk2.o000OO00)) {
                return cwbn6pumkk2;
            }
        }
        return null;
    }

    public final cWbN6pumKk OooOoo0(int i) {
        ArrayList arrayList = this.o0000OOO;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) arrayList.get(size);
            if (cwbn6pumkk != null && cwbn6pumkk.o0000oO0 == i) {
                return cwbn6pumkk;
            }
        }
        SparseArray sparseArray = this.o0000OO;
        if (sparseArray == null) {
            return null;
        }
        for (int size2 = sparseArray.size() - 1; size2 >= 0; size2--) {
            cWbN6pumKk cwbn6pumkk2 = (cWbN6pumKk) this.o0000OO.valueAt(size2);
            if (cwbn6pumkk2 != null && cwbn6pumkk2.o0000oO0 == i) {
                return cwbn6pumkk2;
            }
        }
        return null;
    }

    public final cWbN6pumKk OooOooO(String str) {
        SparseArray sparseArray = this.o0000OO;
        if (sparseArray != null) {
            for (int size = sparseArray.size() - 1; size >= 0; size--) {
                cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) this.o0000OO.valueAt(size);
                if (cwbn6pumkk != null) {
                    if (!str.equals(cwbn6pumkk.o000OoOO)) {
                        Wja3o2vx62 wja3o2vx62 = cwbn6pumkk.o0000Oo;
                        cwbn6pumkk = wja3o2vx62 != null ? wja3o2vx62.OooOooO(str) : null;
                    }
                    if (cwbn6pumkk != null) {
                        return cwbn6pumkk;
                    }
                }
            }
        }
        return null;
    }

    public final void Oooo(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList != null && !arrayList.isEmpty()) {
            if (arrayList2 == null || arrayList.size() != arrayList2.size()) {
                throw new IllegalStateException("Internal error with the back stack records");
            }
            OooOoOO(arrayList, arrayList2);
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i < size) {
                if (!((eyd3OXAZgV) arrayList.get(i)).OooO0o) {
                    if (i2 != i) {
                        OooOoO(i2, i, arrayList, arrayList2);
                    }
                    i2 = i + 1;
                    if (((Boolean) arrayList2.get(i)).booleanValue()) {
                        while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((eyd3OXAZgV) arrayList.get(i2)).OooO0o) {
                            i2++;
                        }
                    }
                    OooOoO(i, i2, arrayList, arrayList2);
                    i = i2 - 1;
                }
                i++;
            }
            if (i2 != size) {
                OooOoO(i2, size, arrayList, arrayList2);
            }
        }
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:14:0x0034 */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0034 A[SYNTHETIC, Splitter:B:14:0x0034] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 Oooo000(oOOO0O0O.OooOO0.cWbN6pumKk r6, int r7, boolean r8, int r9) {
        /*
            r5 = this;
            oOOO0O0O.OooOO0.R7N8DF4OVS r6 = r6.o0000OO
            if (r6 != 0) goto L_0x0006
            r6 = 0
            goto L_0x0008
        L_0x0006:
            int r6 = r6.DxDJysLV5r
        L_0x0008:
            if (r6 == 0) goto L_0x005c
            oOOO0O0O.OooOO0.OooO0OO r0 = r5.o0000oOo
            android.content.Context r0 = r0.BsUTWEAMAI()
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r0 = r0.getResourceTypeName(r6)
            java.lang.String r1 = "anim"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0034
            oOOO0O0O.OooOO0.OooO0OO r1 = r5.o0000oOo     // Catch:{ NotFoundException -> 0x0032, RuntimeException -> 0x0034 }
            android.content.Context r1 = r1.BsUTWEAMAI()     // Catch:{ NotFoundException -> 0x0032, RuntimeException -> 0x0034 }
            android.view.animation.Animation r1 = android.view.animation.AnimationUtils.loadAnimation(r1, r6)     // Catch:{ NotFoundException -> 0x0032, RuntimeException -> 0x0034 }
            if (r1 == 0) goto L_0x005c
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r2 = new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62     // Catch:{ NotFoundException -> 0x0032, RuntimeException -> 0x0034 }
            r2.<init>((android.view.animation.Animation) r1)     // Catch:{ NotFoundException -> 0x0032, RuntimeException -> 0x0034 }
            return r2
        L_0x0032:
            r6 = move-exception
            throw r6
        L_0x0034:
            oOOO0O0O.OooOO0.OooO0OO r1 = r5.o0000oOo     // Catch:{ RuntimeException -> 0x0046 }
            android.content.Context r1 = r1.BsUTWEAMAI()     // Catch:{ RuntimeException -> 0x0046 }
            android.animation.Animator r1 = android.animation.AnimatorInflater.loadAnimator(r1, r6)     // Catch:{ RuntimeException -> 0x0046 }
            if (r1 == 0) goto L_0x005c
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r2 = new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62     // Catch:{ RuntimeException -> 0x0046 }
            r2.<init>((android.animation.Animator) r1)     // Catch:{ RuntimeException -> 0x0046 }
            return r2
        L_0x0046:
            r1 = move-exception
            if (r0 != 0) goto L_0x005b
            oOOO0O0O.OooOO0.OooO0OO r0 = r5.o0000oOo
            android.content.Context r0 = r0.BsUTWEAMAI()
            android.view.animation.Animation r6 = android.view.animation.AnimationUtils.loadAnimation(r0, r6)
            if (r6 == 0) goto L_0x005c
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r7 = new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62
            r7.<init>((android.view.animation.Animation) r6)
            return r7
        L_0x005b:
            throw r1
        L_0x005c:
            r6 = 0
            if (r7 != 0) goto L_0x0060
            return r6
        L_0x0060:
            r0 = 4097(0x1001, float:5.741E-42)
            if (r7 == r0) goto L_0x007a
            r0 = 4099(0x1003, float:5.744E-42)
            if (r7 == r0) goto L_0x0074
            r0 = 8194(0x2002, float:1.1482E-41)
            if (r7 == r0) goto L_0x006e
            r7 = -1
            goto L_0x007f
        L_0x006e:
            if (r8 == 0) goto L_0x0072
            r7 = 3
            goto L_0x007f
        L_0x0072:
            r7 = 4
            goto L_0x007f
        L_0x0074:
            if (r8 == 0) goto L_0x0078
            r7 = 5
            goto L_0x007f
        L_0x0078:
            r7 = 6
            goto L_0x007f
        L_0x007a:
            if (r8 == 0) goto L_0x007e
            r7 = 1
            goto L_0x007f
        L_0x007e:
            r7 = 2
        L_0x007f:
            if (r7 >= 0) goto L_0x0082
            return r6
        L_0x0082:
            r0 = 220(0xdc, double:1.087E-321)
            android.view.animation.DecelerateInterpolator r8 = o000O0Oo
            r2 = 1064933786(0x3f79999a, float:0.975)
            r3 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            switch(r7) {
                case 1: goto L_0x00fe;
                case 2: goto L_0x00f4;
                case 3: goto L_0x00ea;
                case 4: goto L_0x00dd;
                case 5: goto L_0x00c7;
                case 6: goto L_0x00b1;
                default: goto L_0x008f;
            }
        L_0x008f:
            if (r9 != 0) goto L_0x0109
            oOOO0O0O.OooOO0.OooO0OO r7 = r5.o0000oOo
            oOOO0O0O.OooOO0.OyIbF7L6XB r7 = (oOOO0O0O.OooOO0.OyIbF7L6XB) r7
            android.supportv1.v4.app.FragmentActivity r7 = r7.o0000OOO
            android.view.Window r7 = r7.getWindow()
            if (r7 == 0) goto L_0x0109
            oOOO0O0O.OooOO0.OooO0OO r7 = r5.o0000oOo
            oOOO0O0O.OooOO0.OyIbF7L6XB r7 = (oOOO0O0O.OooOO0.OyIbF7L6XB) r7
            android.supportv1.v4.app.FragmentActivity r7 = r7.o0000OOO
            android.view.Window r7 = r7.getWindow()
            if (r7 != 0) goto L_0x00aa
            goto L_0x0109
        L_0x00aa:
            android.view.WindowManager$LayoutParams r7 = r7.getAttributes()
            int r7 = r7.windowAnimations
            goto L_0x0109
        L_0x00b1:
            oOOO0O0O.OooOO0.OooO0OO r6 = r5.o0000oOo
            r6.getClass()
            android.view.animation.AlphaAnimation r6 = new android.view.animation.AlphaAnimation
            r6.<init>(r4, r3)
            r6.setInterpolator(r8)
            r6.setDuration(r0)
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r7 = new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62
            r7.<init>((android.view.animation.Animation) r6)
            return r7
        L_0x00c7:
            oOOO0O0O.OooOO0.OooO0OO r6 = r5.o0000oOo
            r6.getClass()
            android.view.animation.AlphaAnimation r6 = new android.view.animation.AlphaAnimation
            r6.<init>(r3, r4)
            r6.setInterpolator(r8)
            r6.setDuration(r0)
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r7 = new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62
            r7.<init>((android.view.animation.Animation) r6)
            return r7
        L_0x00dd:
            oOOO0O0O.OooOO0.OooO0OO r6 = r5.o0000oOo
            r6.getClass()
            r6 = 1065982362(0x3f89999a, float:1.075)
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r6 = Oooo00o(r4, r6, r4, r3)
            return r6
        L_0x00ea:
            oOOO0O0O.OooOO0.OooO0OO r6 = r5.o0000oOo
            r6.getClass()
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r6 = Oooo00o(r2, r4, r3, r4)
            return r6
        L_0x00f4:
            oOOO0O0O.OooOO0.OooO0OO r6 = r5.o0000oOo
            r6.getClass()
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r6 = Oooo00o(r4, r2, r4, r3)
            return r6
        L_0x00fe:
            oOOO0O0O.OooOO0.OooO0OO r6 = r5.o0000oOo
            r6.getClass()
            r6 = 1066401792(0x3f900000, float:1.125)
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r6 = Oooo00o(r6, r4, r3, r4)
        L_0x0109:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: android.supportv1.v4.app.Wja3o2vx62.Oooo000(oOOO0O0O.OooOO0.cWbN6pumKk, int, boolean, int):com.moloco.sdk.acm.eventprocessing.Wja3o2vx62");
    }

    public final void Oooo00O(cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk.o000OoO < 0) {
            int i = this.o0000oo0;
            this.o0000oo0 = i + 1;
            cwbn6pumkk.OooOOo(i, this.o0000ooO);
            if (this.o0000OO == null) {
                this.o0000OO = new SparseArray();
            }
            this.o0000OO.put(cwbn6pumkk.o000OoO, cwbn6pumkk);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:92:0x013f  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0141  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0145  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Oooo0O0(oOOO0O0O.OooOO0.cWbN6pumKk r11) {
        /*
            r10 = this;
            if (r11 != 0) goto L_0x0003
            return
        L_0x0003:
            int r0 = r10.o0000o0O
            boolean r1 = r11.o000O0Oo
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x0013
            int r1 = r11.o0000OOo
            if (r1 <= 0) goto L_0x0015
            int r0 = java.lang.Math.min(r0, r3)
        L_0x0013:
            r6 = r0
            goto L_0x001a
        L_0x0015:
            int r0 = java.lang.Math.min(r0, r2)
            goto L_0x0013
        L_0x001a:
            oOOO0O0O.OooOO0.R7N8DF4OVS r0 = r11.o0000OO
            if (r0 != 0) goto L_0x0020
            r7 = r2
            goto L_0x0023
        L_0x0020:
            int r1 = r0.BsUTWEAMAI
            r7 = r1
        L_0x0023:
            if (r0 != 0) goto L_0x0027
            r8 = r2
            goto L_0x002a
        L_0x0027:
            int r0 = r0.R7N8DF4OVS
            r8 = r0
        L_0x002a:
            r9 = 0
            r4 = r10
            r5 = r11
            r4.Oooo0o0(r5, r6, r7, r8, r9)
            android.view.View r0 = r11.o000OOoO
            if (r0 == 0) goto L_0x00b7
            android.view.ViewGroup r0 = r11.o0000o0
            if (r0 == 0) goto L_0x0053
            java.util.ArrayList r1 = r10.o0000OOO
            int r4 = r1.indexOf(r11)
            int r4 = r4 - r3
        L_0x003f:
            if (r4 < 0) goto L_0x0053
            java.lang.Object r5 = r1.get(r4)
            oOOO0O0O.OooOO0.cWbN6pumKk r5 = (oOOO0O0O.OooOO0.cWbN6pumKk) r5
            android.view.ViewGroup r6 = r5.o0000o0
            if (r6 != r0) goto L_0x0050
            android.view.View r6 = r5.o000OOoO
            if (r6 == 0) goto L_0x0050
            goto L_0x0054
        L_0x0050:
            int r4 = r4 + -1
            goto L_0x003f
        L_0x0053:
            r5 = 0
        L_0x0054:
            if (r5 == 0) goto L_0x006e
            android.view.View r0 = r5.o000OOoO
            android.view.ViewGroup r1 = r11.o0000o0
            int r0 = r1.indexOfChild(r0)
            android.view.View r4 = r11.o000OOoO
            int r4 = r1.indexOfChild(r4)
            if (r4 >= r0) goto L_0x006e
            r1.removeViewAt(r4)
            android.view.View r4 = r11.o000OOoO
            r1.addView(r4, r0)
        L_0x006e:
            boolean r0 = r11.o000O0O
            if (r0 == 0) goto L_0x00b7
            android.view.ViewGroup r0 = r11.o0000o0
            if (r0 == 0) goto L_0x00b7
            float r0 = r11.o000O0
            r1 = 0
            int r4 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r4 <= 0) goto L_0x0082
            android.view.View r4 = r11.o000OOoO
            r4.setAlpha(r0)
        L_0x0082:
            r11.o000O0 = r1
            r11.o000O0O = r2
            oOOO0O0O.OooOO0.R7N8DF4OVS r0 = r11.o0000OO
            if (r0 != 0) goto L_0x008c
            r1 = r2
            goto L_0x008e
        L_0x008c:
            int r1 = r0.BsUTWEAMAI
        L_0x008e:
            if (r0 != 0) goto L_0x0092
            r0 = r2
            goto L_0x0094
        L_0x0092:
            int r0 = r0.R7N8DF4OVS
        L_0x0094:
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r0 = r10.Oooo000(r11, r1, r3, r0)
            if (r0 == 0) goto L_0x00b7
            android.view.View r1 = r11.o000OOoO
            o000oOoO(r1, r0)
            java.lang.Object r1 = r0.o0000OO
            android.view.animation.Animation r1 = (android.view.animation.Animation) r1
            if (r1 == 0) goto L_0x00ab
            android.view.View r0 = r11.o000OOoO
            r0.startAnimation(r1)
            goto L_0x00b7
        L_0x00ab:
            android.view.View r1 = r11.o000OOoO
            java.lang.Object r0 = r0.o0000OOO
            android.animation.Animator r0 = (android.animation.Animator) r0
            r0.setTarget(r1)
            r0.start()
        L_0x00b7:
            boolean r0 = r11.o0000ooO
            if (r0 == 0) goto L_0x014a
            android.view.View r0 = r11.o000OOoO
            if (r0 == 0) goto L_0x0148
            oOOO0O0O.OooOO0.R7N8DF4OVS r0 = r11.o0000OO
            if (r0 != 0) goto L_0x00c5
            r1 = r2
            goto L_0x00c7
        L_0x00c5:
            int r1 = r0.BsUTWEAMAI
        L_0x00c7:
            boolean r4 = r11.o0000oo0
            r3 = r3 ^ r4
            if (r0 != 0) goto L_0x00ce
            r0 = r2
            goto L_0x00d0
        L_0x00ce:
            int r0 = r0.R7N8DF4OVS
        L_0x00d0:
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r0 = r10.Oooo000(r11, r1, r3, r0)
            if (r0 == 0) goto L_0x0111
            java.lang.Object r1 = r0.o0000OOO
            android.animation.Animator r1 = (android.animation.Animator) r1
            if (r1 == 0) goto L_0x0111
            android.view.View r3 = r11.o000OOoO
            r1.setTarget(r3)
            boolean r3 = r11.o0000oo0
            if (r3 == 0) goto L_0x0103
            oOOO0O0O.OooOO0.R7N8DF4OVS r3 = r11.o0000OO
            if (r3 != 0) goto L_0x00eb
            r3 = r2
            goto L_0x00ed
        L_0x00eb:
            boolean r3 = r3.eyd3OXAZgV
        L_0x00ed:
            if (r3 == 0) goto L_0x00f3
            r11.OooOOo0(r2)
            goto L_0x0108
        L_0x00f3:
            android.view.ViewGroup r3 = r11.o0000o0
            android.view.View r4 = r11.o000OOoO
            r3.startViewTransition(r4)
            oOOO0O0O.OooOO0.OooO0o r5 = new oOOO0O0O.OooOO0.OooO0o
            r5.<init>(r3, r4, r11)
            r1.addListener(r5)
            goto L_0x0108
        L_0x0103:
            android.view.View r3 = r11.o000OOoO
            r3.setVisibility(r2)
        L_0x0108:
            android.view.View r3 = r11.o000OOoO
            o000oOoO(r3, r0)
            r1.start()
            goto L_0x0148
        L_0x0111:
            if (r0 == 0) goto L_0x0124
            android.view.View r1 = r11.o000OOoO
            o000oOoO(r1, r0)
            android.view.View r1 = r11.o000OOoO
            java.lang.Object r0 = r0.o0000OO
            android.view.animation.Animation r0 = (android.view.animation.Animation) r0
            r1.startAnimation(r0)
            r0.start()
        L_0x0124:
            boolean r0 = r11.o0000oo0
            if (r0 == 0) goto L_0x0135
            oOOO0O0O.OooOO0.R7N8DF4OVS r0 = r11.o0000OO
            if (r0 != 0) goto L_0x012e
            r0 = r2
            goto L_0x0130
        L_0x012e:
            boolean r0 = r0.eyd3OXAZgV
        L_0x0130:
            if (r0 != 0) goto L_0x0135
            r0 = 8
            goto L_0x0136
        L_0x0135:
            r0 = r2
        L_0x0136:
            android.view.View r1 = r11.o000OOoO
            r1.setVisibility(r0)
            oOOO0O0O.OooOO0.R7N8DF4OVS r0 = r11.o0000OO
            if (r0 != 0) goto L_0x0141
            r0 = r2
            goto L_0x0143
        L_0x0141:
            boolean r0 = r0.eyd3OXAZgV
        L_0x0143:
            if (r0 == 0) goto L_0x0148
            r11.OooOOo0(r2)
        L_0x0148:
            r11.o0000ooO = r2
        L_0x014a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.supportv1.v4.app.Wja3o2vx62.Oooo0O0(oOOO0O0O.OooOO0.cWbN6pumKk):void");
    }

    public final void Oooo0OO(int i, boolean z) {
        if (this.o0000oOo == null && i != 0) {
            throw new IllegalStateException("No activity");
        } else if (z || i != this.o0000o0O) {
            this.o0000o0O = i;
            if (this.o0000OO != null) {
                ArrayList arrayList = this.o0000OOO;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Oooo0O0((cWbN6pumKk) arrayList.get(i2));
                }
                int size2 = this.o0000OO.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) this.o0000OO.valueAt(i3);
                    if (cwbn6pumkk != null && ((cwbn6pumkk.o000O0Oo || cwbn6pumkk.o0000o) && !cwbn6pumkk.o000O0O)) {
                        Oooo0O0(cwbn6pumkk);
                    }
                }
                OoooOo0();
            }
        }
    }

    public final void Oooo0o() {
        Wja3o2vx62 wja3o2vx62;
        this.o000OoO = null;
        this.o000O0O = false;
        this.o000Oo0 = false;
        ArrayList arrayList = this.o0000OOO;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) arrayList.get(i);
            if (!(cwbn6pumkk == null || (wja3o2vx62 = cwbn6pumkk.o0000Oo) == null)) {
                wja3o2vx62.Oooo0o();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0089, code lost:
        if (r0 != 3) goto L_0x0373;
     */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x030e  */
    /* JADX WARNING: Removed duplicated region for block: B:179:0x033c  */
    /* JADX WARNING: Removed duplicated region for block: B:308:0x05d3  */
    /* JADX WARNING: Removed duplicated region for block: B:310:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Oooo0o0(oOOO0O0O.OooOO0.cWbN6pumKk r19, int r20, int r21, int r22, boolean r23) {
        /*
            r18 = this;
            r6 = r18
            r7 = r19
            boolean r0 = r7.o0000OO0
            r8 = 1
            if (r0 == 0) goto L_0x000d
            boolean r0 = r7.o0000o
            if (r0 == 0) goto L_0x0010
        L_0x000d:
            r0 = r20
            goto L_0x0013
        L_0x0010:
            r0 = r20
            goto L_0x0016
        L_0x0013:
            if (r0 <= r8) goto L_0x0016
            r0 = r8
        L_0x0016:
            boolean r1 = r7.o000O0Oo
            if (r1 == 0) goto L_0x0027
            int r1 = r7.o000O
            if (r0 <= r1) goto L_0x0027
            if (r1 != 0) goto L_0x0026
            int r0 = r7.o0000OOo
            if (r0 <= 0) goto L_0x0026
            r0 = r8
            goto L_0x0027
        L_0x0026:
            r0 = r1
        L_0x0027:
            boolean r1 = r7.o0000o0o
            r9 = 3
            r10 = 2
            if (r1 == 0) goto L_0x0035
            int r1 = r7.o000O
            if (r1 >= r9) goto L_0x0035
            if (r0 <= r10) goto L_0x0035
            r11 = r10
            goto L_0x0036
        L_0x0035:
            r11 = r0
        L_0x0036:
            int r0 = r7.o000O
            oOOO0O0O.R7N8DF4OVS.DxDJysLV5r r12 = r7.o000Oo0
            r14 = 0
            r15 = 0
            r5 = -1
            java.lang.String r4 = "Fragment "
            if (r0 > r11) goto L_0x0376
            boolean r0 = r7.o0000oOo
            if (r0 == 0) goto L_0x004a
            boolean r0 = r7.o000O000
            if (r0 != 0) goto L_0x004a
            return
        L_0x004a:
            android.view.View r0 = r19.Wja3o2vx62()
            if (r0 != 0) goto L_0x005a
            android.animation.Animator r0 = r19.eyd3OXAZgV()
            if (r0 == 0) goto L_0x0057
            goto L_0x005a
        L_0x0057:
            r13 = r4
            r14 = r5
            goto L_0x0081
        L_0x005a:
            oOOO0O0O.OooOO0.R7N8DF4OVS r0 = r19.HISPj7KHQ7()
            r0.HISPj7KHQ7 = r14
            oOOO0O0O.OooOO0.R7N8DF4OVS r0 = r19.HISPj7KHQ7()
            r0.Wja3o2vx62 = r14
            oOOO0O0O.OooOO0.R7N8DF4OVS r0 = r7.o0000OO
            if (r0 != 0) goto L_0x006c
            r2 = r15
            goto L_0x006f
        L_0x006c:
            int r0 = r0.OooO00o
            r2 = r0
        L_0x006f:
            r16 = 1
            r3 = 0
            r17 = 0
            r0 = r18
            r1 = r19
            r13 = r4
            r4 = r17
            r14 = r5
            r5 = r16
            r0.Oooo0o0(r1, r2, r3, r4, r5)
        L_0x0081:
            int r0 = r7.o000O
            if (r0 == 0) goto L_0x008d
            if (r0 == r8) goto L_0x01da
            if (r0 == r10) goto L_0x030c
            if (r0 == r9) goto L_0x033a
            goto L_0x0373
        L_0x008d:
            if (r11 <= 0) goto L_0x01da
            android.os.Bundle r0 = r7.o000O0oO
            if (r0 == 0) goto L_0x00f4
            oOOO0O0O.OooOO0.OooO0OO r1 = r6.o0000oOo
            android.content.Context r1 = r1.BsUTWEAMAI()
            java.lang.ClassLoader r1 = r1.getClassLoader()
            r0.setClassLoader(r1)
            android.os.Bundle r0 = r7.o000O0oO
            java.lang.String r1 = "android:view_state"
            android.util.SparseArray r0 = r0.getSparseParcelableArray(r1)
            r7.o000O0oo = r0
            android.os.Bundle r0 = r7.o000O0oO
            java.lang.String r1 = "android:target_state"
            int r0 = r0.getInt(r1, r14)
            if (r0 != r14) goto L_0x00b6
            r1 = 0
            goto L_0x00c0
        L_0x00b6:
            android.util.SparseArray r1 = r6.o0000OO
            java.lang.Object r1 = r1.get(r0)
            oOOO0O0O.OooOO0.cWbN6pumKk r1 = (oOOO0O0O.OooOO0.cWbN6pumKk) r1
            if (r1 == 0) goto L_0x00e0
        L_0x00c0:
            r7.o0OoO0o = r1
            if (r1 == 0) goto L_0x00ce
            android.os.Bundle r0 = r7.o000O0oO
            java.lang.String r1 = "android:target_req_state"
            int r0 = r0.getInt(r1, r15)
            r7.o000OOO = r0
        L_0x00ce:
            android.os.Bundle r0 = r7.o000O0oO
            java.lang.String r1 = "android:user_visible_hint"
            boolean r0 = r0.getBoolean(r1, r8)
            r7.o000OOo0 = r0
            if (r0 != 0) goto L_0x00f4
            r7.o0000o0o = r8
            if (r11 <= r10) goto L_0x00f4
            r11 = r10
            goto L_0x00f4
        L_0x00e0:
            java.lang.String r1 = "Fragment no longer exists for key android:target_state: index "
            java.lang.StringBuilder r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO(r0, r1)
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            r6.OoooOoO(r1)
            r0 = 0
            throw r0
        L_0x00f4:
            oOOO0O0O.OooOO0.OooO0OO r0 = r6.o0000oOo
            r7.o000 = r0
            oOOO0O0O.OooOO0.cWbN6pumKk r1 = r6.o0000ooO
            r7.o000O00 = r1
            if (r1 == 0) goto L_0x0101
            android.supportv1.v4.app.Wja3o2vx62 r0 = r1.o0000Oo
            goto L_0x0103
        L_0x0101:
            android.supportv1.v4.app.Wja3o2vx62 r0 = r0.o0000OO
        L_0x0103:
            r7.o0000oOO = r0
            oOOO0O0O.OooOO0.cWbN6pumKk r0 = r7.o0OoO0o
            if (r0 == 0) goto L_0x0144
            android.util.SparseArray r1 = r6.o0000OO
            int r0 = r0.o000OoO
            java.lang.Object r0 = r1.get(r0)
            oOOO0O0O.OooOO0.cWbN6pumKk r1 = r7.o0OoO0o
            if (r0 != r1) goto L_0x0123
            int r0 = r1.o000O
            if (r0 >= r8) goto L_0x0144
            r2 = 1
            r3 = 0
            r4 = 0
            r5 = 1
            r0 = r18
            r0.Oooo0o0(r1, r2, r3, r4, r5)
            goto L_0x0144
        L_0x0123:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r13)
            r0.append(r7)
            java.lang.String r1 = " declared target fragment "
            r0.append(r1)
            oOOO0O0O.OooOO0.cWbN6pumKk r1 = r7.o0OoO0o
            r0.append(r1)
            java.lang.String r1 = " that does not belong to this FragmentManager!"
            r0.append(r1)
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L_0x0144:
            oOOO0O0O.OooOO0.OooO0OO r0 = r6.o0000oOo
            r0.getClass()
            r6.OooOO0O(r15)
            r7.o0000Oo0 = r15
            oOOO0O0O.OooOO0.OooO0OO r0 = r6.o0000oOo
            r0.getClass()
            r7.o0000Oo0 = r8
            oOOO0O0O.OooOO0.OooO0OO r0 = r7.o000
            if (r0 != 0) goto L_0x015b
            r0 = 0
            goto L_0x015f
        L_0x015b:
            android.app.Activity r0 = r0.DxDJysLV5r()
        L_0x015f:
            if (r0 == 0) goto L_0x0163
            r7.o0000Oo0 = r8
        L_0x0163:
            boolean r0 = r7.o0000Oo0
            if (r0 == 0) goto L_0x01c3
            oOOO0O0O.OooOO0.cWbN6pumKk r0 = r7.o000O00
            if (r0 != 0) goto L_0x0174
            oOOO0O0O.OooOO0.OooO0OO r0 = r6.o0000oOo
            oOOO0O0O.OooOO0.OyIbF7L6XB r0 = (oOOO0O0O.OooOO0.OyIbF7L6XB) r0
            android.supportv1.v4.app.FragmentActivity r0 = r0.o0000OOO
            r0.getClass()
        L_0x0174:
            oOOO0O0O.OooOO0.OooO0OO r0 = r6.o0000oOo
            r0.getClass()
            r6.OooO0o(r15)
            boolean r0 = r7.o000Ooo
            if (r0 != 0) goto L_0x01b9
            r6.OooOO0o(r15)
            android.os.Bundle r0 = r7.o000O0oO
            android.supportv1.v4.app.Wja3o2vx62 r1 = r7.o0000Oo
            if (r1 == 0) goto L_0x018c
            r1.Oooo0o()
        L_0x018c:
            r7.o000O = r8
            r7.o0000Oo0 = r15
            r7.OooO00o(r0)
            r7.o000Ooo = r8
            boolean r0 = r7.o0000Oo0
            if (r0 == 0) goto L_0x01a2
            android.archv1.lifecycle.c$a r0 = android.archv1.lifecycle.c$a.ON_CREATE
            r12.Wja3o2vx62(r0)
            r6.OooO0oO(r15)
            goto L_0x01c0
        L_0x01a2:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r13)
            r0.append(r7)
            java.lang.String r1 = " did not call through to super.onCreate()"
            r0.append(r1)
            android.supportv1.v4.app.SuperNotCalledException r1 = new android.supportv1.v4.app.SuperNotCalledException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L_0x01b9:
            android.os.Bundle r0 = r7.o000O0oO
            r7.OooOOOo(r0)
            r7.o000O = r8
        L_0x01c0:
            r7.o000O0o0 = r15
            goto L_0x01da
        L_0x01c3:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r13)
            r0.append(r7)
            java.lang.String r1 = " did not call through to super.onAttach()"
            r0.append(r1)
            android.supportv1.v4.app.SuperNotCalledException r1 = new android.supportv1.v4.app.SuperNotCalledException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L_0x01da:
            boolean r0 = r7.o0000oOo
            r1 = 8
            if (r0 == 0) goto L_0x0207
            boolean r0 = r7.o000O00O
            if (r0 != 0) goto L_0x0207
            android.view.LayoutInflater r0 = r19.OooO0oo()
            android.os.Bundle r2 = r7.o000O0oO
            r3 = 0
            r7.OooO0oO(r0, r3, r2)
            android.view.View r0 = r7.o000OOoO
            if (r0 == 0) goto L_0x0204
            r7.o000O0o = r0
            r0.setSaveFromParentEnabled(r15)
            boolean r0 = r7.o0000oo0
            if (r0 == 0) goto L_0x0200
            android.view.View r0 = r7.o000OOoO
            r0.setVisibility(r1)
        L_0x0200:
            r6.OooOOo0(r15)
            goto L_0x0207
        L_0x0204:
            r0 = 0
            r7.o000O0o = r0
        L_0x0207:
            if (r11 <= r8) goto L_0x030c
            boolean r0 = r7.o0000oOo
            if (r0 != 0) goto L_0x02d3
            int r0 = r7.o0000o0O
            if (r0 == 0) goto L_0x0296
            if (r0 == r14) goto L_0x0279
            oOOO0O0O.OooOO0.OooOO0 r2 = r6.o0000OoO
            android.view.View r0 = r2.Wja3o2vx62(r0)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            if (r0 != 0) goto L_0x0297
            boolean r2 = r7.o000OO0O
            if (r2 != 0) goto L_0x0297
            android.content.Context r0 = r19.DxDJysLV5r()     // Catch:{ NotFoundException -> 0x0249 }
            if (r0 == 0) goto L_0x0232
            android.content.res.Resources r0 = r0.getResources()     // Catch:{ NotFoundException -> 0x0249 }
            int r1 = r7.o0000o0O     // Catch:{ NotFoundException -> 0x0249 }
            java.lang.String r0 = r0.getResourceName(r1)     // Catch:{ NotFoundException -> 0x0249 }
            goto L_0x024b
        L_0x0232:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ NotFoundException -> 0x0249 }
            r0.<init>(r13)     // Catch:{ NotFoundException -> 0x0249 }
            r0.append(r7)     // Catch:{ NotFoundException -> 0x0249 }
            java.lang.String r1 = " not attached to a context."
            r0.append(r1)     // Catch:{ NotFoundException -> 0x0249 }
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ NotFoundException -> 0x0249 }
            java.lang.String r0 = r0.toString()     // Catch:{ NotFoundException -> 0x0249 }
            r1.<init>(r0)     // Catch:{ NotFoundException -> 0x0249 }
            throw r1     // Catch:{ NotFoundException -> 0x0249 }
        L_0x0249:
            java.lang.String r0 = "unknown"
        L_0x024b:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "No view found for id 0x"
            r1.<init>(r2)
            int r2 = r7.o0000o0O
            java.lang.String r2 = java.lang.Integer.toHexString(r2)
            r1.append(r2)
            java.lang.String r2 = " ("
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = ") for fragment "
            r1.append(r0)
            r1.append(r7)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            r6.OoooOoO(r0)
            r0 = 0
            throw r0
        L_0x0279:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot create fragment "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r1 = " for a container view with no id"
            r0.append(r1)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            r6.OoooOoO(r1)
            r0 = 0
            throw r0
        L_0x0296:
            r0 = 0
        L_0x0297:
            r7.o0000o0 = r0
            android.view.LayoutInflater r2 = r19.OooO0oo()
            android.os.Bundle r3 = r7.o000O0oO
            r7.OooO0oO(r2, r0, r3)
            android.view.View r2 = r7.o000OOoO
            if (r2 == 0) goto L_0x02d0
            r7.o000O0o = r2
            r2.setSaveFromParentEnabled(r15)
            if (r0 == 0) goto L_0x02b2
            android.view.View r2 = r7.o000OOoO
            r0.addView(r2)
        L_0x02b2:
            boolean r0 = r7.o0000oo0
            if (r0 == 0) goto L_0x02bb
            android.view.View r0 = r7.o000OOoO
            r0.setVisibility(r1)
        L_0x02bb:
            r6.OooOOo0(r15)
            android.view.View r0 = r7.o000OOoO
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x02cc
            android.view.ViewGroup r0 = r7.o0000o0
            if (r0 == 0) goto L_0x02cc
            r0 = r8
            goto L_0x02cd
        L_0x02cc:
            r0 = r15
        L_0x02cd:
            r7.o000O0O = r0
            goto L_0x02d3
        L_0x02d0:
            r0 = 0
            r7.o000O0o = r0
        L_0x02d3:
            android.supportv1.v4.app.Wja3o2vx62 r0 = r7.o0000Oo
            if (r0 == 0) goto L_0x02da
            r0.Oooo0o()
        L_0x02da:
            r7.o000O = r10
            r7.o0000Oo0 = r8
            android.supportv1.v4.app.Wja3o2vx62 r0 = r7.o0000Oo
            if (r0 == 0) goto L_0x02e9
            r0.o000O0O = r15
            r0.o000Oo0 = r15
            r0.OooOo0O(r10)
        L_0x02e9:
            r6.OooO0o0(r15)
            android.view.View r0 = r7.o000OOoO
            if (r0 == 0) goto L_0x0309
            android.util.SparseArray r0 = r7.o000O0oo
            if (r0 == 0) goto L_0x02fc
            android.view.View r1 = r7.o000O0o
            r1.restoreHierarchyState(r0)
            r0 = 0
            r7.o000O0oo = r0
        L_0x02fc:
            r7.o0000Oo0 = r8
            android.view.View r0 = r7.o000OOoO
            if (r0 == 0) goto L_0x0309
            oOOO0O0O.R7N8DF4OVS.DxDJysLV5r r0 = r7.o000Oo0o
            android.archv1.lifecycle.c$a r1 = android.archv1.lifecycle.c$a.ON_CREATE
            r0.Wja3o2vx62(r1)
        L_0x0309:
            r0 = 0
            r7.o000O0oO = r0
        L_0x030c:
            if (r11 <= r10) goto L_0x033a
            android.supportv1.v4.app.Wja3o2vx62 r0 = r7.o0000Oo
            if (r0 == 0) goto L_0x031a
            r0.Oooo0o()
            android.supportv1.v4.app.Wja3o2vx62 r0 = r7.o0000Oo
            r0.OooOoO0()
        L_0x031a:
            r7.o000O = r9
            r7.o0000Oo0 = r8
            android.supportv1.v4.app.Wja3o2vx62 r0 = r7.o0000Oo
            if (r0 == 0) goto L_0x0329
            r0.o000O0O = r15
            r0.o000Oo0 = r15
            r0.OooOo0O(r9)
        L_0x0329:
            android.archv1.lifecycle.c$a r0 = android.archv1.lifecycle.c$a.ON_START
            r12.Wja3o2vx62(r0)
            android.view.View r1 = r7.o000OOoO
            if (r1 == 0) goto L_0x0337
            oOOO0O0O.R7N8DF4OVS.DxDJysLV5r r1 = r7.o000Oo0o
            r1.Wja3o2vx62(r0)
        L_0x0337:
            r6.OooOOOO(r15)
        L_0x033a:
            if (r11 <= r9) goto L_0x0373
            android.supportv1.v4.app.Wja3o2vx62 r0 = r7.o0000Oo
            if (r0 == 0) goto L_0x0348
            r0.Oooo0o()
            android.supportv1.v4.app.Wja3o2vx62 r0 = r7.o0000Oo
            r0.OooOoO0()
        L_0x0348:
            r0 = 4
            r7.o000O = r0
            r7.o0000Oo0 = r8
            android.supportv1.v4.app.Wja3o2vx62 r1 = r7.o0000Oo
            if (r1 == 0) goto L_0x035d
            r1.o000O0O = r15
            r1.o000Oo0 = r15
            r1.OooOo0O(r0)
            android.supportv1.v4.app.Wja3o2vx62 r0 = r7.o0000Oo
            r0.OooOoO0()
        L_0x035d:
            android.archv1.lifecycle.c$a r0 = android.archv1.lifecycle.c$a.ON_RESUME
            r12.Wja3o2vx62(r0)
            android.view.View r1 = r7.o000OOoO
            if (r1 == 0) goto L_0x036b
            oOOO0O0O.R7N8DF4OVS.DxDJysLV5r r1 = r7.o000Oo0o
            r1.Wja3o2vx62(r0)
        L_0x036b:
            r6.OooOOO0(r15)
            r0 = 0
            r7.o000O0oO = r0
            r7.o000O0oo = r0
        L_0x0373:
            r8 = r11
            goto L_0x05cf
        L_0x0376:
            r13 = r4
            r14 = r5
            if (r0 <= r11) goto L_0x0373
            if (r0 == r8) goto L_0x04c6
            if (r0 == r10) goto L_0x03e5
            if (r0 == r9) goto L_0x03c3
            r1 = 4
            if (r0 == r1) goto L_0x0384
            goto L_0x0373
        L_0x0384:
            if (r11 >= r1) goto L_0x03c3
            android.view.View r0 = r7.o000OOoO
            if (r0 == 0) goto L_0x0391
            oOOO0O0O.R7N8DF4OVS.DxDJysLV5r r0 = r7.o000Oo0o
            android.archv1.lifecycle.c$a r1 = android.archv1.lifecycle.c$a.ON_PAUSE
            r0.Wja3o2vx62(r1)
        L_0x0391:
            android.archv1.lifecycle.c$a r0 = android.archv1.lifecycle.c$a.ON_PAUSE
            r12.Wja3o2vx62(r0)
            android.supportv1.v4.app.Wja3o2vx62 r0 = r7.o0000Oo
            if (r0 == 0) goto L_0x039d
            r0.OooOo0O(r9)
        L_0x039d:
            r7.o000O = r9
            r7.o0000Oo0 = r15
            r19.OooO0OO()
            boolean r0 = r7.o0000Oo0
            if (r0 == 0) goto L_0x03ac
            r6.OooOO0(r15)
            goto L_0x03c3
        L_0x03ac:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r13)
            r0.append(r7)
            java.lang.String r1 = " did not call through to super.onPause()"
            r0.append(r1)
            android.supportv1.v4.app.SuperNotCalledException r1 = new android.supportv1.v4.app.SuperNotCalledException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L_0x03c3:
            if (r11 >= r9) goto L_0x03e5
            android.view.View r0 = r7.o000OOoO
            if (r0 == 0) goto L_0x03d0
            oOOO0O0O.R7N8DF4OVS.DxDJysLV5r r0 = r7.o000Oo0o
            android.archv1.lifecycle.c$a r1 = android.archv1.lifecycle.c$a.ON_STOP
            r0.Wja3o2vx62(r1)
        L_0x03d0:
            android.archv1.lifecycle.c$a r0 = android.archv1.lifecycle.c$a.ON_STOP
            r12.Wja3o2vx62(r0)
            android.supportv1.v4.app.Wja3o2vx62 r0 = r7.o0000Oo
            if (r0 == 0) goto L_0x03de
            r0.o000Oo0 = r8
            r0.OooOo0O(r10)
        L_0x03de:
            r7.o000O = r10
            r7.o0000Oo0 = r8
            r6.OooOOOo(r15)
        L_0x03e5:
            if (r11 >= r10) goto L_0x04c6
            android.view.View r0 = r7.o000OOoO
            if (r0 == 0) goto L_0x03ff
            oOOO0O0O.OooOO0.OooO0OO r0 = r6.o0000oOo
            oOOO0O0O.OooOO0.OyIbF7L6XB r0 = (oOOO0O0O.OooOO0.OyIbF7L6XB) r0
            android.supportv1.v4.app.FragmentActivity r0 = r0.o0000OOO
            boolean r0 = r0.isFinishing()
            r0 = r0 ^ r8
            if (r0 == 0) goto L_0x03ff
            android.util.SparseArray r0 = r7.o000O0oo
            if (r0 != 0) goto L_0x03ff
            r18.OoooO0O(r19)
        L_0x03ff:
            android.view.View r0 = r7.o000OOoO
            if (r0 == 0) goto L_0x040a
            oOOO0O0O.R7N8DF4OVS.DxDJysLV5r r0 = r7.o000Oo0o
            android.archv1.lifecycle.c$a r1 = android.archv1.lifecycle.c$a.ON_DESTROY
            r0.Wja3o2vx62(r1)
        L_0x040a:
            android.supportv1.v4.app.Wja3o2vx62 r0 = r7.o0000Oo
            if (r0 == 0) goto L_0x0411
            r0.OooOo0O(r8)
        L_0x0411:
            r7.o000O = r8
            r7.o0000Oo0 = r8
            oOOO0O0O.OooOO0.OooOoOO r0 = new oOOO0O0O.OooOO0.OooOoOO
            oOOO0O0O.R7N8DF4OVS.OooO00o r1 = r19.getViewModelStore()
            r0.<init>(r7, r1)
            r0.Wja3o2vx62()
            r7.o000O00O = r15
            r6.OooOOo(r15)
            android.view.View r0 = r7.o000OOoO
            if (r0 == 0) goto L_0x04b6
            android.view.ViewGroup r1 = r7.o0000o0
            if (r1 == 0) goto L_0x04b6
            r1.endViewTransition(r0)
            android.view.View r0 = r7.o000OOoO
            r0.clearAnimation()
            int r0 = r6.o0000o0O
            r1 = 0
            if (r0 <= 0) goto L_0x0456
            boolean r0 = r6.o0000o0o
            if (r0 != 0) goto L_0x0456
            android.view.View r0 = r7.o000OOoO
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x0456
            float r0 = r7.o000O0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L_0x0456
            r0 = r21
            r2 = r22
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r0 = r6.Oooo000(r7, r0, r15, r2)
            goto L_0x0457
        L_0x0456:
            r0 = 0
        L_0x0457:
            r7.o000O0 = r1
            if (r0 == 0) goto L_0x04af
            android.view.View r1 = r7.o000OOoO
            android.view.ViewGroup r2 = r7.o0000o0
            r2.startViewTransition(r1)
            oOOO0O0O.OooOO0.R7N8DF4OVS r3 = r19.HISPj7KHQ7()
            r3.OooO00o = r11
            java.lang.Object r3 = r0.o0000OO
            android.view.animation.Animation r3 = (android.view.animation.Animation) r3
            if (r3 == 0) goto L_0x0490
            oOOO0O0O.OooOO0.OooO r4 = new oOOO0O0O.OooOO0.OooO
            r4.<init>(r3, r2, r1)
            android.view.View r3 = r7.o000OOoO
            oOOO0O0O.OooOO0.R7N8DF4OVS r5 = r19.HISPj7KHQ7()
            r5.HISPj7KHQ7 = r3
            oOOO0O0O.OooOO0.OooO0o0 r3 = new oOOO0O0O.OooOO0.OooO0o0
            android.view.animation.Animation$AnimationListener r5 = OooOooo(r4)
            r3.<init>(r6, r5, r2, r7)
            r4.setAnimationListener(r3)
            o000oOoO(r1, r0)
            android.view.View r0 = r7.o000OOoO
            r0.startAnimation(r4)
            goto L_0x04af
        L_0x0490:
            oOOO0O0O.OooOO0.R7N8DF4OVS r3 = r19.HISPj7KHQ7()
            java.lang.Object r4 = r0.o0000OOO
            android.animation.Animator r4 = (android.animation.Animator) r4
            r3.Wja3o2vx62 = r4
            oOOO0O0O.o00OoO.OooO0oo r3 = new oOOO0O0O.o00OoO.OooO0oo
            r3.<init>((android.supportv1.v4.app.Wja3o2vx62) r6, (android.view.ViewGroup) r2, (android.view.View) r1, (oOOO0O0O.OooOO0.cWbN6pumKk) r7)
            r4.addListener(r3)
            android.view.View r1 = r7.o000OOoO
            r4.setTarget(r1)
            android.view.View r1 = r7.o000OOoO
            o000oOoO(r1, r0)
            r4.start()
        L_0x04af:
            android.view.ViewGroup r0 = r7.o0000o0
            android.view.View r1 = r7.o000OOoO
            r0.removeView(r1)
        L_0x04b6:
            r0 = 0
            r7.o0000o0 = r0
            r7.o000OOoO = r0
            r7.o000Oo00 = r0
            oOOO0O0O.R7N8DF4OVS.BsUTWEAMAI r1 = r7.o000Oo0O
            r1.BsUTWEAMAI(r0)
            r7.o000O0o = r0
            r7.o000O000 = r15
        L_0x04c6:
            if (r11 >= r8) goto L_0x0373
            boolean r0 = r6.o0000o0o
            if (r0 == 0) goto L_0x04f5
            android.view.View r0 = r19.Wja3o2vx62()
            if (r0 == 0) goto L_0x04e1
            android.view.View r0 = r19.Wja3o2vx62()
            oOOO0O0O.OooOO0.R7N8DF4OVS r1 = r19.HISPj7KHQ7()
            r2 = 0
            r1.HISPj7KHQ7 = r2
            r0.clearAnimation()
            goto L_0x04f5
        L_0x04e1:
            r2 = 0
            android.animation.Animator r0 = r19.eyd3OXAZgV()
            if (r0 == 0) goto L_0x04f5
            android.animation.Animator r0 = r19.eyd3OXAZgV()
            oOOO0O0O.OooOO0.R7N8DF4OVS r1 = r19.HISPj7KHQ7()
            r1.Wja3o2vx62 = r2
            r0.cancel()
        L_0x04f5:
            android.view.View r0 = r19.Wja3o2vx62()
            if (r0 != 0) goto L_0x05c9
            android.animation.Animator r0 = r19.eyd3OXAZgV()
            if (r0 == 0) goto L_0x0503
            goto L_0x05c9
        L_0x0503:
            boolean r0 = r7.o000O0o0
            if (r0 != 0) goto L_0x055b
            android.archv1.lifecycle.c$a r0 = android.archv1.lifecycle.c$a.ON_DESTROY
            r12.Wja3o2vx62(r0)
            android.supportv1.v4.app.Wja3o2vx62 r0 = r7.o0000Oo
            if (r0 == 0) goto L_0x0513
            r0.OooO0Oo()
        L_0x0513:
            r7.o000O = r15
            r7.o000Ooo = r15
            r7.o0000Oo0 = r8
            oOOO0O0O.OooOO0.OooO0OO r0 = r7.o000
            if (r0 != 0) goto L_0x051f
            r0 = 0
            goto L_0x0525
        L_0x051f:
            android.app.Activity r0 = r0.DxDJysLV5r()
            android.supportv1.v4.app.FragmentActivity r0 = (android.supportv1.v4.app.FragmentActivity) r0
        L_0x0525:
            if (r0 == 0) goto L_0x052f
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L_0x052f
            r0 = r8
            goto L_0x0530
        L_0x052f:
            r0 = r15
        L_0x0530:
            oOOO0O0O.R7N8DF4OVS.OooO00o r1 = r7.o000Oo
            if (r1 == 0) goto L_0x0539
            if (r0 != 0) goto L_0x0539
            r1.Wja3o2vx62()
        L_0x0539:
            boolean r0 = r7.o0000Oo0
            if (r0 == 0) goto L_0x0544
            r0 = 0
            r7.o0000Oo = r0
            r6.OooO0oo(r15)
            goto L_0x055d
        L_0x0544:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r13)
            r0.append(r7)
            java.lang.String r1 = " did not call through to super.onDestroy()"
            r0.append(r1)
            android.supportv1.v4.app.SuperNotCalledException r1 = new android.supportv1.v4.app.SuperNotCalledException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L_0x055b:
            r7.o000O = r15
        L_0x055d:
            r7.o0000Oo0 = r8
            android.supportv1.v4.app.Wja3o2vx62 r0 = r7.o0000Oo
            if (r0 == 0) goto L_0x0587
            boolean r1 = r7.o000O0o0
            if (r1 == 0) goto L_0x056e
            r0.OooO0Oo()
            r0 = 0
            r7.o0000Oo = r0
            goto L_0x0587
        L_0x056e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Child FragmentManager of "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r1 = " was not  destroyed and this fragment is not retaining instance"
            r0.append(r1)
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L_0x0587:
            r6.OooO(r15)
            if (r23 != 0) goto L_0x0373
            boolean r0 = r7.o000O0o0
            if (r0 != 0) goto L_0x05c0
            int r0 = r7.o000OoO
            if (r0 >= 0) goto L_0x0596
            goto L_0x0373
        L_0x0596:
            android.util.SparseArray r1 = r6.o0000OO
            r2 = 0
            r1.put(r0, r2)
            r7.o000OoO = r14
            r7.o000OoOO = r2
            r7.o0000OO0 = r15
            r7.o000O0Oo = r15
            r7.o0000oOo = r15
            r7.o000O000 = r15
            r7.o000OO0O = r15
            r7.o0000OOo = r15
            r7.o0000oOO = r2
            r7.o0000Oo = r2
            r7.o000 = r2
            r7.o0000oO0 = r15
            r7.o0000o0O = r15
            r7.o000OO00 = r2
            r7.o0000oo0 = r15
            r7.o0000o = r15
            r7.o000O0o0 = r15
            goto L_0x0373
        L_0x05c0:
            r2 = 0
            r7.o000 = r2
            r7.o000O00 = r2
            r7.o0000oOO = r2
            goto L_0x0373
        L_0x05c9:
            oOOO0O0O.OooOO0.R7N8DF4OVS r0 = r19.HISPj7KHQ7()
            r0.OooO00o = r11
        L_0x05cf:
            int r0 = r7.o000O
            if (r0 == r8) goto L_0x05fa
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "moveToState: Fragment state for "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r1 = " not updated inline; expected state "
            r0.append(r1)
            r0.append(r8)
            java.lang.String r1 = " found "
            r0.append(r1)
            int r1 = r7.o000O
            r0.append(r1)
            java.lang.String r1 = "FragmentManager"
            java.lang.String r0 = r0.toString()
            android.util.Log.w(r1, r0)
            r7.o000O = r8
        L_0x05fa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.supportv1.v4.app.Wja3o2vx62.Oooo0o0(oOOO0O0O.OooOO0.cWbN6pumKk, int, int, int, boolean):void");
    }

    public final boolean Oooo0oO() {
        boolean z;
        int size;
        Wja3o2vx62 wja3o2vx62;
        if (this.o000O0O || this.o000Oo0) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        OooOoO0();
        OooOo();
        cWbN6pumKk cwbn6pumkk = this.o000O000;
        if (cwbn6pumkk != null && (wja3o2vx62 = cwbn6pumkk.o0000Oo) != null && wja3o2vx62.Oooo0oO()) {
            return true;
        }
        ArrayList arrayList = this.o000O0;
        ArrayList arrayList2 = this.o000O00O;
        ArrayList arrayList3 = this.o0000Oo0;
        if (arrayList3 != null && (size = arrayList3.size() - 1) >= 0) {
            arrayList.add(this.o0000Oo0.remove(size));
            arrayList2.add(Boolean.TRUE);
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.o0000oO0 = true;
            try {
                Oooo(this.o000O0, this.o000O00O);
            } finally {
                SJowARcXwM();
            }
        }
        if (this.o0000oOO) {
            this.o0000oOO = false;
            OoooOo0();
        }
        cWbN6pumKk();
        return z;
    }

    public final void Oooo0oo(cWbN6pumKk cwbn6pumkk) {
        boolean z = cwbn6pumkk.o0000OOo > 0;
        if (!cwbn6pumkk.o0000o || (!z)) {
            synchronized (this.o0000OOO) {
                this.o0000OOO.remove(cwbn6pumkk);
            }
            cwbn6pumkk.o0000OO0 = false;
            cwbn6pumkk.o000O0Oo = true;
        }
    }

    public final void OoooO() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        C0408OooOO0o oooOO0o;
        if (this.o0000OO != null) {
            arrayList3 = null;
            arrayList2 = null;
            arrayList = null;
            for (int i = 0; i < this.o0000OO.size(); i++) {
                cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) this.o0000OO.valueAt(i);
                if (cwbn6pumkk != null) {
                    if (cwbn6pumkk.o000O0O0) {
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        arrayList3.add(cwbn6pumkk);
                        cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk.o0OoO0o;
                        cwbn6pumkk.o000OO0o = cwbn6pumkk2 != null ? cwbn6pumkk2.o000OoO : -1;
                    }
                    Wja3o2vx62 wja3o2vx62 = cwbn6pumkk.o0000Oo;
                    if (wja3o2vx62 != null) {
                        wja3o2vx62.OoooO();
                        oooOO0o = cwbn6pumkk.o0000Oo.o000OoO;
                    } else {
                        oooOO0o = cwbn6pumkk.o0000OoO;
                    }
                    if (arrayList2 == null && oooOO0o != null) {
                        arrayList2 = new ArrayList(this.o0000OO.size());
                        for (int i2 = 0; i2 < i; i2++) {
                            arrayList2.add((Object) null);
                        }
                    }
                    if (arrayList2 != null) {
                        arrayList2.add(oooOO0o);
                    }
                    if (arrayList == null && cwbn6pumkk.o000Oo != null) {
                        arrayList = new ArrayList(this.o0000OO.size());
                        for (int i3 = 0; i3 < i; i3++) {
                            arrayList.add((Object) null);
                        }
                    }
                    if (arrayList != null) {
                        arrayList.add(cwbn6pumkk.o000Oo);
                    }
                }
            }
        } else {
            arrayList3 = null;
            arrayList2 = null;
            arrayList = null;
        }
        if (arrayList3 == null && arrayList2 == null && arrayList == null) {
            this.o000OoO = null;
        } else {
            this.o000OoO = new C0408OooOO0o(arrayList3, arrayList2, arrayList);
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [android.os.Parcelable, android.supportv1.v4.app.FragmentManagerState, java.lang.Object] */
    public final Parcelable OoooO0() {
        int i;
        int i2;
        BackStackState[] backStackStateArr;
        int[] iArr;
        int size;
        Bundle bundle;
        SparseArray sparseArray = this.o0000OO;
        if (sparseArray == null) {
            i2 = 0;
            i = 0;
        } else {
            i2 = sparseArray.size();
            i = 0;
        }
        while (true) {
            backStackStateArr = null;
            if (i >= i2) {
                break;
            }
            cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) this.o0000OO.valueAt(i);
            if (cwbn6pumkk != null) {
                if (cwbn6pumkk.Wja3o2vx62() != null) {
                    R7N8DF4OVS r7n8df4ovs = cwbn6pumkk.o0000OO;
                    int i3 = r7n8df4ovs == null ? 0 : r7n8df4ovs.OooO00o;
                    View Wja3o2vx62 = cwbn6pumkk.Wja3o2vx62();
                    Animation animation = Wja3o2vx62.getAnimation();
                    if (animation != null) {
                        animation.cancel();
                        Wja3o2vx62.clearAnimation();
                    }
                    cwbn6pumkk.HISPj7KHQ7().HISPj7KHQ7 = null;
                    Oooo0o0(cwbn6pumkk, i3, 0, 0, false);
                } else if (cwbn6pumkk.eyd3OXAZgV() != null) {
                    cwbn6pumkk.eyd3OXAZgV().end();
                }
            }
            i++;
        }
        OooOoO0();
        this.o000O0O = true;
        this.o000OoO = null;
        SparseArray sparseArray2 = this.o0000OO;
        if (sparseArray2 == null || sparseArray2.size() <= 0) {
            return null;
        }
        int size2 = this.o0000OO.size();
        FragmentState[] fragmentStateArr = new FragmentState[size2];
        boolean z = false;
        for (int i4 = 0; i4 < size2; i4++) {
            cWbN6pumKk cwbn6pumkk2 = (cWbN6pumKk) this.o0000OO.valueAt(i4);
            if (cwbn6pumkk2 != null) {
                if (cwbn6pumkk2.o000OoO >= 0) {
                    FragmentState fragmentState = new FragmentState(cwbn6pumkk2);
                    fragmentStateArr[i4] = fragmentState;
                    if (cwbn6pumkk2.o000O <= 0 || fragmentState.o0000o != null) {
                        fragmentState.o0000o = cwbn6pumkk2.o000O0oO;
                    } else {
                        if (this.o000Ooo == null) {
                            this.o000Ooo = new Bundle();
                        }
                        cwbn6pumkk2.OooOOOO(this.o000Ooo);
                        OooOOO(false);
                        if (!this.o000Ooo.isEmpty()) {
                            bundle = this.o000Ooo;
                            this.o000Ooo = null;
                        } else {
                            bundle = null;
                        }
                        if (cwbn6pumkk2.o000OOoO != null) {
                            OoooO0O(cwbn6pumkk2);
                        }
                        if (cwbn6pumkk2.o000O0oo != null) {
                            if (bundle == null) {
                                bundle = new Bundle();
                            }
                            bundle.putSparseParcelableArray("android:view_state", cwbn6pumkk2.o000O0oo);
                        }
                        if (!cwbn6pumkk2.o000OOo0) {
                            if (bundle == null) {
                                bundle = new Bundle();
                            }
                            bundle.putBoolean("android:user_visible_hint", cwbn6pumkk2.o000OOo0);
                        }
                        fragmentState.o0000o = bundle;
                        cWbN6pumKk cwbn6pumkk3 = cwbn6pumkk2.o0OoO0o;
                        if (cwbn6pumkk3 != null) {
                            if (cwbn6pumkk3.o000OoO >= 0) {
                                if (bundle == null) {
                                    fragmentState.o0000o = new Bundle();
                                }
                                Bundle bundle2 = fragmentState.o0000o;
                                cWbN6pumKk cwbn6pumkk4 = cwbn6pumkk2.o0OoO0o;
                                int i5 = cwbn6pumkk4.o000OoO;
                                if (i5 >= 0) {
                                    bundle2.putInt("android:target_state", i5);
                                    int i6 = cwbn6pumkk2.o000OOO;
                                    if (i6 != 0) {
                                        fragmentState.o0000o.putInt("android:target_req_state", i6);
                                    }
                                } else {
                                    OoooOoO(new IllegalStateException("Fragment " + cwbn6pumkk4 + " is not currently in the FragmentManager"));
                                    throw null;
                                }
                            } else {
                                OoooOoO(new IllegalStateException("Failure saving state: " + cwbn6pumkk2 + " has target not in fragment manager: " + cwbn6pumkk2.o0OoO0o));
                                throw null;
                            }
                        }
                    }
                    z = true;
                } else {
                    OoooOoO(new IllegalStateException("Failure saving state: active " + cwbn6pumkk2 + " has cleared index: " + cwbn6pumkk2.o000OoO));
                    throw null;
                }
            }
        }
        if (!z) {
            return null;
        }
        ArrayList arrayList = this.o0000OOO;
        int size3 = arrayList.size();
        if (size3 > 0) {
            iArr = new int[size3];
            int i7 = 0;
            while (i7 < size3) {
                int i8 = ((cWbN6pumKk) arrayList.get(i7)).o000OoO;
                iArr[i7] = i8;
                if (i8 >= 0) {
                    i7++;
                } else {
                    OoooOoO(new IllegalStateException("Failure saving state: active " + arrayList.get(i7) + " has cleared index: " + iArr[i7]));
                    throw null;
                }
            }
        } else {
            iArr = null;
        }
        ArrayList arrayList2 = this.o0000Oo0;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            backStackStateArr = new BackStackState[size];
            for (int i9 = 0; i9 < size; i9++) {
                backStackStateArr[i9] = new BackStackState((eyd3OXAZgV) this.o0000Oo0.get(i9));
            }
        }
        ? obj = new Object();
        obj.o0000Oo0 = -1;
        obj.o0000OO0 = fragmentStateArr;
        obj.o0000OO = iArr;
        obj.o0000OOO = backStackStateArr;
        cWbN6pumKk cwbn6pumkk5 = this.o000O000;
        if (cwbn6pumkk5 != null) {
            obj.o0000Oo0 = cwbn6pumkk5.o000OoO;
        }
        obj.o0000OOo = this.o0000oo0;
        OoooO();
        return obj;
    }

    /* JADX WARNING: type inference failed for: r8v3, types: [java.lang.Object, oOOO0O0O.OooOO0.Wja3o2vx62] */
    public final void OoooO00(Parcelable parcelable, C0408OooOO0o oooOO0o) {
        List list;
        List list2;
        FragmentState[] fragmentStateArr;
        if (parcelable != null) {
            FragmentManagerState fragmentManagerState = (FragmentManagerState) parcelable;
            if (fragmentManagerState.o0000OO0 != null) {
                if (oooOO0o != null) {
                    List Wja3o2vx62 = oooOO0o.Wja3o2vx62();
                    list2 = oooOO0o.HISPj7KHQ7();
                    list = oooOO0o.eyd3OXAZgV();
                    int size = Wja3o2vx62 != null ? Wja3o2vx62.size() : 0;
                    int i = 0;
                    while (i < size) {
                        cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) Wja3o2vx62.get(i);
                        int i2 = 0;
                        while (true) {
                            fragmentStateArr = fragmentManagerState.o0000OO0;
                            if (i2 < fragmentStateArr.length && fragmentStateArr[i2].o0000o0 != cwbn6pumkk.o000OoO) {
                                i2++;
                            }
                        }
                        if (i2 != fragmentStateArr.length) {
                            FragmentState fragmentState = fragmentStateArr[i2];
                            fragmentState.o0000o0O = cwbn6pumkk;
                            cwbn6pumkk.o000O0oo = null;
                            cwbn6pumkk.o0000OOo = 0;
                            cwbn6pumkk.o000O000 = false;
                            cwbn6pumkk.o0000OO0 = false;
                            cwbn6pumkk.o0OoO0o = null;
                            Bundle bundle = fragmentState.o0000o;
                            if (bundle != null) {
                                bundle.setClassLoader(this.o0000oOo.BsUTWEAMAI().getClassLoader());
                                cwbn6pumkk.o000O0oo = fragmentState.o0000o.getSparseParcelableArray("android:view_state");
                                cwbn6pumkk.o000O0oO = fragmentState.o0000o;
                            }
                            i++;
                        } else {
                            OoooOoO(new IllegalStateException("Could not find active fragment with index " + cwbn6pumkk.o000OoO));
                            throw null;
                        }
                    }
                } else {
                    list2 = null;
                    list = null;
                }
                this.o0000OO = new SparseArray(fragmentManagerState.o0000OO0.length);
                int i3 = 0;
                while (true) {
                    FragmentState[] fragmentStateArr2 = fragmentManagerState.o0000OO0;
                    if (i3 >= fragmentStateArr2.length) {
                        break;
                    }
                    FragmentState fragmentState2 = fragmentStateArr2[i3];
                    if (fragmentState2 != null) {
                        C0408OooOO0o oooOO0o2 = (list2 == null || i3 >= list2.size()) ? null : (C0408OooOO0o) list2.get(i3);
                        OooO00o oooO00o = (list == null || i3 >= list.size()) ? null : (OooO00o) list.get(i3);
                        OooO0OO oooO0OO = this.o0000oOo;
                        OooOO0 oooOO0 = this.o0000OoO;
                        cWbN6pumKk cwbn6pumkk2 = this.o0000ooO;
                        if (fragmentState2.o0000o0O == null) {
                            Context BsUTWEAMAI = oooO0OO.BsUTWEAMAI();
                            Bundle bundle2 = fragmentState2.o0000OO0;
                            if (bundle2 != null) {
                                bundle2.setClassLoader(BsUTWEAMAI.getClassLoader());
                            }
                            String str = fragmentState2.o0000OO;
                            fragmentState2.o0000o0O = oooOO0 != null ? oooOO0.HISPj7KHQ7(BsUTWEAMAI, str, bundle2) : cWbN6pumKk.R7N8DF4OVS(BsUTWEAMAI, str, bundle2);
                            Bundle bundle3 = fragmentState2.o0000o;
                            if (bundle3 != null) {
                                bundle3.setClassLoader(BsUTWEAMAI.getClassLoader());
                                fragmentState2.o0000o0O.o000O0oO = fragmentState2.o0000o;
                            }
                            fragmentState2.o0000o0O.OooOOo(fragmentState2.o0000o0, cwbn6pumkk2);
                            cWbN6pumKk cwbn6pumkk3 = fragmentState2.o0000o0O;
                            cwbn6pumkk3.o0000oOo = fragmentState2.o0000Oo;
                            cwbn6pumkk3.o000OO0O = true;
                            cwbn6pumkk3.o0000oO0 = fragmentState2.o0000Oo0;
                            cwbn6pumkk3.o0000o0O = fragmentState2.o0000OOO;
                            cwbn6pumkk3.o000OO00 = fragmentState2.o0000oO0;
                            cwbn6pumkk3.o000O0O0 = fragmentState2.o0000o0o;
                            cwbn6pumkk3.o0000o = fragmentState2.o0000OOo;
                            cwbn6pumkk3.o0000oo0 = fragmentState2.o0000OoO;
                            cwbn6pumkk3.o0000oOO = oooO0OO.o0000OO;
                        }
                        cWbN6pumKk cwbn6pumkk4 = fragmentState2.o0000o0O;
                        cwbn6pumkk4.o0000OoO = oooOO0o2;
                        cwbn6pumkk4.o000Oo = oooO00o;
                        this.o0000OO.put(cwbn6pumkk4.o000OoO, cwbn6pumkk4);
                        fragmentState2.o0000o0O = null;
                    }
                    i3++;
                }
                if (oooOO0o != null) {
                    List Wja3o2vx622 = oooOO0o.Wja3o2vx62();
                    int size2 = Wja3o2vx622 != null ? Wja3o2vx622.size() : 0;
                    for (int i4 = 0; i4 < size2; i4++) {
                        cWbN6pumKk cwbn6pumkk5 = (cWbN6pumKk) Wja3o2vx622.get(i4);
                        int i5 = cwbn6pumkk5.o000OO0o;
                        if (i5 >= 0) {
                            cWbN6pumKk cwbn6pumkk6 = (cWbN6pumKk) this.o0000OO.get(i5);
                            cwbn6pumkk5.o0OoO0o = cwbn6pumkk6;
                            if (cwbn6pumkk6 == null) {
                                Log.w("FragmentManager", "Re-attaching retained fragment " + cwbn6pumkk5 + " target no longer exists: " + cwbn6pumkk5.o000OO0o);
                            }
                        }
                    }
                }
                this.o0000OOO.clear();
                if (fragmentManagerState.o0000OO != null) {
                    int i6 = 0;
                    while (true) {
                        int[] iArr = fragmentManagerState.o0000OO;
                        if (i6 >= iArr.length) {
                            break;
                        }
                        cWbN6pumKk cwbn6pumkk7 = (cWbN6pumKk) this.o0000OO.get(iArr[i6]);
                        if (cwbn6pumkk7 != null) {
                            cwbn6pumkk7.o0000OO0 = true;
                            if (!this.o0000OOO.contains(cwbn6pumkk7)) {
                                synchronized (this.o0000OOO) {
                                    this.o0000OOO.add(cwbn6pumkk7);
                                }
                                i6++;
                            } else {
                                throw new IllegalStateException("Already added!");
                            }
                        } else {
                            OoooOoO(new IllegalStateException("No instantiated fragment for index #" + fragmentManagerState.o0000OO[i6]));
                            throw null;
                        }
                    }
                }
                if (fragmentManagerState.o0000OOO != null) {
                    this.o0000Oo0 = new ArrayList(fragmentManagerState.o0000OOO.length);
                    int i7 = 0;
                    while (true) {
                        BackStackState[] backStackStateArr = fragmentManagerState.o0000OOO;
                        if (i7 >= backStackStateArr.length) {
                            break;
                        }
                        BackStackState backStackState = backStackStateArr[i7];
                        backStackState.getClass();
                        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(this);
                        int i8 = 0;
                        while (true) {
                            int[] iArr2 = backStackState.o0000OoO;
                            if (i8 >= iArr2.length) {
                                break;
                            }
                            ? obj = new Object();
                            obj.HISPj7KHQ7 = iArr2[i8];
                            int i9 = i8 + 2;
                            int i10 = iArr2[i8 + 1];
                            obj.DxDJysLV5r = i10 >= 0 ? (cWbN6pumKk) this.o0000OO.get(i10) : null;
                            int i11 = iArr2[i9];
                            obj.Wja3o2vx62 = i11;
                            int i12 = iArr2[i8 + 3];
                            obj.eyd3OXAZgV = i12;
                            int i13 = iArr2[i8 + 4];
                            obj.BsUTWEAMAI = i13;
                            int i14 = iArr2[i8 + 5];
                            obj.R7N8DF4OVS = i14;
                            eyd3oxazgv.cWbN6pumKk = i11;
                            eyd3oxazgv.SJowARcXwM = i12;
                            eyd3oxazgv.OooO0Oo = i13;
                            eyd3oxazgv.OooO0o0 = i14;
                            eyd3oxazgv.HISPj7KHQ7(obj);
                            i8 += 6;
                        }
                        eyd3oxazgv.OooO = backStackState.o0000o;
                        eyd3oxazgv.OooOO0 = backStackState.o0000oO0;
                        eyd3oxazgv.OooO0O0 = backStackState.o0000Oo;
                        eyd3oxazgv.OyIbF7L6XB = backStackState.o0000Oo0;
                        eyd3oxazgv.HISPj7KHQ7 = true;
                        eyd3oxazgv.DxDJysLV5r = backStackState.o0000OOO;
                        eyd3oxazgv.BsUTWEAMAI = backStackState.o0000OOo;
                        eyd3oxazgv.Wja3o2vx62 = backStackState.o0000OO0;
                        eyd3oxazgv.eyd3OXAZgV = backStackState.o0000OO;
                        eyd3oxazgv.OooO0oO = backStackState.o0000o0O;
                        eyd3oxazgv.OooO0oo = backStackState.o0000o0o;
                        eyd3oxazgv.OooO0o = backStackState.o0000o0;
                        eyd3oxazgv.Wja3o2vx62(1);
                        this.o0000Oo0.add(eyd3oxazgv);
                        int i15 = eyd3oxazgv.OyIbF7L6XB;
                        if (i15 >= 0) {
                            synchronized (this) {
                                try {
                                    if (this.o0000Oo == null) {
                                        this.o0000Oo = new ArrayList();
                                    }
                                    int size3 = this.o0000Oo.size();
                                    if (i15 < size3) {
                                        this.o0000Oo.set(i15, eyd3oxazgv);
                                    } else {
                                        while (size3 < i15) {
                                            this.o0000Oo.add((Object) null);
                                            if (this.o0000OOo == null) {
                                                this.o0000OOo = new ArrayList();
                                            }
                                            this.o0000OOo.add(Integer.valueOf(size3));
                                            size3++;
                                        }
                                        this.o0000Oo.add(eyd3oxazgv);
                                    }
                                } finally {
                                }
                            }
                        }
                        i7++;
                    }
                } else {
                    this.o0000Oo0 = null;
                }
                int i16 = fragmentManagerState.o0000Oo0;
                if (i16 >= 0) {
                    this.o000O000 = (cWbN6pumKk) this.o0000OO.get(i16);
                }
                this.o0000oo0 = fragmentManagerState.o0000OOo;
            }
        }
    }

    public final void OoooO0O(cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk.o000O0o != null) {
            SparseArray sparseArray = this.o000O0o;
            if (sparseArray == null) {
                this.o000O0o = new SparseArray();
            } else {
                sparseArray.clear();
            }
            cwbn6pumkk.o000O0o.saveHierarchyState(this.o000O0o);
            if (this.o000O0o.size() > 0) {
                cwbn6pumkk.o000O0oo = this.o000O0o;
                this.o000O0o = null;
            }
        }
    }

    public final void OoooOO0() {
        synchronized (this) {
            boolean z = false;
            try {
                ArrayList arrayList = this.o000;
                if (arrayList != null && arrayList.size() == 1) {
                    z = true;
                }
                if (z) {
                    this.o0000oOo.R7N8DF4OVS().removeCallbacks(this.o0000o);
                    this.o0000oOo.R7N8DF4OVS().post(this.o0000o);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void OoooOOO(cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk == null || (this.o0000OO.get(cwbn6pumkk.o000OoO) == cwbn6pumkk && (cwbn6pumkk.o000 == null || cwbn6pumkk.o0000oOO == this))) {
            this.o000O000 = cwbn6pumkk;
            return;
        }
        throw new IllegalArgumentException("Fragment " + cwbn6pumkk + " is not an active fragment of FragmentManager " + this);
    }

    public final void OoooOo0() {
        if (this.o0000OO != null) {
            for (int i = 0; i < this.o0000OO.size(); i++) {
                cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) this.o0000OO.valueAt(i);
                if (cwbn6pumkk != null && cwbn6pumkk.o0000o0o) {
                    if (this.o0000oO0) {
                        this.o0000oOO = true;
                    } else {
                        cwbn6pumkk.o0000o0o = false;
                        Oooo0o0(cwbn6pumkk, this.o0000o0O, 0, 0, false);
                    }
                }
            }
        }
    }

    public final void OoooOoO(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new C0448R7N8DF4OVS());
        OooO0OO oooO0OO = this.o0000oOo;
        if (oooO0OO != null) {
            try {
                ((OyIbF7L6XB) oooO0OO).o0000OOO.dump("  ", (FileDescriptor) null, printWriter, new String[0]);
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
            }
        } else {
            OooOo0o("  ", (FileDescriptor) null, printWriter, new String[0]);
        }
        throw runtimeException;
    }

    public final void OyIbF7L6XB(eyd3OXAZgV eyd3oxazgv, boolean z, boolean z2, boolean z3) {
        if (z) {
            eyd3oxazgv.cWbN6pumKk(z3);
        } else {
            eyd3oxazgv.R7N8DF4OVS();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(eyd3oxazgv);
        arrayList2.add(Boolean.valueOf(z));
        if (z2) {
            C0410OooOOo.OooO0OO(this, arrayList, arrayList2, 0, 1, true);
        }
        if (z3) {
            Oooo0OO(this.o0000o0O, true);
        }
        SparseArray sparseArray = this.o0000OO;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) this.o0000OO.valueAt(i);
                if (cwbn6pumkk != null && cwbn6pumkk.o000OOoO != null && cwbn6pumkk.o000O0O && eyd3oxazgv.SJowARcXwM(cwbn6pumkk.o0000o0O)) {
                    float f = cwbn6pumkk.o000O0;
                    if (f > 0.0f) {
                        cwbn6pumkk.o000OOoO.setAlpha(f);
                    }
                    if (z3) {
                        cwbn6pumkk.o000O0 = 0.0f;
                    } else {
                        cwbn6pumkk.o000O0 = -1.0f;
                        cwbn6pumkk.o000O0O = false;
                    }
                }
            }
        }
    }

    public final void R7N8DF4OVS(cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk.o0000o) {
            cwbn6pumkk.o0000o = false;
            if (cwbn6pumkk.o0000OO0) {
                return;
            }
            if (!this.o0000OOO.contains(cwbn6pumkk)) {
                synchronized (this.o0000OOO) {
                    this.o0000OOO.add(cwbn6pumkk);
                }
                cwbn6pumkk.o0000OO0 = true;
                return;
            }
            throw new IllegalStateException("Fragment already added: " + cwbn6pumkk);
        }
    }

    public final void SJowARcXwM() {
        this.o0000oO0 = false;
        this.o000O00O.clear();
        this.o000O0.clear();
    }

    public final void cWbN6pumKk() {
        SparseArray sparseArray = this.o0000OO;
        if (sparseArray != null) {
            for (int size = sparseArray.size() - 1; size >= 0; size--) {
                if (this.o0000OO.valueAt(size) == null) {
                    SparseArray sparseArray2 = this.o0000OO;
                    sparseArray2.delete(sparseArray2.keyAt(size));
                }
            }
        }
    }

    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        Context context2 = context;
        AttributeSet attributeSet2 = attributeSet;
        String str2 = str;
        Activity activity = null;
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet2.getAttributeValue((String) null, "class");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet2, OooOO0.o0000OO0);
        int i = 0;
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes.getString(0);
        }
        String str3 = attributeValue;
        int resourceId = obtainStyledAttributes.getResourceId(1, -1);
        String string = obtainStyledAttributes.getString(2);
        obtainStyledAttributes.recycle();
        if (!cWbN6pumKk.SJowARcXwM(this.o0000oOo.BsUTWEAMAI(), str3)) {
            return null;
        }
        if (view != null) {
            i = view.getId();
        }
        if (i == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + str3);
        }
        cWbN6pumKk OooOoo0 = resourceId != -1 ? OooOoo0(resourceId) : null;
        if (OooOoo0 == null && string != null) {
            OooOoo0 = OooOoo(string);
        }
        if (OooOoo0 == null && i != -1) {
            OooOoo0 = OooOoo0(i);
        }
        if (OooOoo0 == null) {
            OooOoo0 = this.o0000OoO.HISPj7KHQ7(context, str3, (Bundle) null);
            OooOoo0.o0000oOo = true;
            OooOoo0.o0000oO0 = resourceId != 0 ? resourceId : i;
            OooOoo0.o0000o0O = i;
            OooOoo0.o000OO00 = string;
            OooOoo0.o000O000 = true;
            OooOoo0.o0000oOO = this;
            OooO0OO oooO0OO = this.o0000oOo;
            OooOoo0.o000 = oooO0OO;
            oooO0OO.getClass();
            OooOoo0.o0000Oo0 = true;
            OooO0OO oooO0OO2 = OooOoo0.o000;
            if (oooO0OO2 != null) {
                activity = oooO0OO2.DxDJysLV5r();
            }
            if (activity != null) {
                OooOoo0.o0000Oo0 = true;
            }
            BsUTWEAMAI(OooOoo0, true);
        } else if (!OooOoo0.o000O000) {
            OooOoo0.o000O000 = true;
            OooO0OO oooO0OO3 = this.o0000oOo;
            OooOoo0.o000 = oooO0OO3;
            if (!OooOoo0.o000O0o0) {
                oooO0OO3.getClass();
                OooOoo0.o0000Oo0 = true;
                OooO0OO oooO0OO4 = OooOoo0.o000;
                if (oooO0OO4 != null) {
                    activity = oooO0OO4.DxDJysLV5r();
                }
                if (activity != null) {
                    OooOoo0.o0000Oo0 = true;
                }
            }
        } else {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i) + " with another fragment for " + str3);
        }
        cWbN6pumKk cwbn6pumkk = OooOoo0;
        int i2 = this.o0000o0O;
        if (i2 >= 1 || !cwbn6pumkk.o0000oOo) {
            Oooo0o0(cwbn6pumkk, i2, 0, 0, false);
        } else {
            Oooo0o0(cwbn6pumkk, 1, 0, 0, false);
        }
        View view2 = cwbn6pumkk.o000OOoO;
        if (view2 != null) {
            if (resourceId != 0) {
                view2.setId(resourceId);
            }
            if (cwbn6pumkk.o000OOoO.getTag() == null) {
                cwbn6pumkk.o000OOoO.setTag(string);
            }
            return cwbn6pumkk.o000OOoO;
        }
        throw new IllegalStateException(C2371HISPj7KHQ7.OooOOO0("Fragment ", str3, " did not create a view.").toString());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Object obj = this.o0000ooO;
        if (obj == null) {
            obj = this.o0000oOo;
        }
        C0435BsUTWEAMAI.eyd3OXAZgV(obj, sb);
        sb.append("}}");
        return sb.toString();
    }

    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView((View) null, str, context, attributeSet);
    }
}
