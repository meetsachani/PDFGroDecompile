package oOOO0O0O.o0OoO0o;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000OO00.HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OoO0o.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C3459BsUTWEAMAI extends ViewGroup.MarginLayoutParams {
    public final int BsUTWEAMAI = -1;
    public final int DxDJysLV5r = 0;
    public C3464Wja3o2vx62 HISPj7KHQ7;
    public int OooO00o;
    public View OooO0O0;
    public View OooO0OO;
    public final Rect OooO0Oo = new Rect();
    public int OyIbF7L6XB;
    public final int R7N8DF4OVS = -1;
    public int SJowARcXwM = 0;
    public boolean Wja3o2vx62 = false;
    public int cWbN6pumKk = 0;
    public final int eyd3OXAZgV = 0;
    private boolean mDidAcceptNestedScrollNonTouch;
    private boolean mDidAcceptNestedScrollTouch;
    private boolean mDidBlockInteraction;
    private boolean mDidChangeAfterNestedScroll;

    public C3459BsUTWEAMAI() {
        super(-2, -2);
    }

    public final void BsUTWEAMAI() {
        this.mDidChangeAfterNestedScroll = false;
    }

    public final boolean DxDJysLV5r(int i) {
        if (i == 0) {
            return this.mDidAcceptNestedScrollTouch;
        }
        if (i != 1) {
            return false;
        }
        return this.mDidAcceptNestedScrollNonTouch;
    }

    public final boolean HISPj7KHQ7() {
        if (this.HISPj7KHQ7 == null) {
            this.mDidBlockInteraction = false;
        }
        return this.mDidBlockInteraction;
    }

    public final void OyIbF7L6XB(int i, boolean z) {
        if (i == 0) {
            this.mDidAcceptNestedScrollTouch = z;
        } else if (i == 1) {
            this.mDidAcceptNestedScrollNonTouch = z;
        }
    }

    public final void R7N8DF4OVS() {
        this.mDidBlockInteraction = false;
    }

    public final void SJowARcXwM(boolean z) {
        this.mDidChangeAfterNestedScroll = z;
    }

    public final boolean Wja3o2vx62() {
        return this.mDidChangeAfterNestedScroll;
    }

    public final void cWbN6pumKk(C3464Wja3o2vx62 wja3o2vx62) {
        C3464Wja3o2vx62 wja3o2vx622 = this.HISPj7KHQ7;
        if (wja3o2vx622 != wja3o2vx62) {
            if (wja3o2vx622 != null) {
                wja3o2vx622.OyIbF7L6XB();
            }
            this.HISPj7KHQ7 = wja3o2vx62;
            this.Wja3o2vx62 = true;
            if (wja3o2vx62 != null) {
                wja3o2vx62.cWbN6pumKk(this);
            }
        }
    }

    public final boolean eyd3OXAZgV() {
        boolean z = this.mDidBlockInteraction;
        if (z) {
            return true;
        }
        this.mDidBlockInteraction = z;
        return z;
    }

    public C3459BsUTWEAMAI(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C3464Wja3o2vx62 wja3o2vx62;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, HISPj7KHQ7.Wja3o2vx62);
        this.eyd3OXAZgV = obtainStyledAttributes.getInteger(0, 0);
        this.R7N8DF4OVS = obtainStyledAttributes.getResourceId(1, -1);
        this.DxDJysLV5r = obtainStyledAttributes.getInteger(2, 0);
        this.BsUTWEAMAI = obtainStyledAttributes.getInteger(6, -1);
        this.cWbN6pumKk = obtainStyledAttributes.getInt(5, 0);
        this.SJowARcXwM = obtainStyledAttributes.getInt(4, 0);
        boolean hasValue = obtainStyledAttributes.hasValue(3);
        this.Wja3o2vx62 = hasValue;
        if (hasValue) {
            String string = obtainStyledAttributes.getString(3);
            String str = CoordinatorLayout.o0000OO;
            if (TextUtils.isEmpty(string)) {
                wja3o2vx62 = null;
            } else {
                if (string.startsWith(".")) {
                    string = context.getPackageName() + string;
                } else if (string.indexOf(46) < 0) {
                    String str2 = CoordinatorLayout.o0000OO;
                    if (!TextUtils.isEmpty(str2)) {
                        string = str2 + '.' + string;
                    }
                }
                try {
                    ThreadLocal threadLocal = CoordinatorLayout.o0000OOo;
                    Map map = (Map) threadLocal.get();
                    if (map == null) {
                        map = new HashMap();
                        threadLocal.set(map);
                    }
                    Constructor<?> constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                        constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.o0000OOO);
                        constructor.setAccessible(true);
                        map.put(string, constructor);
                    }
                    wja3o2vx62 = (C3464Wja3o2vx62) constructor.newInstance(new Object[]{context, attributeSet});
                } catch (Exception e) {
                    throw new RuntimeException(C0810OooO0o.OooO0o("Could not inflate Behavior subclass ", string), e);
                }
            }
            this.HISPj7KHQ7 = wja3o2vx62;
        }
        obtainStyledAttributes.recycle();
        C3464Wja3o2vx62 wja3o2vx622 = this.HISPj7KHQ7;
        if (wja3o2vx622 != null) {
            wja3o2vx622.cWbN6pumKk(this);
        }
    }

    public C3459BsUTWEAMAI(C3459BsUTWEAMAI bsUTWEAMAI) {
        super(bsUTWEAMAI);
    }

    public C3459BsUTWEAMAI(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
    }

    public C3459BsUTWEAMAI(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
    }
}
