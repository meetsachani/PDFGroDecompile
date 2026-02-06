package com.google.android.material.tabs;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.OooOooo.C0540OoooO;
import oOOO0O0O.o000OooO.C1501BsUTWEAMAI;
import oOOO0O0O.o000OooO.C1502DxDJysLV5r;
import oOOO0O0O.o000OooO.C1504R7N8DF4OVS;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000o000.R7N8DF4OVS;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OoOooO.C5165SJowARcXwM;
import oOOO0O0O.o0oOO0Oo.C5584BsUTWEAMAI;
import oOOO0O0O.o0oOO0Oo.C5585DxDJysLV5r;
import oOOO0O0O.o0oOO0Oo.C5588OooO00o;
import oOOO0O0O.o0oOO0Oo.C5589OooO0O0;
import oOOO0O0O.o0oOO0Oo.C5591OooO0Oo;
import oOOO0O0O.o0oOO0Oo.C5593OooO0o0;
import oOOO0O0O.o0oOO0Oo.C5596OyIbF7L6XB;
import oOOO0O0O.o0oOO0Oo.C5597R7N8DF4OVS;
import oOOO0O0O.o0oOO0Oo.C5600cWbN6pumKk;
import oOOO0O0O.o0oOO0Oo.C5601eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oOOO0OO.C9206OooO00o;
import oOOO0O0O.oo00oO.Wja3o2vx62;

@Wja3o2vx62
public class TabLayout extends HorizontalScrollView {
    private static final int ANIMATION_DURATION = 300;
    private static final int DEFAULT_HEIGHT = 48;
    private static final int DEFAULT_HEIGHT_WITH_TEXT_ICON = 72;
    private static final int DEF_STYLE_RES = 2132018237;
    private static final int INVALID_WIDTH = -1;
    private static final String LOG_TAG = "TabLayout";
    private static final int SELECTED_INDICATOR_HEIGHT_DEFAULT = -1;
    private static final int TAB_MIN_WIDTH_MARGIN = 56;
    private static final C1502DxDJysLV5r tabPool = new C1504R7N8DF4OVS(16);
    private C5584BsUTWEAMAI adapterChangeListener;
    private int contentInsetStart;
    @Nullable
    private C5597R7N8DF4OVS currentVpSelectedListener;
    /* access modifiers changed from: private */
    public final int defaultTabTextAppearance;
    public final int o000;
    public final C5596OyIbF7L6XB o0000OO;
    public int o0000OO0 = -1;
    public final int o0000OOO;
    public final int o0000OOo;
    public final int o0000Oo;
    public final int o0000Oo0;
    public ColorStateList o0000OoO;
    public final PorterDuff.Mode o0000o;
    public ColorStateList o0000o0;
    public ColorStateList o0000o0O;
    public Drawable o0000o0o;
    public final float o0000oO0;
    public final float o0000oOO;
    public final int o0000oOo;
    public int o0000oo0 = Integer.MAX_VALUE;
    public int o0000ooO;
    public boolean o000O00;
    public int o000O000;
    public ViewPager o000O00O;
    public int o000O0O = -1;
    public boolean o000O0o;
    public int o000Oo0;
    public int o000OoO;
    public boolean o000Ooo;
    private C5589OooO0O0 pageChangeListener;
    @Nullable
    private PagerAdapter pagerAdapter;
    private DataSetObserver pagerAdapterObserver;
    private final int requestedTabMaxWidth;
    private final int requestedTabMinWidth;
    private ValueAnimator scrollAnimator;
    private final int scrollableTabMinWidth;
    @Nullable
    private C5597R7N8DF4OVS selectedListener;
    private final ArrayList<C5597R7N8DF4OVS> selectedListeners = new ArrayList<>();
    @Nullable
    private C5588OooO00o selectedTab;
    /* access modifiers changed from: private */
    public int selectedTabTextAppearance = -1;
    private boolean setupViewPagerImplicitly;
    /* access modifiers changed from: private */
    public C5601eyd3OXAZgV tabIndicatorInterpolator;
    /* access modifiers changed from: private */
    public final TimeInterpolator tabIndicatorTimeInterpolator;
    private int tabSelectedIndicatorColor = 0;
    /* access modifiers changed from: private */
    public final int tabTextAppearance;
    private final C1502DxDJysLV5r tabViewPool = new C1501BsUTWEAMAI(12);
    private final ArrayList<C5588OooO00o> tabs = new ArrayList<>();
    /* access modifiers changed from: private */
    public int viewPagerScrollState;

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TabLayout(@androidx.annotation.NonNull android.content.Context r12, @androidx.annotation.Nullable android.util.AttributeSet r13) {
        /*
            r11 = this;
            int r4 = DEF_STYLE_RES
            r3 = 2130970052(0x7f0405c4, float:1.7548803E38)
            android.content.Context r12 = oOOO0O0O.o0Ooo00o.C5324HISPj7KHQ7.HISPj7KHQ7(r12, r13, r3, r4)
            r11.<init>(r12, r13, r3)
            r12 = -1
            r11.o0000OO0 = r12
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r11.tabs = r0
            r11.selectedTabTextAppearance = r12
            r6 = 0
            r11.tabSelectedIndicatorColor = r6
            r0 = 2147483647(0x7fffffff, float:NaN)
            r11.o0000oo0 = r0
            r11.o000O0O = r12
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r11.selectedListeners = r0
            oOOO0O0O.o000OooO.BsUTWEAMAI r0 = new oOOO0O0O.o000OooO.BsUTWEAMAI
            r7 = 12
            r0.<init>(r7)
            r11.tabViewPool = r0
            android.content.Context r8 = r11.getContext()
            r11.setHorizontalScrollBarEnabled(r6)
            oOOO0O0O.o0oOO0Oo.OyIbF7L6XB r9 = new oOOO0O0O.o0oOO0Oo.OyIbF7L6XB
            r9.<init>(r11, r8)
            r11.o0000OO = r9
            android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
            r1 = -2
            r0.<init>(r1, r12)
            super.addView(r9, r6, r0)
            int[] r2 = oOOO0O0O.o0OoO000.C5011HISPj7KHQ7.OooOoO0
            r10 = 24
            int[] r5 = new int[]{r10}
            r0 = r8
            r1 = r13
            android.content.res.TypedArray r13 = oOOO0O0O.o0OoOo00.C5117OooOOOo.R7N8DF4OVS(r0, r1, r2, r3, r4, r5)
            android.graphics.drawable.Drawable r0 = r11.getBackground()
            android.content.res.ColorStateList r0 = oOOO0O0O.o0OoOOO.C5041eyd3OXAZgV.HISPj7KHQ7(r0)
            if (r0 == 0) goto L_0x0078
            oOOO0O0O.o0OoOooO.SJowARcXwM r1 = new oOOO0O0O.o0OoOooO.SJowARcXwM
            r1.<init>()
            r1.OooOo0(r0)
            r1.OooOOOO(r8)
            int r0 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            float r0 = oOOO0O0O.o000Oooo.C1545OoooO00.BsUTWEAMAI(r11)
            r1.OooOo00(r0)
            r11.setBackground(r1)
        L_0x0078:
            r0 = 5
            android.graphics.drawable.Drawable r0 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.DxDJysLV5r(r8, r13, r0)
            r11.setSelectedTabIndicator((android.graphics.drawable.Drawable) r0)
            r0 = 8
            int r0 = r13.getColor(r0, r6)
            r11.setSelectedTabIndicatorColor(r0)
            r0 = 11
            int r0 = r13.getDimensionPixelSize(r0, r12)
            r9.Wja3o2vx62(r0)
            r0 = 10
            int r0 = r13.getInt(r0, r6)
            r11.setSelectedTabIndicatorGravity(r0)
            r0 = 7
            int r0 = r13.getInt(r0, r6)
            r11.setTabIndicatorAnimationMode(r0)
            r0 = 9
            r1 = 1
            boolean r0 = r13.getBoolean(r0, r1)
            r11.setTabIndicatorFullWidth(r0)
            r0 = 16
            int r0 = r13.getDimensionPixelSize(r0, r6)
            r11.o0000Oo = r0
            r11.o0000Oo0 = r0
            r11.o0000OOo = r0
            r11.o0000OOO = r0
            r2 = 19
            int r2 = r13.getDimensionPixelSize(r2, r0)
            r11.o0000OOO = r2
            r2 = 20
            int r2 = r13.getDimensionPixelSize(r2, r0)
            r11.o0000OOo = r2
            r2 = 18
            int r2 = r13.getDimensionPixelSize(r2, r0)
            r11.o0000Oo0 = r2
            r2 = 17
            int r0 = r13.getDimensionPixelSize(r2, r0)
            r11.o0000Oo = r0
            r0 = 2130969302(0x7f0402d6, float:1.7547282E38)
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OoooO(r8, r0, r6)
            if (r0 == 0) goto L_0x00ea
            r0 = 2130970099(0x7f0405f3, float:1.7548899E38)
            r11.defaultTabTextAppearance = r0
            goto L_0x00ef
        L_0x00ea:
            r0 = 2130970068(0x7f0405d4, float:1.7548836E38)
            r11.defaultTabTextAppearance = r0
        L_0x00ef:
            r0 = 2132017852(0x7f1402bc, float:1.9673994E38)
            int r0 = r13.getResourceId(r10, r0)
            r11.tabTextAppearance = r0
            int[] r2 = oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7.OooOOO
            android.content.res.TypedArray r3 = r8.obtainStyledAttributes(r0, r2)
            int r4 = r3.getDimensionPixelSize(r6, r6)     // Catch:{ all -> 0x0200 }
            float r4 = (float) r4     // Catch:{ all -> 0x0200 }
            r11.o0000oO0 = r4     // Catch:{ all -> 0x0200 }
            r5 = 3
            android.content.res.ColorStateList r9 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.HISPj7KHQ7(r8, r3, r5)     // Catch:{ all -> 0x0200 }
            r11.o0000OoO = r9     // Catch:{ all -> 0x0200 }
            r3.recycle()
            r3 = 22
            boolean r9 = r13.hasValue(r3)
            if (r9 == 0) goto L_0x011d
            int r0 = r13.getResourceId(r3, r0)
            r11.selectedTabTextAppearance = r0
        L_0x011d:
            int r0 = r11.selectedTabTextAppearance
            if (r0 == r12) goto L_0x0155
            android.content.res.TypedArray r0 = r8.obtainStyledAttributes(r0, r2)
            int r2 = (int) r4
            r0.getDimensionPixelSize(r6, r2)     // Catch:{ all -> 0x014b }
            android.content.res.ColorStateList r2 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.HISPj7KHQ7(r8, r0, r5)     // Catch:{ all -> 0x014b }
            if (r2 == 0) goto L_0x014d
            android.content.res.ColorStateList r3 = r11.o0000OoO     // Catch:{ all -> 0x014b }
            int r3 = r3.getDefaultColor()     // Catch:{ all -> 0x014b }
            r4 = 16842913(0x10100a1, float:2.369401E-38)
            int[] r4 = new int[]{r4}     // Catch:{ all -> 0x014b }
            int r9 = r2.getDefaultColor()     // Catch:{ all -> 0x014b }
            int r2 = r2.getColorForState(r4, r9)     // Catch:{ all -> 0x014b }
            android.content.res.ColorStateList r2 = OooO0OO(r3, r2)     // Catch:{ all -> 0x014b }
            r11.o0000OoO = r2     // Catch:{ all -> 0x014b }
            goto L_0x014d
        L_0x014b:
            r12 = move-exception
            goto L_0x0151
        L_0x014d:
            r0.recycle()
            goto L_0x0155
        L_0x0151:
            r0.recycle()
            throw r12
        L_0x0155:
            r0 = 25
            boolean r2 = r13.hasValue(r0)
            if (r2 == 0) goto L_0x0163
            android.content.res.ColorStateList r0 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.HISPj7KHQ7(r8, r13, r0)
            r11.o0000OoO = r0
        L_0x0163:
            r0 = 23
            boolean r2 = r13.hasValue(r0)
            if (r2 == 0) goto L_0x017b
            int r0 = r13.getColor(r0, r6)
            android.content.res.ColorStateList r2 = r11.o0000OoO
            int r2 = r2.getDefaultColor()
            android.content.res.ColorStateList r0 = OooO0OO(r2, r0)
            r11.o0000OoO = r0
        L_0x017b:
            android.content.res.ColorStateList r0 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.HISPj7KHQ7(r8, r13, r5)
            r11.o0000o0 = r0
            r0 = 4
            int r0 = r13.getInt(r0, r12)
            r2 = 0
            android.graphics.PorterDuff$Mode r0 = oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOo0O(r0, r2)
            r11.o0000o = r0
            r0 = 21
            android.content.res.ColorStateList r0 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.HISPj7KHQ7(r8, r13, r0)
            r11.o0000o0O = r0
            r0 = 6
            r2 = 300(0x12c, float:4.2E-43)
            int r0 = r13.getInt(r0, r2)
            r11.o000 = r0
            oOOO0O0O.o000oooO.Wja3o2vx62 r0 = oOOO0O0O.o0OoO0.C5010HISPj7KHQ7.Wja3o2vx62
            r2 = 2130969586(0x7f0403f2, float:1.7547858E38)
            android.animation.TimeInterpolator r0 = oOOO0O0O.o0ooOOoo.C5654OooO0O0.DxDJysLV5r(r8, r2, r0)
            r11.tabIndicatorTimeInterpolator = r0
            r0 = 14
            int r0 = r13.getDimensionPixelSize(r0, r12)
            r11.requestedTabMinWidth = r0
            r0 = 13
            int r12 = r13.getDimensionPixelSize(r0, r12)
            r11.requestedTabMaxWidth = r12
            int r12 = r13.getResourceId(r6, r6)
            r11.o0000oOo = r12
            int r12 = r13.getDimensionPixelSize(r1, r6)
            r11.contentInsetStart = r12
            r12 = 15
            int r12 = r13.getInt(r12, r1)
            r11.o000OoO = r12
            r12 = 2
            int r12 = r13.getInt(r12, r6)
            r11.o0000ooO = r12
            boolean r12 = r13.getBoolean(r7, r6)
            r11.o000O0o = r12
            r12 = 26
            boolean r12 = r13.getBoolean(r12, r6)
            r11.o000O00 = r12
            r13.recycle()
            android.content.res.Resources r12 = r11.getResources()
            r13 = 2131166152(0x7f0703c8, float:1.7946541E38)
            int r13 = r12.getDimensionPixelSize(r13)
            float r13 = (float) r13
            r11.o0000oOO = r13
            r13 = 2131166150(0x7f0703c6, float:1.7946537E38)
            int r12 = r12.getDimensionPixelSize(r13)
            r11.scrollableTabMinWidth = r12
            r11.OooO00o()
            return
        L_0x0200:
            r12 = move-exception
            r3.recycle()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public static ColorStateList OooO0OO(int i, int i2) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i2, i});
    }

    private int getDefaultHeight() {
        int size = this.tabs.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            C5588OooO00o oooO00o = this.tabs.get(i);
            if (oooO00o == null || oooO00o.R7N8DF4OVS() == null || TextUtils.isEmpty(oooO00o.OyIbF7L6XB())) {
                i++;
            } else if (!this.o000O0o) {
                return 72;
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i = this.requestedTabMinWidth;
        if (i != -1) {
            return i;
        }
        int i2 = this.o000OoO;
        if (i2 == 0 || i2 == 2) {
            return this.scrollableTabMinWidth;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.o0000OO.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i) {
        C5596OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
        int childCount = oyIbF7L6XB.getChildCount();
        if (i < childCount) {
            int i2 = 0;
            while (i2 < childCount) {
                View childAt = oyIbF7L6XB.getChildAt(i2);
                boolean z = true;
                if ((i2 != i || childAt.isSelected()) && (i2 == i || !childAt.isSelected())) {
                    childAt.setSelected(i2 == i);
                    if (i2 != i) {
                        z = false;
                    }
                    childAt.setActivated(z);
                } else {
                    childAt.setSelected(i2 == i);
                    if (i2 != i) {
                        z = false;
                    }
                    childAt.setActivated(z);
                    if (childAt instanceof C5591OooO0Oo) {
                        ((C5591OooO0Oo) childAt).OyIbF7L6XB();
                    }
                }
                i2++;
            }
        }
    }

    public final void OooO(C5597R7N8DF4OVS r7n8df4ovs) {
        this.selectedListeners.remove(r7n8df4ovs);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003a, code lost:
        if (r0 != 2) goto L_0x004c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO00o() {
        /*
            r5 = this;
            int r0 = r5.o000OoO
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L_0x000b
            if (r0 != r1) goto L_0x0009
            goto L_0x000b
        L_0x0009:
            r0 = r2
            goto L_0x0014
        L_0x000b:
            int r0 = r5.contentInsetStart
            int r3 = r5.o0000OOO
            int r0 = r0 - r3
            int r0 = java.lang.Math.max(r2, r0)
        L_0x0014:
            int r3 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            oOOO0O0O.o0oOO0Oo.OyIbF7L6XB r3 = r5.o0000OO
            r3.setPaddingRelative(r0, r2, r2, r2)
            int r0 = r5.o000OoO
            java.lang.String r2 = "TabLayout"
            r4 = 1
            if (r0 == 0) goto L_0x0034
            if (r0 == r4) goto L_0x0027
            if (r0 == r1) goto L_0x0027
            goto L_0x004c
        L_0x0027:
            int r0 = r5.o0000ooO
            if (r0 != r1) goto L_0x0030
            java.lang.String r0 = "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead"
            android.util.Log.w(r2, r0)
        L_0x0030:
            r3.setGravity(r4)
            goto L_0x004c
        L_0x0034:
            int r0 = r5.o0000ooO
            if (r0 == 0) goto L_0x0041
            if (r0 == r4) goto L_0x003d
            if (r0 == r1) goto L_0x0046
            goto L_0x004c
        L_0x003d:
            r3.setGravity(r4)
            goto L_0x004c
        L_0x0041:
            java.lang.String r0 = "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead"
            android.util.Log.w(r2, r0)
        L_0x0046:
            r0 = 8388611(0x800003, float:1.1754948E-38)
            r3.setGravity(r0)
        L_0x004c:
            r5.OooOOO(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.OooO00o():void");
    }

    public final int OooO0O0(float f, int i) {
        C5596OyIbF7L6XB oyIbF7L6XB;
        View childAt;
        int i2 = this.o000OoO;
        int i3 = 0;
        if ((i2 != 0 && i2 != 2) || (childAt = oyIbF7L6XB.getChildAt(i)) == null) {
            return 0;
        }
        int i4 = i + 1;
        View childAt2 = i4 < oyIbF7L6XB.getChildCount() ? (oyIbF7L6XB = this.o0000OO).getChildAt(i4) : null;
        int width = childAt.getWidth();
        if (childAt2 != null) {
            i3 = childAt2.getWidth();
        }
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i5 = (int) (((float) (width + i3)) * 0.5f * f);
        int i6 = C1550OoooOo0.HISPj7KHQ7;
        return getLayoutDirection() == 0 ? left + i5 : left - i5;
    }

    public final void OooO0Oo() {
        if (this.scrollAnimator == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.scrollAnimator = valueAnimator;
            valueAnimator.setInterpolator(this.tabIndicatorTimeInterpolator);
            this.scrollAnimator.setDuration((long) this.o000);
            this.scrollAnimator.addUpdateListener(new C5585DxDJysLV5r(this, 0));
        }
    }

    public final C5588OooO00o OooO0o() {
        C5588OooO00o oooO00o = (C5588OooO00o) tabPool.Wja3o2vx62();
        if (oooO00o == null) {
            oooO00o = new C5588OooO00o();
        }
        oooO00o.HISPj7KHQ7 = this;
        C1502DxDJysLV5r dxDJysLV5r = this.tabViewPool;
        C5591OooO0Oo oooO0Oo = dxDJysLV5r != null ? (C5591OooO0Oo) dxDJysLV5r.Wja3o2vx62() : null;
        if (oooO0Oo == null) {
            oooO0Oo = new C5591OooO0Oo(this, getContext());
        }
        oooO0Oo.setTab(oooO00o);
        oooO0Oo.setFocusable(true);
        oooO0Oo.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(oooO00o.contentDesc)) {
            oooO0Oo.setContentDescription(oooO00o.text);
        } else {
            oooO0Oo.setContentDescription(oooO00o.contentDesc);
        }
        oooO00o.Wja3o2vx62 = oooO0Oo;
        if (oooO00o.id != -1) {
            oooO00o.Wja3o2vx62.setId(oooO00o.id);
        }
        return oooO00o;
    }

    public final C5588OooO00o OooO0o0(int i) {
        if (i < 0 || i >= getTabCount()) {
            return null;
        }
        return this.tabs.get(i);
    }

    public final void OooO0oO() {
        int currentItem;
        OooO0oo();
        PagerAdapter pagerAdapter2 = this.pagerAdapter;
        if (pagerAdapter2 != null) {
            int count = pagerAdapter2.getCount();
            for (int i = 0; i < count; i++) {
                C5588OooO00o OooO0o = OooO0o();
                OooO0o.OooO0o0(this.pagerAdapter.getPageTitle(i));
                SJowARcXwM(OooO0o, false);
            }
            ViewPager viewPager = this.o000O00O;
            if (viewPager != null && count > 0 && (currentItem = viewPager.getCurrentItem()) != getSelectedTabPosition() && currentItem < getTabCount()) {
                OooOO0(OooO0o0(currentItem), true);
            }
        }
    }

    public final void OooO0oo() {
        C5596OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
        int childCount = oyIbF7L6XB.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                break;
            }
            C5591OooO0Oo oooO0Oo = (C5591OooO0Oo) oyIbF7L6XB.getChildAt(childCount);
            oyIbF7L6XB.removeViewAt(childCount);
            if (oooO0Oo != null) {
                oooO0Oo.setTab((C5588OooO00o) null);
                oooO0Oo.setSelected(false);
                this.tabViewPool.HISPj7KHQ7(oooO0Oo);
            }
            requestLayout();
        }
        Iterator<C5588OooO00o> it2 = this.tabs.iterator();
        while (it2.hasNext()) {
            C5588OooO00o next = it2.next();
            it2.remove();
            next.OooO0O0();
            tabPool.HISPj7KHQ7(next);
        }
        this.selectedTab = null;
    }

    public final void OooOO0(C5588OooO00o oooO00o, boolean z) {
        C5588OooO00o oooO00o2 = this.selectedTab;
        if (oooO00o2 != oooO00o) {
            int cWbN6pumKk = oooO00o != null ? oooO00o.cWbN6pumKk() : -1;
            if (z) {
                if ((oooO00o2 == null || oooO00o2.cWbN6pumKk() == -1) && cWbN6pumKk != -1) {
                    OooOO0o(cWbN6pumKk, 0.0f, true, true, true);
                } else {
                    OyIbF7L6XB(cWbN6pumKk);
                }
                if (cWbN6pumKk != -1) {
                    setSelectedTabView(cWbN6pumKk);
                }
            }
            this.selectedTab = oooO00o;
            if (!(oooO00o2 == null || oooO00o2.HISPj7KHQ7 == null)) {
                for (int size = this.selectedListeners.size() - 1; size >= 0; size--) {
                    this.selectedListeners.get(size).eyd3OXAZgV(oooO00o2);
                }
            }
            if (oooO00o != null) {
                for (int size2 = this.selectedListeners.size() - 1; size2 >= 0; size2--) {
                    this.selectedListeners.get(size2).HISPj7KHQ7(oooO00o);
                }
            }
        } else if (oooO00o2 != null) {
            for (int size3 = this.selectedListeners.size() - 1; size3 >= 0; size3--) {
                this.selectedListeners.get(size3).Wja3o2vx62(oooO00o);
            }
            OyIbF7L6XB(oooO00o.cWbN6pumKk());
        }
    }

    public final void OooOO0O(PagerAdapter pagerAdapter2, boolean z) {
        DataSetObserver dataSetObserver;
        PagerAdapter pagerAdapter3 = this.pagerAdapter;
        if (!(pagerAdapter3 == null || (dataSetObserver = this.pagerAdapterObserver) == null)) {
            pagerAdapter3.unregisterDataSetObserver(dataSetObserver);
        }
        this.pagerAdapter = pagerAdapter2;
        if (z && pagerAdapter2 != null) {
            if (this.pagerAdapterObserver == null) {
                this.pagerAdapterObserver = new C0540OoooO(this, 2);
            }
            pagerAdapter2.registerDataSetObserver(this.pagerAdapterObserver);
        }
        OooO0oO();
    }

    public final void OooOO0o(int i, float f, boolean z, boolean z2, boolean z3) {
        float f2 = ((float) i) + f;
        int round = Math.round(f2);
        if (round >= 0) {
            C5596OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
            if (round < oyIbF7L6XB.getChildCount()) {
                if (z2) {
                    oyIbF7L6XB.o0000OO.o0000OO0 = Math.round(f2);
                    ValueAnimator valueAnimator = oyIbF7L6XB.o0000OO0;
                    if (valueAnimator != null && valueAnimator.isRunning()) {
                        oyIbF7L6XB.o0000OO0.cancel();
                    }
                    oyIbF7L6XB.eyd3OXAZgV(oyIbF7L6XB.getChildAt(i), oyIbF7L6XB.getChildAt(i + 1), f);
                }
                ValueAnimator valueAnimator2 = this.scrollAnimator;
                if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                    this.scrollAnimator.cancel();
                }
                int OooO0O0 = OooO0O0(f, i);
                int scrollX = getScrollX();
                boolean z4 = (i < getSelectedTabPosition() && OooO0O0 >= scrollX) || (i > getSelectedTabPosition() && OooO0O0 <= scrollX) || i == getSelectedTabPosition();
                int i2 = C1550OoooOo0.HISPj7KHQ7;
                if (getLayoutDirection() == 1) {
                    z4 = (i < getSelectedTabPosition() && OooO0O0 <= scrollX) || (i > getSelectedTabPosition() && OooO0O0 >= scrollX) || i == getSelectedTabPosition();
                }
                if (z4 || this.viewPagerScrollState == 1 || z3) {
                    if (i < 0) {
                        OooO0O0 = 0;
                    }
                    scrollTo(OooO0O0, 0);
                }
                if (z) {
                    setSelectedTabView(round);
                }
            }
        }
    }

    public final void OooOOO(boolean z) {
        int i = 0;
        while (true) {
            C5596OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
            if (i < oyIbF7L6XB.getChildCount()) {
                View childAt = oyIbF7L6XB.getChildAt(i);
                childAt.setMinimumWidth(getTabMinWidth());
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                if (this.o000OoO == 1 && this.o0000ooO == 0) {
                    layoutParams.width = 0;
                    layoutParams.weight = 1.0f;
                } else {
                    layoutParams.width = -2;
                    layoutParams.weight = 0.0f;
                }
                if (z) {
                    childAt.requestLayout();
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void OooOOO0(ViewPager viewPager, boolean z) {
        ViewPager viewPager2 = this.o000O00O;
        if (viewPager2 != null) {
            C5589OooO0O0 oooO0O0 = this.pageChangeListener;
            if (oooO0O0 != null) {
                viewPager2.removeOnPageChangeListener(oooO0O0);
            }
            C5584BsUTWEAMAI bsUTWEAMAI = this.adapterChangeListener;
            if (bsUTWEAMAI != null) {
                this.o000O00O.removeOnAdapterChangeListener(bsUTWEAMAI);
            }
        }
        C5597R7N8DF4OVS r7n8df4ovs = this.currentVpSelectedListener;
        if (r7n8df4ovs != null) {
            OooO(r7n8df4ovs);
            this.currentVpSelectedListener = null;
        }
        if (viewPager != null) {
            this.o000O00O = viewPager;
            if (this.pageChangeListener == null) {
                this.pageChangeListener = new C5589OooO0O0(this);
            }
            this.pageChangeListener.HISPj7KHQ7();
            viewPager.addOnPageChangeListener(this.pageChangeListener);
            C5593OooO0o0 oooO0o0 = new C5593OooO0o0(viewPager);
            this.currentVpSelectedListener = oooO0o0;
            cWbN6pumKk(oooO0o0);
            PagerAdapter adapter = viewPager.getAdapter();
            if (adapter != null) {
                OooOO0O(adapter, true);
            }
            if (this.adapterChangeListener == null) {
                this.adapterChangeListener = new C5584BsUTWEAMAI(this);
            }
            this.adapterChangeListener.Wja3o2vx62();
            viewPager.addOnAdapterChangeListener(this.adapterChangeListener);
            OooOO0o(viewPager.getCurrentItem(), 0.0f, true, true, true);
        } else {
            this.o000O00O = null;
            OooOO0O((PagerAdapter) null, false);
        }
        this.setupViewPagerImplicitly = z;
    }

    public final void OooOOOO(int i) {
        this.viewPagerScrollState = i;
    }

    public final void OyIbF7L6XB(int i) {
        if (i != -1) {
            if (getWindowToken() != null) {
                int i2 = C1550OoooOo0.HISPj7KHQ7;
                if (isLaidOut()) {
                    C5596OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
                    int childCount = oyIbF7L6XB.getChildCount();
                    int i3 = 0;
                    while (i3 < childCount) {
                        if (oyIbF7L6XB.getChildAt(i3).getWidth() > 0) {
                            i3++;
                        }
                    }
                    int scrollX = getScrollX();
                    int OooO0O0 = OooO0O0(0.0f, i);
                    if (scrollX != OooO0O0) {
                        OooO0Oo();
                        this.scrollAnimator.setIntValues(new int[]{scrollX, OooO0O0});
                        this.scrollAnimator.start();
                    }
                    ValueAnimator valueAnimator = oyIbF7L6XB.o0000OO0;
                    if (!(valueAnimator == null || !valueAnimator.isRunning() || oyIbF7L6XB.o0000OO.o0000OO0 == i)) {
                        oyIbF7L6XB.o0000OO0.cancel();
                    }
                    oyIbF7L6XB.DxDJysLV5r(i, this.o000, true);
                    return;
                }
            }
            OooOO0o(i, 0.0f, true, true, true);
        }
    }

    public final void SJowARcXwM(C5588OooO00o oooO00o, boolean z) {
        int size = this.tabs.size();
        if (oooO00o.HISPj7KHQ7 == this) {
            oooO00o.OooO0Oo(size);
            this.tabs.add(size, oooO00o);
            int size2 = this.tabs.size();
            int i = -1;
            for (int i2 = size + 1; i2 < size2; i2++) {
                if (this.tabs.get(i2).cWbN6pumKk() == this.o0000OO0) {
                    i = i2;
                }
                this.tabs.get(i2).OooO0Oo(i2);
            }
            this.o0000OO0 = i;
            C5591OooO0Oo oooO0Oo = oooO00o.Wja3o2vx62;
            oooO0Oo.setSelected(false);
            oooO0Oo.setActivated(false);
            int cWbN6pumKk = oooO00o.cWbN6pumKk();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
            if (this.o000OoO == 1 && this.o0000ooO == 0) {
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
            } else {
                layoutParams.width = -2;
                layoutParams.weight = 0.0f;
            }
            this.o0000OO.addView(oooO0Oo, cWbN6pumKk, layoutParams);
            if (z) {
                TabLayout tabLayout = oooO00o.HISPj7KHQ7;
                if (tabLayout != null) {
                    tabLayout.OooOO0(oooO00o, true);
                    return;
                }
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    public final void addView(View view) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    public final void cWbN6pumKk(C5597R7N8DF4OVS r7n8df4ovs) {
        if (!this.selectedListeners.contains(r7n8df4ovs)) {
            this.selectedListeners.add(r7n8df4ovs);
        }
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        C5588OooO00o oooO00o = this.selectedTab;
        if (oooO00o != null) {
            return oooO00o.cWbN6pumKk();
        }
        return -1;
    }

    public int getTabCount() {
        return this.tabs.size();
    }

    public int getTabGravity() {
        return this.o0000ooO;
    }

    @Nullable
    public ColorStateList getTabIconTint() {
        return this.o0000o0;
    }

    public int getTabIndicatorAnimationMode() {
        return this.o000Oo0;
    }

    public int getTabIndicatorGravity() {
        return this.o000O000;
    }

    public int getTabMaxWidth() {
        return this.o0000oo0;
    }

    public int getTabMode() {
        return this.o000OoO;
    }

    @Nullable
    public ColorStateList getTabRippleColor() {
        return this.o0000o0O;
    }

    @NonNull
    public Drawable getTabSelectedIndicator() {
        return this.o0000o0o;
    }

    @Nullable
    public ColorStateList getTabTextColors() {
        return this.o0000OoO;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof C5165SJowARcXwM) {
            C8259OooOO0O.o00ooo(this, (C5165SJowARcXwM) background);
        }
        if (this.o000O00O == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                OooOOO0((ViewPager) parent, true);
            }
        }
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.setupViewPagerImplicitly) {
            setupWithViewPager((ViewPager) null);
            this.setupViewPagerImplicitly = false;
        }
    }

    public final void onDraw(Canvas canvas) {
        int i = 0;
        while (true) {
            C5596OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
            if (i < oyIbF7L6XB.getChildCount()) {
                View childAt = oyIbF7L6XB.getChildAt(i);
                if (childAt instanceof C5591OooO0Oo) {
                    C5591OooO0Oo.HISPj7KHQ7((C5591OooO0Oo) childAt, canvas);
                }
                i++;
            } else {
                super.onDraw(canvas);
                return;
            }
        }
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        new R7N8DF4OVS(accessibilityNodeInfo).OooOoo(C9206OooO00o.Wja3o2vx62(1, getTabCount(), 1, false));
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return (getTabMode() == 0 || getTabMode() == 2) && super.onInterceptTouchEvent(motionEvent);
    }

    public final void onMeasure(int i, int i2) {
        int round = Math.round(C8252OooO0OO.OooO0oo(getDefaultHeight(), getContext()));
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i2 = View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + round, 1073741824);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i2) >= round) {
            getChildAt(0).setMinimumHeight(round);
        }
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) != 0) {
            int i3 = this.requestedTabMaxWidth;
            if (i3 <= 0) {
                i3 = (int) (((float) size) - C8252OooO0OO.OooO0oo(56, getContext()));
            }
            this.o0000oo0 = i3;
        }
        super.onMeasure(i, i2);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i4 = this.o000OoO;
            if (i4 != 0) {
                if (i4 == 1) {
                    if (childAt.getMeasuredWidth() == getMeasuredWidth()) {
                        return;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i2, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height));
                } else if (i4 != 2) {
                    return;
                }
            }
            if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i2, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height));
        }
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || getTabMode() == 0 || getTabMode() == 2) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof C5165SJowARcXwM) {
            ((C5165SJowARcXwM) background).OooOo00(f);
        }
    }

    public void setInlineLabel(boolean z) {
        if (this.o000O0o != z) {
            this.o000O0o = z;
            int i = 0;
            while (true) {
                C5596OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
                if (i < oyIbF7L6XB.getChildCount()) {
                    View childAt = oyIbF7L6XB.getChildAt(i);
                    if (childAt instanceof C5591OooO0Oo) {
                        ((C5591OooO0Oo) childAt).SJowARcXwM();
                    }
                    i++;
                } else {
                    OooO00o();
                    return;
                }
            }
        }
    }

    public void setInlineLabelResource(int i) {
        setInlineLabel(getResources().getBoolean(i));
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable C5600cWbN6pumKk cwbn6pumkk) {
        setOnTabSelectedListener((C5597R7N8DF4OVS) cwbn6pumkk);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        OooO0Oo();
        this.scrollAnimator.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(@Nullable Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable mutate = drawable.mutate();
        this.o0000o0o = mutate;
        int i = this.tabSelectedIndicatorColor;
        if (i != 0) {
            mutate.setTint(i);
        } else {
            mutate.setTintList((ColorStateList) null);
        }
        int i2 = this.o000O0O;
        if (i2 == -1) {
            i2 = this.o0000o0o.getIntrinsicHeight();
        }
        this.o0000OO.Wja3o2vx62(i2);
    }

    public void setSelectedTabIndicatorColor(int i) {
        this.tabSelectedIndicatorColor = i;
        Drawable drawable = this.o0000o0o;
        if (i != 0) {
            drawable.setTint(i);
        } else {
            drawable.setTintList((ColorStateList) null);
        }
        OooOOO(false);
    }

    public void setSelectedTabIndicatorGravity(int i) {
        if (this.o000O000 != i) {
            this.o000O000 = i;
            int i2 = C1550OoooOo0.HISPj7KHQ7;
            this.o0000OO.postInvalidateOnAnimation();
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i) {
        this.o000O0O = i;
        this.o0000OO.Wja3o2vx62(i);
    }

    public void setTabGravity(int i) {
        if (this.o0000ooO != i) {
            this.o0000ooO = i;
            OooO00o();
        }
    }

    public void setTabIconTint(@Nullable ColorStateList colorStateList) {
        if (this.o0000o0 != colorStateList) {
            this.o0000o0 = colorStateList;
            int size = this.tabs.size();
            for (int i = 0; i < size; i++) {
                this.tabs.get(i).OooO0o();
            }
        }
    }

    public void setTabIconTintResource(int i) {
        setTabIconTint(oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(getContext(), i));
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [java.lang.Object, oOOO0O0O.o0oOO0Oo.eyd3OXAZgV] */
    /* JADX WARNING: type inference failed for: r3v2, types: [java.lang.Object, oOOO0O0O.o0oOO0Oo.eyd3OXAZgV] */
    /* JADX WARNING: type inference failed for: r3v4, types: [java.lang.Object, oOOO0O0O.o0oOO0Oo.eyd3OXAZgV] */
    public void setTabIndicatorAnimationMode(int i) {
        this.o000Oo0 = i;
        if (i == 0) {
            this.tabIndicatorInterpolator = new Object();
        } else if (i == 1) {
            this.tabIndicatorInterpolator = new Object();
        } else if (i == 2) {
            this.tabIndicatorInterpolator = new Object();
        } else {
            throw new IllegalArgumentException(OooOOO0.DxDJysLV5r(i, " is not a valid TabIndicatorAnimationMode"));
        }
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.o000Ooo = z;
        int i = C5596OyIbF7L6XB.o0000OOO;
        C5596OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
        oyIbF7L6XB.HISPj7KHQ7(oyIbF7L6XB.o0000OO.getSelectedTabPosition());
        int i2 = C1550OoooOo0.HISPj7KHQ7;
        oyIbF7L6XB.postInvalidateOnAnimation();
    }

    public void setTabMode(int i) {
        if (i != this.o000OoO) {
            this.o000OoO = i;
            OooO00o();
        }
    }

    public void setTabRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.o0000o0O != colorStateList) {
            this.o0000o0O = colorStateList;
            int i = 0;
            while (true) {
                C5596OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
                if (i < oyIbF7L6XB.getChildCount()) {
                    View childAt = oyIbF7L6XB.getChildAt(i);
                    if (childAt instanceof C5591OooO0Oo) {
                        Context context = getContext();
                        int i2 = C5591OooO0Oo.o0000OO;
                        ((C5591OooO0Oo) childAt).cWbN6pumKk(context);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public void setTabRippleColorResource(int i) {
        setTabRippleColor(oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(getContext(), i));
    }

    public void setTabTextColors(@Nullable ColorStateList colorStateList) {
        if (this.o0000OoO != colorStateList) {
            this.o0000OoO = colorStateList;
            int size = this.tabs.size();
            for (int i = 0; i < size; i++) {
                this.tabs.get(i).OooO0o();
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(@Nullable PagerAdapter pagerAdapter2) {
        OooOO0O(pagerAdapter2, false);
    }

    public void setUnboundedRipple(boolean z) {
        if (this.o000O00 != z) {
            this.o000O00 = z;
            int i = 0;
            while (true) {
                C5596OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
                if (i < oyIbF7L6XB.getChildCount()) {
                    View childAt = oyIbF7L6XB.getChildAt(i);
                    if (childAt instanceof C5591OooO0Oo) {
                        Context context = getContext();
                        int i2 = C5591OooO0Oo.o0000OO;
                        ((C5591OooO0Oo) childAt).cWbN6pumKk(context);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public void setUnboundedRippleResource(int i) {
        setUnboundedRipple(getResources().getBoolean(i));
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager) {
        OooOOO0(viewPager, false);
    }

    public final boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    public final void addView(View view, int i) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    /* renamed from: generateLayoutParams  reason: collision with other method in class */
    public final FrameLayout.LayoutParams m258generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable C5597R7N8DF4OVS r7n8df4ovs) {
        C5597R7N8DF4OVS r7n8df4ovs2 = this.selectedListener;
        if (r7n8df4ovs2 != null) {
            OooO(r7n8df4ovs2);
        }
        this.selectedListener = r7n8df4ovs;
        if (r7n8df4ovs != null) {
            cWbN6pumKk(r7n8df4ovs);
        }
    }

    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    public void setSelectedTabIndicator(int i) {
        if (i != 0) {
            setSelectedTabIndicator(oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(getContext(), i));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }
}
