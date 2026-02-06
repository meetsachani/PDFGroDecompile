package com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.logging.type.LogSeverity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState;
import oOOO0O0O.OooO.C0385OooOo0O;
import oOOO0O0O.o000Oooo.C1521OooOOo;
import oOOO0O0O.o000Oooo.C1524OooOo0;
import oOOO0O0O.o000Oooo.C1525OooOo0O;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o00OoO.C2397OooOo;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.o0oooo0.C7101BsUTWEAMAI;
import oOOO0O0O.oO000Oo.HISPj7KHQ7;
import oOOO0O0O.oO000oO0.Wja3o2vx62;
import oOOO0O0O.oO0OO0oo.C7771BsUTWEAMAI;
import oOOO0O0O.oO0OO0oo.C7772DxDJysLV5r;
import oOOO0O0O.oO0OO0oo.C7773HISPj7KHQ7;
import oOOO0O0O.oO0OO0oo.C7774R7N8DF4OVS;
import oOOO0O0O.oO0OO0oo.C7775Wja3o2vx62;
import oOOO0O0O.oO0OO0oo.C7776cWbN6pumKk;
import oOOO0O0O.oO0OO0oo.C7777eyd3OXAZgV;
import oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62;
import oOOO0O0O.oO0OOooO.C7891HISPj7KHQ7;
import oOOO0O0O.oO0OOooO.C7892Wja3o2vx62;
import oOOO0O0O.oO0Oo0oo.C7934DxDJysLV5r;
import oOOO0O0O.oO0Oo0oo.C7937Wja3o2vx62;
import oOOO0O0O.oO0Oo0oo.C7939eyd3OXAZgV;
import oOOO0O0O.ooOOOOoo.C9951HISPj7KHQ7;

public class SmartRefreshLayout extends ViewGroup implements C7776cWbN6pumKk, C1524OooOo0 {
    public static final ViewGroup.MarginLayoutParams oOO00O = new ViewGroup.MarginLayoutParams(-1, -1);
    public long o00;
    public boolean o000;
    public int o0000OO;
    public final int o0000OO0;
    public int o0000OOO;
    public int o0000OOo;
    public final int o0000Oo = LogSeverity.NOTICE_VALUE;
    public final int o0000Oo0 = LogSeverity.NOTICE_VALUE;
    public final int o0000OoO;
    public float o0000o;
    public float o0000o0;
    public float o0000o0O;
    public float o0000o0o;
    public final float o0000oO0 = 1.0f;
    public final float o0000oOO = 0.16666667f;
    public final float o0000oOo = 0.5f;
    public char o0000oo0 = 'n';
    public boolean o0000ooO;
    public final boolean o000O = true;
    public final Scroller o000O0;
    public final int o000O00;
    public boolean o000O000;
    public int o000O00O;
    public final int o000O0O = -1;
    public final int[] o000O0O0;
    public final VelocityTracker o000O0Oo;
    public final int o000O0o = -1;
    public boolean o000O0o0 = true;
    public boolean o000O0oO = false;
    public final boolean o000O0oo = true;
    public final boolean o000OO00 = true;
    public final HISPj7KHQ7 o000OO0O;
    public final boolean o000OO0o = false;
    public final boolean o000OOO = true;
    public final boolean o000OOo0 = true;
    public final boolean o000OOoO = false;
    public final boolean o000Oo = true;
    public final int o000Oo0;
    public final boolean o000Oo00 = true;
    public final boolean o000Oo0O = false;
    public final boolean o000Oo0o = true;
    public final int o000OoO = -1;
    public final boolean o000OoOO = true;
    public boolean o000OoOo = true;
    public final int o000Ooo = -1;
    public final boolean o000Ooo0 = false;
    public final boolean o000OooO = false;
    public boolean o000Oooo = false;
    public boolean o000o00 = false;
    public boolean o000o000 = false;
    public Wja3o2vx62 o000o00O;
    public int o000o00o;
    public final C1521OooOOo o000o0O;
    public final int[] o000o0O0 = new int[2];
    public final C1525OooOo0O o000o0OO;
    public int o000o0Oo;
    public int o000o0o;
    public C7891HISPj7KHQ7 o000o0o0;
    public C7891HISPj7KHQ7 o000o0oO;
    public final int o000o0oo;
    public final int o000oOoo;
    public C7771BsUTWEAMAI o000oo;
    public final float o000oo0;
    public final float o000oo00;
    public final float o000oo0O;
    public final float o000oo0o;
    public C9951HISPj7KHQ7 o000ooO;
    public C7772DxDJysLV5r o000ooO0;
    public Paint o000ooOO;
    public final C3471R7N8DF4OVS o000ooo;
    public final Handler o000ooo0;
    public RefreshState o000oooO;
    public RefreshState o000oooo;
    public Runnable o00O00;
    public boolean o00O000;
    public int o00O0000;
    public MotionEvent o00O000o;
    public ValueAnimator o00O00O;
    public boolean o00oOoo;
    public int o0O0ooO;
    public final boolean o0OoO0o = true;
    public boolean oooo00o;

    /* JADX WARNING: type inference failed for: r8v0, types: [oOOO0O0O.o000Oooo.OooOo0O, java.lang.Object] */
    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1521OooOOo oooOOo = new C1521OooOOo(this);
        this.o000o0O = oooOOo;
        this.o000o0OO = new Object();
        C7891HISPj7KHQ7 hISPj7KHQ7 = C7891HISPj7KHQ7.eyd3OXAZgV;
        this.o000o0o0 = hISPj7KHQ7;
        this.o000o0oO = hISPj7KHQ7;
        this.o000oo00 = 2.5f;
        this.o000oo0 = 2.5f;
        this.o000oo0O = 1.0f;
        this.o000oo0o = 1.0f;
        this.o000ooo = new C3471R7N8DF4OVS(this, 13);
        RefreshState refreshState = RefreshState.None;
        this.o000oooO = refreshState;
        this.o000oooo = refreshState;
        this.o00 = 0;
        this.o00O0000 = 0;
        this.o0O0ooO = 0;
        this.o00oOoo = false;
        this.o00O000 = false;
        this.o00O000o = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.o000ooo0 = new Handler();
        this.o000O0 = new Scroller(context);
        this.o000O0Oo = VelocityTracker.obtain();
        this.o0000OoO = context.getResources().getDisplayMetrics().heightPixels;
        this.o000OO0O = new HISPj7KHQ7(0);
        this.o0000OO0 = viewConfiguration.getScaledTouchSlop();
        this.o000Oo0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.o000O00 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.o000o0o = HISPj7KHQ7.eyd3OXAZgV(60.0f);
        this.o000o0Oo = HISPj7KHQ7.eyd3OXAZgV(100.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7101BsUTWEAMAI.OyIbF7L6XB);
        if (!obtainStyledAttributes.hasValue(1)) {
            super.setClipToPadding(false);
        }
        if (!obtainStyledAttributes.hasValue(0)) {
            super.setClipChildren(false);
        }
        this.o0000oOo = obtainStyledAttributes.getFloat(5, 0.5f);
        this.o000oo00 = obtainStyledAttributes.getFloat(32, 2.5f);
        this.o000oo0 = obtainStyledAttributes.getFloat(27, 2.5f);
        this.o000oo0O = obtainStyledAttributes.getFloat(34, 1.0f);
        this.o000oo0o = obtainStyledAttributes.getFloat(29, 1.0f);
        this.o000O0o0 = obtainStyledAttributes.getBoolean(20, this.o000O0o0);
        this.o0000Oo = obtainStyledAttributes.getInt(36, LogSeverity.NOTICE_VALUE);
        this.o000O0oO = obtainStyledAttributes.getBoolean(13, this.o000O0oO);
        this.o000o0Oo = obtainStyledAttributes.getDimensionPixelOffset(30, this.o000o0Oo);
        this.o000o0o = obtainStyledAttributes.getDimensionPixelOffset(25, this.o000o0o);
        this.o000o0oo = obtainStyledAttributes.getDimensionPixelOffset(31, this.o000o0oo);
        this.o000oOoo = obtainStyledAttributes.getDimensionPixelOffset(26, this.o000oOoo);
        this.o000Ooo0 = obtainStyledAttributes.getBoolean(4, false);
        this.o000OooO = obtainStyledAttributes.getBoolean(3, false);
        this.o000OO00 = obtainStyledAttributes.getBoolean(12, true);
        this.o0OoO0o = obtainStyledAttributes.getBoolean(11, true);
        this.o000OOO = obtainStyledAttributes.getBoolean(18, true);
        this.o000Oo00 = obtainStyledAttributes.getBoolean(6, true);
        this.o000OOo0 = obtainStyledAttributes.getBoolean(16, true);
        boolean z = obtainStyledAttributes.getBoolean(19, false);
        this.o000Oo0O = z;
        this.o000Oo0o = obtainStyledAttributes.getBoolean(21, true);
        this.o000Oo = obtainStyledAttributes.getBoolean(22, true);
        this.o000OoOO = obtainStyledAttributes.getBoolean(14, true);
        boolean z2 = obtainStyledAttributes.getBoolean(9, false);
        this.o000OO0o = z2;
        this.o000OO0o = obtainStyledAttributes.getBoolean(10, z2);
        this.o000O0oo = obtainStyledAttributes.getBoolean(8, true);
        this.o000O = obtainStyledAttributes.getBoolean(7, true);
        this.o000OOoO = obtainStyledAttributes.getBoolean(17, false);
        this.o000OoO = obtainStyledAttributes.getResourceId(24, -1);
        this.o000O0o = obtainStyledAttributes.getResourceId(23, -1);
        this.o000Ooo = obtainStyledAttributes.getResourceId(33, -1);
        this.o000O0O = obtainStyledAttributes.getResourceId(28, -1);
        boolean z3 = obtainStyledAttributes.getBoolean(15, this.o000OoOo);
        this.o000OoOo = z3;
        oooOOo.OyIbF7L6XB(z3);
        this.o000o00 = this.o000o00 || obtainStyledAttributes.hasValue(13);
        obtainStyledAttributes.hasValue(12);
        obtainStyledAttributes.hasValue(11);
        boolean hasValue = obtainStyledAttributes.hasValue(30);
        C7891HISPj7KHQ7 hISPj7KHQ72 = C7891HISPj7KHQ7.R7N8DF4OVS;
        this.o000o0o0 = hasValue ? hISPj7KHQ72 : this.o000o0o0;
        this.o000o0oO = !obtainStyledAttributes.hasValue(25) ? this.o000o0oO : hISPj7KHQ72;
        int color = obtainStyledAttributes.getColor(2, 0);
        int color2 = obtainStyledAttributes.getColor(35, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.o000O0O0 = new int[]{color2, color};
            } else {
                this.o000O0O0 = new int[]{color2};
            }
        } else if (color != 0) {
            this.o000O0O0 = new int[]{0, color};
        }
        if (z && !this.o000o00 && !this.o000O0oO) {
            this.o000O0oO = true;
        }
        obtainStyledAttributes.recycle();
    }

    public static void setDefaultRefreshFooterCreator(@NonNull C7773HISPj7KHQ7 hISPj7KHQ7) {
    }

    public static void setDefaultRefreshHeaderCreator(@NonNull C7775Wja3o2vx62 wja3o2vx62) {
    }

    public static void setDefaultRefreshInitializer(@NonNull C7777eyd3OXAZgV eyd3oxazgv) {
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01bf  */
    /* JADX WARNING: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO(float r16) {
        /*
            r15 = this;
            r0 = r15
            boolean r1 = r0.oooo00o
            r2 = 0
            if (r1 == 0) goto L_0x001c
            boolean r1 = r0.o000OoOO
            if (r1 != 0) goto L_0x001c
            int r1 = (r16 > r2 ? 1 : (r16 == r2 ? 0 : -1))
            if (r1 >= 0) goto L_0x001c
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r1 = r0.o000ooO
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r3 = r1.o0000OoO
            android.view.View r1 = r1.o0000OO0
            boolean r1 = r3.HISPj7KHQ7(r1)
            if (r1 != 0) goto L_0x001c
            r1 = r2
            goto L_0x001e
        L_0x001c:
            r1 = r16
        L_0x001e:
            int r3 = r0.o0000OoO
            int r4 = r3 * 5
            float r4 = (float) r4
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            r5 = 0
            if (r4 <= 0) goto L_0x0052
            java.lang.Object r4 = r15.getTag()
            if (r4 != 0) goto L_0x0052
            float r4 = r0.o0000o
            float r6 = (float) r3
            r7 = 1086324736(0x40c00000, float:6.0)
            float r7 = r6 / r7
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 >= 0) goto L_0x0052
            float r4 = r0.o0000o0o
            r7 = 1098907648(0x41800000, float:16.0)
            float r6 = r6 / r7
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 >= 0) goto L_0x0052
            android.content.Context r4 = r15.getContext()
            java.lang.String r6 = "你这么死拉，臣妾做不到啊！"
            android.widget.Toast r4 = android.widget.Toast.makeText(r4, r6, r5)
            r4.show()
            r15.setTag(r6)
        L_0x0052:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r4 = r0.o000oooO
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r6 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.TwoLevel
            boolean r7 = r0.o000Oo00
            oOOO0O0O.o0ooOO.R7N8DF4OVS r8 = r0.o000ooo
            r9 = 1
            r10 = 1065353216(0x3f800000, float:1.0)
            if (r4 != r6) goto L_0x0080
            int r6 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r6 <= 0) goto L_0x0080
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r6 = r0.o000ooO
            if (r6 == 0) goto L_0x0080
            int r3 = r15.getMeasuredHeight()
            float r4 = r0.o0000oO0
            int r6 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r6 <= 0) goto L_0x0073
            int r3 = (int) r4
            goto L_0x0076
        L_0x0073:
            float r3 = (float) r3
            float r3 = r3 * r4
            int r3 = (int) r3
        L_0x0076:
            int r4 = (int) r1
            int r3 = java.lang.Math.min(r4, r3)
            r8.OooOO0O(r3, r9)
            goto L_0x019f
        L_0x0080:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r6 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.Refreshing
            float r11 = r0.o000oo00
            float r12 = r0.o0000oOo
            r13 = 4636737291354636288(0x4059000000000000, double:100.0)
            if (r4 != r6) goto L_0x00d1
            int r6 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r6 < 0) goto L_0x00d1
            int r4 = r0.o000o0Oo
            float r4 = (float) r4
            int r6 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r6 >= 0) goto L_0x009b
            int r3 = (int) r1
            r8.OooOO0O(r3, r9)
            goto L_0x019f
        L_0x009b:
            float r11 = r11 - r10
            float r11 = r11 * r4
            int r3 = r3 * 4
            int r3 = r3 / 3
            int r4 = r15.getHeight()
            int r3 = java.lang.Math.max(r3, r4)
            int r4 = r0.o000o0Oo
            int r3 = r3 - r4
            float r3 = (float) r3
            float r4 = (float) r4
            float r4 = r1 - r4
            float r4 = r4 * r12
            float r4 = java.lang.Math.max(r2, r4)
            float r6 = -r4
            int r12 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r12 != 0) goto L_0x00bb
            r3 = r10
        L_0x00bb:
            float r6 = r6 / r3
            double r5 = (double) r6
            double r5 = java.lang.Math.pow(r13, r5)
            float r3 = (float) r5
            float r10 = r10 - r3
            float r10 = r10 * r11
            float r3 = java.lang.Math.min(r10, r4)
            int r3 = (int) r3
            int r4 = r0.o000o0Oo
            int r3 = r3 + r4
            r8.OooOO0O(r3, r9)
            goto L_0x019f
        L_0x00d1:
            int r5 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            float r6 = r0.o000oo0
            if (r5 >= 0) goto L_0x0142
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r5 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.Loading
            if (r4 == r5) goto L_0x00fd
            boolean r4 = r0.o000OO0o
            if (r4 == 0) goto L_0x00ef
            boolean r4 = r0.o000Oooo
            if (r4 == 0) goto L_0x00ef
            boolean r4 = r0.o000o000
            if (r4 == 0) goto L_0x00ef
            boolean r4 = r0.o000O0oO
            boolean r4 = r15.OooO0oO(r4)
            if (r4 != 0) goto L_0x00fd
        L_0x00ef:
            if (r7 == 0) goto L_0x0142
            boolean r4 = r0.o000Oooo
            if (r4 != 0) goto L_0x0142
            boolean r4 = r0.o000O0oO
            boolean r4 = r15.OooO0oO(r4)
            if (r4 == 0) goto L_0x0142
        L_0x00fd:
            int r4 = r0.o000o0o
            int r5 = -r4
            float r5 = (float) r5
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 <= 0) goto L_0x010b
            int r3 = (int) r1
            r8.OooOO0O(r3, r9)
            goto L_0x019f
        L_0x010b:
            float r6 = r6 - r10
            float r4 = (float) r4
            float r6 = r6 * r4
            int r3 = r3 * 4
            int r3 = r3 / 3
            int r4 = r15.getHeight()
            int r3 = java.lang.Math.max(r3, r4)
            int r4 = r0.o000o0o
            int r3 = r3 - r4
            float r3 = (float) r3
            float r4 = (float) r4
            float r4 = r4 + r1
            float r4 = r4 * r12
            float r4 = java.lang.Math.min(r2, r4)
            float r4 = -r4
            float r5 = -r4
            int r11 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r11 != 0) goto L_0x012c
            r3 = r10
        L_0x012c:
            float r5 = r5 / r3
            double r11 = (double) r5
            double r11 = java.lang.Math.pow(r13, r11)
            float r3 = (float) r11
            float r10 = r10 - r3
            float r10 = r10 * r6
            float r3 = java.lang.Math.min(r10, r4)
            float r3 = -r3
            int r3 = (int) r3
            int r4 = r0.o000o0o
            int r3 = r3 - r4
            r8.OooOO0O(r3, r9)
            goto L_0x019f
        L_0x0142:
            int r4 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r4 < 0) goto L_0x0172
            int r4 = r0.o000o0Oo
            float r4 = (float) r4
            float r11 = r11 * r4
            int r3 = r3 / 2
            int r4 = r15.getHeight()
            int r3 = java.lang.Math.max(r3, r4)
            float r3 = (float) r3
            float r12 = r12 * r1
            float r4 = java.lang.Math.max(r2, r12)
            float r5 = -r4
            int r6 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r6 != 0) goto L_0x0160
            r3 = r10
        L_0x0160:
            float r5 = r5 / r3
            double r5 = (double) r5
            double r5 = java.lang.Math.pow(r13, r5)
            float r3 = (float) r5
            float r10 = r10 - r3
            float r10 = r10 * r11
            float r3 = java.lang.Math.min(r10, r4)
            int r3 = (int) r3
            r8.OooOO0O(r3, r9)
            goto L_0x019f
        L_0x0172:
            int r4 = r0.o000o0o
            float r4 = (float) r4
            float r6 = r6 * r4
            int r3 = r3 / 2
            int r4 = r15.getHeight()
            int r3 = java.lang.Math.max(r3, r4)
            float r3 = (float) r3
            float r12 = r12 * r1
            float r4 = java.lang.Math.min(r2, r12)
            float r4 = -r4
            float r5 = -r4
            int r11 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r11 != 0) goto L_0x018d
            r3 = r10
        L_0x018d:
            float r5 = r5 / r3
            double r11 = (double) r5
            double r11 = java.lang.Math.pow(r13, r11)
            float r3 = (float) r11
            float r10 = r10 - r3
            float r10 = r10 * r6
            float r3 = java.lang.Math.min(r10, r4)
            float r3 = -r3
            int r3 = (int) r3
            r8.OooOO0O(r3, r9)
        L_0x019f:
            if (r7 == 0) goto L_0x01df
            boolean r3 = r0.o000Oooo
            if (r3 != 0) goto L_0x01df
            boolean r3 = r0.o000O0oO
            boolean r3 = r15.OooO0oO(r3)
            if (r3 == 0) goto L_0x01df
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L_0x01df
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r1 = r0.o000oooO
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r2 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.Refreshing
            if (r1 == r2) goto L_0x01df
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r2 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.Loading
            if (r1 == r2) goto L_0x01df
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r2 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.LoadFinish
            if (r1 == r2) goto L_0x01df
            boolean r1 = r0.o000OooO
            if (r1 == 0) goto L_0x01cc
            r1 = 0
            r0.o00O00 = r1
            int r1 = r0.o000o0o
            int r1 = -r1
            r8.OooO0oo(r1)
        L_0x01cc:
            r1 = 0
            r15.setStateDirectLoading(r1)
            android.os.Handler r1 = r0.o000ooo0
            oOOO0O0O.o0OOO0O0.Wja3o2vx62 r2 = new oOOO0O0O.o0OOO0O0.Wja3o2vx62
            r3 = 11
            r2.<init>(r15, r3)
            int r3 = r0.o0000Oo
            long r3 = (long) r3
            r1.postDelayed(r2, r3)
        L_0x01df:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout.OooO(float):void");
    }

    public final ValueAnimator OooO0Oo(int i, int i2, Interpolator interpolator, int i3) {
        if (this.o0000OO == i) {
            return null;
        }
        ValueAnimator valueAnimator = this.o00O00O;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0);
            this.o00O00O.cancel();
            this.o00O00O = null;
        }
        this.o00O00 = null;
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{this.o0000OO, i});
        this.o00O00O = ofInt;
        ofInt.setDuration((long) i3);
        this.o00O00O.setInterpolator(interpolator);
        this.o00O00O.addListener(new C0385OooOo0O(this, 16));
        this.o00O00O.addUpdateListener(new C2397OooOo(this, 6));
        this.o00O00O.setStartDelay((long) i2);
        this.o00O00O.start();
        return this.o00O00O;
    }

    public final boolean OooO0o(int i) {
        if (i == 0) {
            if (this.o00O00O != null) {
                RefreshState refreshState = this.o000oooO;
                if (refreshState.isFinishing || refreshState == RefreshState.TwoLevelReleased || refreshState == RefreshState.RefreshReleased || refreshState == RefreshState.LoadReleased) {
                    return true;
                }
                RefreshState refreshState2 = RefreshState.PullDownCanceled;
                C3471R7N8DF4OVS r7n8df4ovs = this.o000ooo;
                if (refreshState == refreshState2) {
                    r7n8df4ovs.OooOOo0(RefreshState.PullDownToRefresh);
                } else if (refreshState == RefreshState.PullUpCanceled) {
                    r7n8df4ovs.OooOOo0(RefreshState.PullUpToLoad);
                }
                this.o00O00O.setDuration(0);
                this.o00O00O.cancel();
                this.o00O00O = null;
            }
            this.o00O00 = null;
        }
        return this.o00O00O != null;
    }

    public final void OooO0o0(int i, Boolean bool) {
        int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        C7939eyd3OXAZgV eyd3oxazgv = new C7939eyd3OXAZgV(this, i2, bool);
        if (i3 > 0) {
            this.o000ooo0.postDelayed(eyd3oxazgv, (long) i3);
        } else {
            eyd3oxazgv.run();
        }
    }

    public final boolean OooO0oO(boolean z) {
        return z && !this.o000Oo0O;
    }

    public final boolean OooO0oo(boolean z, C7774R7N8DF4OVS r7n8df4ovs) {
        return z || this.o000Oo0O || r7n8df4ovs == null || ((C7877Wja3o2vx62) r7n8df4ovs).getSpinnerStyle() == C7892Wja3o2vx62.BsUTWEAMAI;
    }

    public final void OooOO0(RefreshState refreshState) {
        RefreshState refreshState2 = this.o000oooO;
        if (refreshState2 != refreshState) {
            this.o000oooO = refreshState;
            this.o000oooo = refreshState;
            C7771BsUTWEAMAI bsUTWEAMAI = this.o000oo;
            C7772DxDJysLV5r dxDJysLV5r = this.o000ooO0;
            if (bsUTWEAMAI != null) {
                bsUTWEAMAI.SJowARcXwM(this, refreshState2, refreshState);
            }
            if (dxDJysLV5r != null) {
                ((C7877Wja3o2vx62) dxDJysLV5r).SJowARcXwM(this, refreshState2, refreshState);
            }
            if (refreshState == RefreshState.LoadFinish) {
                this.o00oOoo = false;
            }
        } else if (this.o000oooo != refreshState2) {
            this.o000oooo = refreshState2;
        }
    }

    public final void OooOO0O() {
        RefreshState refreshState = this.o000oooO;
        RefreshState refreshState2 = RefreshState.TwoLevel;
        C3471R7N8DF4OVS r7n8df4ovs = this.o000ooo;
        if (refreshState == refreshState2) {
            int measuredHeight = getMeasuredHeight();
            float f = this.o0000oO0;
            int i = f > 1.0f ? (int) f : (int) (((float) measuredHeight) * f);
            if (this.o000O00O > -1000 && this.o0000OO > i / 2) {
                ValueAnimator OooO0oo = r7n8df4ovs.OooO0oo(i);
                if (OooO0oo != null) {
                    OooO0oo.setDuration((long) this.o0000Oo0);
                }
            } else if (this.o0000ooO) {
                SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) r7n8df4ovs.o0000OO;
                if (smartRefreshLayout.o000oooO == refreshState2) {
                    smartRefreshLayout.o000ooo.OooOOo0(RefreshState.TwoLevelFinish);
                    if (smartRefreshLayout.o0000OO == 0) {
                        r7n8df4ovs.OooOO0O(0, false);
                        smartRefreshLayout.OooOO0(RefreshState.None);
                        return;
                    }
                    r7n8df4ovs.OooO0oo(0).setDuration((long) smartRefreshLayout.o0000Oo0);
                }
            }
        } else {
            RefreshState refreshState3 = RefreshState.Loading;
            if (refreshState == refreshState3 || (this.o000OO0o && this.o000Oooo && this.o000o000 && this.o0000OO < 0 && OooO0oO(this.o000O0oO))) {
                int i2 = this.o0000OO;
                int i3 = -this.o000o0o;
                if (i2 < i3) {
                    r7n8df4ovs.OooO0oo(i3);
                } else if (i2 > 0) {
                    r7n8df4ovs.OooO0oo(0);
                }
            } else {
                RefreshState refreshState4 = this.o000oooO;
                RefreshState refreshState5 = RefreshState.Refreshing;
                if (refreshState4 == refreshState5) {
                    int i4 = this.o0000OO;
                    int i5 = this.o000o0Oo;
                    if (i4 > i5) {
                        r7n8df4ovs.OooO0oo(i5);
                    } else if (i4 < 0) {
                        r7n8df4ovs.OooO0oo(0);
                    }
                } else if (refreshState4 == RefreshState.PullDownToRefresh) {
                    r7n8df4ovs.OooOOo0(RefreshState.PullDownCanceled);
                } else if (refreshState4 == RefreshState.PullUpToLoad) {
                    r7n8df4ovs.OooOOo0(RefreshState.PullUpCanceled);
                } else if (refreshState4 == RefreshState.ReleaseToRefresh) {
                    r7n8df4ovs.OooOOo0(refreshState5);
                } else if (refreshState4 == RefreshState.ReleaseToLoad) {
                    r7n8df4ovs.OooOOo0(refreshState3);
                } else if (refreshState4 == RefreshState.ReleaseToTwoLevel) {
                    r7n8df4ovs.OooOOo0(RefreshState.TwoLevelReleased);
                } else if (refreshState4 == RefreshState.RefreshReleased) {
                    if (this.o00O00O == null) {
                        r7n8df4ovs.OooO0oo(this.o000o0Oo);
                    }
                } else if (refreshState4 == RefreshState.LoadReleased) {
                    if (this.o00O00O == null) {
                        r7n8df4ovs.OooO0oo(-this.o000o0o);
                    }
                } else if (refreshState4 != RefreshState.LoadFinish && this.o0000OO != 0) {
                    r7n8df4ovs.OooO0oo(0);
                }
            }
        }
    }

    public final void OooOO0o(boolean z) {
        RefreshState refreshState = this.o000oooO;
        if (refreshState == RefreshState.Refreshing && z) {
            OooO0o0(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.o00))), LogSeverity.NOTICE_VALUE) << 16, Boolean.TRUE);
        } else if (refreshState == RefreshState.Loading && z) {
            new C7934DxDJysLV5r((Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.o00))), LogSeverity.NOTICE_VALUE) << 16) >> 16, this, true).run();
        } else if (this.o000Oooo != z) {
            this.o000Oooo = z;
            C7772DxDJysLV5r dxDJysLV5r = this.o000ooO0;
            if (!(dxDJysLV5r instanceof C7772DxDJysLV5r)) {
                return;
            }
            if (((C7877Wja3o2vx62) dxDJysLV5r).OyIbF7L6XB(z)) {
                this.o000o000 = true;
                if (this.o000Oooo && this.o000OO0o && this.o0000OO > 0 && ((C7877Wja3o2vx62) this.o000ooO0).getSpinnerStyle() == C7892Wja3o2vx62.DxDJysLV5r && OooO0oO(this.o000O0oO) && OooO0oo(this.o000O0o0, this.o000oo)) {
                    ((C7877Wja3o2vx62) this.o000ooO0).getView().setTranslationY((float) this.o0000OO);
                    return;
                }
                return;
            }
            this.o000o000 = false;
            new RuntimeException("Footer:" + this.o000ooO0 + " NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])").printStackTrace();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:63:0x00df, code lost:
        if (r4 <= r13.o000o0Oo) goto L_0x00e1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00e6, code lost:
        if (r4 >= (-r13.o000o0o)) goto L_0x00ee;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooOOO(float r14) {
        /*
            r13 = this;
            r0 = 0
            int r1 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r1 != 0) goto L_0x0008
            int r14 = r13.o000O00O
            float r14 = (float) r14
        L_0x0008:
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r1 = r13.o000ooO
            if (r1 == 0) goto L_0x0026
            r13.getScaleY()
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r1 = r13.o000ooO
            android.view.View r1 = r1.o0000OO0
            float r2 = r13.getScaleY()
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x0026
            float r1 = r1.getScaleY()
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L_0x0026
            float r14 = -r14
        L_0x0026:
            float r1 = java.lang.Math.abs(r14)
            int r2 = r13.o000Oo0
            float r2 = (float) r2
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r2 = 0
            if (r1 <= 0) goto L_0x0153
            int r1 = r13.o0000OO
            float r3 = (float) r1
            float r3 = r3 * r14
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 >= 0) goto L_0x00fd
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r3 = r13.o000oooO
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r4 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.Refreshing
            r5 = 1
            if (r3 == r4) goto L_0x0051
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r6 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.Loading
            if (r3 == r6) goto L_0x0051
            if (r1 >= 0) goto L_0x004c
            boolean r6 = r13.o000Oooo
            if (r6 == 0) goto L_0x004c
            goto L_0x0051
        L_0x004c:
            boolean r3 = r3.isReleaseToOpening
            if (r3 == 0) goto L_0x00fd
            return r5
        L_0x0051:
            oOOO0O0O.oO0Oo0oo.R7N8DF4OVS r0 = new oOOO0O0O.oO0Oo0oo.R7N8DF4OVS
            r0.<init>(r13, r14)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r14 = r13.o000oooO
            boolean r1 = r14.isFinishing
            r3 = 0
            if (r1 == 0) goto L_0x0060
        L_0x005d:
            r0 = r3
            goto L_0x00fa
        L_0x0060:
            int r1 = r13.o0000OO
            r6 = 10
            if (r1 == 0) goto L_0x00ee
            boolean r14 = r14.isOpening
            boolean r1 = r13.o000OO0o
            if (r14 != 0) goto L_0x007e
            boolean r14 = r13.o000Oooo
            if (r14 == 0) goto L_0x00a7
            if (r1 == 0) goto L_0x00a7
            boolean r14 = r13.o000o000
            if (r14 == 0) goto L_0x00a7
            boolean r14 = r13.o000O0oO
            boolean r14 = r13.OooO0oO(r14)
            if (r14 == 0) goto L_0x00a7
        L_0x007e:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r14 = r13.o000oooO
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r7 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.Loading
            if (r14 == r7) goto L_0x0096
            boolean r14 = r13.o000Oooo
            if (r14 == 0) goto L_0x009d
            if (r1 == 0) goto L_0x009d
            boolean r14 = r13.o000o000
            if (r14 == 0) goto L_0x009d
            boolean r14 = r13.o000O0oO
            boolean r14 = r13.OooO0oO(r14)
            if (r14 == 0) goto L_0x009d
        L_0x0096:
            int r14 = r13.o0000OO
            int r1 = r13.o000o0o
            int r1 = -r1
            if (r14 < r1) goto L_0x00a7
        L_0x009d:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r14 = r13.o000oooO
            if (r14 != r4) goto L_0x00ee
            int r14 = r13.o0000OO
            int r1 = r13.o000o0Oo
            if (r14 <= r1) goto L_0x00ee
        L_0x00a7:
            int r14 = r13.o0000OO
            float r1 = r0.o0000OO
            r4 = r14
        L_0x00ac:
            int r7 = r14 * r4
            if (r7 <= 0) goto L_0x00ee
            double r7 = (double) r1
            r1 = 1065017672(0x3f7ae148, float:0.98)
            double r9 = (double) r1
            int r2 = r2 + r5
            int r1 = r2 * 10
            float r1 = (float) r1
            r11 = 1092616192(0x41200000, float:10.0)
            float r1 = r1 / r11
            double r11 = (double) r1
            double r9 = java.lang.Math.pow(r9, r11)
            double r9 = r9 * r7
            float r1 = (float) r9
            float r7 = (float) r6
            r8 = 1065353216(0x3f800000, float:1.0)
            float r7 = r7 * r8
            r9 = 1148846080(0x447a0000, float:1000.0)
            float r7 = r7 / r9
            float r7 = r7 * r1
            float r9 = java.lang.Math.abs(r7)
            int r8 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r8 >= 0) goto L_0x00ea
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r14 = r13.o000oooO
            boolean r1 = r14.isOpening
            if (r1 == 0) goto L_0x005d
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.Refreshing
            if (r14 != r1) goto L_0x00e1
            int r2 = r13.o000o0Oo
            if (r4 > r2) goto L_0x005d
        L_0x00e1:
            if (r14 == r1) goto L_0x00ee
            int r14 = r13.o000o0o
            int r14 = -r14
            if (r4 >= r14) goto L_0x00ee
            goto L_0x005d
        L_0x00ea:
            float r4 = (float) r4
            float r4 = r4 + r7
            int r4 = (int) r4
            goto L_0x00ac
        L_0x00ee:
            long r1 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
            r0.o0000OOO = r1
            android.os.Handler r14 = r13.o000ooo0
            long r1 = (long) r6
            r14.postDelayed(r0, r1)
        L_0x00fa:
            r13.o00O00 = r0
            return r5
        L_0x00fd:
            int r3 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            boolean r4 = r13.o000OOoO
            boolean r5 = r13.o000OOo0
            if (r3 >= 0) goto L_0x0121
            if (r5 == 0) goto L_0x010d
            boolean r3 = r13.o000O0oO
            if (r3 != 0) goto L_0x0137
            if (r4 != 0) goto L_0x0137
        L_0x010d:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r3 = r13.o000oooO
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r6 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.Loading
            if (r3 != r6) goto L_0x0115
            if (r1 >= 0) goto L_0x0137
        L_0x0115:
            boolean r1 = r13.o000Oo00
            if (r1 == 0) goto L_0x0121
            boolean r1 = r13.o000O0oO
            boolean r1 = r13.OooO0oO(r1)
            if (r1 != 0) goto L_0x0137
        L_0x0121:
            int r0 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x0153
            if (r5 == 0) goto L_0x012b
            boolean r0 = r13.o000O0o0
            if (r0 != 0) goto L_0x0137
        L_0x012b:
            if (r4 != 0) goto L_0x0137
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r0 = r13.o000oooO
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.Refreshing
            if (r0 != r1) goto L_0x0153
            int r0 = r13.o0000OO
            if (r0 > 0) goto L_0x0153
        L_0x0137:
            r13.o00O000 = r2
            float r14 = -r14
            int r7 = (int) r14
            r10 = -2147483647(0xffffffff80000001, float:-1.4E-45)
            r11 = 2147483647(0x7fffffff, float:NaN)
            android.widget.Scroller r3 = r13.o000O0
            r4 = 0
            r5 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r3.fling(r4, r5, r6, r7, r8, r9, r10, r11)
            android.widget.Scroller r14 = r13.o000O0
            r14.computeScrollOffset()
            r13.invalidate()
        L_0x0153:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout.OooOOO(float):boolean");
    }

    /* JADX WARNING: type inference failed for: r1v4, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOO0(oOOO0O0O.oO0OO0oo.C7771BsUTWEAMAI r4) {
        /*
            r3 = this;
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r0 = r3.o000oo
            if (r0 == 0) goto L_0x000d
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r0 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r0
            android.view.View r0 = r0.getView()
            super.removeView(r0)
        L_0x000d:
            r3.o000oo = r4
            r4 = 0
            r3.o00O0000 = r4
            oOOO0O0O.oO0OOooO.HISPj7KHQ7 r0 = oOOO0O0O.oO0OOooO.C7891HISPj7KHQ7.eyd3OXAZgV
            r3.o000o0o0 = r0
            oOOO0O0O.oO0Oo0oo.cWbN6pumKk r0 = new oOOO0O0O.oO0Oo0oo.cWbN6pumKk
            r1 = -1
            r2 = -2
            r0.<init>(r1, r2)
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r1 = r3.o000oo
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r1 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r1
            android.view.View r1 = r1.getView()
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            boolean r2 = r1 instanceof oOOO0O0O.oO0Oo0oo.C7938cWbN6pumKk
            if (r2 == 0) goto L_0x0030
            r0 = r1
            oOOO0O0O.oO0Oo0oo.cWbN6pumKk r0 = (oOOO0O0O.oO0Oo0oo.C7938cWbN6pumKk) r0
        L_0x0030:
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r1 = r3.o000oo
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r1 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r1
            oOOO0O0O.oO0OOooO.Wja3o2vx62 r1 = r1.getSpinnerStyle()
            boolean r1 = r1.Wja3o2vx62
            if (r1 == 0) goto L_0x004c
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r4 = r3.o000oo
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r4 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r4
            android.view.View r4 = r4.getView()
            int r1 = r3.getChildCount()
            super.addView(r4, r1, r0)
            goto L_0x0057
        L_0x004c:
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r1 = r3.o000oo
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r1 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r1
            android.view.View r1 = r1.getView()
            super.addView(r1, r4, r0)
        L_0x0057:
            int[] r4 = r3.o000O0O0
            if (r4 == 0) goto L_0x0062
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r0 = r3.o000oo
            if (r0 == 0) goto L_0x0062
            r0.setPrimaryColors(r4)
        L_0x0062:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout.OooOOO0(oOOO0O0O.oO0OO0oo.BsUTWEAMAI):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0038, code lost:
        if (r2.o0000OoO.HISPj7KHQ7(r2.o0000OO0) != false) goto L_0x003a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003c, code lost:
        if (r6.o00O000 == false) goto L_0x00b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003e, code lost:
        if (r1 <= 0) goto L_0x0046;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0040, code lost:
        r1 = -r0.getCurrVelocity();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0046, code lost:
        r1 = r0.getCurrVelocity();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004c, code lost:
        if (r6.o00O00O != null) goto L_0x00b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0051, code lost:
        if (r1 <= 0.0f) goto L_0x0067;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0053, code lost:
        r4 = r6.o000oooO;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0057, code lost:
        if (r4 == com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.Refreshing) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x005b, code lost:
        if (r4 != com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.TwoLevel) goto L_0x0067;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x005d, code lost:
        r6.o00O00 = new oOOO0O0O.oO0Oo0oo.C7933BsUTWEAMAI(r6, r1, r6.o000o0Oo);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0069, code lost:
        if (r1 >= 0.0f) goto L_0x00a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x006f, code lost:
        if (r6.o000oooO == com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.Loading) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0073, code lost:
        if (r6.o000OO0o == false) goto L_0x0085;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0077, code lost:
        if (r6.o000Oooo == false) goto L_0x0085;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x007b, code lost:
        if (r6.o000o000 == false) goto L_0x0085;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0083, code lost:
        if (OooO0oO(r6.o000O0oO) != false) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0087, code lost:
        if (r6.o000Oo00 == false) goto L_0x00a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x008b, code lost:
        if (r6.o000Oooo != false) goto L_0x00a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0093, code lost:
        if (OooO0oO(r6.o000O0oO) == false) goto L_0x00a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0099, code lost:
        if (r6.o000oooO == com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.Refreshing) goto L_0x00a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x009b, code lost:
        r6.o00O00 = new oOOO0O0O.oO0Oo0oo.C7933BsUTWEAMAI(r6, r1, -r6.o000o0o);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00a8, code lost:
        if (r6.o0000OO != 0) goto L_0x00b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00ac, code lost:
        if (r6.o000OOo0 == false) goto L_0x00b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00ae, code lost:
        r6.o00O00 = new oOOO0O0O.oO0Oo0oo.C7933BsUTWEAMAI(r6, r1, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00b6, code lost:
        r0.forceFinished(true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0024, code lost:
        if (r4.o0000OoO.Wja3o2vx62(r4.o0000OO0) == false) goto L_0x0026;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void computeScroll() {
        /*
            r6 = this;
            android.widget.Scroller r0 = r6.o000O0
            r0.getCurrY()
            boolean r1 = r0.computeScrollOffset()
            if (r1 == 0) goto L_0x00bf
            int r1 = r0.getFinalY()
            boolean r2 = r6.o000OOoO
            r3 = 1
            if (r1 >= 0) goto L_0x0026
            boolean r4 = r6.o000O0o0
            if (r4 != 0) goto L_0x001a
            if (r2 == 0) goto L_0x0026
        L_0x001a:
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r4 = r6.o000ooO
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r5 = r4.o0000OoO
            android.view.View r4 = r4.o0000OO0
            boolean r4 = r5.Wja3o2vx62(r4)
            if (r4 != 0) goto L_0x003a
        L_0x0026:
            if (r1 <= 0) goto L_0x00ba
            boolean r4 = r6.o000O0oO
            if (r4 != 0) goto L_0x002e
            if (r2 == 0) goto L_0x00ba
        L_0x002e:
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r2 = r6.o000ooO
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r4 = r2.o0000OoO
            android.view.View r2 = r2.o0000OO0
            boolean r2 = r4.HISPj7KHQ7(r2)
            if (r2 == 0) goto L_0x00ba
        L_0x003a:
            boolean r2 = r6.o00O000
            if (r2 == 0) goto L_0x00b6
            if (r1 <= 0) goto L_0x0046
            float r1 = r0.getCurrVelocity()
            float r1 = -r1
            goto L_0x004a
        L_0x0046:
            float r1 = r0.getCurrVelocity()
        L_0x004a:
            android.animation.ValueAnimator r2 = r6.o00O00O
            if (r2 != 0) goto L_0x00b6
            r2 = 0
            int r4 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x0067
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r4 = r6.o000oooO
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r5 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.Refreshing
            if (r4 == r5) goto L_0x005d
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r5 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.TwoLevel
            if (r4 != r5) goto L_0x0067
        L_0x005d:
            oOOO0O0O.oO0Oo0oo.BsUTWEAMAI r2 = new oOOO0O0O.oO0Oo0oo.BsUTWEAMAI
            int r4 = r6.o000o0Oo
            r2.<init>(r6, r1, r4)
            r6.o00O00 = r2
            goto L_0x00b6
        L_0x0067:
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 >= 0) goto L_0x00a6
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r2 = r6.o000oooO
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r4 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.Loading
            if (r2 == r4) goto L_0x009b
            boolean r2 = r6.o000OO0o
            if (r2 == 0) goto L_0x0085
            boolean r2 = r6.o000Oooo
            if (r2 == 0) goto L_0x0085
            boolean r2 = r6.o000o000
            if (r2 == 0) goto L_0x0085
            boolean r2 = r6.o000O0oO
            boolean r2 = r6.OooO0oO(r2)
            if (r2 != 0) goto L_0x009b
        L_0x0085:
            boolean r2 = r6.o000Oo00
            if (r2 == 0) goto L_0x00a6
            boolean r2 = r6.o000Oooo
            if (r2 != 0) goto L_0x00a6
            boolean r2 = r6.o000O0oO
            boolean r2 = r6.OooO0oO(r2)
            if (r2 == 0) goto L_0x00a6
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r2 = r6.o000oooO
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r4 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.Refreshing
            if (r2 == r4) goto L_0x00a6
        L_0x009b:
            oOOO0O0O.oO0Oo0oo.BsUTWEAMAI r2 = new oOOO0O0O.oO0Oo0oo.BsUTWEAMAI
            int r4 = r6.o000o0o
            int r4 = -r4
            r2.<init>(r6, r1, r4)
            r6.o00O00 = r2
            goto L_0x00b6
        L_0x00a6:
            int r2 = r6.o0000OO
            if (r2 != 0) goto L_0x00b6
            boolean r2 = r6.o000OOo0
            if (r2 == 0) goto L_0x00b6
            oOOO0O0O.oO0Oo0oo.BsUTWEAMAI r2 = new oOOO0O0O.oO0Oo0oo.BsUTWEAMAI
            r4 = 0
            r2.<init>(r6, r1, r4)
            r6.o00O00 = r2
        L_0x00b6:
            r0.forceFinished(r3)
            goto L_0x00bf
        L_0x00ba:
            r6.o00O000 = r3
            r6.invalidate()
        L_0x00bf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout.computeScroll():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:103:0x015b, code lost:
        if (r2.o0000OoO.Wja3o2vx62(r2.o0000OO0) != false) goto L_0x015d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0185, code lost:
        if (r2.o0000OoO.HISPj7KHQ7(r2.o0000OO0) != false) goto L_0x0187;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x00e9, code lost:
        if (r6 != 3) goto L_0x02ec;
     */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0191  */
    /* JADX WARNING: Removed duplicated region for block: B:174:0x0272 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:184:0x0286  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r25) {
        /*
            r24 = this;
            r0 = r24
            r1 = r25
            int r6 = r25.getActionMasked()
            r11 = 1
            r2 = 6
            if (r6 != r2) goto L_0x000e
            r3 = r11
            goto L_0x000f
        L_0x000e:
            r3 = 0
        L_0x000f:
            if (r3 == 0) goto L_0x0016
            int r4 = r25.getActionIndex()
            goto L_0x0017
        L_0x0016:
            r4 = -1
        L_0x0017:
            int r5 = r25.getPointerCount()
            r7 = 0
            r9 = r7
            r12 = r9
            r8 = 0
        L_0x001f:
            if (r8 >= r5) goto L_0x0031
            if (r4 != r8) goto L_0x0024
            goto L_0x002e
        L_0x0024:
            float r13 = r1.getX(r8)
            float r9 = r9 + r13
            float r13 = r1.getY(r8)
            float r12 = r12 + r13
        L_0x002e:
            int r8 = r8 + 1
            goto L_0x001f
        L_0x0031:
            if (r3 == 0) goto L_0x0035
            int r5 = r5 + -1
        L_0x0035:
            float r3 = (float) r5
            float r9 = r9 / r3
            float r8 = r12 / r3
            if (r6 == r2) goto L_0x003e
            r2 = 5
            if (r6 != r2) goto L_0x004b
        L_0x003e:
            boolean r2 = r0.o0000ooO
            if (r2 == 0) goto L_0x004b
            float r2 = r0.o0000o0O
            float r3 = r0.o0000o
            float r3 = r8 - r3
            float r3 = r3 + r2
            r0.o0000o0O = r3
        L_0x004b:
            r0.o0000o0o = r9
            r0.o0000o = r8
            boolean r2 = r0.oooo00o
            r3 = 2
            if (r2 == 0) goto L_0x00ab
            int r2 = r0.o000o00o
            boolean r1 = super.dispatchTouchEvent(r25)
            if (r6 != r3) goto L_0x00aa
            int r3 = r0.o000o00o
            if (r2 != r3) goto L_0x00aa
            float r2 = r0.o0000o0o
            int r2 = (int) r2
            int r3 = r24.getWidth()
            float r4 = r0.o0000o0o
            if (r3 != 0) goto L_0x006c
            goto L_0x006d
        L_0x006c:
            r11 = r3
        L_0x006d:
            float r5 = (float) r11
            float r4 = r4 / r5
            boolean r5 = r0.o000O0o0
            boolean r5 = r0.OooO0oO(r5)
            if (r5 == 0) goto L_0x008b
            int r5 = r0.o0000OO
            if (r5 <= 0) goto L_0x008b
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r5 = r0.o000oo
            if (r5 == 0) goto L_0x008b
            boolean r5 = r5.DxDJysLV5r()
            if (r5 == 0) goto L_0x008b
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r5 = r0.o000oo
            r5.eyd3OXAZgV(r4, r2, r3)
            goto L_0x00aa
        L_0x008b:
            boolean r5 = r0.o000O0oO
            boolean r5 = r0.OooO0oO(r5)
            if (r5 == 0) goto L_0x00aa
            int r5 = r0.o0000OO
            if (r5 >= 0) goto L_0x00aa
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r5 = r0.o000ooO0
            if (r5 == 0) goto L_0x00aa
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r5 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r5
            boolean r5 = r5.DxDJysLV5r()
            if (r5 == 0) goto L_0x00aa
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r5 = r0.o000ooO0
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r5 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r5
            r5.eyd3OXAZgV(r4, r2, r3)
        L_0x00aa:
            return r1
        L_0x00ab:
            boolean r2 = r24.isEnabled()
            if (r2 == 0) goto L_0x0384
            boolean r2 = r0.o000O0o0
            boolean r4 = r0.o000OOoO
            if (r2 != 0) goto L_0x00bd
            boolean r2 = r0.o000O0oO
            if (r2 != 0) goto L_0x00bd
            if (r4 == 0) goto L_0x0384
        L_0x00bd:
            boolean r2 = r0.OooO0o(r6)
            if (r2 != 0) goto L_0x00d2
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r2 = r0.o000oooO
            boolean r5 = r2.isFinishing
            if (r5 != 0) goto L_0x00d2
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r5 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.Loading
            if (r2 != r5) goto L_0x00d5
            boolean r12 = r0.o000OooO
            if (r12 != 0) goto L_0x00d2
            goto L_0x00d5
        L_0x00d2:
            r1 = 0
            goto L_0x0383
        L_0x00d5:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r12 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.Refreshing
            if (r2 != r12) goto L_0x00de
            boolean r2 = r0.o000Ooo0
            if (r2 == 0) goto L_0x00de
            goto L_0x00d2
        L_0x00de:
            android.view.VelocityTracker r2 = r0.o000O0Oo
            r13 = 104(0x68, float:1.46E-43)
            if (r6 == 0) goto L_0x02f1
            if (r6 == r11) goto L_0x02a9
            r14 = 3
            if (r6 == r3) goto L_0x00ed
            if (r6 == r14) goto L_0x02be
            goto L_0x02ec
        L_0x00ed:
            float r3 = r0.o0000o0
            float r9 = r9 - r3
            float r3 = r0.o0000o0O
            float r3 = r8 - r3
            r2.addMovement(r1)
            boolean r2 = r0.o0000ooO
            oOOO0O0O.o0ooOO.R7N8DF4OVS r6 = r0.o000ooo
            int r15 = r0.o0000OO0
            if (r2 != 0) goto L_0x01bf
            boolean r2 = r0.o000O000
            if (r2 != 0) goto L_0x01bf
            char r2 = r0.o0000oo0
            if (r2 == r13) goto L_0x01bf
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r12 = r0.o000ooO
            if (r12 == 0) goto L_0x01bf
            r12 = 118(0x76, float:1.65E-43)
            if (r2 == r12) goto L_0x0141
            float r2 = java.lang.Math.abs(r3)
            float r10 = (float) r15
            int r2 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r2 < 0) goto L_0x0125
            float r2 = java.lang.Math.abs(r9)
            float r16 = java.lang.Math.abs(r3)
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 >= 0) goto L_0x0125
            goto L_0x0141
        L_0x0125:
            float r2 = java.lang.Math.abs(r9)
            int r2 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r2 < 0) goto L_0x01bf
            float r2 = java.lang.Math.abs(r9)
            float r5 = java.lang.Math.abs(r3)
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 <= 0) goto L_0x01bf
            char r2 = r0.o0000oo0
            if (r2 == r12) goto L_0x01bf
            r0.o0000oo0 = r13
            goto L_0x01bf
        L_0x0141:
            r0.o0000oo0 = r12
            int r2 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r2 <= 0) goto L_0x0165
            int r2 = r0.o0000OO
            if (r2 < 0) goto L_0x015d
            if (r4 != 0) goto L_0x0151
            boolean r2 = r0.o000O0o0
            if (r2 == 0) goto L_0x0165
        L_0x0151:
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r2 = r0.o000ooO
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r10 = r2.o0000OoO
            android.view.View r2 = r2.o0000OO0
            boolean r2 = r10.Wja3o2vx62(r2)
            if (r2 == 0) goto L_0x0165
        L_0x015d:
            r0.o0000ooO = r11
            float r2 = (float) r15
            float r2 = r8 - r2
            r0.o0000o0O = r2
            goto L_0x018d
        L_0x0165:
            int r2 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r2 >= 0) goto L_0x018d
            int r2 = r0.o0000OO
            if (r2 > 0) goto L_0x0187
            if (r4 != 0) goto L_0x0173
            boolean r2 = r0.o000O0oO
            if (r2 == 0) goto L_0x018d
        L_0x0173:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r2 = r0.o000oooO
            if (r2 != r5) goto L_0x017b
            boolean r2 = r0.o00oOoo
            if (r2 != 0) goto L_0x0187
        L_0x017b:
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r2 = r0.o000ooO
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r5 = r2.o0000OoO
            android.view.View r2 = r2.o0000OO0
            boolean r2 = r5.HISPj7KHQ7(r2)
            if (r2 == 0) goto L_0x018d
        L_0x0187:
            r0.o0000ooO = r11
            float r2 = (float) r15
            float r2 = r2 + r8
            r0.o0000o0O = r2
        L_0x018d:
            boolean r2 = r0.o0000ooO
            if (r2 == 0) goto L_0x01bf
            float r2 = r0.o0000o0O
            float r3 = r8 - r2
            boolean r2 = r0.o000
            if (r2 == 0) goto L_0x019f
            r1.setAction(r14)
            super.dispatchTouchEvent(r25)
        L_0x019f:
            int r2 = r0.o0000OO
            if (r2 > 0) goto L_0x01ad
            if (r2 != 0) goto L_0x01aa
            int r2 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r2 <= 0) goto L_0x01aa
            goto L_0x01ad
        L_0x01aa:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r2 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.PullUpToLoad
            goto L_0x01af
        L_0x01ad:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r2 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.PullDownToRefresh
        L_0x01af:
            r6.OooOOo0(r2)
            android.view.ViewParent r2 = r24.getParent()
            boolean r5 = r2 instanceof android.view.ViewGroup
            if (r5 == 0) goto L_0x01bf
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r2.requestDisallowInterceptTouchEvent(r11)
        L_0x01bf:
            boolean r2 = r0.o0000ooO
            if (r2 == 0) goto L_0x0298
            int r2 = (int) r3
            int r5 = r0.o0000OOo
            int r2 = r2 + r5
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r5 = r0.o000oooo
            boolean r10 = r5.isHeader
            if (r10 == 0) goto L_0x01d3
            if (r2 < 0) goto L_0x01dd
            int r10 = r0.o0000OOO
            if (r10 < 0) goto L_0x01dd
        L_0x01d3:
            boolean r5 = r5.isFooter
            if (r5 == 0) goto L_0x0293
            if (r2 > 0) goto L_0x01dd
            int r5 = r0.o0000OOO
            if (r5 <= 0) goto L_0x0293
        L_0x01dd:
            r0.o0000OOO = r2
            long r12 = r25.getEventTime()
            android.view.MotionEvent r1 = r0.o00O000o
            if (r1 != 0) goto L_0x0200
            float r1 = r0.o0000o0
            float r21 = r1 + r9
            float r1 = r0.o0000o0O
            r23 = 0
            r20 = 0
            r16 = r12
            r18 = r12
            r22 = r1
            android.view.MotionEvent r1 = android.view.MotionEvent.obtain(r16, r18, r20, r21, r22, r23)
            r0.o00O000o = r1
            super.dispatchTouchEvent(r1)
        L_0x0200:
            float r1 = r0.o0000o0
            float r21 = r1 + r9
            float r1 = r0.o0000o0O
            float r5 = (float) r2
            float r22 = r1 + r5
            r23 = 0
            r20 = 2
            r16 = r12
            r18 = r12
            android.view.MotionEvent r1 = android.view.MotionEvent.obtain(r16, r18, r20, r21, r22, r23)
            super.dispatchTouchEvent(r1)
            boolean r5 = r0.o00oOoo
            if (r5 == 0) goto L_0x0228
            float r5 = (float) r15
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L_0x0228
            int r3 = r0.o0000OO
            if (r3 >= 0) goto L_0x0228
            r3 = 0
            r0.o00oOoo = r3
        L_0x0228:
            if (r2 <= 0) goto L_0x024a
            if (r4 != 0) goto L_0x0230
            boolean r3 = r0.o000O0o0
            if (r3 == 0) goto L_0x024a
        L_0x0230:
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r3 = r0.o000ooO
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r5 = r3.o0000OoO
            android.view.View r3 = r3.o0000OO0
            boolean r3 = r5.Wja3o2vx62(r3)
            if (r3 == 0) goto L_0x024a
            r0.o0000o = r8
            r0.o0000o0O = r8
            r2 = 0
            r0.o0000OOo = r2
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r2 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.PullDownToRefresh
            r6.OooOOo0(r2)
        L_0x0248:
            r10 = 0
            goto L_0x026c
        L_0x024a:
            if (r2 >= 0) goto L_0x026b
            if (r4 != 0) goto L_0x0252
            boolean r3 = r0.o000O0oO
            if (r3 == 0) goto L_0x026b
        L_0x0252:
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r3 = r0.o000ooO
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r4 = r3.o0000OoO
            android.view.View r3 = r3.o0000OO0
            boolean r3 = r4.HISPj7KHQ7(r3)
            if (r3 == 0) goto L_0x026b
            r0.o0000o = r8
            r0.o0000o0O = r8
            r2 = 0
            r0.o0000OOo = r2
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r2 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.PullUpToLoad
            r6.OooOOo0(r2)
            goto L_0x0248
        L_0x026b:
            r10 = r2
        L_0x026c:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r2 = r0.o000oooo
            boolean r3 = r2.isHeader
            if (r3 == 0) goto L_0x0274
            if (r10 < 0) goto L_0x027a
        L_0x0274:
            boolean r2 = r2.isFooter
            if (r2 == 0) goto L_0x0282
            if (r10 <= 0) goto L_0x0282
        L_0x027a:
            int r1 = r0.o0000OO
            if (r1 == 0) goto L_0x0281
            r0.OooO(r7)
        L_0x0281:
            return r11
        L_0x0282:
            android.view.MotionEvent r2 = r0.o00O000o
            if (r2 == 0) goto L_0x028f
            r2 = 0
            r0.o00O000o = r2
            r1.setAction(r14)
            super.dispatchTouchEvent(r1)
        L_0x028f:
            r1.recycle()
            r2 = r10
        L_0x0293:
            float r1 = (float) r2
            r0.OooO(r1)
            return r11
        L_0x0298:
            boolean r2 = r0.o00oOoo
            if (r2 == 0) goto L_0x02ec
            float r2 = (float) r15
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x02ec
            int r2 = r0.o0000OO
            if (r2 >= 0) goto L_0x02ec
            r2 = 0
            r0.o00oOoo = r2
            goto L_0x02ec
        L_0x02a9:
            r2.addMovement(r1)
            int r3 = r0.o000O00
            float r3 = (float) r3
            r4 = 1000(0x3e8, float:1.401E-42)
            r2.computeCurrentVelocity(r4, r3)
            float r3 = r2.getYVelocity()
            int r3 = (int) r3
            r0.o000O00O = r3
            r0.OooOOO(r7)
        L_0x02be:
            r2.clear()
            r2 = 110(0x6e, float:1.54E-43)
            r0.o0000oo0 = r2
            android.view.MotionEvent r2 = r0.o00O000o
            if (r2 == 0) goto L_0x02e1
            r2.recycle()
            r2 = 0
            r0.o00O000o = r2
            long r4 = r25.getEventTime()
            float r7 = r0.o0000o0
            r9 = 0
            r2 = r4
            android.view.MotionEvent r2 = android.view.MotionEvent.obtain(r2, r4, r6, r7, r8, r9)
            super.dispatchTouchEvent(r2)
            r2.recycle()
        L_0x02e1:
            r24.OooOO0O()
            boolean r2 = r0.o0000ooO
            if (r2 == 0) goto L_0x02ec
            r3 = 0
            r0.o0000ooO = r3
            return r11
        L_0x02ec:
            boolean r1 = super.dispatchTouchEvent(r25)
            return r1
        L_0x02f1:
            r3 = 0
            r0.o000O00O = r3
            r2.addMovement(r1)
            android.widget.Scroller r2 = r0.o000O0
            r2.forceFinished(r11)
            r0.o0000o0 = r9
            r0.o0000o0O = r8
            r0.o0000OOO = r3
            int r2 = r0.o0000OO
            r0.o0000OOo = r2
            r0.o0000ooO = r3
            r0.o000O000 = r3
            boolean r2 = super.dispatchTouchEvent(r25)
            r0.o000 = r2
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r2 = r0.o000oooO
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r3 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.TwoLevel
            if (r2 != r3) goto L_0x0342
            int r2 = r24.getMeasuredHeight()
            float r3 = r0.o0000oOO
            r4 = 1065353216(0x3f800000, float:1.0)
            int r5 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r5 > 0) goto L_0x0331
            float r5 = r0.o0000o0O
            float r6 = (float) r2
            float r7 = r4 - r3
            float r7 = r7 * r6
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 >= 0) goto L_0x0331
            r0.o0000oo0 = r13
            boolean r1 = r0.o000
            return r1
        L_0x0331:
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 <= 0) goto L_0x0342
            float r4 = r0.o0000o0O
            float r2 = (float) r2
            float r2 = r2 - r3
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 >= 0) goto L_0x0342
            r0.o0000oo0 = r13
            boolean r1 = r0.o000
            return r1
        L_0x0342:
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r2 = r0.o000ooO
            if (r2 == 0) goto L_0x0382
            android.graphics.PointF r3 = new android.graphics.PointF
            float r4 = r25.getX()
            float r1 = r25.getY()
            r3.<init>(r4, r1)
            android.view.View r1 = r2.o0000OO0
            int r1 = r1.getLeft()
            int r1 = -r1
            float r1 = (float) r1
            android.view.View r4 = r2.o0000OO0
            int r4 = r4.getTop()
            int r4 = -r4
            float r4 = (float) r4
            r3.offset(r1, r4)
            android.view.View r1 = r2.o0000OOO
            android.view.View r4 = r2.o0000OO0
            if (r1 == r4) goto L_0x0372
            android.view.View r1 = oOOO0O0O.ooOOOOoo.C9951HISPj7KHQ7.HISPj7KHQ7(r4, r3, r1)
            r2.o0000OOO = r1
        L_0x0372:
            android.view.View r1 = r2.o0000OOO
            android.view.View r4 = r2.o0000OO0
            if (r1 != r4) goto L_0x037e
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r1 = r2.o0000OoO
            r2 = 0
            r1.o0000OO = r2
            goto L_0x0382
        L_0x037e:
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r1 = r2.o0000OoO
            r1.o0000OO = r3
        L_0x0382:
            return r11
        L_0x0383:
            return r1
        L_0x0384:
            boolean r1 = super.dispatchTouchEvent(r25)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final boolean drawChild(Canvas canvas, View view, long j) {
        Paint paint;
        Paint paint2;
        Canvas canvas2 = canvas;
        View view2 = view;
        C9951HISPj7KHQ7 hISPj7KHQ7 = this.o000ooO;
        View view3 = hISPj7KHQ7 != null ? hISPj7KHQ7.o0000OO0 : null;
        C7771BsUTWEAMAI bsUTWEAMAI = this.o000oo;
        C7892Wja3o2vx62 wja3o2vx62 = C7892Wja3o2vx62.BsUTWEAMAI;
        C7892Wja3o2vx62 wja3o2vx622 = C7892Wja3o2vx62.DxDJysLV5r;
        boolean z = this.o000OOO;
        if (bsUTWEAMAI != null && ((C7877Wja3o2vx62) bsUTWEAMAI).getView() == view2) {
            if (!OooO0oO(this.o000O0o0) || (!z && isInEditMode())) {
                return true;
            }
            if (view3 != null) {
                int max = Math.max(view3.getPaddingTop() + view3.getTop() + this.o0000OO, view.getTop());
                int i = this.o00O0000;
                if (!(i == 0 || (paint2 = this.o000ooOO) == null)) {
                    paint2.setColor(i);
                    if (((C7877Wja3o2vx62) this.o000oo).getSpinnerStyle().eyd3OXAZgV) {
                        max = view.getBottom();
                    } else if (((C7877Wja3o2vx62) this.o000oo).getSpinnerStyle() == wja3o2vx622) {
                        max = view.getBottom() + this.o0000OO;
                    }
                    int i2 = max;
                    canvas.drawRect(0.0f, (float) view.getTop(), (float) getWidth(), (float) i2, this.o000ooOO);
                    max = i2;
                }
                if ((this.o000O0oo && ((C7877Wja3o2vx62) this.o000oo).getSpinnerStyle() == wja3o2vx62) || ((C7877Wja3o2vx62) this.o000oo).getSpinnerStyle().eyd3OXAZgV) {
                    canvas.save();
                    canvas2.clipRect(view.getLeft(), view.getTop(), view.getRight(), max);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
            }
        }
        C7772DxDJysLV5r dxDJysLV5r = this.o000ooO0;
        if (dxDJysLV5r != null && ((C7877Wja3o2vx62) dxDJysLV5r).getView() == view2) {
            if (!OooO0oO(this.o000O0oO) || (!z && isInEditMode())) {
                return true;
            }
            if (view3 != null) {
                int min = Math.min((view3.getBottom() - view3.getPaddingBottom()) + this.o0000OO, view.getBottom());
                int i3 = this.o0O0ooO;
                if (!(i3 == 0 || (paint = this.o000ooOO) == null)) {
                    paint.setColor(i3);
                    if (((C7877Wja3o2vx62) this.o000ooO0).getSpinnerStyle().eyd3OXAZgV) {
                        min = view.getTop();
                    } else if (((C7877Wja3o2vx62) this.o000ooO0).getSpinnerStyle() == wja3o2vx622) {
                        min = view.getTop() + this.o0000OO;
                    }
                    int i4 = min;
                    canvas.drawRect(0.0f, (float) i4, (float) getWidth(), (float) view.getBottom(), this.o000ooOO);
                    min = i4;
                }
                if ((this.o000O && ((C7877Wja3o2vx62) this.o000ooO0).getSpinnerStyle() == wja3o2vx62) || ((C7877Wja3o2vx62) this.o000ooO0).getSpinnerStyle().eyd3OXAZgV) {
                    canvas.save();
                    canvas2.clipRect(view.getLeft(), min, view.getRight(), view.getBottom());
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild2;
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0Oo0oo.cWbN6pumKk, android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams] */
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(context, attributeSet);
        marginLayoutParams.HISPj7KHQ7 = 0;
        marginLayoutParams.Wja3o2vx62 = null;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7101BsUTWEAMAI.OooO00o);
        marginLayoutParams.HISPj7KHQ7 = obtainStyledAttributes.getColor(0, 0);
        if (obtainStyledAttributes.hasValue(1)) {
            marginLayoutParams.Wja3o2vx62 = C7892Wja3o2vx62.SJowARcXwM[obtainStyledAttributes.getInt(1, 0)];
        }
        obtainStyledAttributes.recycle();
        return marginLayoutParams;
    }

    @NonNull
    public ViewGroup getLayout() {
        return this;
    }

    public int getNestedScrollAxes() {
        return this.o000o0OO.HISPj7KHQ7();
    }

    @Nullable
    public C7772DxDJysLV5r getRefreshFooter() {
        C7772DxDJysLV5r dxDJysLV5r = this.o000ooO0;
        if (dxDJysLV5r instanceof C7772DxDJysLV5r) {
            return dxDJysLV5r;
        }
        return null;
    }

    @Nullable
    public C7771BsUTWEAMAI getRefreshHeader() {
        C7771BsUTWEAMAI bsUTWEAMAI = this.o000oo;
        if (bsUTWEAMAI instanceof C7771BsUTWEAMAI) {
            return bsUTWEAMAI;
        }
        return null;
    }

    @NonNull
    public RefreshState getState() {
        return this.o000oooO;
    }

    public final boolean isNestedScrollingEnabled() {
        return this.o000OoOo && (this.o000OOoO || this.o000O0o0 || this.o000O0oO);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v0, resolved type: android.view.ViewGroup} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: android.view.ViewGroup} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v0, resolved type: android.view.ViewGroup} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: android.view.ViewGroup} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v2, resolved type: android.view.ViewGroup} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v39, resolved type: android.view.ViewGroup} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v4, resolved type: android.view.ViewGroup} */
    /* JADX WARNING: type inference failed for: r8v7, types: [oOOO0O0O.oO000OOo.HISPj7KHQ7, oOOO0O0O.oO0OOo0o.Wja3o2vx62, android.widget.RelativeLayout, android.view.View, oOOO0O0O.oO0OO0oo.DxDJysLV5r] */
    /* JADX WARNING: type inference failed for: r8v12, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: type inference failed for: r0v50, types: [oOOO0O0O.oO0OOo0o.Wja3o2vx62, android.widget.RelativeLayout, android.view.View, oOOO0O0O.oO0OO0oo.BsUTWEAMAI, oOOO0O0O.oO0OoOoO.eyd3OXAZgV] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onAttachedToWindow() {
        /*
            r17 = this;
            r1 = r17
            super.onAttachedToWindow()
            boolean r0 = r17.isInEditMode()
            if (r0 != 0) goto L_0x03a3
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r0 = r1.o000oo
            r2 = 0
            r3 = -1
            r4 = 1
            r5 = 2
            r6 = 1101004800(0x41a00000, float:20.0)
            r7 = 0
            if (r0 != 0) goto L_0x00ba
            oOOO0O0O.oO0OoOoO.eyd3OXAZgV r0 = new oOOO0O0O.oO0OoOoO.eyd3OXAZgV
            android.content.Context r8 = r17.getContext()
            r0.<init>(r8, r7, r2)
            r0.o0000o0O = r2
            r0.o0000oOo = r3
            r0.o0000oo0 = r2
            r0.o000O0o = r2
            r9 = 0
            r0.o000Ooo = r9
            r0.o000O0O = r9
            r0.o000Oo0 = r9
            android.graphics.RectF r10 = new android.graphics.RectF
            r10.<init>(r9, r9, r9, r9)
            r0.o000O00O = r10
            oOOO0O0O.oO0OOooO.Wja3o2vx62 r10 = oOOO0O0O.oO0OOooO.C7892Wja3o2vx62.BsUTWEAMAI
            r0.o0000OO = r10
            android.graphics.Path r10 = new android.graphics.Path
            r10.<init>()
            r0.o0000o0o = r10
            android.graphics.Paint r10 = new android.graphics.Paint
            r10.<init>()
            r0.o0000o = r10
            r10.setAntiAlias(r4)
            r11 = 1088421888(0x40e00000, float:7.0)
            int r12 = oOOO0O0O.oO000Oo.HISPj7KHQ7.eyd3OXAZgV(r11)
            float r12 = (float) r12
            r0.o000O000 = r12
            int r12 = oOOO0O0O.oO000Oo.HISPj7KHQ7.eyd3OXAZgV(r6)
            float r12 = (float) r12
            r0.o000Ooo = r12
            int r11 = oOOO0O0O.oO000Oo.HISPj7KHQ7.eyd3OXAZgV(r11)
            float r11 = (float) r11
            r0.o000O0O = r11
            r11 = 1077936128(0x40400000, float:3.0)
            int r11 = oOOO0O0O.oO000Oo.HISPj7KHQ7.eyd3OXAZgV(r11)
            float r11 = (float) r11
            r10.setStrokeWidth(r11)
            r10 = 1120403456(0x42c80000, float:100.0)
            int r10 = oOOO0O0O.oO000Oo.HISPj7KHQ7.eyd3OXAZgV(r10)
            r0.setMinimumHeight(r10)
            boolean r10 = r0.isInEditMode()
            if (r10 == 0) goto L_0x0087
            r9 = 1000(0x3e8, float:1.401E-42)
            r0.o0000oO0 = r9
            r9 = 1065353216(0x3f800000, float:1.0)
            r0.o000Oo0 = r9
            r9 = 270(0x10e, float:3.78E-43)
            r0.o000O0o = r9
            goto L_0x0089
        L_0x0087:
            r0.o000Oo0 = r9
        L_0x0089:
            int[] r9 = oOOO0O0O.o0oooo0.C7101BsUTWEAMAI.Wja3o2vx62
            android.content.res.TypedArray r8 = r8.obtainStyledAttributes(r7, r9)
            boolean r9 = r8.getBoolean(r4, r2)
            r0.o0000o0O = r9
            int r9 = r8.getColor(r2, r3)
            r0.o0000OOo = r9
            r0.o0000OoO = r4
            r9 = -14540254(0xffffffffff222222, float:-2.1551216E38)
            int r9 = r8.getColor(r5, r9)
            r0.o0000Oo0 = r9
            r0.o0000Oo = r4
            boolean r9 = r8.hasValue(r2)
            r0.o0000OoO = r9
            boolean r9 = r8.hasValue(r5)
            r0.o0000Oo = r9
            r8.recycle()
            r1.OooOOO0(r0)
        L_0x00ba:
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r0 = r1.o000ooO0
            if (r0 != 0) goto L_0x01be
            boolean r0 = r1.o000O0oO
            oOOO0O0O.oO000OOo.HISPj7KHQ7 r8 = new oOOO0O0O.oO000OOo.HISPj7KHQ7
            android.content.Context r9 = r17.getContext()
            r8.<init>(r9, r7, r2)
            r10 = -1118482(0xffffffffffeeeeee, float:NaN)
            r8.o0000OoO = r10
            r10 = -1615546(0xffffffffffe75946, float:NaN)
            r8.o0000o0 = r10
            r10 = 0
            r8.o0000o0o = r10
            r8.o0000o = r2
            android.view.animation.AccelerateDecelerateInterpolator r10 = new android.view.animation.AccelerateDecelerateInterpolator
            r10.<init>()
            r8.o0000oO0 = r10
            r10 = 1114636288(0x42700000, float:60.0)
            int r10 = oOOO0O0O.oO000Oo.HISPj7KHQ7.eyd3OXAZgV(r10)
            r8.setMinimumHeight(r10)
            int[] r10 = oOOO0O0O.o0oooo0.C7101BsUTWEAMAI.HISPj7KHQ7
            android.content.res.TypedArray r9 = r9.obtainStyledAttributes(r7, r10)
            android.graphics.Paint r10 = new android.graphics.Paint
            r10.<init>()
            r8.o0000Oo = r10
            r10.setColor(r3)
            android.graphics.Paint$Style r11 = android.graphics.Paint.Style.FILL
            r10.setStyle(r11)
            r10.setAntiAlias(r4)
            oOOO0O0O.oO0OOooO.Wja3o2vx62 r10 = oOOO0O0O.oO0OOooO.C7892Wja3o2vx62.DxDJysLV5r
            r8.o0000OO = r10
            oOOO0O0O.oO0OOooO.Wja3o2vx62[] r10 = oOOO0O0O.oO0OOooO.C7892Wja3o2vx62.SJowARcXwM
            int r11 = r9.getInt(r4, r2)
            r10 = r10[r11]
            r8.o0000OO = r10
            boolean r10 = r9.hasValue(r5)
            if (r10 == 0) goto L_0x0126
            int r5 = r9.getColor(r5, r2)
            r8.o0000OoO = r5
            r8.o0000OOo = r4
            boolean r10 = r8.o0000o
            if (r10 != 0) goto L_0x0126
            android.graphics.Paint r10 = r8.o0000Oo
            r10.setColor(r5)
        L_0x0126:
            boolean r5 = r9.hasValue(r2)
            if (r5 == 0) goto L_0x013d
            int r5 = r9.getColor(r2, r2)
            r8.o0000o0 = r5
            r8.o0000Oo0 = r4
            boolean r10 = r8.o0000o
            if (r10 == 0) goto L_0x013d
            android.graphics.Paint r10 = r8.o0000Oo
            r10.setColor(r5)
        L_0x013d:
            r9.recycle()
            r5 = 1082130432(0x40800000, float:4.0)
            int r5 = oOOO0O0O.oO000Oo.HISPj7KHQ7.eyd3OXAZgV(r5)
            float r5 = (float) r5
            r8.o0000o0O = r5
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r5 = r1.o000ooO0
            if (r5 == 0) goto L_0x0156
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r5 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r5
            android.view.View r5 = r5.getView()
            super.removeView(r5)
        L_0x0156:
            r1.o000ooO0 = r8
            r1.o00oOoo = r2
            r1.o0O0ooO = r2
            r1.o000o000 = r2
            oOOO0O0O.oO0OOooO.HISPj7KHQ7 r5 = oOOO0O0O.oO0OOooO.C7891HISPj7KHQ7.eyd3OXAZgV
            r1.o000o0oO = r5
            boolean r5 = r1.o000o00
            if (r5 == 0) goto L_0x016d
            boolean r5 = r1.o000O0oO
            if (r5 == 0) goto L_0x016b
            goto L_0x016d
        L_0x016b:
            r5 = r2
            goto L_0x016e
        L_0x016d:
            r5 = r4
        L_0x016e:
            r1.o000O0oO = r5
            oOOO0O0O.oO0Oo0oo.cWbN6pumKk r5 = new oOOO0O0O.oO0Oo0oo.cWbN6pumKk
            r8 = -2
            r5.<init>(r3, r8)
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r8 = r1.o000ooO0
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r8 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r8
            android.view.View r8 = r8.getView()
            android.view.ViewGroup$LayoutParams r8 = r8.getLayoutParams()
            boolean r9 = r8 instanceof oOOO0O0O.oO0Oo0oo.C7938cWbN6pumKk
            if (r9 == 0) goto L_0x0189
            r5 = r8
            oOOO0O0O.oO0Oo0oo.cWbN6pumKk r5 = (oOOO0O0O.oO0Oo0oo.C7938cWbN6pumKk) r5
        L_0x0189:
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r8 = r1.o000ooO0
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r8 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r8
            oOOO0O0O.oO0OOooO.Wja3o2vx62 r8 = r8.getSpinnerStyle()
            boolean r8 = r8.Wja3o2vx62
            if (r8 == 0) goto L_0x01a5
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r8 = r1.o000ooO0
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r8 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r8
            android.view.View r8 = r8.getView()
            int r9 = r17.getChildCount()
            super.addView(r8, r9, r5)
            goto L_0x01b0
        L_0x01a5:
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r8 = r1.o000ooO0
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r8 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r8
            android.view.View r8 = r8.getView()
            super.addView(r8, r2, r5)
        L_0x01b0:
            int[] r5 = r1.o000O0O0
            if (r5 == 0) goto L_0x01bb
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r8 = r1.o000ooO0
            if (r8 == 0) goto L_0x01bb
            r8.setPrimaryColors(r5)
        L_0x01bb:
            r1.o000O0oO = r0
            goto L_0x01cc
        L_0x01be:
            boolean r0 = r1.o000O0oO
            if (r0 != 0) goto L_0x01c9
            boolean r0 = r1.o000o00
            if (r0 != 0) goto L_0x01c7
            goto L_0x01c9
        L_0x01c7:
            r0 = r2
            goto L_0x01ca
        L_0x01c9:
            r0 = r4
        L_0x01ca:
            r1.o000O0oO = r0
        L_0x01cc:
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r0 = r1.o000ooO
            if (r0 != 0) goto L_0x01fd
            int r0 = r17.getChildCount()
            r5 = r2
        L_0x01d5:
            if (r5 >= r0) goto L_0x01fd
            android.view.View r8 = r1.getChildAt(r5)
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r9 = r1.o000oo
            if (r9 == 0) goto L_0x01e7
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r9 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r9
            android.view.View r9 = r9.getView()
            if (r8 == r9) goto L_0x01fa
        L_0x01e7:
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r9 = r1.o000ooO0
            if (r9 == 0) goto L_0x01f3
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r9 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r9
            android.view.View r9 = r9.getView()
            if (r8 == r9) goto L_0x01fa
        L_0x01f3:
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r9 = new oOOO0O0O.ooOOOOoo.HISPj7KHQ7
            r9.<init>(r8)
            r1.o000ooO = r9
        L_0x01fa:
            int r5 = r5 + 1
            goto L_0x01d5
        L_0x01fd:
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r0 = r1.o000ooO
            if (r0 != 0) goto L_0x0234
            int r0 = oOOO0O0O.oO000Oo.HISPj7KHQ7.eyd3OXAZgV(r6)
            android.widget.TextView r5 = new android.widget.TextView
            android.content.Context r8 = r17.getContext()
            r5.<init>(r8)
            r8 = -39424(0xffffffffffff6600, float:NaN)
            r5.setTextColor(r8)
            r8 = 17
            r5.setGravity(r8)
            r5.setTextSize(r6)
            r6 = 2131953574(0x7f1307a6, float:1.9543623E38)
            r5.setText(r6)
            oOOO0O0O.oO0Oo0oo.cWbN6pumKk r6 = new oOOO0O0O.oO0Oo0oo.cWbN6pumKk
            r6.<init>(r3, r3)
            super.addView(r5, r2, r6)
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r6 = new oOOO0O0O.ooOOOOoo.HISPj7KHQ7
            r6.<init>(r5)
            r1.o000ooO = r6
            r5.setPadding(r0, r0, r0, r0)
        L_0x0234:
            int r0 = r1.o000OoO
            android.view.View r5 = r1.findViewById(r0)
            int r0 = r1.o000O0o
            android.view.View r6 = r1.findViewById(r0)
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r0 = r1.o000ooO
            r0.getClass()
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r0 = r0.o0000OoO
            r0.o0000OOO = r7
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r8 = r1.o000ooO
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r0 = r8.o0000OoO
            boolean r9 = r1.o000OoOO
            r0.o0000OO0 = r9
            android.view.View r0 = r8.o0000OO0
            boolean r9 = r0.isInEditMode()
            r10 = r7
        L_0x0258:
            oOOO0O0O.o0ooOO.R7N8DF4OVS r11 = r1.o000ooo
            if (r10 == 0) goto L_0x0264
            boolean r12 = r10 instanceof oOOO0O0O.o000Oooo.C1524OooOo0
            if (r12 == 0) goto L_0x02ad
            boolean r12 = r10 instanceof oOOO0O0O.o000Oooo.C1522OooOOo0
            if (r12 != 0) goto L_0x02ad
        L_0x0264:
            if (r10 != 0) goto L_0x0268
            r12 = r4
            goto L_0x0269
        L_0x0268:
            r12 = r2
        L_0x0269:
            java.util.LinkedList r13 = new java.util.LinkedList
            r13.<init>()
            r13.add(r0)
            r14 = r7
        L_0x0272:
            int r15 = r13.size()
            if (r15 <= 0) goto L_0x02a8
            if (r14 != 0) goto L_0x02a8
            java.lang.Object r15 = r13.poll()
            android.view.View r15 = (android.view.View) r15
            if (r15 == 0) goto L_0x02a5
            if (r12 != 0) goto L_0x0286
            if (r15 == r0) goto L_0x028e
        L_0x0286:
            boolean r16 = oOOO0O0O.oO000Oo.HISPj7KHQ7.DxDJysLV5r(r15)
            if (r16 == 0) goto L_0x028e
            r14 = r15
            goto L_0x02a5
        L_0x028e:
            boolean r7 = r15 instanceof android.view.ViewGroup
            if (r7 == 0) goto L_0x02a5
            android.view.ViewGroup r15 = (android.view.ViewGroup) r15
            r7 = r2
        L_0x0295:
            int r4 = r15.getChildCount()
            if (r7 >= r4) goto L_0x02a5
            android.view.View r4 = r15.getChildAt(r7)
            r13.add(r4)
            int r7 = r7 + 1
            goto L_0x0295
        L_0x02a5:
            r4 = 1
            r7 = 0
            goto L_0x0272
        L_0x02a8:
            if (r14 != 0) goto L_0x02ab
            r14 = r0
        L_0x02ab:
            if (r14 != r10) goto L_0x0376
        L_0x02ad:
            if (r10 == 0) goto L_0x02b1
            r8.o0000OOO = r10
        L_0x02b1:
            if (r5 != 0) goto L_0x02b5
            if (r6 == 0) goto L_0x0361
        L_0x02b5:
            r8.o0000OOo = r5
            r8.o0000Oo0 = r6
            android.widget.FrameLayout r0 = new android.widget.FrameLayout
            android.view.View r4 = r8.o0000OO0
            android.content.Context r4 = r4.getContext()
            r0.<init>(r4)
            java.lang.Object r4 = r11.o0000OO
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout r4 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout) r4
            android.view.ViewGroup r4 = r4.getLayout()
            android.view.View r7 = r8.o0000OO0
            int r4 = r4.indexOfChild(r7)
            java.lang.Object r7 = r11.o0000OO
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout r7 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout) r7
            android.view.ViewGroup r9 = r7.getLayout()
            android.view.View r10 = r8.o0000OO0
            r9.removeView(r10)
            android.view.View r9 = r8.o0000OO0
            android.view.ViewGroup$LayoutParams r10 = new android.view.ViewGroup$LayoutParams
            r10.<init>(r3, r3)
            r0.addView(r9, r2, r10)
            android.view.View r3 = r8.o0000OO0
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            android.view.ViewGroup r7 = r7.getLayout()
            r7.addView(r0, r4, r3)
            r8.o0000OO0 = r0
            if (r5 == 0) goto L_0x0328
            java.lang.String r3 = "fixed-top"
            r5.setTag(r3)
            android.view.ViewGroup$LayoutParams r3 = r5.getLayoutParams()
            android.view.ViewParent r4 = r5.getParent()
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            int r7 = r4.indexOfChild(r5)
            r4.removeView(r5)
            int r9 = oOOO0O0O.oO000Oo.HISPj7KHQ7.cWbN6pumKk(r5)
            r3.height = r9
            android.widget.Space r9 = new android.widget.Space
            android.view.View r10 = r8.o0000OO0
            android.content.Context r10 = r10.getContext()
            r9.<init>(r10)
            r4.addView(r9, r7, r3)
            r4 = 1
            r0.addView(r5, r4, r3)
        L_0x0328:
            if (r6 == 0) goto L_0x0361
            java.lang.String r3 = "fixed-bottom"
            r6.setTag(r3)
            android.view.ViewGroup$LayoutParams r3 = r6.getLayoutParams()
            android.view.ViewParent r4 = r6.getParent()
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            int r5 = r4.indexOfChild(r6)
            r4.removeView(r6)
            android.widget.FrameLayout$LayoutParams r7 = new android.widget.FrameLayout$LayoutParams
            r7.<init>(r3)
            int r9 = oOOO0O0O.oO000Oo.HISPj7KHQ7.cWbN6pumKk(r6)
            r3.height = r9
            android.widget.Space r9 = new android.widget.Space
            android.view.View r8 = r8.o0000OO0
            android.content.Context r8 = r8.getContext()
            r9.<init>(r8)
            r4.addView(r9, r5, r3)
            r3 = 80
            r7.gravity = r3
            r3 = 1
            r0.addView(r6, r3, r7)
        L_0x0361:
            int r0 = r1.o0000OO
            if (r0 == 0) goto L_0x03a3
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r0 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.None
            r1.OooOO0(r0)
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r0 = r1.o000ooO
            r1.o0000OO = r2
            int r3 = r1.o000Ooo
            int r4 = r1.o000O0O
            r0.Wja3o2vx62(r2, r3, r4)
            goto L_0x03a3
        L_0x0376:
            if (r9 != 0) goto L_0x039c
            boolean r0 = r14 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout     // Catch:{ all -> 0x0396 }
            if (r0 == 0) goto L_0x039c
            java.lang.Object r0 = r11.o0000OO     // Catch:{ all -> 0x0396 }
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout r0 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout) r0     // Catch:{ all -> 0x0396 }
            r0.setNestedScrollingEnabled(r2)     // Catch:{ all -> 0x0396 }
            r0 = r14
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0     // Catch:{ all -> 0x0396 }
            int r4 = r0.getChildCount()     // Catch:{ all -> 0x0396 }
            r7 = 1
            int r4 = r4 - r7
        L_0x038c:
            if (r4 < 0) goto L_0x039d
            r0.getChildAt(r4)     // Catch:{ all -> 0x0394 }
            int r4 = r4 + -1
            goto L_0x038c
        L_0x0394:
            r0 = move-exception
            goto L_0x0398
        L_0x0396:
            r0 = move-exception
            r7 = 1
        L_0x0398:
            r0.printStackTrace()
            goto L_0x039d
        L_0x039c:
            r7 = 1
        L_0x039d:
            r4 = r7
            r0 = r14
            r10 = r0
            r7 = 0
            goto L_0x0258
        L_0x03a3:
            int[] r0 = r1.o000O0O0
            if (r0 == 0) goto L_0x03b5
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r2 = r1.o000oo
            if (r2 == 0) goto L_0x03ae
            r2.setPrimaryColors(r0)
        L_0x03ae:
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r2 = r1.o000ooO0
            if (r2 == 0) goto L_0x03b5
            r2.setPrimaryColors(r0)
        L_0x03b5:
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r0 = r1.o000ooO
            if (r0 == 0) goto L_0x03be
            android.view.View r0 = r0.o0000OO0
            super.bringChildToFront(r0)
        L_0x03be:
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r0 = r1.o000oo
            if (r0 == 0) goto L_0x03d7
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r0 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r0
            oOOO0O0O.oO0OOooO.Wja3o2vx62 r0 = r0.getSpinnerStyle()
            boolean r0 = r0.Wja3o2vx62
            if (r0 == 0) goto L_0x03d7
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r0 = r1.o000oo
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r0 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r0
            android.view.View r0 = r0.getView()
            super.bringChildToFront(r0)
        L_0x03d7:
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r0 = r1.o000ooO0
            if (r0 == 0) goto L_0x03f0
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r0 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r0
            oOOO0O0O.oO0OOooO.Wja3o2vx62 r0 = r0.getSpinnerStyle()
            boolean r0 = r0.Wja3o2vx62
            if (r0 == 0) goto L_0x03f0
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r0 = r1.o000ooO0
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r0 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r0
            android.view.View r0 = r0.getView()
            super.bringChildToFront(r0)
        L_0x03f0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout.onAttachedToWindow():void");
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o000o00 = true;
        this.o00O00 = null;
        ValueAnimator valueAnimator = this.o00O00O;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.o00O00O.removeAllUpdateListeners();
            this.o00O00O.setDuration(0);
            this.o00O00O.cancel();
            this.o00O00O = null;
        }
        C7771BsUTWEAMAI bsUTWEAMAI = this.o000oo;
        if (bsUTWEAMAI != null && this.o000oooO == RefreshState.Refreshing) {
            bsUTWEAMAI.BsUTWEAMAI(this, false);
        }
        C7772DxDJysLV5r dxDJysLV5r = this.o000ooO0;
        if (dxDJysLV5r != null && this.o000oooO == RefreshState.Loading) {
            dxDJysLV5r.BsUTWEAMAI(this, false);
        }
        if (this.o0000OO != 0) {
            this.o000ooo.OooOO0O(0, true);
        }
        RefreshState refreshState = this.o000oooO;
        RefreshState refreshState2 = RefreshState.None;
        if (refreshState != refreshState2) {
            OooOO0(refreshState2);
        }
        Handler handler = this.o000ooo0;
        if (handler != null) {
            handler.removeCallbacksAndMessages((Object) null);
        }
        this.o00oOoo = false;
    }

    /* JADX WARNING: type inference failed for: r6v3, types: [oOOO0O0O.oO0OOo0o.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r6v7, types: [oOOO0O0O.oO0OOo0o.Wja3o2vx62] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0052  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onFinishInflate() {
        /*
            r11 = this;
            super.onFinishInflate()
            int r0 = super.getChildCount()
            r1 = 3
            if (r0 > r1) goto L_0x009e
            r2 = -1
            r3 = 0
            r5 = r2
            r4 = r3
            r6 = r4
        L_0x000f:
            r7 = 1
            r8 = 2
            if (r4 >= r0) goto L_0x0033
            android.view.View r9 = super.getChildAt(r4)
            boolean r10 = oOOO0O0O.oO000Oo.HISPj7KHQ7.DxDJysLV5r(r9)
            if (r10 == 0) goto L_0x0024
            if (r6 < r8) goto L_0x0021
            if (r4 != r7) goto L_0x0024
        L_0x0021:
            r5 = r4
            r6 = r8
            goto L_0x0030
        L_0x0024:
            boolean r8 = r9 instanceof oOOO0O0O.oO0OO0oo.C7774R7N8DF4OVS
            if (r8 != 0) goto L_0x0030
            if (r6 >= r7) goto L_0x0030
            if (r4 <= 0) goto L_0x002e
            r6 = r7
            goto L_0x002f
        L_0x002e:
            r6 = r3
        L_0x002f:
            r5 = r4
        L_0x0030:
            int r4 = r4 + 1
            goto L_0x000f
        L_0x0033:
            if (r5 < 0) goto L_0x004d
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r4 = new oOOO0O0O.ooOOOOoo.HISPj7KHQ7
            android.view.View r6 = super.getChildAt(r5)
            r4.<init>(r6)
            r11.o000ooO = r4
            if (r5 != r7) goto L_0x0048
            if (r0 != r1) goto L_0x0046
        L_0x0044:
            r1 = r3
            goto L_0x004f
        L_0x0046:
            r8 = r2
            goto L_0x0044
        L_0x0048:
            if (r0 != r8) goto L_0x004d
            r1 = r2
            r8 = r7
            goto L_0x004f
        L_0x004d:
            r1 = r2
            r8 = r1
        L_0x004f:
            r4 = r3
        L_0x0050:
            if (r4 >= r0) goto L_0x009d
            android.view.View r5 = super.getChildAt(r4)
            if (r4 == r1) goto L_0x008b
            if (r4 == r8) goto L_0x0065
            if (r1 != r2) goto L_0x0065
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r6 = r11.o000oo
            if (r6 != 0) goto L_0x0065
            boolean r6 = r5 instanceof oOOO0O0O.oO0OO0oo.C7771BsUTWEAMAI
            if (r6 == 0) goto L_0x0065
            goto L_0x008b
        L_0x0065:
            if (r4 == r8) goto L_0x006d
            if (r8 != r2) goto L_0x009a
            boolean r6 = r5 instanceof oOOO0O0O.oO0OO0oo.C7772DxDJysLV5r
            if (r6 == 0) goto L_0x009a
        L_0x006d:
            boolean r6 = r11.o000O0oO
            if (r6 != 0) goto L_0x0078
            boolean r6 = r11.o000o00
            if (r6 != 0) goto L_0x0076
            goto L_0x0078
        L_0x0076:
            r6 = r3
            goto L_0x0079
        L_0x0078:
            r6 = r7
        L_0x0079:
            r11.o000O0oO = r6
            boolean r6 = r5 instanceof oOOO0O0O.oO0OO0oo.C7772DxDJysLV5r
            if (r6 == 0) goto L_0x0082
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r5 = (oOOO0O0O.oO0OO0oo.C7772DxDJysLV5r) r5
            goto L_0x0088
        L_0x0082:
            oOOO0O0O.ooOOOOoo.Wja3o2vx62 r6 = new oOOO0O0O.ooOOOOoo.Wja3o2vx62
            r6.<init>(r5)
            r5 = r6
        L_0x0088:
            r11.o000ooO0 = r5
            goto L_0x009a
        L_0x008b:
            boolean r6 = r5 instanceof oOOO0O0O.oO0OO0oo.C7771BsUTWEAMAI
            if (r6 == 0) goto L_0x0092
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r5 = (oOOO0O0O.oO0OO0oo.C7771BsUTWEAMAI) r5
            goto L_0x0098
        L_0x0092:
            oOOO0O0O.ooOOOOoo.eyd3OXAZgV r6 = new oOOO0O0O.ooOOOOoo.eyd3OXAZgV
            r6.<init>(r5)
            r5 = r6
        L_0x0098:
            r11.o000oo = r5
        L_0x009a:
            int r4 = r4 + 1
            goto L_0x0050
        L_0x009d:
            return
        L_0x009e:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "最多只支持3个子View，Most only support three sub view"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout.onFinishInflate():void");
    }

    /* JADX WARNING: type inference failed for: r9v1, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        /*
            r16 = this;
            r0 = r16
            int r1 = r16.getPaddingLeft()
            int r2 = r16.getPaddingTop()
            r16.getPaddingBottom()
            int r3 = super.getChildCount()
            r4 = 0
            r5 = r4
        L_0x0013:
            if (r5 >= r3) goto L_0x01a1
            android.view.View r6 = super.getChildAt(r5)
            int r7 = r6.getVisibility()
            r8 = 8
            if (r7 == r8) goto L_0x019d
            r7 = 2131953573(0x7f1307a5, float:1.954362E38)
            java.lang.Object r7 = r6.getTag(r7)
            if (r7 != r6) goto L_0x002c
            goto L_0x019d
        L_0x002c:
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r7 = r0.o000ooO
            android.view.ViewGroup$MarginLayoutParams r8 = oOO00O
            boolean r9 = r0.o000OOO
            if (r7 == 0) goto L_0x0082
            android.view.View r7 = r7.o0000OO0
            if (r7 != r6) goto L_0x0082
            boolean r7 = r16.isInEditMode()
            if (r7 == 0) goto L_0x004e
            if (r9 == 0) goto L_0x004e
            boolean r7 = r0.o000O0o0
            boolean r7 = r0.OooO0oO(r7)
            if (r7 == 0) goto L_0x004e
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r7 = r0.o000oo
            if (r7 == 0) goto L_0x004e
            r7 = 1
            goto L_0x004f
        L_0x004e:
            r7 = r4
        L_0x004f:
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r11 = r0.o000ooO
            android.view.View r11 = r11.o0000OO0
            android.view.ViewGroup$LayoutParams r12 = r11.getLayoutParams()
            boolean r13 = r12 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r13 == 0) goto L_0x005e
            android.view.ViewGroup$MarginLayoutParams r12 = (android.view.ViewGroup.MarginLayoutParams) r12
            goto L_0x005f
        L_0x005e:
            r12 = r8
        L_0x005f:
            int r13 = r12.leftMargin
            int r13 = r13 + r1
            int r12 = r12.topMargin
            int r12 = r12 + r2
            int r14 = r11.getMeasuredWidth()
            int r14 = r14 + r13
            int r15 = r11.getMeasuredHeight()
            int r15 = r15 + r12
            if (r7 == 0) goto L_0x007f
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r7 = r0.o000oo
            boolean r10 = r0.o000OO00
            boolean r7 = r0.OooO0oo(r10, r7)
            if (r7 == 0) goto L_0x007f
            int r7 = r0.o000o0Oo
            int r12 = r12 + r7
            int r15 = r15 + r7
        L_0x007f:
            r11.layout(r13, r12, r14, r15)
        L_0x0082:
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r7 = r0.o000oo
            oOOO0O0O.oO0OOooO.Wja3o2vx62 r10 = oOOO0O0O.oO0OOooO.C7892Wja3o2vx62.DxDJysLV5r
            if (r7 == 0) goto L_0x00db
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r7 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r7
            android.view.View r7 = r7.getView()
            if (r7 != r6) goto L_0x00db
            boolean r7 = r16.isInEditMode()
            if (r7 == 0) goto L_0x00a2
            if (r9 == 0) goto L_0x00a2
            boolean r7 = r0.o000O0o0
            boolean r7 = r0.OooO0oO(r7)
            if (r7 == 0) goto L_0x00a2
            r7 = 1
            goto L_0x00a3
        L_0x00a2:
            r7 = r4
        L_0x00a3:
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r11 = r0.o000oo
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r11 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r11
            android.view.View r11 = r11.getView()
            android.view.ViewGroup$LayoutParams r12 = r11.getLayoutParams()
            boolean r13 = r12 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r13 == 0) goto L_0x00b6
            android.view.ViewGroup$MarginLayoutParams r12 = (android.view.ViewGroup.MarginLayoutParams) r12
            goto L_0x00b7
        L_0x00b6:
            r12 = r8
        L_0x00b7:
            int r13 = r12.leftMargin
            int r12 = r12.topMargin
            int r14 = r0.o000o0oo
            int r12 = r12 + r14
            int r14 = r11.getMeasuredWidth()
            int r14 = r14 + r13
            int r15 = r11.getMeasuredHeight()
            int r15 = r15 + r12
            if (r7 != 0) goto L_0x00d8
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r7 = r0.o000oo
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r7 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r7
            oOOO0O0O.oO0OOooO.Wja3o2vx62 r7 = r7.getSpinnerStyle()
            if (r7 != r10) goto L_0x00d8
            int r7 = r0.o000o0Oo
            int r12 = r12 - r7
            int r15 = r15 - r7
        L_0x00d8:
            r11.layout(r13, r12, r14, r15)
        L_0x00db:
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r7 = r0.o000ooO0
            if (r7 == 0) goto L_0x019d
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r7 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r7
            android.view.View r7 = r7.getView()
            if (r7 != r6) goto L_0x019d
            boolean r6 = r16.isInEditMode()
            if (r6 == 0) goto L_0x00f9
            if (r9 == 0) goto L_0x00f9
            boolean r6 = r0.o000O0oO
            boolean r6 = r0.OooO0oO(r6)
            if (r6 == 0) goto L_0x00f9
            r6 = 1
            goto L_0x00fa
        L_0x00f9:
            r6 = r4
        L_0x00fa:
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r7 = r0.o000ooO0
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r7 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r7
            android.view.View r7 = r7.getView()
            android.view.ViewGroup$LayoutParams r9 = r7.getLayoutParams()
            boolean r11 = r9 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r11 == 0) goto L_0x010d
            r8 = r9
            android.view.ViewGroup$MarginLayoutParams r8 = (android.view.ViewGroup.MarginLayoutParams) r8
        L_0x010d:
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r9 = r0.o000ooO0
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r9 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r9
            oOOO0O0O.oO0OOooO.Wja3o2vx62 r9 = r9.getSpinnerStyle()
            int r11 = r8.leftMargin
            int r12 = r8.topMargin
            int r13 = r16.getMeasuredHeight()
            int r13 = r13 + r12
            int r12 = r0.o000oOoo
            int r13 = r13 - r12
            boolean r14 = r0.o000Oooo
            if (r14 == 0) goto L_0x015e
            boolean r14 = r0.o000o000
            if (r14 == 0) goto L_0x015e
            boolean r14 = r0.o000OO0o
            if (r14 == 0) goto L_0x015e
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r14 = r0.o000ooO
            if (r14 == 0) goto L_0x015e
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r14 = r0.o000ooO0
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r14 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r14
            oOOO0O0O.oO0OOooO.Wja3o2vx62 r14 = r14.getSpinnerStyle()
            if (r14 != r10) goto L_0x015e
            boolean r10 = r0.o000O0oO
            boolean r10 = r0.OooO0oO(r10)
            if (r10 == 0) goto L_0x015e
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r10 = r0.o000ooO
            android.view.View r10 = r10.o0000OO0
            android.view.ViewGroup$LayoutParams r13 = r10.getLayoutParams()
            boolean r14 = r13 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r14 == 0) goto L_0x0154
            android.view.ViewGroup$MarginLayoutParams r13 = (android.view.ViewGroup.MarginLayoutParams) r13
            int r13 = r13.topMargin
            goto L_0x0155
        L_0x0154:
            r13 = r4
        L_0x0155:
            int r14 = r2 + r2
            int r14 = r14 + r13
            int r10 = r10.getMeasuredHeight()
            int r13 = r10 + r14
        L_0x015e:
            oOOO0O0O.oO0OOooO.Wja3o2vx62 r10 = oOOO0O0O.oO0OOooO.C7892Wja3o2vx62.cWbN6pumKk
            if (r9 != r10) goto L_0x0167
            int r6 = r8.topMargin
            int r13 = r6 - r12
            goto L_0x0190
        L_0x0167:
            if (r6 != 0) goto L_0x018d
            oOOO0O0O.oO0OOooO.Wja3o2vx62 r6 = oOOO0O0O.oO0OOooO.C7892Wja3o2vx62.R7N8DF4OVS
            if (r9 == r6) goto L_0x018d
            oOOO0O0O.oO0OOooO.Wja3o2vx62 r6 = oOOO0O0O.oO0OOooO.C7892Wja3o2vx62.BsUTWEAMAI
            if (r9 != r6) goto L_0x0172
            goto L_0x018d
        L_0x0172:
            boolean r6 = r9.eyd3OXAZgV
            if (r6 == 0) goto L_0x0190
            int r6 = r0.o0000OO
            if (r6 >= 0) goto L_0x0190
            boolean r6 = r0.o000O0oO
            boolean r6 = r0.OooO0oO(r6)
            if (r6 == 0) goto L_0x0186
            int r6 = r0.o0000OO
            int r6 = -r6
            goto L_0x0187
        L_0x0186:
            r6 = r4
        L_0x0187:
            int r6 = java.lang.Math.max(r6, r4)
        L_0x018b:
            int r13 = r13 - r6
            goto L_0x0190
        L_0x018d:
            int r6 = r0.o000o0o
            goto L_0x018b
        L_0x0190:
            int r6 = r7.getMeasuredWidth()
            int r6 = r6 + r11
            int r8 = r7.getMeasuredHeight()
            int r8 = r8 + r13
            r7.layout(r11, r13, r6, r8)
        L_0x019d:
            int r5 = r5 + 1
            goto L_0x0013
        L_0x01a1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: android.view.ViewGroup$LayoutParams} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v3, resolved type: android.view.ViewGroup$MarginLayoutParams} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: android.view.ViewGroup$LayoutParams} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v18, resolved type: android.view.ViewGroup$MarginLayoutParams} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v37, resolved type: android.view.ViewGroup$LayoutParams} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v27, resolved type: android.view.ViewGroup$MarginLayoutParams} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x0212  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0237  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x0250  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x026b  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x02c4  */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x02ed A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x02f6 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x011e  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0137  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x020b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onMeasure(int r23, int r24) {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r24
            boolean r3 = r22.isInEditMode()
            if (r3 == 0) goto L_0x0012
            boolean r3 = r0.o000OOO
            if (r3 == 0) goto L_0x0012
            r3 = 1
            goto L_0x0013
        L_0x0012:
            r3 = 0
        L_0x0013:
            int r6 = super.getChildCount()
            r7 = 0
            r8 = 0
        L_0x0019:
            if (r7 >= r6) goto L_0x031b
            android.view.View r9 = super.getChildAt(r7)
            int r10 = r9.getVisibility()
            r11 = 8
            if (r10 == r11) goto L_0x0030
            r10 = 2131953573(0x7f1307a5, float:1.954362E38)
            java.lang.Object r10 = r9.getTag(r10)
            if (r10 != r9) goto L_0x0039
        L_0x0030:
            r17 = r6
            r20 = r7
            r4 = 0
            r6 = 1
            r7 = r2
            goto L_0x0310
        L_0x0039:
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r10 = r0.o000oo
            oOOO0O0O.o0ooOO.R7N8DF4OVS r11 = r0.o000ooo
            oOOO0O0O.oO0OOooO.HISPj7KHQ7 r12 = oOOO0O0O.oO0OOooO.C7891HISPj7KHQ7.DxDJysLV5r
            oOOO0O0O.oO0OOooO.HISPj7KHQ7 r13 = oOOO0O0O.oO0OOooO.C7891HISPj7KHQ7.BsUTWEAMAI
            android.view.ViewGroup$MarginLayoutParams r14 = oOO00O
            oOOO0O0O.oO0OOooO.Wja3o2vx62 r15 = oOOO0O0O.oO0OOooO.C7892Wja3o2vx62.cWbN6pumKk
            oOOO0O0O.oO0OOooO.HISPj7KHQ7[] r16 = oOOO0O0O.oO0OOooO.C7891HISPj7KHQ7.SJowARcXwM
            if (r10 == 0) goto L_0x015d
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r10 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r10
            android.view.View r10 = r10.getView()
            if (r10 != r9) goto L_0x015d
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r10 = r0.o000oo
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r10 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r10
            android.view.View r10 = r10.getView()
            android.view.ViewGroup$LayoutParams r4 = r10.getLayoutParams()
            boolean r5 = r4 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r5 == 0) goto L_0x0067
            r5 = r4
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            r17 = r6
            goto L_0x006a
        L_0x0067:
            r17 = r6
            r5 = r14
        L_0x006a:
            int r6 = r5.leftMargin
            r18 = r14
            int r14 = r5.rightMargin
            int r6 = r6 + r14
            int r14 = r4.width
            int r6 = android.view.ViewGroup.getChildMeasureSpec(r1, r6, r14)
            int r14 = r0.o000o0Oo
            r19 = r14
            oOOO0O0O.oO0OOooO.HISPj7KHQ7 r14 = r0.o000o0o0
            r20 = r7
            int r7 = r14.HISPj7KHQ7
            r2 = 6
            if (r7 >= r2) goto L_0x00e8
            int r2 = r4.height
            if (r2 <= 0) goto L_0x00a1
            int r7 = r5.bottomMargin
            int r2 = r2 + r7
            int r7 = r5.topMargin
            int r2 = r2 + r7
            boolean r7 = r14.HISPj7KHQ7(r13)
            if (r7 == 0) goto L_0x00ea
            int r4 = r4.height
            int r7 = r5.bottomMargin
            int r4 = r4 + r7
            int r7 = r5.topMargin
            int r4 = r4 + r7
            r0.o000o0Oo = r4
            r0.o000o0o0 = r13
            goto L_0x00ea
        L_0x00a1:
            r4 = -2
            if (r2 != r4) goto L_0x00e8
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r2 = r0.o000oo
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r2 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r2
            oOOO0O0O.oO0OOooO.Wja3o2vx62 r2 = r2.getSpinnerStyle()
            if (r2 != r15) goto L_0x00b4
            oOOO0O0O.oO0OOooO.HISPj7KHQ7 r2 = r0.o000o0o0
            boolean r2 = r2.Wja3o2vx62
            if (r2 != 0) goto L_0x00e8
        L_0x00b4:
            int r2 = android.view.View.MeasureSpec.getSize(r24)
            int r4 = r5.bottomMargin
            int r2 = r2 - r4
            int r4 = r5.topMargin
            int r2 = r2 - r4
            r4 = 0
            int r2 = java.lang.Math.max(r2, r4)
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r4)
            r10.measure(r6, r7)
            int r4 = r10.getMeasuredHeight()
            if (r4 <= 0) goto L_0x00e8
            if (r4 == r2) goto L_0x00e6
            oOOO0O0O.oO0OOooO.HISPj7KHQ7 r2 = r0.o000o0o0
            boolean r2 = r2.HISPj7KHQ7(r12)
            if (r2 == 0) goto L_0x00e6
            int r2 = r5.bottomMargin
            int r4 = r4 + r2
            int r2 = r5.topMargin
            int r4 = r4 + r2
            r0.o000o0Oo = r4
            r0.o000o0o0 = r12
        L_0x00e6:
            r2 = -1
            goto L_0x00ea
        L_0x00e8:
            r2 = r19
        L_0x00ea:
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r4 = r0.o000oo
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r4 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r4
            oOOO0O0O.oO0OOooO.Wja3o2vx62 r4 = r4.getSpinnerStyle()
            if (r4 != r15) goto L_0x00fb
            int r2 = android.view.View.MeasureSpec.getSize(r24)
        L_0x00f8:
            r4 = 0
        L_0x00f9:
            r7 = -1
            goto L_0x011c
        L_0x00fb:
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r4 = r0.o000oo
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r4 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r4
            oOOO0O0O.oO0OOooO.Wja3o2vx62 r4 = r4.getSpinnerStyle()
            boolean r4 = r4.eyd3OXAZgV
            if (r4 == 0) goto L_0x00f8
            if (r3 != 0) goto L_0x00f8
            boolean r2 = r0.o000O0o0
            boolean r2 = r0.OooO0oO(r2)
            if (r2 == 0) goto L_0x0115
            int r2 = r0.o0000OO
        L_0x0113:
            r4 = 0
            goto L_0x0117
        L_0x0115:
            r2 = 0
            goto L_0x0113
        L_0x0117:
            int r2 = java.lang.Math.max(r4, r2)
            goto L_0x00f9
        L_0x011c:
            if (r2 == r7) goto L_0x0131
            int r7 = r5.bottomMargin
            int r2 = r2 - r7
            int r5 = r5.topMargin
            int r2 = r2 - r5
            int r2 = java.lang.Math.max(r2, r4)
            r4 = 1073741824(0x40000000, float:2.0)
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r4)
            r10.measure(r6, r2)
        L_0x0131:
            oOOO0O0O.oO0OOooO.HISPj7KHQ7 r2 = r0.o000o0o0
            boolean r4 = r2.Wja3o2vx62
            if (r4 != 0) goto L_0x014d
            if (r4 != 0) goto L_0x013f
            int r2 = r2.HISPj7KHQ7
            r4 = 1
            int r2 = r2 + r4
            r2 = r16[r2]
        L_0x013f:
            r0.o000o0o0 = r2
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r2 = r0.o000oo
            int r4 = r0.o000o0Oo
            float r5 = r0.o000oo00
            float r6 = (float) r4
            float r5 = r5 * r6
            int r5 = (int) r5
            r2.R7N8DF4OVS(r11, r4, r5)
        L_0x014d:
            if (r3 == 0) goto L_0x0163
            boolean r2 = r0.o000O0o0
            boolean r2 = r0.OooO0oO(r2)
            if (r2 == 0) goto L_0x0163
            int r2 = r10.getMeasuredHeight()
            int r8 = r8 + r2
            goto L_0x0163
        L_0x015d:
            r17 = r6
            r20 = r7
            r18 = r14
        L_0x0163:
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r2 = r0.o000ooO0
            if (r2 == 0) goto L_0x027d
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r2 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r2
            android.view.View r2 = r2.getView()
            if (r2 != r9) goto L_0x027d
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r2 = r0.o000ooO0
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r2 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r2
            android.view.View r2 = r2.getView()
            android.view.ViewGroup$LayoutParams r4 = r2.getLayoutParams()
            boolean r5 = r4 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r5 == 0) goto L_0x0183
            r5 = r4
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            goto L_0x0185
        L_0x0183:
            r5 = r18
        L_0x0185:
            int r6 = r5.leftMargin
            int r7 = r5.rightMargin
            int r6 = r6 + r7
            int r7 = r4.width
            int r6 = android.view.ViewGroup.getChildMeasureSpec(r1, r6, r7)
            int r7 = r0.o000o0o
            oOOO0O0O.oO0OOooO.HISPj7KHQ7 r10 = r0.o000o0oO
            int r14 = r10.HISPj7KHQ7
            r19 = r7
            r7 = 6
            if (r14 >= r7) goto L_0x01ff
            int r7 = r4.height
            if (r7 <= 0) goto L_0x01b8
            int r12 = r5.topMargin
            int r7 = r7 + r12
            int r12 = r5.bottomMargin
            int r7 = r7 + r12
            boolean r10 = r10.HISPj7KHQ7(r13)
            if (r10 == 0) goto L_0x0201
            int r4 = r4.height
            int r10 = r5.topMargin
            int r4 = r4 + r10
            int r10 = r5.bottomMargin
            int r4 = r4 + r10
            r0.o000o0o = r4
            r0.o000o0oO = r13
            goto L_0x0201
        L_0x01b8:
            r4 = -2
            if (r7 != r4) goto L_0x01ff
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r4 = r0.o000ooO0
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r4 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r4
            oOOO0O0O.oO0OOooO.Wja3o2vx62 r4 = r4.getSpinnerStyle()
            if (r4 != r15) goto L_0x01cb
            oOOO0O0O.oO0OOooO.HISPj7KHQ7 r4 = r0.o000o0oO
            boolean r4 = r4.Wja3o2vx62
            if (r4 != 0) goto L_0x01ff
        L_0x01cb:
            int r4 = android.view.View.MeasureSpec.getSize(r24)
            int r7 = r5.bottomMargin
            int r4 = r4 - r7
            int r7 = r5.topMargin
            int r4 = r4 - r7
            r7 = 0
            int r4 = java.lang.Math.max(r4, r7)
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r7)
            r2.measure(r6, r7)
            int r7 = r2.getMeasuredHeight()
            if (r7 <= 0) goto L_0x01ff
            if (r7 == r4) goto L_0x01fd
            oOOO0O0O.oO0OOooO.HISPj7KHQ7 r4 = r0.o000o0oO
            boolean r4 = r4.HISPj7KHQ7(r12)
            if (r4 == 0) goto L_0x01fd
            int r4 = r5.topMargin
            int r7 = r7 + r4
            int r4 = r5.bottomMargin
            int r7 = r7 + r4
            r0.o000o0o = r7
            r0.o000o0oO = r12
        L_0x01fd:
            r7 = -1
            goto L_0x0201
        L_0x01ff:
            r7 = r19
        L_0x0201:
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r4 = r0.o000ooO0
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r4 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r4
            oOOO0O0O.oO0OOooO.Wja3o2vx62 r4 = r4.getSpinnerStyle()
            if (r4 != r15) goto L_0x0212
            int r7 = android.view.View.MeasureSpec.getSize(r24)
        L_0x020f:
            r4 = 0
        L_0x0210:
            r10 = -1
            goto L_0x0235
        L_0x0212:
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r4 = r0.o000ooO0
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r4 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r4
            oOOO0O0O.oO0OOooO.Wja3o2vx62 r4 = r4.getSpinnerStyle()
            boolean r4 = r4.eyd3OXAZgV
            if (r4 == 0) goto L_0x020f
            if (r3 != 0) goto L_0x020f
            boolean r4 = r0.o000O0oO
            boolean r4 = r0.OooO0oO(r4)
            if (r4 == 0) goto L_0x022e
            int r4 = r0.o0000OO
            int r4 = -r4
            r7 = r4
            r4 = 0
            goto L_0x0230
        L_0x022e:
            r4 = 0
            r7 = 0
        L_0x0230:
            int r7 = java.lang.Math.max(r4, r7)
            goto L_0x0210
        L_0x0235:
            if (r7 == r10) goto L_0x024a
            int r10 = r5.bottomMargin
            int r7 = r7 - r10
            int r5 = r5.topMargin
            int r7 = r7 - r5
            int r5 = java.lang.Math.max(r7, r4)
            r7 = 1073741824(0x40000000, float:2.0)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r7)
            r2.measure(r6, r5)
        L_0x024a:
            oOOO0O0O.oO0OOooO.HISPj7KHQ7 r5 = r0.o000o0oO
            boolean r6 = r5.Wja3o2vx62
            if (r6 != 0) goto L_0x026b
            if (r6 != 0) goto L_0x0259
            int r5 = r5.HISPj7KHQ7
            r6 = 1
            int r5 = r5 + r6
            r5 = r16[r5]
            goto L_0x025a
        L_0x0259:
            r6 = 1
        L_0x025a:
            r0.o000o0oO = r5
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r5 = r0.o000ooO0
            int r7 = r0.o000o0o
            float r10 = r0.o000oo0
            float r12 = (float) r7
            float r10 = r10 * r12
            int r10 = (int) r10
            oOOO0O0O.oO0OOo0o.Wja3o2vx62 r5 = (oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62) r5
            r5.R7N8DF4OVS(r11, r7, r10)
            goto L_0x026c
        L_0x026b:
            r6 = 1
        L_0x026c:
            if (r3 == 0) goto L_0x027f
            boolean r5 = r0.o000O0oO
            boolean r5 = r0.OooO0oO(r5)
            if (r5 == 0) goto L_0x027f
            int r2 = r2.getMeasuredHeight()
            int r2 = r2 + r8
            r8 = r2
            goto L_0x027f
        L_0x027d:
            r4 = 0
            r6 = 1
        L_0x027f:
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r2 = r0.o000ooO
            if (r2 == 0) goto L_0x030e
            android.view.View r2 = r2.o0000OO0
            if (r2 != r9) goto L_0x030e
            android.view.ViewGroup$LayoutParams r5 = r2.getLayoutParams()
            boolean r7 = r5 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r7 == 0) goto L_0x0293
            r14 = r5
            android.view.ViewGroup$MarginLayoutParams r14 = (android.view.ViewGroup.MarginLayoutParams) r14
            goto L_0x0295
        L_0x0293:
            r14 = r18
        L_0x0295:
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r7 = r0.o000oo
            if (r7 == 0) goto L_0x02ad
            boolean r7 = r0.o000O0o0
            boolean r7 = r0.OooO0oO(r7)
            if (r7 == 0) goto L_0x02ad
            oOOO0O0O.oO0OO0oo.BsUTWEAMAI r7 = r0.o000oo
            boolean r9 = r0.o000OO00
            boolean r7 = r0.OooO0oo(r9, r7)
            if (r7 == 0) goto L_0x02ad
            r7 = r6
            goto L_0x02ae
        L_0x02ad:
            r7 = r4
        L_0x02ae:
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r9 = r0.o000ooO0
            if (r9 == 0) goto L_0x02c6
            boolean r9 = r0.o000O0oO
            boolean r9 = r0.OooO0oO(r9)
            if (r9 == 0) goto L_0x02c6
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r9 = r0.o000ooO0
            boolean r10 = r0.o0OoO0o
            boolean r9 = r0.OooO0oo(r10, r9)
            if (r9 == 0) goto L_0x02c6
            r9 = r6
            goto L_0x02c7
        L_0x02c6:
            r9 = r4
        L_0x02c7:
            int r10 = r22.getPaddingLeft()
            int r11 = r22.getPaddingRight()
            int r11 = r11 + r10
            int r10 = r14.leftMargin
            int r11 = r11 + r10
            int r10 = r14.rightMargin
            int r11 = r11 + r10
            int r10 = r5.width
            int r10 = android.view.ViewGroup.getChildMeasureSpec(r1, r11, r10)
            int r11 = r22.getPaddingTop()
            int r12 = r22.getPaddingBottom()
            int r12 = r12 + r11
            int r11 = r14.topMargin
            int r12 = r12 + r11
            int r11 = r14.bottomMargin
            int r12 = r12 + r11
            if (r3 == 0) goto L_0x02f2
            if (r7 == 0) goto L_0x02f2
            int r7 = r0.o000o0Oo
            goto L_0x02f3
        L_0x02f2:
            r7 = r4
        L_0x02f3:
            int r12 = r12 + r7
            if (r3 == 0) goto L_0x02fb
            if (r9 == 0) goto L_0x02fb
            int r7 = r0.o000o0o
            goto L_0x02fc
        L_0x02fb:
            r7 = r4
        L_0x02fc:
            int r12 = r12 + r7
            int r5 = r5.height
            r7 = r24
            int r5 = android.view.ViewGroup.getChildMeasureSpec(r7, r12, r5)
            r2.measure(r10, r5)
            int r2 = r2.getMeasuredHeight()
            int r8 = r8 + r2
            goto L_0x0310
        L_0x030e:
            r7 = r24
        L_0x0310:
            int r2 = r20 + 1
            r6 = r17
            r21 = r7
            r7 = r2
            r2 = r21
            goto L_0x0019
        L_0x031b:
            r7 = r2
            int r2 = super.getSuggestedMinimumWidth()
            int r1 = android.view.View.resolveSize(r2, r1)
            int r2 = android.view.View.resolveSize(r8, r7)
            super.setMeasuredDimension(r1, r2)
            int r1 = r22.getMeasuredWidth()
            float r1 = (float) r1
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            r0.o0000o0o = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout.onMeasure(int, int):void");
    }

    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return this.o000o0O.HISPj7KHQ7(f, f2, z);
    }

    public final boolean onNestedPreFling(View view, float f, float f2) {
        return (this.o00oOoo && f2 > 0.0f) || OooOOO(-f2) || this.o000o0O.Wja3o2vx62(f, f2);
    }

    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        int i3 = this.o000o00o;
        int i4 = 0;
        if (i2 * i3 > 0) {
            if (Math.abs(i2) > Math.abs(this.o000o00o)) {
                int i5 = this.o000o00o;
                this.o000o00o = 0;
                i4 = i5;
            } else {
                this.o000o00o -= i2;
                i4 = i2;
            }
            OooO((float) this.o000o00o);
        } else if (i2 > 0 && this.o00oOoo) {
            int i6 = i3 - i2;
            this.o000o00o = i6;
            OooO((float) i6);
            i4 = i2;
        }
        this.o000o0O.eyd3OXAZgV(i, i2 - i4, iArr, (int[]) null, 0);
        iArr[1] = iArr[1] + i4;
    }

    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        boolean BsUTWEAMAI = this.o000o0O.BsUTWEAMAI(i, i2, i3, i4, this.o000o0O0, 0, (int[]) null);
        int i5 = i4 + this.o000o0O0[1];
        boolean z = this.o000OOoO;
        if ((i5 < 0 && (this.o000O0o0 || z)) || (i5 > 0 && (this.o000O0oO || z))) {
            RefreshState refreshState = this.o000oooo;
            if (refreshState == RefreshState.None || refreshState.isOpening) {
                this.o000ooo.OooOOo0(i5 > 0 ? RefreshState.PullUpToLoad : RefreshState.PullDownToRefresh);
                if (!BsUTWEAMAI) {
                    ViewParent parent = getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
            int i6 = this.o000o00o - i5;
            this.o000o00o = i6;
            OooO((float) i6);
        }
        if (this.o00oOoo && i2 < 0) {
            this.o00oOoo = false;
        }
    }

    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.o000o0OO.Wja3o2vx62(i);
        this.o000o0O.OooO00o(i & 2, 0);
        this.o000o00o = this.o0000OO;
        this.oooo00o = true;
        OooO0o(0);
    }

    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return isEnabled() && isNestedScrollingEnabled() && (i & 2) != 0 && (this.o000OOoO || this.o000O0o0 || this.o000O0oO);
    }

    public final void onStopNestedScroll(View view) {
        this.o000o0OO.DxDJysLV5r();
        this.oooo00o = false;
        this.o000o00o = 0;
        OooOO0O();
        this.o000o0O.OooO0O0(0);
    }

    public final void requestDisallowInterceptTouchEvent(boolean z) {
        View view = this.o000ooO.o0000OOO;
        int i = C1550OoooOo0.HISPj7KHQ7;
        if (C1545OoooO00.OyIbF7L6XB(view)) {
            this.o000O000 = z;
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    public void setNestedScrollingEnabled(boolean z) {
        this.o000OoOo = z;
        this.o000o0O.OyIbF7L6XB(z);
    }

    public void setStateDirectLoading(boolean z) {
        RefreshState refreshState = this.o000oooO;
        RefreshState refreshState2 = RefreshState.Loading;
        if (refreshState != refreshState2) {
            this.o00 = System.currentTimeMillis();
            this.o00oOoo = true;
            OooOO0(refreshState2);
            this.o000ooo0.postDelayed(new C7934DxDJysLV5r(0, this, false), (long) 2000);
            C7772DxDJysLV5r dxDJysLV5r = this.o000ooO0;
            if (dxDJysLV5r != null) {
                int i = this.o000o0o;
                dxDJysLV5r.Wja3o2vx62(this, i, (int) (this.o000oo0 * ((float) i)));
            }
        }
    }

    public void setStateLoading(boolean z) {
        C7937Wja3o2vx62 wja3o2vx62 = new C7937Wja3o2vx62(0, this, z);
        OooOO0(RefreshState.LoadReleased);
        ValueAnimator OooO0oo = this.o000ooo.OooO0oo(-this.o000o0o);
        if (OooO0oo != null) {
            OooO0oo.addListener(wja3o2vx62);
        }
        C7772DxDJysLV5r dxDJysLV5r = this.o000ooO0;
        if (dxDJysLV5r != null) {
            int i = this.o000o0o;
            ((C7877Wja3o2vx62) dxDJysLV5r).HISPj7KHQ7(this, i, (int) (this.o000oo0 * ((float) i)));
        }
        if (OooO0oo == null) {
            wja3o2vx62.onAnimationEnd((Animator) null);
        }
    }

    public void setStateRefreshing(boolean z) {
        C7937Wja3o2vx62 wja3o2vx62 = new C7937Wja3o2vx62(1, this, z);
        OooOO0(RefreshState.RefreshReleased);
        ValueAnimator OooO0oo = this.o000ooo.OooO0oo(this.o000o0Oo);
        if (OooO0oo != null) {
            OooO0oo.addListener(wja3o2vx62);
        }
        C7771BsUTWEAMAI bsUTWEAMAI = this.o000oo;
        if (bsUTWEAMAI != null) {
            int i = this.o000o0Oo;
            bsUTWEAMAI.HISPj7KHQ7(this, i, (int) (this.o000oo00 * ((float) i)));
        }
        if (OooO0oo == null) {
            wja3o2vx62.onAnimationEnd((Animator) null);
        }
    }

    public void setViceState(RefreshState refreshState) {
        RefreshState refreshState2 = this.o000oooO;
        if (refreshState2.isDragging && refreshState2.isHeader != refreshState.isHeader) {
            OooOO0(RefreshState.None);
        }
        if (this.o000oooo != refreshState) {
            this.o000oooo = refreshState;
        }
    }
}
