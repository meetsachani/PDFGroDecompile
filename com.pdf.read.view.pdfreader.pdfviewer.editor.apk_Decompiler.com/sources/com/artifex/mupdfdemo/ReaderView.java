package com.artifex.mupdfdemo;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.Scroller;
import com.artifex.utils.DigitalizedEventCallback;
import com.artifex.utils.PdfBitmap;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.NoSuchElementException;

public class ReaderView extends AdapterView<Adapter> implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, ScaleGestureDetector.OnScaleGestureListener, Runnable {
    private static final int FLING_MARGIN = 100;
    private static final int GAP = 20;
    private static boolean HORIZONTAL_SCROLLING = false;
    private static final float MAX_SCALE = 5.0f;
    private static final float MIN_SCALE = 1.0f;
    private static final int MOVING_DIAGONALLY = 0;
    private static final int MOVING_DOWN = 4;
    private static final int MOVING_LEFT = 1;
    private static final int MOVING_RIGHT = 2;
    private static final int MOVING_UP = 3;
    private static final float REFLOW_SCALE_FACTOR = 0.5f;
    public PageView currentPage;
    private DigitalizedEventCallback eventCallback;
    private Adapter mAdapter;
    private final SparseArray<View> mChildViews = new SparseArray<>(3);
    private int mCurrent;
    private final GestureDetector mGestureDetector;
    private float mLastTouchX;
    private float mLastTouchY;
    private boolean mReflow = false;
    private boolean mReflowChanged = false;
    private boolean mResetLayout;
    /* access modifiers changed from: private */
    public float mScale = 1.0f;
    public final ScaleGestureDetector mScaleGestureDetector;
    private boolean mScaling;
    private final Scroller mScroller;
    private int mScrollerLastX;
    private int mScrollerLastY;
    private final Stepper mStepper;
    private boolean mUserInteracting;
    private final LinkedList<View> mViewCache = new LinkedList<>();
    private int mXScroll;
    private int mYScroll;
    private Collection<PdfBitmap> pdfBitmaps;

    public ReaderView(Context context) {
        super(context);
        this.mScaleGestureDetector = new ScaleGestureDetector(context, this);
        this.mGestureDetector = new GestureDetector(this);
        this.mScroller = new Scroller(context);
        this.mStepper = new Stepper(this, this);
    }

    private void addAndMeasureChild(int i, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        }
        addViewInLayout(view, 0, layoutParams, true);
        this.mChildViews.append(i, view);
        measureView(view);
    }

    private static int directionOfTravel(float f, float f2) {
        if (Math.abs(f) > Math.abs(f2) * 2.0f) {
            return f > 0.0f ? 2 : 1;
        }
        if (Math.abs(f2) > Math.abs(f) * 2.0f) {
            return f2 > 0.0f ? 4 : 3;
        }
        return 0;
    }

    private View getCached() {
        if (this.mViewCache.size() == 0) {
            return null;
        }
        return this.mViewCache.removeFirst();
    }

    private Point getCorrection(Rect rect) {
        return new Point(Math.min(Math.max(0, rect.left), rect.right), Math.min(Math.max(0, rect.top), rect.bottom));
    }

    private View getOrCreateChild(int i) {
        View view = this.mChildViews.get(i);
        if (view != null) {
            return view;
        }
        View view2 = this.mAdapter.getView(i, getCached(), this);
        addAndMeasureChild(i, view2);
        onChildSetup(i, view2);
        onScaleChild(view2, Float.valueOf(this.mScale));
        return view2;
    }

    private Rect getScrollBounds(int i, int i2, int i3, int i4) {
        int width = getWidth() - i3;
        int i5 = -i;
        int height = getHeight() - i4;
        int i6 = -i2;
        if (width > i5) {
            width = (width + i5) / 2;
            i5 = width;
        }
        if (height > i6) {
            height = (height + i6) / 2;
            i6 = height;
        }
        return new Rect(width, height, i5, i6);
    }

    private void measureView(View view) {
        view.measure(0, 0);
        if (!this.mReflow) {
            float width = ((float) getWidth()) / ((float) view.getMeasuredWidth());
            view.measure(((int) (((float) view.getMeasuredWidth()) * width * this.mScale)) | 1073741824, ((int) (((float) view.getMeasuredHeight()) * width * this.mScale)) | 1073741824);
            return;
        }
        view.measure(view.getMeasuredWidth() | 1073741824, 1073741824 | view.getMeasuredHeight());
    }

    private void postSettle(final View view) {
        post(new Runnable() {
            public void run() {
                ReaderView.this.onSettle(view);
            }
        });
    }

    private void postUnsettle(final View view) {
        post(new Runnable() {
            public void run() {
                ReaderView.this.onUnsettle(view);
            }
        });
    }

    private void processTouchEvent(MotionEvent motionEvent, boolean z) {
        this.mScaleGestureDetector.onTouchEvent(motionEvent);
        if ((motionEvent.getAction() & 255) == 0) {
            this.mUserInteracting = true;
        }
        if ((motionEvent.getAction() & 255) == 1) {
            this.mUserInteracting = false;
            View view = this.mChildViews.get(this.mCurrent);
            if (view != null && z) {
                if (this.mScroller.isFinished()) {
                    slideViewOntoScreen(view);
                }
                if (this.mScroller.isFinished()) {
                    postSettle(view);
                }
            }
        }
        this.mGestureDetector.onTouchEvent(motionEvent);
        requestLayout();
    }

    private void redrawPage(PageView pageView) {
        if (pageView != null) {
            pageView.updateEntireCanvas(false);
            pageView.updateHq(true);
        }
    }

    private void slideViewOntoScreen(View view) {
        Point correction = getCorrection(getScrollBounds(view));
        int i = correction.x;
        if (i != 0 || correction.y != 0) {
            this.mScrollerLastY = 0;
            this.mScrollerLastX = 0;
            this.mScroller.startScroll(0, 0, i, correction.y, 400);
            this.mStepper.prod();
        }
    }

    private int smartAdvanceAmount(int i, int i2) {
        double d = (double) i;
        int i3 = (int) ((0.9d * d) + 0.5d);
        int i4 = i2 % i3;
        int i5 = i2 / i3;
        if (i4 != 0) {
            double d2 = (double) (i4 / i5);
            if (d2 <= 0.05d * d) {
                i3 += (int) (d2 + 0.5d);
            } else {
                double d3 = (double) ((i3 - i4) / i5);
                if (d3 <= d * 0.1d) {
                    i3 -= (int) (d3 + 0.5d);
                }
            }
        }
        return i3 > i2 ? i2 : i3;
    }

    private Point subScreenSizeOffset(View view) {
        return new Point(Math.max((getWidth() - view.getMeasuredWidth()) / 2, 0), Math.max((getHeight() - view.getMeasuredHeight()) / 2, 0));
    }

    private static boolean withinBoundsInDirectionOfTravel(Rect rect, float f, float f2) {
        int directionOfTravel = directionOfTravel(f, f2);
        if (directionOfTravel == 0) {
            return rect.contains(0, 0);
        }
        if (directionOfTravel == 1) {
            return rect.left <= 0;
        }
        if (directionOfTravel == 2) {
            return rect.right >= 0;
        }
        if (directionOfTravel == 3) {
            return rect.top <= 0;
        }
        if (directionOfTravel == 4) {
            return rect.bottom >= 0;
        }
        throw new NoSuchElementException();
    }

    public void addBitmap(PdfBitmap pdfBitmap) {
        Adapter adapter = this.mAdapter;
        if (adapter instanceof MuPDFPageAdapter) {
            ((MuPDFPageAdapter) adapter).addBitmap(pdfBitmap);
            updateCurrentPage();
        }
    }

    public void applyToChildren(ViewMapper viewMapper) {
        for (int i = 0; i < this.mChildViews.size(); i++) {
            viewMapper.applyToView(this.mChildViews.valueAt(i));
        }
    }

    public Adapter getAdapter() {
        return this.mAdapter;
    }

    public Collection<PdfBitmap> getBitmapList() {
        Adapter adapter = this.mAdapter;
        return adapter instanceof MuPDFPageAdapter ? ((MuPDFPageAdapter) adapter).getPdfBitmapList() : new HashSet();
    }

    public View getDisplayedView() {
        return this.mChildViews.get(this.mCurrent);
    }

    public int getDisplayedViewIndex() {
        return this.mCurrent;
    }

    public DigitalizedEventCallback getEventCallback() {
        PageView pageView = this.currentPage;
        if (pageView == null) {
            return null;
        }
        return pageView.getEventCallback();
    }

    public boolean getScrollingDirection() {
        return HORIZONTAL_SCROLLING;
    }

    public View getSelectedView() {
        return null;
    }

    public View getView(int i) {
        return this.mChildViews.get(i);
    }

    public void moveToNext() {
        View view = this.mChildViews.get(this.mCurrent + 1);
        if (view != null) {
            slideViewOntoScreen(view);
        }
    }

    public void moveToPrevious() {
        View view = this.mChildViews.get(this.mCurrent - 1);
        if (view != null) {
            slideViewOntoScreen(view);
        }
    }

    public void onChildSetup(int i, View view) {
    }

    public boolean onDoubleTap(MotionEvent motionEvent) {
        PageView pageView = this.currentPage;
        if (pageView != null) {
            return pageView.onDoubleTap(motionEvent, this.mScale);
        }
        return false;
    }

    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    public boolean onDown(MotionEvent motionEvent) {
        this.mScroller.forceFinished(true);
        return true;
    }

    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        View view;
        View view2;
        View view3;
        View view4;
        View view5;
        if (!this.mScaling && (view = this.mChildViews.get(this.mCurrent)) != null) {
            Rect scrollBounds = getScrollBounds(view);
            int directionOfTravel = directionOfTravel(f, f2);
            if (directionOfTravel != 1) {
                if (directionOfTravel != 2) {
                    if (directionOfTravel != 3) {
                        if (directionOfTravel != 4) {
                            this.mScrollerLastY = 0;
                            this.mScrollerLastX = 0;
                            new Rect(scrollBounds).inset(-100, -100);
                            withinBoundsInDirectionOfTravel(scrollBounds, f, f2);
                        } else if (HORIZONTAL_SCROLLING || scrollBounds.bottom > 0 || (view5 = this.mChildViews.get(this.mCurrent - 1)) == null) {
                            this.mScrollerLastY = 0;
                            this.mScrollerLastX = 0;
                            new Rect(scrollBounds).inset(-100, -100);
                            withinBoundsInDirectionOfTravel(scrollBounds, f, f2);
                        } else {
                            slideViewOntoScreen(view5);
                        }
                    } else if (HORIZONTAL_SCROLLING || scrollBounds.top < 0 || (view4 = this.mChildViews.get(this.mCurrent + 1)) == null) {
                        this.mScrollerLastY = 0;
                        this.mScrollerLastX = 0;
                        new Rect(scrollBounds).inset(-100, -100);
                        withinBoundsInDirectionOfTravel(scrollBounds, f, f2);
                    } else {
                        slideViewOntoScreen(view4);
                    }
                } else if (!HORIZONTAL_SCROLLING || scrollBounds.right > 0 || (view3 = this.mChildViews.get(this.mCurrent - 1)) == null) {
                    this.mScrollerLastY = 0;
                    this.mScrollerLastX = 0;
                    new Rect(scrollBounds).inset(-100, -100);
                    if (withinBoundsInDirectionOfTravel(scrollBounds, f, f2)) {
                        this.mScroller.fling(0, 0, (int) f, (int) f2, scrollBounds.left, scrollBounds.right, scrollBounds.top, scrollBounds.bottom);
                        this.mStepper.prod();
                    }
                } else {
                    slideViewOntoScreen(view3);
                }
            } else if (!HORIZONTAL_SCROLLING || scrollBounds.left < 0 || (view2 = this.mChildViews.get(this.mCurrent + 1)) == null) {
                this.mScrollerLastY = 0;
                this.mScrollerLastX = 0;
                Rect rect = new Rect(scrollBounds);
                rect.inset(-100, -100);
                if (withinBoundsInDirectionOfTravel(scrollBounds, f, f2) && rect.contains(0, 0)) {
                    this.mScroller.fling(0, 0, (int) f, (int) f2, scrollBounds.left, scrollBounds.right, scrollBounds.top, scrollBounds.bottom);
                    this.mStepper.prod();
                }
            } else {
                slideViewOntoScreen(view2);
            }
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0054, code lost:
        if (((((r8.getMeasuredHeight() + r8.getTop()) + r0.y) + 10) + r7.mYScroll) < (getHeight() / 2)) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x003a, code lost:
        if (((((r8.getMeasuredWidth() + r8.getLeft()) + r0.x) + 10) + r7.mXScroll) < (getWidth() / 2)) goto L_0x0056;
     */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x01dd  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x023e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onLayout(boolean r8, int r9, int r10, int r11, int r12) {
        /*
            r7 = this;
            super.onLayout(r8, r9, r10, r11, r12)
            boolean r8 = r7.isInEditMode()
            if (r8 != 0) goto L_0x0293
            android.util.SparseArray<android.view.View> r8 = r7.mChildViews
            int r0 = r7.mCurrent
            java.lang.Object r8 = r8.get(r0)
            android.view.View r8 = (android.view.View) r8
            boolean r0 = r7.mResetLayout
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L_0x00fc
            if (r8 == 0) goto L_0x00bc
            android.graphics.Point r0 = r7.subScreenSizeOffset(r8)
            boolean r3 = HORIZONTAL_SCROLLING
            if (r3 == 0) goto L_0x003d
            int r3 = r8.getLeft()
            int r4 = r8.getMeasuredWidth()
            int r4 = r4 + r3
            int r3 = r0.x
            int r4 = r4 + r3
            int r4 = r4 + 10
            int r3 = r7.mXScroll
            int r4 = r4 + r3
            int r3 = r7.getWidth()
            int r3 = r3 / 2
            if (r4 >= r3) goto L_0x0076
            goto L_0x0056
        L_0x003d:
            int r3 = r8.getTop()
            int r4 = r8.getMeasuredHeight()
            int r4 = r4 + r3
            int r3 = r0.y
            int r4 = r4 + r3
            int r4 = r4 + 10
            int r3 = r7.mYScroll
            int r4 = r4 + r3
            int r3 = r7.getHeight()
            int r3 = r3 / 2
            if (r4 >= r3) goto L_0x0076
        L_0x0056:
            int r3 = r7.mCurrent
            int r3 = r3 + r2
            android.widget.Adapter r4 = r7.mAdapter
            int r4 = r4.getCount()
            if (r3 >= r4) goto L_0x0076
            r7.postUnsettle(r8)
            com.artifex.mupdfdemo.Stepper r3 = r7.mStepper
            r3.prod()
            int r3 = r7.mCurrent
            r7.onMoveOffChild(r3)
            int r3 = r7.mCurrent
            int r3 = r3 + r2
            r7.mCurrent = r3
            r7.onMoveToChild(r3)
        L_0x0076:
            boolean r3 = HORIZONTAL_SCROLLING
            if (r3 == 0) goto L_0x008f
            int r3 = r8.getLeft()
            int r0 = r0.x
            int r3 = r3 - r0
            int r3 = r3 + -10
            int r0 = r7.mXScroll
            int r3 = r3 + r0
            int r0 = r7.getWidth()
            int r0 = r0 / 2
            if (r3 < r0) goto L_0x00bc
            goto L_0x00a3
        L_0x008f:
            int r3 = r8.getTop()
            int r0 = r0.y
            int r3 = r3 - r0
            int r3 = r3 + -10
            int r0 = r7.mYScroll
            int r3 = r3 + r0
            int r0 = r7.getHeight()
            int r0 = r0 / 2
            if (r3 < r0) goto L_0x00bc
        L_0x00a3:
            int r0 = r7.mCurrent
            if (r0 <= 0) goto L_0x00bc
            r7.postUnsettle(r8)
            com.artifex.mupdfdemo.Stepper r8 = r7.mStepper
            r8.prod()
            int r8 = r7.mCurrent
            r7.onMoveOffChild(r8)
            int r8 = r7.mCurrent
            int r8 = r8 - r2
            r7.mCurrent = r8
            r7.onMoveToChild(r8)
        L_0x00bc:
            android.util.SparseArray<android.view.View> r8 = r7.mChildViews
            int r8 = r8.size()
            int[] r0 = new int[r8]
            r3 = r1
        L_0x00c5:
            if (r3 >= r8) goto L_0x00d2
            android.util.SparseArray<android.view.View> r4 = r7.mChildViews
            int r4 = r4.keyAt(r3)
            r0[r3] = r4
            int r3 = r3 + 1
            goto L_0x00c5
        L_0x00d2:
            r3 = r1
        L_0x00d3:
            if (r3 >= r8) goto L_0x0136
            r4 = r0[r3]
            int r5 = r7.mCurrent
            int r6 = r5 + -1
            if (r4 < r6) goto L_0x00e1
            int r5 = r5 + 1
            if (r4 <= r5) goto L_0x00f9
        L_0x00e1:
            android.util.SparseArray<android.view.View> r5 = r7.mChildViews
            java.lang.Object r5 = r5.get(r4)
            android.view.View r5 = (android.view.View) r5
            r7.onNotInUse(r5)
            java.util.LinkedList<android.view.View> r6 = r7.mViewCache
            r6.add(r5)
            r7.removeViewInLayout(r5)
            android.util.SparseArray<android.view.View> r5 = r7.mChildViews
            r5.remove(r4)
        L_0x00f9:
            int r3 = r3 + 1
            goto L_0x00d3
        L_0x00fc:
            r7.mResetLayout = r1
            r7.mYScroll = r1
            r7.mXScroll = r1
            android.util.SparseArray<android.view.View> r8 = r7.mChildViews
            int r8 = r8.size()
            r0 = r1
        L_0x0109:
            if (r0 >= r8) goto L_0x0121
            android.util.SparseArray<android.view.View> r3 = r7.mChildViews
            java.lang.Object r3 = r3.valueAt(r0)
            android.view.View r3 = (android.view.View) r3
            r7.onNotInUse(r3)
            java.util.LinkedList<android.view.View> r4 = r7.mViewCache
            r4.add(r3)
            r7.removeViewInLayout(r3)
            int r0 = r0 + 1
            goto L_0x0109
        L_0x0121:
            android.util.SparseArray<android.view.View> r8 = r7.mChildViews
            r8.clear()
            boolean r8 = r7.mReflowChanged
            if (r8 == 0) goto L_0x0131
            r7.mReflowChanged = r1
            java.util.LinkedList<android.view.View> r8 = r7.mViewCache
            r8.clear()
        L_0x0131:
            com.artifex.mupdfdemo.Stepper r8 = r7.mStepper
            r8.prod()
        L_0x0136:
            android.util.SparseArray<android.view.View> r8 = r7.mChildViews
            int r0 = r7.mCurrent
            java.lang.Object r8 = r8.get(r0)
            if (r8 != 0) goto L_0x0142
            r8 = r2
            goto L_0x0143
        L_0x0142:
            r8 = r1
        L_0x0143:
            int r0 = r7.mCurrent
            android.view.View r0 = r7.getOrCreateChild(r0)
            r3 = r0
            com.artifex.mupdfdemo.PageView r3 = (com.artifex.mupdfdemo.PageView) r3
            r7.currentPage = r3
            com.artifex.utils.DigitalizedEventCallback r4 = r7.eventCallback
            r3.setEventCallback(r4)
            com.artifex.mupdfdemo.PageView r3 = r7.currentPage
            android.graphics.Point r4 = new android.graphics.Point
            int r11 = r11 - r9
            int r12 = r12 - r10
            r4.<init>(r11, r12)
            r3.setParentSize(r4)
            android.graphics.Point r9 = r7.subScreenSizeOffset(r0)
            if (r8 == 0) goto L_0x016a
            int r8 = r9.x
            int r10 = r9.y
            goto L_0x0178
        L_0x016a:
            int r8 = r0.getLeft()
            int r10 = r7.mXScroll
            int r8 = r8 + r10
            int r10 = r0.getTop()
            int r11 = r7.mYScroll
            int r10 = r10 + r11
        L_0x0178:
            r7.mYScroll = r1
            r7.mXScroll = r1
            int r11 = r0.getMeasuredWidth()
            int r11 = r11 + r8
            int r12 = r0.getMeasuredHeight()
            int r12 = r12 + r10
            boolean r1 = r7.mUserInteracting
            if (r1 != 0) goto L_0x01a3
            android.widget.Scroller r1 = r7.mScroller
            boolean r1 = r1.isFinished()
            if (r1 == 0) goto L_0x01a3
            android.graphics.Rect r1 = r7.getScrollBounds(r8, r10, r11, r12)
            android.graphics.Point r1 = r7.getCorrection(r1)
            int r3 = r1.x
            int r11 = r11 + r3
            int r8 = r8 + r3
            int r1 = r1.y
        L_0x01a0:
            int r10 = r10 + r1
            int r12 = r12 + r1
            goto L_0x01d6
        L_0x01a3:
            boolean r1 = HORIZONTAL_SCROLLING
            if (r1 == 0) goto L_0x01bc
            int r1 = r0.getMeasuredHeight()
            int r3 = r7.getHeight()
            if (r1 > r3) goto L_0x01bc
            android.graphics.Rect r1 = r7.getScrollBounds(r8, r10, r11, r12)
            android.graphics.Point r1 = r7.getCorrection(r1)
            int r1 = r1.y
            goto L_0x01a0
        L_0x01bc:
            boolean r1 = HORIZONTAL_SCROLLING
            if (r1 != 0) goto L_0x01d6
            int r1 = r0.getMeasuredWidth()
            int r3 = r7.getWidth()
            if (r1 > r3) goto L_0x01d6
            android.graphics.Rect r1 = r7.getScrollBounds(r8, r10, r11, r12)
            android.graphics.Point r1 = r7.getCorrection(r1)
            int r1 = r1.x
            int r11 = r11 + r1
            int r8 = r8 + r1
        L_0x01d6:
            r0.layout(r8, r10, r11, r12)
            int r0 = r7.mCurrent
            if (r0 <= 0) goto L_0x0233
            int r0 = r0 - r2
            android.view.View r0 = r7.getOrCreateChild(r0)
            android.graphics.Point r1 = r7.subScreenSizeOffset(r0)
            boolean r3 = HORIZONTAL_SCROLLING
            if (r3 == 0) goto L_0x020f
            int r1 = r1.x
            int r1 = r1 + 20
            int r3 = r9.x
            int r1 = r1 + r3
            int r3 = r0.getMeasuredWidth()
            int r3 = r8 - r3
            int r3 = r3 - r1
            int r4 = r12 + r10
            int r5 = r0.getMeasuredHeight()
            int r5 = r4 - r5
            int r5 = r5 / 2
            int r1 = r8 - r1
            int r6 = r0.getMeasuredHeight()
            int r6 = r6 + r4
            int r6 = r6 / 2
            r0.layout(r3, r5, r1, r6)
            goto L_0x0233
        L_0x020f:
            int r1 = r1.y
            int r1 = r1 + 20
            int r3 = r9.y
            int r1 = r1 + r3
            int r3 = r8 + r11
            int r4 = r0.getMeasuredWidth()
            int r4 = r3 - r4
            int r4 = r4 / 2
            int r5 = r0.getMeasuredHeight()
            int r5 = r10 - r5
            int r5 = r5 - r1
            int r6 = r0.getMeasuredWidth()
            int r6 = r6 + r3
            int r6 = r6 / 2
            int r1 = r10 - r1
            r0.layout(r4, r5, r6, r1)
        L_0x0233:
            int r0 = r7.mCurrent
            int r0 = r0 + r2
            android.widget.Adapter r1 = r7.mAdapter
            int r1 = r1.getCount()
            if (r0 >= r1) goto L_0x0290
            int r0 = r7.mCurrent
            int r0 = r0 + r2
            android.view.View r0 = r7.getOrCreateChild(r0)
            android.graphics.Point r1 = r7.subScreenSizeOffset(r0)
            boolean r2 = HORIZONTAL_SCROLLING
            if (r2 == 0) goto L_0x0270
            int r8 = r9.x
            int r8 = r8 + 20
            int r9 = r1.x
            int r8 = r8 + r9
            int r9 = r11 + r8
            int r12 = r12 + r10
            int r10 = r0.getMeasuredHeight()
            int r10 = r12 - r10
            int r10 = r10 / 2
            int r1 = r0.getMeasuredWidth()
            int r1 = r1 + r11
            int r1 = r1 + r8
            int r8 = r0.getMeasuredHeight()
            int r8 = r8 + r12
            int r8 = r8 / 2
            r0.layout(r9, r10, r1, r8)
            goto L_0x0290
        L_0x0270:
            int r9 = r9.y
            int r9 = r9 + 20
            int r10 = r1.y
            int r9 = r9 + r10
            int r8 = r8 + r11
            int r10 = r0.getMeasuredWidth()
            int r10 = r8 - r10
            int r10 = r10 / 2
            int r12 = r12 + r9
            int r9 = r0.getMeasuredWidth()
            int r9 = r9 + r8
            int r9 = r9 / 2
            int r8 = r0.getMeasuredHeight()
            int r8 = r8 + r12
            r0.layout(r10, r12, r9, r8)
        L_0x0290:
            r7.invalidate()
        L_0x0293:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.mupdfdemo.ReaderView.onLayout(boolean, int, int, int, int):void");
    }

    public void onLongPress(MotionEvent motionEvent) {
        PageView pageView = this.currentPage;
        if (pageView != null) {
            pageView.onLongPress(motionEvent, this.mScale);
        }
    }

    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            measureView(getChildAt(i3));
        }
    }

    public void onMoveOffChild(int i) {
    }

    public void onMoveToChild(int i) {
    }

    public void onNotInUse(View view) {
        ((PageView) view).releaseResources();
    }

    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float f = this.mScale;
        float f2 = this.mReflow ? REFLOW_SCALE_FACTOR : 1.0f;
        float min = Math.min(Math.max(scaleGestureDetector.getScaleFactor() * f, 1.0f * f2), f2 * MAX_SCALE);
        this.mScale = min;
        if (this.mReflow) {
            View view = this.mChildViews.get(this.mCurrent);
            if (view != null) {
                onScaleChild(view, Float.valueOf(this.mScale));
            }
            return true;
        }
        float f3 = min / f;
        View view2 = this.mChildViews.get(this.mCurrent);
        if (view2 != null) {
            int focusX = ((int) scaleGestureDetector.getFocusX()) - (view2.getLeft() + this.mXScroll);
            int top = view2.getTop();
            int i = this.mYScroll;
            int focusY = ((int) scaleGestureDetector.getFocusY()) - (top + i);
            float f4 = (float) focusX;
            this.mXScroll = (int) ((f4 - (f4 * f3)) + ((float) this.mXScroll));
            float f5 = (float) focusY;
            this.mYScroll = (int) ((f5 - (f3 * f5)) + ((float) i));
            requestLayout();
        }
        return true;
    }

    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        this.mScaling = true;
        PageView pageView = this.currentPage;
        Boolean bool = Boolean.TRUE;
        pageView.isScaling = bool;
        pageView.scalingEndMillis = -1;
        if (pageView != null) {
            pageView.isScaling = bool;
        }
        this.mYScroll = 0;
        this.mXScroll = 0;
        return true;
    }

    public void onScaleChild(View view, Float f) {
    }

    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        PageView pageView = this.currentPage;
        Boolean bool = Boolean.FALSE;
        pageView.isScaling = bool;
        pageView.scalingEndMillis = System.currentTimeMillis();
        if (this.mReflow) {
            applyToChildren(new ViewMapper() {
                public void applyToView(View view) {
                    ReaderView readerView = ReaderView.this;
                    readerView.onScaleChild(view, Float.valueOf(readerView.mScale));
                }
            });
        }
        this.mScaling = false;
        PageView pageView2 = this.currentPage;
        if (pageView2 != null) {
            pageView2.isScaling = bool;
        }
    }

    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (!this.mScaling) {
            this.mXScroll = (int) (((float) this.mXScroll) - f);
            this.mYScroll = (int) (((float) this.mYScroll) - f2);
            requestLayout();
        }
        return true;
    }

    public void onSettle(View view) {
    }

    public void onShowPress(MotionEvent motionEvent) {
    }

    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        PageView pageView = this.currentPage;
        if (pageView != null) {
            pageView.onSingleTap(motionEvent, this.mScale);
        }
        return false;
    }

    public boolean onSingleTapUp(MotionEvent motionEvent) {
        Log.e(getClass().getSimpleName(), "onSingleTapUp: onShowPress: ");
        return false;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getActionMasked() == 0) {
            this.mLastTouchX = motionEvent.getX(actionIndex);
            this.mLastTouchY = motionEvent.getY(actionIndex);
        }
        boolean z = false;
        if (motionEvent.getActionMasked() == 1) {
            float x = motionEvent.getX(actionIndex);
            float y = motionEvent.getY(actionIndex);
            int abs = (int) Math.abs(this.mLastTouchX - x);
            int abs2 = (int) Math.abs(this.mLastTouchY - y);
            if (abs > 10 || abs2 > 10) {
                z = true;
            }
        }
        processTouchEvent(motionEvent, z);
        return true;
    }

    public void onUnsettle(View view) {
    }

    public void redrawAll() {
        redrawPage(this.currentPage);
        int i = this.mCurrent;
        if (i - 1 >= 0) {
            redrawPage((PageView) this.mChildViews.get(i - 1));
        }
        if (this.mCurrent + 1 < this.mChildViews.size()) {
            redrawPage((PageView) this.mChildViews.get(this.mCurrent + 1));
        }
    }

    public void refresh(boolean z) {
        this.mReflow = z;
        this.mReflowChanged = true;
        this.mResetLayout = true;
        this.mScale = 1.0f;
        this.mYScroll = 0;
        this.mXScroll = 0;
        requestLayout();
    }

    public void refreshView() {
        processTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis() + 200, SystemClock.uptimeMillis() + 210, 1, 1.0f, 1.0f, 0), true);
    }

    public boolean removeBitmapOnPosition(Point point) {
        PageView pageView = this.currentPage;
        if (pageView != null) {
            return pageView.removeBitmapOnPosition(point);
        }
        return false;
    }

    public void resetupChildren() {
        for (int i = 0; i < this.mChildViews.size(); i++) {
            onChildSetup(this.mChildViews.keyAt(i), this.mChildViews.valueAt(i));
        }
    }

    public void run() {
        View view;
        if (!this.mScroller.isFinished()) {
            this.mScroller.computeScrollOffset();
            int currX = this.mScroller.getCurrX();
            int currY = this.mScroller.getCurrY();
            this.mXScroll = (currX - this.mScrollerLastX) + this.mXScroll;
            this.mYScroll = (currY - this.mScrollerLastY) + this.mYScroll;
            this.mScrollerLastX = currX;
            this.mScrollerLastY = currY;
            requestLayout();
            this.mStepper.prod();
        } else if (!this.mUserInteracting && (view = this.mChildViews.get(this.mCurrent)) != null) {
            postSettle(view);
        }
    }

    public void setAdapter(Adapter adapter) {
        this.mAdapter = adapter;
        requestLayout();
    }

    public void setDisplayedViewIndex(int i) {
        if (i >= 0 && i < this.mAdapter.getCount()) {
            onMoveOffChild(this.mCurrent);
            this.mCurrent = i;
            onMoveToChild(i);
            this.mResetLayout = true;
            requestLayout();
        }
    }

    public void setEventCallback(DigitalizedEventCallback digitalizedEventCallback) {
        this.eventCallback = digitalizedEventCallback;
        PageView pageView = this.currentPage;
        if (pageView != null) {
            pageView.setEventCallback(digitalizedEventCallback);
        }
    }

    public void setPdfBitmapList(Collection<PdfBitmap> collection) {
        this.pdfBitmaps = collection;
        Adapter adapter = this.mAdapter;
        if (adapter instanceof MuPDFPageAdapter) {
            ((MuPDFPageAdapter) adapter).setPdfBitmapList(collection);
        }
    }

    public void setScrollingDirectionHorizontal(boolean z) {
        HORIZONTAL_SCROLLING = z;
    }

    public void setSelection(int i) {
        throw new UnsupportedOperationException(getContext().getString(R.string.not_supported));
    }

    public void smartMoveBackwards() {
        int i;
        int i2;
        int i3;
        View view = this.mChildViews.get(this.mCurrent);
        if (view != null) {
            int width = getWidth();
            int height = getHeight();
            int finalX = this.mScroller.getFinalX() - this.mScroller.getCurrX();
            int finalY = this.mScroller.getFinalY() - this.mScroller.getCurrY();
            int i4 = -(view.getLeft() + this.mXScroll + finalX);
            int i5 = -(view.getTop() + this.mYScroll + finalY);
            int measuredHeight = view.getMeasuredHeight();
            if (i5 > 0) {
                i = -smartAdvanceAmount(height, i5);
                i2 = 0;
            } else if (i4 < width) {
                View view2 = this.mChildViews.get(this.mCurrent - 1);
                if (view2 != null) {
                    int measuredWidth = view2.getMeasuredWidth();
                    int measuredHeight2 = view2.getMeasuredHeight();
                    int i6 = measuredHeight2 < height ? (measuredHeight2 - height) >> 1 : 0;
                    int i7 = -(view2.getLeft() + this.mXScroll);
                    int i8 = -(view2.getTop() + this.mYScroll);
                    if (measuredWidth < width) {
                        i3 = (measuredWidth - width) >> 1;
                    } else {
                        int i9 = i4 > 0 ? i4 % width : 0;
                        if (i9 + width > measuredWidth) {
                            i9 = measuredWidth - width;
                        }
                        while ((width * 2) + i9 < measuredWidth) {
                            i9 += width;
                        }
                        i3 = i9;
                    }
                    i2 = i3 - i7;
                    i = i6 - ((i8 - measuredHeight2) + height);
                } else {
                    return;
                }
            } else {
                i2 = -width;
                i = (measuredHeight - height) + i5;
            }
            this.mScrollerLastY = 0;
            this.mScrollerLastX = 0;
            this.mScroller.startScroll(0, 0, finalX - i2, finalY - i, 400);
            this.mStepper.prod();
        }
    }

    public void smartMoveForwards() {
        int i;
        int i2;
        View view = this.mChildViews.get(this.mCurrent);
        if (view != null) {
            int width = getWidth();
            int height = getHeight();
            int finalX = this.mScroller.getFinalX() - this.mScroller.getCurrX();
            int finalY = this.mScroller.getFinalY() - this.mScroller.getCurrY();
            int left = width - ((view.getLeft() + this.mXScroll) + finalX);
            int i3 = (-(view.getTop() + this.mYScroll + finalY)) + height;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            if (i3 < measuredHeight) {
                i = smartAdvanceAmount(height, measuredHeight - i3);
                width = 0;
            } else if (left + width > measuredWidth) {
                View view2 = this.mChildViews.get(this.mCurrent + 1);
                if (view2 != null) {
                    int i4 = -(view2.getTop() + this.mYScroll + finalY);
                    int i5 = -(view2.getLeft() + this.mXScroll + finalX);
                    int measuredWidth2 = view2.getMeasuredWidth();
                    int measuredHeight2 = view2.getMeasuredHeight();
                    int i6 = measuredHeight2 < height ? (measuredHeight2 - height) >> 1 : 0;
                    if (measuredWidth2 < width) {
                        i2 = (measuredWidth2 - width) >> 1;
                    } else {
                        int i7 = left % width;
                        i2 = i7 + width > measuredWidth2 ? measuredWidth2 - width : i7;
                    }
                    width = i2 - i5;
                    i = i6 - i4;
                } else {
                    return;
                }
            } else {
                i = height - i3;
            }
            this.mScrollerLastY = 0;
            this.mScrollerLastX = 0;
            this.mScroller.startScroll(0, 0, finalX - width, finalY - i, 400);
            this.mStepper.prod();
        }
    }

    public void updateCurrentPage() {
        PageView pageView = this.currentPage;
        if (pageView != null) {
            pageView.redrawEntireBitmaps();
            this.currentPage.updateHq(true);
        }
    }

    private Rect getScrollBounds(View view) {
        return getScrollBounds(view.getLeft() + this.mXScroll, view.getTop() + this.mYScroll, view.getMeasuredWidth() + view.getLeft() + this.mXScroll, view.getMeasuredHeight() + view.getTop() + this.mYScroll);
    }

    public ReaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (isInEditMode()) {
            this.mGestureDetector = null;
            this.mScaleGestureDetector = null;
            this.mScroller = null;
            this.mStepper = null;
            return;
        }
        this.mScaleGestureDetector = new ScaleGestureDetector(context, this);
        this.mGestureDetector = new GestureDetector(this);
        this.mScroller = new Scroller(context);
        this.mStepper = new Stepper(this, this);
    }

    public ReaderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mScaleGestureDetector = new ScaleGestureDetector(context, this);
        this.mGestureDetector = new GestureDetector(this);
        this.mScroller = new Scroller(context);
        this.mStepper = new Stepper(this, this);
    }
}
