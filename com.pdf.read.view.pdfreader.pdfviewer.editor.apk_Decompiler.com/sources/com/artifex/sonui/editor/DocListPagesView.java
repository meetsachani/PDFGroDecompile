package com.artifex.sonui.editor;

import android.animation.LayoutTransition;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.artifex.sonui.editor.PageMenu;

public class DocListPagesView extends DocView {
    int a;

    /* renamed from: b  reason: collision with root package name */
    boolean f3786b = false;
    float c;
    float d;
    float e;
    float f;
    private int g = 0;
    private DocView h;
    private ImageView i;
    private Bitmap j = null;
    private int k = -1;
    private MotionEvent l;
    private DocPageView m = null;
    private boolean n = false;
    private boolean o = false;
    private boolean p = false;

    public DocListPagesView(Context context) {
        super(context);
        b();
    }

    private Bitmap a(View view) {
        Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        view.layout(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        view.draw(canvas);
        return createBitmap;
    }

    private void b() {
        this.g = Utilities.convertDpToPixel(8.0f);
    }

    public boolean allowTouchWithoutChildren() {
        return true;
    }

    public boolean allowXScroll() {
        return false;
    }

    public boolean centerPagesHorizontally() {
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0037, code lost:
        if ((r1 - r5) < r4) goto L_0x0039;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003c, code lost:
        r4 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0029, code lost:
        if ((r1 - r5) < r4) goto L_0x0039;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.graphics.Point constrainScrollBy(int r4, int r5) {
        /*
            r3 = this;
            android.graphics.Rect r4 = new android.graphics.Rect
            r4.<init>()
            r3.getGlobalVisibleRect(r4)
            int r4 = r4.height()
            android.graphics.Rect r0 = r3.mAllPagesRect
            int r0 = r0.height()
            int r1 = r3.getScrollY()
            if (r0 > r4) goto L_0x001a
            int r4 = -r1
            goto L_0x003d
        L_0x001a:
            int r2 = r1 + r5
            if (r2 >= 0) goto L_0x001f
            int r5 = -r1
        L_0x001f:
            boolean r2 = r3.isMovingPage()
            if (r2 != 0) goto L_0x002c
            int r1 = -r1
            int r1 = r1 + r0
            int r0 = r1 - r5
            if (r0 >= r4) goto L_0x003c
            goto L_0x0039
        L_0x002c:
            android.widget.ImageView r2 = r3.i
            int r2 = r2.getHeight()
            int r1 = -r1
            int r1 = r1 + r0
            int r4 = r4 - r2
            int r0 = r1 - r5
            if (r0 >= r4) goto L_0x003c
        L_0x0039:
            int r4 = r4 - r1
            int r4 = -r4
            goto L_0x003d
        L_0x003c:
            r4 = r5
        L_0x003d:
            android.graphics.Point r5 = new android.graphics.Point
            r0 = 0
            r5.<init>(r0, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.DocListPagesView.constrainScrollBy(int, int):android.graphics.Point");
    }

    public void doDoubleTap(float f2, float f3) {
    }

    public void doPageMenu(final int i2) {
        DocPageView docPageView = (DocPageView) getOrCreateChild(i2);
        Context context = getContext();
        boolean z = true;
        if (getPageCount() <= 1) {
            z = false;
        }
        new PageMenu(context, docPageView, z, new PageMenu.ActionListener() {
            public void onDelete() {
                DocListPagesView.this.getDoc().deletePage(i2);
                DocListPagesView.this.onPageMoved(i2);
            }

            public void onDuplicate() {
                DocListPagesView.this.getDoc().duplicatePage(i2);
                DocListPagesView.this.onPageMoved(i2);
            }
        }).show();
    }

    public void doSingleTap(float f2, float f3) {
        Point eventToScreen = eventToScreen(f2, f3);
        DocPageView findPageViewContainingPoint = findPageViewContainingPoint(eventToScreen.x, eventToScreen.y, false);
        if (findPageViewContainingPoint != null) {
            DocView docView = this.h;
            docView.addHistory(docView.getScrollX(), this.h.getScrollY(), this.h.getScale(), true);
            int pageNumber = findPageViewContainingPoint.getPageNumber();
            Point scrollToPageAmounts = this.h.scrollToPageAmounts(pageNumber);
            DocView docView2 = this.h;
            docView2.addHistory(docView2.getScrollX(), this.h.getScrollY() - scrollToPageAmounts.y, this.h.getScale(), false);
            setCurrentPage(pageNumber);
            this.h.scrollToPage(pageNumber, false);
        }
    }

    public void finishDrop() {
        this.i.setVisibility(8);
        super.finishDrop();
    }

    public void fitToColumns() {
        this.mLastLayoutColumns = 1;
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        int i2 = 0;
        for (int i3 = 0; i3 < getPageCount(); i3++) {
            i2 = Math.max(i2, ((DocPageView) getOrCreateChild(i3)).getUnscaledWidth());
        }
        int i4 = this.mLastLayoutColumns;
        this.mScale = ((float) rect.width()) / ((float) (((i4 - 1) * 20) + (i2 * i4)));
        scaleChildren();
        requestLayout();
    }

    public int getCurrentPage() {
        for (int i2 = 0; i2 < getPageCount(); i2++) {
            if (((DocPageView) getOrCreateChild(i2)).isCurrent()) {
                return i2;
            }
        }
        return -1;
    }

    public int getMovingPageNumber() {
        return this.k;
    }

    public boolean isMovingPage() {
        return this.f3786b;
    }

    public void onConfigurationChange() {
    }

    public void onEndFling() {
    }

    public void onHidePages() {
    }

    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
    }

    public void onLongPress(MotionEvent motionEvent) {
        if (this.p) {
            this.o = false;
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(200);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
            Point eventToScreen = eventToScreen(motionEvent.getX(), motionEvent.getY());
            DocPageView findPageViewContainingPoint = findPageViewContainingPoint(eventToScreen.x, eventToScreen.y, false);
            this.m = findPageViewContainingPoint;
            if (findPageViewContainingPoint != null) {
                setCurrentPage(-1);
                this.m.setCurrent(true);
                this.mPressing = true;
                this.f3786b = true;
                this.k = this.m.getPageNumber();
                this.c = motionEvent.getX();
                this.d = motionEvent.getY();
                this.e = this.m.getX() - ((float) getScrollX());
                this.f = this.m.getY() - ((float) getScrollY());
                startMovingPage(this.k);
                this.l = motionEvent;
            }
        }
    }

    public void onLongPressMoving(MotionEvent motionEvent) {
        if (this.p && this.i != null) {
            float x = motionEvent.getX() - this.c;
            float y = motionEvent.getY() - this.d;
            float dimension = (float) ((int) getContext().getResources().getDimension(R.dimen.sodk_editor_drag_slop));
            if (Math.abs(x) > dimension || Math.abs(y) > dimension) {
                this.o = true;
            }
            this.n = true;
            float f2 = this.e;
            float f3 = this.f;
            int convertDpToPixel = Utilities.convertDpToPixel(10.0f);
            float f4 = (float) convertDpToPixel;
            float f5 = (f3 + y) - f4;
            final int i2 = 0;
            if (this.i.getVisibility() == 8) {
                Bitmap a2 = a((View) this.m);
                this.j = a2;
                this.i.setImageBitmap(a2);
                this.i.setVisibility(0);
            }
            this.i.setX(f2 + x + f4);
            this.i.setY(f5);
            this.i.invalidate();
            if (a(motionEvent)) {
                View view = (View) getParent();
                float y2 = (motionEvent.getY() - ((float) view.getTop())) / ((float) view.getHeight());
                if (y2 <= 0.15f && getScrollY() > 0) {
                    i2 = -this.g;
                } else if (y2 >= 0.85f) {
                    i2 = this.g;
                }
                if (i2 != 0) {
                    Handler handler = new Handler();
                    super.forceLayout();
                    handler.postDelayed(new Runnable() {
                        public void run() {
                            DocListPagesView.this.scrollBy(0, i2);
                        }
                    }, 5);
                } else {
                    onMovePage(this.k, (this.i.getHeight() / 2) + (((int) f5) - convertDpToPixel));
                }
            }
            this.l = motionEvent;
        }
    }

    public void onLongPressRelease() {
        if (this.p) {
            setLayoutTransition((LayoutTransition) null);
            ImageView imageView = this.i;
            if (imageView != null) {
                imageView.setVisibility(8);
                this.i.setImageBitmap((Bitmap) null);
                Bitmap bitmap = this.j;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.j = null;
                }
            }
            if (a(this.l)) {
                dropMovingPage(this.o);
            } else {
                finishDrop();
            }
            this.n = false;
            this.mPressing = false;
            this.f3786b = false;
            this.k = -1;
            this.m = null;
        }
    }

    public void onOrientationChange() {
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        int width = rect.width();
        rect.height();
        int width2 = this.mAllPagesRect.width();
        getScrollY();
        if (width2 > 0) {
            this.mScale *= ((float) width) / ((float) width2);
            scaleChildren();
            requestLayout();
            final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                public void onGlobalLayout() {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                    final int currentPage = DocListPagesView.this.getCurrentPage();
                    if (currentPage >= 0) {
                        new Handler().postDelayed(new Runnable() {
                            public void run() {
                                DocListPagesView.this.scrollToPage(currentPage, false);
                            }
                        }, 100);
                    }
                    DocListPagesView.this.mForceColumnCount = -1;
                }
            });
        }
    }

    public void onPageMoved(int i2) {
        setCurrentPage(i2);
        this.h.scrollToPage(i2, false);
    }

    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        return true;
    }

    public void onSelectionChanged() {
        forceLayout();
    }

    public void onShowKeyboard(boolean z) {
        if (isShown() && !z) {
            forceLayout();
        }
    }

    public void onShowPages() {
    }

    public void setBorderColor(int i2) {
        this.a = i2;
    }

    public void setCanManipulatePages(boolean z) {
        this.p = z;
    }

    public void setCurrentPage(int i2) {
        int i3 = 0;
        while (i3 < getPageCount()) {
            DocPageView docPageView = (DocPageView) getOrCreateChild(i3);
            if (i2 == -1) {
                docPageView.setCurrent(false);
            } else {
                docPageView.setCurrent(i3 == i2);
            }
            docPageView.setSelectedBorderColor(getBorderColor());
            i3++;
        }
    }

    public void setMainView(DocView docView) {
        this.h = docView;
    }

    public void setMostVisiblePage() {
    }

    public void setup(RelativeLayout relativeLayout) {
        if (this.i == null) {
            ImageView imageView = new ImageView(getContext());
            this.i = imageView;
            relativeLayout.addView(imageView);
            this.i.setVisibility(8);
        }
    }

    public void showHandles() {
    }

    public DocListPagesView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }

    private boolean a(MotionEvent motionEvent) {
        Rect rect = new Rect();
        getHitRect(rect);
        return rect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
    }

    public DocListPagesView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        b();
    }
}
