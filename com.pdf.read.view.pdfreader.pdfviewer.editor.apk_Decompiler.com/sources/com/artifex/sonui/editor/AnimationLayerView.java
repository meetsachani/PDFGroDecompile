package com.artifex.sonui.editor;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.artifex.solib.SOBitmap;
import com.artifex.solib.SODoc;
import com.artifex.solib.SOPage;
import com.artifex.solib.SORender;
import com.artifex.solib.o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class AnimationLayerView extends View implements AnimatableView, SlideShowConductorView {
    private static Paint E;
    private final Paint A;
    private boolean B = true;
    private Bitmap C = null;
    private Point D = null;
    Path a = null;

    /* renamed from: b  reason: collision with root package name */
    private SODoc f3774b;
    /* access modifiers changed from: private */
    public LayerBitmapManager c;
    private int d;
    private int e;
    private SOBitmap f = null;
    /* access modifiers changed from: private */
    public SOBitmap g = null;
    /* access modifiers changed from: private */
    public SOBitmap h = null;
    private SORender i = null;
    /* access modifiers changed from: private */
    public boolean j = false;
    private Rect k;
    private final PointF l;
    /* access modifiers changed from: private */
    public SOBitmap m = null;
    public final int mLayerId;
    protected SOPage mPage;
    protected PointF mPosition;
    protected Point mSize;
    protected double mZoomScale = 1.0d;
    /* access modifiers changed from: private */
    public final Rect n = new Rect();
    /* access modifiers changed from: private */
    public double o;
    /* access modifiers changed from: private */
    public SOBitmap p = null;
    /* access modifiers changed from: private */
    public final Rect q = new Rect();
    /* access modifiers changed from: private */
    public double r;
    private SOBitmap s = null;
    private final Rect t = new Rect();
    private double u;
    private int v = 0;
    private final Paint w;
    private ColorMatrix x = new ColorMatrix();
    private final Rect y = new Rect();
    private final Rect z = new Rect();

    public class a implements o {
        final o a;
        private int c;
        private int d;
        private int e = 0;
        private int f = 0;

        public a(int i, int i2, o oVar) {
            this.c = i;
            this.d = i2;
            this.a = oVar;
        }

        public void a() {
            AnimationLayerView.this.a(this.e, this.f, (o) this);
        }

        public void a(int i) {
            if (i != 0) {
                AnimationLayerView.this.clearContent();
                this.a.a(i);
                return;
            }
            int i2 = this.e + 1;
            this.e = i2;
            if (i2 == this.c) {
                this.f++;
                this.e = 0;
            }
            int i3 = this.f;
            if (i3 == this.d) {
                AnimationLayerView animationLayerView = AnimationLayerView.this;
                SOBitmap unused = animationLayerView.p = animationLayerView.m;
                AnimationLayerView.this.q.set(AnimationLayerView.this.n);
                AnimationLayerView animationLayerView2 = AnimationLayerView.this;
                double unused2 = animationLayerView2.r = animationLayerView2.o;
                this.a.a(i);
                return;
            }
            AnimationLayerView.this.a(this.e, i3, (o) this);
        }
    }

    public AnimationLayerView(Context context, SODoc sODoc, SOPage sOPage, int i2, PointF pointF, RectF rectF, LayerBitmapManager layerBitmapManager) {
        super(context);
        if (sODoc == null || sOPage == null || pointF == null || rectF == null || layerBitmapManager == null) {
            throw new IllegalArgumentException("Constructor parameter(s) unexpectedly null");
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        this.f3774b = sODoc;
        this.mPage = sOPage;
        this.mLayerId = i2;
        this.c = layerBitmapManager;
        this.w = new Paint();
        Paint paint = new Paint();
        this.A = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.v);
        if (E == null) {
            Paint paint2 = new Paint();
            E = paint2;
            paint2.setAntiAlias(true);
            E.setFilterBitmap(true);
            E.setDither(true);
        }
        this.k = new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        this.l = pointF;
        Point point = new Point((int) rectF.width(), (int) rectF.height());
        this.mSize = point;
        layoutParams.width = point.x;
        layoutParams.height = point.y;
        setLayoutParams(layoutParams);
        PointF pointF2 = new PointF(-pointF.x, -pointF.y);
        this.mPosition = pointF2;
        setX(pointF2.x);
        setY(this.mPosition.y);
    }

    public void applyColorAdjustmentMatrix(ColorMatrix colorMatrix) {
        ColorMatrix colorMatrix2 = new ColorMatrix(this.x);
        colorMatrix2.postConcat(colorMatrix);
        this.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
    }

    public void begin() {
    }

    public void clearContent() {
        this.s = null;
        invalidate();
    }

    public void commit() {
    }

    public void concatColorAdjustmentMatrix(ColorMatrix colorMatrix) {
        this.x.postConcat(colorMatrix);
        this.w.setColorFilter(new ColorMatrixColorFilter(this.x));
    }

    public void dispose() {
        dispose(true);
    }

    public void endRenderPass() {
        this.s = this.p;
        this.t.set(this.q);
        this.u = this.r;
        invalidate();
    }

    public Path getClipPath() {
        return this.a;
    }

    public SODoc getDoc() {
        return this.f3774b;
    }

    public SOPage getPage() {
        return this.mPage;
    }

    public Point getSize() {
        return this.mSize;
    }

    public double getZoomScale() {
        return this.mZoomScale;
    }

    public boolean isFinished() {
        return this.j;
    }

    public boolean isValid() {
        return this.B;
    }

    public void onDraw(Canvas canvas) {
        Rect rect;
        Canvas canvas2 = canvas;
        if (!this.j && isShown()) {
            Bitmap bitmap = this.C;
            if (bitmap != null) {
                Rect rect2 = new Rect(0, 0, bitmap.getWidth(), this.C.getHeight());
                Point screenSize = Utilities.getScreenSize(getContext());
                Point point = this.D;
                if (point == null || screenSize == null || (point.x == screenSize.x && point.y == screenSize.y)) {
                    rect = this.t;
                } else {
                    rect = new Rect();
                    getLocalVisibleRect(rect);
                }
                canvas2.drawBitmap(this.C, rect2, rect, this.w);
            } else if (this.B) {
                this.A.setColor(this.v);
                Rect rect3 = new Rect();
                getLocalVisibleRect(rect3);
                canvas2.drawRect(rect3, this.A);
                if (this.a != null) {
                    canvas.save();
                }
                SOBitmap sOBitmap = this.s;
                if (sOBitmap != null && !sOBitmap.a().isRecycled()) {
                    this.y.set(sOBitmap.b());
                    this.z.set(this.t);
                    double d2 = this.u;
                    double d3 = this.mZoomScale;
                    if (d2 != d3) {
                        Rect rect4 = this.z;
                        double d4 = (double) rect4.left;
                        Double.isNaN(d4);
                        rect4.left = (int) C2371HISPj7KHQ7.HISPj7KHQ7(d4, d4, d4, d3 / d2);
                        Rect rect5 = this.z;
                        double d5 = (double) rect5.top;
                        Double.isNaN(d5);
                        rect5.top = (int) C2371HISPj7KHQ7.HISPj7KHQ7(d5, d5, d5, this.mZoomScale / this.u);
                        Rect rect6 = this.z;
                        double d6 = (double) rect6.right;
                        Double.isNaN(d6);
                        rect6.right = (int) C2371HISPj7KHQ7.HISPj7KHQ7(d6, d6, d6, this.mZoomScale / this.u);
                        Rect rect7 = this.z;
                        double d7 = (double) rect7.bottom;
                        Double.isNaN(d7);
                        rect7.bottom = (int) C2371HISPj7KHQ7.HISPj7KHQ7(d7, d7, d7, this.mZoomScale / this.u);
                    }
                    Path path = this.a;
                    if (path != null) {
                        canvas2.clipPath(path);
                    }
                    canvas2.drawBitmap(sOBitmap.a(), this.y, this.z, this.w);
                    if (this.a != null) {
                        canvas.restore();
                    }
                }
            }
        }
    }

    public void render() {
        startRenderPass();
        render(new o() {
            public void a(int i) {
                if (i == 0) {
                    AnimationLayerView.this.endRenderPass();
                }
            }
        });
    }

    public void resize(int i2, int i3) {
        SOPage sOPage = this.mPage;
        if (sOPage != null) {
            PointF zoomToFitRect = sOPage.zoomToFitRect(i2, i3);
            a((double) Math.min(zoomToFitRect.x, zoomToFitRect.y));
        }
    }

    public void setClipPath(Path path) {
        this.a = path;
    }

    public void setOpacity(float f2) {
        setAlpha(f2);
    }

    public void setPosition(PointF pointF) {
        PointF pointF2 = this.mPosition;
        double d2 = (double) pointF.x;
        double d3 = this.mZoomScale;
        Double.isNaN(d2);
        double d4 = (double) pointF.y;
        double d5 = this.mZoomScale;
        Double.isNaN(d4);
        pointF2.set((float) C2371HISPj7KHQ7.HISPj7KHQ7(d2, d2, d2, d3), (float) C2371HISPj7KHQ7.HISPj7KHQ7(d4, d4, d4, d5));
        setX(this.mPosition.x);
        setY(this.mPosition.y);
    }

    public void setRotation(float f2) {
        super.setRotation((float) Math.toDegrees((double) f2));
    }

    public void setScale(float f2, float f3) {
        setScaleX(f2);
        setScaleY(f3);
    }

    public void setTransform(Matrix matrix) {
    }

    public void setValid(boolean z2) {
        if (z2 != this.B) {
            this.B = z2;
            if (!z2) {
                SOBitmap sOBitmap = this.s;
                if (sOBitmap != null && !sOBitmap.a().isRecycled()) {
                    this.D = Utilities.getScreenSize(getContext());
                    int c2 = this.s.c() / 2;
                    int d2 = this.s.d() / 2;
                    Rect rect = new Rect(0, 0, c2, d2);
                    this.C = Bitmap.createBitmap(c2, d2, Bitmap.Config.ARGB_8888);
                    new Canvas(this.C).drawBitmap(this.s.a(), this.s.b(), rect, E);
                }
                this.s = null;
                this.p = null;
                this.m = null;
            } else {
                Bitmap bitmap = this.C;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.C = null;
            }
            invalidate();
        }
    }

    public void setVisibility(boolean z2) {
        setVisibility(z2 ? 0 : 4);
    }

    public void setZPosition(int i2) {
        setZ((float) i2);
    }

    public void setZoomScale(double d2) {
        a(d2);
    }

    public void startRenderPass() {
    }

    public void stopRender() {
        SORender sORender = this.i;
        if (sORender != null) {
            sORender.abort();
            this.i.destroy();
            this.i = null;
        }
    }

    public void dispose(boolean z2) {
        this.j = true;
        stopRender();
        SOBitmap sOBitmap = this.f;
        if (sOBitmap != null) {
            sOBitmap.e();
            this.f = null;
        }
        SOBitmap sOBitmap2 = this.g;
        if (sOBitmap2 != null) {
            if (z2) {
                this.c.addToCache(sOBitmap2);
            } else {
                sOBitmap2.e();
            }
        }
        this.g = null;
        SOBitmap sOBitmap3 = this.h;
        if (sOBitmap3 != null) {
            if (z2) {
                this.c.addToCache(sOBitmap3);
            } else {
                sOBitmap3.e();
            }
        }
        this.h = null;
        this.s = null;
        this.p = null;
        this.m = null;
        this.mPage = null;
        this.f3774b = null;
        this.c = null;
        Runtime.getRuntime().gc();
    }

    public void render(o oVar) {
        if (!this.j) {
            if (oVar != null) {
                Rect rect = new Rect();
                Point point = this.mSize;
                rect.set(0, 0, point.x, point.y);
                SOBitmap sOBitmap = this.f;
                if (sOBitmap != null) {
                    a(sOBitmap, oVar, rect);
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("Render listener cannot be null");
        }
    }

    private void a() {
        float f2;
        int i2;
        if (this.f == null) {
            Point realScreenSize = Utilities.getRealScreenSize(getContext());
            int max = Math.max(realScreenSize.x, realScreenSize.y);
            this.e = max / 12;
            int i3 = realScreenSize.x;
            if (max == i3) {
                f2 = (float) i3;
                i2 = realScreenSize.y;
            } else {
                int i4 = i3;
                f2 = (float) realScreenSize.y;
                i2 = i4;
            }
            float f3 = f2 / ((float) i2);
            Point point = this.mSize;
            int max2 = (int) (((float) Math.max(point.x, point.y)) * f3);
            this.d = max2;
            if (max2 > max) {
                this.d = max;
            }
            int i5 = this.d;
            if (i5 > 0) {
                this.f = this.c.get(i5, SOBitmap.Type.RGBA8888);
            }
        }
    }

    private void b() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Point point = this.mSize;
        layoutParams.width = point.x;
        layoutParams.height = point.y;
        setLayoutParams(layoutParams);
    }

    private void a(double d2) {
        double d3 = this.mZoomScale;
        if (d3 != d2 || this.f == null) {
            double d4 = (double) this.mSize.x;
            Double.isNaN(d4);
            Double.isNaN(d4);
            Double.isNaN(d4);
            double d5 = (double) this.mSize.y;
            Double.isNaN(d5);
            Double.isNaN(d5);
            Double.isNaN(d5);
            Point point = this.mSize;
            point.x = (int) ((double) Math.round((d4 * d2) / d3));
            point.y = (int) ((double) Math.round((d5 * d2) / d3));
            double d6 = (double) this.mPosition.x;
            Double.isNaN(d6);
            Double.isNaN(d6);
            Double.isNaN(d6);
            double d7 = (double) this.mPosition.y;
            Double.isNaN(d7);
            Double.isNaN(d7);
            Double.isNaN(d7);
            PointF pointF = this.mPosition;
            float round = (float) ((double) Math.round((d6 * d2) / d3));
            pointF.x = round;
            float round2 = (float) ((double) Math.round((d7 * d2) / d3));
            pointF.y = round2;
            setX(round);
            setY(round2);
            this.mZoomScale = d2;
            a();
            SOBitmap sOBitmap = this.f;
            if (sOBitmap != null) {
                if (this.mSize.x > sOBitmap.a().getWidth()) {
                    this.mSize.x = this.f.a().getWidth();
                }
                if (this.mSize.y > this.f.a().getHeight()) {
                    this.mSize.y = this.f.a().getHeight();
                }
                b();
            }
        }
    }

    /* access modifiers changed from: private */
    public void a(int i2, int i3, o oVar) {
        final o oVar2 = oVar;
        synchronized (this) {
            try {
                int i4 = this.e;
                int i5 = i4 * i2;
                int i6 = i3 * i4;
                int i7 = i4 + i5;
                int i8 = i4 + i6;
                if (i7 > this.m.b().right) {
                    i7 = this.m.b().right;
                }
                int i9 = i7;
                if (i8 > this.m.b().bottom) {
                    i8 = this.m.b().bottom;
                }
                final SOBitmap sOBitmap = new SOBitmap(this.m, i5, i6, i9, i8);
                SOBitmap sOBitmap2 = this.c.get(this.e, SOBitmap.Type.RGB565);
                if (sOBitmap2 != null) {
                    this.g = new SOBitmap(sOBitmap2, 0, 0, sOBitmap.c(), sOBitmap.d());
                } else {
                    this.g = null;
                }
                SOBitmap sOBitmap3 = this.c.get(this.e, SOBitmap.Type.A8);
                if (sOBitmap3 != null) {
                    this.h = new SOBitmap(sOBitmap3, 0, 0, sOBitmap.c(), sOBitmap.d());
                } else {
                    this.h = null;
                }
                SOBitmap sOBitmap4 = this.g;
                if (sOBitmap4 == null || this.h == null) {
                    if (sOBitmap4 != null) {
                        this.c.addToCache(sOBitmap4);
                        this.g = null;
                    }
                    SOBitmap sOBitmap5 = this.h;
                    if (sOBitmap5 != null) {
                        this.c.addToCache(sOBitmap5);
                        this.h = null;
                    }
                    oVar2.a(7);
                } else {
                    double d2 = (double) this.l.x;
                    double d3 = this.mZoomScale;
                    Double.isNaN(d2);
                    double d4 = (double) i5;
                    Double.isNaN(d4);
                    Double.isNaN(d2);
                    Double.isNaN(d4);
                    Double.isNaN(d2);
                    Double.isNaN(d4);
                    float f2 = (float) ((d2 * d3) - d4);
                    double d5 = (double) this.l.y;
                    double d6 = this.mZoomScale;
                    Double.isNaN(d5);
                    double d7 = (double) i6;
                    Double.isNaN(d7);
                    Double.isNaN(d5);
                    Double.isNaN(d7);
                    Double.isNaN(d5);
                    Double.isNaN(d7);
                    PointF pointF = new PointF(f2, (float) ((d5 * d6) - d7));
                    this.i = this.mPage.a(this.mLayerId, this.mZoomScale, (double) pointF.x, (double) pointF.y, this.g, this.h, new o() {
                        public void a(int i) {
                            if (!AnimationLayerView.this.j) {
                                AnimationLayerView.this.stopRender();
                                if (i != 0) {
                                    System.out.printf("render error %d for page %s\n", new Object[]{Integer.valueOf(i), AnimationLayerView.this.mPage.getPageTitle()});
                                } else if (!(AnimationLayerView.this.g == null || AnimationLayerView.this.h == null)) {
                                    AnimationLayerView.this.g.a(sOBitmap, AnimationLayerView.this.h);
                                }
                                AnimationLayerView.this.c.addToCache(AnimationLayerView.this.g);
                                AnimationLayerView.this.c.addToCache(AnimationLayerView.this.h);
                                SOBitmap unused = AnimationLayerView.this.g = null;
                                SOBitmap unused2 = AnimationLayerView.this.h = null;
                                oVar2.a(i);
                            }
                        }
                    }, true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void a(SOBitmap sOBitmap, o oVar, Rect rect) {
        double width = (double) rect.width();
        double d2 = (double) this.e;
        Double.isNaN(width);
        Double.isNaN(d2);
        Double.isNaN(width);
        Double.isNaN(d2);
        Double.isNaN(width);
        Double.isNaN(d2);
        double height = (double) rect.height();
        double d3 = (double) this.e;
        Double.isNaN(height);
        Double.isNaN(d3);
        Double.isNaN(height);
        Double.isNaN(d3);
        Double.isNaN(height);
        Double.isNaN(d3);
        this.k.set(rect);
        this.n.set(this.k);
        this.o = this.mZoomScale;
        this.s = null;
        Rect rect2 = this.k;
        this.m = new SOBitmap(sOBitmap, rect2.left, rect2.top, rect2.right, rect2.bottom);
        new a((int) Math.ceil(width / d2), (int) Math.ceil(height / d3), oVar).a();
    }
}
