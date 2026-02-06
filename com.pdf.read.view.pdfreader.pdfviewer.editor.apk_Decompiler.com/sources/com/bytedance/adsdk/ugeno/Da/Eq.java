package com.bytedance.adsdk.ugeno.Da;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class Eq extends ViewGroup {
    private static final Comparator<vDE> eV = new Comparator<vDE>() {
        /* renamed from: Is */
        public int compare(vDE vde, vDE vde2) {
            return vde.vDE - vde2.vDE;
        }
    };
    private static final Da fbV = new Da();
    private static final Interpolator rJU = new Interpolator() {
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    static final int[] vDE = {16842931};
    private int Ayh = -1;
    private boolean Bm;
    private final vDE Da = new vDE();
    private boolean DaZ;
    private boolean Dr = false;
    private int Dv;
    int EM;
    vDE Eq;
    private int HO;
    private int Hnc;
    private int ID;
    private int Is;
    private float JB;
    private int Ki;
    private eV Lv;
    private int OD;
    private Parcelable PLq = null;
    private boolean SFV;
    private boolean SSI;
    private int Tf;
    private EM UJ;
    private boolean UYW;
    private final Rect VH = new Rect();
    private VelocityTracker Vf;
    private boolean Xfp;
    private int YWK;
    private int Zc;
    private float Zgl;
    private boolean aW;
    private final ArrayList<vDE> bTR = new ArrayList<>();
    private int by;
    private ArrayList<View> cW;
    private ClassLoader eAq = null;
    private float feP = Float.MAX_VALUE;
    private int hi = 1;
    private int iEF;
    private float jT;
    private List<Object> lc;
    private int mKm = 0;
    private int nO = -1;
    private int oGK;
    private EM pM;
    private int qE;
    private boolean qeX = true;
    private List<EM> sIi;
    private EdgeEffect sO;
    private rJU sWS;
    private float sp;
    private Drawable uQ;
    private int vH;
    private EdgeEffect vNj;
    private int vW;
    private Scroller vZ;
    private float ySz = -3.4028235E38f;
    private boolean zN;
    private final Runnable zcA = new Runnable() {
        public void run() {
            Eq.this.setScrollState(0);
            Eq.this.Eq();
        }
    };

    public static class Da implements Comparator<View> {
        /* renamed from: Is */
        public int compare(View view, View view2) {
            C0032Eq eq = (C0032Eq) view.getLayoutParams();
            C0032Eq eq2 = (C0032Eq) view2.getLayoutParams();
            boolean z = eq.Is;
            return z != eq2.Is ? z ? 1 : -1 : eq.eV - eq2.eV;
        }
    }

    public interface EM {
        void Is(int i, float f, int i2);

        void PLq(int i);

        void eAq(int i);
    }

    @Inherited
    @Target({ElementType.TYPE})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Is {
    }

    public static class bTR extends Is {
        public static final Parcelable.Creator<bTR> CREATOR = new Parcelable.ClassLoaderCreator<bTR>() {
            /* renamed from: Is */
            public bTR createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new bTR(parcel, classLoader);
            }

            /* renamed from: Is */
            public bTR createFromParcel(Parcel parcel) {
                return new bTR(parcel, (ClassLoader) null);
            }

            /* renamed from: Is */
            public bTR[] newArray(int i) {
                return new bTR[i];
            }
        };
        ClassLoader EM;
        Parcelable Eq;
        int vDE;

        public bTR(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("FragmentPager.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" position=");
            return C2371HISPj7KHQ7.OooO0o0(sb, this.vDE, "}");
        }

        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.vDE);
            parcel.writeParcelable(this.Eq, i);
        }

        public bTR(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.vDE = parcel.readInt();
            this.Eq = parcel.readParcelable(classLoader);
            this.EM = classLoader;
        }
    }

    public interface eV {
        void Is(View view, float f);
    }

    public class rJU extends DataSetObserver {
        public rJU() {
        }

        public void onChanged() {
            Eq.this.vDE();
        }

        public void onInvalidated() {
            Eq.this.vDE();
        }
    }

    public static class vDE {
        float EM;
        boolean Eq;
        Object Is;
        float eV;
        int vDE;
    }

    public Eq(Context context) {
        super(context);
        Is();
    }

    private boolean Da() {
        this.Ayh = -1;
        nO();
        this.sO.onRelease();
        this.vNj.onRelease();
        return this.sO.isFinished() || this.vNj.isFinished();
    }

    private boolean EM(int i) {
        if (this.bTR.size() != 0) {
            vDE VH2 = VH();
            int clientWidth = getClientWidth();
            int i2 = this.YWK;
            int i3 = clientWidth + i2;
            float f = (float) clientWidth;
            int i4 = VH2.vDE;
            float f2 = ((((float) i) / f) - VH2.eV) / (VH2.EM + (((float) i2) / f));
            this.SFV = false;
            Is(i4, f2, (int) (((float) i3) * f2));
            if (this.SFV) {
                return true;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        } else if (this.qeX) {
            return false;
        } else {
            this.SFV = false;
            Is(0, 0.0f, 0);
            if (this.SFV) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
    }

    private vDE VH() {
        int i;
        int clientWidth = getClientWidth();
        float f = 0.0f;
        float scrollX = clientWidth > 0 ? ((float) getScrollX()) / ((float) clientWidth) : 0.0f;
        float f2 = clientWidth > 0 ? ((float) this.YWK) / ((float) clientWidth) : 0.0f;
        int i2 = 0;
        boolean z = true;
        vDE vde = null;
        int i3 = -1;
        float f3 = 0.0f;
        while (i2 < this.bTR.size()) {
            vDE vde2 = this.bTR.get(i2);
            if (!z && vde2.vDE != (i = i3 + 1)) {
                vde2 = this.Da;
                vde2.eV = f + f3 + f2;
                vde2.vDE = i;
                vde2.EM = this.Eq.Is(i);
                i2--;
            }
            vDE vde3 = vde2;
            f = vde3.eV;
            float f4 = vde3.EM + f + f2;
            if (!z && scrollX < f) {
                return vde;
            }
            if (scrollX < f4 || i2 == this.bTR.size() - 1) {
                return vde3;
            }
            int i4 = vde3.vDE;
            float f5 = vde3.EM;
            i2++;
            z = false;
            vDE vde4 = vde3;
            i3 = i4;
            f3 = f5;
            vde = vde4;
        }
        return vde;
    }

    private void bTR() {
        if (this.vH != 0) {
            ArrayList<View> arrayList = this.cW;
            if (arrayList == null) {
                this.cW = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.cW.add(getChildAt(i));
            }
            Collections.sort(this.cW, fbV);
        }
    }

    private void eV(int i) {
        EM em = this.UJ;
        if (em != null) {
            em.PLq(i);
        }
        List<EM> list = this.sIi;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                EM em2 = this.sIi.get(i2);
                if (em2 != null) {
                    em2.PLq(i);
                }
            }
        }
        EM em3 = this.pM;
        if (em3 != null) {
            em3.PLq(i);
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void nO() {
        this.zN = false;
        this.aW = false;
        VelocityTracker velocityTracker = this.Vf;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.Vf = null;
        }
    }

    private void rJU() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((C0032Eq) getChildAt(i).getLayoutParams()).Is) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.DaZ != z) {
            this.DaZ = z;
        }
    }

    public void Eq() {
        Is(this.EM);
    }

    public void Is() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.vZ = new Scroller(context, rJU);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.Tf = viewConfiguration.getScaledPagingTouchSlop();
        this.Ki = (int) (400.0f * f);
        this.oGK = viewConfiguration.getScaledMaximumFlingVelocity();
        this.sO = new EdgeEffect(context);
        this.vNj = new EdgeEffect(context);
        this.qE = (int) (25.0f * f);
        this.OD = (int) (2.0f * f);
        this.vW = (int) (f * 16.0f);
    }

    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        vDE Is2;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (Is2 = Is(childAt)) != null && Is2.vDE == this.EM) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability == 262144 && size != arrayList.size()) || !isFocusable()) {
            return;
        }
        if ((i2 & 1) != 1 || !isInTouchMode() || isFocusableInTouchMode()) {
            arrayList.add(this);
        }
    }

    public void addTouchables(ArrayList<View> arrayList) {
        vDE Is2;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (Is2 = Is(childAt)) != null && Is2.vDE == this.EM) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C0032Eq eq = (C0032Eq) layoutParams;
        boolean Eq2 = eq.Is | Eq(view);
        eq.Is = Eq2;
        if (!this.Xfp) {
            super.addView(view, i, layoutParams);
        } else if (!Eq2) {
            eq.EM = true;
            addViewInLayout(view, i, layoutParams);
        } else {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
    }

    public boolean canScrollHorizontally(int i) {
        if (this.Eq == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.ySz)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.feP));
    }

    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0032Eq) && super.checkLayoutParams(layoutParams);
    }

    public void computeScroll() {
        this.Bm = true;
        if (this.vZ.isFinished() || !this.vZ.computeScrollOffset()) {
            Is(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.vZ.getCurrX();
        int currY = this.vZ.getCurrY();
        if (!(scrollX == currX && scrollY == currY)) {
            scrollTo(currX, currY);
            if (!EM(currX)) {
                this.vZ.abortAnimation();
                scrollTo(0, currY);
            }
        }
        postInvalidateOnAnimation();
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || Is(keyEvent);
    }

    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        vDE Is2;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (Is2 = Is(childAt)) != null && Is2.vDE == this.EM && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    public void draw(Canvas canvas) {
        vDE vde;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (vde = this.Eq) != null && vde.Is() > 1)) {
            if (!this.sO.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((float) (getPaddingTop() + (-height)), this.ySz * ((float) width));
                this.sO.setSize(height, width);
                z = this.sO.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.vNj.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate((float) (-getPaddingTop()), (-(this.feP + 1.0f)) * ((float) width2));
                this.vNj.setSize(height2, width2);
                z |= this.vNj.draw(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.sO.finish();
            this.vNj.finish();
        }
        if (z) {
            postInvalidateOnAnimation();
        }
    }

    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.uQ;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0032Eq();
    }

    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public vDE getAdapter() {
        return this.Eq;
    }

    public int getChildDrawingOrder(int i, int i2) {
        if (this.vH == 2) {
            i2 = (i - 1) - i2;
        }
        return ((C0032Eq) this.cW.get(i2).getLayoutParams()).rJU;
    }

    public int getCurrentItem() {
        return this.EM;
    }

    public int getOffscreenPageLimit() {
        return this.hi;
    }

    public int getPageMargin() {
        return this.YWK;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.qeX = true;
    }

    public void onDetachedFromWindow() {
        removeCallbacks(this.zcA);
        Scroller scroller = this.vZ;
        if (scroller != null && !scroller.isFinished()) {
            this.vZ.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0064  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onDraw(android.graphics.Canvas r18) {
        /*
            r17 = this;
            r0 = r17
            super.onDraw(r18)
            int r1 = r0.YWK
            if (r1 <= 0) goto L_0x00a8
            android.graphics.drawable.Drawable r1 = r0.uQ
            if (r1 == 0) goto L_0x00a8
            java.util.ArrayList<com.bytedance.adsdk.ugeno.Da.Eq$vDE> r1 = r0.bTR
            int r1 = r1.size()
            if (r1 <= 0) goto L_0x00a8
            com.bytedance.adsdk.ugeno.Da.vDE r1 = r0.Eq
            if (r1 == 0) goto L_0x00a8
            int r1 = r17.getScrollX()
            int r2 = r17.getWidth()
            int r3 = r0.YWK
            float r3 = (float) r3
            float r4 = (float) r2
            float r3 = r3 / r4
            java.util.ArrayList<com.bytedance.adsdk.ugeno.Da.Eq$vDE> r5 = r0.bTR
            r6 = 0
            java.lang.Object r5 = r5.get(r6)
            com.bytedance.adsdk.ugeno.Da.Eq$vDE r5 = (com.bytedance.adsdk.ugeno.Da.Eq.vDE) r5
            float r7 = r5.eV
            java.util.ArrayList<com.bytedance.adsdk.ugeno.Da.Eq$vDE> r8 = r0.bTR
            int r8 = r8.size()
            int r9 = r5.vDE
            java.util.ArrayList<com.bytedance.adsdk.ugeno.Da.Eq$vDE> r10 = r0.bTR
            int r11 = r8 + -1
            java.lang.Object r10 = r10.get(r11)
            com.bytedance.adsdk.ugeno.Da.Eq$vDE r10 = (com.bytedance.adsdk.ugeno.Da.Eq.vDE) r10
            int r10 = r10.vDE
        L_0x0045:
            if (r9 >= r10) goto L_0x00a8
        L_0x0047:
            int r11 = r5.vDE
            if (r9 <= r11) goto L_0x0058
            if (r6 >= r8) goto L_0x0058
            java.util.ArrayList<com.bytedance.adsdk.ugeno.Da.Eq$vDE> r5 = r0.bTR
            int r6 = r6 + 1
            java.lang.Object r5 = r5.get(r6)
            com.bytedance.adsdk.ugeno.Da.Eq$vDE r5 = (com.bytedance.adsdk.ugeno.Da.Eq.vDE) r5
            goto L_0x0047
        L_0x0058:
            if (r9 != r11) goto L_0x0064
            float r7 = r5.eV
            float r11 = r5.EM
            float r12 = r7 + r11
            float r12 = r12 * r4
            float r7 = r7 + r11
            float r7 = r7 + r3
            goto L_0x0070
        L_0x0064:
            com.bytedance.adsdk.ugeno.Da.vDE r11 = r0.Eq
            float r11 = r11.Is((int) r9)
            float r12 = r7 + r11
            float r12 = r12 * r4
            float r11 = r11 + r3
            float r11 = r11 + r7
            r7 = r11
        L_0x0070:
            int r11 = r0.YWK
            float r11 = (float) r11
            float r11 = r11 + r12
            float r13 = (float) r1
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 <= 0) goto L_0x0098
            android.graphics.drawable.Drawable r11 = r0.uQ
            int r13 = java.lang.Math.round(r12)
            int r14 = r0.ID
            int r15 = r0.YWK
            float r15 = (float) r15
            float r15 = r15 + r12
            int r15 = java.lang.Math.round(r15)
            r16 = r3
            int r3 = r0.Dv
            r11.setBounds(r13, r14, r15, r3)
            android.graphics.drawable.Drawable r3 = r0.uQ
            r11 = r18
            r3.draw(r11)
            goto L_0x009c
        L_0x0098:
            r11 = r18
            r16 = r3
        L_0x009c:
            int r3 = r1 + r2
            float r3 = (float) r3
            int r3 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r3 > 0) goto L_0x00a8
            int r9 = r9 + 1
            r3 = r16
            goto L_0x0045
        L_0x00a8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.Da.Eq.onDraw(android.graphics.Canvas):void");
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int findPointerIndex;
        MotionEvent motionEvent2 = motionEvent;
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            Da();
            return false;
        }
        if (action != 0) {
            if (this.zN) {
                return true;
            }
            if (this.aW) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.Zgl = x;
            this.JB = x;
            float y = motionEvent.getY();
            this.sp = y;
            this.jT = y;
            this.Ayh = motionEvent2.getPointerId(0);
            this.aW = false;
            this.Bm = true;
            this.vZ.computeScrollOffset();
            if (this.mKm != 2 || Math.abs(this.vZ.getFinalX() - this.vZ.getCurrX()) <= this.OD) {
                Is(false);
                this.zN = false;
            } else {
                this.vZ.abortAnimation();
                this.SSI = false;
                Eq();
                this.zN = true;
                Eq(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.Ayh;
            if (!(i == -1 || (findPointerIndex = motionEvent2.findPointerIndex(i)) == -1)) {
                float x2 = motionEvent2.getX(findPointerIndex);
                float f = x2 - this.JB;
                float abs = Math.abs(f);
                float y2 = motionEvent2.getY(findPointerIndex);
                float abs2 = Math.abs(y2 - this.sp);
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i2 != 0 && !Is(this.JB, f)) {
                    if (Is(this, false, (int) f, (int) x2, (int) y2)) {
                        this.JB = x2;
                        this.jT = y2;
                        this.aW = true;
                        return false;
                    }
                }
                int i3 = this.Tf;
                if (abs > ((float) i3) && abs * 0.5f > abs2) {
                    this.zN = true;
                    Eq(true);
                    setScrollState(1);
                    this.JB = i2 > 0 ? this.Zgl + ((float) this.Tf) : this.Zgl - ((float) this.Tf);
                    this.jT = y2;
                    setScrollingCacheEnabled(true);
                } else if (abs2 > ((float) i3)) {
                    this.aW = true;
                }
                if (this.zN && vDE(x2)) {
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 6) {
            Is(motionEvent);
        }
        if (this.Vf == null) {
            this.Vf = VelocityTracker.obtain();
        }
        this.Vf.addMovement(motionEvent2);
        return this.zN;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0094  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            r18 = this;
            r0 = r18
            int r1 = r18.getChildCount()
            int r2 = r22 - r20
            int r3 = r23 - r21
            int r4 = r18.getPaddingLeft()
            int r5 = r18.getPaddingTop()
            int r6 = r18.getPaddingRight()
            int r7 = r18.getPaddingBottom()
            int r8 = r18.getScrollX()
            r10 = 0
            r11 = 0
        L_0x0020:
            r12 = 8
            if (r10 >= r1) goto L_0x00b8
            android.view.View r13 = r0.getChildAt(r10)
            int r14 = r13.getVisibility()
            if (r14 == r12) goto L_0x00b4
            android.view.ViewGroup$LayoutParams r12 = r13.getLayoutParams()
            com.bytedance.adsdk.ugeno.Da.Eq$Eq r12 = (com.bytedance.adsdk.ugeno.Da.Eq.C0032Eq) r12
            boolean r14 = r12.Is
            if (r14 == 0) goto L_0x00b4
            int r12 = r12.vDE
            r14 = r12 & 7
            r12 = r12 & 112(0x70, float:1.57E-43)
            r15 = 1
            if (r14 == r15) goto L_0x0061
            r15 = 3
            if (r14 == r15) goto L_0x005b
            r15 = 5
            if (r14 == r15) goto L_0x0049
            r14 = r4
            goto L_0x006e
        L_0x0049:
            int r14 = r2 - r6
            int r15 = r13.getMeasuredWidth()
            int r14 = r14 - r15
            int r15 = r13.getMeasuredWidth()
            int r6 = r6 + r15
        L_0x0055:
            r17 = r14
            r14 = r4
            r4 = r17
            goto L_0x006e
        L_0x005b:
            int r14 = r13.getMeasuredWidth()
            int r14 = r14 + r4
            goto L_0x006e
        L_0x0061:
            int r14 = r13.getMeasuredWidth()
            int r14 = r2 - r14
            int r14 = r14 / 2
            int r14 = java.lang.Math.max(r14, r4)
            goto L_0x0055
        L_0x006e:
            r15 = 16
            if (r12 == r15) goto L_0x0094
            r15 = 48
            if (r12 == r15) goto L_0x008e
            r15 = 80
            if (r12 == r15) goto L_0x007c
            r12 = r5
            goto L_0x00a1
        L_0x007c:
            int r12 = r3 - r7
            int r15 = r13.getMeasuredHeight()
            int r12 = r12 - r15
            int r15 = r13.getMeasuredHeight()
            int r7 = r7 + r15
        L_0x0088:
            r17 = r12
            r12 = r5
            r5 = r17
            goto L_0x00a1
        L_0x008e:
            int r12 = r13.getMeasuredHeight()
            int r12 = r12 + r5
            goto L_0x00a1
        L_0x0094:
            int r12 = r13.getMeasuredHeight()
            int r12 = r3 - r12
            int r12 = r12 / 2
            int r12 = java.lang.Math.max(r12, r5)
            goto L_0x0088
        L_0x00a1:
            int r4 = r4 + r8
            int r15 = r13.getMeasuredWidth()
            int r15 = r15 + r4
            int r16 = r13.getMeasuredHeight()
            int r9 = r16 + r5
            r13.layout(r4, r5, r15, r9)
            int r11 = r11 + 1
            r5 = r12
            r4 = r14
        L_0x00b4:
            int r10 = r10 + 1
            goto L_0x0020
        L_0x00b8:
            int r2 = r2 - r4
            int r2 = r2 - r6
            r6 = 0
        L_0x00bb:
            if (r6 >= r1) goto L_0x0108
            android.view.View r8 = r0.getChildAt(r6)
            int r9 = r8.getVisibility()
            if (r9 == r12) goto L_0x0105
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            com.bytedance.adsdk.ugeno.Da.Eq$Eq r9 = (com.bytedance.adsdk.ugeno.Da.Eq.C0032Eq) r9
            boolean r10 = r9.Is
            if (r10 != 0) goto L_0x0105
            com.bytedance.adsdk.ugeno.Da.Eq$vDE r10 = r0.Is((android.view.View) r8)
            if (r10 == 0) goto L_0x0105
            float r13 = (float) r2
            float r10 = r10.eV
            float r10 = r10 * r13
            int r10 = (int) r10
            int r10 = r10 + r4
            boolean r14 = r9.EM
            if (r14 == 0) goto L_0x00f8
            r14 = 0
            r9.EM = r14
            float r9 = r9.Eq
            float r13 = r13 * r9
            int r9 = (int) r13
            r13 = 1073741824(0x40000000, float:2.0)
            int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r13)
            int r14 = r3 - r5
            int r14 = r14 - r7
            int r13 = android.view.View.MeasureSpec.makeMeasureSpec(r14, r13)
            r8.measure(r9, r13)
        L_0x00f8:
            int r9 = r8.getMeasuredWidth()
            int r9 = r9 + r10
            int r13 = r8.getMeasuredHeight()
            int r13 = r13 + r5
            r8.layout(r10, r5, r9, r13)
        L_0x0105:
            int r6 = r6 + 1
            goto L_0x00bb
        L_0x0108:
            r0.ID = r5
            int r3 = r3 - r7
            r0.Dv = r3
            r0.Zc = r11
            boolean r1 = r0.qeX
            if (r1 == 0) goto L_0x011a
            int r1 = r0.EM
            r2 = 0
            r0.Is((int) r1, (boolean) r2, (int) r2, (boolean) r2)
            goto L_0x011b
        L_0x011a:
            r2 = 0
        L_0x011b:
            r0.qeX = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.Da.Eq.onLayout(boolean, int, int, int, int):void");
    }

    public void onMeasure(int i, int i2) {
        C0032Eq eq;
        C0032Eq eq2;
        int i3;
        setMeasuredDimension(View.getDefaultSize(0, i), View.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.by = Math.min(measuredWidth / 10, this.vW);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i4 = 0;
        while (true) {
            boolean z = true;
            int i5 = 1073741824;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (!(childAt.getVisibility() == 8 || (eq2 = (C0032Eq) childAt.getLayoutParams()) == null || !eq2.Is)) {
                int i6 = eq2.vDE;
                int i7 = i6 & 7;
                int i8 = i6 & 112;
                boolean z2 = i8 == 48 || i8 == 80;
                if (!(i7 == 3 || i7 == 5)) {
                    z = false;
                }
                int i9 = Integer.MIN_VALUE;
                if (z2) {
                    i3 = Integer.MIN_VALUE;
                    i9 = 1073741824;
                } else {
                    i3 = z ? 1073741824 : Integer.MIN_VALUE;
                }
                int i10 = eq2.width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = paddingLeft;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = paddingLeft;
                }
                int i11 = eq2.height;
                if (i11 == -2) {
                    i11 = measuredHeight;
                    i5 = i3;
                } else if (i11 == -1) {
                    i11 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10, i9), View.MeasureSpec.makeMeasureSpec(i11, i5));
                if (z2) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i4++;
        }
        this.HO = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.iEF = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.Xfp = true;
        Eq();
        this.Xfp = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((eq = (C0032Eq) childAt2.getLayoutParams()) == null || !eq.Is)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (((float) paddingLeft) * eq.Eq), 1073741824), this.iEF);
            }
        }
    }

    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        vDE Is2;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i3 = childCount;
            i4 = 0;
            i2 = 1;
        } else {
            i4 = childCount - 1;
            i3 = -1;
            i2 = -1;
        }
        while (i4 != i3) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() == 0 && (Is2 = Is(childAt)) != null && Is2.vDE == this.EM && childAt.requestFocus(i, rect)) {
                return true;
            }
            i4 += i2;
        }
        return false;
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof bTR)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        bTR btr = (bTR) parcelable;
        super.onRestoreInstanceState(btr.Is());
        if (this.Eq != null) {
            Is(btr.vDE, false, true);
            return;
        }
        this.nO = btr.vDE;
        this.PLq = btr.Eq;
        this.eAq = btr.EM;
    }

    public Parcelable onSaveInstanceState() {
        bTR btr = new bTR(super.onSaveInstanceState());
        btr.vDE = this.EM;
        vDE vde = this.Eq;
        if (vde != null) {
            btr.Eq = vde.vDE();
        }
        return btr;
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.YWK;
            Is(i, i3, i5, i5);
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        vDE vde;
        int findPointerIndex;
        if (this.UYW) {
            return true;
        }
        boolean z = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (vde = this.Eq) == null || vde.Is() == 0) {
            return false;
        }
        if (this.Vf == null) {
            this.Vf = VelocityTracker.obtain();
        }
        this.Vf.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.vZ.abortAnimation();
            this.SSI = false;
            Eq();
            float x = motionEvent.getX();
            this.Zgl = x;
            this.JB = x;
            float y = motionEvent.getY();
            this.sp = y;
            this.jT = y;
            this.Ayh = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action == 2) {
                if (!this.zN) {
                    int findPointerIndex2 = motionEvent.findPointerIndex(this.Ayh);
                    if (findPointerIndex2 == -1) {
                        z = Da();
                    } else {
                        float x2 = motionEvent.getX(findPointerIndex2);
                        float abs = Math.abs(x2 - this.JB);
                        float y2 = motionEvent.getY(findPointerIndex2);
                        float abs2 = Math.abs(y2 - this.jT);
                        if (abs > ((float) this.Tf) && abs > abs2) {
                            this.zN = true;
                            Eq(true);
                            float f = this.Zgl;
                            this.JB = x2 - f > 0.0f ? f + ((float) this.Tf) : f - ((float) this.Tf);
                            this.jT = y2;
                            setScrollState(1);
                            setScrollingCacheEnabled(true);
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
                if (this.zN && (findPointerIndex = motionEvent.findPointerIndex(this.Ayh)) != -1) {
                    z = vDE(motionEvent.getX(findPointerIndex));
                }
            } else if (action != 3) {
                if (action == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex != -1) {
                        this.JB = motionEvent.getX(actionIndex);
                        this.Ayh = motionEvent.getPointerId(actionIndex);
                    }
                } else if (action == 6) {
                    Is(motionEvent);
                    int findPointerIndex3 = motionEvent.findPointerIndex(this.Ayh);
                    if (findPointerIndex3 != -1) {
                        this.JB = motionEvent.getX(findPointerIndex3);
                    }
                }
            } else if (this.zN) {
                Is(this.EM, true, 0, false);
                z = Da();
            }
        } else if (this.zN) {
            VelocityTracker velocityTracker = this.Vf;
            velocityTracker.computeCurrentVelocity(1000, (float) this.oGK);
            int xVelocity = (int) velocityTracker.getXVelocity(this.Ayh);
            this.SSI = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            vDE VH2 = VH();
            float f2 = (float) clientWidth;
            float f3 = ((float) this.YWK) / f2;
            int i = VH2.vDE;
            float f4 = ((((float) scrollX) / f2) - VH2.eV) / (VH2.EM + f3);
            int findPointerIndex4 = motionEvent.findPointerIndex(this.Ayh);
            if (findPointerIndex4 != -1) {
                Is(Is(i, f4, xVelocity, (int) (motionEvent.getX(findPointerIndex4) - this.Zgl)), true, true, xVelocity);
                z = Da();
            }
        }
        if (z) {
            postInvalidateOnAnimation();
        }
        return true;
    }

    public void removeView(View view) {
        if (this.Xfp) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(vDE vde) {
        vDE vde2 = this.Eq;
        if (vde2 != null) {
            vde2.Is((DataSetObserver) null);
            for (int i = 0; i < this.bTR.size(); i++) {
                vDE vde3 = this.bTR.get(i);
                this.Eq.Is((ViewGroup) this, vde3.vDE, vde3.Is);
            }
            this.bTR.clear();
            rJU();
            this.EM = 0;
            scrollTo(0, 0);
        }
        this.Eq = vde;
        this.Is = 0;
        if (vde != null) {
            if (this.sWS == null) {
                this.sWS = new rJU();
            }
            this.Eq.Is((DataSetObserver) this.sWS);
            this.SSI = false;
            boolean z = this.qeX;
            this.qeX = true;
            this.Is = this.Eq.Is();
            int i2 = this.nO;
            if (i2 >= 0) {
                Is(i2, false, true);
                this.nO = -1;
                this.PLq = null;
                this.eAq = null;
            } else if (!z) {
                Eq();
            } else {
                requestLayout();
            }
        }
        List<Object> list = this.lc;
        if (list != null && !list.isEmpty()) {
            int size = this.lc.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.lc.get(i3);
            }
        }
    }

    public void setCurrentItem(int i) {
        this.SSI = false;
        Is(i, !this.qeX, false);
    }

    public void setOffscreenPageLimit(int i) {
        if (i <= 0) {
            Log.w("ViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.hi) {
            this.hi = i;
            Eq();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(EM em) {
        this.UJ = em;
    }

    public void setPageMargin(int i) {
        int i2 = this.YWK;
        this.YWK = i;
        int width = getWidth();
        Is(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.uQ = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i) {
        if (this.mKm != i) {
            this.mKm = i;
            if (this.Lv != null) {
                vDE(i != 0);
            }
            rJU(i);
        }
    }

    public void setScroller(Scroller scroller) {
        this.vZ = scroller;
    }

    public void vDE(EM em) {
        List<EM> list = this.sIi;
        if (list != null) {
            list.remove(em);
        }
    }

    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.uQ;
    }

    /* renamed from: com.bytedance.adsdk.ugeno.Da.Eq$Eq  reason: collision with other inner class name */
    public static class C0032Eq extends ViewGroup.LayoutParams {
        boolean EM;
        float Eq = 0.0f;
        public boolean Is;
        int eV;
        int rJU;
        public int vDE;

        public C0032Eq() {
            super(-1, -1);
        }

        public C0032Eq(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Eq.vDE);
            this.vDE = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    private static boolean Eq(View view) {
        return view.getClass().getAnnotation(Is.class) != null;
    }

    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0032Eq(getContext(), attributeSet);
    }

    public void vDE() {
        int Is2 = this.Eq.Is();
        this.Is = Is2;
        boolean z = this.bTR.size() < (this.hi * 2) + 1 && this.bTR.size() < Is2;
        int i = this.EM;
        int i2 = 0;
        while (i2 < this.bTR.size()) {
            vDE vde = this.bTR.get(i2);
            int Is3 = this.Eq.Is(vde.Is);
            if (Is3 != -1) {
                if (Is3 == -2) {
                    this.bTR.remove(i2);
                    i2--;
                    this.Eq.Is((ViewGroup) this, vde.vDE, vde.Is);
                    int i3 = this.EM;
                    if (i3 == vde.vDE) {
                        i = Math.max(0, Math.min(i3, Is2 - 1));
                    }
                } else {
                    int i4 = vde.vDE;
                    if (i4 != Is3) {
                        if (i4 == this.EM) {
                            i = Is3;
                        }
                        vde.vDE = Is3;
                    }
                }
                z = true;
            }
            i2++;
        }
        Collections.sort(this.bTR, eV);
        if (z) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                C0032Eq eq = (C0032Eq) getChildAt(i5).getLayoutParams();
                if (!eq.Is) {
                    eq.Eq = 0.0f;
                }
            }
            Is(i, false, true);
            requestLayout();
        }
    }

    private void Eq(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
    }

    private void rJU(int i) {
        EM em = this.UJ;
        if (em != null) {
            em.eAq(i);
        }
        List<EM> list = this.sIi;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                EM em2 = this.sIi.get(i2);
                if (em2 != null) {
                    em2.eAq(i);
                }
            }
        }
        EM em3 = this.pM;
        if (em3 != null) {
            em3.eAq(i);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00b4, code lost:
        if (r5 != 2) goto L_0x00b7;
     */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00c4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean Eq(int r5) {
        /*
            r4 = this;
            android.view.View r0 = r4.findFocus()
            r1 = 0
            if (r0 != r4) goto L_0x0009
        L_0x0007:
            r0 = r1
            goto L_0x0060
        L_0x0009:
            if (r0 == 0) goto L_0x0060
            android.view.ViewParent r2 = r0.getParent()
        L_0x000f:
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L_0x001b
            if (r2 != r4) goto L_0x0016
            goto L_0x0060
        L_0x0016:
            android.view.ViewParent r2 = r2.getParent()
            goto L_0x000f
        L_0x001b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            android.view.ViewParent r0 = r0.getParent()
        L_0x002f:
            boolean r3 = r0 instanceof android.view.ViewGroup
            if (r3 == 0) goto L_0x0048
            java.lang.String r3 = " => "
            r2.append(r3)
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            android.view.ViewParent r0 = r0.getParent()
            goto L_0x002f
        L_0x0048:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "arrowScroll tried to find focus based on non-child current focused view "
            r0.<init>(r3)
            java.lang.String r2 = r2.toString()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "ViewPager"
            android.util.Log.e(r2, r0)
            goto L_0x0007
        L_0x0060:
            android.view.FocusFinder r1 = android.view.FocusFinder.getInstance()
            android.view.View r1 = r1.findNextFocus(r4, r0, r5)
            r2 = 66
            r3 = 17
            if (r1 == 0) goto L_0x00ab
            if (r1 == r0) goto L_0x00ab
            if (r5 != r3) goto L_0x0090
            android.graphics.Rect r2 = r4.VH
            android.graphics.Rect r2 = r4.Is((android.graphics.Rect) r2, (android.view.View) r1)
            int r2 = r2.left
            android.graphics.Rect r3 = r4.VH
            android.graphics.Rect r3 = r4.Is((android.graphics.Rect) r3, (android.view.View) r0)
            int r3 = r3.left
            if (r0 == 0) goto L_0x008b
            if (r2 < r3) goto L_0x008b
            boolean r0 = r4.EM()
            goto L_0x00c2
        L_0x008b:
            boolean r0 = r1.requestFocus()
            goto L_0x00c2
        L_0x0090:
            if (r5 != r2) goto L_0x00b7
            android.graphics.Rect r2 = r4.VH
            android.graphics.Rect r2 = r4.Is((android.graphics.Rect) r2, (android.view.View) r1)
            int r2 = r2.left
            android.graphics.Rect r3 = r4.VH
            android.graphics.Rect r3 = r4.Is((android.graphics.Rect) r3, (android.view.View) r0)
            int r3 = r3.left
            if (r0 == 0) goto L_0x00a6
            if (r2 <= r3) goto L_0x00b9
        L_0x00a6:
            boolean r0 = r1.requestFocus()
            goto L_0x00c2
        L_0x00ab:
            if (r5 == r3) goto L_0x00be
            r0 = 1
            if (r5 != r0) goto L_0x00b1
            goto L_0x00be
        L_0x00b1:
            if (r5 == r2) goto L_0x00b9
            r0 = 2
            if (r5 != r0) goto L_0x00b7
            goto L_0x00b9
        L_0x00b7:
            r0 = 0
            goto L_0x00c2
        L_0x00b9:
            boolean r0 = r4.eV()
            goto L_0x00c2
        L_0x00be:
            boolean r0 = r4.EM()
        L_0x00c2:
            if (r0 == 0) goto L_0x00cb
            int r5 = android.view.SoundEffectConstants.getContantForFocusDirection(r5)
            r4.playSoundEffect(r5)
        L_0x00cb:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.Da.Eq.Eq(int):boolean");
    }

    public boolean eV() {
        vDE vde = this.Eq;
        if (vde == null || this.EM >= vde.Is() - 1) {
            return false;
        }
        Is(this.EM + 1, true);
        return true;
    }

    public boolean EM() {
        int i = this.EM;
        if (i <= 0) {
            return false;
        }
        Is(i - 1, true);
        return true;
    }

    public void Is(int i, boolean z) {
        this.SSI = false;
        Is(i, z, false);
    }

    public void Is(int i, boolean z, boolean z2) {
        Is(i, z, z2, 0);
    }

    public void Is(int i, boolean z, boolean z2, int i2) {
        vDE vde = this.Eq;
        boolean z3 = false;
        if (vde == null || vde.Is() <= 0) {
            setScrollingCacheEnabled(false);
        } else if (z2 || this.EM != i || this.bTR.size() == 0) {
            if (i < 0) {
                i = 0;
            } else if (i >= this.Eq.Is()) {
                i = this.Eq.Is() - 1;
            }
            int i3 = this.hi;
            int i4 = this.EM;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.bTR.size(); i5++) {
                    this.bTR.get(i5).Eq = true;
                }
            }
            if (this.EM != i) {
                z3 = true;
            }
            if (this.qeX) {
                this.EM = i;
                if (z3) {
                    eV(i);
                }
                requestLayout();
                return;
            }
            Is(i);
            Is(i, z, i2, z3);
        } else {
            setScrollingCacheEnabled(false);
        }
    }

    public vDE vDE(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent == this) {
                return Is(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    public vDE vDE(int i) {
        for (int i2 = 0; i2 < this.bTR.size(); i2++) {
            vDE vde = this.bTR.get(i2);
            if (vde.vDE == i) {
                return vde;
            }
        }
        return null;
    }

    private void vDE(int i, float f, int i2) {
        EM em = this.UJ;
        if (em != null) {
            em.Is(i, f, i2);
        }
        List<EM> list = this.sIi;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                EM em2 = this.sIi.get(i3);
                if (em2 != null) {
                    em2.Is(i, f, i2);
                }
            }
        }
        EM em3 = this.pM;
        if (em3 != null) {
            em3.Is(i, f, i2);
        }
    }

    private void Is(int i, boolean z, int i2, boolean z2) {
        int i3;
        vDE vDE2 = vDE(i);
        if (vDE2 != null) {
            i3 = (int) (Math.max(this.ySz, Math.min(vDE2.eV, this.feP)) * ((float) getClientWidth()));
        } else {
            i3 = 0;
        }
        if (z) {
            Is(i3, 0, i2);
            if (z2) {
                eV(i);
                return;
            }
            return;
        }
        if (z2) {
            eV(i);
        }
        Is(false);
        scrollTo(i3, 0);
        EM(i3);
    }

    private void vDE(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setLayerType(z ? this.Hnc : 0, (Paint) null);
        }
    }

    private boolean vDE(float f) {
        boolean z;
        boolean z2;
        float f2 = this.JB - f;
        this.JB = f;
        float scrollX = ((float) getScrollX()) + f2;
        float clientWidth = (float) getClientWidth();
        float f3 = this.ySz * clientWidth;
        float f4 = this.feP * clientWidth;
        boolean z3 = false;
        vDE vde = this.bTR.get(0);
        vDE vde2 = (vDE) C2371HISPj7KHQ7.BsUTWEAMAI(1, this.bTR);
        if (vde.vDE != 0) {
            f3 = vde.eV * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (vde2.vDE != this.Eq.Is() - 1) {
            f4 = vde2.eV * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.sO.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.vNj.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.JB = (scrollX - ((float) i)) + this.JB;
        scrollTo(i, getScrollY());
        EM(i);
        return z3;
    }

    public void Is(EM em) {
        if (this.sIi == null) {
            this.sIi = new ArrayList();
        }
        this.sIi.add(em);
    }

    public void Is(boolean z, eV eVVar) {
        Is(z, eVVar, 2);
    }

    public void Is(boolean z, eV eVVar, int i) {
        int i2 = 1;
        boolean z2 = eVVar != null;
        boolean z3 = z2 != (this.Lv != null);
        this.Lv = eVVar;
        setChildrenDrawingOrderEnabled(z2);
        if (z2) {
            if (z) {
                i2 = 2;
            }
            this.vH = i2;
            this.Hnc = i;
        } else {
            this.vH = 0;
        }
        if (z3) {
            Eq();
        }
    }

    public float Is(float f) {
        return (float) Math.sin((double) ((f - 0.5f) * 0.47123894f));
    }

    public void Is(int i, int i2, int i3) {
        int scrollX;
        int i4;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.vZ;
        if (scroller == null || scroller.isFinished()) {
            scrollX = getScrollX();
        } else {
            scrollX = this.Bm ? this.vZ.getCurrX() : this.vZ.getStartX();
            this.vZ.abortAnimation();
            setScrollingCacheEnabled(false);
        }
        int i5 = scrollX;
        int scrollY = getScrollY();
        int i6 = i - i5;
        int i7 = i2 - scrollY;
        if (i6 == 0 && i7 == 0) {
            Is(false);
            Eq();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i8 = clientWidth / 2;
        float f = (float) clientWidth;
        float f2 = (float) i8;
        float Is2 = (Is(Math.min(1.0f, (((float) Math.abs(i6)) * 1.0f) / f)) * f2) + f2;
        int abs = Math.abs(i3);
        if (abs > 0) {
            i4 = Math.round(Math.abs(Is2 / ((float) abs)) * 1000.0f) * 4;
        } else {
            i4 = (int) (((((float) Math.abs(i6)) / ((this.Eq.Is(this.EM) * f) + ((float) this.YWK))) + 1.0f) * 100.0f);
        }
        int min = Math.min(i4, 600);
        this.Bm = false;
        this.vZ.startScroll(i5, scrollY, i6, i7, min);
        postInvalidateOnAnimation();
    }

    public vDE Is(int i, int i2) {
        vDE vde = new vDE();
        vde.vDE = i;
        vde.Is = this.Eq.Is((ViewGroup) this, i);
        vde.EM = this.Eq.Is(i);
        if (i2 < 0 || i2 >= this.bTR.size()) {
            this.bTR.add(vde);
        } else {
            this.bTR.add(i2, vde);
        }
        return vde;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x005b, code lost:
        if (r9 == r10) goto L_0x0062;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(int r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r0.EM
            if (r2 == r1) goto L_0x000f
            com.bytedance.adsdk.ugeno.Da.Eq$vDE r2 = r0.vDE((int) r2)
            r0.EM = r1
            goto L_0x0010
        L_0x000f:
            r2 = 0
        L_0x0010:
            com.bytedance.adsdk.ugeno.Da.vDE r1 = r0.Eq
            if (r1 != 0) goto L_0x0018
            r17.bTR()
            return
        L_0x0018:
            boolean r1 = r0.SSI
            if (r1 == 0) goto L_0x0020
            r17.bTR()
            return
        L_0x0020:
            android.os.IBinder r1 = r17.getWindowToken()
            if (r1 != 0) goto L_0x0027
            return
        L_0x0027:
            int r1 = r0.hi
            int r4 = r0.EM
            int r4 = r4 - r1
            r5 = 0
            int r4 = java.lang.Math.max(r5, r4)
            com.bytedance.adsdk.ugeno.Da.vDE r6 = r0.Eq
            int r6 = r6.Is()
            int r7 = r6 + -1
            int r8 = r0.EM
            int r8 = r8 + r1
            int r1 = java.lang.Math.min(r7, r8)
            int r7 = r0.Is
            if (r6 != r7) goto L_0x01f9
            r7 = r5
        L_0x0045:
            java.util.ArrayList<com.bytedance.adsdk.ugeno.Da.Eq$vDE> r8 = r0.bTR
            int r8 = r8.size()
            if (r7 >= r8) goto L_0x0061
            java.util.ArrayList<com.bytedance.adsdk.ugeno.Da.Eq$vDE> r8 = r0.bTR
            java.lang.Object r8 = r8.get(r7)
            com.bytedance.adsdk.ugeno.Da.Eq$vDE r8 = (com.bytedance.adsdk.ugeno.Da.Eq.vDE) r8
            int r9 = r8.vDE
            int r10 = r0.EM
            if (r9 < r10) goto L_0x005e
            if (r9 != r10) goto L_0x0061
            goto L_0x0062
        L_0x005e:
            int r7 = r7 + 1
            goto L_0x0045
        L_0x0061:
            r8 = 0
        L_0x0062:
            if (r8 != 0) goto L_0x006c
            if (r6 <= 0) goto L_0x006c
            int r8 = r0.EM
            com.bytedance.adsdk.ugeno.Da.Eq$vDE r8 = r0.Is((int) r8, (int) r7)
        L_0x006c:
            r9 = 0
            if (r8 == 0) goto L_0x018c
            int r10 = r7 + -1
            if (r10 < 0) goto L_0x007c
            java.util.ArrayList<com.bytedance.adsdk.ugeno.Da.Eq$vDE> r11 = r0.bTR
            java.lang.Object r11 = r11.get(r10)
            com.bytedance.adsdk.ugeno.Da.Eq$vDE r11 = (com.bytedance.adsdk.ugeno.Da.Eq.vDE) r11
            goto L_0x007d
        L_0x007c:
            r11 = 0
        L_0x007d:
            int r12 = r17.getClientWidth()
            r13 = 1073741824(0x40000000, float:2.0)
            if (r12 > 0) goto L_0x0087
            r15 = r9
            goto L_0x0093
        L_0x0087:
            float r14 = r8.EM
            float r14 = r13 - r14
            int r15 = r17.getPaddingLeft()
            float r15 = (float) r15
            float r3 = (float) r12
            float r15 = r15 / r3
            float r15 = r15 + r14
        L_0x0093:
            int r3 = r0.EM
            int r3 = r3 + -1
            r14 = r9
        L_0x0098:
            if (r3 < 0) goto L_0x00f8
            int r16 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            if (r16 < 0) goto L_0x00c8
            if (r3 >= r4) goto L_0x00c8
            if (r11 == 0) goto L_0x00f8
            int r5 = r11.vDE
            if (r3 != r5) goto L_0x00f4
            boolean r5 = r11.Eq
            if (r5 != 0) goto L_0x00f4
            java.util.ArrayList<com.bytedance.adsdk.ugeno.Da.Eq$vDE> r5 = r0.bTR
            r5.remove(r10)
            com.bytedance.adsdk.ugeno.Da.vDE r5 = r0.Eq
            java.lang.Object r11 = r11.Is
            r5.Is((android.view.ViewGroup) r0, (int) r3, (java.lang.Object) r11)
            int r10 = r10 + -1
            int r7 = r7 + -1
            if (r10 < 0) goto L_0x00c5
            java.util.ArrayList<com.bytedance.adsdk.ugeno.Da.Eq$vDE> r5 = r0.bTR
            java.lang.Object r5 = r5.get(r10)
            com.bytedance.adsdk.ugeno.Da.Eq$vDE r5 = (com.bytedance.adsdk.ugeno.Da.Eq.vDE) r5
            goto L_0x00c6
        L_0x00c5:
            r5 = 0
        L_0x00c6:
            r11 = r5
            goto L_0x00f4
        L_0x00c8:
            if (r11 == 0) goto L_0x00de
            int r5 = r11.vDE
            if (r3 != r5) goto L_0x00de
            float r5 = r11.EM
            float r14 = r14 + r5
            int r10 = r10 + -1
            if (r10 < 0) goto L_0x00c5
            java.util.ArrayList<com.bytedance.adsdk.ugeno.Da.Eq$vDE> r5 = r0.bTR
            java.lang.Object r5 = r5.get(r10)
            com.bytedance.adsdk.ugeno.Da.Eq$vDE r5 = (com.bytedance.adsdk.ugeno.Da.Eq.vDE) r5
            goto L_0x00c6
        L_0x00de:
            int r5 = r10 + 1
            com.bytedance.adsdk.ugeno.Da.Eq$vDE r5 = r0.Is((int) r3, (int) r5)
            float r5 = r5.EM
            float r14 = r14 + r5
            int r7 = r7 + 1
            if (r10 < 0) goto L_0x00c5
            java.util.ArrayList<com.bytedance.adsdk.ugeno.Da.Eq$vDE> r5 = r0.bTR
            java.lang.Object r5 = r5.get(r10)
            com.bytedance.adsdk.ugeno.Da.Eq$vDE r5 = (com.bytedance.adsdk.ugeno.Da.Eq.vDE) r5
            goto L_0x00c6
        L_0x00f4:
            int r3 = r3 + -1
            r5 = 0
            goto L_0x0098
        L_0x00f8:
            float r3 = r8.EM
            int r4 = r7 + 1
            int r5 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r5 >= 0) goto L_0x0189
            java.util.ArrayList<com.bytedance.adsdk.ugeno.Da.Eq$vDE> r5 = r0.bTR
            int r5 = r5.size()
            if (r4 >= r5) goto L_0x0111
            java.util.ArrayList<com.bytedance.adsdk.ugeno.Da.Eq$vDE> r5 = r0.bTR
            java.lang.Object r5 = r5.get(r4)
            com.bytedance.adsdk.ugeno.Da.Eq$vDE r5 = (com.bytedance.adsdk.ugeno.Da.Eq.vDE) r5
            goto L_0x0112
        L_0x0111:
            r5 = 0
        L_0x0112:
            if (r12 > 0) goto L_0x0116
            r10 = r9
            goto L_0x011e
        L_0x0116:
            int r10 = r17.getPaddingRight()
            float r10 = (float) r10
            float r11 = (float) r12
            float r10 = r10 / r11
            float r10 = r10 + r13
        L_0x011e:
            int r11 = r0.EM
        L_0x0120:
            int r11 = r11 + 1
            if (r11 >= r6) goto L_0x0189
            int r12 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r12 < 0) goto L_0x0153
            if (r11 <= r1) goto L_0x0153
            if (r5 == 0) goto L_0x0189
            int r12 = r5.vDE
            if (r11 != r12) goto L_0x0188
            boolean r12 = r5.Eq
            if (r12 != 0) goto L_0x0188
            java.util.ArrayList<com.bytedance.adsdk.ugeno.Da.Eq$vDE> r12 = r0.bTR
            r12.remove(r4)
            com.bytedance.adsdk.ugeno.Da.vDE r12 = r0.Eq
            java.lang.Object r5 = r5.Is
            r12.Is((android.view.ViewGroup) r0, (int) r11, (java.lang.Object) r5)
            java.util.ArrayList<com.bytedance.adsdk.ugeno.Da.Eq$vDE> r5 = r0.bTR
            int r5 = r5.size()
            if (r4 >= r5) goto L_0x0151
            java.util.ArrayList<com.bytedance.adsdk.ugeno.Da.Eq$vDE> r5 = r0.bTR
            java.lang.Object r5 = r5.get(r4)
            com.bytedance.adsdk.ugeno.Da.Eq$vDE r5 = (com.bytedance.adsdk.ugeno.Da.Eq.vDE) r5
            goto L_0x0188
        L_0x0151:
            r5 = 0
            goto L_0x0188
        L_0x0153:
            if (r5 == 0) goto L_0x016f
            int r12 = r5.vDE
            if (r11 != r12) goto L_0x016f
            float r5 = r5.EM
            float r3 = r3 + r5
            int r4 = r4 + 1
            java.util.ArrayList<com.bytedance.adsdk.ugeno.Da.Eq$vDE> r5 = r0.bTR
            int r5 = r5.size()
            if (r4 >= r5) goto L_0x0151
            java.util.ArrayList<com.bytedance.adsdk.ugeno.Da.Eq$vDE> r5 = r0.bTR
            java.lang.Object r5 = r5.get(r4)
            com.bytedance.adsdk.ugeno.Da.Eq$vDE r5 = (com.bytedance.adsdk.ugeno.Da.Eq.vDE) r5
            goto L_0x0188
        L_0x016f:
            com.bytedance.adsdk.ugeno.Da.Eq$vDE r5 = r0.Is((int) r11, (int) r4)
            int r4 = r4 + 1
            float r5 = r5.EM
            float r3 = r3 + r5
            java.util.ArrayList<com.bytedance.adsdk.ugeno.Da.Eq$vDE> r5 = r0.bTR
            int r5 = r5.size()
            if (r4 >= r5) goto L_0x0151
            java.util.ArrayList<com.bytedance.adsdk.ugeno.Da.Eq$vDE> r5 = r0.bTR
            java.lang.Object r5 = r5.get(r4)
            com.bytedance.adsdk.ugeno.Da.Eq$vDE r5 = (com.bytedance.adsdk.ugeno.Da.Eq.vDE) r5
        L_0x0188:
            goto L_0x0120
        L_0x0189:
            r0.Is((com.bytedance.adsdk.ugeno.Da.Eq.vDE) r8, (int) r7, (com.bytedance.adsdk.ugeno.Da.Eq.vDE) r2)
        L_0x018c:
            int r1 = r17.getChildCount()
            r2 = 0
        L_0x0191:
            if (r2 >= r1) goto L_0x01ba
            android.view.View r3 = r0.getChildAt(r2)
            android.view.ViewGroup$LayoutParams r4 = r3.getLayoutParams()
            com.bytedance.adsdk.ugeno.Da.Eq$Eq r4 = (com.bytedance.adsdk.ugeno.Da.Eq.C0032Eq) r4
            r4.rJU = r2
            boolean r5 = r4.Is
            if (r5 != 0) goto L_0x01b7
            float r5 = r4.Eq
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 != 0) goto L_0x01b7
            com.bytedance.adsdk.ugeno.Da.Eq$vDE r3 = r0.Is((android.view.View) r3)
            if (r3 == 0) goto L_0x01b7
            float r5 = r3.EM
            r4.Eq = r5
            int r3 = r3.vDE
            r4.eV = r3
        L_0x01b7:
            int r2 = r2 + 1
            goto L_0x0191
        L_0x01ba:
            r17.bTR()
            boolean r1 = r17.hasFocus()
            if (r1 == 0) goto L_0x01f8
            android.view.View r1 = r17.findFocus()
            if (r1 == 0) goto L_0x01ce
            com.bytedance.adsdk.ugeno.Da.Eq$vDE r3 = r0.vDE((android.view.View) r1)
            goto L_0x01cf
        L_0x01ce:
            r3 = 0
        L_0x01cf:
            if (r3 == 0) goto L_0x01d7
            int r1 = r3.vDE
            int r2 = r0.EM
            if (r1 == r2) goto L_0x01f8
        L_0x01d7:
            r5 = 0
        L_0x01d8:
            int r1 = r17.getChildCount()
            if (r5 >= r1) goto L_0x01f8
            android.view.View r1 = r0.getChildAt(r5)
            com.bytedance.adsdk.ugeno.Da.Eq$vDE r2 = r0.Is((android.view.View) r1)
            if (r2 == 0) goto L_0x01f5
            int r2 = r2.vDE
            int r3 = r0.EM
            if (r2 != r3) goto L_0x01f5
            r2 = 2
            boolean r1 = r1.requestFocus(r2)
            if (r1 != 0) goto L_0x01f8
        L_0x01f5:
            int r5 = r5 + 1
            goto L_0x01d8
        L_0x01f8:
            return
        L_0x01f9:
            android.content.res.Resources r1 = r17.getResources()     // Catch:{ NotFoundException -> 0x0206 }
            int r2 = r17.getId()     // Catch:{ NotFoundException -> 0x0206 }
            java.lang.String r1 = r1.getResourceName(r2)     // Catch:{ NotFoundException -> 0x0206 }
            goto L_0x020e
        L_0x0206:
            int r1 = r17.getId()
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
        L_0x020e:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: "
            r3.<init>(r4)
            int r4 = r0.Is
            java.lang.String r5 = ", found: "
            java.lang.String r7 = " Pager id: "
            oOOO0O0O.o000ooo0.OooOOO0.OooOOOo(r3, r4, r5, r6, r7)
            r3.append(r1)
            java.lang.String r1 = " Pager class: "
            r3.append(r1)
            java.lang.Class r1 = r17.getClass()
            r3.append(r1)
            java.lang.String r1 = " Problematic adapter: "
            r3.append(r1)
            com.bytedance.adsdk.ugeno.Da.vDE r1 = r0.Eq
            java.lang.Class r1 = r1.getClass()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.Da.Eq.Is(int):void");
    }

    private void Is(vDE vde, int i, vDE vde2) {
        int i2;
        int i3;
        vDE vde3;
        vDE vde4;
        int Is2 = this.Eq.Is();
        int clientWidth = getClientWidth();
        float f = clientWidth > 0 ? ((float) this.YWK) / ((float) clientWidth) : 0.0f;
        if (vde2 != null) {
            int i4 = vde2.vDE;
            int i5 = vde.vDE;
            if (i4 < i5) {
                float f2 = vde2.eV + vde2.EM + f;
                int i6 = i4 + 1;
                int i7 = 0;
                while (i6 <= vde.vDE && i7 < this.bTR.size()) {
                    Object obj = this.bTR.get(i7);
                    while (true) {
                        vde4 = (vDE) obj;
                        if (i6 > vde4.vDE && i7 < this.bTR.size() - 1) {
                            i7++;
                            obj = this.bTR.get(i7);
                        }
                    }
                    while (i6 < vde4.vDE) {
                        f2 += this.Eq.Is(i6) + f;
                        i6++;
                    }
                    vde4.eV = f2;
                    f2 += vde4.EM + f;
                    i6++;
                }
            } else if (i4 > i5) {
                int size = this.bTR.size() - 1;
                float f3 = vde2.eV;
                while (true) {
                    i4--;
                    if (i4 < vde.vDE || size < 0) {
                        break;
                    }
                    Object obj2 = this.bTR.get(size);
                    while (true) {
                        vde3 = (vDE) obj2;
                        if (i4 < vde3.vDE && size > 0) {
                            size--;
                            obj2 = this.bTR.get(size);
                        }
                    }
                    while (i4 > vde3.vDE) {
                        f3 -= this.Eq.Is(i4) + f;
                        i4--;
                    }
                    f3 -= vde3.EM + f;
                    vde3.eV = f3;
                }
            }
        }
        int size2 = this.bTR.size();
        float f4 = vde.eV;
        int i8 = vde.vDE;
        int i9 = i8 - 1;
        this.ySz = i8 == 0 ? f4 : -3.4028235E38f;
        int i10 = Is2 - 1;
        this.feP = i8 == i10 ? (vde.EM + f4) - 1.0f : Float.MAX_VALUE;
        int i11 = i - 1;
        while (i11 >= 0) {
            vDE vde5 = this.bTR.get(i11);
            while (true) {
                i3 = vde5.vDE;
                if (i9 <= i3) {
                    break;
                }
                f4 -= this.Eq.Is(i9) + f;
                i9--;
            }
            f4 -= vde5.EM + f;
            vde5.eV = f4;
            if (i3 == 0) {
                this.ySz = f4;
            }
            i11--;
            i9--;
        }
        float f5 = vde.eV + vde.EM + f;
        int i12 = vde.vDE + 1;
        int i13 = i + 1;
        while (i13 < size2) {
            vDE vde6 = this.bTR.get(i13);
            while (true) {
                i2 = vde6.vDE;
                if (i12 >= i2) {
                    break;
                }
                f5 += this.Eq.Is(i12) + f;
                i12++;
            }
            if (i2 == i10) {
                this.feP = (vde6.EM + f5) - 1.0f;
            }
            vde6.eV = f5;
            f5 += vde6.EM + f;
            i13++;
            i12++;
        }
        this.Dr = false;
    }

    public vDE Is(View view) {
        for (int i = 0; i < this.bTR.size(); i++) {
            vDE vde = this.bTR.get(i);
            if (this.Eq.Is(view, vde.Is)) {
                return vde;
            }
        }
        return null;
    }

    private void Is(int i, int i2, int i3, int i4) {
        if (i2 <= 0 || this.bTR.isEmpty()) {
            vDE vDE2 = vDE(this.EM);
            int min = (int) ((vDE2 != null ? Math.min(vDE2.eV, this.feP) : 0.0f) * ((float) ((i - getPaddingLeft()) - getPaddingRight())));
            if (min != getScrollX()) {
                Is(false);
                scrollTo(min, getScrollY());
            }
        } else if (!this.vZ.isFinished()) {
            this.vZ.setFinalX(getCurrentItem() * getClientWidth());
        } else {
            scrollTo((int) ((((float) getScrollX()) / ((float) (((i2 - getPaddingLeft()) - getPaddingRight()) + i4))) * ((float) (((i - getPaddingLeft()) - getPaddingRight()) + i3))), getScrollY());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0064  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(int r13, float r14, int r15) {
        /*
            r12 = this;
            int r0 = r12.Zc
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L_0x006b
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = r1
        L_0x001b:
            if (r7 >= r6) goto L_0x006b
            android.view.View r8 = r12.getChildAt(r7)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            com.bytedance.adsdk.ugeno.Da.Eq$Eq r9 = (com.bytedance.adsdk.ugeno.Da.Eq.C0032Eq) r9
            boolean r10 = r9.Is
            if (r10 == 0) goto L_0x0068
            int r9 = r9.vDE
            r9 = r9 & 7
            if (r9 == r2) goto L_0x004f
            r10 = 3
            if (r9 == r10) goto L_0x0049
            r10 = 5
            if (r9 == r10) goto L_0x0039
            r9 = r3
            goto L_0x005c
        L_0x0039:
            int r9 = r5 - r4
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r4 = r4 + r10
        L_0x0045:
            r11 = r9
            r9 = r3
            r3 = r11
            goto L_0x005c
        L_0x0049:
            int r9 = r8.getWidth()
            int r9 = r9 + r3
            goto L_0x005c
        L_0x004f:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r3)
            goto L_0x0045
        L_0x005c:
            int r3 = r3 + r0
            int r10 = r8.getLeft()
            int r3 = r3 - r10
            if (r3 == 0) goto L_0x0067
            r8.offsetLeftAndRight(r3)
        L_0x0067:
            r3 = r9
        L_0x0068:
            int r7 = r7 + 1
            goto L_0x001b
        L_0x006b:
            r12.vDE(r13, r14, r15)
            com.bytedance.adsdk.ugeno.Da.Eq$eV r13 = r12.Lv
            if (r13 == 0) goto L_0x009e
            int r13 = r12.getScrollX()
            int r14 = r12.getChildCount()
        L_0x007a:
            if (r1 >= r14) goto L_0x009e
            android.view.View r15 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r0 = r15.getLayoutParams()
            com.bytedance.adsdk.ugeno.Da.Eq$Eq r0 = (com.bytedance.adsdk.ugeno.Da.Eq.C0032Eq) r0
            boolean r0 = r0.Is
            if (r0 != 0) goto L_0x009b
            int r0 = r15.getLeft()
            int r0 = r0 - r13
            float r0 = (float) r0
            int r3 = r12.getClientWidth()
            float r3 = (float) r3
            float r0 = r0 / r3
            com.bytedance.adsdk.ugeno.Da.Eq$eV r3 = r12.Lv
            r3.Is(r15, r0)
        L_0x009b:
            int r1 = r1 + 1
            goto L_0x007a
        L_0x009e:
            r12.SFV = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.Da.Eq.Is(int, float, int):void");
    }

    private void Is(boolean z) {
        boolean z2 = this.mKm == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.vZ.isFinished()) {
                this.vZ.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.vZ.getCurrX();
                int currY = this.vZ.getCurrY();
                if (!(scrollX == currX && scrollY == currY)) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        EM(currX);
                    }
                }
            }
        }
        this.SSI = false;
        for (int i = 0; i < this.bTR.size(); i++) {
            vDE vde = this.bTR.get(i);
            if (vde.Eq) {
                vde.Eq = false;
                z2 = true;
            }
        }
        if (!z2) {
            return;
        }
        if (z) {
            postOnAnimation(this.zcA);
        } else {
            this.zcA.run();
        }
    }

    private boolean Is(float f, float f2) {
        if (f >= ((float) this.by) || f2 <= 0.0f) {
            return f > ((float) (getWidth() - this.by)) && f2 < 0.0f;
        }
        return true;
    }

    private int Is(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.qE || Math.abs(i2) <= this.Ki) {
            i += (int) (f + (i >= this.EM ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        return this.bTR.size() > 0 ? Math.max(this.bTR.get(0).vDE, Math.min(i, ((vDE) C2371HISPj7KHQ7.BsUTWEAMAI(1, this.bTR)).vDE)) : i;
    }

    private void Is(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.Ayh) {
            int i = actionIndex == 0 ? 1 : 0;
            this.JB = motionEvent.getX(i);
            this.Ayh = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.Vf;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public boolean Is(View view, boolean z, int i, int i2, int i3) {
        int i4;
        View view2 = view;
        if (view2 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view2;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom()) {
                    if (Is(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                        return true;
                    }
                }
            }
        }
        if (!z || !view.canScrollHorizontally(-i)) {
            return false;
        }
        return true;
    }

    public boolean Is(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 21) {
                if (keyCode != 22) {
                    if (keyCode == 61) {
                        if (keyEvent.hasNoModifiers()) {
                            return Eq(2);
                        }
                        if (keyEvent.hasModifiers(1)) {
                            return Eq(1);
                        }
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    return eV();
                } else {
                    return Eq(66);
                }
            } else if (keyEvent.hasModifiers(2)) {
                return EM();
            } else {
                return Eq(17);
            }
        }
        return false;
    }

    private Rect Is(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }
}
