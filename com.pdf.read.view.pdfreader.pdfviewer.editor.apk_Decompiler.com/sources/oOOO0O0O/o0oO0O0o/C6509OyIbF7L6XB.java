package oOOO0O0O.o0oo0O0o;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.C0368OooO0Oo;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.RecyclerView;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00OoO.C2448o00o0O;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0oo0O0o.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C6509OyIbF7L6XB extends C6512Wja3o2vx62 {
    private static final String TAG = "DraggingItemDecorator";
    private Interpolator mAlphaInterpolator = null;
    private Bitmap mDraggingItemImage;
    private C6501OooO0O0 mDraggingItemInfo;
    private float mInitialDraggingItemScaleX;
    private float mInitialDraggingItemScaleY;
    private boolean mIsScrolling;
    private float mLastDraggingItemAlpha;
    private float mLastDraggingItemRotation;
    private float mLastDraggingItemScaleX;
    private float mLastDraggingItemScaleY;
    private int mLayoutOrientation;
    private int mLayoutType;
    private Paint mPaint;
    private C6502OooO0OO mRange;
    private Interpolator mRotationInterpolator = null;
    private Interpolator mScaleInterpolator = null;
    private NinePatchDrawable mShadowDrawable;
    private final Rect mShadowPadding = new Rect();
    private long mStartAnimationDurationMillis = 0;
    private long mStartMillis;
    private boolean mStarted;
    private float mTargetDraggingItemAlpha = 1.0f;
    private float mTargetDraggingItemRotation = 0.0f;
    private float mTargetDraggingItemScale = 1.0f;
    private int mTouchPositionX;
    private int mTouchPositionY;
    private int mTranslationBottomLimit;
    private int mTranslationLeftLimit;
    private int mTranslationRightLimit;
    private int mTranslationTopLimit;
    private int mTranslationX;
    private int mTranslationY;

    public C6509OyIbF7L6XB(RecyclerView recyclerView, C0372OooOO0o oooOO0o, C6502OooO0OO oooO0OO) {
        super(recyclerView, oooOO0o);
        this.mRange = oooO0OO;
        this.mPaint = new Paint();
    }

    public final boolean OooO() {
        return this.mTranslationY == this.mTranslationBottomLimit;
    }

    public final void OooO00o() {
        boolean z = this.mStarted;
        RecyclerView recyclerView = this.HISPj7KHQ7;
        if (z) {
            recyclerView.removeItemDecoration(this);
        }
        C0368OooO0Oo itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.SJowARcXwM();
        }
        recyclerView.stopScroll();
        OooOOoo((float) this.mTranslationX, this.mTranslationY);
        C0372OooOO0o oooOO0o = this.Wja3o2vx62;
        if (oooOO0o != null) {
            R7N8DF4OVS(oooOO0o.itemView, this.mLastDraggingItemScaleX, this.mLastDraggingItemScaleY, this.mLastDraggingItemRotation, this.mLastDraggingItemAlpha);
        }
        C0372OooOO0o oooOO0o2 = this.Wja3o2vx62;
        if (oooOO0o2 != null) {
            oooOO0o2.itemView.setVisibility(0);
        }
        this.Wja3o2vx62 = null;
        Bitmap bitmap = this.mDraggingItemImage;
        if (bitmap != null) {
            bitmap.recycle();
            this.mDraggingItemImage = null;
        }
        this.mRange = null;
        this.mTranslationX = 0;
        this.mTranslationY = 0;
        this.mTranslationLeftLimit = 0;
        this.mTranslationRightLimit = 0;
        this.mTranslationTopLimit = 0;
        this.mTranslationBottomLimit = 0;
        this.mTouchPositionX = 0;
        this.mTouchPositionY = 0;
        this.mStarted = false;
    }

    public final int OooO0O0() {
        return this.mTranslationX;
    }

    public final int OooO0OO() {
        return this.mTranslationY;
    }

    public final int OooO0Oo() {
        return this.mTranslationY + this.mDraggingItemInfo.Wja3o2vx62;
    }

    public final int OooO0o() {
        return this.mTranslationX + this.mDraggingItemInfo.HISPj7KHQ7;
    }

    public final int OooO0o0() {
        return this.mTranslationX;
    }

    public final int OooO0oO() {
        return this.mTranslationY;
    }

    public final void OooO0oo() {
        C0372OooOO0o oooOO0o = this.Wja3o2vx62;
        if (oooOO0o != null) {
            oooOO0o.itemView.setTranslationX(0.0f);
            this.Wja3o2vx62.itemView.setTranslationY(0.0f);
            this.Wja3o2vx62.itemView.setVisibility(0);
        }
        this.Wja3o2vx62 = null;
    }

    public final boolean OooOO0() {
        return this.mTranslationX == this.mTranslationLeftLimit;
    }

    public final boolean OooOO0O() {
        return this.mTranslationX == this.mTranslationRightLimit;
    }

    public final boolean OooOO0o() {
        return this.mTranslationY == this.mTranslationTopLimit;
    }

    public final void OooOOO(boolean z) {
        if (this.mIsScrolling != z) {
            this.mIsScrolling = z;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00fc  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00cd A[EDGE_INSN: B:68:0x00cd->B:28:0x00cd ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x00f8 A[EDGE_INSN: B:75:0x00f8->B:43:0x00f8 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooOOO0(boolean r15) {
        /*
            r14 = this;
            r0 = -1
            r1 = 1
            int r2 = r14.mTranslationX
            int r3 = r14.mTranslationY
            androidx.recyclerview.widget.RecyclerView r4 = r14.HISPj7KHQ7
            int r5 = r4.getChildCount()
            r6 = 0
            if (r5 <= 0) goto L_0x014b
            r14.mTranslationLeftLimit = r6
            int r5 = r4.getWidth()
            oOOO0O0O.o0oo0O0o.OooO0O0 r7 = r14.mDraggingItemInfo
            int r7 = r7.HISPj7KHQ7
            int r5 = r5 - r7
            r14.mTranslationRightLimit = r5
            r14.mTranslationTopLimit = r6
            int r5 = r4.getHeight()
            oOOO0O0O.o0oo0O0o.OooO0O0 r7 = r14.mDraggingItemInfo
            int r7 = r7.Wja3o2vx62
            int r5 = r5 - r7
            r14.mTranslationBottomLimit = r5
            int r5 = r14.mLayoutOrientation
            if (r5 == 0) goto L_0x004c
            if (r5 == r1) goto L_0x0030
            goto L_0x006b
        L_0x0030:
            int r5 = -r7
            r14.mTranslationTopLimit = r5
            int r5 = r4.getHeight()
            r14.mTranslationBottomLimit = r5
            int r5 = r14.mTranslationLeftLimit
            int r7 = r4.getPaddingLeft()
            int r7 = r7 + r5
            r14.mTranslationLeftLimit = r7
            int r5 = r14.mTranslationRightLimit
            int r7 = r4.getPaddingRight()
            int r5 = r5 - r7
            r14.mTranslationRightLimit = r5
            goto L_0x006b
        L_0x004c:
            int r5 = r14.mTranslationTopLimit
            int r7 = r4.getPaddingTop()
            int r7 = r7 + r5
            r14.mTranslationTopLimit = r7
            int r5 = r14.mTranslationBottomLimit
            int r7 = r4.getPaddingBottom()
            int r5 = r5 - r7
            r14.mTranslationBottomLimit = r5
            oOOO0O0O.o0oo0O0o.OooO0O0 r5 = r14.mDraggingItemInfo
            int r5 = r5.HISPj7KHQ7
            int r5 = -r5
            r14.mTranslationLeftLimit = r5
            int r5 = r4.getWidth()
            r14.mTranslationRightLimit = r5
        L_0x006b:
            int r5 = r14.mTranslationLeftLimit
            int r7 = r14.mTranslationRightLimit
            int r5 = java.lang.Math.max(r5, r7)
            r14.mTranslationRightLimit = r5
            int r5 = r14.mTranslationTopLimit
            int r7 = r14.mTranslationBottomLimit
            int r5 = java.lang.Math.max(r5, r7)
            r14.mTranslationBottomLimit = r5
            boolean r5 = r14.mIsScrolling
            if (r5 != 0) goto L_0x015b
            int r5 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOoo0(r4, r1)
            androidx.recyclerview.widget.OooO0o0 r7 = r4.getLayoutManager()
            boolean r8 = r7 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r8 == 0) goto L_0x00a2
            androidx.recyclerview.widget.LinearLayoutManager r7 = (androidx.recyclerview.widget.LinearLayoutManager) r7
            int r8 = r7.getChildCount()
            int r8 = r8 - r1
            android.view.View r8 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOoo(r7, r8, r0)
            if (r8 != 0) goto L_0x009d
            goto L_0x00a2
        L_0x009d:
            int r7 = r7.getPosition(r8)
            goto L_0x00a3
        L_0x00a2:
            r7 = r0
        L_0x00a3:
            oOOO0O0O.o0oo0O0o.OooO0OO r8 = r14.mRange
            r9 = 0
            if (r5 == r0) goto L_0x00cd
            if (r7 != r0) goto L_0x00ab
            goto L_0x00cd
        L_0x00ab:
            int r10 = r4.getChildCount()
            r11 = r6
        L_0x00b0:
            if (r11 >= r10) goto L_0x00cd
            android.view.View r12 = r4.getChildAt(r11)
            androidx.recyclerview.widget.OooOO0o r13 = r4.getChildViewHolder(r12)
            if (r13 == 0) goto L_0x00cb
            int r13 = r13.getLayoutPosition()
            if (r13 < r5) goto L_0x00cb
            if (r13 > r7) goto L_0x00cb
            boolean r13 = r8.HISPj7KHQ7(r13)
            if (r13 == 0) goto L_0x00cb
            goto L_0x00ce
        L_0x00cb:
            int r11 = r11 + r1
            goto L_0x00b0
        L_0x00cd:
            r12 = r9
        L_0x00ce:
            oOOO0O0O.o0oo0O0o.OooO0OO r8 = r14.mRange
            if (r5 == r0) goto L_0x00f8
            if (r7 != r0) goto L_0x00d5
            goto L_0x00f8
        L_0x00d5:
            int r10 = r4.getChildCount()
            int r10 = r10 - r1
        L_0x00da:
            if (r10 < 0) goto L_0x00f8
            android.view.View r11 = r4.getChildAt(r10)
            androidx.recyclerview.widget.OooOO0o r13 = r4.getChildViewHolder(r11)
            if (r13 == 0) goto L_0x00f6
            int r13 = r13.getLayoutPosition()
            if (r13 < r5) goto L_0x00f6
            if (r13 > r7) goto L_0x00f6
            boolean r13 = r8.HISPj7KHQ7(r13)
            if (r13 == 0) goto L_0x00f6
            r9 = r11
            goto L_0x00f8
        L_0x00f6:
            int r10 = r10 + r0
            goto L_0x00da
        L_0x00f8:
            int r0 = r14.mLayoutOrientation
            if (r0 == 0) goto L_0x0125
            if (r0 == r1) goto L_0x00ff
            goto L_0x015b
        L_0x00ff:
            if (r12 == 0) goto L_0x010d
            int r0 = r14.mTranslationBottomLimit
            int r5 = r12.getTop()
            int r0 = java.lang.Math.min(r0, r5)
            r14.mTranslationTopLimit = r0
        L_0x010d:
            if (r9 == 0) goto L_0x015b
            int r0 = r9.getBottom()
            oOOO0O0O.o0oo0O0o.OooO0O0 r5 = r14.mDraggingItemInfo
            int r5 = r5.Wja3o2vx62
            int r0 = r0 - r5
            int r0 = java.lang.Math.max(r6, r0)
            int r5 = r14.mTranslationBottomLimit
            int r0 = java.lang.Math.min(r5, r0)
            r14.mTranslationBottomLimit = r0
            goto L_0x015b
        L_0x0125:
            if (r12 == 0) goto L_0x0133
            int r0 = r14.mTranslationLeftLimit
            int r5 = r12.getLeft()
            int r0 = java.lang.Math.min(r0, r5)
            r14.mTranslationLeftLimit = r0
        L_0x0133:
            if (r9 == 0) goto L_0x015b
            int r0 = r9.getRight()
            oOOO0O0O.o0oo0O0o.OooO0O0 r5 = r14.mDraggingItemInfo
            int r5 = r5.HISPj7KHQ7
            int r0 = r0 - r5
            int r0 = java.lang.Math.max(r6, r0)
            int r5 = r14.mTranslationRightLimit
            int r0 = java.lang.Math.min(r5, r0)
            r14.mTranslationRightLimit = r0
            goto L_0x015b
        L_0x014b:
            int r0 = r4.getPaddingLeft()
            r14.mTranslationLeftLimit = r0
            r14.mTranslationRightLimit = r0
            int r0 = r4.getPaddingTop()
            r14.mTranslationTopLimit = r0
            r14.mTranslationBottomLimit = r0
        L_0x015b:
            int r0 = r14.mTouchPositionX
            oOOO0O0O.o0oo0O0o.OooO0O0 r5 = r14.mDraggingItemInfo
            int r7 = r5.DxDJysLV5r
            int r0 = r0 - r7
            r14.mTranslationX = r0
            int r7 = r14.mTouchPositionY
            int r5 = r5.BsUTWEAMAI
            int r7 = r7 - r5
            r14.mTranslationY = r7
            int r5 = r14.mLayoutType
            if (r5 == r1) goto L_0x0171
            if (r5 != 0) goto L_0x018f
        L_0x0171:
            int r5 = r14.mTranslationLeftLimit
            int r7 = r14.mTranslationRightLimit
            int r0 = java.lang.Math.max(r0, r5)
            int r0 = java.lang.Math.min(r0, r7)
            r14.mTranslationX = r0
            int r0 = r14.mTranslationY
            int r5 = r14.mTranslationTopLimit
            int r7 = r14.mTranslationBottomLimit
            int r0 = java.lang.Math.max(r0, r5)
            int r0 = java.lang.Math.min(r0, r7)
            r14.mTranslationY = r0
        L_0x018f:
            int r0 = r14.mTranslationX
            if (r2 != r0) goto L_0x0199
            int r2 = r14.mTranslationY
            if (r3 == r2) goto L_0x0198
            goto L_0x0199
        L_0x0198:
            r1 = r6
        L_0x0199:
            if (r1 != 0) goto L_0x019d
            if (r15 == 0) goto L_0x01a8
        L_0x019d:
            float r15 = (float) r0
            int r0 = r14.mTranslationY
            r14.OooOOoo(r15, r0)
            int r15 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            r4.postInvalidateOnAnimation()
        L_0x01a8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oo0O0o.C6509OyIbF7L6XB.OooOOO0(boolean):boolean");
    }

    public final void OooOOOO(NinePatchDrawable ninePatchDrawable) {
        this.mShadowDrawable = ninePatchDrawable;
        if (ninePatchDrawable != null) {
            ninePatchDrawable.getPadding(this.mShadowPadding);
        }
    }

    public final void OooOOOo(C6500OooO00o oooO00o) {
        this.mStartAnimationDurationMillis = (long) oooO00o.HISPj7KHQ7;
        this.mTargetDraggingItemScale = oooO00o.Wja3o2vx62;
        this.mScaleInterpolator = null;
        this.mTargetDraggingItemRotation = oooO00o.eyd3OXAZgV;
        this.mRotationInterpolator = null;
        this.mTargetDraggingItemAlpha = oooO00o.DxDJysLV5r;
        this.mAlphaInterpolator = null;
    }

    public final boolean OooOOo(int i, int i2, boolean z) {
        this.mTouchPositionX = i;
        this.mTouchPositionY = i2;
        return OooOOO0(z);
    }

    public final void OooOOo0(C6501OooO0O0 oooO0O0, int i, int i2) {
        if (!this.mStarted) {
            View view = this.Wja3o2vx62.itemView;
            this.mDraggingItemInfo = oooO0O0;
            this.mDraggingItemImage = OyIbF7L6XB(view, this.mShadowDrawable);
            RecyclerView recyclerView = this.HISPj7KHQ7;
            this.mTranslationLeftLimit = recyclerView.getPaddingLeft();
            this.mTranslationTopLimit = recyclerView.getPaddingTop();
            this.mLayoutOrientation = C8368OooOo0o.Oooo0(recyclerView);
            this.mLayoutType = C8368OooOo0o.Oooo00O(recyclerView);
            this.mInitialDraggingItemScaleX = view.getScaleX();
            this.mInitialDraggingItemScaleY = view.getScaleY();
            this.mLastDraggingItemScaleX = 1.0f;
            this.mLastDraggingItemScaleY = 1.0f;
            this.mLastDraggingItemRotation = 0.0f;
            this.mLastDraggingItemAlpha = 1.0f;
            view.setVisibility(4);
            OooOOo(i, i2, true);
            recyclerView.addItemDecoration(this);
            this.mStartMillis = System.currentTimeMillis();
            this.mStarted = true;
        }
    }

    public final void OooOOoo(float f, int i) {
        C0372OooOO0o oooOO0o = this.Wja3o2vx62;
        if (oooOO0o != null) {
            float left = f - ((float) oooOO0o.itemView.getLeft());
            float top = (float) (i - this.Wja3o2vx62.itemView.getTop());
            C0368OooO0Oo itemAnimator = this.HISPj7KHQ7.getItemAnimator();
            if (itemAnimator != null) {
                itemAnimator.cWbN6pumKk(oooOO0o);
            }
            oooOO0o.itemView.setTranslationX(left);
            oooOO0o.itemView.setTranslationY(top);
        }
    }

    public final void OooOo00(C6501OooO0O0 oooO0O0, C0372OooOO0o oooOO0o) {
        if (this.mStarted) {
            if (this.Wja3o2vx62 != oooOO0o) {
                OooO0oo();
                this.Wja3o2vx62 = oooOO0o;
            }
            this.mDraggingItemImage = OyIbF7L6XB(oooOO0o.itemView, this.mShadowDrawable);
            this.mDraggingItemInfo = oooO0O0;
            OooOOO0(true);
        }
    }

    public final Bitmap OyIbF7L6XB(View view, NinePatchDrawable ninePatchDrawable) {
        int top = view.getTop();
        int left = view.getLeft();
        int width = view.getWidth();
        int height = view.getHeight();
        Rect rect = this.mShadowPadding;
        int i = rect.left + width + rect.right;
        int i2 = rect.top + height + rect.bottom;
        view.measure(View.MeasureSpec.makeMeasureSpec(width, 1073741824), View.MeasureSpec.makeMeasureSpec(height, 1073741824));
        view.layout(left, top, width + left, height + top);
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        if (ninePatchDrawable != null) {
            ninePatchDrawable.setBounds(0, 0, i, i2);
            ninePatchDrawable.draw(canvas);
        }
        int save = canvas.save();
        Rect rect2 = this.mShadowPadding;
        canvas.clipRect(rect2.left, rect2.top, i - rect2.right, i2 - rect2.bottom);
        Rect rect3 = this.mShadowPadding;
        canvas.translate((float) rect3.left, (float) rect3.top);
        view.draw(canvas);
        canvas.restoreToCount(save);
        return createBitmap;
    }

    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, C2448o00o0O o00o0o) {
        if (this.mDraggingItemImage != null) {
            int min = (int) Math.min(System.currentTimeMillis() - this.mStartMillis, this.mStartAnimationDurationMillis);
            long j = this.mStartAnimationDurationMillis;
            float f = j > 0 ? ((float) min) / ((float) j) : 1.0f;
            Interpolator interpolator = this.mScaleInterpolator;
            float interpolation = interpolator != null ? interpolator.getInterpolation(f) : f;
            float f2 = this.mTargetDraggingItemScale;
            float f3 = this.mInitialDraggingItemScaleX;
            float Wja3o2vx62 = C2371HISPj7KHQ7.Wja3o2vx62(f2, f3, interpolation, f3);
            float f4 = this.mInitialDraggingItemScaleY;
            float Wja3o2vx622 = C2371HISPj7KHQ7.Wja3o2vx62(f2, f4, interpolation, f4);
            Interpolator interpolator2 = this.mAlphaInterpolator;
            float Wja3o2vx623 = C2371HISPj7KHQ7.Wja3o2vx62(this.mTargetDraggingItemAlpha, 1.0f, interpolator2 != null ? interpolator2.getInterpolation(f) : f, 1.0f);
            Interpolator interpolator3 = this.mRotationInterpolator;
            float interpolation2 = (interpolator3 != null ? interpolator3.getInterpolation(f) : f) * this.mTargetDraggingItemRotation;
            if (Wja3o2vx62 > 0.0f && Wja3o2vx622 > 0.0f && Wja3o2vx623 > 0.0f) {
                this.mPaint.setAlpha((int) (255.0f * Wja3o2vx623));
                int save = canvas.save();
                int i = this.mTranslationX;
                C6501OooO0O0 oooO0O0 = this.mDraggingItemInfo;
                canvas.translate((float) (i + oooO0O0.DxDJysLV5r), (float) (this.mTranslationY + oooO0O0.BsUTWEAMAI));
                canvas.scale(Wja3o2vx62, Wja3o2vx622);
                canvas.rotate(interpolation2);
                Rect rect = this.mShadowPadding;
                int i2 = rect.left;
                C6501OooO0O0 oooO0O02 = this.mDraggingItemInfo;
                canvas.translate((float) (-(i2 + oooO0O02.DxDJysLV5r)), (float) (-(rect.top + oooO0O02.BsUTWEAMAI)));
                canvas.drawBitmap(this.mDraggingItemImage, 0.0f, 0.0f, this.mPaint);
                canvas.restoreToCount(save);
            }
            if (f < 1.0f) {
                int i3 = C1550OoooOo0.HISPj7KHQ7;
                this.HISPj7KHQ7.postInvalidateOnAnimation();
            }
            this.mLastDraggingItemScaleX = Wja3o2vx62;
            this.mLastDraggingItemScaleY = Wja3o2vx622;
            this.mLastDraggingItemRotation = interpolation2;
            this.mLastDraggingItemAlpha = Wja3o2vx623;
        }
    }
}
