package oOOO0O0O.o000o0O0;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;
import oOOO0O0O.OooOO0.C0404OooO0Oo;
import oOOO0O0O.o000Oooo.C1550OoooOo0;

/* renamed from: oOOO0O0O.o000o0O0.SJowARcXwM  reason: case insensitive filesystem */
public final class C1602SJowARcXwM {
    private static final int BASE_SETTLE_DURATION = 256;
    private static final int EDGE_SIZE = 20;
    private static final int MAX_SETTLE_DURATION = 600;
    private static final String TAG = "ViewDragHelper";
    private static final Interpolator sInterpolator = new C1601R7N8DF4OVS(0);
    private int mActivePointerId = -1;
    private final C1604cWbN6pumKk mCallback;
    private View mCapturedView;
    private final int mDefaultEdgeSize;
    private int mDragState;
    private int[] mEdgeDragsInProgress;
    private int[] mEdgeDragsLocked;
    private int mEdgeSize;
    private int[] mInitialEdgesTouched;
    private float[] mInitialMotionX;
    private float[] mInitialMotionY;
    private float[] mLastMotionX;
    private float[] mLastMotionY;
    private float mMaxVelocity;
    private float mMinVelocity;
    private final ViewGroup mParentView;
    private int mPointersDown;
    private boolean mReleaseInProgress;
    private OverScroller mScroller;
    private final Runnable mSetIdleRunnable = new C0404OooO0Oo((Object) this, 12);
    private int mTouchSlop;
    private int mTrackingEdges;
    private VelocityTracker mVelocityTracker;

    public C1602SJowARcXwM(Context context, ViewGroup viewGroup, C1604cWbN6pumKk cwbn6pumkk) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        } else if (cwbn6pumkk != null) {
            this.mParentView = viewGroup;
            this.mCallback = cwbn6pumkk;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int i = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
            this.mDefaultEdgeSize = i;
            this.mEdgeSize = i;
            this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
            this.mMaxVelocity = (float) viewConfiguration.getScaledMaximumFlingVelocity();
            this.mMinVelocity = (float) viewConfiguration.getScaledMinimumFlingVelocity();
            this.mScroller = new OverScroller(context, sInterpolator);
        } else {
            throw new IllegalArgumentException("Callback may not be null");
        }
    }

    public static C1602SJowARcXwM OyIbF7L6XB(ViewGroup viewGroup, float f, C1604cWbN6pumKk cwbn6pumkk) {
        C1602SJowARcXwM sJowARcXwM = new C1602SJowARcXwM(viewGroup.getContext(), viewGroup, cwbn6pumkk);
        sJowARcXwM.mTouchSlop = (int) ((1.0f / f) * ((float) sJowARcXwM.mTouchSlop));
        return sJowARcXwM;
    }

    public final boolean BsUTWEAMAI(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z = this.mCallback.eyd3OXAZgV(view) > 0;
        boolean z2 = this.mCallback.DxDJysLV5r() > 0;
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.mTouchSlop) : z2 && Math.abs(f2) > ((float) this.mTouchSlop);
        }
        float f3 = f2 * f2;
        int i = this.mTouchSlop;
        return f3 + (f * f) > ((float) (i * i));
    }

    public final boolean DxDJysLV5r() {
        int length = this.mInitialMotionX.length;
        for (int i = 0; i < length; i++) {
            if ((this.mPointersDown & (1 << i)) != 0) {
                float f = this.mLastMotionX[i] - this.mInitialMotionX[i];
                float f2 = this.mLastMotionY[i] - this.mInitialMotionY[i];
                float f3 = (f2 * f2) + (f * f);
                int i2 = this.mTouchSlop;
                if (f3 > ((float) (i2 * i2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void HISPj7KHQ7() {
        this.mActivePointerId = -1;
        float[] fArr = this.mInitialMotionX;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.mInitialMotionY, 0.0f);
            Arrays.fill(this.mLastMotionX, 0.0f);
            Arrays.fill(this.mLastMotionY, 0.0f);
            Arrays.fill(this.mInitialEdgesTouched, 0);
            Arrays.fill(this.mEdgeDragsInProgress, 0);
            Arrays.fill(this.mEdgeDragsLocked, 0);
            this.mPointersDown = 0;
        }
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    public final void OooO(MotionEvent motionEvent) {
        int i;
        int i2 = 1;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            HISPj7KHQ7();
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int i3 = 0;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View OooO00o = OooO00o((int) x, (int) y);
            OooOO0o(x, y, pointerId);
            OooOo0(pointerId, OooO00o);
            if ((this.mInitialEdgesTouched[pointerId] & this.mTrackingEdges) != 0) {
                this.mCallback.R7N8DF4OVS();
            }
        } else if (actionMasked == 1) {
            if (this.mDragState == 1) {
                OooOO0();
            }
            HISPj7KHQ7();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.mDragState == 1) {
                    this.mReleaseInProgress = true;
                    this.mCallback.OooO00o(this.mCapturedView, 0.0f, 0.0f);
                    this.mReleaseInProgress = false;
                    if (this.mDragState == 1) {
                        OooOOO(0);
                    }
                }
                HISPj7KHQ7();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x2 = motionEvent.getX(actionIndex);
                float y2 = motionEvent.getY(actionIndex);
                OooOO0o(x2, y2, pointerId2);
                if (this.mDragState == 0) {
                    OooOo0(pointerId2, OooO00o((int) x2, (int) y2));
                    if ((this.mInitialEdgesTouched[pointerId2] & this.mTrackingEdges) != 0) {
                        this.mCallback.R7N8DF4OVS();
                        return;
                    }
                    return;
                }
                int i4 = (int) x2;
                int i5 = (int) y2;
                View view = this.mCapturedView;
                if (view != null) {
                    if (i4 < view.getLeft() || i4 >= view.getRight() || i5 < view.getTop() || i5 >= view.getBottom()) {
                        i2 = 0;
                    }
                    i3 = i2;
                }
                if (i3 != 0) {
                    OooOo0(pointerId2, this.mCapturedView);
                }
            } else if (actionMasked == 6) {
                int pointerId3 = motionEvent.getPointerId(actionIndex);
                if (this.mDragState == 1 && pointerId3 == this.mActivePointerId) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (true) {
                        if (i3 >= pointerCount) {
                            i = -1;
                            break;
                        }
                        int pointerId4 = motionEvent.getPointerId(i3);
                        if (pointerId4 != this.mActivePointerId) {
                            View OooO00o2 = OooO00o((int) motionEvent.getX(i3), (int) motionEvent.getY(i3));
                            View view2 = this.mCapturedView;
                            if (OooO00o2 == view2 && OooOo0(pointerId4, view2)) {
                                i = this.mActivePointerId;
                                break;
                            }
                        }
                        i3++;
                    }
                    if (i == -1) {
                        OooOO0();
                    }
                }
                R7N8DF4OVS(pointerId3);
            }
        } else if (this.mDragState != 1) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (i3 < pointerCount2) {
                int pointerId5 = motionEvent.getPointerId(i3);
                if (OooO0oo(pointerId5)) {
                    float x3 = motionEvent.getX(i3);
                    float y3 = motionEvent.getY(i3);
                    float f = x3 - this.mInitialMotionX[pointerId5];
                    float f2 = y3 - this.mInitialMotionY[pointerId5];
                    OooOO0O(f, f2, pointerId5);
                    if (this.mDragState != 1) {
                        View OooO00o3 = OooO00o((int) x3, (int) y3);
                        if (BsUTWEAMAI(OooO00o3, f, f2) && OooOo0(pointerId5, OooO00o3)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i3++;
            }
            OooOOO0(motionEvent);
        } else if (OooO0oo(this.mActivePointerId)) {
            int findPointerIndex = motionEvent.findPointerIndex(this.mActivePointerId);
            float x4 = motionEvent.getX(findPointerIndex);
            float y4 = motionEvent.getY(findPointerIndex);
            float[] fArr = this.mLastMotionX;
            int i6 = this.mActivePointerId;
            int i7 = (int) (x4 - fArr[i6]);
            int i8 = (int) (y4 - this.mLastMotionY[i6]);
            int left = this.mCapturedView.getLeft() + i7;
            int top = this.mCapturedView.getTop() + i8;
            int left2 = this.mCapturedView.getLeft();
            int top2 = this.mCapturedView.getTop();
            if (i7 != 0) {
                left = this.mCallback.HISPj7KHQ7(left, this.mCapturedView);
                int i9 = C1550OoooOo0.HISPj7KHQ7;
                this.mCapturedView.offsetLeftAndRight(left - left2);
            }
            if (i8 != 0) {
                top = this.mCallback.Wja3o2vx62(top, this.mCapturedView);
                int i10 = C1550OoooOo0.HISPj7KHQ7;
                this.mCapturedView.offsetTopAndBottom(top - top2);
            }
            if (!(i7 == 0 && i8 == 0)) {
                this.mCallback.OyIbF7L6XB(left, this.mCapturedView, top);
            }
            OooOOO0(motionEvent);
        }
    }

    public final View OooO00o(int i, int i2) {
        for (int childCount = this.mParentView.getChildCount() - 1; childCount >= 0; childCount--) {
            ViewGroup viewGroup = this.mParentView;
            this.mCallback.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x006e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooO0O0(int r10, int r11, int r12, int r13) {
        /*
            r9 = this;
            android.view.View r0 = r9.mCapturedView
            int r2 = r0.getLeft()
            android.view.View r0 = r9.mCapturedView
            int r3 = r0.getTop()
            int r4 = r10 - r2
            int r5 = r11 - r3
            r10 = 0
            if (r4 != 0) goto L_0x001e
            if (r5 != 0) goto L_0x001e
            android.widget.OverScroller r11 = r9.mScroller
            r11.abortAnimation()
            r9.OooOOO(r10)
            return r10
        L_0x001e:
            android.view.View r11 = r9.mCapturedView
            float r0 = r9.mMinVelocity
            int r0 = (int) r0
            float r1 = r9.mMaxVelocity
            int r1 = (int) r1
            int r6 = java.lang.Math.abs(r12)
            if (r6 >= r0) goto L_0x002e
            r12 = r10
            goto L_0x0035
        L_0x002e:
            if (r6 <= r1) goto L_0x0035
            if (r12 <= 0) goto L_0x0034
            r12 = r1
            goto L_0x0035
        L_0x0034:
            int r12 = -r1
        L_0x0035:
            float r0 = r9.mMinVelocity
            int r0 = (int) r0
            float r1 = r9.mMaxVelocity
            int r1 = (int) r1
            int r6 = java.lang.Math.abs(r13)
            if (r6 >= r0) goto L_0x0043
        L_0x0041:
            r13 = r10
            goto L_0x004b
        L_0x0043:
            if (r6 <= r1) goto L_0x004b
            if (r13 <= 0) goto L_0x0049
            r13 = r1
            goto L_0x004b
        L_0x0049:
            int r10 = -r1
            goto L_0x0041
        L_0x004b:
            int r10 = java.lang.Math.abs(r4)
            int r0 = java.lang.Math.abs(r5)
            int r1 = java.lang.Math.abs(r12)
            int r6 = java.lang.Math.abs(r13)
            int r7 = r1 + r6
            int r8 = r10 + r0
            if (r12 == 0) goto L_0x0065
            float r10 = (float) r1
            float r1 = (float) r7
        L_0x0063:
            float r10 = r10 / r1
            goto L_0x0068
        L_0x0065:
            float r10 = (float) r10
            float r1 = (float) r8
            goto L_0x0063
        L_0x0068:
            if (r13 == 0) goto L_0x006e
            float r0 = (float) r6
            float r1 = (float) r7
        L_0x006c:
            float r0 = r0 / r1
            goto L_0x0071
        L_0x006e:
            float r0 = (float) r0
            float r1 = (float) r8
            goto L_0x006c
        L_0x0071:
            oOOO0O0O.o000o0O0.cWbN6pumKk r1 = r9.mCallback
            int r11 = r1.eyd3OXAZgV(r11)
            int r11 = r9.cWbN6pumKk(r4, r12, r11)
            oOOO0O0O.o000o0O0.cWbN6pumKk r12 = r9.mCallback
            int r12 = r12.DxDJysLV5r()
            int r12 = r9.cWbN6pumKk(r5, r13, r12)
            float r11 = (float) r11
            float r11 = r11 * r10
            float r10 = (float) r12
            float r10 = r10 * r0
            float r10 = r10 + r11
            int r6 = (int) r10
            android.widget.OverScroller r1 = r9.mScroller
            r1.startScroll(r2, r3, r4, r5, r6)
            r10 = 2
            r9.OooOOO(r10)
            r10 = 1
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000o0O0.C1602SJowARcXwM.OooO0O0(int, int, int, int):boolean");
    }

    public final View OooO0OO() {
        return this.mCapturedView;
    }

    public final int OooO0Oo() {
        return this.mDefaultEdgeSize;
    }

    public final int OooO0o() {
        return this.mTouchSlop;
    }

    public final int OooO0o0() {
        return this.mEdgeSize;
    }

    public final int OooO0oO() {
        return this.mDragState;
    }

    public final boolean OooO0oo(int i) {
        if ((this.mPointersDown & (1 << i)) != 0) {
            return true;
        }
        Log.e(TAG, "Ignoring pointerId=" + i + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public final void OooOO0() {
        this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaxVelocity);
        float xVelocity = this.mVelocityTracker.getXVelocity(this.mActivePointerId);
        float f = this.mMinVelocity;
        float f2 = this.mMaxVelocity;
        float abs = Math.abs(xVelocity);
        float f3 = 0.0f;
        if (abs < f) {
            xVelocity = 0.0f;
        } else if (abs > f2) {
            xVelocity = xVelocity > 0.0f ? f2 : -f2;
        }
        float yVelocity = this.mVelocityTracker.getYVelocity(this.mActivePointerId);
        float f4 = this.mMinVelocity;
        float f5 = this.mMaxVelocity;
        float abs2 = Math.abs(yVelocity);
        if (abs2 >= f4) {
            if (abs2 > f5) {
                if (yVelocity > 0.0f) {
                    f3 = f5;
                } else {
                    yVelocity = -f5;
                }
            }
            f3 = yVelocity;
        }
        this.mReleaseInProgress = true;
        this.mCallback.OooO00o(this.mCapturedView, xVelocity, f3);
        this.mReleaseInProgress = false;
        if (this.mDragState == 1) {
            OooOOO(0);
        }
    }

    public final void OooOO0O(float f, float f2, int i) {
        boolean eyd3OXAZgV = eyd3OXAZgV(f, f2, i, 1);
        if (eyd3OXAZgV(f2, f, i, 4)) {
            eyd3OXAZgV |= true;
        }
        if (eyd3OXAZgV(f, f2, i, 2)) {
            eyd3OXAZgV |= true;
        }
        if (eyd3OXAZgV(f2, f, i, 8)) {
            eyd3OXAZgV |= true;
        }
        if (eyd3OXAZgV) {
            int[] iArr = this.mEdgeDragsInProgress;
            iArr[i] = iArr[i] | eyd3OXAZgV;
            this.mCallback.BsUTWEAMAI(eyd3OXAZgV ? 1 : 0, i);
        }
    }

    public final void OooOO0o(float f, float f2, int i) {
        float[] fArr = this.mInitialMotionX;
        int i2 = 0;
        if (fArr == null || fArr.length <= i) {
            int i3 = i + 1;
            float[] fArr2 = new float[i3];
            float[] fArr3 = new float[i3];
            float[] fArr4 = new float[i3];
            float[] fArr5 = new float[i3];
            int[] iArr = new int[i3];
            int[] iArr2 = new int[i3];
            int[] iArr3 = new int[i3];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.mInitialMotionY;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.mLastMotionX;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.mLastMotionY;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.mInitialEdgesTouched;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.mEdgeDragsInProgress;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.mEdgeDragsLocked;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.mInitialMotionX = fArr2;
            this.mInitialMotionY = fArr3;
            this.mLastMotionX = fArr4;
            this.mLastMotionY = fArr5;
            this.mInitialEdgesTouched = iArr;
            this.mEdgeDragsInProgress = iArr2;
            this.mEdgeDragsLocked = iArr3;
        }
        float[] fArr9 = this.mInitialMotionX;
        this.mLastMotionX[i] = f;
        fArr9[i] = f;
        float[] fArr10 = this.mInitialMotionY;
        this.mLastMotionY[i] = f2;
        fArr10[i] = f2;
        int[] iArr7 = this.mInitialEdgesTouched;
        int i4 = (int) f;
        int i5 = (int) f2;
        if (i4 < this.mParentView.getLeft() + this.mEdgeSize) {
            i2 = 1;
        }
        if (i5 < this.mParentView.getTop() + this.mEdgeSize) {
            i2 |= 4;
        }
        if (i4 > this.mParentView.getRight() - this.mEdgeSize) {
            i2 |= 2;
        }
        if (i5 > this.mParentView.getBottom() - this.mEdgeSize) {
            i2 |= 8;
        }
        iArr7[i] = i2;
        this.mPointersDown |= 1 << i;
    }

    public final void OooOOO(int i) {
        this.mParentView.removeCallbacks(this.mSetIdleRunnable);
        if (this.mDragState != i) {
            this.mDragState = i;
            this.mCallback.SJowARcXwM(i);
            if (this.mDragState == 0) {
                this.mCapturedView = null;
            }
        }
    }

    public final void OooOOO0(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (OooO0oo(pointerId)) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.mLastMotionX[pointerId] = x;
                this.mLastMotionY[pointerId] = y;
            }
        }
    }

    public final void OooOOOO(int i) {
        this.mEdgeSize = i;
    }

    public final void OooOOOo(int i) {
        this.mTrackingEdges = i;
    }

    public final boolean OooOOo(int i, int i2) {
        if (this.mReleaseInProgress) {
            return OooO0O0(i, i2, (int) this.mVelocityTracker.getXVelocity(this.mActivePointerId), (int) this.mVelocityTracker.getYVelocity(this.mActivePointerId));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    public final void OooOOo0(float f) {
        this.mMinVelocity = f;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00d9, code lost:
        if (r12 != r11) goto L_0x00e2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooOOoo(android.view.MotionEvent r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            int r2 = r17.getActionMasked()
            int r3 = r17.getActionIndex()
            if (r2 != 0) goto L_0x0011
            r16.HISPj7KHQ7()
        L_0x0011:
            android.view.VelocityTracker r4 = r0.mVelocityTracker
            if (r4 != 0) goto L_0x001b
            android.view.VelocityTracker r4 = android.view.VelocityTracker.obtain()
            r0.mVelocityTracker = r4
        L_0x001b:
            android.view.VelocityTracker r4 = r0.mVelocityTracker
            r4.addMovement(r1)
            r4 = 1
            r5 = 2
            if (r2 == 0) goto L_0x0100
            if (r2 == r4) goto L_0x00fb
            if (r2 == r5) goto L_0x006e
            r7 = 3
            if (r2 == r7) goto L_0x00fb
            r7 = 5
            if (r2 == r7) goto L_0x003c
            r5 = 6
            if (r2 == r5) goto L_0x0034
        L_0x0031:
            r6 = 0
            goto L_0x012f
        L_0x0034:
            int r1 = r1.getPointerId(r3)
            r0.R7N8DF4OVS(r1)
            goto L_0x0031
        L_0x003c:
            int r2 = r1.getPointerId(r3)
            float r7 = r1.getX(r3)
            float r1 = r1.getY(r3)
            r0.OooOO0o(r7, r1, r2)
            int r3 = r0.mDragState
            if (r3 != 0) goto L_0x005e
            int[] r1 = r0.mInitialEdgesTouched
            r1 = r1[r2]
            int r2 = r0.mTrackingEdges
            r1 = r1 & r2
            if (r1 == 0) goto L_0x0031
            oOOO0O0O.o000o0O0.cWbN6pumKk r1 = r0.mCallback
            r1.R7N8DF4OVS()
            goto L_0x0031
        L_0x005e:
            if (r3 != r5) goto L_0x0031
            int r3 = (int) r7
            int r1 = (int) r1
            android.view.View r1 = r0.OooO00o(r3, r1)
            android.view.View r3 = r0.mCapturedView
            if (r1 != r3) goto L_0x0031
            r0.OooOo0(r2, r1)
            goto L_0x0031
        L_0x006e:
            float[] r2 = r0.mInitialMotionX
            if (r2 == 0) goto L_0x0031
            float[] r2 = r0.mInitialMotionY
            if (r2 != 0) goto L_0x0077
            goto L_0x0031
        L_0x0077:
            int r2 = r17.getPointerCount()
            r3 = 0
        L_0x007c:
            if (r3 >= r2) goto L_0x00f6
            int r5 = r1.getPointerId(r3)
            boolean r7 = r0.OooO0oo(r5)
            if (r7 != 0) goto L_0x008a
            goto L_0x00f3
        L_0x008a:
            float r7 = r1.getX(r3)
            float r8 = r1.getY(r3)
            float[] r9 = r0.mInitialMotionX
            r9 = r9[r5]
            float r9 = r7 - r9
            float[] r10 = r0.mInitialMotionY
            r10 = r10[r5]
            float r10 = r8 - r10
            int r7 = (int) r7
            int r8 = (int) r8
            android.view.View r7 = r0.OooO00o(r7, r8)
            if (r7 == 0) goto L_0x00ae
            boolean r8 = r0.BsUTWEAMAI(r7, r9, r10)
            if (r8 == 0) goto L_0x00ae
            r8 = r4
            goto L_0x00af
        L_0x00ae:
            r8 = 0
        L_0x00af:
            if (r8 == 0) goto L_0x00e2
            int r11 = r7.getLeft()
            int r12 = (int) r9
            int r12 = r12 + r11
            oOOO0O0O.o000o0O0.cWbN6pumKk r13 = r0.mCallback
            int r12 = r13.HISPj7KHQ7(r12, r7)
            int r13 = r7.getTop()
            int r14 = (int) r10
            int r14 = r14 + r13
            oOOO0O0O.o000o0O0.cWbN6pumKk r15 = r0.mCallback
            int r14 = r15.Wja3o2vx62(r14, r7)
            oOOO0O0O.o000o0O0.cWbN6pumKk r15 = r0.mCallback
            int r15 = r15.eyd3OXAZgV(r7)
            oOOO0O0O.o000o0O0.cWbN6pumKk r6 = r0.mCallback
            int r6 = r6.DxDJysLV5r()
            if (r15 == 0) goto L_0x00db
            if (r15 <= 0) goto L_0x00e2
            if (r12 != r11) goto L_0x00e2
        L_0x00db:
            if (r6 == 0) goto L_0x00f6
            if (r6 <= 0) goto L_0x00e2
            if (r14 != r13) goto L_0x00e2
            goto L_0x00f6
        L_0x00e2:
            r0.OooOO0O(r9, r10, r5)
            int r6 = r0.mDragState
            if (r6 != r4) goto L_0x00ea
            goto L_0x00f6
        L_0x00ea:
            if (r8 == 0) goto L_0x00f3
            boolean r5 = r0.OooOo0(r5, r7)
            if (r5 == 0) goto L_0x00f3
            goto L_0x00f6
        L_0x00f3:
            int r3 = r3 + 1
            goto L_0x007c
        L_0x00f6:
            r16.OooOOO0(r17)
            goto L_0x0031
        L_0x00fb:
            r16.HISPj7KHQ7()
            goto L_0x0031
        L_0x0100:
            float r2 = r17.getX()
            float r3 = r17.getY()
            r6 = 0
            int r1 = r1.getPointerId(r6)
            r0.OooOO0o(r2, r3, r1)
            int r2 = (int) r2
            int r3 = (int) r3
            android.view.View r2 = r0.OooO00o(r2, r3)
            android.view.View r3 = r0.mCapturedView
            if (r2 != r3) goto L_0x0121
            int r3 = r0.mDragState
            if (r3 != r5) goto L_0x0121
            r0.OooOo0(r1, r2)
        L_0x0121:
            int[] r2 = r0.mInitialEdgesTouched
            r1 = r2[r1]
            int r2 = r0.mTrackingEdges
            r1 = r1 & r2
            if (r1 == 0) goto L_0x012f
            oOOO0O0O.o000o0O0.cWbN6pumKk r1 = r0.mCallback
            r1.R7N8DF4OVS()
        L_0x012f:
            int r1 = r0.mDragState
            if (r1 != r4) goto L_0x0134
            goto L_0x0135
        L_0x0134:
            r4 = r6
        L_0x0135:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000o0O0.C1602SJowARcXwM.OooOOoo(android.view.MotionEvent):boolean");
    }

    public final boolean OooOo0(int i, View view) {
        if (view == this.mCapturedView && this.mActivePointerId == i) {
            return true;
        }
        if (view == null || !this.mCallback.OooO0O0(i, view)) {
            return false;
        }
        this.mActivePointerId = i;
        Wja3o2vx62(i, view);
        return true;
    }

    public final boolean OooOo00(int i, View view, int i2) {
        this.mCapturedView = view;
        this.mActivePointerId = -1;
        boolean OooO0O0 = OooO0O0(i, i2, 0, 0);
        if (!OooO0O0 && this.mDragState == 0 && this.mCapturedView != null) {
            this.mCapturedView = null;
        }
        return OooO0O0;
    }

    public final void R7N8DF4OVS(int i) {
        float[] fArr = this.mInitialMotionX;
        if (fArr != null) {
            int i2 = this.mPointersDown;
            int i3 = 1 << i;
            if ((i2 & i3) != 0) {
                fArr[i] = 0.0f;
                this.mInitialMotionY[i] = 0.0f;
                this.mLastMotionX[i] = 0.0f;
                this.mLastMotionY[i] = 0.0f;
                this.mInitialEdgesTouched[i] = 0;
                this.mEdgeDragsInProgress[i] = 0;
                this.mEdgeDragsLocked[i] = 0;
                this.mPointersDown = (~i3) & i2;
            }
        }
    }

    public final boolean SJowARcXwM() {
        if (this.mDragState == 2) {
            boolean computeScrollOffset = this.mScroller.computeScrollOffset();
            int currX = this.mScroller.getCurrX();
            int currY = this.mScroller.getCurrY();
            int left = currX - this.mCapturedView.getLeft();
            int top = currY - this.mCapturedView.getTop();
            if (left != 0) {
                View view = this.mCapturedView;
                int i = C1550OoooOo0.HISPj7KHQ7;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.mCapturedView;
                int i2 = C1550OoooOo0.HISPj7KHQ7;
                view2.offsetTopAndBottom(top);
            }
            if (!(left == 0 && top == 0)) {
                this.mCallback.OyIbF7L6XB(currX, this.mCapturedView, currY);
            }
            if (computeScrollOffset && currX == this.mScroller.getFinalX() && currY == this.mScroller.getFinalY()) {
                this.mScroller.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                this.mParentView.post(this.mSetIdleRunnable);
            }
        }
        return this.mDragState == 2;
    }

    public final void Wja3o2vx62(int i, View view) {
        if (view.getParent() == this.mParentView) {
            this.mCapturedView = view;
            this.mActivePointerId = i;
            this.mCallback.cWbN6pumKk(i, view);
            OooOOO(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.mParentView + ")");
    }

    public final int cWbN6pumKk(int i, int i2, int i3) {
        if (i == 0) {
            return 0;
        }
        int width = this.mParentView.getWidth();
        float f = (float) (width / 2);
        float sin = (((float) Math.sin((double) ((Math.min(1.0f, ((float) Math.abs(i)) / ((float) width)) - 0.5f) * 0.47123894f))) * f) + f;
        int abs = Math.abs(i2);
        return Math.min(abs > 0 ? Math.round(Math.abs(sin / ((float) abs)) * 1000.0f) * 4 : (int) (((((float) Math.abs(i)) / ((float) i3)) + 1.0f) * 256.0f), 600);
    }

    public final boolean eyd3OXAZgV(float f, float f2, int i, int i2) {
        float abs = Math.abs(f);
        float abs2 = Math.abs(f2);
        if ((this.mInitialEdgesTouched[i] & i2) != i2 || (this.mTrackingEdges & i2) == 0 || (this.mEdgeDragsLocked[i] & i2) == i2 || (this.mEdgeDragsInProgress[i] & i2) == i2) {
            return false;
        }
        float f3 = (float) this.mTouchSlop;
        if (abs <= f3 && abs2 <= f3) {
            return false;
        }
        if (abs < abs2 * 0.5f) {
            this.mCallback.getClass();
        }
        return (this.mEdgeDragsInProgress[i] & i2) == 0 && abs > ((float) this.mTouchSlop);
    }
}
