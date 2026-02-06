package oOOO0O0O.OooOooo;

import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import oOOO0O0O.OooOo0O.C0456R7N8DF4OVS;
import oOOO0O0O.OooOo0O.cWbN6pumKk;
import oOOO0O0O.OooOoO0.OooO0O0;
import oOOO0O0O.OooOoO0.OooOO0O;
import oOOO0O0O.OooOoo.C0480DxDJysLV5r;
import oOOO0O0O.OooOooO.C0500cWbN6pumKk;

/* renamed from: oOOO0O0O.OooOooo.OooOooo  reason: case insensitive filesystem */
public abstract class C0530OooOooo extends FrameLayout {
    private C0529OooOooO mAttachListener;
    private final Rect mDecorPadding = new Rect();
    private TypedValue mFixedHeightMajor;
    private TypedValue mFixedHeightMinor;
    private TypedValue mFixedWidthMajor;
    private TypedValue mFixedWidthMinor;
    private TypedValue mMinWidthMajor;
    private TypedValue mMinWidthMinor;

    public C0530OooOooo(C0480DxDJysLV5r dxDJysLV5r) {
        super(dxDJysLV5r, (AttributeSet) null, 0);
    }

    public final void HISPj7KHQ7(int i, int i2, int i3, int i4) {
        this.mDecorPadding.set(i, i2, i3, i4);
        int i5 = C0456R7N8DF4OVS.HISPj7KHQ7;
        if (isLaidOut()) {
            requestLayout();
        }
    }

    public TypedValue getFixedHeightMajor() {
        if (this.mFixedHeightMajor == null) {
            this.mFixedHeightMajor = new TypedValue();
        }
        return this.mFixedHeightMajor;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.mFixedHeightMinor == null) {
            this.mFixedHeightMinor = new TypedValue();
        }
        return this.mFixedHeightMinor;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.mFixedWidthMajor == null) {
            this.mFixedWidthMajor = new TypedValue();
        }
        return this.mFixedWidthMajor;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.mFixedWidthMinor == null) {
            this.mFixedWidthMinor = new TypedValue();
        }
        return this.mFixedWidthMinor;
    }

    public TypedValue getMinWidthMajor() {
        if (this.mMinWidthMajor == null) {
            this.mMinWidthMajor = new TypedValue();
        }
        return this.mMinWidthMajor;
    }

    public TypedValue getMinWidthMinor() {
        if (this.mMinWidthMinor == null) {
            this.mMinWidthMinor = new TypedValue();
        }
        return this.mMinWidthMinor;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0529OooOooO oooOooO = this.mAttachListener;
        if (oooOooO != null) {
            OooOO0O oooOO0O = ((OooO0O0) oooOooO).HISPj7KHQ7;
            if (oooOO0O.o0000OO != null) {
                oooOO0O.o000O000.getDecorView().removeCallbacks(oooOO0O.o000);
                if (oooOO0O.o0000OO.isShowing()) {
                    try {
                        oooOO0O.o0000OO.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                oooOO0O.o0000OO = null;
            }
            cWbN6pumKk cwbn6pumkk = oooOO0O.o0000OoO;
            if (cwbn6pumkk != null) {
                cwbn6pumkk.Wja3o2vx62();
            }
            C0500cWbN6pumKk cwbn6pumkk2 = oooOO0O.OooOOo0(0).OooO0OO;
            if (cwbn6pumkk2 != null) {
                cwbn6pumkk2.DxDJysLV5r(true);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00b8  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00cc  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00dd  */
    /* JADX WARNING: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onMeasure(int r14, int r15) {
        /*
            r13 = this;
            android.content.Context r0 = r13.getContext()
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r1 = r0.widthPixels
            int r2 = r0.heightPixels
            r3 = 0
            r4 = 1
            if (r1 >= r2) goto L_0x0016
            r1 = r4
            goto L_0x0017
        L_0x0016:
            r1 = r3
        L_0x0017:
            int r2 = android.view.View.MeasureSpec.getMode(r14)
            int r5 = android.view.View.MeasureSpec.getMode(r15)
            r6 = 6
            r7 = 5
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            r9 = 1073741824(0x40000000, float:2.0)
            if (r2 != r8) goto L_0x0060
            if (r1 == 0) goto L_0x002c
            android.util.TypedValue r10 = r13.mFixedWidthMinor
            goto L_0x002e
        L_0x002c:
            android.util.TypedValue r10 = r13.mFixedWidthMajor
        L_0x002e:
            if (r10 == 0) goto L_0x0060
            int r11 = r10.type
            if (r11 == 0) goto L_0x0060
            if (r11 != r7) goto L_0x003b
            float r10 = r10.getDimension(r0)
            goto L_0x0045
        L_0x003b:
            if (r11 != r6) goto L_0x0047
            int r11 = r0.widthPixels
            float r12 = (float) r11
            float r11 = (float) r11
            float r10 = r10.getFraction(r12, r11)
        L_0x0045:
            int r10 = (int) r10
            goto L_0x0048
        L_0x0047:
            r10 = r3
        L_0x0048:
            if (r10 <= 0) goto L_0x0060
            android.graphics.Rect r11 = r13.mDecorPadding
            int r12 = r11.left
            int r11 = r11.right
            int r12 = r12 + r11
            int r10 = r10 - r12
            int r14 = android.view.View.MeasureSpec.getSize(r14)
            int r14 = java.lang.Math.min(r10, r14)
            int r14 = android.view.View.MeasureSpec.makeMeasureSpec(r14, r9)
            r10 = r4
            goto L_0x0061
        L_0x0060:
            r10 = r3
        L_0x0061:
            if (r5 != r8) goto L_0x009a
            if (r1 == 0) goto L_0x0068
            android.util.TypedValue r5 = r13.mFixedHeightMajor
            goto L_0x006a
        L_0x0068:
            android.util.TypedValue r5 = r13.mFixedHeightMinor
        L_0x006a:
            if (r5 == 0) goto L_0x009a
            int r11 = r5.type
            if (r11 == 0) goto L_0x009a
            if (r11 != r7) goto L_0x0077
            float r5 = r5.getDimension(r0)
            goto L_0x0081
        L_0x0077:
            if (r11 != r6) goto L_0x0083
            int r11 = r0.heightPixels
            float r12 = (float) r11
            float r11 = (float) r11
            float r5 = r5.getFraction(r12, r11)
        L_0x0081:
            int r5 = (int) r5
            goto L_0x0084
        L_0x0083:
            r5 = r3
        L_0x0084:
            if (r5 <= 0) goto L_0x009a
            android.graphics.Rect r11 = r13.mDecorPadding
            int r12 = r11.top
            int r11 = r11.bottom
            int r12 = r12 + r11
            int r5 = r5 - r12
            int r15 = android.view.View.MeasureSpec.getSize(r15)
            int r15 = java.lang.Math.min(r5, r15)
            int r15 = android.view.View.MeasureSpec.makeMeasureSpec(r15, r9)
        L_0x009a:
            super.onMeasure(r14, r15)
            int r14 = r13.getMeasuredWidth()
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r14, r9)
            if (r10 != 0) goto L_0x00db
            if (r2 != r8) goto L_0x00db
            if (r1 == 0) goto L_0x00ae
            android.util.TypedValue r1 = r13.mMinWidthMinor
            goto L_0x00b0
        L_0x00ae:
            android.util.TypedValue r1 = r13.mMinWidthMajor
        L_0x00b0:
            if (r1 == 0) goto L_0x00db
            int r2 = r1.type
            if (r2 == 0) goto L_0x00db
            if (r2 != r7) goto L_0x00bd
            float r0 = r1.getDimension(r0)
            goto L_0x00c7
        L_0x00bd:
            if (r2 != r6) goto L_0x00c9
            int r0 = r0.widthPixels
            float r2 = (float) r0
            float r0 = (float) r0
            float r0 = r1.getFraction(r2, r0)
        L_0x00c7:
            int r0 = (int) r0
            goto L_0x00ca
        L_0x00c9:
            r0 = r3
        L_0x00ca:
            if (r0 <= 0) goto L_0x00d4
            android.graphics.Rect r1 = r13.mDecorPadding
            int r2 = r1.left
            int r1 = r1.right
            int r2 = r2 + r1
            int r0 = r0 - r2
        L_0x00d4:
            if (r14 >= r0) goto L_0x00db
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r9)
            r3 = r4
        L_0x00db:
            if (r3 == 0) goto L_0x00e0
            super.onMeasure(r5, r15)
        L_0x00e0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOooo.C0530OooOooo.onMeasure(int, int):void");
    }

    public void setAttachListener(C0529OooOooO oooOooO) {
        this.mAttachListener = oooOooO;
    }
}
