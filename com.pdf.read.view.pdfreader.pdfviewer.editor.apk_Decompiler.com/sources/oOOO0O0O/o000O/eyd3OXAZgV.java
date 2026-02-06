package oOOO0O0O.o000O;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import java.util.HashMap;
import oOOO0O0O.o000O0o0.OooO0OO;
import oOOO0O0O.o000O0o0.R7N8DF4OVS;

public abstract class eyd3OXAZgV extends View {
    private View[] mViews = null;
    public int o0000OO;
    public int[] o0000OO0 = new int[32];
    public final Context o0000OOO;
    public OooO0OO o0000OOo;
    public String o0000Oo;
    public String o0000Oo0;
    public final HashMap o0000OoO = new HashMap();

    public eyd3OXAZgV(Context context) {
        super(context);
        this.o0000OOO = context;
        SJowARcXwM((AttributeSet) null);
    }

    public final void BsUTWEAMAI(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i = 0; i < this.o0000OO; i++) {
            View view = (View) constraintLayout.o0000OO0.get(this.o0000OO0[i]);
            if (view != null) {
                view.setVisibility(visibility);
                if (elevation > 0.0f) {
                    view.setTranslationZ(view.getTranslationZ() + elevation);
                }
            }
        }
    }

    public final void DxDJysLV5r() {
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ConstraintLayout)) {
            BsUTWEAMAI((ConstraintLayout) parent);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x006f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(java.lang.String r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L_0x0087
            int r0 = r6.length()
            if (r0 != 0) goto L_0x000a
            goto L_0x0087
        L_0x000a:
            android.content.Context r0 = r5.o0000OOO
            if (r0 != 0) goto L_0x000f
            return
        L_0x000f:
            java.lang.String r6 = r6.trim()
            android.view.ViewParent r1 = r5.getParent()
            boolean r1 = r1 instanceof androidx.constraintlayout.widget.ConstraintLayout
            r2 = 0
            if (r1 == 0) goto L_0x0023
            android.view.ViewParent r1 = r5.getParent()
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            goto L_0x0024
        L_0x0023:
            r1 = r2
        L_0x0024:
            boolean r3 = r5.isInEditMode()
            if (r3 == 0) goto L_0x003b
            if (r1 == 0) goto L_0x003b
            java.lang.Object r3 = r1.OooO00o(r6)
            boolean r4 = r3 instanceof java.lang.Integer
            if (r4 == 0) goto L_0x003b
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            goto L_0x003c
        L_0x003b:
            r3 = 0
        L_0x003c:
            if (r3 != 0) goto L_0x0044
            if (r1 == 0) goto L_0x0044
            int r3 = r5.cWbN6pumKk(r1, r6)
        L_0x0044:
            if (r3 != 0) goto L_0x0050
            java.lang.Class<oOOO0O0O.o000O.OooOO0> r1 = oOOO0O0O.o000O.OooOO0.class
            java.lang.reflect.Field r1 = r1.getField(r6)     // Catch:{ Exception -> 0x0050 }
            int r3 = r1.getInt(r2)     // Catch:{ Exception -> 0x0050 }
        L_0x0050:
            if (r3 != 0) goto L_0x0060
            android.content.res.Resources r1 = r0.getResources()
            java.lang.String r2 = "id"
            java.lang.String r0 = r0.getPackageName()
            int r3 = r1.getIdentifier(r6, r2, r0)
        L_0x0060:
            if (r3 == 0) goto L_0x006f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.util.HashMap r1 = r5.o0000OoO
            r1.put(r0, r6)
            r5.Wja3o2vx62(r3)
            goto L_0x0087
        L_0x006f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Could not find id of \""
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r6 = "\""
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "ConstraintHelper"
            android.util.Log.w(r0, r6)
        L_0x0087:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000O.eyd3OXAZgV.HISPj7KHQ7(java.lang.String):void");
    }

    public void OooO00o() {
    }

    public final void OooO0O0() {
        if (this.o0000OOo != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof R7N8DF4OVS) {
                ((R7N8DF4OVS) layoutParams).Oooooo0 = this.o0000OOo;
            }
        }
    }

    public void OyIbF7L6XB(R7N8DF4OVS r7n8df4ovs, boolean z) {
    }

    public void R7N8DF4OVS(ConstraintLayout constraintLayout) {
    }

    public void SJowARcXwM(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, OooOO0O.Wja3o2vx62);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 35) {
                    String string = obtainStyledAttributes.getString(index);
                    this.o0000Oo0 = string;
                    setIds(string);
                } else if (index == 36) {
                    String string2 = obtainStyledAttributes.getString(index);
                    this.o0000Oo = string2;
                    setReferenceTags(string2);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public final void Wja3o2vx62(int i) {
        if (i != getId()) {
            int i2 = this.o0000OO + 1;
            int[] iArr = this.o0000OO0;
            if (i2 > iArr.length) {
                this.o0000OO0 = Arrays.copyOf(iArr, iArr.length * 2);
            }
            int[] iArr2 = this.o0000OO0;
            int i3 = this.o0000OO;
            iArr2[i3] = i;
            this.o0000OO = i3 + 1;
        }
    }

    public final int cWbN6pumKk(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String str2;
        if (str == null || constraintLayout == null || (resources = this.o0000OOO.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            if (childAt.getId() != -1) {
                try {
                    str2 = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    str2 = null;
                }
                if (str.equals(str2)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    public final void eyd3OXAZgV(String str) {
        if (str != null && str.length() != 0 && this.o0000OOO != null) {
            String trim = str.trim();
            ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
            if (constraintLayout == null) {
                Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
                return;
            }
            int childCount = constraintLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = constraintLayout.getChildAt(i);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if ((layoutParams instanceof R7N8DF4OVS) && trim.equals(((R7N8DF4OVS) layoutParams).Oooo)) {
                    if (childAt.getId() == -1) {
                        Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                    } else {
                        Wja3o2vx62(childAt.getId());
                    }
                }
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.o0000OO0, this.o0000OO);
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.o0000Oo0;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.o0000Oo;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    public final void onDraw(Canvas canvas) {
    }

    public void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setIds(String str) {
        this.o0000Oo0 = str;
        if (str != null) {
            int i = 0;
            this.o0000OO = 0;
            while (true) {
                int indexOf = str.indexOf(44, i);
                if (indexOf == -1) {
                    HISPj7KHQ7(str.substring(i));
                    return;
                } else {
                    HISPj7KHQ7(str.substring(i, indexOf));
                    i = indexOf + 1;
                }
            }
        }
    }

    public void setReferenceTags(String str) {
        this.o0000Oo = str;
        if (str != null) {
            int i = 0;
            this.o0000OO = 0;
            while (true) {
                int indexOf = str.indexOf(44, i);
                if (indexOf == -1) {
                    eyd3OXAZgV(str.substring(i));
                    return;
                } else {
                    eyd3OXAZgV(str.substring(i, indexOf));
                    i = indexOf + 1;
                }
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.o0000Oo0 = null;
        this.o0000OO = 0;
        for (int Wja3o2vx62 : iArr) {
            Wja3o2vx62(Wja3o2vx62);
        }
    }

    public final void setTag(int i, Object obj) {
        super.setTag(i, obj);
        if (obj == null && this.o0000Oo0 == null) {
            Wja3o2vx62(i);
        }
    }

    public eyd3OXAZgV(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o0000OOO = context;
        SJowARcXwM(attributeSet);
    }
}
