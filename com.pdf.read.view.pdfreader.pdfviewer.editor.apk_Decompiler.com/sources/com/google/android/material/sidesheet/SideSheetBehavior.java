package com.google.android.material.sidesheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import oOOO0O0O.OooO.C0385OooOo0O;
import oOOO0O0O.Oooo000.Wja3o2vx62;
import oOOO0O0O.o000OOoO.OooO0OO;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000o000.BsUTWEAMAI;
import oOOO0O0O.o000o0O0.C1602SJowARcXwM;
import oOOO0O0O.o000o0O0.C1604cWbN6pumKk;
import oOOO0O0O.o00O00o0.C1965OooOOOo;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;
import oOOO0O0O.o0OoO000.C5011HISPj7KHQ7;
import oOOO0O0O.o0OoO0o.C3459BsUTWEAMAI;
import oOOO0O0O.o0OoO0o.C3464Wja3o2vx62;
import oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV;
import oOOO0O0O.o0OoOooO.C5148OooO0OO;
import oOOO0O0O.o0OoOooO.C5165SJowARcXwM;
import oOOO0O0O.o0Ooo000.C5319BsUTWEAMAI;
import oOOO0O0O.o0Ooo000.C5320DxDJysLV5r;
import oOOO0O0O.o0Ooo000.C5322Wja3o2vx62;
import oOOO0O0O.o0Ooo000.C5323eyd3OXAZgV;
import oOOO0O0O.o0ooOOoo.C5653OooO00o;
import oOOO0O0O.o0ooOOoo.C5658Wja3o2vx62;

public class SideSheetBehavior<V extends View> extends C3464Wja3o2vx62 implements C5658Wja3o2vx62 {
    private static final int DEFAULT_ACCESSIBILITY_PANE_TITLE = 2131953224;
    private static final int DEF_STYLE_RES = 2132018381;
    private static final float HIDE_FRICTION = 0.1f;
    private static final float HIDE_THRESHOLD = 0.5f;
    private static final int NO_MAX_SIZE = -1;
    @Nullable
    private ColorStateList backgroundTint;
    @NonNull
    private final Set<Object> callbacks = new LinkedHashSet();
    /* access modifiers changed from: private */
    public int childWidth;
    private int coplanarSiblingViewId = -1;
    @Nullable
    private WeakReference<View> coplanarSiblingViewRef;
    private final C1604cWbN6pumKk dragCallback = new C5320DxDJysLV5r(this);
    /* access modifiers changed from: private */
    public boolean draggable = true;
    private float elevation;
    private float hideFriction = 0.1f;
    private boolean ignoreEvents;
    private int initialX;
    private int innerMargin;
    private int lastStableState = 5;
    @Nullable
    private C5165SJowARcXwM materialShapeDrawable;
    private float maximumVelocity;
    private int parentInnerEdge;
    private int parentWidth;
    private C5148OooO0OO shapeAppearanceModel;
    /* access modifiers changed from: private */
    public C5322Wja3o2vx62 sheetDelegate;
    @Nullable
    private C5653OooO00o sideContainerBackHelper;
    /* access modifiers changed from: private */
    public int state = 5;
    private final C5319BsUTWEAMAI stateSettlingTracker = new C5319BsUTWEAMAI(this);
    @Nullable
    private VelocityTracker velocityTracker;
    /* access modifiers changed from: private */
    @Nullable
    public C1602SJowARcXwM viewDragHelper;
    /* access modifiers changed from: private */
    @Nullable
    public WeakReference<V> viewRef;

    public SideSheetBehavior() {
    }

    public static /* synthetic */ void OooOOO(SideSheetBehavior sideSheetBehavior, ViewGroup.MarginLayoutParams marginLayoutParams, int i, View view, ValueAnimator valueAnimator) {
        sideSheetBehavior.sheetDelegate.OooO0o(marginLayoutParams, C5010HISPj7KHQ7.eyd3OXAZgV(valueAnimator.getAnimatedFraction(), i, 0));
        view.requestLayout();
    }

    public static /* synthetic */ void OooOOO0(SideSheetBehavior sideSheetBehavior, int i) {
        View view = (View) sideSheetBehavior.viewRef.get();
        if (view != null) {
            sideSheetBehavior.Oooo000(view, i, false);
        }
    }

    public static void OooOOo(SideSheetBehavior sideSheetBehavior, int i) {
        if (!sideSheetBehavior.callbacks.isEmpty()) {
            sideSheetBehavior.sheetDelegate.Wja3o2vx62(i);
            Iterator<Object> it2 = sideSheetBehavior.callbacks.iterator();
            if (it2.hasNext()) {
                C2371HISPj7KHQ7.OooOo00(it2.next());
                throw null;
            }
        }
    }

    public static int OooOo00(SideSheetBehavior sideSheetBehavior, View view, float f, float f2) {
        if (sideSheetBehavior.sheetDelegate.OooO0O0(f)) {
            return 3;
        }
        if (sideSheetBehavior.sheetDelegate.OooO0o0(view, f)) {
            if (!sideSheetBehavior.sheetDelegate.OooO0Oo(f, f2) && !sideSheetBehavior.sheetDelegate.OooO0OO(view)) {
                return 3;
            }
        } else if (f == 0.0f || Math.abs(f) <= Math.abs(f2)) {
            int left = view.getLeft();
            if (Math.abs(left - sideSheetBehavior.sheetDelegate.DxDJysLV5r()) < Math.abs(left - sideSheetBehavior.sheetDelegate.BsUTWEAMAI())) {
                return 3;
            }
        }
        return 5;
    }

    public final void DxDJysLV5r() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C5653OooO00o oooO00o = this.sideContainerBackHelper;
        if (oooO00o != null) {
            Wja3o2vx62 eyd3OXAZgV = oooO00o.eyd3OXAZgV();
            int i = 5;
            if (eyd3OXAZgV == null || Build.VERSION.SDK_INT < 34) {
                OooOoo(5);
                return;
            }
            C5653OooO00o oooO00o2 = this.sideContainerBackHelper;
            C5322Wja3o2vx62 wja3o2vx62 = this.sheetDelegate;
            if (!(wja3o2vx62 == null || wja3o2vx62.OooO00o() == 0)) {
                i = 3;
            }
            C0385OooOo0O oooOo0O = new C0385OooOo0O(this, 8);
            View OooOo = OooOo();
            C5323eyd3OXAZgV eyd3oxazgv = null;
            if (!(OooOo == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) OooOo.getLayoutParams()) == null)) {
                eyd3oxazgv = new C5323eyd3OXAZgV(this, marginLayoutParams, this.sheetDelegate.eyd3OXAZgV(marginLayoutParams), OooOo);
            }
            oooO00o2.cWbN6pumKk(eyd3OXAZgV, i, oooOo0O, eyd3oxazgv);
        }
    }

    public final void HISPj7KHQ7(Wja3o2vx62 wja3o2vx62) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C5653OooO00o oooO00o = this.sideContainerBackHelper;
        if (oooO00o != null) {
            C5322Wja3o2vx62 wja3o2vx622 = this.sheetDelegate;
            int i = 5;
            if (!(wja3o2vx622 == null || wja3o2vx622.OooO00o() == 0)) {
                i = 3;
            }
            if (oooO00o.BsUTWEAMAI(wja3o2vx62) != null) {
                oooO00o.SJowARcXwM(i, wja3o2vx62.HISPj7KHQ7(), wja3o2vx62.Wja3o2vx62() == 0);
            }
            WeakReference<V> weakReference = this.viewRef;
            if (weakReference != null && weakReference.get() != null) {
                View view = (View) this.viewRef.get();
                View OooOo = OooOo();
                if (OooOo != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) OooOo.getLayoutParams()) != null) {
                    this.sheetDelegate.OooO0o(marginLayoutParams, (int) ((view.getScaleX() * ((float) this.childWidth)) + ((float) this.innerMargin)));
                    OooOo.requestLayout();
                }
            }
        }
    }

    public final Parcelable OooO(View view) {
        return new SavedState(View.BaseSavedState.EMPTY_STATE, this);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x004b, code lost:
        r3 = r2.viewDragHelper;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooO00o(androidx.coordinatorlayout.widget.CoordinatorLayout r3, android.view.View r4, android.view.MotionEvent r5) {
        /*
            r2 = this;
            boolean r3 = r4.isShown()
            r0 = 1
            r1 = 0
            if (r3 != 0) goto L_0x000e
            java.lang.CharSequence r3 = oOOO0O0O.o000Oooo.C1550OoooOo0.BsUTWEAMAI(r4)
            if (r3 == 0) goto L_0x0058
        L_0x000e:
            boolean r3 = r2.draggable
            if (r3 == 0) goto L_0x0058
            int r3 = r5.getActionMasked()
            if (r3 != 0) goto L_0x0022
            android.view.VelocityTracker r4 = r2.velocityTracker
            if (r4 == 0) goto L_0x0022
            r4.recycle()
            r4 = 0
            r2.velocityTracker = r4
        L_0x0022:
            android.view.VelocityTracker r4 = r2.velocityTracker
            if (r4 != 0) goto L_0x002c
            android.view.VelocityTracker r4 = android.view.VelocityTracker.obtain()
            r2.velocityTracker = r4
        L_0x002c:
            android.view.VelocityTracker r4 = r2.velocityTracker
            r4.addMovement(r5)
            if (r3 == 0) goto L_0x0040
            if (r3 == r0) goto L_0x0039
            r4 = 3
            if (r3 == r4) goto L_0x0039
            goto L_0x0047
        L_0x0039:
            boolean r3 = r2.ignoreEvents
            if (r3 == 0) goto L_0x0047
            r2.ignoreEvents = r1
            return r1
        L_0x0040:
            float r3 = r5.getX()
            int r3 = (int) r3
            r2.initialX = r3
        L_0x0047:
            boolean r3 = r2.ignoreEvents
            if (r3 != 0) goto L_0x0056
            oOOO0O0O.o000o0O0.SJowARcXwM r3 = r2.viewDragHelper
            if (r3 == 0) goto L_0x0056
            boolean r3 = r3.OooOOoo(r5)
            if (r3 == 0) goto L_0x0056
            goto L_0x0057
        L_0x0056:
            r0 = r1
        L_0x0057:
            return r0
        L_0x0058:
            r2.ignoreEvents = r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.sidesheet.SideSheetBehavior.OooO00o(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX WARNING: type inference failed for: r2v20, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: type inference failed for: r2v29, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooO0O0(androidx.coordinatorlayout.widget.CoordinatorLayout r9, android.view.View r10, int r11) {
        /*
            r8 = this;
            r0 = 0
            r1 = 1
            int r2 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            boolean r2 = r9.getFitsSystemWindows()
            if (r2 == 0) goto L_0x0013
            boolean r2 = r10.getFitsSystemWindows()
            if (r2 != 0) goto L_0x0013
            r10.setFitsSystemWindows(r1)
        L_0x0013:
            java.lang.ref.WeakReference<V> r2 = r8.viewRef
            r3 = 5
            if (r2 != 0) goto L_0x0075
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            r2.<init>(r10)
            r8.viewRef = r2
            oOOO0O0O.o0ooOOoo.OooO00o r2 = new oOOO0O0O.o0ooOOoo.OooO00o
            r2.<init>(r10)
            r8.sideContainerBackHelper = r2
            oOOO0O0O.o0OoOooO.SJowARcXwM r2 = r8.materialShapeDrawable
            if (r2 == 0) goto L_0x003f
            r10.setBackground(r2)
            oOOO0O0O.o0OoOooO.SJowARcXwM r2 = r8.materialShapeDrawable
            float r4 = r8.elevation
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 != 0) goto L_0x003b
            float r4 = oOOO0O0O.o000Oooo.C1545OoooO00.BsUTWEAMAI(r10)
        L_0x003b:
            r2.OooOo00(r4)
            goto L_0x0046
        L_0x003f:
            android.content.res.ColorStateList r2 = r8.backgroundTint
            if (r2 == 0) goto L_0x0046
            oOOO0O0O.o000Oooo.C1545OoooO00.OooO00o(r10, r2)
        L_0x0046:
            int r2 = r8.state
            if (r2 != r3) goto L_0x004c
            r2 = 4
            goto L_0x004d
        L_0x004c:
            r2 = r0
        L_0x004d:
            int r4 = r10.getVisibility()
            if (r4 == r2) goto L_0x0056
            r10.setVisibility(r2)
        L_0x0056:
            r8.Oooo00O()
            int r2 = r10.getImportantForAccessibility()
            if (r2 != 0) goto L_0x0062
            r10.setImportantForAccessibility(r1)
        L_0x0062:
            java.lang.CharSequence r2 = oOOO0O0O.o000Oooo.C1550OoooOo0.BsUTWEAMAI(r10)
            if (r2 != 0) goto L_0x0075
            android.content.res.Resources r2 = r10.getResources()
            int r4 = DEFAULT_ACCESSIBILITY_PANE_TITLE
            java.lang.String r2 = r2.getString(r4)
            oOOO0O0O.o000Oooo.C1550OoooOo0.OooO0o(r10, r2)
        L_0x0075:
            android.view.ViewGroup$LayoutParams r2 = r10.getLayoutParams()
            oOOO0O0O.o0OoO0o.BsUTWEAMAI r2 = (oOOO0O0O.o0OoO0o.C3459BsUTWEAMAI) r2
            int r2 = r2.eyd3OXAZgV
            int r2 = android.view.Gravity.getAbsoluteGravity(r2, r11)
            r4 = 3
            if (r2 != r4) goto L_0x0086
            r2 = r1
            goto L_0x0087
        L_0x0086:
            r2 = r0
        L_0x0087:
            oOOO0O0O.o0Ooo000.Wja3o2vx62 r5 = r8.sheetDelegate
            if (r5 == 0) goto L_0x0091
            int r5 = r5.OooO00o()
            if (r5 == r2) goto L_0x0128
        L_0x0091:
            r5 = 0
            r6 = 0
            if (r2 != 0) goto L_0x00de
            oOOO0O0O.o0Ooo000.HISPj7KHQ7 r2 = new oOOO0O0O.o0Ooo000.HISPj7KHQ7
            r2.<init>(r8, r1)
            r8.sheetDelegate = r2
            oOOO0O0O.o0OoOooO.OooO0OO r2 = r8.shapeAppearanceModel
            if (r2 == 0) goto L_0x0128
            java.lang.ref.WeakReference<V> r2 = r8.viewRef
            if (r2 == 0) goto L_0x00bb
            java.lang.Object r2 = r2.get()
            android.view.View r2 = (android.view.View) r2
            if (r2 == 0) goto L_0x00bb
            android.view.ViewGroup$LayoutParams r7 = r2.getLayoutParams()
            boolean r7 = r7 instanceof oOOO0O0O.o0OoO0o.C3459BsUTWEAMAI
            if (r7 == 0) goto L_0x00bb
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            r5 = r2
            oOOO0O0O.o0OoO0o.BsUTWEAMAI r5 = (oOOO0O0O.o0OoO0o.C3459BsUTWEAMAI) r5
        L_0x00bb:
            if (r5 == 0) goto L_0x00c2
            int r2 = r5.rightMargin
            if (r2 <= 0) goto L_0x00c2
            goto L_0x0128
        L_0x00c2:
            oOOO0O0O.o0OoOooO.OooO0OO r2 = r8.shapeAppearanceModel
            r2.getClass()
            oOOO0O0O.o0OoOooO.OooO0O0 r5 = new oOOO0O0O.o0OoOooO.OooO0O0
            r5.<init>(r2)
            r5.OooOO0(r6)
            r5.OooO0O0(r6)
            oOOO0O0O.o0OoOooO.OooO0OO r2 = r5.HISPj7KHQ7()
            oOOO0O0O.o0OoOooO.SJowARcXwM r5 = r8.materialShapeDrawable
            if (r5 == 0) goto L_0x0128
            r5.setShapeAppearanceModel(r2)
            goto L_0x0128
        L_0x00de:
            if (r2 != r1) goto L_0x01c6
            oOOO0O0O.o0Ooo000.HISPj7KHQ7 r2 = new oOOO0O0O.o0Ooo000.HISPj7KHQ7
            r2.<init>(r8, r0)
            r8.sheetDelegate = r2
            oOOO0O0O.o0OoOooO.OooO0OO r2 = r8.shapeAppearanceModel
            if (r2 == 0) goto L_0x0128
            java.lang.ref.WeakReference<V> r2 = r8.viewRef
            if (r2 == 0) goto L_0x0106
            java.lang.Object r2 = r2.get()
            android.view.View r2 = (android.view.View) r2
            if (r2 == 0) goto L_0x0106
            android.view.ViewGroup$LayoutParams r7 = r2.getLayoutParams()
            boolean r7 = r7 instanceof oOOO0O0O.o0OoO0o.C3459BsUTWEAMAI
            if (r7 == 0) goto L_0x0106
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            r5 = r2
            oOOO0O0O.o0OoO0o.BsUTWEAMAI r5 = (oOOO0O0O.o0OoO0o.C3459BsUTWEAMAI) r5
        L_0x0106:
            if (r5 == 0) goto L_0x010d
            int r2 = r5.leftMargin
            if (r2 <= 0) goto L_0x010d
            goto L_0x0128
        L_0x010d:
            oOOO0O0O.o0OoOooO.OooO0OO r2 = r8.shapeAppearanceModel
            r2.getClass()
            oOOO0O0O.o0OoOooO.OooO0O0 r5 = new oOOO0O0O.o0OoOooO.OooO0O0
            r5.<init>(r2)
            r5.OooO0o(r6)
            r5.cWbN6pumKk(r6)
            oOOO0O0O.o0OoOooO.OooO0OO r2 = r5.HISPj7KHQ7()
            oOOO0O0O.o0OoOooO.SJowARcXwM r5 = r8.materialShapeDrawable
            if (r5 == 0) goto L_0x0128
            r5.setShapeAppearanceModel(r2)
        L_0x0128:
            oOOO0O0O.o000o0O0.SJowARcXwM r2 = r8.viewDragHelper
            if (r2 != 0) goto L_0x0139
            oOOO0O0O.o000o0O0.cWbN6pumKk r2 = r8.dragCallback
            oOOO0O0O.o000o0O0.SJowARcXwM r5 = new oOOO0O0O.o000o0O0.SJowARcXwM
            android.content.Context r6 = r9.getContext()
            r5.<init>(r6, r9, r2)
            r8.viewDragHelper = r5
        L_0x0139:
            oOOO0O0O.o0Ooo000.Wja3o2vx62 r2 = r8.sheetDelegate
            int r2 = r2.SJowARcXwM(r10)
            r9.OooO0oo(r11, r10)
            int r11 = r9.getWidth()
            r8.parentWidth = r11
            oOOO0O0O.o0Ooo000.Wja3o2vx62 r11 = r8.sheetDelegate
            int r11 = r11.OyIbF7L6XB(r9)
            r8.parentInnerEdge = r11
            int r11 = r10.getWidth()
            r8.childWidth = r11
            android.view.ViewGroup$LayoutParams r11 = r10.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r11 = (android.view.ViewGroup.MarginLayoutParams) r11
            if (r11 == 0) goto L_0x0165
            oOOO0O0O.o0Ooo000.Wja3o2vx62 r5 = r8.sheetDelegate
            int r11 = r5.HISPj7KHQ7(r11)
            goto L_0x0166
        L_0x0165:
            r11 = r0
        L_0x0166:
            r8.innerMargin = r11
            int r11 = r8.state
            if (r11 == r1) goto L_0x0190
            r5 = 2
            if (r11 == r5) goto L_0x0190
            if (r11 == r4) goto L_0x0198
            if (r11 != r3) goto L_0x017a
            oOOO0O0O.o0Ooo000.Wja3o2vx62 r11 = r8.sheetDelegate
            int r0 = r11.BsUTWEAMAI()
            goto L_0x0198
        L_0x017a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Unexpected value: "
            r10.<init>(r11)
            int r11 = r8.state
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L_0x0190:
            oOOO0O0O.o0Ooo000.Wja3o2vx62 r11 = r8.sheetDelegate
            int r11 = r11.SJowARcXwM(r10)
            int r0 = r2 - r11
        L_0x0198:
            r10.offsetLeftAndRight(r0)
            java.lang.ref.WeakReference<android.view.View> r10 = r8.coplanarSiblingViewRef
            if (r10 != 0) goto L_0x01b1
            int r10 = r8.coplanarSiblingViewId
            r11 = -1
            if (r10 == r11) goto L_0x01b1
            android.view.View r9 = r9.findViewById(r10)
            if (r9 == 0) goto L_0x01b1
            java.lang.ref.WeakReference r10 = new java.lang.ref.WeakReference
            r10.<init>(r9)
            r8.coplanarSiblingViewRef = r10
        L_0x01b1:
            java.util.Set<java.lang.Object> r9 = r8.callbacks
            java.util.Iterator r9 = r9.iterator()
        L_0x01b7:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L_0x01c5
            java.lang.Object r10 = r9.next()
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r10)
            goto L_0x01b7
        L_0x01c5:
            return r1
        L_0x01c6:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Invalid sheet edge position value: "
            java.lang.String r11 = ". Must be 0 or 1."
            java.lang.String r10 = oOOO0O0O.o000ooo0.OooOOO0.SJowARcXwM(r10, r2, r11)
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.sidesheet.SideSheetBehavior.OooO0O0(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, int):boolean");
    }

    public final boolean OooO0OO(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    public final void OooO0oo(View view, Parcelable parcelable) {
        int i = ((SavedState) parcelable).o0000OO;
        if (i == 1 || i == 2) {
            i = 5;
        }
        this.state = i;
        this.lastStableState = i;
    }

    public final boolean OooOO0o(View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker2;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.state == 1 && actionMasked == 0) {
            return true;
        }
        if (OooOooo()) {
            this.viewDragHelper.OooO(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker2 = this.velocityTracker) != null) {
            velocityTracker2.recycle();
            this.velocityTracker = null;
        }
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        this.velocityTracker.addMovement(motionEvent);
        if (OooOooo() && actionMasked == 2 && !this.ignoreEvents && OooOooo() && Math.abs(((float) this.initialX) - motionEvent.getX()) > ((float) this.viewDragHelper.OooO0o())) {
            this.viewDragHelper.Wja3o2vx62(motionEvent.getPointerId(motionEvent.getActionIndex()), view);
        }
        return !this.ignoreEvents;
    }

    public final View OooOo() {
        WeakReference<View> weakReference = this.coplanarSiblingViewRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final int OooOo0o() {
        return this.childWidth;
    }

    public final int OooOoO() {
        return this.innerMargin;
    }

    public final float OooOoO0() {
        return this.hideFriction;
    }

    public final int OooOoOO() {
        return this.parentInnerEdge;
    }

    public final void OooOoo(int i) {
        if (i == 1 || i == 2) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO0oO(new StringBuilder("STATE_"), i == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference == null || weakReference.get() == null) {
            OooOooO(i);
            return;
        }
        View view = (View) this.viewRef.get();
        OooO0OO oooO0OO = new OooO0OO(this, i, 8);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            int i2 = C1550OoooOo0.HISPj7KHQ7;
            if (view.isAttachedToWindow()) {
                view.post(oooO0OO);
                return;
            }
        }
        oooO0OO.run();
    }

    public final int OooOoo0() {
        return this.parentWidth;
    }

    public final void OooOooO(int i) {
        View view;
        if (this.state != i) {
            this.state = i;
            if (i == 3 || i == 5) {
                this.lastStableState = i;
            }
            WeakReference<V> weakReference = this.viewRef;
            if (weakReference != null && (view = (View) weakReference.get()) != null) {
                int i2 = this.state == 5 ? 4 : 0;
                if (view.getVisibility() != i2) {
                    view.setVisibility(i2);
                }
                Iterator<Object> it2 = this.callbacks.iterator();
                if (!it2.hasNext()) {
                    Oooo00O();
                } else {
                    C2371HISPj7KHQ7.OooOo00(it2.next());
                    throw null;
                }
            }
        }
    }

    public final boolean OooOooo() {
        return this.viewDragHelper != null && (this.draggable || this.state == 1);
    }

    public final void Oooo000(View view, int i, boolean z) {
        int i2;
        if (i == 3) {
            i2 = this.sheetDelegate.DxDJysLV5r();
        } else if (i == 5) {
            i2 = this.sheetDelegate.BsUTWEAMAI();
        } else {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Invalid state to get outer edge offset: "));
        }
        C1602SJowARcXwM sJowARcXwM = this.viewDragHelper;
        if (sJowARcXwM == null || (!z ? !sJowARcXwM.OooOo00(i2, view, view.getTop()) : !sJowARcXwM.OooOOo(i2, view.getTop()))) {
            OooOooO(i);
            return;
        }
        OooOooO(2);
        this.stateSettlingTracker.Wja3o2vx62(i);
    }

    public final void Oooo00O() {
        View view;
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference != null && (view = (View) weakReference.get()) != null) {
            C1550OoooOo0.OooO0O0(262144, view);
            C1550OoooOo0.SJowARcXwM(0, view);
            C1550OoooOo0.OooO0O0(1048576, view);
            C1550OoooOo0.SJowARcXwM(0, view);
            if (this.state != 5) {
                C1550OoooOo0.OooO0OO(view, BsUTWEAMAI.OooO0OO, new C1965OooOOOo(this, 5, 3));
            }
            if (this.state != 3) {
                C1550OoooOo0.OooO0OO(view, BsUTWEAMAI.OooO00o, new C1965OooOOOo(this, 3, 3));
            }
        }
    }

    public final void OyIbF7L6XB() {
        this.viewRef = null;
        this.viewDragHelper = null;
        this.sideContainerBackHelper = null;
    }

    public final void Wja3o2vx62() {
        C5653OooO00o oooO00o = this.sideContainerBackHelper;
        if (oooO00o != null) {
            oooO00o.R7N8DF4OVS();
        }
    }

    public final void cWbN6pumKk(C3459BsUTWEAMAI bsUTWEAMAI) {
        this.viewRef = null;
        this.viewDragHelper = null;
        this.sideContainerBackHelper = null;
    }

    public final void eyd3OXAZgV(Wja3o2vx62 wja3o2vx62) {
        C5653OooO00o oooO00o = this.sideContainerBackHelper;
        if (oooO00o != null) {
            oooO00o.DxDJysLV5r(wja3o2vx62);
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();
        public final int o0000OO;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.o0000OO = parcel.readInt();
        }

        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.o0000OO);
        }

        public SavedState(android.view.AbsSavedState absSavedState, SideSheetBehavior sideSheetBehavior) {
            super(absSavedState);
            this.o0000OO = sideSheetBehavior.state;
        }
    }

    public SideSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5011HISPj7KHQ7.OooOo0o);
        if (obtainStyledAttributes.hasValue(3)) {
            this.backgroundTint = C5137eyd3OXAZgV.HISPj7KHQ7(context, obtainStyledAttributes, 3);
        }
        if (obtainStyledAttributes.hasValue(6)) {
            this.shapeAppearanceModel = C5148OooO0OO.Wja3o2vx62(context, attributeSet, 0, DEF_STYLE_RES).HISPj7KHQ7();
        }
        if (obtainStyledAttributes.hasValue(5)) {
            int resourceId = obtainStyledAttributes.getResourceId(5, -1);
            this.coplanarSiblingViewId = resourceId;
            WeakReference<View> weakReference = this.coplanarSiblingViewRef;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.coplanarSiblingViewRef = null;
            WeakReference<V> weakReference2 = this.viewRef;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1) {
                    int i = C1550OoooOo0.HISPj7KHQ7;
                    if (view.isLaidOut()) {
                        view.requestLayout();
                    }
                }
            }
        }
        if (this.shapeAppearanceModel != null) {
            C5165SJowARcXwM sJowARcXwM = new C5165SJowARcXwM(this.shapeAppearanceModel);
            this.materialShapeDrawable = sJowARcXwM;
            sJowARcXwM.OooOOOO(context);
            ColorStateList colorStateList = this.backgroundTint;
            if (colorStateList != null) {
                this.materialShapeDrawable.OooOo0(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(16842801, typedValue, true);
                this.materialShapeDrawable.setTint(typedValue.data);
            }
        }
        this.elevation = obtainStyledAttributes.getDimension(2, -1.0f);
        this.draggable = obtainStyledAttributes.getBoolean(4, true);
        obtainStyledAttributes.recycle();
        this.maximumVelocity = (float) ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
