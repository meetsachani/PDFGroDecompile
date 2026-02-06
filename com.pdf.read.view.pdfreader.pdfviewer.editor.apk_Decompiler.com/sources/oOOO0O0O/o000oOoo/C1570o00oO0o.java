package oOOO0O0O.o000Oooo;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import oOOO0O0O.o000Oo00.eyd3OXAZgV;

/* renamed from: oOOO0O0O.o000Oooo.o00oO0o  reason: case insensitive filesystem */
public abstract class C1570o00oO0o extends o0Oo0oo {
    private static Class<?> sAttachInfoClass = null;
    private static Field sAttachInfoField = null;
    private static Method sGetViewRootImplMethod = null;
    private static Field sVisibleInsetsField = null;
    private static boolean sVisibleRectReflectionFetched = false;
    public eyd3OXAZgV DxDJysLV5r;
    public final WindowInsets eyd3OXAZgV;
    private eyd3OXAZgV[] mOverriddenInsets;
    private oo0o0Oo mRootWindowInsets;
    private eyd3OXAZgV mSystemWindowInsets = null;

    public C1570o00oO0o(oo0o0Oo oo0o0oo, WindowInsets windowInsets) {
        super(oo0o0oo);
        this.eyd3OXAZgV = windowInsets;
    }

    private eyd3OXAZgV OooOO0O(int i, boolean z) {
        eyd3OXAZgV eyd3oxazgv = eyd3OXAZgV.BsUTWEAMAI;
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((i & i2) != 0) {
                eyd3oxazgv = eyd3OXAZgV.HISPj7KHQ7(eyd3oxazgv, OooOO0o(i2, z));
            }
        }
        return eyd3oxazgv;
    }

    private eyd3OXAZgV OooOOO(View view) {
        if (Build.VERSION.SDK_INT < 30) {
            if (!sVisibleRectReflectionFetched) {
                OooOOOo();
            }
            Method method = sGetViewRootImplMethod;
            if (!(method == null || sAttachInfoClass == null || sVisibleInsetsField == null)) {
                try {
                    Object invoke = method.invoke(view, (Object[]) null);
                    if (invoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) sVisibleInsetsField.get(sAttachInfoField.get(invoke));
                    if (rect != null) {
                        return eyd3OXAZgV.Wja3o2vx62(rect.left, rect.top, rect.right, rect.bottom);
                    }
                    return null;
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }
        throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
    }

    private eyd3OXAZgV OooOOO0() {
        oo0o0Oo oo0o0oo = this.mRootWindowInsets;
        return oo0o0oo != null ? oo0o0oo.SJowARcXwM() : eyd3OXAZgV.BsUTWEAMAI;
    }

    private static void OooOOOo() {
        try {
            sGetViewRootImplMethod = View.class.getDeclaredMethod("getViewRootImpl", (Class[]) null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            sAttachInfoClass = cls;
            sVisibleInsetsField = cls.getDeclaredField("mVisibleInsets");
            sAttachInfoField = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            sVisibleInsetsField.setAccessible(true);
            sAttachInfoField.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        sVisibleRectReflectionFetched = true;
    }

    public void DxDJysLV5r(View view) {
        eyd3OXAZgV OooOOO = OooOOO(view);
        if (OooOOO == null) {
            OooOOO = eyd3OXAZgV.BsUTWEAMAI;
        }
        OooOOo0(OooOOO);
    }

    public void OooO(oo0o0Oo oo0o0oo) {
        this.mRootWindowInsets = oo0o0oo;
    }

    public final eyd3OXAZgV OooO0O0() {
        if (this.mSystemWindowInsets == null) {
            WindowInsets windowInsets = this.eyd3OXAZgV;
            this.mSystemWindowInsets = eyd3OXAZgV.Wja3o2vx62(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.mSystemWindowInsets;
    }

    public oo0o0Oo OooO0Oo(int i, int i2, int i3, int i4) {
        o00O0O o00o0o = new o00O0O(oo0o0Oo.OooOOO((View) null, this.eyd3OXAZgV));
        o00o0o.DxDJysLV5r(oo0o0Oo.OooO0oO(OooO0O0(), i, i2, i3, i4));
        o00o0o.eyd3OXAZgV(oo0o0Oo.OooO0oO(OyIbF7L6XB(), i, i2, i3, i4));
        return o00o0o.HISPj7KHQ7();
    }

    public boolean OooO0o() {
        return this.eyd3OXAZgV.isRound();
    }

    public boolean OooO0oO(int i) {
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((i & i2) != 0 && !OooOOOO(i2)) {
                return false;
            }
        }
        return true;
    }

    public void OooO0oo(eyd3OXAZgV[] eyd3oxazgvArr) {
        this.mOverriddenInsets = eyd3oxazgvArr;
    }

    public eyd3OXAZgV OooOO0o(int i, boolean z) {
        int i2;
        if (i == 1) {
            return z ? eyd3OXAZgV.Wja3o2vx62(0, Math.max(OooOOO0().Wja3o2vx62, OooO0O0().Wja3o2vx62), 0, 0) : eyd3OXAZgV.Wja3o2vx62(0, OooO0O0().Wja3o2vx62, 0, 0);
        }
        eyd3OXAZgV eyd3oxazgv = null;
        if (i != 2) {
            eyd3OXAZgV eyd3oxazgv2 = eyd3OXAZgV.BsUTWEAMAI;
            if (i == 8) {
                eyd3OXAZgV[] eyd3oxazgvArr = this.mOverriddenInsets;
                if (eyd3oxazgvArr != null) {
                    eyd3oxazgv = eyd3oxazgvArr[3];
                }
                if (eyd3oxazgv != null) {
                    return eyd3oxazgv;
                }
                eyd3OXAZgV OooO0O0 = OooO0O0();
                eyd3OXAZgV OooOOO0 = OooOOO0();
                int i3 = OooO0O0.DxDJysLV5r;
                if (i3 > OooOOO0.DxDJysLV5r) {
                    return eyd3OXAZgV.Wja3o2vx62(0, 0, 0, i3);
                }
                eyd3OXAZgV eyd3oxazgv3 = this.DxDJysLV5r;
                return (eyd3oxazgv3 == null || eyd3oxazgv3.equals(eyd3oxazgv2) || (i2 = this.DxDJysLV5r.DxDJysLV5r) <= OooOOO0.DxDJysLV5r) ? eyd3oxazgv2 : eyd3OXAZgV.Wja3o2vx62(0, 0, 0, i2);
            } else if (i == 16) {
                return OooO00o();
            } else {
                if (i == 32) {
                    return SJowARcXwM();
                }
                if (i == 64) {
                    return OooO0OO();
                }
                if (i != 128) {
                    return eyd3oxazgv2;
                }
                oo0o0Oo oo0o0oo = this.mRootWindowInsets;
                C1510OooO BsUTWEAMAI = oo0o0oo != null ? oo0o0oo.BsUTWEAMAI() : BsUTWEAMAI();
                return BsUTWEAMAI != null ? eyd3OXAZgV.Wja3o2vx62(BsUTWEAMAI.Wja3o2vx62(), BsUTWEAMAI.DxDJysLV5r(), BsUTWEAMAI.eyd3OXAZgV(), BsUTWEAMAI.HISPj7KHQ7()) : eyd3oxazgv2;
            }
        } else if (z) {
            eyd3OXAZgV OooOOO02 = OooOOO0();
            eyd3OXAZgV OyIbF7L6XB = OyIbF7L6XB();
            return eyd3OXAZgV.Wja3o2vx62(Math.max(OooOOO02.HISPj7KHQ7, OyIbF7L6XB.HISPj7KHQ7), 0, Math.max(OooOOO02.eyd3OXAZgV, OyIbF7L6XB.eyd3OXAZgV), Math.max(OooOOO02.DxDJysLV5r, OyIbF7L6XB.DxDJysLV5r));
        } else {
            eyd3OXAZgV OooO0O02 = OooO0O0();
            oo0o0Oo oo0o0oo2 = this.mRootWindowInsets;
            if (oo0o0oo2 != null) {
                eyd3oxazgv = oo0o0oo2.SJowARcXwM();
            }
            int i4 = OooO0O02.DxDJysLV5r;
            if (eyd3oxazgv != null) {
                i4 = Math.min(i4, eyd3oxazgv.DxDJysLV5r);
            }
            return eyd3OXAZgV.Wja3o2vx62(OooO0O02.HISPj7KHQ7, 0, OooO0O02.eyd3OXAZgV, i4);
        }
    }

    public boolean OooOOOO(int i) {
        if (!(i == 1 || i == 2)) {
            if (i == 4) {
                return false;
            }
            if (!(i == 8 || i == 128)) {
                return true;
            }
        }
        return !OooOO0o(i, false).equals(eyd3OXAZgV.BsUTWEAMAI);
    }

    public void OooOOo0(eyd3OXAZgV eyd3oxazgv) {
        this.DxDJysLV5r = eyd3oxazgv;
    }

    public eyd3OXAZgV R7N8DF4OVS(int i) {
        return OooOO0O(i, false);
    }

    public eyd3OXAZgV cWbN6pumKk(int i) {
        return OooOO0O(i, true);
    }
}
