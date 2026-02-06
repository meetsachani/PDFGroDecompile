package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.customview.view.AbsSavedState;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import oOOO0O0O.o000OO00.HISPj7KHQ7;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o000OooO.C1502DxDJysLV5r;
import oOOO0O0O.o000OooO.C1504R7N8DF4OVS;
import oOOO0O0O.o000Oooo.C1523OooOOoo;
import oOOO0O0O.o000Oooo.C1525OooOo0O;
import oOOO0O0O.o000Oooo.C1526OooOo0o;
import oOOO0O0O.o000Oooo.C1542Oooo0oo;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.OooOo00;
import oOOO0O0O.o000Oooo.oo0o0Oo;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OoO0o.C3459BsUTWEAMAI;
import oOOO0O0O.o0OoO0o.C3460DxDJysLV5r;
import oOOO0O0O.o0OoO0o.C3461HISPj7KHQ7;
import oOOO0O0O.o0OoO0o.C3462R7N8DF4OVS;
import oOOO0O0O.o0OoO0o.C3463SJowARcXwM;
import oOOO0O0O.o0OoO0o.C3464Wja3o2vx62;
import oOOO0O0O.o0OoO0o.C3465cWbN6pumKk;
import oOOO0O0O.o0OoO0o.C3466eyd3OXAZgV;

public class CoordinatorLayout extends ViewGroup implements C1523OooOOoo, OooOo00 {
    private static final int TYPE_ON_INTERCEPT = 0;
    private static final int TYPE_ON_TOUCH = 1;
    public static final String o0000OO;
    public static final Class[] o0000OOO = {Context.class, AttributeSet.class};
    public static final ThreadLocal o0000OOo = new ThreadLocal();
    public static final OyIbF7L6XB o0000Oo0 = new OyIbF7L6XB(17);
    private static final C1502DxDJysLV5r sRectPool = new C1504R7N8DF4OVS(12);
    private C1526OooOo0o mApplyWindowInsetsListener;
    private final int[] mBehaviorConsumed = new int[2];
    private View mBehaviorTouchView;
    private final C3465cWbN6pumKk mChildDag = new C3465cWbN6pumKk();
    private final List<View> mDependencySortedChildren = new ArrayList();
    private boolean mDisallowInterceptReset;
    private boolean mDrawStatusBarBackground;
    private boolean mIsAttachedToWindow;
    private int[] mKeylines;
    private oo0o0Oo mLastInsets;
    private boolean mNeedsPreDrawListener;
    private final C1525OooOo0O mNestedScrollingParentHelper = new Object();
    private View mNestedScrollingTarget;
    private final int[] mNestedScrollingV2ConsumedCompat = new int[2];
    private C3462R7N8DF4OVS mOnPreDrawListener;
    private Paint mScrimPaint;
    private Drawable mStatusBarBackground;
    private final List<View> mTempDependenciesList = new ArrayList();
    private final List<View> mTempList1 = new ArrayList();
    public ViewGroup.OnHierarchyChangeListener o0000OO0;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();
        public SparseArray o0000OO;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int readInt = parcel.readInt();
            int[] iArr = new int[readInt];
            parcel.readIntArray(iArr);
            Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
            this.o0000OO = new SparseArray(readInt);
            for (int i = 0; i < readInt; i++) {
                this.o0000OO.append(iArr[i], readParcelableArray[i]);
            }
        }

        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            SparseArray sparseArray = this.o0000OO;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = this.o0000OO.keyAt(i2);
                parcelableArr[i2] = (Parcelable) this.o0000OO.valueAt(i2);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i);
        }
    }

    static {
        Package packageR = CoordinatorLayout.class.getPackage();
        o0000OO = packageR != null ? packageR.getName() : null;
    }

    /* JADX WARNING: type inference failed for: r2v6, types: [oOOO0O0O.o000Oooo.OooOo0O, java.lang.Object] */
    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.coordinatorLayoutStyle);
        int[] iArr = HISPj7KHQ7.HISPj7KHQ7;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.coordinatorLayoutStyle, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes, R.attr.coordinatorLayoutStyle, 0);
        }
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.mKeylines = resources.getIntArray(resourceId);
            float f = resources.getDisplayMetrics().density;
            int length = this.mKeylines.length;
            for (int i = 0; i < length; i++) {
                int[] iArr2 = this.mKeylines;
                iArr2[i] = (int) (((float) iArr2[i]) * f);
            }
        }
        this.mStatusBarBackground = obtainStyledAttributes.getDrawable(1);
        obtainStyledAttributes.recycle();
        OooOOOO();
        super.setOnHierarchyChangeListener(new C3460DxDJysLV5r(this));
        int i2 = C1550OoooOo0.HISPj7KHQ7;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static void OooO0OO(int i, Rect rect, Rect rect2, C3459BsUTWEAMAI bsUTWEAMAI, int i2, int i3) {
        int i4 = bsUTWEAMAI.eyd3OXAZgV;
        if (i4 == 0) {
            i4 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i4, i);
        int i5 = bsUTWEAMAI.DxDJysLV5r;
        if ((i5 & 7) == 0) {
            i5 |= 8388611;
        }
        if ((i5 & 112) == 0) {
            i5 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i5, i);
        int i6 = absoluteGravity & 7;
        int i7 = absoluteGravity & 112;
        int i8 = absoluteGravity2 & 7;
        int i9 = absoluteGravity2 & 112;
        int width = i8 != 1 ? i8 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int height = i9 != 16 ? i9 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i6 == 1) {
            width -= i2 / 2;
        } else if (i6 != 5) {
            width -= i2;
        }
        if (i7 == 16) {
            height -= i3 / 2;
        } else if (i7 != 80) {
            height -= i3;
        }
        rect2.set(width, height, i2 + width, i3 + height);
    }

    public static C3459BsUTWEAMAI OooO0o0(View view) {
        C3459BsUTWEAMAI bsUTWEAMAI = (C3459BsUTWEAMAI) view.getLayoutParams();
        if (!bsUTWEAMAI.Wja3o2vx62) {
            if (view instanceof C3461HISPj7KHQ7) {
                C3464Wja3o2vx62 behavior = ((C3461HISPj7KHQ7) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                bsUTWEAMAI.cWbN6pumKk(behavior);
                bsUTWEAMAI.Wja3o2vx62 = true;
            } else {
                C3466eyd3OXAZgV eyd3oxazgv = null;
                for (Class cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                    eyd3oxazgv = (C3466eyd3OXAZgV) cls.getAnnotation(C3466eyd3OXAZgV.class);
                    if (eyd3oxazgv != null) {
                        break;
                    }
                }
                if (eyd3oxazgv != null) {
                    try {
                        bsUTWEAMAI.cWbN6pumKk((C3464Wja3o2vx62) eyd3oxazgv.value().getDeclaredConstructor((Class[]) null).newInstance((Object[]) null));
                    } catch (Exception e) {
                        Log.e("CoordinatorLayout", "Default behavior class " + eyd3oxazgv.value().getName() + " could not be instantiated. Did you forget a default constructor?", e);
                    }
                }
                bsUTWEAMAI.Wja3o2vx62 = true;
            }
        }
        return bsUTWEAMAI;
    }

    public static void OooOO0o(int i, View view) {
        C3459BsUTWEAMAI bsUTWEAMAI = (C3459BsUTWEAMAI) view.getLayoutParams();
        int i2 = bsUTWEAMAI.OyIbF7L6XB;
        if (i2 != i) {
            int i3 = C1550OoooOo0.HISPj7KHQ7;
            view.offsetLeftAndRight(i - i2);
            bsUTWEAMAI.OyIbF7L6XB = i;
        }
    }

    public static void OooOOO0(int i, View view) {
        C3459BsUTWEAMAI bsUTWEAMAI = (C3459BsUTWEAMAI) view.getLayoutParams();
        int i2 = bsUTWEAMAI.OooO00o;
        if (i2 != i) {
            int i3 = C1550OoooOo0.HISPj7KHQ7;
            view.offsetTopAndBottom(i - i2);
            bsUTWEAMAI.OooO00o = i;
        }
    }

    public static Rect cWbN6pumKk() {
        Rect rect = (Rect) sRectPool.Wja3o2vx62();
        return rect == null ? new Rect() : rect;
    }

    public final void BsUTWEAMAI(View view, int i, int i2, int i3, int i4, int i5) {
        DxDJysLV5r(view, i, i2, i3, i4, 0, this.mNestedScrollingV2ConsumedCompat);
    }

    public final void DxDJysLV5r(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        C3464Wja3o2vx62 wja3o2vx62;
        int childCount = getChildCount();
        boolean z = false;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() == 8) {
                int i9 = i5;
            } else {
                C3459BsUTWEAMAI bsUTWEAMAI = (C3459BsUTWEAMAI) childAt.getLayoutParams();
                if (bsUTWEAMAI.DxDJysLV5r(i5) && (wja3o2vx62 = bsUTWEAMAI.HISPj7KHQ7) != null) {
                    int[] iArr2 = this.mBehaviorConsumed;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    wja3o2vx62.OooO0o(this, childAt, i2, i3, i4, iArr2);
                    int[] iArr3 = this.mBehaviorConsumed;
                    i6 = i3 > 0 ? Math.max(i6, iArr3[0]) : Math.min(i6, iArr3[0]);
                    int[] iArr4 = this.mBehaviorConsumed;
                    i7 = i4 > 0 ? Math.max(i7, iArr4[1]) : Math.min(i7, iArr4[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iArr[0] + i6;
        iArr[1] = iArr[1] + i7;
        if (z) {
            OooO0oO(1);
        }
    }

    public final void HISPj7KHQ7(int i, View view) {
        this.mNestedScrollingParentHelper.BsUTWEAMAI(i);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            C3459BsUTWEAMAI bsUTWEAMAI = (C3459BsUTWEAMAI) childAt.getLayoutParams();
            if (bsUTWEAMAI.DxDJysLV5r(i)) {
                C3464Wja3o2vx62 wja3o2vx62 = bsUTWEAMAI.HISPj7KHQ7;
                if (wja3o2vx62 != null) {
                    wja3o2vx62.OooOO0O(childAt, view, i);
                }
                bsUTWEAMAI.OyIbF7L6XB(i, false);
                bsUTWEAMAI.BsUTWEAMAI();
            }
        }
        this.mNestedScrollingTarget = null;
    }

    public final boolean OooO(MotionEvent motionEvent, int i) {
        MotionEvent motionEvent2 = motionEvent;
        int i2 = i;
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.mTempList1;
        list.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            list.add(getChildAt(isChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i3) : i3));
        }
        OyIbF7L6XB oyIbF7L6XB = o0000Oo0;
        if (oyIbF7L6XB != null) {
            Collections.sort(list, oyIbF7L6XB);
        }
        int size = list.size();
        MotionEvent motionEvent3 = null;
        boolean z = false;
        boolean z2 = false;
        for (int i4 = 0; i4 < size; i4++) {
            View view = list.get(i4);
            C3459BsUTWEAMAI bsUTWEAMAI = (C3459BsUTWEAMAI) view.getLayoutParams();
            C3464Wja3o2vx62 wja3o2vx62 = bsUTWEAMAI.HISPj7KHQ7;
            if ((!z && !z2) || actionMasked == 0) {
                if (!z && wja3o2vx62 != null) {
                    if (i2 == 0) {
                        z = wja3o2vx62.OooO00o(this, view, motionEvent2);
                    } else if (i2 == 1) {
                        z = wja3o2vx62.OooOO0o(view, motionEvent2);
                    }
                    if (z) {
                        this.mBehaviorTouchView = view;
                    }
                }
                boolean HISPj7KHQ7 = bsUTWEAMAI.HISPj7KHQ7();
                boolean eyd3OXAZgV = bsUTWEAMAI.eyd3OXAZgV();
                z2 = eyd3OXAZgV && !HISPj7KHQ7;
                if (eyd3OXAZgV && !z2) {
                    break;
                }
            } else if (wja3o2vx62 != null) {
                if (motionEvent3 == null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    motionEvent3 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i2 == 0) {
                    wja3o2vx62.OooO00o(this, view, motionEvent3);
                } else if (i2 == 1) {
                    wja3o2vx62.OooOO0o(view, motionEvent3);
                }
            }
        }
        list.clear();
        return z;
    }

    public final void OooO00o(View view, Rect rect, boolean z) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z) {
            C3463SJowARcXwM.HISPj7KHQ7(this, view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public final List OooO0O0(View view) {
        ArrayList cWbN6pumKk = this.mChildDag.cWbN6pumKk(view);
        this.mTempDependenciesList.clear();
        if (cWbN6pumKk != null) {
            this.mTempDependenciesList.addAll(cWbN6pumKk);
        }
        return this.mTempDependenciesList;
    }

    public final int OooO0Oo(int i) {
        int[] iArr = this.mKeylines;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i);
            return 0;
        } else if (i >= 0 && i < iArr.length) {
            return iArr[i];
        } else {
            Log.e("CoordinatorLayout", "Keyline index " + i + " out of range for " + this);
            return 0;
        }
    }

    public final boolean OooO0o(int i, View view, int i2) {
        Rect cWbN6pumKk = cWbN6pumKk();
        C3463SJowARcXwM.HISPj7KHQ7(this, view, cWbN6pumKk);
        try {
            return cWbN6pumKk.contains(i, i2);
        } finally {
            cWbN6pumKk.setEmpty();
            sRectPool.HISPj7KHQ7(cWbN6pumKk);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:104:0x0298  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x02bc  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x02c5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0oO(int r24) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            int r7 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            int r7 = r23.getLayoutDirection()
            java.util.List<android.view.View> r8 = r0.mDependencySortedChildren
            int r14 = r8.size()
            android.graphics.Rect r15 = cWbN6pumKk()
            android.graphics.Rect r13 = cWbN6pumKk()
            android.graphics.Rect r12 = cWbN6pumKk()
            r10 = 0
        L_0x001d:
            if (r10 >= r14) goto L_0x030c
            java.util.List<android.view.View> r8 = r0.mDependencySortedChildren
            java.lang.Object r8 = r8.get(r10)
            r9 = r8
            android.view.View r9 = (android.view.View) r9
            android.view.ViewGroup$LayoutParams r8 = r9.getLayoutParams()
            oOOO0O0O.o0OoO0o.BsUTWEAMAI r8 = (oOOO0O0O.o0OoO0o.C3459BsUTWEAMAI) r8
            if (r1 != 0) goto L_0x0046
            int r2 = r9.getVisibility()
            r3 = 8
            if (r2 != r3) goto L_0x0046
            r4 = r1
            r2 = r7
            r20 = r10
            r6 = r12
            r5 = r14
            r3 = r15
            r10 = 0
            r11 = 3
            r14 = 1
            r15 = r13
            r13 = 5
            goto L_0x0301
        L_0x0046:
            r2 = 0
        L_0x0047:
            if (r2 >= r10) goto L_0x0102
            java.util.List<android.view.View> r3 = r0.mDependencySortedChildren
            java.lang.Object r3 = r3.get(r2)
            android.view.View r3 = (android.view.View) r3
            android.view.View r4 = r8.OooO0OO
            if (r4 != r3) goto L_0x00e0
            android.view.ViewGroup$LayoutParams r3 = r9.getLayoutParams()
            oOOO0O0O.o0OoO0o.BsUTWEAMAI r3 = (oOOO0O0O.o0OoO0o.C3459BsUTWEAMAI) r3
            android.view.View r4 = r3.OooO0O0
            if (r4 == 0) goto L_0x00e0
            android.graphics.Rect r4 = cWbN6pumKk()
            android.graphics.Rect r5 = cWbN6pumKk()
            android.graphics.Rect r6 = cWbN6pumKk()
            android.view.View r11 = r3.OooO0O0
            oOOO0O0O.o0OoO0o.C3463SJowARcXwM.HISPj7KHQ7(r0, r11, r4)
            r11 = 0
            r0.OooO00o(r9, r5, r11)
            r17 = r14
            int r14 = r9.getMeasuredWidth()
            int r1 = r9.getMeasuredHeight()
            r18 = r15
            r15 = r8
            r8 = r7
            r19 = r7
            r7 = r9
            r9 = r4
            r20 = r10
            r10 = r6
            r11 = r3
            r21 = r12
            r12 = r14
            r22 = r15
            r15 = r13
            r13 = r1
            OooO0OO(r8, r9, r10, r11, r12, r13)
            int r8 = r6.left
            int r9 = r5.left
            if (r8 != r9) goto L_0x00a3
            int r8 = r6.top
            int r9 = r5.top
            if (r8 == r9) goto L_0x00a1
            goto L_0x00a3
        L_0x00a1:
            r11 = 0
            goto L_0x00a4
        L_0x00a3:
            r11 = 1
        L_0x00a4:
            r0.SJowARcXwM(r3, r6, r14, r1)
            int r1 = r6.left
            int r8 = r5.left
            int r1 = r1 - r8
            int r8 = r6.top
            int r9 = r5.top
            int r8 = r8 - r9
            if (r1 == 0) goto L_0x00b8
            int r9 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            r7.offsetLeftAndRight(r1)
        L_0x00b8:
            if (r8 == 0) goto L_0x00bf
            int r1 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            r7.offsetTopAndBottom(r8)
        L_0x00bf:
            if (r11 == 0) goto L_0x00ca
            oOOO0O0O.o0OoO0o.Wja3o2vx62 r1 = r3.HISPj7KHQ7
            if (r1 == 0) goto L_0x00ca
            android.view.View r3 = r3.OooO0O0
            r1.SJowARcXwM(r0, r7, r3)
        L_0x00ca:
            r4.setEmpty()
            oOOO0O0O.o000OooO.DxDJysLV5r r1 = sRectPool
            r1.HISPj7KHQ7(r4)
            r5.setEmpty()
            r1.HISPj7KHQ7(r5)
            r6.setEmpty()
            r1.HISPj7KHQ7(r6)
        L_0x00de:
            r1 = 1
            goto L_0x00ef
        L_0x00e0:
            r19 = r7
            r22 = r8
            r7 = r9
            r20 = r10
            r21 = r12
            r17 = r14
            r18 = r15
            r15 = r13
            goto L_0x00de
        L_0x00ef:
            int r2 = r2 + r1
            r1 = r24
            r9 = r7
            r13 = r15
            r14 = r17
            r15 = r18
            r7 = r19
            r10 = r20
            r12 = r21
            r8 = r22
            goto L_0x0047
        L_0x0102:
            r19 = r7
            r22 = r8
            r7 = r9
            r20 = r10
            r21 = r12
            r17 = r14
            r18 = r15
            r1 = 1
            r15 = r13
            r0.OooO00o(r7, r15, r1)
            int r1 = r8.cWbN6pumKk
            if (r1 == 0) goto L_0x0175
            boolean r1 = r15.isEmpty()
            if (r1 != 0) goto L_0x0175
            int r1 = r8.cWbN6pumKk
            r2 = r19
            int r1 = android.view.Gravity.getAbsoluteGravity(r1, r2)
            r3 = r1 & 112(0x70, float:1.57E-43)
            r4 = 48
            if (r3 == r4) goto L_0x0145
            r4 = 80
            if (r3 == r4) goto L_0x0133
            r3 = r18
            goto L_0x0151
        L_0x0133:
            r3 = r18
            int r4 = r3.bottom
            int r5 = r23.getHeight()
            int r6 = r15.top
            int r5 = r5 - r6
            int r4 = java.lang.Math.max(r4, r5)
            r3.bottom = r4
            goto L_0x0151
        L_0x0145:
            r3 = r18
            int r4 = r3.top
            int r5 = r15.bottom
            int r4 = java.lang.Math.max(r4, r5)
            r3.top = r4
        L_0x0151:
            r1 = r1 & 7
            r4 = 3
            if (r1 == r4) goto L_0x016a
            r4 = 5
            if (r1 == r4) goto L_0x015a
            goto L_0x0179
        L_0x015a:
            int r1 = r3.right
            int r4 = r23.getWidth()
            int r5 = r15.left
            int r4 = r4 - r5
            int r1 = java.lang.Math.max(r1, r4)
            r3.right = r1
            goto L_0x0179
        L_0x016a:
            int r1 = r3.left
            int r4 = r15.right
            int r1 = java.lang.Math.max(r1, r4)
            r3.left = r1
            goto L_0x0179
        L_0x0175:
            r3 = r18
            r2 = r19
        L_0x0179:
            int r1 = r8.SJowARcXwM
            if (r1 == 0) goto L_0x028c
            int r1 = r7.getVisibility()
            if (r1 != 0) goto L_0x028c
            int r1 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            boolean r1 = r7.isLaidOut()
            if (r1 != 0) goto L_0x018d
            goto L_0x028c
        L_0x018d:
            int r1 = r7.getWidth()
            if (r1 <= 0) goto L_0x028c
            int r1 = r7.getHeight()
            if (r1 > 0) goto L_0x019b
            goto L_0x028c
        L_0x019b:
            android.view.ViewGroup$LayoutParams r1 = r7.getLayoutParams()
            oOOO0O0O.o0OoO0o.BsUTWEAMAI r1 = (oOOO0O0O.o0OoO0o.C3459BsUTWEAMAI) r1
            oOOO0O0O.o0OoO0o.Wja3o2vx62 r4 = r1.HISPj7KHQ7
            android.graphics.Rect r5 = cWbN6pumKk()
            android.graphics.Rect r6 = cWbN6pumKk()
            int r8 = r7.getLeft()
            int r9 = r7.getTop()
            int r10 = r7.getRight()
            int r11 = r7.getBottom()
            r6.set(r8, r9, r10, r11)
            if (r4 == 0) goto L_0x01f1
            boolean r4 = r4.BsUTWEAMAI(r5, r7)
            if (r4 == 0) goto L_0x01f1
            boolean r4 = r6.contains(r5)
            if (r4 == 0) goto L_0x01cd
            goto L_0x01f4
        L_0x01cd:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Rect should be within the child's bounds. Rect:"
            r2.<init>(r3)
            java.lang.String r3 = r5.toShortString()
            r2.append(r3)
            java.lang.String r3 = " | Bounds:"
            r2.append(r3)
            java.lang.String r3 = r6.toShortString()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x01f1:
            r5.set(r6)
        L_0x01f4:
            r6.setEmpty()
            oOOO0O0O.o000OooO.DxDJysLV5r r4 = sRectPool
            r4.HISPj7KHQ7(r6)
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L_0x020a
            r5.setEmpty()
            r4.HISPj7KHQ7(r5)
            goto L_0x028c
        L_0x020a:
            int r6 = r1.SJowARcXwM
            int r6 = android.view.Gravity.getAbsoluteGravity(r6, r2)
            r8 = 48
            r9 = r6 & 48
            if (r9 != r8) goto L_0x022a
            int r9 = r5.top
            int r10 = r1.topMargin
            int r9 = r9 - r10
            int r10 = r1.OooO00o
            int r9 = r9 - r10
            int r10 = r3.top
            if (r9 >= r10) goto L_0x022a
            int r10 = r10 - r9
            OooOOO0(r10, r7)
            r9 = 80
            r11 = 1
            goto L_0x022d
        L_0x022a:
            r9 = 80
            r11 = 0
        L_0x022d:
            r10 = r6 & 80
            if (r10 != r9) goto L_0x0247
            int r10 = r23.getHeight()
            int r12 = r5.bottom
            int r10 = r10 - r12
            int r12 = r1.bottomMargin
            int r10 = r10 - r12
            int r12 = r1.OooO00o
            int r10 = r10 + r12
            int r12 = r3.bottom
            if (r10 >= r12) goto L_0x0247
            int r10 = r10 - r12
            OooOOO0(r10, r7)
            r11 = 1
        L_0x0247:
            r10 = 0
            if (r11 != 0) goto L_0x024d
            OooOOO0(r10, r7)
        L_0x024d:
            r11 = 3
            r12 = r6 & 3
            if (r12 != r11) goto L_0x0265
            int r12 = r5.left
            int r13 = r1.leftMargin
            int r12 = r12 - r13
            int r13 = r1.OyIbF7L6XB
            int r12 = r12 - r13
            int r13 = r3.left
            if (r12 >= r13) goto L_0x0265
            int r13 = r13 - r12
            OooOO0o(r13, r7)
            r12 = 1
        L_0x0263:
            r13 = 5
            goto L_0x0267
        L_0x0265:
            r12 = r10
            goto L_0x0263
        L_0x0267:
            r6 = r6 & r13
            if (r6 != r13) goto L_0x0280
            int r6 = r23.getWidth()
            int r14 = r5.right
            int r6 = r6 - r14
            int r14 = r1.rightMargin
            int r6 = r6 - r14
            int r1 = r1.OyIbF7L6XB
            int r6 = r6 + r1
            int r1 = r3.right
            if (r6 >= r1) goto L_0x0280
            int r6 = r6 - r1
            OooOO0o(r6, r7)
            r12 = 1
        L_0x0280:
            if (r12 != 0) goto L_0x0285
            OooOO0o(r10, r7)
        L_0x0285:
            r5.setEmpty()
            r4.HISPj7KHQ7(r5)
            goto L_0x0293
        L_0x028c:
            r8 = 48
            r9 = 80
            r10 = 0
            r11 = 3
            r13 = 5
        L_0x0293:
            r1 = 2
            r4 = r24
            if (r4 == r1) goto L_0x02bc
            android.view.ViewGroup$LayoutParams r5 = r7.getLayoutParams()
            oOOO0O0O.o0OoO0o.BsUTWEAMAI r5 = (oOOO0O0O.o0OoO0o.C3459BsUTWEAMAI) r5
            android.graphics.Rect r5 = r5.OooO0Oo
            r6 = r21
            r6.set(r5)
            boolean r5 = r6.equals(r15)
            if (r5 == 0) goto L_0x02af
            r5 = r17
        L_0x02ad:
            r14 = 1
            goto L_0x0301
        L_0x02af:
            android.view.ViewGroup$LayoutParams r5 = r7.getLayoutParams()
            oOOO0O0O.o0OoO0o.BsUTWEAMAI r5 = (oOOO0O0O.o0OoO0o.C3459BsUTWEAMAI) r5
            android.graphics.Rect r5 = r5.OooO0Oo
            r5.set(r15)
        L_0x02ba:
            r5 = 1
            goto L_0x02bf
        L_0x02bc:
            r6 = r21
            goto L_0x02ba
        L_0x02bf:
            int r12 = r20 + 1
            r5 = r17
        L_0x02c3:
            if (r12 >= r5) goto L_0x02ad
            java.util.List<android.view.View> r14 = r0.mDependencySortedChildren
            java.lang.Object r14 = r14.get(r12)
            android.view.View r14 = (android.view.View) r14
            android.view.ViewGroup$LayoutParams r16 = r14.getLayoutParams()
            r8 = r16
            oOOO0O0O.o0OoO0o.BsUTWEAMAI r8 = (oOOO0O0O.o0OoO0o.C3459BsUTWEAMAI) r8
            oOOO0O0O.o0OoO0o.Wja3o2vx62 r9 = r8.HISPj7KHQ7
            if (r9 == 0) goto L_0x02ea
            boolean r16 = r9.R7N8DF4OVS(r14, r7)
            if (r16 == 0) goto L_0x02ea
            if (r4 != 0) goto L_0x02ec
            boolean r16 = r8.Wja3o2vx62()
            if (r16 == 0) goto L_0x02ec
            r8.BsUTWEAMAI()
        L_0x02ea:
            r14 = 1
            goto L_0x02fb
        L_0x02ec:
            if (r4 == r1) goto L_0x02f4
            boolean r9 = r9.SJowARcXwM(r0, r14, r7)
        L_0x02f2:
            r14 = 1
            goto L_0x02f6
        L_0x02f4:
            r9 = 1
            goto L_0x02f2
        L_0x02f6:
            if (r4 != r14) goto L_0x02fb
            r8.SJowARcXwM(r9)
        L_0x02fb:
            int r12 = r12 + r14
            r8 = 48
            r9 = 80
            goto L_0x02c3
        L_0x0301:
            int r1 = r20 + 1
            r10 = r1
            r7 = r2
            r1 = r4
            r14 = r5
            r12 = r6
            r13 = r15
            r15 = r3
            goto L_0x001d
        L_0x030c:
            r6 = r12
            r3 = r15
            r15 = r13
            r3.setEmpty()
            oOOO0O0O.o000OooO.DxDJysLV5r r1 = sRectPool
            r1.HISPj7KHQ7(r3)
            r15.setEmpty()
            r1.HISPj7KHQ7(r15)
            r6.setEmpty()
            r1.HISPj7KHQ7(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0oO(int):void");
    }

    public final void OooO0oo(int i, View view) {
        C3459BsUTWEAMAI bsUTWEAMAI = (C3459BsUTWEAMAI) view.getLayoutParams();
        View view2 = bsUTWEAMAI.OooO0O0;
        if (view2 == null && bsUTWEAMAI.R7N8DF4OVS != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        } else if (view2 != null) {
            Rect cWbN6pumKk = cWbN6pumKk();
            Rect cWbN6pumKk2 = cWbN6pumKk();
            try {
                C3463SJowARcXwM.HISPj7KHQ7(this, view2, cWbN6pumKk);
                C3459BsUTWEAMAI bsUTWEAMAI2 = (C3459BsUTWEAMAI) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                OooO0OO(i, cWbN6pumKk, cWbN6pumKk2, bsUTWEAMAI2, measuredWidth, measuredHeight);
                SJowARcXwM(bsUTWEAMAI2, cWbN6pumKk2, measuredWidth, measuredHeight);
                view.layout(cWbN6pumKk2.left, cWbN6pumKk2.top, cWbN6pumKk2.right, cWbN6pumKk2.bottom);
            } finally {
                cWbN6pumKk.setEmpty();
                C1502DxDJysLV5r dxDJysLV5r = sRectPool;
                dxDJysLV5r.HISPj7KHQ7(cWbN6pumKk);
                cWbN6pumKk2.setEmpty();
                dxDJysLV5r.HISPj7KHQ7(cWbN6pumKk2);
            }
        } else {
            int i2 = bsUTWEAMAI.BsUTWEAMAI;
            if (i2 >= 0) {
                C3459BsUTWEAMAI bsUTWEAMAI3 = (C3459BsUTWEAMAI) view.getLayoutParams();
                int i3 = bsUTWEAMAI3.eyd3OXAZgV;
                if (i3 == 0) {
                    i3 = 8388661;
                }
                int absoluteGravity = Gravity.getAbsoluteGravity(i3, i);
                int i4 = absoluteGravity & 7;
                int i5 = absoluteGravity & 112;
                int width = getWidth();
                int height = getHeight();
                int measuredWidth2 = view.getMeasuredWidth();
                int measuredHeight2 = view.getMeasuredHeight();
                if (i == 1) {
                    i2 = width - i2;
                }
                int OooO0Oo = OooO0Oo(i2) - measuredWidth2;
                if (i4 == 1) {
                    OooO0Oo += measuredWidth2 / 2;
                } else if (i4 == 5) {
                    OooO0Oo += measuredWidth2;
                }
                int i6 = i5 != 16 ? i5 != 80 ? 0 : measuredHeight2 : measuredHeight2 / 2;
                int max = Math.max(getPaddingLeft() + bsUTWEAMAI3.leftMargin, Math.min(OooO0Oo, ((width - getPaddingRight()) - measuredWidth2) - bsUTWEAMAI3.rightMargin));
                int max2 = Math.max(getPaddingTop() + bsUTWEAMAI3.topMargin, Math.min(i6, ((height - getPaddingBottom()) - measuredHeight2) - bsUTWEAMAI3.bottomMargin));
                view.layout(max, max2, measuredWidth2 + max, measuredHeight2 + max2);
                return;
            }
            C3459BsUTWEAMAI bsUTWEAMAI4 = (C3459BsUTWEAMAI) view.getLayoutParams();
            Rect cWbN6pumKk3 = cWbN6pumKk();
            cWbN6pumKk3.set(getPaddingLeft() + bsUTWEAMAI4.leftMargin, getPaddingTop() + bsUTWEAMAI4.topMargin, (getWidth() - getPaddingRight()) - bsUTWEAMAI4.rightMargin, (getHeight() - getPaddingBottom()) - bsUTWEAMAI4.bottomMargin);
            if (this.mLastInsets != null) {
                int i7 = C1550OoooOo0.HISPj7KHQ7;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    cWbN6pumKk3.left = this.mLastInsets.OooO0O0() + cWbN6pumKk3.left;
                    cWbN6pumKk3.top = this.mLastInsets.OooO0Oo() + cWbN6pumKk3.top;
                    cWbN6pumKk3.right -= this.mLastInsets.OooO0OO();
                    cWbN6pumKk3.bottom -= this.mLastInsets.OooO00o();
                }
            }
            Rect cWbN6pumKk4 = cWbN6pumKk();
            int i8 = bsUTWEAMAI4.eyd3OXAZgV;
            if ((i8 & 7) == 0) {
                i8 |= 8388611;
            }
            if ((i8 & 112) == 0) {
                i8 |= 48;
            }
            Gravity.apply(i8, view.getMeasuredWidth(), view.getMeasuredHeight(), cWbN6pumKk3, cWbN6pumKk4, i);
            view.layout(cWbN6pumKk4.left, cWbN6pumKk4.top, cWbN6pumKk4.right, cWbN6pumKk4.bottom);
            cWbN6pumKk3.setEmpty();
            C1502DxDJysLV5r dxDJysLV5r2 = sRectPool;
            dxDJysLV5r2.HISPj7KHQ7(cWbN6pumKk3);
            cWbN6pumKk4.setEmpty();
            dxDJysLV5r2.HISPj7KHQ7(cWbN6pumKk4);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00d3, code lost:
        if ((android.view.Gravity.getAbsoluteGravity(r4.SJowARcXwM, r7) & r8) == r8) goto L_0x00e0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOO0() {
        /*
            r10 = this;
            java.util.List<android.view.View> r0 = r10.mDependencySortedChildren
            r0.clear()
            oOOO0O0O.o0OoO0o.cWbN6pumKk r0 = r10.mChildDag
            r0.eyd3OXAZgV()
            int r0 = r10.getChildCount()
            r1 = 0
            r2 = r1
        L_0x0010:
            if (r2 >= r0) goto L_0x011d
            android.view.View r3 = r10.getChildAt(r2)
            oOOO0O0O.o0OoO0o.BsUTWEAMAI r4 = OooO0o0(r3)
            int r5 = r4.R7N8DF4OVS
            r6 = -1
            r7 = 0
            if (r5 != r6) goto L_0x0026
            r4.OooO0OO = r7
            r4.OooO0O0 = r7
            goto L_0x00a5
        L_0x0026:
            android.view.View r6 = r4.OooO0O0
            if (r6 == 0) goto L_0x0052
            int r6 = r6.getId()
            if (r6 == r5) goto L_0x0031
            goto L_0x0052
        L_0x0031:
            android.view.View r6 = r4.OooO0O0
            android.view.ViewParent r8 = r6.getParent()
        L_0x0037:
            if (r8 == r10) goto L_0x004f
            if (r8 == 0) goto L_0x004a
            if (r8 != r3) goto L_0x003e
            goto L_0x004a
        L_0x003e:
            boolean r9 = r8 instanceof android.view.View
            if (r9 == 0) goto L_0x0045
            r6 = r8
            android.view.View r6 = (android.view.View) r6
        L_0x0045:
            android.view.ViewParent r8 = r8.getParent()
            goto L_0x0037
        L_0x004a:
            r4.OooO0OO = r7
            r4.OooO0O0 = r7
            goto L_0x0052
        L_0x004f:
            r4.OooO0OO = r6
            goto L_0x00a5
        L_0x0052:
            android.view.View r6 = r10.findViewById(r5)
            r4.OooO0O0 = r6
            if (r6 == 0) goto L_0x009b
            if (r6 != r10) goto L_0x006f
            boolean r5 = r10.isInEditMode()
            if (r5 == 0) goto L_0x0067
            r4.OooO0OO = r7
            r4.OooO0O0 = r7
            goto L_0x00a5
        L_0x0067:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "View can not be anchored to the the parent CoordinatorLayout"
            r0.<init>(r1)
            throw r0
        L_0x006f:
            android.view.ViewParent r5 = r6.getParent()
        L_0x0073:
            if (r5 == r10) goto L_0x0098
            if (r5 == 0) goto L_0x0098
            if (r5 != r3) goto L_0x008c
            boolean r5 = r10.isInEditMode()
            if (r5 == 0) goto L_0x0084
            r4.OooO0OO = r7
            r4.OooO0O0 = r7
            goto L_0x00a5
        L_0x0084:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Anchor must not be a descendant of the anchored view"
            r0.<init>(r1)
            throw r0
        L_0x008c:
            boolean r8 = r5 instanceof android.view.View
            if (r8 == 0) goto L_0x0093
            r6 = r5
            android.view.View r6 = (android.view.View) r6
        L_0x0093:
            android.view.ViewParent r5 = r5.getParent()
            goto L_0x0073
        L_0x0098:
            r4.OooO0OO = r6
            goto L_0x00a5
        L_0x009b:
            boolean r6 = r10.isInEditMode()
            if (r6 == 0) goto L_0x00f9
            r4.OooO0OO = r7
            r4.OooO0O0 = r7
        L_0x00a5:
            oOOO0O0O.o0OoO0o.cWbN6pumKk r5 = r10.mChildDag
            r5.Wja3o2vx62(r3)
            r5 = r1
        L_0x00ab:
            if (r5 >= r0) goto L_0x00f5
            if (r5 != r2) goto L_0x00b0
            goto L_0x00f2
        L_0x00b0:
            android.view.View r6 = r10.getChildAt(r5)
            android.view.View r7 = r4.OooO0OO
            if (r6 == r7) goto L_0x00e0
            int r7 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            int r7 = r10.getLayoutDirection()
            android.view.ViewGroup$LayoutParams r8 = r6.getLayoutParams()
            oOOO0O0O.o0OoO0o.BsUTWEAMAI r8 = (oOOO0O0O.o0OoO0o.C3459BsUTWEAMAI) r8
            int r8 = r8.cWbN6pumKk
            int r8 = android.view.Gravity.getAbsoluteGravity(r8, r7)
            if (r8 == 0) goto L_0x00d6
            int r9 = r4.SJowARcXwM
            int r7 = android.view.Gravity.getAbsoluteGravity(r9, r7)
            r7 = r7 & r8
            if (r7 != r8) goto L_0x00d6
            goto L_0x00e0
        L_0x00d6:
            oOOO0O0O.o0OoO0o.Wja3o2vx62 r7 = r4.HISPj7KHQ7
            if (r7 == 0) goto L_0x00f2
            boolean r7 = r7.R7N8DF4OVS(r3, r6)
            if (r7 == 0) goto L_0x00f2
        L_0x00e0:
            oOOO0O0O.o0OoO0o.cWbN6pumKk r7 = r10.mChildDag
            boolean r7 = r7.DxDJysLV5r(r6)
            if (r7 != 0) goto L_0x00ed
            oOOO0O0O.o0OoO0o.cWbN6pumKk r7 = r10.mChildDag
            r7.Wja3o2vx62(r6)
        L_0x00ed:
            oOOO0O0O.o0OoO0o.cWbN6pumKk r7 = r10.mChildDag
            r7.HISPj7KHQ7(r6, r3)
        L_0x00f2:
            int r5 = r5 + 1
            goto L_0x00ab
        L_0x00f5:
            int r2 = r2 + 1
            goto L_0x0010
        L_0x00f9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Could not find CoordinatorLayout descendant view with id "
            r1.<init>(r2)
            android.content.res.Resources r2 = r10.getResources()
            java.lang.String r2 = r2.getResourceName(r5)
            r1.append(r2)
            java.lang.String r2 = " to anchor view "
            r1.append(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x011d:
            java.util.List<android.view.View> r0 = r10.mDependencySortedChildren
            oOOO0O0O.o0OoO0o.cWbN6pumKk r1 = r10.mChildDag
            java.util.ArrayList r1 = r1.SJowARcXwM()
            r0.addAll(r1)
            java.util.List<android.view.View> r0 = r10.mDependencySortedChildren
            java.util.Collections.reverse(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.OooOO0():void");
    }

    public final void OooOO0O(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C3464Wja3o2vx62 wja3o2vx62 = ((C3459BsUTWEAMAI) childAt.getLayoutParams()).HISPj7KHQ7;
            if (wja3o2vx62 != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z) {
                    wja3o2vx62.OooO00o(this, childAt, obtain);
                } else {
                    wja3o2vx62.OooOO0o(childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            ((C3459BsUTWEAMAI) getChildAt(i2).getLayoutParams()).R7N8DF4OVS();
        }
        this.mBehaviorTouchView = null;
        this.mDisallowInterceptReset = false;
    }

    public final oo0o0Oo OooOOO(oo0o0Oo oo0o0oo) {
        if (!Objects.equals(this.mLastInsets, oo0o0oo)) {
            this.mLastInsets = oo0o0oo;
            boolean z = oo0o0oo.OooO0Oo() > 0;
            this.mDrawStatusBarBackground = z;
            setWillNotDraw(!z && getBackground() == null);
            if (!oo0o0oo.OooO0oo()) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    int i2 = C1550OoooOo0.HISPj7KHQ7;
                    if (childAt.getFitsSystemWindows() && ((C3459BsUTWEAMAI) childAt.getLayoutParams()).HISPj7KHQ7 != null && oo0o0oo.OooO0oo()) {
                        break;
                    }
                }
            }
            requestLayout();
        }
        return oo0o0oo;
    }

    public final void OooOOOO() {
        int i = C1550OoooOo0.HISPj7KHQ7;
        if (getFitsSystemWindows()) {
            if (this.mApplyWindowInsetsListener == null) {
                this.mApplyWindowInsetsListener = new SJowARcXwM(this, 15);
            }
            C1545OoooO00.OooO0Oo(this, this.mApplyWindowInsetsListener);
            setSystemUiVisibility(1280);
            return;
        }
        C1545OoooO00.OooO0Oo(this, (C1526OooOo0o) null);
    }

    public final void OyIbF7L6XB(View view) {
        List R7N8DF4OVS = this.mChildDag.R7N8DF4OVS(view);
        if (R7N8DF4OVS != null && !R7N8DF4OVS.isEmpty()) {
            for (int i = 0; i < R7N8DF4OVS.size(); i++) {
                View view2 = (View) R7N8DF4OVS.get(i);
                C3464Wja3o2vx62 wja3o2vx62 = ((C3459BsUTWEAMAI) view2.getLayoutParams()).HISPj7KHQ7;
                if (wja3o2vx62 != null) {
                    wja3o2vx62.SJowARcXwM(this, view2, view);
                }
            }
        }
    }

    public final boolean R7N8DF4OVS(View view, View view2, int i, int i2) {
        int childCount = getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                C3459BsUTWEAMAI bsUTWEAMAI = (C3459BsUTWEAMAI) childAt.getLayoutParams();
                C3464Wja3o2vx62 wja3o2vx62 = bsUTWEAMAI.HISPj7KHQ7;
                if (wja3o2vx62 != null) {
                    boolean OooOO0 = wja3o2vx62.OooOO0(i, childAt, i2);
                    z |= OooOO0;
                    bsUTWEAMAI.OyIbF7L6XB(i2, OooOO0);
                } else {
                    bsUTWEAMAI.OyIbF7L6XB(i2, false);
                }
            }
        }
        return z;
    }

    public final void SJowARcXwM(C3459BsUTWEAMAI bsUTWEAMAI, Rect rect, int i, int i2) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + bsUTWEAMAI.leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i) - bsUTWEAMAI.rightMargin));
        int max2 = Math.max(getPaddingTop() + bsUTWEAMAI.topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i2) - bsUTWEAMAI.bottomMargin));
        rect.set(max, max2, i + max, i2 + max2);
    }

    public final void Wja3o2vx62(View view, View view2, int i, int i2) {
        this.mNestedScrollingParentHelper.eyd3OXAZgV(i, i2);
        this.mNestedScrollingTarget = view2;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            ((C3459BsUTWEAMAI) getChildAt(i3).getLayoutParams()).getClass();
        }
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C3459BsUTWEAMAI) && super.checkLayoutParams(layoutParams);
    }

    public final boolean drawChild(Canvas canvas, View view, long j) {
        C3464Wja3o2vx62 wja3o2vx62 = ((C3459BsUTWEAMAI) view.getLayoutParams()).HISPj7KHQ7;
        if (wja3o2vx62 != null) {
            wja3o2vx62.getClass();
        }
        return super.drawChild(canvas, view, j);
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.mStatusBarBackground;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    public final void eyd3OXAZgV(View view, int i, int i2, int[] iArr, int i3) {
        C3464Wja3o2vx62 wja3o2vx62;
        int childCount = getChildCount();
        boolean z = false;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() == 8) {
                int i7 = i3;
            } else {
                C3459BsUTWEAMAI bsUTWEAMAI = (C3459BsUTWEAMAI) childAt.getLayoutParams();
                if (bsUTWEAMAI.DxDJysLV5r(i3) && (wja3o2vx62 = bsUTWEAMAI.HISPj7KHQ7) != null) {
                    int[] iArr2 = this.mBehaviorConsumed;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    wja3o2vx62.OooO0o0(this, childAt, view, i, i2, iArr2, i3);
                    int[] iArr3 = this.mBehaviorConsumed;
                    i4 = i > 0 ? Math.max(i4, iArr3[0]) : Math.min(i4, iArr3[0]);
                    int[] iArr4 = this.mBehaviorConsumed;
                    i5 = i2 > 0 ? Math.max(i5, iArr4[1]) : Math.min(i5, iArr4[1]);
                    z = true;
                }
            }
        }
        iArr[0] = i4;
        iArr[1] = i5;
        if (z) {
            OooO0oO(1);
        }
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C3459BsUTWEAMAI();
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C3459BsUTWEAMAI(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        OooOO0();
        return Collections.unmodifiableList(this.mDependencySortedChildren);
    }

    public final oo0o0Oo getLastWindowInsets() {
        return this.mLastInsets;
    }

    public int getNestedScrollAxes() {
        return this.mNestedScrollingParentHelper.HISPj7KHQ7();
    }

    public Drawable getStatusBarBackground() {
        return this.mStatusBarBackground;
    }

    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        OooOO0O(false);
        if (this.mNeedsPreDrawListener) {
            if (this.mOnPreDrawListener == null) {
                this.mOnPreDrawListener = new C3462R7N8DF4OVS(this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.mOnPreDrawListener);
        }
        if (this.mLastInsets == null) {
            int i = C1550OoooOo0.HISPj7KHQ7;
            if (getFitsSystemWindows()) {
                C1542Oooo0oo.eyd3OXAZgV(this);
            }
        }
        this.mIsAttachedToWindow = true;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        OooOO0O(false);
        if (this.mNeedsPreDrawListener && this.mOnPreDrawListener != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.mOnPreDrawListener);
        }
        View view = this.mNestedScrollingTarget;
        if (view != null) {
            HISPj7KHQ7(0, view);
        }
        this.mIsAttachedToWindow = false;
    }

    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mDrawStatusBarBackground && this.mStatusBarBackground != null) {
            oo0o0Oo oo0o0oo = this.mLastInsets;
            int OooO0Oo = oo0o0oo != null ? oo0o0oo.OooO0Oo() : 0;
            if (OooO0Oo > 0) {
                this.mStatusBarBackground.setBounds(0, 0, getWidth(), OooO0Oo);
                this.mStatusBarBackground.draw(canvas);
            }
        }
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            OooOO0O(true);
        }
        boolean OooO = OooO(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            OooOO0O(true);
        }
        return OooO;
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C3464Wja3o2vx62 wja3o2vx62;
        int i5 = C1550OoooOo0.HISPj7KHQ7;
        int layoutDirection = getLayoutDirection();
        int size = this.mDependencySortedChildren.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view = this.mDependencySortedChildren.get(i6);
            if (view.getVisibility() != 8 && ((wja3o2vx62 = ((C3459BsUTWEAMAI) view.getLayoutParams()).HISPj7KHQ7) == null || !wja3o2vx62.OooO0O0(this, view, layoutDirection))) {
                OooO0oo(layoutDirection, view);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0167, code lost:
        if (r0.OooO0OO(r28, r20, r8, r21, r23) == false) goto L_0x0178;
     */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x011a  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0144  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x014c  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x016a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onMeasure(int r29, int r30) {
        /*
            r28 = this;
            r6 = r28
            r7 = 1
            r28.OooOO0()
            int r0 = r28.getChildCount()
            r8 = 0
            r1 = r8
        L_0x000c:
            if (r1 >= r0) goto L_0x001e
            android.view.View r2 = r6.getChildAt(r1)
            oOOO0O0O.o0OoO0o.cWbN6pumKk r3 = r6.mChildDag
            boolean r2 = r3.OyIbF7L6XB(r2)
            if (r2 == 0) goto L_0x001c
            r0 = r7
            goto L_0x001f
        L_0x001c:
            int r1 = r1 + r7
            goto L_0x000c
        L_0x001e:
            r0 = r8
        L_0x001f:
            boolean r1 = r6.mNeedsPreDrawListener
            if (r0 == r1) goto L_0x0053
            if (r0 == 0) goto L_0x0040
            boolean r0 = r6.mIsAttachedToWindow
            if (r0 == 0) goto L_0x003d
            oOOO0O0O.o0OoO0o.R7N8DF4OVS r0 = r6.mOnPreDrawListener
            if (r0 != 0) goto L_0x0034
            oOOO0O0O.o0OoO0o.R7N8DF4OVS r0 = new oOOO0O0O.o0OoO0o.R7N8DF4OVS
            r0.<init>(r6)
            r6.mOnPreDrawListener = r0
        L_0x0034:
            android.view.ViewTreeObserver r0 = r28.getViewTreeObserver()
            oOOO0O0O.o0OoO0o.R7N8DF4OVS r1 = r6.mOnPreDrawListener
            r0.addOnPreDrawListener(r1)
        L_0x003d:
            r6.mNeedsPreDrawListener = r7
            goto L_0x0053
        L_0x0040:
            boolean r0 = r6.mIsAttachedToWindow
            if (r0 == 0) goto L_0x0051
            oOOO0O0O.o0OoO0o.R7N8DF4OVS r0 = r6.mOnPreDrawListener
            if (r0 == 0) goto L_0x0051
            android.view.ViewTreeObserver r0 = r28.getViewTreeObserver()
            oOOO0O0O.o0OoO0o.R7N8DF4OVS r1 = r6.mOnPreDrawListener
            r0.removeOnPreDrawListener(r1)
        L_0x0051:
            r6.mNeedsPreDrawListener = r8
        L_0x0053:
            int r9 = r28.getPaddingLeft()
            int r0 = r28.getPaddingTop()
            int r10 = r28.getPaddingRight()
            int r1 = r28.getPaddingBottom()
            int r2 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            int r11 = r28.getLayoutDirection()
            if (r11 != r7) goto L_0x006d
            r12 = r7
            goto L_0x006e
        L_0x006d:
            r12 = r8
        L_0x006e:
            int r13 = android.view.View.MeasureSpec.getMode(r29)
            int r14 = android.view.View.MeasureSpec.getSize(r29)
            int r15 = android.view.View.MeasureSpec.getMode(r30)
            int r16 = android.view.View.MeasureSpec.getSize(r30)
            int r17 = r9 + r10
            int r18 = r0 + r1
            int r0 = r28.getSuggestedMinimumWidth()
            int r1 = r28.getSuggestedMinimumHeight()
            oOOO0O0O.o000Oooo.oo0o0Oo r2 = r6.mLastInsets
            if (r2 == 0) goto L_0x0097
            boolean r2 = r28.getFitsSystemWindows()
            if (r2 == 0) goto L_0x0097
            r19 = r7
            goto L_0x0099
        L_0x0097:
            r19 = r8
        L_0x0099:
            java.util.List<android.view.View> r2 = r6.mDependencySortedChildren
            int r5 = r2.size()
            r4 = r0
            r3 = r1
            r1 = r8
            r2 = r1
        L_0x00a3:
            if (r2 >= r5) goto L_0x01c0
            java.util.List<android.view.View> r0 = r6.mDependencySortedChildren
            java.lang.Object r0 = r0.get(r2)
            r20 = r0
            android.view.View r20 = (android.view.View) r20
            int r0 = r20.getVisibility()
            r7 = 8
            if (r0 != r7) goto L_0x00c4
            r22 = r2
            r27 = r5
            r24 = r9
            r25 = r10
            r26 = r11
        L_0x00c1:
            r0 = 1
            goto L_0x01b2
        L_0x00c4:
            android.view.ViewGroup$LayoutParams r0 = r20.getLayoutParams()
            r7 = r0
            oOOO0O0O.o0OoO0o.BsUTWEAMAI r7 = (oOOO0O0O.o0OoO0o.C3459BsUTWEAMAI) r7
            int r0 = r7.BsUTWEAMAI
            if (r0 < 0) goto L_0x010e
            if (r13 == 0) goto L_0x010e
            int r0 = r6.OooO0Oo(r0)
            int r8 = r7.eyd3OXAZgV
            if (r8 != 0) goto L_0x00dc
            r8 = 8388661(0x800035, float:1.1755018E-38)
        L_0x00dc:
            int r8 = android.view.Gravity.getAbsoluteGravity(r8, r11)
            r8 = r8 & 7
            r22 = r1
            r1 = 3
            if (r8 != r1) goto L_0x00e9
            if (r12 == 0) goto L_0x00ee
        L_0x00e9:
            r1 = 5
            if (r8 != r1) goto L_0x00fa
            if (r12 == 0) goto L_0x00fa
        L_0x00ee:
            int r1 = r14 - r10
            int r1 = r1 - r0
            r0 = 0
            int r1 = java.lang.Math.max(r0, r1)
            r8 = r0
            r21 = r1
            goto L_0x0112
        L_0x00fa:
            if (r8 != r1) goto L_0x00fe
            if (r12 == 0) goto L_0x0103
        L_0x00fe:
            r1 = 3
            if (r8 != r1) goto L_0x010c
            if (r12 == 0) goto L_0x010c
        L_0x0103:
            int r0 = r0 - r9
            r8 = 0
            int r0 = java.lang.Math.max(r8, r0)
            r21 = r0
            goto L_0x0112
        L_0x010c:
            r8 = 0
            goto L_0x0110
        L_0x010e:
            r22 = r1
        L_0x0110:
            r21 = r8
        L_0x0112:
            if (r19 == 0) goto L_0x0144
            boolean r0 = r20.getFitsSystemWindows()
            if (r0 != 0) goto L_0x0144
            oOOO0O0O.o000Oooo.oo0o0Oo r0 = r6.mLastInsets
            int r0 = r0.OooO0O0()
            oOOO0O0O.o000Oooo.oo0o0Oo r1 = r6.mLastInsets
            int r1 = r1.OooO0OO()
            int r1 = r1 + r0
            oOOO0O0O.o000Oooo.oo0o0Oo r0 = r6.mLastInsets
            int r0 = r0.OooO0Oo()
            oOOO0O0O.o000Oooo.oo0o0Oo r8 = r6.mLastInsets
            int r8 = r8.OooO00o()
            int r8 = r8 + r0
            int r0 = r14 - r1
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r13)
            int r1 = r16 - r8
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r15)
            r8 = r0
            r23 = r1
            goto L_0x0148
        L_0x0144:
            r8 = r29
            r23 = r30
        L_0x0148:
            oOOO0O0O.o0OoO0o.Wja3o2vx62 r0 = r7.HISPj7KHQ7
            if (r0 == 0) goto L_0x016a
            r24 = r9
            r9 = r22
            r1 = r28
            r22 = r2
            r2 = r20
            r25 = r10
            r10 = r3
            r3 = r8
            r26 = r11
            r11 = r4
            r4 = r21
            r27 = r5
            r5 = r23
            boolean r0 = r0.OooO0OO(r1, r2, r3, r4, r5)
            if (r0 != 0) goto L_0x0185
            goto L_0x0178
        L_0x016a:
            r27 = r5
            r24 = r9
            r25 = r10
            r26 = r11
            r9 = r22
            r22 = r2
            r10 = r3
            r11 = r4
        L_0x0178:
            r5 = 0
            r0 = r28
            r1 = r20
            r2 = r8
            r3 = r21
            r4 = r23
            r0.measureChildWithMargins(r1, r2, r3, r4, r5)
        L_0x0185:
            int r0 = r20.getMeasuredWidth()
            int r0 = r0 + r17
            int r1 = r7.leftMargin
            int r0 = r0 + r1
            int r1 = r7.rightMargin
            int r0 = r0 + r1
            int r0 = java.lang.Math.max(r11, r0)
            int r1 = r20.getMeasuredHeight()
            int r1 = r1 + r18
            int r2 = r7.topMargin
            int r1 = r1 + r2
            int r2 = r7.bottomMargin
            int r1 = r1 + r2
            int r1 = java.lang.Math.max(r10, r1)
            int r2 = r20.getMeasuredState()
            int r2 = android.view.View.combineMeasuredStates(r9, r2)
            r4 = r0
            r3 = r1
            r1 = r2
            goto L_0x00c1
        L_0x01b2:
            int r2 = r22 + 1
            r7 = r0
            r9 = r24
            r10 = r25
            r11 = r26
            r5 = r27
            r8 = 0
            goto L_0x00a3
        L_0x01c0:
            r9 = r1
            r10 = r3
            r11 = r4
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r0 = r0 & r9
            r1 = r29
            int r0 = android.view.View.resolveSizeAndState(r11, r1, r0)
            int r1 = r9 << 16
            r2 = r30
            int r1 = android.view.View.resolveSizeAndState(r10, r2, r1)
            r6.setMeasuredDimension(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C3459BsUTWEAMAI bsUTWEAMAI = (C3459BsUTWEAMAI) childAt.getLayoutParams();
                if (bsUTWEAMAI.DxDJysLV5r(0)) {
                    C3464Wja3o2vx62 wja3o2vx62 = bsUTWEAMAI.HISPj7KHQ7;
                }
            }
        }
        return false;
    }

    public final boolean onNestedPreFling(View view, float f, float f2) {
        C3464Wja3o2vx62 wja3o2vx62;
        int childCount = getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C3459BsUTWEAMAI bsUTWEAMAI = (C3459BsUTWEAMAI) childAt.getLayoutParams();
                if (bsUTWEAMAI.DxDJysLV5r(0) && (wja3o2vx62 = bsUTWEAMAI.HISPj7KHQ7) != null) {
                    z |= wja3o2vx62.OooO0Oo(view);
                }
            }
        }
        return z;
    }

    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        eyd3OXAZgV(view, i, i2, iArr, 0);
    }

    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        BsUTWEAMAI(view, i, i2, i3, i4, 0);
    }

    public final void onNestedScrollAccepted(View view, View view2, int i) {
        Wja3o2vx62(view, view2, i, 0);
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.HISPj7KHQ7());
        SparseArray sparseArray = savedState.o0000OO;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            C3464Wja3o2vx62 wja3o2vx62 = OooO0o0(childAt).HISPj7KHQ7;
            if (!(id == -1 || wja3o2vx62 == null || (parcelable2 = (Parcelable) sparseArray.get(id)) == null)) {
                wja3o2vx62.OooO0oo(childAt, parcelable2);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.os.Parcelable, androidx.customview.view.AbsSavedState, androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState] */
    public final Parcelable onSaveInstanceState() {
        Parcelable OooO;
        ? absSavedState = new AbsSavedState(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            C3464Wja3o2vx62 wja3o2vx62 = ((C3459BsUTWEAMAI) childAt.getLayoutParams()).HISPj7KHQ7;
            if (!(id == -1 || wja3o2vx62 == null || (OooO = wja3o2vx62.OooO(childAt)) == null)) {
                sparseArray.append(id, OooO);
            }
        }
        absSavedState.o0000OO = sparseArray;
        return absSavedState;
    }

    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return R7N8DF4OVS(view, view2, i, 0);
    }

    public final void onStopNestedScroll(View view) {
        HISPj7KHQ7(0, view);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0012, code lost:
        if (r3 != false) goto L_0x0018;
     */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x004a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r18.getActionMasked()
            android.view.View r3 = r0.mBehaviorTouchView
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L_0x0017
            boolean r3 = r0.OooO(r1, r4)
            if (r3 == 0) goto L_0x0015
            goto L_0x0018
        L_0x0015:
            r6 = r5
            goto L_0x002a
        L_0x0017:
            r3 = r5
        L_0x0018:
            android.view.View r6 = r0.mBehaviorTouchView
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            oOOO0O0O.o0OoO0o.BsUTWEAMAI r6 = (oOOO0O0O.o0OoO0o.C3459BsUTWEAMAI) r6
            oOOO0O0O.o0OoO0o.Wja3o2vx62 r6 = r6.HISPj7KHQ7
            if (r6 == 0) goto L_0x0015
            android.view.View r7 = r0.mBehaviorTouchView
            boolean r6 = r6.OooOO0o(r7, r1)
        L_0x002a:
            android.view.View r7 = r0.mBehaviorTouchView
            r8 = 0
            if (r7 != 0) goto L_0x0035
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L_0x0048
        L_0x0035:
            if (r3 == 0) goto L_0x0048
            long r11 = android.os.SystemClock.uptimeMillis()
            r13 = 3
            r14 = 0
            r15 = 0
            r16 = 0
            r9 = r11
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L_0x0048:
            if (r8 == 0) goto L_0x004d
            r8.recycle()
        L_0x004d:
            if (r2 == r4) goto L_0x0052
            r1 = 3
            if (r2 != r1) goto L_0x0055
        L_0x0052:
            r0.OooOO0O(r5)
        L_0x0055:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        C3464Wja3o2vx62 wja3o2vx62 = ((C3459BsUTWEAMAI) view.getLayoutParams()).HISPj7KHQ7;
        if (wja3o2vx62 != null) {
            wja3o2vx62.OooO0oO(this, view);
        }
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z && !this.mDisallowInterceptReset) {
            OooOO0O(false);
            this.mDisallowInterceptReset = true;
        }
    }

    public void setFitsSystemWindows(boolean z) {
        super.setFitsSystemWindows(z);
        OooOOOO();
    }

    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.o0000OO0 = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.mStatusBarBackground;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback((Drawable.Callback) null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.mStatusBarBackground = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.mStatusBarBackground.setState(getDrawableState());
                }
                Drawable drawable4 = this.mStatusBarBackground;
                int i = C1550OoooOo0.HISPj7KHQ7;
                drawable4.setLayoutDirection(getLayoutDirection());
                this.mStatusBarBackground.setVisible(getVisibility() == 0, false);
                this.mStatusBarBackground.setCallback(this);
            }
            int i2 = C1550OoooOo0.HISPj7KHQ7;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundColor(int i) {
        setStatusBarBackground(new ColorDrawable(i));
    }

    public void setStatusBarBackgroundResource(int i) {
        setStatusBarBackground(i != 0 ? Wja3o2vx62.getDrawable(getContext(), i) : null);
    }

    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.mStatusBarBackground;
        if (drawable != null && drawable.isVisible() != z) {
            this.mStatusBarBackground.setVisible(z, false);
        }
    }

    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.mStatusBarBackground;
    }

    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C3459BsUTWEAMAI) {
            return new C3459BsUTWEAMAI((C3459BsUTWEAMAI) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C3459BsUTWEAMAI((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C3459BsUTWEAMAI(layoutParams);
    }
}
