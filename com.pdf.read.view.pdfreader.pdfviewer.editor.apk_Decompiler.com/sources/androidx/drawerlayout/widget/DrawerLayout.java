package androidx.drawerlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.navigation.NavigationView;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1565Wja3o2vx62;
import oOOO0O0O.o000Oooo.oo0o0Oo;
import oOOO0O0O.o000o000.OooO0o;
import oOOO0O0O.o000o0O0.C1602SJowARcXwM;
import oOOO0O0O.o000oo0.BsUTWEAMAI;
import oOOO0O0O.o000oo0.C1759Wja3o2vx62;
import oOOO0O0O.o000oo0.C1760eyd3OXAZgV;
import oOOO0O0O.o000oo0.DxDJysLV5r;
import oOOO0O0O.o000oo0.R7N8DF4OVS;
import oOOO0O0O.o000oo00.C1761HISPj7KHQ7;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.o0OoOo0o.C5128Wja3o2vx62;
import oOOO0O0O.o0ooOOoo.C5659cWbN6pumKk;

public class DrawerLayout extends ViewGroup {
    private static final String ACCESSIBILITY_CLASS_NAME = "androidx.drawerlayout.widget.DrawerLayout";
    private static final boolean ALLOW_EDGE_LOCK = false;
    private static final boolean CHILDREN_DISALLOW_INTERCEPT = true;
    private static final int DEFAULT_SCRIM_COLOR = -1728053248;
    private static final int MIN_DRAWER_MARGIN = 64;
    private static final int MIN_FLING_VELOCITY = 400;
    private static final int PEEK_DELAY = 160;
    private static final boolean SET_DRAWER_SHADOW_FROM_ELEVATION = true;
    private static final String TAG = "DrawerLayout";
    private static final int[] THEME_ATTRS = {16843828};
    private static final float TOUCH_SLOP_SENSITIVITY = 1.0f;
    public static final boolean o0000OO = true;
    public static final int[] o0000OO0 = {16842931};
    private static boolean sEdgeSizeUsingSystemGestureInsets;
    private final OooO0o mActionDismiss = new eyd3OXAZgV(this, 15);
    private final C1760eyd3OXAZgV mChildAccessibilityDelegate = new C1565Wja3o2vx62();
    private Rect mChildHitRect;
    private Matrix mChildInvertedMatrix;
    private boolean mChildrenCanceledTouch;
    private boolean mDrawStatusBarBackground;
    private float mDrawerElevation;
    private int mDrawerState;
    private boolean mFirstLayout = true;
    private boolean mInLayout;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private Object mLastInsets;
    private final R7N8DF4OVS mLeftCallback;
    private final C1602SJowARcXwM mLeftDragger;
    private DxDJysLV5r mListener;
    private List<DxDJysLV5r> mListeners;
    private int mLockModeEnd = 3;
    private int mLockModeLeft = 3;
    private int mLockModeRight = 3;
    private int mLockModeStart = 3;
    private int mMinDrawerMargin;
    private final ArrayList<View> mNonDrawerViews;
    private final R7N8DF4OVS mRightCallback;
    private final C1602SJowARcXwM mRightDragger;
    private int mScrimColor = DEFAULT_SCRIM_COLOR;
    private float mScrimOpacity;
    private Paint mScrimPaint = new Paint();
    private Drawable mShadowEnd = null;
    private Drawable mShadowLeft = null;
    private Drawable mShadowLeftResolved;
    private Drawable mShadowRight = null;
    private Drawable mShadowRightResolved;
    private Drawable mShadowStart = null;
    private Drawable mStatusBarBackground;
    private CharSequence mTitleLeft;
    private CharSequence mTitleRight;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();
        public int o0000OO = 0;
        public int o0000OOO;
        public int o0000OOo;
        public int o0000Oo;
        public int o0000Oo0;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.o0000OO = parcel.readInt();
            this.o0000OOO = parcel.readInt();
            this.o0000OOo = parcel.readInt();
            this.o0000Oo0 = parcel.readInt();
            this.o0000Oo = parcel.readInt();
        }

        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.o0000OO);
            parcel.writeInt(this.o0000OOO);
            parcel.writeInt(this.o0000OOo);
            parcel.writeInt(this.o0000Oo0);
            parcel.writeInt(this.o0000Oo);
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        boolean z = true;
        if (i < 29) {
            z = false;
        }
        sEdgeSizeUsingSystemGestureInsets = z;
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.o000Oooo.Wja3o2vx62, oOOO0O0O.o000oo0.eyd3OXAZgV] */
    /* JADX WARNING: type inference failed for: r2v5, types: [java.lang.Object, android.view.View$OnApplyWindowInsetsListener] */
    public DrawerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.drawerLayoutStyle);
        setDescendantFocusability(262144);
        float f = getResources().getDisplayMetrics().density;
        this.mMinDrawerMargin = (int) ((64.0f * f) + 0.5f);
        float f2 = f * 400.0f;
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(this, 3);
        this.mLeftCallback = r7n8df4ovs;
        R7N8DF4OVS r7n8df4ovs2 = new R7N8DF4OVS(this, 5);
        this.mRightCallback = r7n8df4ovs2;
        C1602SJowARcXwM OyIbF7L6XB = C1602SJowARcXwM.OyIbF7L6XB(this, 1.0f, r7n8df4ovs);
        this.mLeftDragger = OyIbF7L6XB;
        OyIbF7L6XB.OooOOOo(1);
        OyIbF7L6XB.OooOOo0(f2);
        r7n8df4ovs.OooO0o0(OyIbF7L6XB);
        C1602SJowARcXwM OyIbF7L6XB2 = C1602SJowARcXwM.OyIbF7L6XB(this, 1.0f, r7n8df4ovs2);
        this.mRightDragger = OyIbF7L6XB2;
        OyIbF7L6XB2.OooOOOo(2);
        OyIbF7L6XB2.OooOOo0(f2);
        r7n8df4ovs2.OooO0o0(OyIbF7L6XB2);
        setFocusableInTouchMode(true);
        int i = C1550OoooOo0.HISPj7KHQ7;
        setImportantForAccessibility(1);
        C1550OoooOo0.OooO0o0(this, new C1759Wja3o2vx62(this));
        setMotionEventSplittingEnabled(false);
        if (getFitsSystemWindows()) {
            setOnApplyWindowInsetsListener(new Object());
            setSystemUiVisibility(1280);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(THEME_ATTRS);
            try {
                this.mStatusBarBackground = obtainStyledAttributes.getDrawable(0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C1761HISPj7KHQ7.HISPj7KHQ7, R.attr.drawerLayoutStyle, 0);
        try {
            if (obtainStyledAttributes2.hasValue(0)) {
                this.mDrawerElevation = obtainStyledAttributes2.getDimension(0, 0.0f);
            } else {
                this.mDrawerElevation = getResources().getDimension(R.dimen.def_drawer_elevation);
            }
            obtainStyledAttributes2.recycle();
            this.mNonDrawerViews = new ArrayList<>();
        } catch (Throwable th) {
            obtainStyledAttributes2.recycle();
            throw th;
        }
    }

    public static boolean OooO0OO(View view) {
        int i = C1550OoooOo0.HISPj7KHQ7;
        return (view.getImportantForAccessibility() == 4 || view.getImportantForAccessibility() == 2) ? false : true;
    }

    public static boolean OooO0Oo(View view) {
        return ((BsUTWEAMAI) view.getLayoutParams()).HISPj7KHQ7 == 0;
    }

    public static boolean OooO0o(View view) {
        int i = ((BsUTWEAMAI) view.getLayoutParams()).HISPj7KHQ7;
        int i2 = C1550OoooOo0.HISPj7KHQ7;
        int absoluteGravity = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    public static boolean OooO0o0(View view) {
        if (OooO0o(view)) {
            return (((BsUTWEAMAI) view.getLayoutParams()).DxDJysLV5r & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public final void BsUTWEAMAI(boolean z) {
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) childAt.getLayoutParams();
            if (OooO0o(childAt) && (!z || bsUTWEAMAI.eyd3OXAZgV)) {
                z2 |= eyd3OXAZgV(3, childAt) ? this.mLeftDragger.OooOo00(-childAt.getWidth(), childAt, childAt.getTop()) : this.mRightDragger.OooOo00(getWidth(), childAt, childAt.getTop());
                bsUTWEAMAI.eyd3OXAZgV = false;
            }
        }
        this.mLeftCallback.OooO0Oo();
        this.mRightCallback.OooO0Oo();
        if (z2) {
            invalidate();
        }
    }

    public final void DxDJysLV5r(View view, boolean z) {
        if (OooO0o(view)) {
            BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) view.getLayoutParams();
            if (this.mFirstLayout) {
                bsUTWEAMAI.Wja3o2vx62 = 0.0f;
                bsUTWEAMAI.DxDJysLV5r = 0;
            } else if (z) {
                bsUTWEAMAI.DxDJysLV5r |= 4;
                if (eyd3OXAZgV(3, view)) {
                    this.mLeftDragger.OooOo00(-view.getWidth(), view, view.getTop());
                } else {
                    this.mRightDragger.OooOo00(getWidth(), view, view.getTop());
                }
            } else {
                float f = ((BsUTWEAMAI) view.getLayoutParams()).Wja3o2vx62;
                float width = (float) view.getWidth();
                int i = ((int) (width * 0.0f)) - ((int) (f * width));
                if (!eyd3OXAZgV(3, view)) {
                    i = -i;
                }
                view.offsetLeftAndRight(i);
                OooOO0O(view, 0.0f);
                OooOOO(0, view);
                view.setVisibility(4);
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    public final void HISPj7KHQ7(DxDJysLV5r dxDJysLV5r) {
        if (dxDJysLV5r != null) {
            if (this.mListeners == null) {
                this.mListeners = new ArrayList();
            }
            this.mListeners.add(dxDJysLV5r);
        }
    }

    public final void OooO(Object obj, boolean z) {
        this.mLastInsets = obj;
        this.mDrawStatusBarBackground = z;
        setWillNotDraw(!z && getBackground() == null);
        requestLayout();
    }

    public final CharSequence OooO00o(int i) {
        int i2 = C1550OoooOo0.HISPj7KHQ7;
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        if (absoluteGravity == 3) {
            return this.mTitleLeft;
        }
        if (absoluteGravity == 5) {
            return this.mTitleRight;
        }
        return null;
    }

    public final int OooO0O0(View view) {
        int i = ((BsUTWEAMAI) view.getLayoutParams()).HISPj7KHQ7;
        int i2 = C1550OoooOo0.HISPj7KHQ7;
        return Gravity.getAbsoluteGravity(i, getLayoutDirection());
    }

    public final void OooO0oO(View view) {
        if (OooO0o(view)) {
            BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) view.getLayoutParams();
            if (this.mFirstLayout) {
                bsUTWEAMAI.Wja3o2vx62 = 1.0f;
                bsUTWEAMAI.DxDJysLV5r = 1;
                OooOOO0(view, true);
                OooOO0o(view);
            } else {
                bsUTWEAMAI.DxDJysLV5r |= 2;
                if (eyd3OXAZgV(3, view)) {
                    this.mLeftDragger.OooOo00(0, view, view.getTop());
                } else {
                    this.mRightDragger.OooOo00(getWidth() - view.getWidth(), view, view.getTop());
                }
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    public final void OooO0oo(DxDJysLV5r dxDJysLV5r) {
        List<DxDJysLV5r> list;
        if (dxDJysLV5r != null && (list = this.mListeners) != null) {
            list.remove(dxDJysLV5r);
        }
    }

    public final void OooOO0(int i, int i2) {
        View R7N8DF4OVS;
        int i3 = C1550OoooOo0.HISPj7KHQ7;
        int absoluteGravity = Gravity.getAbsoluteGravity(i2, getLayoutDirection());
        if (i2 == 3) {
            this.mLockModeLeft = i;
        } else if (i2 == 5) {
            this.mLockModeRight = i;
        } else if (i2 == 8388611) {
            this.mLockModeStart = i;
        } else if (i2 == 8388613) {
            this.mLockModeEnd = i;
        }
        if (i != 0) {
            (absoluteGravity == 3 ? this.mLeftDragger : this.mRightDragger).HISPj7KHQ7();
        }
        if (i == 1) {
            View R7N8DF4OVS2 = R7N8DF4OVS(absoluteGravity);
            if (R7N8DF4OVS2 != null) {
                DxDJysLV5r(R7N8DF4OVS2, true);
            }
        } else if (i == 2 && (R7N8DF4OVS = R7N8DF4OVS(absoluteGravity)) != null) {
            OooO0oO(R7N8DF4OVS);
        }
    }

    public final void OooOO0O(View view, float f) {
        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) view.getLayoutParams();
        if (f != bsUTWEAMAI.Wja3o2vx62) {
            bsUTWEAMAI.Wja3o2vx62 = f;
            List<DxDJysLV5r> list = this.mListeners;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.mListeners.get(size).getClass();
                }
            }
        }
    }

    public final void OooOO0o(View view) {
        oOOO0O0O.o000o000.BsUTWEAMAI bsUTWEAMAI = oOOO0O0O.o000o000.BsUTWEAMAI.OooO0OO;
        C1550OoooOo0.OooO0O0(bsUTWEAMAI.Wja3o2vx62(), view);
        C1550OoooOo0.SJowARcXwM(0, view);
        if (OooO0o0(view) && OyIbF7L6XB(view) != 2) {
            C1550OoooOo0.OooO0OO(view, bsUTWEAMAI, this.mActionDismiss);
        }
    }

    public final void OooOOO(int i, View view) {
        int i2;
        View rootView;
        int OooO0oO = this.mLeftDragger.OooO0oO();
        int OooO0oO2 = this.mRightDragger.OooO0oO();
        if (OooO0oO == 1 || OooO0oO2 == 1) {
            i2 = 1;
        } else {
            i2 = 2;
            if (!(OooO0oO == 2 || OooO0oO2 == 2)) {
                i2 = 0;
            }
        }
        if (view != null && i == 0) {
            float f = ((BsUTWEAMAI) view.getLayoutParams()).Wja3o2vx62;
            if (f == 0.0f) {
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) view.getLayoutParams();
                if ((bsUTWEAMAI.DxDJysLV5r & 1) == 1) {
                    bsUTWEAMAI.DxDJysLV5r = 0;
                    List<DxDJysLV5r> list = this.mListeners;
                    if (list != null) {
                        for (int size = list.size() - 1; size >= 0; size--) {
                            NavigationView navigationView = ((C5128Wja3o2vx62) this.mListeners.get(size)).HISPj7KHQ7;
                            if (view == navigationView) {
                                navigationView.backOrchestrator.eyd3OXAZgV();
                                navigationView.OooO0Oo();
                            }
                        }
                    }
                    OooOOO0(view, false);
                    OooOO0o(view);
                    if (hasWindowFocus() && (rootView = getRootView()) != null) {
                        rootView.sendAccessibilityEvent(32);
                    }
                }
            } else if (f == 1.0f) {
                BsUTWEAMAI bsUTWEAMAI2 = (BsUTWEAMAI) view.getLayoutParams();
                if ((bsUTWEAMAI2.DxDJysLV5r & 1) == 0) {
                    bsUTWEAMAI2.DxDJysLV5r = 1;
                    List<DxDJysLV5r> list2 = this.mListeners;
                    if (list2 != null) {
                        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
                            NavigationView navigationView2 = ((C5128Wja3o2vx62) this.mListeners.get(size2)).HISPj7KHQ7;
                            if (view == navigationView2) {
                                C5659cWbN6pumKk R7N8DF4OVS = navigationView2.backOrchestrator;
                                Objects.requireNonNull(R7N8DF4OVS);
                                view.post(new C4299cWbN6pumKk(R7N8DF4OVS, 7));
                            }
                        }
                    }
                    OooOOO0(view, true);
                    OooOO0o(view);
                    if (hasWindowFocus()) {
                        sendAccessibilityEvent(32);
                    }
                }
            }
        }
        if (i2 != this.mDrawerState) {
            this.mDrawerState = i2;
            List<DxDJysLV5r> list3 = this.mListeners;
            if (list3 != null) {
                for (int size3 = list3.size() - 1; size3 >= 0; size3--) {
                    this.mListeners.get(size3).getClass();
                }
            }
        }
    }

    public final void OooOOO0(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((z || OooO0o(childAt)) && (!z || childAt != view)) {
                int i2 = C1550OoooOo0.HISPj7KHQ7;
                childAt.setImportantForAccessibility(4);
            } else {
                int i3 = C1550OoooOo0.HISPj7KHQ7;
                childAt.setImportantForAccessibility(1);
            }
        }
    }

    public final int OyIbF7L6XB(View view) {
        if (OooO0o(view)) {
            int i = ((BsUTWEAMAI) view.getLayoutParams()).HISPj7KHQ7;
            int i2 = C1550OoooOo0.HISPj7KHQ7;
            int layoutDirection = getLayoutDirection();
            if (i == 3) {
                int i3 = this.mLockModeLeft;
                if (i3 != 3) {
                    return i3;
                }
                int i4 = layoutDirection == 0 ? this.mLockModeStart : this.mLockModeEnd;
                if (i4 != 3) {
                    return i4;
                }
            } else if (i == 5) {
                int i5 = this.mLockModeRight;
                if (i5 != 3) {
                    return i5;
                }
                int i6 = layoutDirection == 0 ? this.mLockModeEnd : this.mLockModeStart;
                if (i6 != 3) {
                    return i6;
                }
            } else if (i == 8388611) {
                int i7 = this.mLockModeStart;
                if (i7 != 3) {
                    return i7;
                }
                int i8 = layoutDirection == 0 ? this.mLockModeLeft : this.mLockModeRight;
                if (i8 != 3) {
                    return i8;
                }
            } else if (i == 8388613) {
                int i9 = this.mLockModeEnd;
                if (i9 != 3) {
                    return i9;
                }
                int i10 = layoutDirection == 0 ? this.mLockModeRight : this.mLockModeLeft;
                if (i10 != 3) {
                    return i10;
                }
            }
            return 0;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public final View R7N8DF4OVS(int i) {
        int i2 = C1550OoooOo0.HISPj7KHQ7;
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection()) & 7;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if ((OooO0O0(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    public final View SJowARcXwM() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (OooO0o(childAt)) {
                if (!OooO0o(childAt)) {
                    throw new IllegalArgumentException("View " + childAt + " is not a drawer");
                } else if (((BsUTWEAMAI) childAt.getLayoutParams()).Wja3o2vx62 > 0.0f) {
                    return childAt;
                }
            }
        }
        return null;
    }

    public final void Wja3o2vx62() {
        if (!this.mChildrenCanceledTouch) {
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                getChildAt(i).dispatchTouchEvent(obtain);
            }
            obtain.recycle();
            this.mChildrenCanceledTouch = true;
        }
    }

    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        if (getDescendantFocusability() != 393216) {
            int childCount = getChildCount();
            boolean z = false;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (!OooO0o(childAt)) {
                    this.mNonDrawerViews.add(childAt);
                } else if (OooO0o0(childAt)) {
                    childAt.addFocusables(arrayList, i, i2);
                    z = true;
                }
            }
            if (!z) {
                int size = this.mNonDrawerViews.size();
                for (int i4 = 0; i4 < size; i4++) {
                    View view = this.mNonDrawerViews.get(i4);
                    if (view.getVisibility() == 0) {
                        view.addFocusables(arrayList, i, i2);
                    }
                }
            }
            this.mNonDrawerViews.clear();
        }
    }

    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (cWbN6pumKk() != null || OooO0o(view)) {
            int i2 = C1550OoooOo0.HISPj7KHQ7;
            view.setImportantForAccessibility(4);
        } else {
            int i3 = C1550OoooOo0.HISPj7KHQ7;
            view.setImportantForAccessibility(1);
        }
        if (!o0000OO) {
            C1550OoooOo0.OooO0o0(view, this.mChildAccessibilityDelegate);
        }
    }

    public final View cWbN6pumKk() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((((BsUTWEAMAI) childAt.getLayoutParams()).DxDJysLV5r & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof BsUTWEAMAI) && super.checkLayoutParams(layoutParams);
    }

    public final void computeScroll() {
        int childCount = getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            f = Math.max(f, ((BsUTWEAMAI) getChildAt(i).getLayoutParams()).Wja3o2vx62);
        }
        this.mScrimOpacity = f;
        boolean SJowARcXwM = this.mLeftDragger.SJowARcXwM();
        boolean SJowARcXwM2 = this.mRightDragger.SJowARcXwM();
        if (SJowARcXwM || SJowARcXwM2) {
            int i2 = C1550OoooOo0.HISPj7KHQ7;
            postInvalidateOnAnimation();
        }
    }

    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean z;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.mScrimOpacity <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        for (int i = childCount - 1; i >= 0; i--) {
            View childAt = getChildAt(i);
            if (this.mChildHitRect == null) {
                this.mChildHitRect = new Rect();
            }
            childAt.getHitRect(this.mChildHitRect);
            if (this.mChildHitRect.contains((int) x, (int) y) && !OooO0Oo(childAt)) {
                if (!childAt.getMatrix().isIdentity()) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation((float) (getScrollX() - childAt.getLeft()), (float) (getScrollY() - childAt.getTop()));
                    Matrix matrix = childAt.getMatrix();
                    if (!matrix.isIdentity()) {
                        if (this.mChildInvertedMatrix == null) {
                            this.mChildInvertedMatrix = new Matrix();
                        }
                        matrix.invert(this.mChildInvertedMatrix);
                        obtain.transform(this.mChildInvertedMatrix);
                    }
                    z = childAt.dispatchGenericMotionEvent(obtain);
                    obtain.recycle();
                } else {
                    float scrollX = (float) (getScrollX() - childAt.getLeft());
                    float scrollY = (float) (getScrollY() - childAt.getTop());
                    motionEvent.offsetLocation(scrollX, scrollY);
                    z = childAt.dispatchGenericMotionEvent(motionEvent);
                    motionEvent.offsetLocation(-scrollX, -scrollY);
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean drawChild(Canvas canvas, View view, long j) {
        Drawable background;
        Canvas canvas2 = canvas;
        View view2 = view;
        int height = getHeight();
        boolean OooO0Oo = OooO0Oo(view);
        int width = getWidth();
        int save = canvas.save();
        int i = 0;
        if (OooO0Oo) {
            int childCount = getChildCount();
            int i2 = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt != view2 && childAt.getVisibility() == 0 && (background = childAt.getBackground()) != null && background.getOpacity() == -1 && OooO0o(childAt) && childAt.getHeight() >= height) {
                    if (eyd3OXAZgV(3, childAt)) {
                        int right = childAt.getRight();
                        if (right > i2) {
                            i2 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas2.clipRect(i2, 0, width, getHeight());
            i = i2;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas2.restoreToCount(save);
        float f = this.mScrimOpacity;
        if (f > 0.0f && OooO0Oo) {
            int i4 = this.mScrimColor;
            this.mScrimPaint.setColor((i4 & 16777215) | (((int) (((float) ((-16777216 & i4) >>> 24)) * f)) << 24));
            canvas.drawRect((float) i, 0.0f, (float) width, (float) getHeight(), this.mScrimPaint);
        } else if (this.mShadowLeftResolved != null && eyd3OXAZgV(3, view2)) {
            int intrinsicWidth = this.mShadowLeftResolved.getIntrinsicWidth();
            int right2 = view.getRight();
            float max = Math.max(0.0f, Math.min(((float) right2) / ((float) this.mLeftDragger.OooO0o0()), 1.0f));
            this.mShadowLeftResolved.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.mShadowLeftResolved.setAlpha((int) (max * 255.0f));
            this.mShadowLeftResolved.draw(canvas2);
        } else if (this.mShadowRightResolved != null && eyd3OXAZgV(5, view2)) {
            int intrinsicWidth2 = this.mShadowRightResolved.getIntrinsicWidth();
            int left2 = view.getLeft();
            float max2 = Math.max(0.0f, Math.min(((float) (getWidth() - left2)) / ((float) this.mRightDragger.OooO0o0()), 1.0f));
            this.mShadowRightResolved.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.mShadowRightResolved.setAlpha((int) (max2 * 255.0f));
            this.mShadowRightResolved.draw(canvas2);
        }
        return drawChild;
    }

    public final boolean eyd3OXAZgV(int i, View view) {
        return (OooO0O0(view) & i) == i;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, oOOO0O0O.o000oo0.BsUTWEAMAI] */
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        marginLayoutParams.HISPj7KHQ7 = 0;
        return marginLayoutParams;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, oOOO0O0O.o000oo0.BsUTWEAMAI] */
    /* JADX WARNING: type inference failed for: r0v3, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, oOOO0O0O.o000oo0.BsUTWEAMAI] */
    /* JADX WARNING: type inference failed for: r0v4, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, oOOO0O0O.o000oo0.BsUTWEAMAI] */
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof BsUTWEAMAI) {
            BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) layoutParams;
            ? marginLayoutParams = new ViewGroup.MarginLayoutParams(bsUTWEAMAI);
            marginLayoutParams.HISPj7KHQ7 = 0;
            marginLayoutParams.HISPj7KHQ7 = bsUTWEAMAI.HISPj7KHQ7;
            return marginLayoutParams;
        } else if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ? marginLayoutParams2 = new ViewGroup.MarginLayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
            marginLayoutParams2.HISPj7KHQ7 = 0;
            return marginLayoutParams2;
        } else {
            ? marginLayoutParams3 = new ViewGroup.MarginLayoutParams(layoutParams);
            marginLayoutParams3.HISPj7KHQ7 = 0;
            return marginLayoutParams3;
        }
    }

    public float getDrawerElevation() {
        if (SET_DRAWER_SHADOW_FROM_ELEVATION) {
            return this.mDrawerElevation;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.mStatusBarBackground;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mFirstLayout = true;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mFirstLayout = true;
    }

    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mDrawStatusBarBackground && this.mStatusBarBackground != null) {
            Object obj = this.mLastInsets;
            int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
            if (systemWindowInsetTop > 0) {
                this.mStatusBarBackground.setBounds(0, 0, getWidth(), systemWindowInsetTop);
                this.mStatusBarBackground.draw(canvas);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004b, code lost:
        r7 = r6.mLeftDragger.OooO00o((int) r0, (int) r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001b, code lost:
        if (r0 != 3) goto L_0x0036;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getActionMasked()
            oOOO0O0O.o000o0O0.SJowARcXwM r1 = r6.mLeftDragger
            boolean r1 = r1.OooOOoo(r7)
            oOOO0O0O.o000o0O0.SJowARcXwM r2 = r6.mRightDragger
            boolean r2 = r2.OooOOoo(r7)
            r1 = r1 | r2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L_0x0038
            if (r0 == r2) goto L_0x0031
            r7 = 2
            if (r0 == r7) goto L_0x001e
            r7 = 3
            if (r0 == r7) goto L_0x0031
            goto L_0x0036
        L_0x001e:
            oOOO0O0O.o000o0O0.SJowARcXwM r7 = r6.mLeftDragger
            boolean r7 = r7.DxDJysLV5r()
            if (r7 == 0) goto L_0x0036
            oOOO0O0O.o000oo0.R7N8DF4OVS r7 = r6.mLeftCallback
            r7.OooO0Oo()
            oOOO0O0O.o000oo0.R7N8DF4OVS r7 = r6.mRightCallback
            r7.OooO0Oo()
            goto L_0x0036
        L_0x0031:
            r6.BsUTWEAMAI(r2)
            r6.mChildrenCanceledTouch = r3
        L_0x0036:
            r7 = r3
            goto L_0x0060
        L_0x0038:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.mInitialMotionX = r0
            r6.mInitialMotionY = r7
            float r4 = r6.mScrimOpacity
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L_0x005d
            oOOO0O0O.o000o0O0.SJowARcXwM r4 = r6.mLeftDragger
            int r0 = (int) r0
            int r7 = (int) r7
            android.view.View r7 = r4.OooO00o(r0, r7)
            if (r7 == 0) goto L_0x005d
            boolean r7 = OooO0Oo(r7)
            if (r7 == 0) goto L_0x005d
            r7 = r2
            goto L_0x005e
        L_0x005d:
            r7 = r3
        L_0x005e:
            r6.mChildrenCanceledTouch = r3
        L_0x0060:
            if (r1 != 0) goto L_0x0083
            if (r7 != 0) goto L_0x0083
            int r7 = r6.getChildCount()
            r0 = r3
        L_0x0069:
            if (r0 >= r7) goto L_0x007d
            android.view.View r1 = r6.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            oOOO0O0O.o000oo0.BsUTWEAMAI r1 = (oOOO0O0O.o000oo0.BsUTWEAMAI) r1
            boolean r1 = r1.eyd3OXAZgV
            if (r1 == 0) goto L_0x007a
            goto L_0x0083
        L_0x007a:
            int r0 = r0 + 1
            goto L_0x0069
        L_0x007d:
            boolean r7 = r6.mChildrenCanceledTouch
            if (r7 == 0) goto L_0x0082
            goto L_0x0083
        L_0x0082:
            r2 = r3
        L_0x0083:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || SJowARcXwM() == null) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        View SJowARcXwM = SJowARcXwM();
        if (SJowARcXwM != null && OyIbF7L6XB(SJowARcXwM) == 0) {
            BsUTWEAMAI(false);
        }
        return SJowARcXwM != null;
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        WindowInsets rootWindowInsets;
        float f;
        int i5;
        boolean z2 = true;
        this.mInLayout = true;
        int i6 = i3 - i;
        int childCount = getChildCount();
        int i7 = 0;
        while (i7 < childCount) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) childAt.getLayoutParams();
                if (OooO0Oo(childAt)) {
                    int i8 = bsUTWEAMAI.leftMargin;
                    childAt.layout(i8, bsUTWEAMAI.topMargin, childAt.getMeasuredWidth() + i8, childAt.getMeasuredHeight() + bsUTWEAMAI.topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (eyd3OXAZgV(3, childAt)) {
                        float f2 = (float) measuredWidth;
                        i5 = (-measuredWidth) + ((int) (bsUTWEAMAI.Wja3o2vx62 * f2));
                        f = ((float) (measuredWidth + i5)) / f2;
                    } else {
                        float f3 = (float) measuredWidth;
                        int i9 = i6 - ((int) (bsUTWEAMAI.Wja3o2vx62 * f3));
                        f = ((float) (i6 - i9)) / f3;
                        i5 = i9;
                    }
                    boolean z3 = f != bsUTWEAMAI.Wja3o2vx62 ? z2 : false;
                    int i10 = bsUTWEAMAI.HISPj7KHQ7 & 112;
                    if (i10 == 16) {
                        int i11 = i4 - i2;
                        int i12 = (i11 - measuredHeight) / 2;
                        int i13 = bsUTWEAMAI.topMargin;
                        if (i12 < i13) {
                            i12 = i13;
                        } else {
                            int i14 = i12 + measuredHeight;
                            int i15 = i11 - bsUTWEAMAI.bottomMargin;
                            if (i14 > i15) {
                                i12 = i15 - measuredHeight;
                            }
                        }
                        childAt.layout(i5, i12, measuredWidth + i5, measuredHeight + i12);
                    } else if (i10 != 80) {
                        int i16 = bsUTWEAMAI.topMargin;
                        childAt.layout(i5, i16, measuredWidth + i5, measuredHeight + i16);
                    } else {
                        int i17 = i4 - i2;
                        childAt.layout(i5, (i17 - bsUTWEAMAI.bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i5, i17 - bsUTWEAMAI.bottomMargin);
                    }
                    if (z3) {
                        OooOO0O(childAt, f);
                    }
                    int i18 = bsUTWEAMAI.Wja3o2vx62 > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i18) {
                        childAt.setVisibility(i18);
                    }
                }
            }
            i7++;
            z2 = true;
        }
        if (sEdgeSizeUsingSystemGestureInsets && (rootWindowInsets = getRootWindowInsets()) != null) {
            oOOO0O0O.o000Oo00.eyd3OXAZgV OyIbF7L6XB = oo0o0Oo.OooOOO((View) null, rootWindowInsets).OyIbF7L6XB();
            C1602SJowARcXwM sJowARcXwM = this.mLeftDragger;
            sJowARcXwM.OooOOOO(Math.max(sJowARcXwM.OooO0Oo(), OyIbF7L6XB.HISPj7KHQ7));
            C1602SJowARcXwM sJowARcXwM2 = this.mRightDragger;
            sJowARcXwM2.OooOOOO(Math.max(sJowARcXwM2.OooO0Oo(), OyIbF7L6XB.eyd3OXAZgV));
        }
        this.mInLayout = false;
        this.mFirstLayout = false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0049  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onMeasure(int r18, int r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = 3
            int r3 = android.view.View.MeasureSpec.getMode(r18)
            int r4 = android.view.View.MeasureSpec.getMode(r19)
            int r5 = android.view.View.MeasureSpec.getSize(r18)
            int r6 = android.view.View.MeasureSpec.getSize(r19)
            r7 = 1073741824(0x40000000, float:2.0)
            if (r3 != r7) goto L_0x0019
            if (r4 == r7) goto L_0x0027
        L_0x0019:
            boolean r8 = r17.isInEditMode()
            if (r8 == 0) goto L_0x01a7
            r8 = 300(0x12c, float:4.2E-43)
            if (r3 != 0) goto L_0x0024
            r5 = r8
        L_0x0024:
            if (r4 != 0) goto L_0x0027
            r6 = r8
        L_0x0027:
            r0.setMeasuredDimension(r5, r6)
            java.lang.Object r3 = r0.mLastInsets
            r4 = 0
            if (r3 == 0) goto L_0x0039
            int r3 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            boolean r3 = r17.getFitsSystemWindows()
            if (r3 == 0) goto L_0x0039
            r3 = 1
            goto L_0x003a
        L_0x0039:
            r3 = r4
        L_0x003a:
            int r8 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            int r8 = r17.getLayoutDirection()
            int r9 = r17.getChildCount()
            r10 = r4
            r11 = r10
            r12 = r11
        L_0x0047:
            if (r10 >= r9) goto L_0x01a6
            android.view.View r13 = r0.getChildAt(r10)
            int r14 = r13.getVisibility()
            r15 = 8
            if (r14 != r15) goto L_0x0058
            r2 = r7
            goto L_0x00fe
        L_0x0058:
            android.view.ViewGroup$LayoutParams r14 = r13.getLayoutParams()
            oOOO0O0O.o000oo0.BsUTWEAMAI r14 = (oOOO0O0O.o000oo0.BsUTWEAMAI) r14
            if (r3 == 0) goto L_0x00dd
            int r2 = r14.HISPj7KHQ7
            int r2 = android.view.Gravity.getAbsoluteGravity(r2, r8)
            boolean r16 = r13.getFitsSystemWindows()
            if (r16 == 0) goto L_0x009a
            java.lang.Object r7 = r0.mLastInsets
            android.view.WindowInsets r7 = (android.view.WindowInsets) r7
            if (r2 != r1) goto L_0x0083
            int r2 = r7.getSystemWindowInsetLeft()
            int r1 = r7.getSystemWindowInsetTop()
            int r15 = r7.getSystemWindowInsetBottom()
            android.view.WindowInsets r7 = r7.replaceSystemWindowInsets(r2, r1, r4, r15)
            goto L_0x0096
        L_0x0083:
            r1 = 5
            if (r2 != r1) goto L_0x0096
            int r1 = r7.getSystemWindowInsetTop()
            int r2 = r7.getSystemWindowInsetRight()
            int r15 = r7.getSystemWindowInsetBottom()
            android.view.WindowInsets r7 = r7.replaceSystemWindowInsets(r4, r1, r2, r15)
        L_0x0096:
            r13.dispatchApplyWindowInsets(r7)
            goto L_0x00dd
        L_0x009a:
            java.lang.Object r1 = r0.mLastInsets
            android.view.WindowInsets r1 = (android.view.WindowInsets) r1
            r7 = 3
            if (r2 != r7) goto L_0x00b2
            int r2 = r1.getSystemWindowInsetLeft()
            int r7 = r1.getSystemWindowInsetTop()
            int r15 = r1.getSystemWindowInsetBottom()
            android.view.WindowInsets r1 = r1.replaceSystemWindowInsets(r2, r7, r4, r15)
            goto L_0x00c5
        L_0x00b2:
            r7 = 5
            if (r2 != r7) goto L_0x00c5
            int r2 = r1.getSystemWindowInsetTop()
            int r7 = r1.getSystemWindowInsetRight()
            int r15 = r1.getSystemWindowInsetBottom()
            android.view.WindowInsets r1 = r1.replaceSystemWindowInsets(r4, r2, r7, r15)
        L_0x00c5:
            int r2 = r1.getSystemWindowInsetLeft()
            r14.leftMargin = r2
            int r2 = r1.getSystemWindowInsetTop()
            r14.topMargin = r2
            int r2 = r1.getSystemWindowInsetRight()
            r14.rightMargin = r2
            int r1 = r1.getSystemWindowInsetBottom()
            r14.bottomMargin = r1
        L_0x00dd:
            boolean r1 = OooO0Oo(r13)
            if (r1 == 0) goto L_0x0105
            int r1 = r14.leftMargin
            int r1 = r5 - r1
            int r2 = r14.rightMargin
            int r1 = r1 - r2
            r2 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r2)
            int r7 = r14.topMargin
            int r7 = r6 - r7
            int r14 = r14.bottomMargin
            int r7 = r7 - r14
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r2)
            r13.measure(r1, r7)
        L_0x00fe:
            r1 = r18
            r14 = r19
        L_0x0102:
            r2 = 1
            goto L_0x017f
        L_0x0105:
            r2 = 1073741824(0x40000000, float:2.0)
            boolean r1 = OooO0o(r13)
            if (r1 == 0) goto L_0x0185
            boolean r1 = SET_DRAWER_SHADOW_FROM_ELEVATION
            if (r1 == 0) goto L_0x011e
            float r1 = oOOO0O0O.o000Oooo.C1545OoooO00.BsUTWEAMAI(r13)
            float r7 = r0.mDrawerElevation
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 == 0) goto L_0x011e
            oOOO0O0O.o000Oooo.C1545OoooO00.OooO0OO(r13, r7)
        L_0x011e:
            int r1 = r0.OooO0O0(r13)
            r7 = r1 & 7
            r15 = 3
            if (r7 != r15) goto L_0x0129
            r15 = 1
            goto L_0x012a
        L_0x0129:
            r15 = r4
        L_0x012a:
            if (r15 == 0) goto L_0x012e
            if (r11 != 0) goto L_0x0132
        L_0x012e:
            if (r15 != 0) goto L_0x0158
            if (r12 == 0) goto L_0x0158
        L_0x0132:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Child drawer has absolute gravity "
            r3.<init>(r4)
            r4 = 3
            r5 = r1 & 3
            if (r5 == r4) goto L_0x014c
            r4 = 5
            r1 = r1 & r4
            if (r1 != r4) goto L_0x0147
            java.lang.String r1 = "RIGHT"
            goto L_0x014e
        L_0x0147:
            java.lang.String r1 = java.lang.Integer.toHexString(r7)
            goto L_0x014e
        L_0x014c:
            java.lang.String r1 = "LEFT"
        L_0x014e:
            java.lang.String r4 = " but this DrawerLayout already has a drawer view along that edge"
            java.lang.String r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0oO(r3, r1, r4)
            r2.<init>(r1)
            throw r2
        L_0x0158:
            r1 = 3
            if (r15 == 0) goto L_0x015d
            r11 = 1
            goto L_0x015e
        L_0x015d:
            r12 = 1
        L_0x015e:
            int r7 = r0.mMinDrawerMargin
            int r15 = r14.leftMargin
            int r7 = r7 + r15
            int r15 = r14.rightMargin
            int r7 = r7 + r15
            int r15 = r14.width
            r1 = r18
            int r7 = android.view.ViewGroup.getChildMeasureSpec(r1, r7, r15)
            int r15 = r14.topMargin
            int r2 = r14.bottomMargin
            int r15 = r15 + r2
            int r2 = r14.height
            r14 = r19
            int r2 = android.view.ViewGroup.getChildMeasureSpec(r14, r15, r2)
            r13.measure(r7, r2)
            goto L_0x0102
        L_0x017f:
            int r10 = r10 + r2
            r1 = 3
            r7 = 1073741824(0x40000000, float:2.0)
            goto L_0x0047
        L_0x0185:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Child "
            r2.<init>(r3)
            r2.append(r13)
            java.lang.String r3 = " at index "
            r2.append(r3)
            r2.append(r10)
            java.lang.String r3 = " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x01a6:
            return
        L_0x01a7:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "DrawerLayout must be measured with MeasureSpec.EXACTLY."
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onMeasure(int, int):void");
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        View R7N8DF4OVS;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.HISPj7KHQ7());
        int i = savedState.o0000OO;
        if (!(i == 0 || (R7N8DF4OVS = R7N8DF4OVS(i)) == null)) {
            OooO0oO(R7N8DF4OVS);
        }
        int i2 = savedState.o0000OOO;
        if (i2 != 3) {
            OooOO0(i2, 3);
        }
        int i3 = savedState.o0000OOo;
        if (i3 != 3) {
            OooOO0(i3, 5);
        }
        int i4 = savedState.o0000Oo0;
        if (i4 != 3) {
            OooOO0(i4, 8388611);
        }
        int i5 = savedState.o0000Oo;
        if (i5 != 3) {
            OooOO0(i5, 8388613);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0047  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onRtlPropertiesChanged(int r3) {
        /*
            r2 = this;
            boolean r3 = SET_DRAWER_SHADOW_FROM_ELEVATION
            if (r3 == 0) goto L_0x0005
            goto L_0x005b
        L_0x0005:
            int r3 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            int r3 = r2.getLayoutDirection()
            if (r3 != 0) goto L_0x001d
            android.graphics.drawable.Drawable r0 = r2.mShadowStart
            if (r0 == 0) goto L_0x002d
            boolean r1 = r0.isAutoMirrored()
            if (r1 == 0) goto L_0x001a
            r0.setLayoutDirection(r3)
        L_0x001a:
            android.graphics.drawable.Drawable r3 = r2.mShadowStart
            goto L_0x002f
        L_0x001d:
            android.graphics.drawable.Drawable r0 = r2.mShadowEnd
            if (r0 == 0) goto L_0x002d
            boolean r1 = r0.isAutoMirrored()
            if (r1 == 0) goto L_0x002a
            r0.setLayoutDirection(r3)
        L_0x002a:
            android.graphics.drawable.Drawable r3 = r2.mShadowEnd
            goto L_0x002f
        L_0x002d:
            android.graphics.drawable.Drawable r3 = r2.mShadowLeft
        L_0x002f:
            r2.mShadowLeftResolved = r3
            int r3 = r2.getLayoutDirection()
            if (r3 != 0) goto L_0x0047
            android.graphics.drawable.Drawable r0 = r2.mShadowEnd
            if (r0 == 0) goto L_0x0057
            boolean r1 = r0.isAutoMirrored()
            if (r1 == 0) goto L_0x0044
            r0.setLayoutDirection(r3)
        L_0x0044:
            android.graphics.drawable.Drawable r3 = r2.mShadowEnd
            goto L_0x0059
        L_0x0047:
            android.graphics.drawable.Drawable r0 = r2.mShadowStart
            if (r0 == 0) goto L_0x0057
            boolean r1 = r0.isAutoMirrored()
            if (r1 == 0) goto L_0x0054
            r0.setLayoutDirection(r3)
        L_0x0054:
            android.graphics.drawable.Drawable r3 = r2.mShadowStart
            goto L_0x0059
        L_0x0057:
            android.graphics.drawable.Drawable r3 = r2.mShadowRight
        L_0x0059:
            r2.mShadowRightResolved = r3
        L_0x005b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onRtlPropertiesChanged(int):void");
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [androidx.drawerlayout.widget.DrawerLayout$SavedState, android.os.Parcelable, androidx.customview.view.AbsSavedState] */
    public final Parcelable onSaveInstanceState() {
        BsUTWEAMAI bsUTWEAMAI;
        ? absSavedState = new AbsSavedState(super.onSaveInstanceState());
        absSavedState.o0000OO = 0;
        int childCount = getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            }
            bsUTWEAMAI = (BsUTWEAMAI) getChildAt(i).getLayoutParams();
            int i2 = bsUTWEAMAI.DxDJysLV5r;
            boolean z = true;
            boolean z2 = i2 == 1;
            if (i2 != 2) {
                z = false;
            }
            if (z2 || z) {
                absSavedState.o0000OO = bsUTWEAMAI.HISPj7KHQ7;
            } else {
                i++;
            }
        }
        absSavedState.o0000OO = bsUTWEAMAI.HISPj7KHQ7;
        absSavedState.o0000OOO = this.mLockModeLeft;
        absSavedState.o0000OOo = this.mLockModeRight;
        absSavedState.o0000Oo0 = this.mLockModeStart;
        absSavedState.o0000Oo = this.mLockModeEnd;
        return absSavedState;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0058, code lost:
        if (OyIbF7L6XB(r7) != 2) goto L_0x005b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            oOOO0O0O.o000o0O0.SJowARcXwM r0 = r6.mLeftDragger
            r0.OooO(r7)
            oOOO0O0O.o000o0O0.SJowARcXwM r0 = r6.mRightDragger
            r0.OooO(r7)
            int r0 = r7.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x005f
            if (r0 == r2) goto L_0x0020
            r7 = 3
            if (r0 == r7) goto L_0x001a
            goto L_0x006d
        L_0x001a:
            r6.BsUTWEAMAI(r2)
            r6.mChildrenCanceledTouch = r1
            goto L_0x006d
        L_0x0020:
            float r0 = r7.getX()
            float r7 = r7.getY()
            oOOO0O0O.o000o0O0.SJowARcXwM r3 = r6.mLeftDragger
            int r4 = (int) r0
            int r5 = (int) r7
            android.view.View r3 = r3.OooO00o(r4, r5)
            if (r3 == 0) goto L_0x005a
            boolean r3 = OooO0Oo(r3)
            if (r3 == 0) goto L_0x005a
            float r3 = r6.mInitialMotionX
            float r0 = r0 - r3
            float r3 = r6.mInitialMotionY
            float r7 = r7 - r3
            oOOO0O0O.o000o0O0.SJowARcXwM r3 = r6.mLeftDragger
            int r3 = r3.OooO0o()
            float r0 = r0 * r0
            float r7 = r7 * r7
            float r7 = r7 + r0
            int r3 = r3 * r3
            float r0 = (float) r3
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 >= 0) goto L_0x005a
            android.view.View r7 = r6.cWbN6pumKk()
            if (r7 == 0) goto L_0x005a
            int r7 = r6.OyIbF7L6XB(r7)
            r0 = 2
            if (r7 != r0) goto L_0x005b
        L_0x005a:
            r1 = r2
        L_0x005b:
            r6.BsUTWEAMAI(r1)
            goto L_0x006d
        L_0x005f:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.mInitialMotionX = r0
            r6.mInitialMotionY = r7
            r6.mChildrenCanceledTouch = r1
        L_0x006d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z) {
            BsUTWEAMAI(true);
        }
    }

    public final void requestLayout() {
        if (!this.mInLayout) {
            super.requestLayout();
        }
    }

    public void setDrawerElevation(float f) {
        this.mDrawerElevation = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (OooO0o(childAt)) {
                float f2 = this.mDrawerElevation;
                int i2 = C1550OoooOo0.HISPj7KHQ7;
                C1545OoooO00.OooO0OO(childAt, f2);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(DxDJysLV5r dxDJysLV5r) {
        DxDJysLV5r dxDJysLV5r2 = this.mListener;
        if (dxDJysLV5r2 != null) {
            OooO0oo(dxDJysLV5r2);
        }
        if (dxDJysLV5r != null) {
            HISPj7KHQ7(dxDJysLV5r);
        }
        this.mListener = dxDJysLV5r;
    }

    public void setDrawerLockMode(int i) {
        OooOO0(i, 3);
        OooOO0(i, 5);
    }

    public void setScrimColor(int i) {
        this.mScrimColor = i;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.mStatusBarBackground = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i) {
        this.mStatusBarBackground = new ColorDrawable(i);
        invalidate();
    }

    public void setStatusBarBackground(int i) {
        this.mStatusBarBackground = i != 0 ? Wja3o2vx62.getDrawable(getContext(), i) : null;
        invalidate();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, oOOO0O0O.o000oo0.BsUTWEAMAI] */
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(context, attributeSet);
        marginLayoutParams.HISPj7KHQ7 = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o0000OO0);
        marginLayoutParams.HISPj7KHQ7 = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
        return marginLayoutParams;
    }
}
