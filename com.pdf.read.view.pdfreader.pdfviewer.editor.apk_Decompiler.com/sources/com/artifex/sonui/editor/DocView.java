package com.artifex.sonui.editor;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Scroller;
import com.artifex.solib.ConfigOptions;
import com.artifex.solib.SOBitmap;
import com.artifex.solib.SODoc;
import com.artifex.solib.SOSelectionLimits;
import com.artifex.solib.o;
import com.artifex.sonui.editor.DocPageView;
import com.artifex.sonui.editor.History;
import com.artifex.sonui.editor.NoteEditor;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class DocView extends AdapterView<Adapter> implements GestureDetector.OnGestureListener, ScaleGestureDetector.OnScaleGestureListener, DragHandleListener, Runnable {
    protected static final int UNSCALED_GAP = 20;
    private static int an = 10;
    /* access modifiers changed from: private */
    public static int ao = 250;
    private static float ap = 2.5f;
    private static float aq = 20.0f;
    private DragHandle A = null;
    private DragHandle B = null;
    private DragHandle C = null;
    private DragHandle D = null;
    private DragHandle E = null;
    private DragHandle F = null;
    private DragHandle G = null;
    private ImageView H;
    private Rect I = new Rect();
    private Rect J = new Rect();
    private SOBitmap K = null;
    private Point L;
    private Point M;
    private float N;
    private Point O = new Point();
    private RectF P;
    private float Q = 0.0f;
    private float R = 0.0f;
    private PointF S;
    private DocPageView T;
    /* access modifiers changed from: private */
    public int U = -1;
    private final Rect V = new Rect();
    /* access modifiers changed from: private */
    public NoteEditor W = null;
    private PageAdapter a;
    private Point aA;
    private DocPageView aB;
    /* access modifiers changed from: private */
    public boolean aC = false;
    private a aD = null;
    private boolean aE = true;
    private int aF = 0;
    private int aG = -1;
    private SOSelectionLimits aH = null;
    private boolean aI = false;
    private boolean aJ = false;
    private boolean aK = false;
    private boolean aL = false;
    private boolean aM = false;
    private int aN = -1;
    private boolean aa = false;
    private float ab = 0.0f;
    private int ac = 0;
    private int ad = 0;
    private boolean ae = false;
    /* access modifiers changed from: private */
    public boolean af = false;
    /* access modifiers changed from: private */
    public boolean ag = false;
    /* access modifiers changed from: private */
    public float ah;
    /* access modifiers changed from: private */
    public int ai;
    /* access modifiers changed from: private */
    public int aj;
    /* access modifiers changed from: private */
    public int ak;
    /* access modifiers changed from: private */
    public int al;
    private DocPageView am;
    private boolean ar = true;
    private int as = 0;
    private int at = -1;
    private int au = -1;
    private int av = -1;
    private History aw;
    private boolean ax = false;
    private boolean ay = false;
    private boolean az = false;

    /* renamed from: b  reason: collision with root package name */
    private boolean f3801b = false;
    private final SparseArray<View> c = new SparseArray<>(3);
    /* access modifiers changed from: private */
    public int d;
    /* access modifiers changed from: private */
    public int e;
    /* access modifiers changed from: private */
    public boolean f = false;
    private GestureDetector g;
    private ScaleGestureDetector h;
    private SOBitmap[] i;
    private int j = 0;
    /* access modifiers changed from: private */
    public boolean k = false;
    /* access modifiers changed from: private */
    public int l = 0;
    protected int lastMostVisibleChild = -1;
    private final Rect m = new Rect();
    protected final Rect mAllPagesRect = new Rect();
    protected ConfigOptions mConfigOptions = null;
    protected int mForceColumnCount = -1;
    protected DocViewHost mHostActivity = null;
    protected int mLastLayoutColumns = 1;
    public float mLastReflowWidth = 0.0f;
    protected boolean mPressing = false;
    protected float mScale = 1.0f;
    protected boolean mScaling;
    protected DocPageView mSelectionStartPage;
    private final Rect n = new Rect();
    private final Point o = new Point();
    private final Rect p = new Rect();
    private Scroller q;
    private int r;
    private int s;
    private Smoother t;
    private long u = 0;
    private float v;
    private float w;
    /* access modifiers changed from: private */
    public int x = 0;
    private SODoc y;
    private DragHandle z = null;

    public class Smoother {
        ArrayList<Integer> a = new ArrayList<>();
        private int c;

        public Smoother(int i) {
            this.c = i;
        }

        public void addValue(int i) {
            if (this.a.size() == this.c) {
                this.a.remove(0);
            }
            this.a.add(new Integer(i));
        }

        public void clear() {
            this.a.clear();
        }

        public int getAverage() {
            if (this.a.size() == 0) {
                return 0;
            }
            int i = 0;
            for (int i2 = 0; i2 < this.a.size(); i2++) {
                i += this.a.get(i2).intValue();
            }
            return i / this.a.size();
        }
    }

    public interface a {
        void a(boolean z);
    }

    public DocView(Context context) {
        super(context);
        initialize(context);
    }

    private View getCached() {
        return null;
    }

    public static /* synthetic */ int k(DocView docView) {
        int i2 = docView.l;
        docView.l = i2 - 1;
        return i2;
    }

    public void addComment() {
        this.aJ = true;
        getDoc().addHighlightAnnotation();
    }

    public void addHistory(int i2, int i3, float f2, boolean z2) {
        if (!z2 || shouldAddHistory(i2, i3, f2)) {
            getHistory().add(i2, i3, f2);
        }
        this.mHostActivity.selectionupdated();
    }

    public Point adjustDragHandle(DragHandle dragHandle, Point point) {
        return new Point(point);
    }

    public boolean allowTouchWithoutChildren() {
        return false;
    }

    public boolean allowXScroll() {
        return !this.aM;
    }

    public boolean canEditText() {
        ConfigOptions configOptions = this.mConfigOptions;
        if (configOptions != null) {
            return configOptions.c();
        }
        return true;
    }

    public boolean canSelectionSpanPages() {
        return true;
    }

    public boolean centerPagesHorizontally() {
        return false;
    }

    public boolean clearAreaSelection() {
        SOSelectionLimits selectionLimits = getSelectionLimits();
        if (selectionLimits == null || selectionLimits.getIsCaret() || (!selectionLimits.getHasSelectionStart() && !selectionLimits.getHasSelectionEnd())) {
            return false;
        }
        this.y.clearSelection();
        return true;
    }

    public void clearChildViews() {
        this.c.clear();
    }

    public Point constrainScrollBy(int i2, int i3) {
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        int height = rect.height();
        int width = rect.width();
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        if (this.mAllPagesRect.width() <= width) {
            if ((this.mAllPagesRect.width() - scrollX) - i2 > width) {
                i2 = 0;
            }
            if (scrollX + i2 > 0) {
                i2 = -scrollX;
            }
        } else {
            if (this.mAllPagesRect.width() < scrollX + width + i2) {
                i2 = 0;
            }
            if (scrollX + i2 < 0) {
                i2 = -scrollX;
            }
            int width2 = (this.mAllPagesRect.width() - scrollX) + i2;
            if (width2 < width) {
                i2 = width2 - width;
            }
        }
        if (this.mAllPagesRect.height() <= height) {
            if ((this.mAllPagesRect.height() - scrollY) - i3 > height) {
                i3 = 0;
            }
            if (scrollY + i3 > 0) {
                i3 = -scrollY;
            }
        } else {
            if (scrollY + i3 < 0) {
                i3 = -scrollY;
            }
            int i4 = -scrollY;
            if ((this.mAllPagesRect.height() + i4) - i3 < height) {
                i3 = -(height - (this.mAllPagesRect.height() + i4));
            }
        }
        return new Point(i2, i3);
    }

    public void doDoubleTap(float f2, float f3) {
        if (canEditText() && !((NUIDocView) this.mHostActivity).isFullScreen()) {
            doDoubleTap2(f2, f3);
        }
    }

    public void doDoubleTap2(float f2, float f3) {
        if (!(this.mHostActivity instanceof NUIDocViewOther)) {
            Point eventToScreen = eventToScreen(f2, f3);
            DocPageView findPageViewContainingPoint = findPageViewContainingPoint(eventToScreen.x, eventToScreen.y, false);
            if (findPageViewContainingPoint != null && findPageViewContainingPoint.canDoubleTap(eventToScreen.x, eventToScreen.y)) {
                findPageViewContainingPoint.onDoubleTap(eventToScreen.x, eventToScreen.y);
                focusInputView();
                resetInputView();
                showKeyboardAfterDoubleTap(eventToScreen);
            }
        }
    }

    public void doPageMenu(int i2) {
    }

    public void doSingleTap(float f2, float f3) {
        if (((NUIDocView) this.mHostActivity).isFullScreen() && !handleFullscreenTap(f2, f3)) {
            ((NUIDocView) this.mHostActivity).showUI(true);
        } else if (!(this.mHostActivity instanceof NUIDocViewOther)) {
            getDoc().o();
            NoteEditor noteEditor = this.W;
            if (noteEditor != null && noteEditor.isVisible()) {
                Utilities.hideKeyboard(getContext());
                this.W.hide();
            } else if (!shouldPreclearSelection() || !clearAreaSelection()) {
                final Point eventToScreen = eventToScreen(f2, f3);
                final DocPageView findPageViewContainingPoint = findPageViewContainingPoint(eventToScreen.x, eventToScreen.y, false);
                if (findPageViewContainingPoint != null && !onSingleTap((float) eventToScreen.x, (float) eventToScreen.y, findPageViewContainingPoint)) {
                    if (canEditText() && tapToFocus()) {
                        focusInputView();
                    }
                    if (!findPageViewContainingPoint.onSingleTap(eventToScreen.x, eventToScreen.y, canEditText(), new DocPageView.ExternalLinkListener() {
                        public void handleExternalLink(int i, Rect rect) {
                            DocView docView = DocView.this;
                            docView.addHistory(docView.getScrollX(), DocView.this.getScrollY(), DocView.this.mScale, true);
                            int scrollBoxToTopAmount = DocView.this.scrollBoxToTopAmount(i, new RectF((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom));
                            DocView docView2 = DocView.this;
                            docView2.addHistory(docView2.getScrollX(), DocView.this.getScrollY() - scrollBoxToTopAmount, DocView.this.mScale, false);
                            DocView.this.scrollBoxToTop(i, new RectF((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom));
                        }
                    })) {
                        new Handler().postDelayed(new Runnable() {
                            public void run() {
                                if (!DocView.this.finished()) {
                                    if (DocView.this.x != 1 || !DocView.this.canEditText()) {
                                        if (Utilities.isLandscapePhone(DocView.this.getContext())) {
                                            Utilities.hideKeyboard(DocView.this.getContext());
                                        }
                                    } else if (findPageViewContainingPoint.selectionLimits().getIsActive()) {
                                        DocView.this.resetInputView();
                                        DocView docView = DocView.this;
                                        boolean unused = docView.aC = docView.mHostActivity.showKeyboard();
                                    } else {
                                        DocView.this.showKeyboardAndScroll(eventToScreen);
                                    }
                                    int unused2 = DocView.this.x = 0;
                                }
                            }
                        }, 500);
                    }
                }
            } else {
                Utilities.hideKeyboard(getContext());
            }
        }
    }

    public void dropMovingPage(boolean z2) {
        final int movingPageNumber = getMovingPageNumber();
        if (isValidPage(movingPageNumber)) {
            if (a(movingPageNumber) == movingPageNumber) {
                z2 = false;
            }
            if (!z2) {
                if (canEditText()) {
                    final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                    viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                        public void onGlobalLayout() {
                            viewTreeObserver.removeOnGlobalLayoutListener(this);
                            DocView.this.doPageMenu(movingPageNumber);
                            DocView.this.mHostActivity.setCurrentPage(movingPageNumber);
                        }
                    });
                }
                finishDrop();
                return;
            }
            movePage(movingPageNumber, a(movingPageNumber));
            finishDrop();
        }
    }

    public Point eventToScreen(float f2, float f3) {
        int round = Math.round(f2);
        int round2 = Math.round(f3);
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        return new Point(round + rect.left, round2 + rect.top);
    }

    public DocPageView findPageContainingSelection() {
        SOSelectionLimits selectionLimits;
        for (int i2 = 0; i2 < getPageCount(); i2++) {
            DocPageView docPageView = (DocPageView) getOrCreateChild(i2);
            if (docPageView != null && (selectionLimits = docPageView.selectionLimits()) != null && selectionLimits.getIsActive() && selectionLimits.getHasSelectionStart()) {
                return docPageView;
            }
        }
        return null;
    }

    public DocPageView findPageViewContainingPoint(int i2, int i3, boolean z2) {
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            Rect rect = new Rect();
            childAt.getGlobalVisibleRect(rect);
            if (z2) {
                float f2 = this.mScale;
                rect.left = (int) (((float) rect.left) - ((f2 * 20.0f) / 2.0f));
                rect.right = (int) (((f2 * 20.0f) / 2.0f) + ((float) rect.right));
                rect.top = (int) (((float) rect.top) - ((f2 * 20.0f) / 2.0f));
                rect.bottom = (int) (((f2 * 20.0f) / 2.0f) + ((float) rect.bottom));
            }
            if (rect.contains(i2, i3)) {
                return (DocPageView) childAt;
            }
        }
        return null;
    }

    public void finish() {
        this.f3801b = true;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            ((DocPageView) getChildAt(i2)).finish();
        }
        clearChildViews();
        this.y = null;
    }

    public void finishDrop() {
        this.av = -1;
        this.aa = true;
        requestLayout();
    }

    public boolean finished() {
        return this.f3801b;
    }

    public void focusInputView() {
        if (b() != null) {
            b().setFocus();
        }
    }

    public void forceLayout() {
        if (!finished()) {
            this.aa = true;
            requestLayout();
        }
    }

    public Adapter getAdapter() {
        return this.a;
    }

    public float getAngle(int i2, int i3, int i4, int i5) {
        float degrees = ((float) Math.toDegrees(Math.atan2((double) (i5 - i3), (double) (i4 - i2)))) - 90.0f;
        return degrees < 0.0f ? degrees + 360.0f : degrees;
    }

    public int getBorderColor() {
        return this.mHostActivity.getBorderColor();
    }

    public SODoc getDoc() {
        return this.y;
    }

    public History getHistory() {
        return this.aw;
    }

    public int getMostVisiblePage() {
        return this.U;
    }

    public int getMovingPageNumber() {
        return -1;
    }

    public View getOrCreateChild(int i2) {
        View view = this.c.get(i2);
        if (view != null) {
            return view;
        }
        View viewFromAdapter = getViewFromAdapter(i2);
        this.c.append(i2, viewFromAdapter);
        a(viewFromAdapter, Float.valueOf(this.mScale));
        return viewFromAdapter;
    }

    public int getPageCount() {
        if (getAdapter() == null) {
            return 0;
        }
        return getAdapter().getCount();
    }

    public boolean getReflowMode() {
        return this.aM;
    }

    public int getReflowWidth() {
        return ((DocPageView) getOrCreateChild(0)).getReflowWidth();
    }

    public float getScale() {
        return this.mScale;
    }

    public View getSelectedView() {
        return null;
    }

    public SOSelectionLimits getSelectionLimits() {
        return this.aH;
    }

    public int getStartPage() {
        return this.aF;
    }

    public View getViewFromAdapter(int i2) {
        return getAdapter().getView(i2, getCached(), this);
    }

    public void goToFirstPage() {
        this.aG = 0;
        forceLayout();
    }

    public void goToLastPage() {
        this.aG = getPageCount() - 1;
        forceLayout();
    }

    public boolean handleFullscreenTap(float f2, float f3) {
        return false;
    }

    public void handleStartPage() {
        final int startPage = getStartPage();
        if (startPage > 0) {
            setStartPage(0);
            new Handler().post(new Runnable() {
                public void run() {
                    DocView.this.scrollBy(0, ((DocPageView) DocView.this.getOrCreateChild(startPage - 1)).getChildRect().top);
                    DocView.this.requestLayout();
                }
            });
        }
    }

    public void initialize(Context context) {
        setBackgroundColor(getContext().getColor(R.color.sodk_editor_doc_background));
        this.g = new GestureDetector(context, this);
        this.h = new ScaleGestureDetector(context, this);
        this.q = new Scroller(context);
        this.t = new Smoother(3);
        this.aw = new History();
        setScrollContainer(false);
    }

    public boolean isAtRest() {
        return !this.f && !this.mScaling && this.q.isFinished();
    }

    public boolean isDocModified() {
        SODoc sODoc = this.y;
        if (sODoc != null) {
            return sODoc.getHasBeenModified();
        }
        return false;
    }

    public boolean isMovingPage() {
        return false;
    }

    public boolean isValidPage(int i2) {
        return i2 >= 0 && i2 < getPageCount();
    }

    public void layoutNow() {
        this.aa = true;
        requestLayout();
    }

    public float maxScale() {
        return 5.0f;
    }

    public float minScale() {
        return 0.15f;
    }

    public void movePage(int i2, int i3) {
        if (isValidPage(i2) && isValidPage(i3)) {
            getDoc().movePage(i2, i3);
            onPageMoved(i3);
        }
    }

    public void onConfigurationChange() {
        this.mForceColumnCount = this.mLastLayoutColumns;
        ((NUIDocView) this.mHostActivity).triggerOrientationChange();
    }

    public boolean onDown(MotionEvent motionEvent) {
        if (!this.q.isFinished()) {
            this.ay = true;
            this.q.forceFinished(true);
        }
        return true;
    }

    public void onDrag(DragHandle dragHandle) {
        int pageNumber;
        Point a2 = a(dragHandle.getPosition());
        DocPageView findPageViewContainingPoint = findPageViewContainingPoint(a2.x, a2.y, false);
        if (findPageViewContainingPoint != null) {
            if (dragHandle.isSelectionKind()) {
                if (canSelectionSpanPages() || ((pageNumber = findPageViewContainingPoint.getPageNumber()) == this.mSelectionStartPage.getPageNumber() && pageNumber == this.T.getPageNumber())) {
                    Point adjustDragHandle = adjustDragHandle(dragHandle, a2);
                    if (dragHandle.getKind() == 1) {
                        adjustDragHandle.x = dragHandle.getWidth() + adjustDragHandle.x;
                        adjustDragHandle.y = dragHandle.getHeight() + adjustDragHandle.y;
                        findPageViewContainingPoint.setSelectionStart(adjustDragHandle);
                    } else if (dragHandle.getKind() == 2) {
                        findPageViewContainingPoint.setSelectionEnd(adjustDragHandle);
                    }
                }
            } else if (dragHandle.isResizeKind()) {
                b(dragHandle);
            } else if (dragHandle.isDragKind()) {
                a(dragHandle);
            } else if (dragHandle.isRotateKind()) {
                c(dragHandle);
            }
        }
    }

    public void onEndDrag(DragHandle dragHandle) {
        if (dragHandle.isResizeKind() && this.P != null) {
            Rect rect = this.I;
            int i2 = rect.left;
            Rect rect2 = this.J;
            int i3 = rect2.left;
            int i4 = rect.top;
            int i5 = rect2.top;
            int i6 = rect.right;
            int i7 = rect2.right;
            int i8 = rect.bottom;
            int i9 = rect2.bottom;
            Point viewToPage = this.mSelectionStartPage.viewToPage(i2 - i3, i4 - i5);
            Point viewToPage2 = this.mSelectionStartPage.viewToPage(i6 - i7, i8 - i9);
            RectF rectF = this.P;
            rectF.left += (float) viewToPage.x;
            rectF.top += (float) viewToPage.y;
            rectF.right += (float) viewToPage2.x;
            rectF.bottom += (float) viewToPage2.y;
        } else if (!dragHandle.isDragKind() || this.P == null || !this.aK) {
            if (dragHandle.isRotateKind()) {
                getDoc().setSelectionRotation(this.Q + this.R);
            } else if (dragHandle.isSelectionKind()) {
                f();
            }
            this.P = null;
            this.aK = false;
        } else {
            Rect rect3 = this.I;
            int i10 = rect3.left;
            Rect rect4 = this.J;
            Point viewToPage3 = this.mSelectionStartPage.viewToPage(i10 - rect4.left, rect3.top - rect4.top);
            this.P.offset((float) viewToPage3.x, (float) viewToPage3.y);
        }
        this.mSelectionStartPage.getPage().a(this.P);
        this.P = null;
        this.aK = false;
    }

    public void onEndFling() {
        int i2;
        if (!finished() && (i2 = this.U) >= 0) {
            this.mHostActivity.setCurrentPage(i2);
        }
    }

    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        if (this.mScaling || !this.q.isFinished()) {
            return true;
        }
        this.az = true;
        int i2 = (int) f3;
        int i3 = !allowXScroll() ? 0 : (int) f2;
        this.t.clear();
        this.q.forceFinished(true);
        this.s = 0;
        this.r = 0;
        this.q.fling(0, 0, i3, i2, -2147483647, Integer.MAX_VALUE, -2147483647, Integer.MAX_VALUE);
        post(this);
        return true;
    }

    public void onFoundText(int i2, RectF rectF) {
        scrollBoxIntoView(i2, rectF, true);
    }

    public void onFullscreen(boolean z2) {
        if (z2) {
            getDoc().clearSelection();
        }
        for (int i2 = 0; i2 < getPageCount(); i2++) {
            ((DocPageView) getOrCreateChild(i2)).onFullscreen(z2);
        }
    }

    public void onHidePages() {
        int integer = getContext().getResources().getInteger(R.integer.sodk_editor_page_width_percentage);
        a(((float) (getContext().getResources().getInteger(R.integer.sodk_editor_pagelist_width_percentage) + integer)) / ((float) integer));
        this.ax = false;
    }

    public void onHistoryItem(History.HistoryItem historyItem) {
        this.d = 0;
        this.e = 0;
        setScrollX(historyItem.getScrollX());
        setScrollY(historyItem.getScrollY());
        this.mScale = historyItem.getScale();
        forceLayout();
        new Handler().post(new Runnable() {
            public void run() {
                if (DocView.this.U >= 0) {
                    DocView docView = DocView.this;
                    docView.mHostActivity.setCurrentPage(docView.U);
                }
            }
        });
    }

    public void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        boolean z3;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int height;
        boolean z4;
        int i13;
        if (!finished() && isShown()) {
            int pageCount = getPageCount();
            if (this.aM) {
                pageCount = this.y.r();
            }
            if (getPageCount() != 0) {
                scrollBy(-this.d, -this.e);
                this.e = 0;
                this.d = 0;
                if (shouldLayout()) {
                    this.o.set(getScrollX(), getScrollY());
                    getGlobalVisibleRect(this.n);
                    Rect rect = this.n;
                    Point point = this.o;
                    rect.offsetTo(point.x, point.y);
                    this.as = 0;
                    for (int i14 = 0; i14 < getPageCount(); i14++) {
                        this.as = Math.max(this.as, ((DocPageView) getOrCreateChild(i14)).getUnscaledWidth());
                    }
                    float f2 = this.mScale;
                    int i15 = (int) (((float) this.as) * f2);
                    if (this.mPressing) {
                        i6 = this.mLastLayoutColumns;
                    } else {
                        int i16 = this.mForceColumnCount;
                        if (i16 != -1) {
                            i6 = i16;
                        } else {
                            int i17 = (int) (f2 * 20.0f);
                            double width = (double) (this.n.width() + i17);
                            double d2 = (double) (i15 + i17);
                            Double.isNaN(width);
                            Double.isNaN(d2);
                            Double.isNaN(width);
                            Double.isNaN(d2);
                            Double.isNaN(width);
                            Double.isNaN(d2);
                            i6 = (int) (width / d2);
                            if (this.aM) {
                                i6 = 1;
                            }
                        }
                    }
                    if (i6 > pageCount) {
                        i6 = pageCount;
                    }
                    this.U = -1;
                    this.mAllPagesRect.setEmpty();
                    if (isMovingPage()) {
                        i7 = ((DocPageView) getOrCreateChild(getMovingPageNumber())).getUnscaledHeight();
                        this.at = -1;
                        this.au = -1;
                    } else {
                        i7 = 0;
                    }
                    int max = Math.max(getPageCount(), getChildCount());
                    int i18 = 0;
                    int i19 = 0;
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = -1;
                    int i23 = -1;
                    while (i18 < max) {
                        DocPageView docPageView = (DocPageView) getOrCreateChild(i18);
                        if (docPageView == null) {
                            removeViewAt(i18);
                        } else {
                            docPageView.setDocView(this);
                            if (!isMovingPage() || docPageView.getPageNumber() != getMovingPageNumber()) {
                                int unscaledWidth = docPageView.getUnscaledWidth();
                                int unscaledHeight = docPageView.getUnscaledHeight();
                                int i24 = (this.as + 20) * i20;
                                int i25 = i21 + unscaledHeight;
                                int max2 = Math.max(i19, unscaledHeight);
                                i9 = max;
                                if (isMovingPage()) {
                                    i11 = max2;
                                    float f3 = this.mScale;
                                    int i26 = (int) (((float) i21) * f3);
                                    i10 = unscaledHeight;
                                    int i27 = (int) (((float) i25) * f3);
                                    if (i22 == -1) {
                                        i13 = i18;
                                        z4 = this.av <= i26;
                                    } else {
                                        i13 = i22;
                                        z4 = false;
                                    }
                                    int i28 = this.av;
                                    if ((i28 < i26 || i28 > (i26 + i27) / 2) ? z4 : true) {
                                        this.at = i18;
                                        i21 += i7;
                                        i25 += i7;
                                    }
                                    i22 = i13;
                                } else {
                                    i11 = max2;
                                    i10 = unscaledHeight;
                                }
                                float f4 = this.mScale;
                                int i29 = (int) (((float) i24) * f4);
                                int i30 = (int) (((float) i21) * f4);
                                int i31 = (int) (((float) (unscaledWidth + i24)) * f4);
                                int i32 = (int) (((float) i25) * f4);
                                this.m.set(i29, i30, i31, i32);
                                docPageView.setChildRect(this.m);
                                if (this.mAllPagesRect.isEmpty()) {
                                    this.mAllPagesRect.set(this.m);
                                } else {
                                    this.mAllPagesRect.union(this.m);
                                }
                                if (!this.m.intersect(this.n) || i18 >= pageCount) {
                                    removeViewInLayout(docPageView);
                                } else {
                                    if (docPageView.getParent() == null) {
                                        docPageView.clearContent();
                                        a((View) docPageView);
                                    }
                                    int width2 = centerPagesHorizontally() ? (getWidth() - this.m.width()) / 2 : 0;
                                    docPageView.layout(i29 + width2, i30, i31 + width2, i32);
                                    docPageView.invalidate();
                                    if (docPageView.getGlobalVisibleRect(this.V) && (height = this.V.height()) > i23) {
                                        this.U = i18;
                                        i23 = height;
                                    }
                                }
                                i20++;
                                if (i20 >= i6) {
                                    i12 = 20;
                                    i21 = (getReflowMode() ? i21 + i10 : i21 + i11) + 20;
                                    i19 = 0;
                                    i20 = 0;
                                } else {
                                    i12 = 20;
                                    i19 = i11;
                                }
                                if (isMovingPage()) {
                                    int i33 = (int) (((float) i12) * this.mScale);
                                    int i34 = this.av;
                                    if (i34 >= (i30 + i32) / 2 && i34 <= i32 + i33) {
                                        this.au = i18;
                                        i21 += i7;
                                    }
                                }
                                i18++;
                                max = i9;
                            } else {
                                removeViewInLayout(docPageView);
                            }
                        }
                        i9 = max;
                        i18++;
                        max = i9;
                    }
                    setMostVisiblePage();
                    if (!this.mScaling || i6 < 1 || (i8 = this.mLastLayoutColumns) < 1 || i8 == i6) {
                        z3 = false;
                    } else {
                        scrollBy(this.mAllPagesRect.centerX() - this.n.centerX(), 0);
                        int i35 = this.lastMostVisibleChild;
                        if (i35 != -1) {
                            scrollToPage(i35, true);
                        }
                        z3 = true;
                    }
                    this.mLastLayoutColumns = i6;
                    this.p.set(this.mAllPagesRect);
                    this.lastMostVisibleChild = this.U;
                    f();
                    NoteEditor noteEditor = this.W;
                    if (noteEditor != null) {
                        noteEditor.move();
                    }
                    if (this.aE) {
                        DocPageView docPageView2 = (DocPageView) getOrCreateChild(0);
                        this.aE = false;
                    }
                    handleStartPage();
                    triggerRender();
                    if (z3) {
                        new Handler().post(new Runnable() {
                            public void run() {
                                DocView.this.layoutNow();
                            }
                        });
                    }
                    final int i36 = this.aG;
                    if (i36 != -1) {
                        this.aG = -1;
                        new Handler().post(new Runnable() {
                            public void run() {
                                DocView.this.scrollToPage(i36, true, false);
                            }
                        });
                    }
                }
            }
        }
    }

    public void onLayoutChanged() {
    }

    public void onLongPress(MotionEvent motionEvent) {
        Point a2 = a(new Point((int) motionEvent.getX(), (int) motionEvent.getY()));
        if (findPageViewContainingPoint(a2.x, a2.y, false) != null) {
            Utilities.hideKeyboard(getContext());
            this.mPressing = true;
            this.ah = this.mScale;
            this.ai = (int) motionEvent.getX();
            this.aj = (int) motionEvent.getY();
            this.ak = getScrollX() + this.ai;
            this.al = getScrollY() + this.aj;
            float f2 = this.mScale;
            zoomWhilePressing(f2, ap * f2, false);
        }
    }

    public void onLongPressMoving(MotionEvent motionEvent) {
        if (canEditText() && !this.af) {
            Point eventToScreen = eventToScreen((float) ((int) motionEvent.getX()), (float) ((int) motionEvent.getY()));
            DocPageView findPageViewContainingPoint = findPageViewContainingPoint(eventToScreen.x, eventToScreen.y, false);
            this.am = findPageViewContainingPoint;
            if (findPageViewContainingPoint != null) {
                if (!this.ae) {
                    float convertDpToPixel = (float) Utilities.convertDpToPixel(aq);
                    if (Math.abs(motionEvent.getX() - ((float) this.ai)) >= convertDpToPixel || Math.abs(motionEvent.getY() - ((float) this.aj)) >= convertDpToPixel) {
                        this.ae = true;
                    }
                }
                if (this.ae) {
                    this.am.setCaret(eventToScreen.x, eventToScreen.y - Utilities.convertDpToPixel(35.0f));
                    forceLayout();
                    focusInputView();
                    resetInputView();
                }
            }
        }
    }

    public void onLongPressRelease() {
        zoomWhilePressing(this.mScale, this.ah, true);
    }

    public void onLongPressReleaseDone() {
        SOSelectionLimits selectionLimits = getSelectionLimits();
        if (selectionLimits == null) {
            Log.e("DocView", "NULL selection limits in onLongPressReleaseDone");
        } else if (selectionLimits.getIsActive() && this.am != null) {
            this.aC = this.mHostActivity.showKeyboard();
        }
    }

    public void onMovePage(int i2, int i3) {
        if (isMovingPage()) {
            this.av = getScrollY() + i3;
            this.aa = true;
            requestLayout();
        }
    }

    public void onNextPrevTrackedChange() {
        this.aI = true;
        Utilities.hideKeyboard(getContext());
    }

    public void onOrientationChange() {
        resetInputView();
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        int width = rect.width();
        int width2 = this.mAllPagesRect.width();
        if (width2 <= 0 || width <= 0) {
            requestLayout();
            final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                public void onGlobalLayout() {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                    DocView.this.onOrientationChange();
                }
            });
        } else if (this.aM || this.mLastLayoutColumns != 0 || width2 < width) {
            final float f2 = ((float) width) / ((float) width2);
            final int scrollY = getScrollY();
            this.mScale *= f2;
            scaleChildren();
            requestLayout();
            final ViewTreeObserver viewTreeObserver2 = getViewTreeObserver();
            viewTreeObserver2.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                public void onGlobalLayout() {
                    viewTreeObserver2.removeOnGlobalLayoutListener(this);
                    int i = scrollY;
                    DocView.this.scrollBy(0, -(i - ((int) (f2 * ((float) i)))));
                    DocView docView = DocView.this;
                    docView.mForceColumnCount = -1;
                    docView.layoutNow();
                }
            });
        } else {
            this.mForceColumnCount = -1;
        }
    }

    public void onPageMoved(int i2) {
    }

    public void onPreLayout() {
    }

    public void onReflowScale() {
        if (this.aM) {
            DocPageView docPageView = (DocPageView) getOrCreateChild(0);
            int r2 = this.y.r();
            for (int i2 = 1; i2 < r2; i2++) {
                ((DocPageView) getOrCreateChild(i2)).onReflowScale(docPageView);
            }
        }
    }

    public void onReloadFile() {
    }

    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        if (this.mPressing) {
            return true;
        }
        float f2 = this.mScale;
        float min = Math.min(Math.max(scaleGestureDetector.getScaleFactor() * f2, minScale()), maxScale());
        this.mScale = min;
        if (min == f2) {
            return true;
        }
        scaleChildren();
        float focusX = scaleGestureDetector.getFocusX();
        float focusY = scaleGestureDetector.getFocusY();
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        float f3 = (float) (((int) focusX) + scrollX);
        this.d = (int) ((f3 - (scaleGestureDetector.getScaleFactor() * f3)) + ((float) this.d));
        float f4 = (float) (((int) focusY) + scrollY);
        this.e = (int) ((f4 - (scaleGestureDetector.getScaleFactor() * f4)) + ((float) this.e));
        requestLayout();
        return true;
    }

    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        this.mScaling = true;
        g();
        if (this.aN == -1) {
            this.aN = getReflowWidth();
        }
        this.e = 0;
        this.d = 0;
        return true;
    }

    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        showHandles();
        Rect rect = this.mAllPagesRect;
        if (rect != null && rect.width() != 0 && this.mAllPagesRect.height() != 0) {
            Rect rect2 = new Rect();
            getGlobalVisibleRect(rect2);
            if (this.aM || this.mLastLayoutColumns != 0 || this.mAllPagesRect.width() < rect2.width()) {
                SODoc doc = getDoc();
                int pageCount = getPageCount();
                if (this.aM) {
                    pageCount = this.y.r();
                }
                if (this.aM || pageCount != 1 || this.mLastLayoutColumns != 1 || this.mAllPagesRect.height() <= rect2.height()) {
                    float width = ((float) rect2.width()) / ((float) this.mAllPagesRect.width());
                    float height = ((float) rect2.height()) / ((float) this.mAllPagesRect.height());
                    if (this.aM) {
                        NUIDocView.currentNUIDocView().onReflowScale();
                        final int scrollX = getScrollX();
                        final int scrollY = getScrollY();
                        final float integer = ((NUIDocView.currentNUIDocView().isPageListVisible() ? ((float) getContext().getResources().getInteger(R.integer.sodk_editor_page_width_percentage)) / 100.0f : 1.0f) * ((float) this.aN)) / this.mScale;
                        doc.a(2, integer);
                        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                        final ViewTreeObserver viewTreeObserver2 = viewTreeObserver;
                        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                            public void onGlobalLayout() {
                                viewTreeObserver2.removeOnGlobalLayoutListener(this);
                                DocView docView = DocView.this;
                                float f = docView.mLastReflowWidth / integer;
                                int i = scrollY;
                                docView.scrollBy(-scrollX, -(i - ((int) (f * ((float) i)))));
                                DocView.this.mLastReflowWidth = integer;
                            }
                        });
                    } else {
                        float min = Math.min(width, height);
                        int i2 = this.as;
                        int i3 = this.mLastLayoutColumns;
                        this.mScale = ((float) rect2.width()) / ((float) (((i3 - 1) * 20) + (i2 * i3)));
                        scaleChildren();
                        this.d = 0;
                        this.e = 0;
                        final int height2 = (int) ((((float) ((rect2.height() / 2) + getScrollY())) * width) - ((float) (rect2.height() / 2)));
                        if (((int) (min * ((float) this.p.height()))) < rect2.height()) {
                            height2 = 0;
                        }
                        final ViewTreeObserver viewTreeObserver3 = getViewTreeObserver();
                        viewTreeObserver3.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                            public void onGlobalLayout() {
                                viewTreeObserver3.removeOnGlobalLayoutListener(this);
                                DocView.this.scrollAfterScaleEnd(0, height2);
                                DocView.this.requestLayout();
                            }
                        });
                        requestLayout();
                    }
                    this.mScaling = false;
                    return;
                }
                this.mScaling = false;
                return;
            }
            this.mScaling = false;
        }
    }

    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        if (this.mScaling || this.mPressing || this.aK || !this.q.isFinished()) {
            return true;
        }
        if (this.aM) {
            f2 = 0.0f;
        }
        this.d = (int) (((float) this.d) - f2);
        this.e = (int) (((float) this.e) - f3);
        requestLayout();
        return true;
    }

    public void onSelectionChanged() {
        if (getDoc() != null) {
            e();
            scrollSelectionIntoView();
            boolean z2 = false;
            for (int i2 = 0; i2 < getPageCount(); i2++) {
                DocPageView docPageView = (DocPageView) getOrCreateChild(i2);
                if (docPageView.sizeViewToPage()) {
                    z2 = true;
                }
                docPageView.setNewScale(this.mScale);
            }
            if (z2) {
                forceLayout();
            }
            updateDragHandles();
            updateReview();
        }
    }

    public void onShowKeyboard(boolean z2) {
        if (z2) {
            Point point = this.aA;
            if (!(point == null || this.aB == null)) {
                Point point2 = this.aA;
                int i2 = point2.y;
                scrollBoxIntoView(this.aB.getPageNumber(), new RectF((float) point.x, (float) i2, (float) (point2.x + 1), (float) (i2 + 1)));
                this.aA = null;
                this.aB = null;
            }
            if (this.aC) {
                scrollSelectionIntoView();
                this.aC = false;
            }
        } else {
            NoteEditor noteEditor = this.W;
            if (noteEditor != null) {
                noteEditor.preMoving();
            }
            this.aa = true;
            requestLayout();
        }
        a aVar = this.aD;
        if (aVar != null) {
            aVar.a(z2);
        }
    }

    public void onShowPages() {
        int integer = getContext().getResources().getInteger(R.integer.sodk_editor_page_width_percentage);
        a(((float) integer) / ((float) (integer + getContext().getResources().getInteger(R.integer.sodk_editor_pagelist_width_percentage))));
        this.ax = true;
    }

    public void onShowPress(MotionEvent motionEvent) {
    }

    public boolean onSingleTap(float f2, float f3, DocPageView docPageView) {
        return false;
    }

    public boolean onSingleTapUp(MotionEvent motionEvent) {
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = this.u;
        if (j2 == 0 || currentTimeMillis - j2 >= 300) {
            this.u = currentTimeMillis;
            this.v = motionEvent.getX();
            float y2 = motionEvent.getY();
            this.w = y2;
            if (!this.ay) {
                doSingleTap(this.v, y2);
            }
            this.x = 1;
        } else {
            this.x = 2;
            if (!this.ay) {
                doDoubleTap(this.v, this.w);
            }
            this.u = 0;
        }
        this.ay = false;
        return false;
    }

    public void onStartDrag(DragHandle dragHandle) {
        this.aK = true;
        if (!dragHandle.isSelectionKind()) {
            DocPageView docPageView = this.mSelectionStartPage;
            if (docPageView == null || docPageView.getSelectionLimits() == null) {
                this.aK = false;
                return;
            }
            this.P = this.mSelectionStartPage.getSelectionLimits().getBox();
            SOBitmap selectionAsBitmap = getDoc().getSelectionAsBitmap();
            this.K = selectionAsBitmap;
            this.H.setImageBitmap(selectionAsBitmap != null ? selectionAsBitmap.a() : null);
            SOSelectionLimits selectionLimits = getSelectionLimits();
            Point pageToView = this.mSelectionStartPage.pageToView((int) selectionLimits.getBox().left, (int) selectionLimits.getBox().top);
            this.L = pageToView;
            pageToView.offset(this.mSelectionStartPage.getLeft(), this.mSelectionStartPage.getTop());
            this.L.offset(-getScrollX(), -getScrollY());
            Point pageToView2 = this.mSelectionStartPage.pageToView((int) selectionLimits.getBox().right, (int) selectionLimits.getBox().bottom);
            this.M = pageToView2;
            pageToView2.offset(this.mSelectionStartPage.getLeft(), this.mSelectionStartPage.getTop());
            this.M.offset(-getScrollX(), -getScrollY());
            this.S = getDoc().L();
            Point point = this.M;
            int i2 = point.y;
            Point point2 = this.L;
            this.N = ((float) (i2 - point2.y)) / ((float) (point.x - point2.x));
            this.O.set(dragHandle.getPosition().x, dragHandle.getPosition().y);
            this.Q = getDoc().getSelectionRotation();
            this.R = 0.0f;
            this.H.setRotation(0.0f);
            Point point3 = this.L;
            int i3 = point3.x;
            int i4 = point3.y;
            Point point4 = this.M;
            a(i3, i4, point4.x - i3, point4.y - i4);
            this.J.set(this.I);
            g();
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (finished()) {
            return true;
        }
        if (!allowTouchWithoutChildren() && getChildCount() <= 0) {
            return true;
        }
        this.ar = true;
        if ((motionEvent.getAction() & 255) == 0) {
            this.f = true;
        }
        if ((motionEvent.getAction() & 255) == 1) {
            if (this.mPressing) {
                onLongPressRelease();
            } else {
                this.f = false;
            }
        }
        if ((motionEvent.getAction() & 255) == 2 && this.mPressing) {
            onLongPressMoving(motionEvent);
        }
        this.h.onTouchEvent(motionEvent);
        this.g.onTouchEvent(motionEvent);
        return true;
    }

    public boolean pagesShowing() {
        return this.ax;
    }

    public void preNextPrevTrackedChange() {
        NoteEditor noteEditor = this.W;
        if (noteEditor != null) {
            noteEditor.preMoving();
        }
    }

    public void releaseBitmaps() {
        this.i = null;
    }

    public void requestLayout() {
        if (!finished()) {
            onPreLayout();
            super.requestLayout();
        }
    }

    public void resetInputView() {
        if (b() != null) {
            b().resetEditable();
        }
    }

    public void run() {
        int i2;
        if (!this.q.isFinished()) {
            this.q.computeScrollOffset();
            int currX = this.q.getCurrX();
            int currY = this.q.getCurrY();
            int i3 = currX - this.r;
            int i4 = currY - this.s;
            if (this.az) {
                this.t.addValue(i4);
                i2 = this.t.getAverage();
            } else {
                i2 = i4;
            }
            this.d += i3;
            this.e += i2;
            requestLayout();
            this.r += i3;
            this.s += i4;
            post(this);
            return;
        }
        requestLayout();
        onEndFling();
        this.az = false;
    }

    public void scaleChildren() {
        for (int i2 = 0; i2 < getPageCount(); i2++) {
            ((DocPageView) getOrCreateChild(i2)).setNewScale(this.mScale);
        }
    }

    public void scrollAfterScaleEnd(int i2, int i3) {
        scrollTo(i2, i3);
    }

    public void scrollBoxIntoView(int i2, RectF rectF) {
        scrollBoxIntoView(i2, rectF, false);
    }

    public void scrollBoxToTop(int i2, RectF rectF) {
        smoothScrollBy(0, scrollBoxToTopAmount(i2, rectF));
    }

    public int scrollBoxToTopAmount(int i2, RectF rectF) {
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        rect.offset(0, -rect.top);
        DocPageView docPageView = (DocPageView) getOrCreateChild(i2);
        Point pageToView = docPageView.pageToView((int) rectF.left, (int) rectF.top);
        int i3 = pageToView.y + docPageView.getChildRect().top;
        pageToView.y = i3;
        int scrollY = i3 - getScrollY();
        pageToView.y = scrollY;
        return rect.top - scrollY;
    }

    public void scrollBy(int i2, int i3) {
        Point constrainScrollBy = this.ar ? constrainScrollBy(i2, i3) : new Point(i2, i3);
        super.scrollBy(constrainScrollBy.x, constrainScrollBy.y);
    }

    public void scrollEditorIntoView() {
        if (this.W.isVisible()) {
            Rect rect = new Rect();
            getGlobalVisibleRect(rect);
            rect.offset(0, -rect.top);
            Rect rect2 = this.W.getRect();
            int i2 = rect2.top;
            int i3 = rect.top;
            int i4 = i2 < i3 ? i3 - i2 : 0;
            int i5 = rect2.bottom;
            int i6 = rect.bottom;
            if (i5 > i6) {
                i4 = i6 - i5;
            }
            smoothScrollBy(0, i4);
        }
    }

    public void scrollPointVisible(Point point) {
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        int i2 = point.y;
        int i3 = rect.top;
        if (i2 < i3 || i2 > (rect.bottom + i3) / 2) {
            smoothScrollBy(0, ((i3 + rect.bottom) / 2) - i2);
        }
    }

    public void scrollSelectionIntoView() {
        DocPageView docPageView;
        SOSelectionLimits selectionLimits;
        RectF box;
        RectF rectF;
        if (this.aH != null && (docPageView = this.mSelectionStartPage) != null && (selectionLimits = docPageView.getSelectionLimits()) != null && (box = selectionLimits.getBox()) != null) {
            int pageNumber = this.mSelectionStartPage.getPageNumber();
            if (((NUIDocView) this.mHostActivity).wasTyping()) {
                if (Utilities.isRTL(getContext())) {
                    float f2 = box.left;
                    rectF = new RectF(f2, box.top, 1.0f + f2, box.bottom);
                } else {
                    float f3 = box.right;
                    rectF = new RectF(f3 - 1.0f, box.top, f3, box.bottom);
                }
                scrollBoxIntoView(pageNumber, rectF, true);
                return;
            }
            scrollBoxIntoView(pageNumber, box);
        }
    }

    public void scrollToPage(int i2, boolean z2) {
        if (isValidPage(i2)) {
            boolean z3 = true;
            if (i2 != getPageCount() - 1) {
                z3 = false;
            }
            scrollToPage(i2, z3, z2);
        }
    }

    public Point scrollToPageAmounts(int i2) {
        boolean z2 = true;
        if (i2 != getPageCount() - 1) {
            z2 = false;
        }
        return scrollToPageAmounts(i2, z2);
    }

    public void selectTopLeft() {
        ((DocPageView) getChildAt(0)).selectTopLeft();
    }

    public void setAdapter(Adapter adapter) {
        this.a = (PageAdapter) adapter;
        requestLayout();
    }

    public void setBitmaps(SOBitmap[] sOBitmapArr) {
        boolean z2 = false;
        if (sOBitmapArr[0] != null) {
            z2 = true;
        }
        setValid(z2);
        this.i = sOBitmapArr;
    }

    public void setConfigOptions(ConfigOptions configOptions) {
        this.mConfigOptions = configOptions;
    }

    public void setDoc(SODoc sODoc) {
        this.y = sODoc;
    }

    public void setHost(DocViewHost docViewHost) {
        this.mHostActivity = docViewHost;
    }

    public void setMostVisiblePage() {
        int i2;
        if (this.f && (i2 = this.U) >= 0 && !this.mScaling) {
            this.mHostActivity.setCurrentPage(i2);
        }
    }

    public void setReflowMode(boolean z2) {
        this.aL = this.aM;
        this.aM = z2;
        this.aN = -1;
    }

    public void setReflowWidth() {
        this.aN = getReflowWidth();
    }

    public void setScale(float f2) {
        this.mScale = f2;
    }

    public void setSelection(int i2) {
        throw new UnsupportedOperationException(getContext().getString(R.string.sodk_editor_not_supported));
    }

    public void setShowKeyboardListener(a aVar) {
        this.aD = aVar;
    }

    public void setStartPage(int i2) {
        this.aF = i2;
    }

    public void setValid(boolean z2) {
        for (int i2 = 0; i2 < getPageCount(); i2++) {
            ((DocPageView) getOrCreateChild(i2)).setValid(z2);
        }
    }

    public void setup(RelativeLayout relativeLayout) {
        setupHandles(relativeLayout);
        setupNoteEditor();
    }

    public void setupHandles(RelativeLayout relativeLayout) {
        this.z = a(relativeLayout, 1);
        this.A = a(relativeLayout, 2);
        ImageView imageView = new ImageView(getContext());
        this.H = imageView;
        imageView.setAlpha(0.5f);
        relativeLayout.addView(this.H);
        this.H.setVisibility(8);
        this.H.setAdjustViewBounds(false);
        this.H.setScaleType(ImageView.ScaleType.FIT_XY);
        this.B = a(relativeLayout, 3);
        this.C = a(relativeLayout, 4);
        this.D = a(relativeLayout, 5);
        this.E = a(relativeLayout, 6);
        this.F = a(relativeLayout, 7);
        this.G = a(relativeLayout, 8);
    }

    public void setupNoteEditor() {
        this.W = new NoteEditor((Activity) getContext(), this, this.mHostActivity, new NoteEditor.NoteDataHandler() {
            public String getAuthor() {
                return DocView.this.getDoc().getSelectedTrackedChangeAuthor();
            }

            public String getComment() {
                boolean z;
                int i;
                Context context;
                String selectedTrackedChangeComment = DocView.this.getDoc().getSelectedTrackedChangeComment();
                int selectedTrackedChangeType = DocView.this.getDoc().getSelectedTrackedChangeType();
                if (selectedTrackedChangeType == 5) {
                    context = DocView.this.getContext();
                    i = R.string.sodk_editor_deleted_text;
                } else if (selectedTrackedChangeType == 24) {
                    context = DocView.this.getContext();
                    i = R.string.sodk_editor_changed_paragraph_properties;
                } else if (selectedTrackedChangeType == 26) {
                    context = DocView.this.getContext();
                    i = R.string.sodk_editor_changed_run_properties;
                } else if (selectedTrackedChangeType == 28) {
                    context = DocView.this.getContext();
                    i = R.string.sodk_editor_changed_section_properties;
                } else if (selectedTrackedChangeType != 36) {
                    switch (selectedTrackedChangeType) {
                        case 15:
                            context = DocView.this.getContext();
                            i = R.string.sodk_editor_inserted_text;
                            break;
                        case 16:
                            context = DocView.this.getContext();
                            i = R.string.sodk_editor_inserted_paragraph;
                            break;
                        case 17:
                            context = DocView.this.getContext();
                            i = R.string.sodk_editor_inserted_table_cell;
                            break;
                        case 18:
                            context = DocView.this.getContext();
                            i = R.string.sodk_editor_inserted_table_row;
                            break;
                        default:
                            switch (selectedTrackedChangeType) {
                                case 31:
                                    context = DocView.this.getContext();
                                    i = R.string.sodk_editor_changed_table_cell_properties;
                                    break;
                                case 32:
                                    context = DocView.this.getContext();
                                    i = R.string.sodk_editor_changed_table_grid;
                                    break;
                                case 33:
                                    context = DocView.this.getContext();
                                    i = R.string.sodk_editor_changed_table_properties;
                                    break;
                                default:
                                    z = true;
                                    break;
                            }
                    }
                } else {
                    context = DocView.this.getContext();
                    i = R.string.sodk_editor_changed_table_row_properties;
                }
                selectedTrackedChangeComment = context.getString(i);
                z = false;
                DocView.this.W.setCommentEditable(z);
                return selectedTrackedChangeComment;
            }

            public String getDate() {
                return DocView.this.getDoc().getSelectedTrackedChangeDate();
            }

            public void setComment(String str) {
                SODoc doc = DocView.this.getDoc();
                if (doc != null) {
                    doc.setSelectionAnnotationComment(str);
                }
            }
        });
    }

    public boolean shouldAddHistory(int i2, int i3, float f2) {
        History.HistoryItem current = getHistory().current();
        if (current == null) {
            return true;
        }
        Rect rect = new Rect();
        getLocalVisibleRect(rect);
        rect.offset(current.getScrollX(), current.getScrollY());
        Rect rect2 = new Rect();
        getLocalVisibleRect(rect2);
        rect2.offset(i2, i3);
        return !new Rect(rect).intersect(rect2);
    }

    public boolean shouldLayout() {
        boolean z2 = true;
        boolean z3 = this.aL != this.aM;
        if (!(this.mScale == this.ab && this.ac == getScrollX() && this.ad == getScrollY())) {
            z3 = true;
        }
        if (this.aa) {
            this.aa = false;
        } else {
            z2 = z3;
        }
        if (z2) {
            this.ab = this.mScale;
            this.ac = getScrollX();
            this.ad = getScrollY();
        }
        return z2;
    }

    public boolean shouldPreclearSelection() {
        return true;
    }

    public void showHandles() {
        SOSelectionLimits selectionLimits = getSelectionLimits();
        boolean z2 = false;
        if (selectionLimits != null) {
            boolean z3 = selectionLimits.getIsActive() && !selectionLimits.getIsCaret() && !NUIDocView.currentNUIDocView().getIsComposing();
            boolean z4 = selectionLimits.getIsActive() && getDoc().getSelectionCanBeResized() && !selectionLimits.getIsCaret();
            boolean z5 = selectionLimits.getIsActive() && getDoc().getSelectionCanBeAbsolutelyPositioned();
            if (selectionLimits.getIsActive() && getDoc().getSelectionCanBeRotated()) {
                z2 = true;
            }
            a(z3);
            b(z4);
            c(z5);
        } else {
            a(false);
            b(false);
            c(false);
        }
        d(z2);
    }

    public void showKeyboardAfterDoubleTap(Point point) {
        if (!Utilities.isLandscapePhone(getContext())) {
            showKeyboardAndScroll(point);
        }
    }

    public void showKeyboardAndScroll(Point point) {
        DocPageView findPageViewContainingPoint = findPageViewContainingPoint(point.x, point.y, false);
        if (findPageViewContainingPoint != null) {
            this.aB = null;
            this.aA = null;
            if (this.mHostActivity.showKeyboard()) {
                this.aB = findPageViewContainingPoint;
                this.aA = findPageViewContainingPoint.screenToPage(point);
            }
        }
    }

    public void smoothScrollBy(int i2, int i3) {
        smoothScrollBy(i2, i3, 400);
    }

    public void startMovingPage(int i2) {
    }

    public boolean tapToFocus() {
        return true;
    }

    public void triggerRender() {
        if (this.i[0] != null) {
            this.k = true;
            if (this.l == 0) {
                d();
            }
        }
    }

    public void updateDragHandles() {
        this.H.setImageBitmap((Bitmap) null);
        this.H.setVisibility(8);
        SOBitmap sOBitmap = this.K;
        if (!(sOBitmap == null || sOBitmap.a() == null)) {
            this.K.a().recycle();
            this.K = null;
        }
        showHandles();
        f();
    }

    public void updateReview() {
        boolean z2 = this.aI;
        this.aI = false;
        boolean z3 = this.aJ;
        this.aJ = false;
        if (getDoc().getSelectionHasAssociatedPopup() || getDoc().selectionIsReviewable()) {
            this.x = 0;
            this.W.show(getSelectionLimits(), this.mSelectionStartPage);
            this.W.move();
            if (z2) {
                scrollEditorIntoView();
                scrollSelectionIntoView();
            }
            if (z3) {
                this.W.focus();
                this.mHostActivity.showKeyboard();
            }
        } else if (this.W.isVisible()) {
            Utilities.hideKeyboard(getContext());
            this.W.hide();
            if (z2) {
                scrollSelectionIntoView();
            }
        }
    }

    public void zoomWhilePressing(float f2, float f3, boolean z2) {
        this.af = true;
        this.ag = false;
        final long currentTimeMillis = System.currentTimeMillis();
        Handler handler = new Handler();
        final float f4 = f2;
        final float f5 = f3;
        final Handler handler2 = handler;
        final boolean z3 = z2;
        handler.postDelayed(new Runnable() {
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                if (!DocView.this.ag && currentTimeMillis > currentTimeMillis + ((long) DocView.ao)) {
                    currentTimeMillis = currentTimeMillis + ((long) DocView.ao);
                    boolean unused = DocView.this.ag = true;
                }
                if (currentTimeMillis <= currentTimeMillis + ((long) DocView.ao)) {
                    float a2 = ((float) (currentTimeMillis - currentTimeMillis)) / ((float) DocView.ao);
                    DocView docView = DocView.this;
                    float f2 = f4;
                    docView.mScale = C2371HISPj7KHQ7.Wja3o2vx62(f5, f2, a2, f2);
                    docView.scaleChildren();
                    DocView docView2 = DocView.this;
                    DocView docView3 = DocView.this;
                    int e2 = DocView.this.ai;
                    int f3 = DocView.this.aj;
                    int scrollX = DocView.this.getScrollX();
                    int scrollY = DocView.this.getScrollY();
                    DocView docView4 = this;
                    int unused2 = docView4.d = docView4.d - ((((int) ((((float) DocView.this.ak) * docView2.mScale) / docView2.ah)) - e2) - scrollX);
                    DocView docView5 = this;
                    int unused3 = docView5.e = docView5.e - ((((int) ((((float) DocView.this.al) * docView3.mScale) / docView3.ah)) - f3) - scrollY);
                    DocView.this.requestLayout();
                    final ViewTreeObserver viewTreeObserver = DocView.this.getViewTreeObserver();
                    viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                        public void onGlobalLayout() {
                            viewTreeObserver.removeOnGlobalLayoutListener(this);
                            handler2.post(this);
                        }
                    });
                    return;
                }
                boolean unused4 = DocView.this.af = false;
                if (z3) {
                    DocView docView6 = DocView.this;
                    docView6.mPressing = false;
                    boolean unused5 = docView6.f = false;
                    DocView.this.onLongPressReleaseDone();
                }
            }
        }, (long) an);
    }

    public DocView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initialize(context);
    }

    private int a(int i2) {
        int i3 = this.at;
        if (i3 != -1) {
            return i2 > i3 ? i3 : i3 - 1;
        }
        int i4 = this.au;
        if (i4 == -1) {
            return getDoc().r() - 1;
        }
        return i2 <= i4 ? i4 : i4 + 1;
    }

    /* access modifiers changed from: private */
    public void d() {
        this.k = false;
        if (c()) {
            int i2 = this.j + 1;
            this.j = i2;
            if (i2 >= this.i.length) {
                this.j = 0;
            }
            final ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < getPageCount(); i3++) {
                DocPageView docPageView = (DocPageView) getOrCreateChild(i3);
                if (docPageView.getParent() != null && docPageView.isShown()) {
                    arrayList.add(docPageView);
                    docPageView.startRenderPass();
                }
            }
            final long currentTimeMillis = System.currentTimeMillis();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                DocPageView docPageView2 = (DocPageView) it2.next();
                if (c()) {
                    this.l++;
                    docPageView2.render(this.i[this.j], new o() {
                        public void a(int i) {
                            DocView.k(DocView.this);
                            if (DocView.this.l == 0) {
                                Iterator it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    DocPageView docPageView = (DocPageView) it2.next();
                                    docPageView.endRenderPass();
                                    docPageView.invalidate();
                                }
                                if (DocView.this.k) {
                                    DocView.this.d();
                                }
                            }
                        }
                    });
                } else {
                    return;
                }
            }
        }
    }

    private void e() {
        this.mSelectionStartPage = null;
        this.T = null;
        this.aH = null;
        int O2 = getDoc().O();
        int P2 = getDoc().P();
        if (O2 <= P2 && getDoc().r() > 0) {
            this.mSelectionStartPage = (DocPageView) getOrCreateChild(O2);
            this.T = (DocPageView) getOrCreateChild(P2);
            while (O2 < P2 + 1) {
                SOSelectionLimits selectionLimits = ((DocPageView) getOrCreateChild(O2)).getSelectionLimits();
                if (selectionLimits != null) {
                    SOSelectionLimits sOSelectionLimits = this.aH;
                    if (sOSelectionLimits == null) {
                        this.aH = selectionLimits;
                    } else {
                        sOSelectionLimits.combineWith(selectionLimits);
                    }
                }
                O2++;
            }
        }
    }

    private void f() {
        SOSelectionLimits selectionLimits;
        if (!finished() && (selectionLimits = getSelectionLimits()) != null) {
            boolean z2 = true;
            boolean z3 = selectionLimits.getIsActive() && !selectionLimits.getIsCaret();
            boolean z4 = selectionLimits.getIsActive() && getDoc().getSelectionCanBeResized() && !selectionLimits.getIsCaret();
            boolean z5 = selectionLimits.getIsActive() && getDoc().getSelectionCanBeAbsolutelyPositioned();
            if (!selectionLimits.getIsActive() || !getDoc().getSelectionCanBeRotated()) {
                z2 = false;
            }
            if (z4) {
                a(this.B, this.mSelectionStartPage, (int) selectionLimits.getBox().left, (int) selectionLimits.getBox().top);
                a(this.C, this.mSelectionStartPage, (int) selectionLimits.getBox().right, (int) selectionLimits.getBox().top);
                a(this.D, this.mSelectionStartPage, (int) selectionLimits.getBox().left, (int) selectionLimits.getBox().bottom);
                a(this.E, this.mSelectionStartPage, (int) selectionLimits.getBox().right, (int) selectionLimits.getBox().bottom);
            }
            if (z3) {
                a(this.z, this.mSelectionStartPage, (int) selectionLimits.getStart().x, (int) selectionLimits.getStart().y);
                a(this.A, this.T, (int) selectionLimits.getEnd().x, (int) selectionLimits.getEnd().y);
            }
            if (z5) {
                a(this.F, this.mSelectionStartPage, ((int) (selectionLimits.getBox().left + selectionLimits.getBox().right)) / 2, (int) selectionLimits.getBox().bottom);
            }
            if (z2) {
                a(this.G, this.mSelectionStartPage, ((int) (selectionLimits.getBox().left + selectionLimits.getBox().right)) / 2, (int) selectionLimits.getBox().top);
            }
        }
    }

    private void g() {
        a(false);
        b(false);
        c(false);
        d(false);
    }

    public void scrollBoxIntoView(int i2, RectF rectF, boolean z2) {
        scrollBoxIntoView(i2, rectF, z2, 0);
    }

    public void scrollToPage(int i2, boolean z2, boolean z3) {
        int i3 = scrollToPageAmounts(i2, z2).y;
        if (i3 == 0) {
            return;
        }
        if (z3) {
            scrollBy(0, i3);
        } else {
            smoothScrollBy(0, i3);
        }
    }

    public Point scrollToPageAmounts(int i2, boolean z2) {
        int i3;
        int i4;
        int i5;
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        Point point = new Point();
        point.set(getScrollX(), getScrollY());
        rect.offsetTo(point.x, point.y);
        Rect childRect = ((DocPageView) getOrCreateChild(i2)).getChildRect();
        if (childRect.height() > rect.height()) {
            if (z2) {
                i4 = getScrollY() - childRect.top;
                i5 = childRect.height() - rect.height();
            } else {
                i4 = getScrollY();
                i5 = childRect.top;
            }
            i3 = i4 - i5;
        } else {
            int i6 = childRect.top;
            if (i6 >= rect.top && childRect.bottom <= rect.bottom) {
                i3 = 0;
            } else if (i6 == 0) {
                i3 = getScrollY();
            } else {
                i3 = ((rect.height() / 2) + getScrollY()) - ((childRect.bottom + childRect.top) / 2);
            }
        }
        return new Point(0, i3);
    }

    public void smoothScrollBy(int i2, int i3, int i4) {
        if (i2 != 0 || i3 != 0) {
            this.s = 0;
            this.r = 0;
            this.q.startScroll(0, 0, i2, i3, i4);
            post(this);
        }
    }

    public DocView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        initialize(context);
    }

    private InputView b() {
        return ((NUIDocView) this.mHostActivity).getInputView();
    }

    private void c(DragHandle dragHandle) {
        int i2 = dragHandle.getPosition().x;
        int i3 = dragHandle.getPosition().y;
        Point point = this.L;
        int i4 = point.x;
        Point point2 = this.M;
        float angle = getAngle(i2, i3, (i4 + point2.x) / 2, (point.y + point2.y) / 2);
        if (Math.abs(angle - this.R) > 2.0f) {
            this.R = angle;
            this.H.setRotation(angle);
            ImageView imageView = this.H;
            imageView.setLayoutParams(imageView.getLayoutParams());
        }
    }

    private void d(boolean z2) {
        a(this.G, z2);
    }

    public void scrollBoxIntoView(int i2, RectF rectF, boolean z2, int i3) {
        Point a2 = a(i2, rectF, z2, i3);
        smoothScrollBy(a2.x, a2.y);
    }

    private Point a(int i2, RectF rectF, boolean z2, int i3) {
        int i4;
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        int i5 = 0;
        rect.offset(0, -rect.top);
        rect.inset(i3, i3);
        DocPageView docPageView = (DocPageView) getOrCreateChild(i2);
        Point pageToView = docPageView.pageToView((int) rectF.left, (int) rectF.bottom);
        Rect childRect = docPageView.getChildRect();
        int i6 = pageToView.y + childRect.top;
        pageToView.y = i6;
        pageToView.y = i6 - getScrollY();
        int i7 = pageToView.x + childRect.left;
        pageToView.x = i7;
        int scrollX = i7 - getScrollX();
        pageToView.x = scrollX;
        int i8 = pageToView.y;
        int i9 = rect.top;
        int i10 = (i8 < i9 || i8 > rect.bottom) ? ((i9 + rect.bottom) / 2) - i8 : 0;
        if (z2 && (scrollX < (i4 = rect.left) || scrollX > rect.right)) {
            i5 = ((i4 + rect.right) / 2) - scrollX;
        }
        return new Point(i5, i10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00ef  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void b(com.artifex.sonui.editor.DragHandle r22) {
        /*
            r21 = this;
            r0 = r21
            android.graphics.Point r1 = r0.L
            int r2 = r1.y
            int r1 = r1.x
            android.graphics.Point r3 = r0.M
            int r4 = r3.y
            int r3 = r3.x
            int r5 = r22.getKind()
            r6 = 6
            r7 = 5
            r8 = 4
            r9 = 3
            if (r5 == r9) goto L_0x0056
            if (r5 == r8) goto L_0x003b
            if (r5 == r7) goto L_0x002d
            if (r5 == r6) goto L_0x001f
            goto L_0x0070
        L_0x001f:
            android.graphics.Point r3 = r22.getPosition()
            int r3 = r3.y
            int r4 = r22.getMeasuredHeight()
            int r4 = r4 / 2
            int r4 = r4 + r3
            goto L_0x0048
        L_0x002d:
            android.graphics.Point r1 = r22.getPosition()
            int r1 = r1.y
            int r4 = r22.getMeasuredHeight()
            int r4 = r4 / 2
            int r4 = r4 + r1
            goto L_0x0063
        L_0x003b:
            android.graphics.Point r2 = r22.getPosition()
            int r2 = r2.y
            int r3 = r22.getMeasuredHeight()
            int r3 = r3 / 2
            int r2 = r2 + r3
        L_0x0048:
            android.graphics.Point r3 = r22.getPosition()
            int r3 = r3.x
            int r5 = r22.getMeasuredWidth()
            int r5 = r5 / 2
            int r3 = r3 + r5
            goto L_0x0070
        L_0x0056:
            android.graphics.Point r1 = r22.getPosition()
            int r1 = r1.y
            int r2 = r22.getMeasuredHeight()
            int r2 = r2 / 2
            int r2 = r2 + r1
        L_0x0063:
            android.graphics.Point r1 = r22.getPosition()
            int r1 = r1.x
            int r5 = r22.getMeasuredWidth()
            int r5 = r5 / 2
            int r1 = r1 + r5
        L_0x0070:
            int r3 = r3 - r1
            int r4 = r4 - r2
            android.graphics.PointF r1 = r0.S
            float r2 = r1.x
            r5 = 0
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            r10 = 100
            if (r2 <= 0) goto L_0x00c5
            float r1 = r1.y
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 <= 0) goto L_0x00c5
            android.graphics.Point r1 = r0.M
            int r2 = r1.x
            android.graphics.Point r5 = r0.L
            int r11 = r5.x
            int r2 = r2 - r11
            int r1 = r1.y
            int r5 = r5.y
            int r1 = r1 - r5
            int r5 = r2 * r2
            int r11 = r1 * r1
            int r11 = r11 + r5
            double r11 = (double) r11
            double r11 = java.lang.Math.sqrt(r11)
            int r3 = r3 * r3
            int r4 = r4 * r4
            int r4 = r4 + r3
            double r3 = (double) r4
            double r3 = java.lang.Math.sqrt(r3)
            double r3 = r3 / r11
            double r11 = (double) r2
            java.lang.Double.isNaN(r11)
            r13 = r11
            r15 = r11
            r17 = r11
            r19 = r3
            double r11 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.HISPj7KHQ7(r13, r15, r17, r19)
            int r2 = (int) r11
            double r11 = (double) r1
            java.lang.Double.isNaN(r11)
            r13 = r11
            r15 = r11
            r17 = r11
            double r3 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.HISPj7KHQ7(r13, r15, r17, r19)
            int r4 = (int) r3
            if (r2 < r10) goto L_0x00c4
            if (r4 >= r10) goto L_0x00cc
        L_0x00c4:
            return
        L_0x00c5:
            if (r3 >= r10) goto L_0x00c8
            r3 = r10
        L_0x00c8:
            r2 = r3
            if (r4 >= r10) goto L_0x00cc
            r4 = r10
        L_0x00cc:
            int r1 = r22.getKind()
            if (r1 == r9) goto L_0x00ef
            if (r1 == r8) goto L_0x00ea
            if (r1 == r7) goto L_0x00e0
            if (r1 == r6) goto L_0x00db
            r1 = 0
            r3 = r1
            goto L_0x00f9
        L_0x00db:
            android.graphics.Point r1 = r0.L
            int r1 = r1.x
            goto L_0x00e5
        L_0x00e0:
            android.graphics.Point r1 = r0.M
            int r1 = r1.x
            int r1 = r1 - r2
        L_0x00e5:
            android.graphics.Point r3 = r0.L
            int r3 = r3.y
            goto L_0x00f9
        L_0x00ea:
            android.graphics.Point r1 = r0.L
            int r1 = r1.x
            goto L_0x00f4
        L_0x00ef:
            android.graphics.Point r1 = r0.M
            int r1 = r1.x
            int r1 = r1 - r2
        L_0x00f4:
            android.graphics.Point r3 = r0.M
            int r3 = r3.y
            int r3 = r3 - r4
        L_0x00f9:
            r0.a((int) r1, (int) r3, (int) r2, (int) r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.DocView.b(com.artifex.sonui.editor.DragHandle):void");
    }

    private void c(boolean z2) {
        a(this.F, z2);
    }

    private Point a(Point point) {
        Point point2 = new Point(point);
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        point2.offset(rect.left, rect.top);
        return point2;
    }

    private boolean c() {
        if (this.f3801b || this.y == null || this.i == null) {
            return false;
        }
        int i2 = 0;
        while (true) {
            SOBitmap[] sOBitmapArr = this.i;
            if (i2 >= sOBitmapArr.length) {
                return true;
            }
            SOBitmap sOBitmap = sOBitmapArr[i2];
            if (sOBitmap == null || sOBitmap.a() == null || this.i[i2].a().isRecycled()) {
                return false;
            }
            i2++;
        }
    }

    private DragHandle a(RelativeLayout relativeLayout, int i2) {
        DragHandle dragHandle = i2 == 7 ? new DragHandle(getContext(), R.layout.sodk_editor_drag_handle, i2) : i2 == 8 ? new DragHandle(getContext(), R.layout.sodk_editor_rotate_handle, i2) : new DragHandle(getContext(), R.layout.sodk_editor_resize_handle, i2);
        relativeLayout.addView(dragHandle);
        dragHandle.show(false);
        dragHandle.setDragHandleListener(this);
        return dragHandle;
    }

    private void a(float f2) {
        this.mScale *= f2;
        scaleChildren();
        scrollTo(getScrollX(), (int) (((float) getScrollY()) * f2));
        requestLayout();
    }

    private void a(int i2, int i3, int i4, int i5) {
        Rect screenRect = this.mSelectionStartPage.screenRect();
        Rect rect = new Rect(i2, i3, i2 + i4, i3 + i5);
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        rect.offset(iArr[0], iArr[1]);
        int i6 = rect.left;
        int i7 = screenRect.left;
        if (i6 < i7) {
            i2 += i7 - i6;
        }
        int i8 = rect.right;
        int i9 = screenRect.right;
        if (i8 > i9) {
            i2 -= i8 - i9;
        }
        int i10 = rect.top;
        int i11 = screenRect.top;
        if (i10 < i11) {
            i3 += i11 - i10;
        }
        int i12 = rect.bottom;
        int i13 = screenRect.bottom;
        if (i12 > i13) {
            i3 -= i12 - i13;
        }
        int i14 = i2 + i4;
        int i15 = i3 + i5;
        this.I.set(i2, i3, i14, i15);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.H.getLayoutParams();
        int height = i15 - getHeight();
        int i16 = height > 0 ? -height : 0;
        int width = i14 - getWidth();
        layoutParams.setMargins(i2, i3, width > 0 ? -width : 0, i16);
        layoutParams.width = i4;
        layoutParams.height = i5;
        this.H.setLayoutParams(layoutParams);
        this.H.invalidate();
        this.H.setVisibility(0);
    }

    private void a(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        }
        addViewInLayout(view, 0, layoutParams, true);
    }

    private void a(View view, Float f2) {
        ((DocPageView) view).setNewScale(f2.floatValue());
    }

    private void b(boolean z2) {
        a(this.B, z2);
        a(this.C, z2);
        a(this.D, z2);
        a(this.E, z2);
    }

    private void a(DragHandle dragHandle) {
        int i2 = (dragHandle.getPosition().x - this.O.x) + this.L.x;
        int i3 = (dragHandle.getPosition().y - this.O.y) + this.L.y;
        Point point = this.M;
        int i4 = point.x;
        Point point2 = this.L;
        a(i2, i3, i4 - point2.x, point.y - point2.y);
    }

    private void a(DragHandle dragHandle, DocPageView docPageView, int i2, int i3) {
        if (dragHandle != null) {
            Point pageToView = docPageView.pageToView(i2, i3);
            pageToView.offset(docPageView.getChildRect().left, docPageView.getChildRect().top);
            pageToView.offset(-getScrollX(), -getScrollY());
            dragHandle.measure(0, 0);
            pageToView.offset((-dragHandle.getMeasuredWidth()) / 2, (-dragHandle.getMeasuredHeight()) / 2);
            Point offsetCircleToEdge = dragHandle.offsetCircleToEdge();
            pageToView.offset(offsetCircleToEdge.x, offsetCircleToEdge.y);
            dragHandle.moveTo(pageToView.x, pageToView.y);
        }
    }

    private void a(DragHandle dragHandle, boolean z2) {
        if (dragHandle != null) {
            dragHandle.show(z2);
        }
    }

    private void a(boolean z2) {
        a(this.z, z2);
        a(this.A, z2);
    }
}
