package com.google.android.material.bottomsheet;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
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
import com.artifex.mupdf.fitz.PDFWidget;
import com.moloco.sdk.internal.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.OooO.C0385OooOo0O;
import oOOO0O0O.Oooo000.Wja3o2vx62;
import oOOO0O0O.OoooO0.C0698Oooo0OO;
import oOOO0O0O.o000Oooo.C1542Oooo0oo;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000o000.BsUTWEAMAI;
import oOOO0O0O.o000o0O0.C1602SJowARcXwM;
import oOOO0O0O.o000o0O0.C1604cWbN6pumKk;
import oOOO0O0O.o000oooO.C1863Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00OoO.C2397OooOo;
import oOOO0O0O.o00OoO.C2446o00000Oo;
import oOOO0O0O.o0OOOOOo.C4022HISPj7KHQ7;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;
import oOOO0O0O.o0OoO000.C5011HISPj7KHQ7;
import oOOO0O0O.o0OoO0o.C3459BsUTWEAMAI;
import oOOO0O0O.o0OoO0o.C3464Wja3o2vx62;
import oOOO0O0O.o0OoO0o0.C5017HISPj7KHQ7;
import oOOO0O0O.o0OoO0o0.C5018OyIbF7L6XB;
import oOOO0O0O.o0OoO0o0.C5021Wja3o2vx62;
import oOOO0O0O.o0OoO0o0.C5022cWbN6pumKk;
import oOOO0O0O.o0OoO0o0.C5023eyd3OXAZgV;
import oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV;
import oOOO0O0O.o0OoOooO.C5148OooO0OO;
import oOOO0O0O.o0OoOooO.C5165SJowARcXwM;
import oOOO0O0O.o0ooOOoo.C5657SJowARcXwM;
import oOOO0O0O.o0ooOOoo.C5658Wja3o2vx62;

public class BottomSheetBehavior<V extends View> extends C3464Wja3o2vx62 implements C5658Wja3o2vx62 {
    private static final int CORNER_ANIMATION_DURATION = 500;
    private static final int DEF_STYLE_RES = 2132018231;
    private static final float HIDE_FRICTION = 0.1f;
    private static final float HIDE_THRESHOLD = 0.5f;
    private static final int INVALID_POSITION = -1;
    private static final int NO_MAX_SIZE = -1;
    private static final String TAG = "BottomSheetBehavior";
    private static final int VIEW_INDEX_BOTTOM_SHEET = 0;
    @Nullable
    private ColorStateList backgroundTint;
    @NonNull
    private final ArrayList<C5021Wja3o2vx62> callbacks = new ArrayList<>();
    private int childHeight;
    private final C1604cWbN6pumKk dragCallback = new C5017HISPj7KHQ7(this);
    /* access modifiers changed from: private */
    public boolean draggable = true;
    private boolean expandedCornersRemoved;
    /* access modifiers changed from: private */
    public boolean fitToContents = true;
    /* access modifiers changed from: private */
    public int gestureInsetBottom;
    private boolean gestureInsetBottomIgnored;
    private float hideFriction = 0.1f;
    private boolean ignoreEvents;
    @Nullable
    private Map<View, Integer> importantForAccessibilityMap;
    private int initialY = -1;
    /* access modifiers changed from: private */
    public int insetBottom;
    /* access modifiers changed from: private */
    public int insetTop;
    @Nullable
    private ValueAnimator interpolatorAnimator;
    private int lastNestedScrollDy;
    /* access modifiers changed from: private */
    public boolean marginLeftSystemWindowInsets;
    /* access modifiers changed from: private */
    public boolean marginRightSystemWindowInsets;
    /* access modifiers changed from: private */
    public boolean marginTopSystemWindowInsets;
    /* access modifiers changed from: private */
    public C5165SJowARcXwM materialShapeDrawable;
    private int maxHeight = -1;
    private int maxWidth = -1;
    private float maximumVelocity;
    private boolean nestedScrolled;
    public final SparseIntArray o000 = new SparseIntArray();
    public int o0000OO;
    public final int o0000OO0;
    public int o0000OOO;
    public final float o0000OOo = HIDE_THRESHOLD;
    public final float o0000Oo = -1.0f;
    public int o0000Oo0;
    public boolean o0000OoO;
    public int o0000o;
    public int o0000o0 = 4;
    public C1602SJowARcXwM o0000o0O;
    public int o0000o0o;
    public WeakReference o0000oO0;
    public WeakReference o0000oOO;
    public C5657SJowARcXwM o0000oOo;
    public int o0000oo0;
    public boolean o0000ooO;
    /* access modifiers changed from: private */
    public boolean paddingBottomSystemWindowInsets;
    /* access modifiers changed from: private */
    public boolean paddingLeftSystemWindowInsets;
    /* access modifiers changed from: private */
    public boolean paddingRightSystemWindowInsets;
    private boolean paddingTopSystemWindowInsets;
    /* access modifiers changed from: private */
    public int peekHeight;
    private boolean peekHeightAuto;
    private int peekHeightGestureInsetBuffer;
    private int peekHeightMin;
    private int saveFlags = 0;
    private C5148OooO0OO shapeAppearanceModelDefault;
    private boolean shouldRemoveExpandedCorners;
    /* access modifiers changed from: private */
    public int significantVelocityThreshold;
    /* access modifiers changed from: private */
    public boolean skipCollapsed;
    private final C5023eyd3OXAZgV stateSettlingTracker = new C5023eyd3OXAZgV(this);
    private boolean updateImportantForAccessibilityOnSiblings = false;
    @Nullable
    private VelocityTracker velocityTracker;

    public BottomSheetBehavior() {
    }

    public static BottomSheetBehavior Oooo0(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof C3459BsUTWEAMAI) {
            C3464Wja3o2vx62 wja3o2vx62 = ((C3459BsUTWEAMAI) layoutParams).HISPj7KHQ7;
            if (wja3o2vx62 instanceof BottomSheetBehavior) {
                return (BottomSheetBehavior) wja3o2vx62;
            }
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    public static View Oooo00o(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        int i = C1550OoooOo0.HISPj7KHQ7;
        if (C1545OoooO00.OyIbF7L6XB(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View Oooo00o = Oooo00o(viewGroup.getChildAt(i2));
                if (Oooo00o != null) {
                    return Oooo00o;
                }
            }
        }
        return null;
    }

    public static int Oooo0O0(int i, int i2, int i3, int i4) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, i2, i4);
        if (i3 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i3), 1073741824);
        }
        if (size != 0) {
            i3 = Math.min(size, i3);
        }
        return View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
    }

    public final void DxDJysLV5r() {
        int i = 5;
        C5657SJowARcXwM sJowARcXwM = this.o0000oOo;
        if (sJowARcXwM != null) {
            Wja3o2vx62 eyd3OXAZgV = sJowARcXwM.eyd3OXAZgV();
            if (eyd3OXAZgV == null || Build.VERSION.SDK_INT < 34) {
                if (!this.o0000OoO) {
                    i = 4;
                }
                OoooO(i);
            } else if (this.o0000OoO) {
                C5657SJowARcXwM sJowARcXwM2 = this.o0000oOo;
                C0385OooOo0O oooOo0O = new C0385OooOo0O(this, 5);
                View view = sJowARcXwM2.HISPj7KHQ7;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, new float[]{view.getScaleY() * ((float) view.getHeight())});
                ofFloat.setInterpolator(new C1863Wja3o2vx62());
                ofFloat.setDuration((long) C5010HISPj7KHQ7.eyd3OXAZgV(eyd3OXAZgV.HISPj7KHQ7(), sJowARcXwM2.Wja3o2vx62, sJowARcXwM2.eyd3OXAZgV));
                ofFloat.addListener(new C0385OooOo0O(sJowARcXwM2, 13));
                ofFloat.addListener(oooOo0O);
                ofFloat.start();
            } else {
                C5657SJowARcXwM sJowARcXwM3 = this.o0000oOo;
                AnimatorSet R7N8DF4OVS = sJowARcXwM3.R7N8DF4OVS();
                R7N8DF4OVS.setDuration((long) C5010HISPj7KHQ7.eyd3OXAZgV(eyd3OXAZgV.HISPj7KHQ7(), sJowARcXwM3.Wja3o2vx62, sJowARcXwM3.eyd3OXAZgV));
                R7N8DF4OVS.start();
                OoooO(4);
            }
        }
    }

    public final void HISPj7KHQ7(Wja3o2vx62 wja3o2vx62) {
        C5657SJowARcXwM sJowARcXwM = this.o0000oOo;
        if (sJowARcXwM != null && sJowARcXwM.BsUTWEAMAI(wja3o2vx62) != null) {
            sJowARcXwM.cWbN6pumKk(wja3o2vx62.HISPj7KHQ7());
        }
    }

    public final Parcelable OooO(View view) {
        return new SavedState(View.BaseSavedState.EMPTY_STATE, this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: android.view.View} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooO00o(androidx.coordinatorlayout.widget.CoordinatorLayout r10, android.view.View r11, android.view.MotionEvent r12) {
        /*
            r9 = this;
            boolean r0 = r11.isShown()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x00de
            boolean r0 = r9.draggable
            if (r0 != 0) goto L_0x000e
            goto L_0x00de
        L_0x000e:
            int r0 = r12.getActionMasked()
            r3 = 0
            r4 = -1
            if (r0 != 0) goto L_0x0023
            r9.o0000oo0 = r4
            r9.initialY = r4
            android.view.VelocityTracker r5 = r9.velocityTracker
            if (r5 == 0) goto L_0x0023
            r5.recycle()
            r9.velocityTracker = r3
        L_0x0023:
            android.view.VelocityTracker r5 = r9.velocityTracker
            if (r5 != 0) goto L_0x002d
            android.view.VelocityTracker r5 = android.view.VelocityTracker.obtain()
            r9.velocityTracker = r5
        L_0x002d:
            android.view.VelocityTracker r5 = r9.velocityTracker
            r5.addMovement(r12)
            r5 = 2
            if (r0 == 0) goto L_0x0046
            if (r0 == r2) goto L_0x003b
            r11 = 3
            if (r0 == r11) goto L_0x003b
            goto L_0x0089
        L_0x003b:
            r9.o0000ooO = r1
            r9.o0000oo0 = r4
            boolean r11 = r9.ignoreEvents
            if (r11 == 0) goto L_0x0089
            r9.ignoreEvents = r1
            return r1
        L_0x0046:
            float r6 = r12.getX()
            int r6 = (int) r6
            float r7 = r12.getY()
            int r7 = (int) r7
            r9.initialY = r7
            int r7 = r9.o0000o0
            if (r7 == r5) goto L_0x0078
            java.lang.ref.WeakReference r7 = r9.o0000oOO
            if (r7 == 0) goto L_0x0061
            java.lang.Object r7 = r7.get()
            android.view.View r7 = (android.view.View) r7
            goto L_0x0062
        L_0x0061:
            r7 = r3
        L_0x0062:
            if (r7 == 0) goto L_0x0078
            int r8 = r9.initialY
            boolean r7 = r10.OooO0o(r6, r7, r8)
            if (r7 == 0) goto L_0x0078
            int r7 = r12.getActionIndex()
            int r7 = r12.getPointerId(r7)
            r9.o0000oo0 = r7
            r9.o0000ooO = r2
        L_0x0078:
            int r7 = r9.o0000oo0
            if (r7 != r4) goto L_0x0086
            int r7 = r9.initialY
            boolean r11 = r10.OooO0o(r6, r11, r7)
            if (r11 != 0) goto L_0x0086
            r11 = r2
            goto L_0x0087
        L_0x0086:
            r11 = r1
        L_0x0087:
            r9.ignoreEvents = r11
        L_0x0089:
            boolean r11 = r9.ignoreEvents
            if (r11 != 0) goto L_0x0098
            oOOO0O0O.o000o0O0.SJowARcXwM r11 = r9.o0000o0O
            if (r11 == 0) goto L_0x0098
            boolean r11 = r11.OooOOoo(r12)
            if (r11 == 0) goto L_0x0098
            return r2
        L_0x0098:
            java.lang.ref.WeakReference r11 = r9.o0000oOO
            if (r11 == 0) goto L_0x00a3
            java.lang.Object r11 = r11.get()
            r3 = r11
            android.view.View r3 = (android.view.View) r3
        L_0x00a3:
            if (r0 != r5) goto L_0x00dd
            if (r3 == 0) goto L_0x00dd
            boolean r11 = r9.ignoreEvents
            if (r11 != 0) goto L_0x00dd
            int r11 = r9.o0000o0
            if (r11 == r2) goto L_0x00dd
            float r11 = r12.getX()
            int r11 = (int) r11
            float r0 = r12.getY()
            int r0 = (int) r0
            boolean r10 = r10.OooO0o(r11, r3, r0)
            if (r10 != 0) goto L_0x00dd
            oOOO0O0O.o000o0O0.SJowARcXwM r10 = r9.o0000o0O
            if (r10 == 0) goto L_0x00dd
            int r10 = r9.initialY
            if (r10 == r4) goto L_0x00dd
            float r10 = (float) r10
            float r11 = r12.getY()
            float r10 = r10 - r11
            float r10 = java.lang.Math.abs(r10)
            oOOO0O0O.o000o0O0.SJowARcXwM r11 = r9.o0000o0O
            int r11 = r11.OooO0o()
            float r11 = (float) r11
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 <= 0) goto L_0x00dd
            r1 = r2
        L_0x00dd:
            return r1
        L_0x00de:
            r9.ignoreEvents = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.OooO00o(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX WARNING: type inference failed for: r1v18, types: [oOOO0O0O.o00O0OoO.BsUTWEAMAI, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v20, types: [java.lang.Object, android.view.View$OnAttachStateChangeListener] */
    public final boolean OooO0O0(CoordinatorLayout coordinatorLayout, View view, int i) {
        int i2 = C1550OoooOo0.HISPj7KHQ7;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.o0000oO0 == null) {
            this.peekHeightMin = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            boolean z = Build.VERSION.SDK_INT >= 29 && !this.gestureInsetBottomIgnored && !this.peekHeightAuto;
            if (this.paddingBottomSystemWindowInsets || this.paddingLeftSystemWindowInsets || this.paddingRightSystemWindowInsets || this.marginLeftSystemWindowInsets || this.marginRightSystemWindowInsets || this.marginTopSystemWindowInsets || z) {
                eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(this, z);
                int paddingStart = view.getPaddingStart();
                view.getPaddingTop();
                int paddingEnd = view.getPaddingEnd();
                int paddingBottom = view.getPaddingBottom();
                ? obj = new Object();
                obj.HISPj7KHQ7 = paddingStart;
                obj.Wja3o2vx62 = paddingEnd;
                obj.eyd3OXAZgV = paddingBottom;
                C1545OoooO00.OooO0Oo(view, new C4022HISPj7KHQ7(1, eyd3oxazgv, obj));
                if (view.isAttachedToWindow()) {
                    C1542Oooo0oo.eyd3OXAZgV(view);
                } else {
                    view.addOnAttachStateChangeListener(new Object());
                }
            }
            C1550OoooOo0.OooO0oO(view, new C5018OyIbF7L6XB(view));
            this.o0000oO0 = new WeakReference(view);
            this.o0000oOo = new C5657SJowARcXwM(view);
            C5165SJowARcXwM sJowARcXwM = this.materialShapeDrawable;
            if (sJowARcXwM != null) {
                view.setBackground(sJowARcXwM);
                C5165SJowARcXwM sJowARcXwM2 = this.materialShapeDrawable;
                float f = this.o0000Oo;
                if (f == -1.0f) {
                    f = C1545OoooO00.BsUTWEAMAI(view);
                }
                sJowARcXwM2.OooOo00(f);
            } else {
                ColorStateList colorStateList = this.backgroundTint;
                if (colorStateList != null) {
                    C1545OoooO00.OooO00o(view, colorStateList);
                }
            }
            OoooOOo();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.o0000o0O == null) {
            this.o0000o0O = new C1602SJowARcXwM(coordinatorLayout.getContext(), coordinatorLayout, this.dragCallback);
        }
        int top = view.getTop();
        coordinatorLayout.OooO0oo(i, view);
        this.o0000o0o = coordinatorLayout.getWidth();
        this.o0000o = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.childHeight = height;
        int i3 = this.o0000o;
        int i4 = i3 - height;
        int i5 = this.insetTop;
        if (i4 < i5) {
            if (this.paddingTopSystemWindowInsets) {
                int i6 = this.maxHeight;
                if (i6 != -1) {
                    i3 = Math.min(i3, i6);
                }
                this.childHeight = i3;
            } else {
                int i7 = i3 - i5;
                int i8 = this.maxHeight;
                if (i8 != -1) {
                    i7 = Math.min(i7, i8);
                }
                this.childHeight = i7;
            }
        }
        this.o0000OO = Math.max(0, this.o0000o - this.childHeight);
        this.o0000OOO = (int) ((1.0f - this.o0000OOo) * ((float) this.o0000o));
        OooOooO();
        int i9 = this.o0000o0;
        if (i9 == 3) {
            view.offsetTopAndBottom(Oooo0OO());
        } else if (i9 == 6) {
            view.offsetTopAndBottom(this.o0000OOO);
        } else if (this.o0000OoO && i9 == 5) {
            view.offsetTopAndBottom(this.o0000o);
        } else if (i9 == 4) {
            view.offsetTopAndBottom(this.o0000Oo0);
        } else if (i9 == 1 || i9 == 2) {
            view.offsetTopAndBottom(top - view.getTop());
        }
        OoooOo0(this.o0000o0, false);
        this.o0000oOO = new WeakReference(Oooo00o(view));
        for (int i10 = 0; i10 < this.callbacks.size(); i10++) {
            this.callbacks.get(i10).HISPj7KHQ7(view);
        }
        return true;
    }

    public final boolean OooO0OO(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(Oooo0O0(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, this.maxWidth, marginLayoutParams.width), Oooo0O0(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.maxHeight, marginLayoutParams.height));
        return true;
    }

    public final boolean OooO0Oo(View view) {
        WeakReference weakReference = this.o0000oOO;
        return (weakReference == null || view != weakReference.get() || this.o0000o0 == 3) ? false : true;
    }

    public final void OooO0o(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
    }

    public final void OooO0o0(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        if (i3 != 1) {
            WeakReference weakReference = this.o0000oOO;
            if (view2 == (weakReference != null ? (View) weakReference.get() : null)) {
                int top = view.getTop();
                int i4 = top - i2;
                if (i2 > 0) {
                    if (i4 < Oooo0OO()) {
                        int Oooo0OO = top - Oooo0OO();
                        iArr[1] = Oooo0OO;
                        int i5 = -Oooo0OO;
                        int i6 = C1550OoooOo0.HISPj7KHQ7;
                        view.offsetTopAndBottom(i5);
                        OoooOO0(3);
                    } else if (this.draggable) {
                        iArr[1] = i2;
                        int i7 = C1550OoooOo0.HISPj7KHQ7;
                        view.offsetTopAndBottom(-i2);
                        OoooOO0(1);
                    } else {
                        return;
                    }
                } else if (i2 < 0 && !view2.canScrollVertically(-1)) {
                    int i8 = this.o0000Oo0;
                    if (i4 > i8 && !this.o0000OoO) {
                        int i9 = top - i8;
                        iArr[1] = i9;
                        int i10 = -i9;
                        int i11 = C1550OoooOo0.HISPj7KHQ7;
                        view.offsetTopAndBottom(i10);
                        OoooOO0(4);
                    } else if (this.draggable) {
                        iArr[1] = i2;
                        int i12 = C1550OoooOo0.HISPj7KHQ7;
                        view.offsetTopAndBottom(-i2);
                        OoooOO0(1);
                    } else {
                        return;
                    }
                }
                Oooo00O(view.getTop());
                this.lastNestedScrollDy = i2;
                this.nestedScrolled = true;
            }
        }
    }

    public final void OooO0oo(View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        int i = this.saveFlags;
        if (i != 0) {
            if (i == -1 || (i & 1) == 1) {
                this.peekHeight = savedState.o0000OOO;
            }
            if (i == -1 || (i & 2) == 2) {
                this.fitToContents = savedState.o0000OOo;
            }
            if (i == -1 || (i & 4) == 4) {
                this.o0000OoO = savedState.o0000Oo0;
            }
            if (i == -1 || (i & 8) == 8) {
                this.skipCollapsed = savedState.o0000Oo;
            }
        }
        int i2 = savedState.o0000OO;
        if (i2 == 1 || i2 == 2) {
            this.o0000o0 = 4;
        } else {
            this.o0000o0 = i2;
        }
    }

    public final boolean OooOO0(int i, View view, int i2) {
        this.lastNestedScrollDy = 0;
        this.nestedScrolled = false;
        return (i & 2) != 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0030, code lost:
        if (r4.getTop() <= r3.o0000OOO) goto L_0x00af;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0071, code lost:
        if (java.lang.Math.abs(r5 - r3.o0000OO) < java.lang.Math.abs(r5 - r3.o0000Oo0)) goto L_0x00af;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0080, code lost:
        if (r5 < java.lang.Math.abs(r5 - r3.o0000Oo0)) goto L_0x00af;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0090, code lost:
        if (java.lang.Math.abs(r5 - r2) < java.lang.Math.abs(r5 - r3.o0000Oo0)) goto L_0x00ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00ac, code lost:
        if (java.lang.Math.abs(r5 - r3.o0000OOO) < java.lang.Math.abs(r5 - r3.o0000Oo0)) goto L_0x00ae;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOO0O(android.view.View r4, android.view.View r5, int r6) {
        /*
            r3 = this;
            int r6 = r4.getTop()
            int r0 = r3.Oooo0OO()
            r1 = 3
            if (r6 != r0) goto L_0x000f
            r3.OoooOO0(r1)
            return
        L_0x000f:
            java.lang.ref.WeakReference r6 = r3.o0000oOO
            if (r6 == 0) goto L_0x00b5
            java.lang.Object r6 = r6.get()
            if (r5 != r6) goto L_0x00b5
            boolean r5 = r3.nestedScrolled
            if (r5 != 0) goto L_0x001f
            goto L_0x00b5
        L_0x001f:
            int r5 = r3.lastNestedScrollDy
            r6 = 6
            if (r5 <= 0) goto L_0x0034
            boolean r5 = r3.fitToContents
            if (r5 == 0) goto L_0x002a
            goto L_0x00af
        L_0x002a:
            int r5 = r4.getTop()
            int r0 = r3.o0000OOO
            if (r5 <= r0) goto L_0x00af
            goto L_0x00ae
        L_0x0034:
            boolean r5 = r3.o0000OoO
            if (r5 == 0) goto L_0x0055
            android.view.VelocityTracker r5 = r3.velocityTracker
            if (r5 != 0) goto L_0x003e
            r5 = 0
            goto L_0x004d
        L_0x003e:
            r0 = 1000(0x3e8, float:1.401E-42)
            float r2 = r3.maximumVelocity
            r5.computeCurrentVelocity(r0, r2)
            android.view.VelocityTracker r5 = r3.velocityTracker
            int r0 = r3.o0000oo0
            float r5 = r5.getYVelocity(r0)
        L_0x004d:
            boolean r5 = r3.o000oOoO(r4, r5)
            if (r5 == 0) goto L_0x0055
            r1 = 5
            goto L_0x00af
        L_0x0055:
            int r5 = r3.lastNestedScrollDy
            r0 = 4
            if (r5 != 0) goto L_0x0093
            int r5 = r4.getTop()
            boolean r2 = r3.fitToContents
            if (r2 == 0) goto L_0x0074
            int r6 = r3.o0000OO
            int r6 = r5 - r6
            int r6 = java.lang.Math.abs(r6)
            int r2 = r3.o0000Oo0
            int r5 = r5 - r2
            int r5 = java.lang.Math.abs(r5)
            if (r6 >= r5) goto L_0x0097
            goto L_0x00af
        L_0x0074:
            int r2 = r3.o0000OOO
            if (r5 >= r2) goto L_0x0083
            int r0 = r3.o0000Oo0
            int r0 = r5 - r0
            int r0 = java.lang.Math.abs(r0)
            if (r5 >= r0) goto L_0x00ae
            goto L_0x00af
        L_0x0083:
            int r1 = r5 - r2
            int r1 = java.lang.Math.abs(r1)
            int r2 = r3.o0000Oo0
            int r5 = r5 - r2
            int r5 = java.lang.Math.abs(r5)
            if (r1 >= r5) goto L_0x0097
            goto L_0x00ae
        L_0x0093:
            boolean r5 = r3.fitToContents
            if (r5 == 0) goto L_0x0099
        L_0x0097:
            r1 = r0
            goto L_0x00af
        L_0x0099:
            int r5 = r4.getTop()
            int r1 = r3.o0000OOO
            int r1 = r5 - r1
            int r1 = java.lang.Math.abs(r1)
            int r2 = r3.o0000Oo0
            int r5 = r5 - r2
            int r5 = java.lang.Math.abs(r5)
            if (r1 >= r5) goto L_0x0097
        L_0x00ae:
            r1 = r6
        L_0x00af:
            r5 = 0
            r3.OoooOOO(r4, r1, r5)
            r3.nestedScrolled = r5
        L_0x00b5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.OooOO0O(android.view.View, android.view.View, int):void");
    }

    public final boolean OooOO0o(View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i = this.o0000o0;
        if (i == 1 && actionMasked == 0) {
            return true;
        }
        C1602SJowARcXwM sJowARcXwM = this.o0000o0O;
        if (sJowARcXwM != null && (this.draggable || i == 1)) {
            sJowARcXwM.OooO(motionEvent);
        }
        if (actionMasked == 0) {
            this.o0000oo0 = -1;
            this.initialY = -1;
            VelocityTracker velocityTracker2 = this.velocityTracker;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.velocityTracker = null;
            }
        }
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        this.velocityTracker.addMovement(motionEvent);
        if (this.o0000o0O != null && ((this.draggable || this.o0000o0 == 1) && actionMasked == 2 && !this.ignoreEvents && Math.abs(((float) this.initialY) - motionEvent.getY()) > ((float) this.o0000o0O.OooO0o()))) {
            this.o0000o0O.Wja3o2vx62(motionEvent.getPointerId(motionEvent.getActionIndex()), view);
        }
        return !this.ignoreEvents;
    }

    public final void OooOoo(C5021Wja3o2vx62 wja3o2vx62) {
        if (!this.callbacks.contains(wja3o2vx62)) {
            this.callbacks.add(wja3o2vx62);
        }
    }

    public final void OooOooO() {
        int Oooo000 = Oooo000();
        if (this.fitToContents) {
            this.o0000Oo0 = Math.max(this.o0000o - Oooo000, this.o0000OO);
        } else {
            this.o0000Oo0 = this.o0000o - Oooo000;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0051  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final float OooOooo() {
        /*
            r5 = this;
            oOOO0O0O.o0OoOooO.SJowARcXwM r0 = r5.materialShapeDrawable
            r1 = 0
            if (r0 == 0) goto L_0x0065
            java.lang.ref.WeakReference r0 = r5.o0000oO0
            if (r0 == 0) goto L_0x0065
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto L_0x0065
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r0 < r2) goto L_0x0065
            java.lang.ref.WeakReference r0 = r5.o0000oO0
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            boolean r2 = r5.Oooo0oO()
            if (r2 == 0) goto L_0x0065
            android.view.WindowInsets r0 = r0.getRootWindowInsets()
            if (r0 == 0) goto L_0x0065
            oOOO0O0O.o0OoOooO.SJowARcXwM r2 = r5.materialShapeDrawable
            float r2 = r2.OooOO0o()
            android.view.RoundedCorner r3 = r0.getRoundedCorner(0)
            if (r3 == 0) goto L_0x0044
            int r3 = r3.getRadius()
            float r3 = (float) r3
            int r4 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r4 <= 0) goto L_0x0044
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 <= 0) goto L_0x0044
            float r3 = r3 / r2
            goto L_0x0045
        L_0x0044:
            r3 = r1
        L_0x0045:
            oOOO0O0O.o0OoOooO.SJowARcXwM r2 = r5.materialShapeDrawable
            float r2 = r2.OooOOO0()
            android.view.RoundedCorner r0 = r0.getRoundedCorner(1)
            if (r0 == 0) goto L_0x0060
            int r0 = r0.getRadius()
            float r0 = (float) r0
            int r4 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r4 <= 0) goto L_0x0060
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 <= 0) goto L_0x0060
            float r1 = r0 / r2
        L_0x0060:
            float r0 = java.lang.Math.max(r3, r1)
            return r0
        L_0x0065:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.OooOooo():float");
    }

    public final void Oooo() {
        this.draggable = false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0025, code lost:
        r0 = r3.gestureInsetBottom;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int Oooo000() {
        /*
            r3 = this;
            boolean r0 = r3.peekHeightAuto
            if (r0 == 0) goto L_0x001d
            int r0 = r3.peekHeightMin
            int r1 = r3.o0000o
            int r2 = r3.o0000o0o
            int r2 = r2 * 9
            int r2 = r2 / 16
            int r1 = r1 - r2
            int r0 = java.lang.Math.max(r0, r1)
            int r1 = r3.childHeight
            int r0 = java.lang.Math.min(r0, r1)
            int r1 = r3.insetBottom
            int r0 = r0 + r1
            return r0
        L_0x001d:
            boolean r0 = r3.gestureInsetBottomIgnored
            if (r0 != 0) goto L_0x0033
            boolean r0 = r3.paddingBottomSystemWindowInsets
            if (r0 != 0) goto L_0x0033
            int r0 = r3.gestureInsetBottom
            if (r0 <= 0) goto L_0x0033
            int r1 = r3.peekHeight
            int r2 = r3.peekHeightGestureInsetBuffer
            int r0 = r0 + r2
            int r0 = java.lang.Math.max(r1, r0)
            return r0
        L_0x0033:
            int r0 = r3.peekHeight
            int r1 = r3.insetBottom
            int r0 = r0 + r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.Oooo000():int");
    }

    public final void Oooo00O(int i) {
        View view = (View) this.o0000oO0.get();
        if (view != null && !this.callbacks.isEmpty()) {
            int i2 = this.o0000Oo0;
            if (i <= i2 && i2 != Oooo0OO()) {
                Oooo0OO();
            }
            for (int i3 = 0; i3 < this.callbacks.size(); i3++) {
                this.callbacks.get(i3).Wja3o2vx62(view);
            }
        }
    }

    public final int Oooo0OO() {
        if (this.fitToContents) {
            return this.o0000OO;
        }
        return Math.max(this.o0000OO0, this.paddingTopSystemWindowInsets ? 0 : this.insetTop);
    }

    public final int Oooo0o(int i) {
        if (i == 3) {
            return Oooo0OO();
        }
        if (i == 4) {
            return this.o0000Oo0;
        }
        if (i == 5) {
            return this.o0000o;
        }
        if (i == 6) {
            return this.o0000OOO;
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Invalid state to get top offset: "));
    }

    public final C5165SJowARcXwM Oooo0o0() {
        return this.materialShapeDrawable;
    }

    public final boolean Oooo0oO() {
        WeakReference weakReference = this.o0000oO0;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        int[] iArr = new int[2];
        ((View) this.o0000oO0.get()).getLocationOnScreen(iArr);
        return iArr[1] == 0;
    }

    public final void Oooo0oo(C5022cWbN6pumKk cwbn6pumkk) {
        this.callbacks.remove(cwbn6pumkk);
    }

    public final void OoooO(int i) {
        if (i == 1 || i == 2) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO0oO(new StringBuilder("STATE_"), i == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        } else if (this.o0000OoO || i != 5) {
            int i2 = (i != 6 || !this.fitToContents || Oooo0o(i) > this.o0000OO) ? i : 3;
            WeakReference weakReference = this.o0000oO0;
            if (weakReference == null || weakReference.get() == null) {
                OoooOO0(i);
                return;
            }
            View view = (View) this.o0000oO0.get();
            C0698Oooo0OO oooo0OO = new C0698Oooo0OO((Object) this, (Object) view, i2, 4);
            ViewParent parent = view.getParent();
            if (parent != null && parent.isLayoutRequested()) {
                int i3 = C1550OoooOo0.HISPj7KHQ7;
                if (view.isAttachedToWindow()) {
                    view.post(oooo0OO);
                    return;
                }
            }
            oooo0OO.run();
        } else {
            C2371HISPj7KHQ7.OooOOo0(i, "Cannot set state: ", TAG);
        }
    }

    public final void OoooO0(int i) {
        if (i == -1) {
            if (!this.peekHeightAuto) {
                this.peekHeightAuto = true;
            } else {
                return;
            }
        } else if (this.peekHeightAuto || this.peekHeight != i) {
            this.peekHeightAuto = false;
            this.peekHeight = Math.max(0, i);
        } else {
            return;
        }
        OoooOoo();
    }

    public final void OoooO00(boolean z) {
        if (this.o0000OoO != z) {
            this.o0000OoO = z;
            if (!z && this.o0000o0 == 5) {
                OoooO(4);
            }
            OoooOOo();
        }
    }

    public final void OoooO0O() {
        this.skipCollapsed = true;
    }

    public final void OoooOO0(int i) {
        View view;
        if (this.o0000o0 != i) {
            this.o0000o0 = i;
            if (!(i == 4 || i == 3 || i == 6)) {
                boolean z = this.o0000OoO;
            }
            WeakReference weakReference = this.o0000oO0;
            if (weakReference != null && (view = (View) weakReference.get()) != null) {
                if (i == 3) {
                    OoooOoO(true);
                } else if (i == 6 || i == 5 || i == 4) {
                    OoooOoO(false);
                }
                OoooOo0(i, true);
                for (int i2 = 0; i2 < this.callbacks.size(); i2++) {
                    this.callbacks.get(i2).eyd3OXAZgV(i, view);
                }
                OoooOOo();
            }
        }
    }

    public final void OoooOOO(View view, int i, boolean z) {
        int Oooo0o = Oooo0o(i);
        C1602SJowARcXwM sJowARcXwM = this.o0000o0O;
        if (sJowARcXwM == null || (!z ? !sJowARcXwM.OooOo00(view.getLeft(), view, Oooo0o) : !sJowARcXwM.OooOOo(view.getLeft(), Oooo0o))) {
            OoooOO0(i);
            return;
        }
        OoooOO0(2);
        OoooOo0(i, true);
        this.stateSettlingTracker.eyd3OXAZgV(i);
    }

    public final void OoooOOo() {
        View view;
        WeakReference weakReference = this.o0000oO0;
        if (weakReference != null && (view = (View) weakReference.get()) != null) {
            C1550OoooOo0.OooO0O0(PDFWidget.PDF_CH_FIELD_IS_SORT, view);
            C1550OoooOo0.SJowARcXwM(0, view);
            C1550OoooOo0.OooO0O0(262144, view);
            C1550OoooOo0.SJowARcXwM(0, view);
            C1550OoooOo0.OooO0O0(1048576, view);
            C1550OoooOo0.SJowARcXwM(0, view);
            SparseIntArray sparseIntArray = this.o000;
            int i = sparseIntArray.get(0, -1);
            if (i != -1) {
                C1550OoooOo0.OooO0O0(i, view);
                C1550OoooOo0.SJowARcXwM(0, view);
                sparseIntArray.delete(0);
            }
            int i2 = 6;
            if (!this.fitToContents && this.o0000o0 != 6) {
                sparseIntArray.put(0, C1550OoooOo0.HISPj7KHQ7(view, view.getResources().getString(R.string.bottomsheet_action_expand_halfway), new C2446o00000Oo((Object) this, 6)));
            }
            if (this.o0000OoO && this.o0000o0 != 5) {
                C1550OoooOo0.OooO0OO(view, BsUTWEAMAI.OooO0OO, new C2446o00000Oo((Object) this, 5));
            }
            int i3 = this.o0000o0;
            if (i3 == 3) {
                if (this.fitToContents) {
                    i2 = 4;
                }
                C1550OoooOo0.OooO0OO(view, BsUTWEAMAI.OooO0O0, new C2446o00000Oo((Object) this, i2));
            } else if (i3 == 4) {
                if (this.fitToContents) {
                    i2 = 3;
                }
                C1550OoooOo0.OooO0OO(view, BsUTWEAMAI.OooO00o, new C2446o00000Oo((Object) this, i2));
            } else if (i3 == 6) {
                C1550OoooOo0.OooO0OO(view, BsUTWEAMAI.OooO0O0, new C2446o00000Oo((Object) this, 4));
                C1550OoooOo0.OooO0OO(view, BsUTWEAMAI.OooO00o, new C2446o00000Oo((Object) this, 3));
            }
        }
    }

    public final void OoooOo0(int i, boolean z) {
        ValueAnimator valueAnimator;
        if (i != 2) {
            boolean z2 = this.o0000o0 == 3 && (this.shouldRemoveExpandedCorners || Oooo0oO());
            if (this.expandedCornersRemoved != z2 && this.materialShapeDrawable != null) {
                this.expandedCornersRemoved = z2;
                float f = 1.0f;
                if (!z || (valueAnimator = this.interpolatorAnimator) == null) {
                    ValueAnimator valueAnimator2 = this.interpolatorAnimator;
                    if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                        this.interpolatorAnimator.cancel();
                    }
                    C5165SJowARcXwM sJowARcXwM = this.materialShapeDrawable;
                    if (this.expandedCornersRemoved) {
                        f = OooOooo();
                    }
                    sJowARcXwM.OooOo0O(f);
                } else if (valueAnimator.isRunning()) {
                    this.interpolatorAnimator.reverse();
                } else {
                    float OooOO0 = this.materialShapeDrawable.OooOO0();
                    if (z2) {
                        f = OooOooo();
                    }
                    this.interpolatorAnimator.setFloatValues(new float[]{OooOO0, f});
                    this.interpolatorAnimator.start();
                }
            }
        }
    }

    public final void OoooOoO(boolean z) {
        Map<View, Integer> map;
        WeakReference weakReference = this.o0000oO0;
        if (weakReference != null) {
            ViewParent parent = ((View) weakReference.get()).getParent();
            if (parent instanceof CoordinatorLayout) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
                int childCount = coordinatorLayout.getChildCount();
                if (z) {
                    if (this.importantForAccessibilityMap == null) {
                        this.importantForAccessibilityMap = new HashMap(childCount);
                    } else {
                        return;
                    }
                }
                for (int i = 0; i < childCount; i++) {
                    View childAt = coordinatorLayout.getChildAt(i);
                    if (childAt != this.o0000oO0.get()) {
                        if (z) {
                            this.importantForAccessibilityMap.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                            if (this.updateImportantForAccessibilityOnSiblings) {
                                int i2 = C1550OoooOo0.HISPj7KHQ7;
                                childAt.setImportantForAccessibility(4);
                            }
                        } else if (this.updateImportantForAccessibilityOnSiblings && (map = this.importantForAccessibilityMap) != null && map.containsKey(childAt)) {
                            int intValue = this.importantForAccessibilityMap.get(childAt).intValue();
                            int i3 = C1550OoooOo0.HISPj7KHQ7;
                            childAt.setImportantForAccessibility(intValue);
                        }
                    }
                }
                if (!z) {
                    this.importantForAccessibilityMap = null;
                } else if (this.updateImportantForAccessibilityOnSiblings) {
                    ((View) this.o0000oO0.get()).sendAccessibilityEvent(8);
                }
            }
        }
    }

    public final void OoooOoo() {
        View view;
        if (this.o0000oO0 != null) {
            OooOooO();
            if (this.o0000o0 == 4 && (view = (View) this.o0000oO0.get()) != null) {
                view.requestLayout();
            }
        }
    }

    public final void OyIbF7L6XB() {
        this.o0000oO0 = null;
        this.o0000o0O = null;
        this.o0000oOo = null;
    }

    public final void Wja3o2vx62() {
        C5657SJowARcXwM sJowARcXwM = this.o0000oOo;
        if (sJowARcXwM != null && sJowARcXwM.Wja3o2vx62() != null) {
            AnimatorSet R7N8DF4OVS = sJowARcXwM.R7N8DF4OVS();
            R7N8DF4OVS.setDuration((long) sJowARcXwM.DxDJysLV5r);
            R7N8DF4OVS.start();
        }
    }

    public final void cWbN6pumKk(C3459BsUTWEAMAI bsUTWEAMAI) {
        this.o0000oO0 = null;
        this.o0000o0O = null;
        this.o0000oOo = null;
    }

    public final void eyd3OXAZgV(Wja3o2vx62 wja3o2vx62) {
        C5657SJowARcXwM sJowARcXwM = this.o0000oOo;
        if (sJowARcXwM != null) {
            sJowARcXwM.DxDJysLV5r(wja3o2vx62);
        }
    }

    public final boolean o000oOoO(View view, float f) {
        if (this.skipCollapsed) {
            return true;
        }
        if (view.getTop() < this.o0000Oo0) {
            return false;
        }
        return Math.abs(((f * this.hideFriction) + ((float) view.getTop())) - ((float) this.o0000Oo0)) / ((float) Oooo000()) > HIDE_THRESHOLD;
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();
        public final int o0000OO;
        public final int o0000OOO;
        public final boolean o0000OOo;
        public final boolean o0000Oo;
        public final boolean o0000Oo0;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.o0000OO = parcel.readInt();
            this.o0000OOO = parcel.readInt();
            boolean z = false;
            this.o0000OOo = parcel.readInt() == 1;
            this.o0000Oo0 = parcel.readInt() == 1;
            this.o0000Oo = parcel.readInt() == 1 ? true : z;
        }

        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.o0000OO);
            parcel.writeInt(this.o0000OOO);
            parcel.writeInt(this.o0000OOo ? 1 : 0);
            parcel.writeInt(this.o0000Oo0 ? 1 : 0);
            parcel.writeInt(this.o0000Oo ? 1 : 0);
        }

        public SavedState(android.view.AbsSavedState absSavedState, BottomSheetBehavior bottomSheetBehavior) {
            super(absSavedState);
            this.o0000OO = bottomSheetBehavior.o0000o0;
            this.o0000OOO = bottomSheetBehavior.peekHeight;
            this.o0000OOo = bottomSheetBehavior.fitToContents;
            this.o0000Oo0 = bottomSheetBehavior.o0000OoO;
            this.o0000Oo = bottomSheetBehavior.skipCollapsed;
        }
    }

    public BottomSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        int i;
        this.peekHeightGestureInsetBuffer = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5011HISPj7KHQ7.eyd3OXAZgV);
        int i2 = 3;
        if (obtainStyledAttributes.hasValue(3)) {
            this.backgroundTint = C5137eyd3OXAZgV.HISPj7KHQ7(context, obtainStyledAttributes, 3);
        }
        if (obtainStyledAttributes.hasValue(21)) {
            this.shapeAppearanceModelDefault = C5148OooO0OO.Wja3o2vx62(context, attributeSet, R.attr.bottomSheetStyle, DEF_STYLE_RES).HISPj7KHQ7();
        }
        if (this.shapeAppearanceModelDefault != null) {
            C5165SJowARcXwM sJowARcXwM = new C5165SJowARcXwM(this.shapeAppearanceModelDefault);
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
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{OooOooo(), 1.0f});
        this.interpolatorAnimator = ofFloat;
        ofFloat.setDuration(500);
        this.interpolatorAnimator.addUpdateListener(new C2397OooOo(this, 2));
        this.o0000Oo = obtainStyledAttributes.getDimension(2, -1.0f);
        if (obtainStyledAttributes.hasValue(0)) {
            this.maxWidth = obtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (obtainStyledAttributes.hasValue(1)) {
            this.maxHeight = obtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue peekValue = obtainStyledAttributes.peekValue(9);
        if (peekValue == null || (i = peekValue.data) != -1) {
            OoooO0(obtainStyledAttributes.getDimensionPixelSize(9, -1));
        } else {
            OoooO0(i);
        }
        OoooO00(obtainStyledAttributes.getBoolean(8, false));
        this.gestureInsetBottomIgnored = obtainStyledAttributes.getBoolean(13, false);
        boolean z = obtainStyledAttributes.getBoolean(6, true);
        if (this.fitToContents != z) {
            this.fitToContents = z;
            if (this.o0000oO0 != null) {
                OooOooO();
            }
            OoooOO0((!this.fitToContents || this.o0000o0 != 6) ? this.o0000o0 : i2);
            OoooOo0(this.o0000o0, true);
            OoooOOo();
        }
        this.skipCollapsed = obtainStyledAttributes.getBoolean(12, false);
        this.draggable = obtainStyledAttributes.getBoolean(4, true);
        this.saveFlags = obtainStyledAttributes.getInt(10, 0);
        float f = obtainStyledAttributes.getFloat(7, HIDE_THRESHOLD);
        if (f <= 0.0f || f >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.o0000OOo = f;
        if (this.o0000oO0 != null) {
            this.o0000OOO = (int) ((1.0f - f) * ((float) this.o0000o));
        }
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(5);
        if (peekValue2 == null || peekValue2.type != 16) {
            int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(5, 0);
            if (dimensionPixelOffset >= 0) {
                this.o0000OO0 = dimensionPixelOffset;
                OoooOo0(this.o0000o0, true);
            } else {
                throw new IllegalArgumentException("offset must be greater than or equal to 0");
            }
        } else {
            int i3 = peekValue2.data;
            if (i3 >= 0) {
                this.o0000OO0 = i3;
                OoooOo0(this.o0000o0, true);
            } else {
                throw new IllegalArgumentException("offset must be greater than or equal to 0");
            }
        }
        this.significantVelocityThreshold = obtainStyledAttributes.getInt(11, 500);
        this.paddingBottomSystemWindowInsets = obtainStyledAttributes.getBoolean(17, false);
        this.paddingLeftSystemWindowInsets = obtainStyledAttributes.getBoolean(18, false);
        this.paddingRightSystemWindowInsets = obtainStyledAttributes.getBoolean(19, false);
        this.paddingTopSystemWindowInsets = obtainStyledAttributes.getBoolean(20, true);
        this.marginLeftSystemWindowInsets = obtainStyledAttributes.getBoolean(14, false);
        this.marginRightSystemWindowInsets = obtainStyledAttributes.getBoolean(15, false);
        this.marginTopSystemWindowInsets = obtainStyledAttributes.getBoolean(16, false);
        this.shouldRemoveExpandedCorners = obtainStyledAttributes.getBoolean(23, true);
        obtainStyledAttributes.recycle();
        this.maximumVelocity = (float) ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
