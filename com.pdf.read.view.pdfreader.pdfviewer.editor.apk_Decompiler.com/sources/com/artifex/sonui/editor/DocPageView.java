package com.artifex.sonui.editor;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.artifex.solib.ConfigOptions;
import com.artifex.solib.SOBitmap;
import com.artifex.solib.SODoc;
import com.artifex.solib.SOHyperlink;
import com.artifex.solib.SOPage;
import com.artifex.solib.SOPageListener;
import com.artifex.solib.SORender;
import com.artifex.solib.SOSelectionLimits;
import com.artifex.solib.o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

public class DocPageView extends View implements SOPageListener, AnimatableView {
    private static Paint F;
    private final Rect A = new Rect();
    private boolean B = false;
    private boolean C = true;
    private Bitmap D = null;
    private Point E = null;
    private DocView G = null;
    private final Rect H = new Rect();
    Path a = null;

    /* renamed from: b  reason: collision with root package name */
    private SODoc f3797b;
    /* access modifiers changed from: private */
    public int c = -1;
    private SORender d = null;
    /* access modifiers changed from: private */
    public boolean e = false;
    private SODataLeakHandlers f;
    private final Rect g = new Rect();
    private final Rect h = new Rect();
    private final int[] i = new int[2];
    /* access modifiers changed from: private */
    public SOBitmap j = null;
    /* access modifiers changed from: private */
    public final Rect k = new Rect();
    /* access modifiers changed from: private */
    public float l;
    /* access modifiers changed from: private */
    public SOBitmap m = null;
    protected int mLayer = -2;
    protected SOPage mPage;
    protected Rect mPageRect = new Rect();
    protected PointF mRenderOrigin = new PointF();
    protected float mScale = 1.0f;
    protected Point mSize;
    protected double mZoom = 1.0d;
    /* access modifiers changed from: private */
    public final Rect n = new Rect();
    /* access modifiers changed from: private */
    public float o;
    /* access modifiers changed from: private */
    public int p = -1;
    private SOBitmap q = null;
    private final Rect r = new Rect();
    private float s;
    private int t = -1;
    private final Paint u;
    private final Rect v = new Rect();
    private final Rect w = new Rect();
    private final Paint x;
    private final Paint y;
    private final Paint z;

    public interface ExternalLinkListener {
        void handleExternalLink(int i, Rect rect);
    }

    public DocPageView(Context context, SODoc sODoc) {
        super(context);
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.f3797b = sODoc;
        this.u = new Paint();
        Paint paint = new Paint();
        this.x = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.t);
        Paint paint2 = new Paint();
        this.z = paint2;
        paint2.setColor(C3607eyd3OXAZgV.OooOo0(R.color.sodk_editor_page_border_color, getContext()));
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth((float) Utilities.convertDpToPixel(2.0f));
        Paint paint3 = new Paint();
        this.y = paint3;
        setSelectedBorderColor(C3607eyd3OXAZgV.OooOo0(R.color.sodk_editor_selected_page_border_color, getContext()));
        paint3.setStyle(style);
        paint3.setStrokeWidth((float) Utilities.convertDpToPixel((float) context.getResources().getInteger(R.integer.sodk_editor_selected_page_border_width)));
        if (F == null) {
            Paint paint4 = new Paint();
            F = paint4;
            paint4.setAntiAlias(true);
            F.setFilterBitmap(true);
            F.setDither(true);
        }
        getDataLeakHandlers();
    }

    /* access modifiers changed from: private */
    public int a(SOBitmap sOBitmap) {
        if (!this.C) {
            return 0;
        }
        if (sOBitmap == null || sOBitmap.b() == null || sOBitmap.a() == null || sOBitmap.a().isRecycled()) {
            return -1;
        }
        int i2 = sOBitmap.b().left + 5;
        int i3 = sOBitmap.b().top + 5;
        int i4 = sOBitmap.b().right - 5;
        int i5 = sOBitmap.b().bottom - 5;
        return a(new int[]{sOBitmap.a().getPixel(i2, i3), sOBitmap.a().getPixel(i4, i3), sOBitmap.a().getPixel(i2, i5), sOBitmap.a().getPixel(i4, i5)});
    }

    private boolean b() {
        DocView docView = getDocView();
        return docView != null && docView.pagesShowing();
    }

    private void getDataLeakHandlers() {
        try {
            SODataLeakHandlers dataLeakHandlers = Utilities.getDataLeakHandlers();
            this.f = dataLeakHandlers;
            if (dataLeakHandlers == null) {
                Log.e(getClass().getSimpleName(), "dataLeakHandlers == null");
            }
        } catch (ExceptionInInitializerError unused) {
            Log.e("DocPageView", "getDataLeakHandlers() experienced unexpected exception [ExceptionInInitializerError]");
        } catch (LinkageError unused2) {
            Log.e("DocPageView", "getDataLeakHandlers() experienced unexpected exception [LinkageError]");
        } catch (SecurityException unused3) {
            Log.e("DocPageView", "getDataLeakHandlers() experienced unexpected exception [SecurityException]");
        }
    }

    public boolean canDoubleTap(int i2, int i3) {
        return true;
    }

    public void changePage(int i2) {
        if (!isFinished() && this.C && this.f3797b != null) {
            if (i2 != this.c || this.mPage == null) {
                this.c = i2;
                dropPage();
                SOPage page = this.f3797b.getPage(this.c, this);
                this.mPage = page;
                this.f3797b.a(page);
            }
        }
    }

    public void clearContent() {
        this.q = null;
        invalidate();
    }

    public void dropPage() {
        SOPage sOPage = this.mPage;
        if (sOPage != null) {
            this.f3797b.b(sOPage);
            this.mPage.m();
        }
        this.mPage = null;
    }

    public void endRenderPass() {
        this.q = this.m;
        this.r.set(this.n);
        this.s = this.o;
        this.t = this.p;
    }

    public void finish() {
        this.e = true;
        stopRender();
        SOPage sOPage = this.mPage;
        if (sOPage != null) {
            sOPage.n();
            this.mPage = null;
        }
        this.q = null;
        this.m = null;
        this.j = null;
        this.f3797b = null;
    }

    public Rect getChildRect() {
        return this.H;
    }

    public Path getClipPath() {
        return this.a;
    }

    public SODoc getDoc() {
        return this.f3797b;
    }

    public DocView getDocView() {
        return this.G;
    }

    public double getFactor() {
        double d2 = this.mZoom;
        double d3 = (double) this.mScale;
        Double.isNaN(d3);
        return C2371HISPj7KHQ7.HISPj7KHQ7(d3, d3, d2, d3);
    }

    public float[] getHorizontalRuler() {
        if (this.e) {
            return null;
        }
        return this.mPage.getHorizontalRuler();
    }

    public SOPage getPage() {
        return this.mPage;
    }

    public int getPageNumber() {
        return this.c;
    }

    public int getReflowWidth() {
        return this.mPage.sizeAtZoom(1.0d).x;
    }

    public SOSelectionLimits getSelectionLimits() {
        SOPage sOPage = this.mPage;
        if (sOPage == null) {
            return null;
        }
        return sOPage.selectionLimits();
    }

    public Point getSize() {
        return this.mSize;
    }

    public int getUnscaledHeight() {
        return (a() ? this.mPage.sizeAtZoom(this.mZoom) : this.mSize).y;
    }

    public int getUnscaledWidth() {
        return (a() ? this.mPage.sizeAtZoom(this.mZoom) : this.mSize).x;
    }

    public float[] getVerticalRuler() {
        if (this.e) {
            return null;
        }
        return this.mPage.getVerticalRuler();
    }

    public double getZoomScale() {
        double d2 = this.mZoom;
        double d3 = (double) this.mScale;
        Double.isNaN(d3);
        return C2371HISPj7KHQ7.HISPj7KHQ7(d3, d3, d2, d3);
    }

    public boolean handleFullscreenTap(int i2, int i3) {
        return tryHyperlink(new Point(i2, i3), (ExternalLinkListener) null);
    }

    public boolean isCurrent() {
        return this.B;
    }

    public boolean isFinished() {
        return this.e;
    }

    public boolean isValid() {
        return this.C;
    }

    public void onDoubleTap(int i2, int i3) {
        Point screenToPage = screenToPage(i2, i3);
        this.mPage.select(2, (double) screenToPage.x, (double) screenToPage.y);
        NUIDocView.currentNUIDocView().showUI(true);
    }

    public void onDraw(@NonNull Canvas canvas) {
        Rect rect;
        Paint paint;
        Rect rect2;
        if (!this.e && isShown() && this.mPage != null) {
            Bitmap bitmap = this.D;
            if (bitmap != null) {
                Rect rect3 = new Rect(0, 0, bitmap.getWidth(), this.D.getHeight());
                Point screenSize = Utilities.getScreenSize(getContext());
                Point point = this.E;
                if (point == null || (point.x == screenSize.x && point.y == screenSize.y)) {
                    rect = this.r;
                } else {
                    rect = new Rect();
                    getLocalVisibleRect(rect);
                }
                canvas.drawBitmap(this.D, rect3, rect, this.u);
            } else if (this.C) {
                this.x.setColor(this.t);
                Rect rect4 = new Rect();
                getLocalVisibleRect(rect4);
                canvas.drawRect(rect4, this.x);
                if (this.a != null) {
                    canvas.save();
                }
                SOBitmap sOBitmap = this.q;
                if (sOBitmap != null && !sOBitmap.a().isRecycled()) {
                    this.v.set(sOBitmap.b());
                    this.w.set(this.r);
                    float f2 = this.s;
                    float f3 = this.mScale;
                    if (f2 != f3) {
                        Rect rect5 = this.w;
                        rect5.left = (int) ((f3 / f2) * ((float) rect5.left));
                        rect5.top = (int) ((f3 / f2) * ((float) rect5.top));
                        rect5.right = (int) ((f3 / f2) * ((float) rect5.right));
                        rect5.bottom = (int) ((f3 / f2) * ((float) rect5.bottom));
                    }
                    Path path = this.a;
                    if (path != null) {
                        canvas.clipPath(path);
                    }
                    canvas.drawBitmap(sOBitmap.a(), this.v, this.w, this.u);
                    this.A.set(0, 0, getWidth(), getHeight());
                    if (this.B) {
                        rect2 = this.A;
                        paint = this.y;
                    } else {
                        rect2 = this.A;
                        paint = this.z;
                    }
                    canvas.drawRect(rect2, paint);
                    if (this.a != null) {
                        canvas.restore();
                    }
                }
            }
        }
    }

    public void onFullscreen(boolean z2) {
    }

    public void onReflowScale(DocPageView docPageView) {
        this.mZoom = docPageView.mZoom;
        this.mScale = docPageView.mScale;
        Point point = this.mSize;
        Point point2 = docPageView.mSize;
        point.x = point2.x;
        point.y = point2.y;
        requestLayout();
    }

    public boolean onSingleTap(int i2, int i3, boolean z2, ExternalLinkListener externalLinkListener) {
        Point screenToPage = screenToPage(i2, i3);
        if (tryHyperlink(screenToPage, externalLinkListener)) {
            return true;
        }
        if (!z2) {
            return false;
        }
        getDoc().clearSelection();
        this.mPage.select(3, (double) screenToPage.x, (double) screenToPage.y);
        return false;
    }

    public Point pageToScreen(Point point) {
        double factor = getFactor();
        double d2 = (double) point.x;
        Double.isNaN(d2);
        double d3 = factor;
        int HISPj7KHQ7 = (int) C2371HISPj7KHQ7.HISPj7KHQ7(d2, d2, d2, d3);
        double d4 = (double) point.y;
        Double.isNaN(d4);
        int HISPj7KHQ72 = (int) C2371HISPj7KHQ7.HISPj7KHQ7(d4, d4, d4, d3);
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        return new Point(HISPj7KHQ7 + iArr[0], HISPj7KHQ72 + iArr[1]);
    }

    public int pageToView(int i2) {
        double factor = getFactor();
        double d2 = (double) i2;
        Double.isNaN(d2);
        return (int) C2371HISPj7KHQ7.HISPj7KHQ7(d2, d2, d2, factor);
    }

    public void render(SOBitmap sOBitmap, o oVar) {
        try {
            if (!this.e) {
                Rect rect = new Rect();
                if (!getLocalVisibleRect(rect)) {
                    oVar.a(0);
                    return;
                }
                Rect rect2 = new Rect();
                if (!getGlobalVisibleRect(rect2)) {
                    oVar.a(0);
                } else {
                    a(sOBitmap, oVar, rect, rect2);
                }
            }
        } catch (Exception e2) {
            Log.e("render", "render_Exception: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    public void resize(int i2, int i3) {
        SOPage sOPage = this.mPage;
        if (sOPage != null) {
            PointF zoomToFitRect = sOPage.zoomToFitRect(i2, i3);
            double max = (double) Math.max(zoomToFitRect.x, zoomToFitRect.y);
            this.mZoom = max;
            this.mSize = this.mPage.sizeAtZoom(max);
        }
    }

    public Rect screenRect() {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        Rect rect = new Rect();
        int i2 = iArr[0];
        rect.set(i2, iArr[1], getChildRect().width() + i2, getChildRect().height() + iArr[1]);
        return rect;
    }

    public Point screenToPage(int i2, int i3) {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        int[] screenToWindow = Utilities.screenToWindow(iArr, getContext());
        int i4 = screenToWindow[0];
        int i5 = screenToWindow[1];
        double factor = getFactor();
        double d2 = (double) (i2 - i4);
        Double.isNaN(d2);
        Double.isNaN(d2);
        Double.isNaN(d2);
        double d3 = (double) (i3 - i5);
        Double.isNaN(d3);
        Double.isNaN(d3);
        Double.isNaN(d3);
        return new Point((int) (d2 / factor), (int) (d3 / factor));
    }

    public void selectTopLeft() {
        this.mPage.select(2, 0.0d, 0.0d);
    }

    public SOSelectionLimits selectionLimits() {
        if (this.e) {
            return null;
        }
        return this.mPage.selectionLimits();
    }

    public void setCaret(int i2, int i3) {
        Point screenToPage = screenToPage(i2, i3);
        SOHyperlink objectAtPoint = this.mPage.objectAtPoint((float) screenToPage.x, (float) screenToPage.y);
        if ((objectAtPoint == null || objectAtPoint.url == null) && objectAtPoint.pageNum == -1) {
            this.mPage.select(3, (double) screenToPage.x, (double) screenToPage.y);
        }
    }

    public void setChildRect(Rect rect) {
        this.H.set(rect);
    }

    public void setClipPath(Path path) {
        this.a = path;
    }

    public void setCurrent(boolean z2) {
        if (z2 != this.B) {
            this.B = z2;
            invalidate();
        }
    }

    public void setDocView(DocView docView) {
        this.G = docView;
    }

    public void setLayer(int i2) {
        this.mLayer = i2;
    }

    public void setNewScale(float f2) {
        this.mScale = f2;
    }

    public void setOrigin() {
        PointF pointF = this.mRenderOrigin;
        Rect rect = this.h;
        pointF.set((float) (-rect.left), (float) (-rect.top));
    }

    public void setPageRect() {
        getLocationOnScreen(this.i);
        Rect rect = this.mPageRect;
        int[] iArr = this.i;
        int i2 = iArr[0];
        rect.set(i2, iArr[1], getChildRect().width() + i2, getChildRect().height() + this.i[1]);
        Rect rect2 = this.mPageRect;
        int i3 = NUIDocView.OVERSIZE_MARGIN;
        rect2.offset(i3, i3);
    }

    public void setSelectedBorderColor(int i2) {
        this.y.setColor(i2);
    }

    public void setSelectionEnd(Point point) {
        Point screenToPage = screenToPage(point);
        this.mPage.a(1, new PointF((float) screenToPage.x, (float) screenToPage.y));
    }

    public void setSelectionStart(Point point) {
        Point screenToPage = screenToPage(point);
        this.mPage.a(0, new PointF((float) screenToPage.x, (float) screenToPage.y));
    }

    public void setValid(boolean z2) {
        SOBitmap sOBitmap;
        if (z2 != this.C) {
            this.C = z2;
            if (!z2) {
                if (isShown() && (sOBitmap = this.q) != null && !sOBitmap.a().isRecycled()) {
                    this.E = Utilities.getScreenSize(getContext());
                    int c2 = this.q.c() / 2;
                    int d2 = this.q.d() / 2;
                    Rect rect = new Rect(0, 0, c2, d2);
                    this.D = Bitmap.createBitmap(c2, d2, Bitmap.Config.ARGB_8888);
                    new Canvas(this.D).drawBitmap(this.q.a(), this.q.b(), rect, F);
                }
                this.q = null;
                this.m = null;
                this.j = null;
            } else {
                Bitmap bitmap = this.D;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.D = null;
            }
            invalidate();
        }
    }

    public void setupPage(int i2, int i3, int i4) {
        if (!isFinished() && this.C) {
            changePage(i2);
            resize(i3, 1);
        }
    }

    public boolean sizeViewToPage() {
        Point point;
        SOPage sOPage = this.mPage;
        if (sOPage == null || (point = this.mSize) == null) {
            return false;
        }
        int i2 = point.x;
        int i3 = point.y;
        Point sizeAtZoom = sOPage.sizeAtZoom(this.mZoom);
        this.mSize = sizeAtZoom;
        if (sizeAtZoom == null) {
            return false;
        }
        return (sizeAtZoom.x == i2 && sizeAtZoom.y == i3) ? false : true;
    }

    public void startRenderPass() {
    }

    public void stopRender() {
        SORender sORender = this.d;
        if (sORender != null) {
            sORender.abort();
            this.d.destroy();
            this.d = null;
        }
    }

    public boolean tryHyperlink(Point point, ExternalLinkListener externalLinkListener) {
        SODataLeakHandlers sODataLeakHandlers;
        SOHyperlink objectAtPoint = this.mPage.objectAtPoint((float) point.x, (float) point.y);
        if (objectAtPoint == null) {
            return false;
        }
        if (objectAtPoint.url != null) {
            if (ConfigOptions.a().o() && (sODataLeakHandlers = this.f) != null) {
                try {
                    sODataLeakHandlers.launchUrlHandler(objectAtPoint.url);
                } catch (UnsupportedOperationException unused) {
                    String simpleName = getClass().getSimpleName();
                    Log.e(simpleName, "tryHyperlink: " + this.e);
                }
            }
            return true;
        }
        int i2 = objectAtPoint.pageNum;
        if (i2 == -1) {
            return false;
        }
        if (externalLinkListener != null) {
            externalLinkListener.handleExternalLink(i2, objectAtPoint.bbox);
        }
        return true;
    }

    public void update(RectF rectF) {
        if (!this.e && isShown()) {
            ((Activity) getContext()).runOnUiThread(new Runnable() {
                public void run() {
                    NUIDocView currentNUIDocView = NUIDocView.currentNUIDocView();
                    if (currentNUIDocView != null) {
                        currentNUIDocView.triggerRender();
                    }
                }
            });
        }
    }

    public int viewToPage(int i2) {
        double factor = getFactor();
        double d2 = (double) i2;
        Double.isNaN(d2);
        Double.isNaN(d2);
        Double.isNaN(d2);
        return (int) (d2 / factor);
    }

    public Point viewToPage(int i2, int i3) {
        double factor = getFactor();
        double d2 = (double) i2;
        Double.isNaN(d2);
        Double.isNaN(d2);
        Double.isNaN(d2);
        int i4 = (int) (d2 / factor);
        double d3 = (double) i3;
        Double.isNaN(d3);
        Double.isNaN(d3);
        Double.isNaN(d3);
        return new Point(i4, (int) (d3 / factor));
    }

    public Point pageToView(int i2, int i3) {
        return new Point(pageToView(i2), pageToView(i3));
    }

    public Rect pageToView(RectF rectF) {
        double factor = getFactor();
        Rect rect = new Rect();
        double d2 = (double) rectF.left;
        Double.isNaN(d2);
        double d3 = factor;
        rect.left = (int) Math.round(C2371HISPj7KHQ7.HISPj7KHQ7(d2, d2, d2, d3));
        double d4 = (double) rectF.top;
        Double.isNaN(d4);
        rect.top = (int) Math.round(C2371HISPj7KHQ7.HISPj7KHQ7(d4, d4, d4, d3));
        double d5 = (double) rectF.right;
        Double.isNaN(d5);
        rect.right = (int) Math.round(C2371HISPj7KHQ7.HISPj7KHQ7(d5, d5, d5, d3));
        double d6 = (double) rectF.bottom;
        Double.isNaN(d6);
        rect.bottom = (int) Math.round(C2371HISPj7KHQ7.HISPj7KHQ7(d6, d6, d6, d3));
        return rect;
    }

    private int a(int[] iArr) {
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 : iArr) {
            i3 += (i6 >> 16) & 255;
            i4 += (i6 >> 8) & 255;
            i5 += i6 & 255;
            i2 += i6 >>> 24;
        }
        return Color.argb(i2 / iArr.length, i3 / iArr.length, i4 / iArr.length, i5 / iArr.length);
    }

    private Point a(float f2, float f3) {
        return screenToPage((int) f2, (int) f3);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x00ac A[Catch:{ Exception -> 0x0079 }] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x00bd A[Catch:{ Exception -> 0x0079 }] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00da A[Catch:{ Exception -> 0x0079 }] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00ed A[Catch:{ Exception -> 0x0079 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(com.artifex.solib.SOBitmap r21, com.artifex.solib.o r22, android.graphics.Rect r23, android.graphics.Rect r24) {
        /*
            r20 = this;
            r1 = r20
            android.graphics.Rect r0 = r1.g     // Catch:{ Exception -> 0x0079 }
            r2 = r24
            r0.set(r2)     // Catch:{ Exception -> 0x0079 }
            android.graphics.Rect r0 = r1.g     // Catch:{ Exception -> 0x0079 }
            int r2 = com.artifex.sonui.editor.NUIDocView.OVERSIZE_MARGIN     // Catch:{ Exception -> 0x0079 }
            r0.offset(r2, r2)     // Catch:{ Exception -> 0x0079 }
            android.graphics.Rect r0 = r1.h     // Catch:{ Exception -> 0x0079 }
            r2 = r23
            r0.set(r2)     // Catch:{ Exception -> 0x0079 }
            r20.setPageRect()     // Catch:{ Exception -> 0x0079 }
            android.graphics.Rect r0 = r1.g     // Catch:{ Exception -> 0x0079 }
            int r0 = r0.top     // Catch:{ Exception -> 0x0079 }
            android.graphics.Rect r2 = r1.mPageRect     // Catch:{ Exception -> 0x0079 }
            int r2 = r2.top     // Catch:{ Exception -> 0x0079 }
            int r0 = r0 - r2
            r2 = 0
            int r0 = java.lang.Math.max(r0, r2)     // Catch:{ Exception -> 0x0079 }
            int r3 = com.artifex.sonui.editor.NUIDocView.OVERSIZE_MARGIN     // Catch:{ Exception -> 0x0079 }
            int r0 = java.lang.Math.min(r0, r3)     // Catch:{ Exception -> 0x0079 }
            android.graphics.Rect r3 = r1.mPageRect     // Catch:{ Exception -> 0x0079 }
            int r3 = r3.bottom     // Catch:{ Exception -> 0x0079 }
            android.graphics.Rect r4 = r1.g     // Catch:{ Exception -> 0x0079 }
            int r4 = r4.bottom     // Catch:{ Exception -> 0x0079 }
            int r3 = r3 - r4
            int r3 = java.lang.Math.max(r3, r2)     // Catch:{ Exception -> 0x0079 }
            int r4 = com.artifex.sonui.editor.NUIDocView.OVERSIZE_MARGIN     // Catch:{ Exception -> 0x0079 }
            int r3 = java.lang.Math.min(r3, r4)     // Catch:{ Exception -> 0x0079 }
            android.graphics.Rect r4 = r1.g     // Catch:{ Exception -> 0x0079 }
            int r4 = r4.left     // Catch:{ Exception -> 0x0079 }
            android.graphics.Rect r5 = r1.mPageRect     // Catch:{ Exception -> 0x0079 }
            int r5 = r5.left     // Catch:{ Exception -> 0x0079 }
            int r4 = r4 - r5
            int r4 = java.lang.Math.max(r4, r2)     // Catch:{ Exception -> 0x0079 }
            int r5 = com.artifex.sonui.editor.NUIDocView.OVERSIZE_MARGIN     // Catch:{ Exception -> 0x0079 }
            int r4 = java.lang.Math.min(r4, r5)     // Catch:{ Exception -> 0x0079 }
            android.graphics.Rect r5 = r1.mPageRect     // Catch:{ Exception -> 0x0079 }
            int r5 = r5.right     // Catch:{ Exception -> 0x0079 }
            android.graphics.Rect r6 = r1.g     // Catch:{ Exception -> 0x0079 }
            int r6 = r6.right     // Catch:{ Exception -> 0x0079 }
            int r5 = r5 - r6
            int r5 = java.lang.Math.max(r5, r2)     // Catch:{ Exception -> 0x0079 }
            int r6 = com.artifex.sonui.editor.NUIDocView.OVERSIZE_MARGIN     // Catch:{ Exception -> 0x0079 }
            int r5 = java.lang.Math.min(r5, r6)     // Catch:{ Exception -> 0x0079 }
            boolean r6 = r20.b()     // Catch:{ Exception -> 0x0079 }
            if (r6 == 0) goto L_0x0077
            android.view.ViewParent r6 = r20.getParent()     // Catch:{ Exception -> 0x0079 }
            boolean r6 = r6 instanceof com.artifex.sonui.editor.DocListPagesView     // Catch:{ Exception -> 0x0079 }
            if (r6 == 0) goto L_0x0076
            goto L_0x007c
        L_0x0076:
            r5 = r2
        L_0x0077:
            r2 = r4
            goto L_0x007c
        L_0x0079:
            r0 = move-exception
            goto L_0x015a
        L_0x007c:
            android.graphics.Rect r4 = r1.g     // Catch:{ Exception -> 0x0079 }
            int r6 = r4.top     // Catch:{ Exception -> 0x0079 }
            int r6 = r6 - r0
            r4.top = r6     // Catch:{ Exception -> 0x0079 }
            int r6 = r4.bottom     // Catch:{ Exception -> 0x0079 }
            int r6 = r6 + r3
            r4.bottom = r6     // Catch:{ Exception -> 0x0079 }
            int r6 = r4.left     // Catch:{ Exception -> 0x0079 }
            int r6 = r6 - r2
            r4.left = r6     // Catch:{ Exception -> 0x0079 }
            int r6 = r4.right     // Catch:{ Exception -> 0x0079 }
            int r6 = r6 + r5
            r4.right = r6     // Catch:{ Exception -> 0x0079 }
            android.graphics.Rect r6 = r1.h     // Catch:{ Exception -> 0x0079 }
            int r7 = r6.top     // Catch:{ Exception -> 0x0079 }
            int r7 = r7 - r0
            r6.top = r7     // Catch:{ Exception -> 0x0079 }
            int r0 = r6.bottom     // Catch:{ Exception -> 0x0079 }
            int r0 = r0 + r3
            r6.bottom = r0     // Catch:{ Exception -> 0x0079 }
            int r0 = r6.left     // Catch:{ Exception -> 0x0079 }
            int r0 = r0 - r2
            r6.left = r0     // Catch:{ Exception -> 0x0079 }
            int r0 = r6.right     // Catch:{ Exception -> 0x0079 }
            int r0 = r0 + r5
            r6.right = r0     // Catch:{ Exception -> 0x0079 }
            int r0 = r4.left     // Catch:{ Exception -> 0x0079 }
            if (r0 >= 0) goto L_0x00b5
            int r2 = -r0
            int r0 = r0 + r2
            r4.left = r0     // Catch:{ Exception -> 0x0079 }
            int r0 = r6.left     // Catch:{ Exception -> 0x0079 }
            int r0 = r0 + r2
            r6.left = r0     // Catch:{ Exception -> 0x0079 }
        L_0x00b5:
            int r0 = r4.right     // Catch:{ Exception -> 0x0079 }
            int r2 = r21.c()     // Catch:{ Exception -> 0x0079 }
            if (r0 <= r2) goto L_0x00d4
            android.graphics.Rect r0 = r1.g     // Catch:{ Exception -> 0x0079 }
            int r0 = r0.right     // Catch:{ Exception -> 0x0079 }
            int r2 = r21.c()     // Catch:{ Exception -> 0x0079 }
            int r0 = r0 - r2
            android.graphics.Rect r2 = r1.g     // Catch:{ Exception -> 0x0079 }
            int r3 = r2.right     // Catch:{ Exception -> 0x0079 }
            int r3 = r3 - r0
            r2.right = r3     // Catch:{ Exception -> 0x0079 }
            android.graphics.Rect r2 = r1.h     // Catch:{ Exception -> 0x0079 }
            int r3 = r2.right     // Catch:{ Exception -> 0x0079 }
            int r3 = r3 - r0
            r2.right = r3     // Catch:{ Exception -> 0x0079 }
        L_0x00d4:
            android.graphics.Rect r0 = r1.g     // Catch:{ Exception -> 0x0079 }
            int r2 = r0.top     // Catch:{ Exception -> 0x0079 }
            if (r2 >= 0) goto L_0x00e5
            int r3 = -r2
            int r2 = r2 + r3
            r0.top = r2     // Catch:{ Exception -> 0x0079 }
            android.graphics.Rect r2 = r1.h     // Catch:{ Exception -> 0x0079 }
            int r4 = r2.top     // Catch:{ Exception -> 0x0079 }
            int r4 = r4 + r3
            r2.top = r4     // Catch:{ Exception -> 0x0079 }
        L_0x00e5:
            int r0 = r0.bottom     // Catch:{ Exception -> 0x0079 }
            int r2 = r21.d()     // Catch:{ Exception -> 0x0079 }
            if (r0 <= r2) goto L_0x0104
            android.graphics.Rect r0 = r1.g     // Catch:{ Exception -> 0x0079 }
            int r0 = r0.bottom     // Catch:{ Exception -> 0x0079 }
            int r2 = r21.d()     // Catch:{ Exception -> 0x0079 }
            int r0 = r0 - r2
            android.graphics.Rect r2 = r1.g     // Catch:{ Exception -> 0x0079 }
            int r3 = r2.bottom     // Catch:{ Exception -> 0x0079 }
            int r3 = r3 - r0
            r2.bottom = r3     // Catch:{ Exception -> 0x0079 }
            android.graphics.Rect r2 = r1.h     // Catch:{ Exception -> 0x0079 }
            int r3 = r2.bottom     // Catch:{ Exception -> 0x0079 }
            int r3 = r3 - r0
            r2.bottom = r3     // Catch:{ Exception -> 0x0079 }
        L_0x0104:
            android.graphics.Rect r0 = r1.k     // Catch:{ Exception -> 0x0079 }
            android.graphics.Rect r2 = r1.h     // Catch:{ Exception -> 0x0079 }
            r0.set(r2)     // Catch:{ Exception -> 0x0079 }
            float r0 = r1.mScale     // Catch:{ Exception -> 0x0079 }
            r1.l = r0     // Catch:{ Exception -> 0x0079 }
            com.artifex.solib.SOBitmap r0 = new com.artifex.solib.SOBitmap     // Catch:{ Exception -> 0x0079 }
            android.graphics.Rect r2 = r1.g     // Catch:{ Exception -> 0x0079 }
            int r4 = r2.left     // Catch:{ Exception -> 0x0079 }
            int r5 = r2.top     // Catch:{ Exception -> 0x0079 }
            int r6 = r2.right     // Catch:{ Exception -> 0x0079 }
            int r7 = r2.bottom     // Catch:{ Exception -> 0x0079 }
            r2 = r0
            r3 = r21
            r2.<init>(r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x0079 }
            r1.j = r0     // Catch:{ Exception -> 0x0079 }
            r20.setOrigin()     // Catch:{ Exception -> 0x0079 }
            com.artifex.solib.SOPage r8 = r1.mPage     // Catch:{ Exception -> 0x0079 }
            int r9 = r1.mLayer     // Catch:{ Exception -> 0x0079 }
            float r0 = r1.mScale     // Catch:{ Exception -> 0x0079 }
            double r2 = (double) r0     // Catch:{ Exception -> 0x0079 }
            double r4 = r1.mZoom     // Catch:{ Exception -> 0x0079 }
            java.lang.Double.isNaN(r2)     // Catch:{ Exception -> 0x0079 }
            java.lang.Double.isNaN(r2)     // Catch:{ Exception -> 0x0079 }
            java.lang.Double.isNaN(r2)     // Catch:{ Exception -> 0x0079 }
            double r10 = r2 * r4
            android.graphics.PointF r0 = r1.mRenderOrigin     // Catch:{ Exception -> 0x0079 }
            float r2 = r0.x     // Catch:{ Exception -> 0x0079 }
            double r12 = (double) r2     // Catch:{ Exception -> 0x0079 }
            float r0 = r0.y     // Catch:{ Exception -> 0x0079 }
            double r14 = (double) r0     // Catch:{ Exception -> 0x0079 }
            com.artifex.solib.SOBitmap r0 = r1.j     // Catch:{ Exception -> 0x0079 }
            com.artifex.sonui.editor.DocPageView$1 r2 = new com.artifex.sonui.editor.DocPageView$1     // Catch:{ Exception -> 0x0079 }
            r3 = r22
            r2.<init>(r3)     // Catch:{ Exception -> 0x0079 }
            r19 = 1
            r17 = 0
            r16 = r0
            r18 = r2
            com.artifex.solib.SORender r0 = r8.a(r9, r10, r12, r14, r16, r17, r18, r19)     // Catch:{ Exception -> 0x0079 }
            r1.d = r0     // Catch:{ Exception -> 0x0079 }
            goto L_0x015d
        L_0x015a:
            r0.printStackTrace()
        L_0x015d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.DocPageView.a(com.artifex.solib.SOBitmap, com.artifex.solib.o, android.graphics.Rect, android.graphics.Rect):void");
    }

    public Point screenToPage(Point point) {
        return screenToPage(point.x, point.y);
    }

    public Rect pageToScreen(RectF rectF) {
        double factor = getFactor();
        double d2 = (double) rectF.left;
        Double.isNaN(d2);
        double d3 = factor;
        int HISPj7KHQ7 = (int) C2371HISPj7KHQ7.HISPj7KHQ7(d2, d2, d2, d3);
        double d4 = (double) rectF.top;
        Double.isNaN(d4);
        int HISPj7KHQ72 = (int) C2371HISPj7KHQ7.HISPj7KHQ7(d4, d4, d4, d3);
        double d5 = (double) rectF.right;
        Double.isNaN(d5);
        int HISPj7KHQ73 = (int) C2371HISPj7KHQ7.HISPj7KHQ7(d5, d5, d5, d3);
        double d6 = (double) rectF.bottom;
        Double.isNaN(d6);
        int HISPj7KHQ74 = (int) C2371HISPj7KHQ7.HISPj7KHQ7(d6, d6, d6, d3);
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        int i2 = iArr[0];
        int i3 = iArr[1];
        return new Rect(HISPj7KHQ7 + i2, HISPj7KHQ72 + i3, HISPj7KHQ73 + i2, HISPj7KHQ74 + i3);
    }

    public PointF screenToPage(PointF pointF) {
        return new PointF(a(pointF.x, pointF.y));
    }

    public void pageToView(PointF pointF, PointF pointF2) {
        float factor = (float) getFactor();
        pointF2.set(pointF.x * factor, pointF.y * factor);
    }

    public void pageToView(Rect rect, Rect rect2) {
        double factor = getFactor();
        double d2 = (double) rect.left;
        Double.isNaN(d2);
        double d3 = factor;
        int HISPj7KHQ7 = (int) C2371HISPj7KHQ7.HISPj7KHQ7(d2, d2, d2, d3);
        double d4 = (double) rect.top;
        Double.isNaN(d4);
        int HISPj7KHQ72 = (int) C2371HISPj7KHQ7.HISPj7KHQ7(d4, d4, d4, d3);
        double d5 = (double) rect.right;
        Double.isNaN(d5);
        double d6 = (double) rect.bottom;
        Double.isNaN(d6);
        rect2.set(HISPj7KHQ7, HISPj7KHQ72, (int) C2371HISPj7KHQ7.HISPj7KHQ7(d5, d5, d5, d3), (int) C2371HISPj7KHQ7.HISPj7KHQ7(d6, d6, d6, d3));
    }

    private boolean a() {
        DocView docView = getDocView();
        return docView != null && docView.getReflowMode();
    }
}
