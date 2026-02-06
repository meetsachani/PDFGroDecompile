package com.artifex.solib;

import android.graphics.Color;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import com.artifex.mupdf.fitz.Cookie;
import com.artifex.mupdf.fitz.DisplayList;
import com.artifex.mupdf.fitz.Link;
import com.artifex.mupdf.fitz.Matrix;
import com.artifex.mupdf.fitz.PDFAnnotation;
import com.artifex.mupdf.fitz.PDFPage;
import com.artifex.mupdf.fitz.PDFWidget;
import com.artifex.mupdf.fitz.Page;
import com.artifex.mupdf.fitz.Quad;
import com.artifex.mupdf.fitz.Rect;
import com.artifex.mupdf.fitz.StructuredText;
import com.artifex.solib.r;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class e extends SOPage {
    private static int p = -1;
    Rect[] a = null;

    /* renamed from: b  reason: collision with root package name */
    private Page f3673b;
    private int c;
    private c d;
    private Rect e = new Rect();
    /* access modifiers changed from: private */
    public r f;
    /* access modifiers changed from: private */
    public DisplayList g = null;
    /* access modifiers changed from: private */
    public DisplayList h = null;
    /* access modifiers changed from: private */
    public DisplayList i = null;
    private Quad[] j;
    private int k;
    private String l = "";
    private ArrayList<SOPageListener> m = new ArrayList<>();
    private Point n = null;
    private Point o = null;
    /* access modifiers changed from: private */
    public boolean q = false;
    private boolean r = false;

    public e(c cVar, Page page, int i2) {
        super(0);
        this.f3673b = page;
        this.c = i2;
        this.d = cVar;
        this.e = page.getBounds();
        this.f = this.d.d();
    }

    private Rect b(android.graphics.Rect rect) {
        return new Rect((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom);
    }

    private android.graphics.Rect c(Rect rect) {
        return new android.graphics.Rect((int) rect.x0, (int) rect.y0, (int) rect.x1, (int) rect.y1);
    }

    private RectF d(Rect rect) {
        return new RectF(rect.x0, rect.y0, rect.x1, rect.y1);
    }

    private void f(int i2) {
        PDFPage a2 = a(this.f3673b);
        if (a2 != null && p == this.c) {
            PDFAnnotation createAnnotation = a2.createAnnotation(i2);
            if (i2 == 8) {
                createAnnotation.setColor(d(16776960));
            }
            createAnnotation.setQuadPoints(a(this.a));
            createAnnotation.setAuthor("SmartOffice");
            createAnnotation.setModificationDate(new Date());
            createAnnotation.update();
        }
    }

    public static int k() {
        return p;
    }

    private void q() {
        this.a = null;
        p = -1;
        Point point = this.n;
        if (point != null && this.o != null) {
            Point point2 = this.o;
            Rect rect = new Rect((float) point.x, (float) this.n.y, (float) point2.x, (float) point2.y);
            Quad[] highlight = this.f3673b.toStructuredText().highlight(new com.artifex.mupdf.fitz.Point((float) ((int) rect.x0), (float) ((int) rect.y0)), new com.artifex.mupdf.fitz.Point((float) ((int) rect.x1), (float) ((int) rect.y1)));
            this.a = null;
            if (highlight != null && highlight.length > 0) {
                this.a = new Rect[highlight.length];
                for (int i2 = 0; i2 < highlight.length; i2++) {
                    this.a[i2] = highlight[i2].toRect();
                }
            }
            p = this.c;
        }
    }

    private void r() {
        this.q = true;
        if (!this.r) {
            this.f3673b.destroy();
            this.f3673b = null;
            this.r = true;
        }
    }

    public int a(Point point, int i2) {
        PDFAnnotation[] annotations;
        PDFPage a2 = a(this.f3673b);
        if (!(a2 == null || (annotations = a2.getAnnotations()) == null || annotations.length == 0)) {
            for (int i3 = 0; i3 < annotations.length; i3++) {
                PDFAnnotation pDFAnnotation = annotations[i3];
                if (pDFAnnotation != null && b(pDFAnnotation) && ((pDFAnnotation.getType() == i2 || i2 == -1) && pDFAnnotation.getRect().contains((float) point.x, (float) point.y))) {
                    return i3;
                }
            }
        }
        return -1;
    }

    public int e(int i2) {
        PDFAnnotation[] annotations;
        PDFPage a2 = a(this.f3673b);
        if (a2 == null || (annotations = a2.getAnnotations()) == null) {
            return 0;
        }
        int i3 = 0;
        for (PDFAnnotation type : annotations) {
            if (type.getType() == i2) {
                i3++;
            }
        }
        return i3;
    }

    public void finalize() throws Throwable {
        this.m.clear();
        this.d = null;
        r();
    }

    public void g() {
        f(12);
    }

    public void h() {
        PDFPage a2 = a(this.f3673b);
        if (a2 != null) {
            a2.applyRedactions();
        }
    }

    public void i() {
        f(8);
    }

    public void j() {
        this.a = null;
        this.n = null;
        this.o = null;
        p = -1;
        b((Rect) null);
        this.d.b(this.c);
    }

    public void l() {
        if (this.c == p) {
            j();
        }
    }

    public void m() {
    }

    public void n() {
        this.q = true;
        this.m.clear();
        this.d = null;
        r();
    }

    public h[] o() {
        PDFWidget[] widgets;
        PDFPage a2 = a(this.f3673b);
        if (a2 == null || (widgets = a2.getWidgets()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < widgets.length; i2++) {
            int flags = widgets[i2].getFlags();
            int fieldFlags = widgets[i2].getFieldFlags();
            if ((flags & 1) == 0 && (flags & 2) == 0 && (flags & 32) == 0 && (flags & 64) == 0 && (fieldFlags & 1) == 0) {
                arrayList.add(new h(widgets[i2]));
            }
        }
        return (h[]) arrayList.toArray(new h[arrayList.size()]);
    }

    public SOHyperlink objectAtPoint(float f2, float f3) {
        Link[] links = this.f3673b.getLinks();
        if (links == null || links.length == 0) {
            return null;
        }
        for (Link link : links) {
            if (link.bounds.contains(f2, f3)) {
                SOHyperlink sOHyperlink = new SOHyperlink();
                sOHyperlink.url = link.uri;
                sOHyperlink.pageNum = link.page;
                sOHyperlink.bbox = c(link.bounds);
                return sOHyperlink;
            }
        }
        return null;
    }

    public void select(int i2, double d2, double d3) {
        Point point = new Point((int) d2, (int) d3);
        this.d.a(-1, -1);
        if (i2 == 0) {
            this.n = point;
        } else if (i2 == 1) {
            this.o = point;
        } else {
            android.graphics.Rect a2 = a(point);
            if (a2 != null) {
                this.n = new Point(a2.left, a2.top);
                this.o = new Point(a2.right, a2.bottom);
                Rect[] rectArr = new Rect[1];
                this.a = rectArr;
                rectArr[0] = b(a2);
                p = this.c;
                b(b(a2));
                this.d.b(this.c);
                return;
            }
            this.a = null;
            b(this.e);
            this.d.b(this.c);
            p = -1;
            return;
        }
        q();
        this.d.b(this.c);
        b(this.e);
    }

    public SOSelectionLimits selectionLimits() {
        PDFAnnotation m2 = this.d.m();
        if (m2 != null && this.d.l() == this.c) {
            return new g(c(m2.getRect()), true);
        }
        Rect[] rectArr = this.a;
        if (rectArr == null || rectArr.length <= 0) {
            return null;
        }
        PointF pointF = new PointF(rectArr[0].x0, this.a[0].y0);
        Rect[] rectArr2 = this.a;
        return new g(pointF, new PointF(rectArr2[rectArr2.length - 1].x1, rectArr2[rectArr2.length - 1].y1), true);
    }

    public Point sizeAtZoom(double d2) {
        Rect rect = this.e;
        double d3 = (double) (rect.x1 - rect.x0);
        double d4 = (double) (rect.y1 - rect.y0);
        Double.isNaN(d3);
        Double.isNaN(d4);
        Double.isNaN(d4);
        Double.isNaN(d4);
        return new Point((int) C2371HISPj7KHQ7.HISPj7KHQ7(d3, d3, d3, d2), (int) (d2 * d4));
    }

    public PointF zoomToFitRect(int i2, int i3) {
        Rect rect = this.e;
        return new PointF(((float) i2) / (rect.x1 - rect.x0), ((float) i3) / (rect.y1 - rect.y0));
    }

    public int a(String str) {
        try {
            if (!str.equalsIgnoreCase(this.l)) {
                this.j = this.f3673b.search(str);
            }
            this.l = str;
            Quad[] quadArr = this.j;
            if (quadArr != null) {
                return quadArr.length;
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    public android.graphics.Rect e() {
        PDFAnnotation m2 = this.d.m();
        if (m2 == null || this.d.l() != this.c) {
            return null;
        }
        return c(m2.getRect());
    }

    public android.graphics.Rect[] f() {
        Rect[] rectArr = this.a;
        if (rectArr == null) {
            return null;
        }
        android.graphics.Rect[] rectArr2 = new android.graphics.Rect[rectArr.length];
        int i2 = 0;
        while (true) {
            Rect[] rectArr3 = this.a;
            if (i2 >= rectArr3.length) {
                return rectArr2;
            }
            rectArr2[i2] = c(rectArr3[i2]);
            i2++;
        }
    }

    public android.graphics.Rect a() {
        int i2;
        Quad[] quadArr = this.j;
        if (quadArr == null || quadArr.length <= 0 || (i2 = this.k) < 0 || i2 >= quadArr.length) {
            return null;
        }
        return c(quadArr[i2].toRect());
    }

    public void b() {
        c cVar = this.d;
        if (cVar != null && cVar.e() != null) {
            this.g = null;
            this.h = null;
            this.i = null;
            this.d.b(true);
            PDFPage a2 = a(this.f3673b);
            if (a2 != null) {
                a2.update();
                d();
                c();
            }
        }
    }

    public PDFAnnotation c(int i2) {
        PDFAnnotation[] annotations;
        PDFPage a2 = a(this.f3673b);
        if (a2 == null || (annotations = a2.getAnnotations()) == null || annotations.length <= i2) {
            return null;
        }
        return annotations[i2];
    }

    public void d() {
        PDFAnnotation[] annotations;
        PDFPage a2 = a(this.f3673b);
        if (a2 != null && (annotations = a2.getAnnotations()) != null && annotations.length > 0) {
            for (PDFAnnotation pDFAnnotation : annotations) {
                if (pDFAnnotation != null) {
                    pDFAnnotation.update();
                }
            }
        }
    }

    private android.graphics.Rect a(Point point) {
        StructuredText.TextLine a2;
        StructuredText.TextBlock a3 = a(this.f3673b.toStructuredText().getBlocks(), point);
        if (a3 == null || (a2 = a(a3.lines, point)) == null) {
            return null;
        }
        int i2 = 0;
        while (true) {
            StructuredText.TextChar[] textCharArr = a2.chars;
            if (i2 >= textCharArr.length) {
                i2 = -1;
                break;
            } else if (textCharArr[i2].quad.toRect().contains((float) point.x, (float) point.y)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == -1 || a2.chars[i2].isWhitespace()) {
            return null;
        }
        int i3 = i2;
        while (true) {
            int i4 = i3 + 1;
            StructuredText.TextChar[] textCharArr2 = a2.chars;
            if (i4 < textCharArr2.length && !textCharArr2[i4].isWhitespace()) {
                i3 = i4;
            }
        }
        while (true) {
            int i5 = i2 - 1;
            if (i5 < 0 || a2.chars[i5].isWhitespace()) {
                ArrayList arrayList = new ArrayList();
                Rect rect = new Rect();
            } else {
                i2--;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Rect rect2 = new Rect();
        while (i2 <= i3) {
            arrayList2.add(a2.chars[i2]);
            rect2.union(a2.chars[i2].quad.toRect());
            i2++;
        }
        return new android.graphics.Rect((int) rect2.x0, (int) rect2.y0, (int) rect2.x1, (int) rect2.y1);
    }

    public void b(int i2) {
        PDFAnnotation[] annotations;
        PDFAnnotation pDFAnnotation;
        PDFPage a2 = a(this.f3673b);
        if (a2 != null && (annotations = a2.getAnnotations()) != null && annotations.length != 0 && (pDFAnnotation = annotations[i2]) != null) {
            this.d.a(this.c, i2);
            Rect rect = pDFAnnotation.getRect();
            Iterator<SOPageListener> it2 = this.m.iterator();
            while (it2.hasNext()) {
                it2.next().update(d(rect));
            }
            b(rect);
            this.d.b(this.c);
        }
    }

    public void c() {
        PDFWidget[] widgets;
        PDFPage a2 = a(this.f3673b);
        if (a2 != null && (widgets = a2.getWidgets()) != null && widgets.length > 0) {
            for (PDFWidget pDFWidget : widgets) {
                if (pDFWidget != null) {
                    pDFWidget.update();
                }
            }
        }
    }

    public float[] d(int i2) {
        return new float[]{((float) Color.red(i2)) / 255.0f, ((float) Color.green(i2)) / 255.0f, ((float) Color.blue(i2)) / 255.0f};
    }

    private void b(Rect rect) {
        Iterator<SOPageListener> it2 = this.m.iterator();
        while (it2.hasNext()) {
            it2.next().update(rect != null ? d(rect) : null);
        }
    }

    public RectF a(android.graphics.Rect rect) {
        return new RectF((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom);
    }

    public static PDFPage a(Page page) {
        try {
            return (PDFPage) page;
        } catch (Exception unused) {
            return null;
        }
    }

    private boolean b(PDFAnnotation pDFAnnotation) {
        return pDFAnnotation == null || pDFAnnotation.getType() != 20;
    }

    private StructuredText.TextBlock a(StructuredText.TextBlock[] textBlockArr, Point point) {
        if (textBlockArr == null) {
            return null;
        }
        for (StructuredText.TextBlock textBlock : textBlockArr) {
            if (textBlock != null && textBlock.bbox.contains((float) point.x, (float) point.y)) {
                return textBlock;
            }
        }
        return null;
    }

    private StructuredText.TextLine a(StructuredText.TextLine[] textLineArr, Point point) {
        if (textLineArr == null) {
            return null;
        }
        for (StructuredText.TextLine textLine : textLineArr) {
            if (textLine != null && textLine.bbox.contains((float) point.x, (float) point.y)) {
                return textLine;
            }
        }
        return null;
    }

    public SORender a(int i2, double d2, double d3, double d4, SOBitmap sOBitmap, SOBitmap sOBitmap2, o oVar, boolean z) {
        final int i3 = (int) d3;
        final int i4 = (int) d4;
        sOBitmap.c();
        sOBitmap.d();
        final int i5 = sOBitmap.b().left;
        final int i6 = sOBitmap.b().top;
        final int i7 = sOBitmap.b().right;
        final int i8 = sOBitmap.b().bottom;
        final Matrix Identity = Matrix.Identity();
        Identity.scale((float) d2);
        final Cookie cookie = new Cookie();
        this.f = this.d.d();
        f fVar = new f(cookie);
        final SOBitmap sOBitmap3 = sOBitmap;
        final o oVar2 = oVar;
        this.f.b((r.a) new r.a() {
            private boolean l = false;

            /* JADX WARNING: Code restructure failed: missing block: B:37:0x00b7, code lost:
                r1 = e;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:39:0x00ba, code lost:
                r13.l = true;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:52:0x00ef, code lost:
                r1 = e;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:54:0x00f2, code lost:
                r13.l = true;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:63:0x0115, code lost:
                r1 = move-exception;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:65:0x0118, code lost:
                r13.l = true;
                android.util.Log.e("mupdf", r1.getMessage());
             */
            /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
            /* JADX WARNING: Removed duplicated region for block: B:49:0x00e6 A[SYNTHETIC] */
            /* JADX WARNING: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void a() {
                /*
                    r13 = this;
                    java.lang.String r0 = "mupdf"
                    com.artifex.solib.e r1 = com.artifex.solib.e.this
                    boolean r1 = r1.q
                    if (r1 == 0) goto L_0x000b
                    return
                L_0x000b:
                    com.artifex.solib.e r1 = com.artifex.solib.e.this
                    com.artifex.solib.r r1 = r1.f
                    boolean r1 = r1.b()
                    if (r1 != 0) goto L_0x0018
                    return
                L_0x0018:
                    com.artifex.solib.e r1 = com.artifex.solib.e.this
                    com.artifex.mupdf.fitz.Cookie r2 = r2
                    r1.a((com.artifex.mupdf.fitz.Cookie) r2)
                    r1 = 0
                    r2 = 1
                    com.artifex.solib.SOBitmap r3 = r3     // Catch:{ Exception -> 0x0096, all -> 0x0093 }
                    android.graphics.Bitmap r3 = r3.a()     // Catch:{ Exception -> 0x0096, all -> 0x0093 }
                    boolean r3 = r3.isRecycled()     // Catch:{ Exception -> 0x0096, all -> 0x0093 }
                    if (r3 != 0) goto L_0x0098
                    com.artifex.mupdf.fitz.android.AndroidDrawDevice r3 = new com.artifex.mupdf.fitz.android.AndroidDrawDevice     // Catch:{ Exception -> 0x0096, all -> 0x0093 }
                    com.artifex.solib.SOBitmap r4 = r3     // Catch:{ Exception -> 0x0096, all -> 0x0093 }
                    android.graphics.Bitmap r5 = r4.a()     // Catch:{ Exception -> 0x0096, all -> 0x0093 }
                    int r4 = r4     // Catch:{ Exception -> 0x0096, all -> 0x0093 }
                    int r6 = -r4
                    int r4 = r5     // Catch:{ Exception -> 0x0096, all -> 0x0093 }
                    int r7 = -r4
                    int r8 = r6     // Catch:{ Exception -> 0x0096, all -> 0x0093 }
                    int r9 = r7     // Catch:{ Exception -> 0x0096, all -> 0x0093 }
                    int r10 = r8     // Catch:{ Exception -> 0x0096, all -> 0x0093 }
                    int r11 = r9     // Catch:{ Exception -> 0x0096, all -> 0x0093 }
                    r4 = r3
                    r4.<init>(r5, r6, r7, r8, r9, r10, r11)     // Catch:{ Exception -> 0x0096, all -> 0x0093 }
                    com.artifex.solib.e r1 = com.artifex.solib.e.this     // Catch:{ Exception -> 0x005f }
                    com.artifex.mupdf.fitz.DisplayList r1 = r1.g     // Catch:{ Exception -> 0x005f }
                    if (r1 == 0) goto L_0x0062
                    com.artifex.solib.e r1 = com.artifex.solib.e.this     // Catch:{ Exception -> 0x005f }
                    com.artifex.mupdf.fitz.DisplayList r1 = r1.g     // Catch:{ Exception -> 0x005f }
                    com.artifex.mupdf.fitz.Matrix r4 = r10     // Catch:{ Exception -> 0x005f }
                    com.artifex.mupdf.fitz.Cookie r5 = r2     // Catch:{ Exception -> 0x005f }
                    r1.run(r3, r4, r5)     // Catch:{ Exception -> 0x005f }
                    goto L_0x0062
                L_0x005d:
                    r1 = move-exception
                    goto L_0x008e
                L_0x005f:
                    r1 = move-exception
                    goto L_0x00c7
                L_0x0062:
                    com.artifex.solib.e r1 = com.artifex.solib.e.this     // Catch:{ Exception -> 0x005f }
                    com.artifex.mupdf.fitz.DisplayList r1 = r1.h     // Catch:{ Exception -> 0x005f }
                    if (r1 == 0) goto L_0x0077
                    com.artifex.solib.e r1 = com.artifex.solib.e.this     // Catch:{ Exception -> 0x005f }
                    com.artifex.mupdf.fitz.DisplayList r1 = r1.h     // Catch:{ Exception -> 0x005f }
                    com.artifex.mupdf.fitz.Matrix r4 = r10     // Catch:{ Exception -> 0x005f }
                    com.artifex.mupdf.fitz.Cookie r5 = r2     // Catch:{ Exception -> 0x005f }
                    r1.run(r3, r4, r5)     // Catch:{ Exception -> 0x005f }
                L_0x0077:
                    com.artifex.solib.e r1 = com.artifex.solib.e.this     // Catch:{ Exception -> 0x005f }
                    com.artifex.mupdf.fitz.DisplayList r1 = r1.i     // Catch:{ Exception -> 0x005f }
                    if (r1 == 0) goto L_0x008c
                    com.artifex.solib.e r1 = com.artifex.solib.e.this     // Catch:{ Exception -> 0x005f }
                    com.artifex.mupdf.fitz.DisplayList r1 = r1.i     // Catch:{ Exception -> 0x005f }
                    com.artifex.mupdf.fitz.Matrix r4 = r10     // Catch:{ Exception -> 0x005f }
                    com.artifex.mupdf.fitz.Cookie r5 = r2     // Catch:{ Exception -> 0x005f }
                    r1.run(r3, r4, r5)     // Catch:{ Exception -> 0x005f }
                L_0x008c:
                    r1 = r3
                    goto L_0x0098
                L_0x008e:
                    r12 = r3
                    r3 = r1
                    r1 = r12
                    goto L_0x00f6
                L_0x0093:
                    r3 = move-exception
                    goto L_0x00f6
                L_0x0096:
                    r3 = move-exception
                    goto L_0x00c4
                L_0x0098:
                    if (r1 == 0) goto L_0x00f5
                    com.artifex.solib.e r3 = com.artifex.solib.e.this
                    boolean r3 = r3.q
                    if (r3 != 0) goto L_0x00f5
                    com.artifex.solib.SOBitmap r3 = r3
                    android.graphics.Bitmap r3 = r3.a()
                    boolean r3 = r3.isRecycled()
                    if (r3 != 0) goto L_0x00f5
                    r1.close()     // Catch:{ Exception -> 0x00b7, all -> 0x00b5 }
                    r1.destroy()     // Catch:{ Exception -> 0x00b7, all -> 0x00b5 }
                    goto L_0x00f5
                L_0x00b5:
                    r0 = move-exception
                    goto L_0x00b9
                L_0x00b7:
                    r1 = move-exception
                    goto L_0x00ba
                L_0x00b9:
                    throw r0
                L_0x00ba:
                    r13.l = r2
                L_0x00bc:
                    java.lang.String r1 = r1.getMessage()
                    android.util.Log.e(r0, r1)
                    goto L_0x00f5
                L_0x00c4:
                    r12 = r3
                    r3 = r1
                    r1 = r12
                L_0x00c7:
                    r13.l = r2     // Catch:{ all -> 0x005d }
                    java.lang.String r1 = r1.getMessage()     // Catch:{ all -> 0x005d }
                    android.util.Log.e(r0, r1)     // Catch:{ all -> 0x005d }
                    if (r3 == 0) goto L_0x00f5
                    com.artifex.solib.e r1 = com.artifex.solib.e.this
                    boolean r1 = r1.q
                    if (r1 != 0) goto L_0x00f5
                    com.artifex.solib.SOBitmap r1 = r3
                    android.graphics.Bitmap r1 = r1.a()
                    boolean r1 = r1.isRecycled()
                    if (r1 != 0) goto L_0x00f5
                    r3.close()     // Catch:{ Exception -> 0x00ef, all -> 0x00ed }
                    r3.destroy()     // Catch:{ Exception -> 0x00ef, all -> 0x00ed }
                    goto L_0x00f5
                L_0x00ed:
                    r0 = move-exception
                    goto L_0x00f1
                L_0x00ef:
                    r1 = move-exception
                    goto L_0x00f2
                L_0x00f1:
                    throw r0
                L_0x00f2:
                    r13.l = r2
                    goto L_0x00bc
                L_0x00f5:
                    return
                L_0x00f6:
                    if (r1 == 0) goto L_0x0121
                    com.artifex.solib.e r4 = com.artifex.solib.e.this
                    boolean r4 = r4.q
                    if (r4 != 0) goto L_0x0121
                    com.artifex.solib.SOBitmap r4 = r3
                    android.graphics.Bitmap r4 = r4.a()
                    boolean r4 = r4.isRecycled()
                    if (r4 != 0) goto L_0x0121
                    r1.close()     // Catch:{ Exception -> 0x0115, all -> 0x0113 }
                    r1.destroy()     // Catch:{ Exception -> 0x0115, all -> 0x0113 }
                    goto L_0x0121
                L_0x0113:
                    r0 = move-exception
                    goto L_0x0117
                L_0x0115:
                    r1 = move-exception
                    goto L_0x0118
                L_0x0117:
                    throw r0
                L_0x0118:
                    r13.l = r2
                    java.lang.String r1 = r1.getMessage()
                    android.util.Log.e(r0, r1)
                L_0x0121:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.artifex.solib.e.AnonymousClass1.a():void");
            }

            public void run() {
                int i2;
                o oVar;
                if (oVar2 != null) {
                    if (e.this.q || sOBitmap3.a().isRecycled() || this.l) {
                        oVar = oVar2;
                        i2 = 1;
                    } else {
                        oVar = oVar2;
                        i2 = 0;
                    }
                    oVar.a(i2);
                }
            }
        });
        return fVar;
    }

    public h a(int i2, int i3) {
        PDFWidget activateWidgetAt;
        PDFPage a2 = a(this.f3673b);
        if (a2 == null || (activateWidgetAt = a2.activateWidgetAt((float) i2, (float) i3)) == null) {
            return null;
        }
        return new h(activateWidgetAt);
    }

    public void a(int i2) {
        this.k = i2;
        b(this.e);
    }

    public void a(PointF pointF, String str) {
        PDFPage a2 = a(this.f3673b);
        if (a2 != null) {
            PDFAnnotation createAnnotation = a2.createAnnotation(0);
            float f2 = pointF.x;
            float f3 = pointF.y;
            float f4 = (float) 24;
            createAnnotation.setRect(new Rect(f2, f3 - f4, f4 + f2, f3));
            createAnnotation.setAuthor(str);
            createAnnotation.setModificationDate(new Date());
            createAnnotation.update();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't wrap try/catch for region: R(2:46|47) */
    /* JADX WARNING: Can't wrap try/catch for region: R(6:2|3|4|6|7|8) */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0041, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x007d, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        r1.h.destroy();
        r1.h = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x008a, code lost:
        r3.destroy();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x008d, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00c2, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:?, code lost:
        r1.i.destroy();
        r1.i = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00cf, code lost:
        r3.destroy();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00d2, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0031, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x003e, code lost:
        r3.destroy();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:26:0x007f */
    /* JADX WARNING: Missing exception handler attribute for start block: B:46:0x00c4 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0033 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.artifex.mupdf.fitz.Cookie r19) {
        /*
            r18 = this;
            r1 = r18
            r0 = r19
            com.artifex.mupdf.fitz.Page r2 = r1.f3673b
            com.artifex.mupdf.fitz.PDFPage r2 = a((com.artifex.mupdf.fitz.Page) r2)
            com.artifex.mupdf.fitz.DisplayList r3 = r1.g
            r4 = 0
            if (r3 != 0) goto L_0x0042
            com.artifex.mupdf.fitz.DisplayList r3 = new com.artifex.mupdf.fitz.DisplayList
            r3.<init>((com.artifex.mupdf.fitz.Rect) r4)
            r1.g = r3
            com.artifex.mupdf.fitz.DisplayListDevice r3 = new com.artifex.mupdf.fitz.DisplayListDevice
            com.artifex.mupdf.fitz.DisplayList r5 = r1.g
            r3.<init>(r5)
            com.artifex.mupdf.fitz.Page r5 = r1.f3673b     // Catch:{ RuntimeException -> 0x0033 }
            com.artifex.mupdf.fitz.Matrix r13 = new com.artifex.mupdf.fitz.Matrix     // Catch:{ RuntimeException -> 0x0033 }
            r11 = 0
            r12 = 0
            r7 = 1065353216(0x3f800000, float:1.0)
            r8 = 0
            r9 = 0
            r10 = 1065353216(0x3f800000, float:1.0)
            r6 = r13
            r6.<init>(r7, r8, r9, r10, r11, r12)     // Catch:{ RuntimeException -> 0x0033 }
            r5.runPageContents(r3, r13, r0)     // Catch:{ RuntimeException -> 0x0033 }
            goto L_0x003a
        L_0x0031:
            r0 = move-exception
            goto L_0x003e
        L_0x0033:
            com.artifex.mupdf.fitz.DisplayList r5 = r1.g     // Catch:{ all -> 0x0031 }
            r5.destroy()     // Catch:{ all -> 0x0031 }
            r1.g = r4     // Catch:{ all -> 0x0031 }
        L_0x003a:
            r3.destroy()
            goto L_0x0042
        L_0x003e:
            r3.destroy()
            throw r0
        L_0x0042:
            com.artifex.mupdf.fitz.DisplayList r3 = r1.h
            if (r3 != 0) goto L_0x008e
            if (r2 == 0) goto L_0x008e
            com.artifex.mupdf.fitz.DisplayList r3 = new com.artifex.mupdf.fitz.DisplayList
            r3.<init>((com.artifex.mupdf.fitz.Rect) r4)
            r1.h = r3
            com.artifex.mupdf.fitz.DisplayListDevice r3 = new com.artifex.mupdf.fitz.DisplayListDevice
            com.artifex.mupdf.fitz.DisplayList r6 = r1.h
            r3.<init>(r6)
            com.artifex.mupdf.fitz.PDFAnnotation[] r6 = r2.getAnnotations()     // Catch:{ RuntimeException -> 0x007f }
            if (r6 == 0) goto L_0x0086
            int r7 = r6.length     // Catch:{ RuntimeException -> 0x007f }
            r8 = 0
        L_0x005e:
            if (r8 >= r7) goto L_0x0086
            r9 = r6[r8]
            com.artifex.mupdf.fitz.Matrix r15 = new com.artifex.mupdf.fitz.Matrix     // Catch:{ RuntimeException -> 0x007f }
            r16 = 0
            r17 = 0
            r11 = 1065353216(0x3f800000, float:1.0)
            r12 = 0
            r13 = 0
            r14 = 1065353216(0x3f800000, float:1.0)
            r10 = r15
            r5 = r15
            r15 = r16
            r16 = r17
            r10.<init>(r11, r12, r13, r14, r15, r16)     // Catch:{ RuntimeException -> 0x007f }
            r9.run(r3, r5, r0)     // Catch:{ RuntimeException -> 0x007f }
            int r8 = r8 + 1
            goto L_0x005e
        L_0x007d:
            r0 = move-exception
            goto L_0x008a
        L_0x007f:
            com.artifex.mupdf.fitz.DisplayList r5 = r1.h     // Catch:{ all -> 0x007d }
            r5.destroy()     // Catch:{ all -> 0x007d }
            r1.h = r4     // Catch:{ all -> 0x007d }
        L_0x0086:
            r3.destroy()
            goto L_0x008e
        L_0x008a:
            r3.destroy()
            throw r0
        L_0x008e:
            com.artifex.mupdf.fitz.DisplayList r3 = r1.i
            if (r3 != 0) goto L_0x00d3
            if (r2 == 0) goto L_0x00d3
            com.artifex.mupdf.fitz.DisplayList r3 = new com.artifex.mupdf.fitz.DisplayList
            r3.<init>((com.artifex.mupdf.fitz.Rect) r4)
            r1.i = r3
            com.artifex.mupdf.fitz.DisplayListDevice r3 = new com.artifex.mupdf.fitz.DisplayListDevice
            com.artifex.mupdf.fitz.DisplayList r5 = r1.i
            r3.<init>(r5)
            com.artifex.mupdf.fitz.PDFWidget[] r2 = r2.getWidgets()     // Catch:{ RuntimeException -> 0x00c4 }
            if (r2 == 0) goto L_0x00cb
            int r5 = r2.length     // Catch:{ RuntimeException -> 0x00c4 }
            r6 = 0
        L_0x00aa:
            if (r6 >= r5) goto L_0x00cb
            r7 = r2[r6]
            com.artifex.mupdf.fitz.Matrix r15 = new com.artifex.mupdf.fitz.Matrix     // Catch:{ RuntimeException -> 0x00c4 }
            r13 = 0
            r14 = 0
            r9 = 1065353216(0x3f800000, float:1.0)
            r10 = 0
            r11 = 0
            r12 = 1065353216(0x3f800000, float:1.0)
            r8 = r15
            r8.<init>(r9, r10, r11, r12, r13, r14)     // Catch:{ RuntimeException -> 0x00c4 }
            r7.run(r3, r15, r0)     // Catch:{ RuntimeException -> 0x00c4 }
            int r6 = r6 + 1
            goto L_0x00aa
        L_0x00c2:
            r0 = move-exception
            goto L_0x00cf
        L_0x00c4:
            com.artifex.mupdf.fitz.DisplayList r0 = r1.i     // Catch:{ all -> 0x00c2 }
            r0.destroy()     // Catch:{ all -> 0x00c2 }
            r1.i = r4     // Catch:{ all -> 0x00c2 }
        L_0x00cb:
            r3.destroy()
            goto L_0x00d3
        L_0x00cf:
            r3.destroy()
            throw r0
        L_0x00d3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.solib.e.a(com.artifex.mupdf.fitz.Cookie):void");
    }

    public void a(PDFAnnotation pDFAnnotation) {
        PDFPage a2 = a(this.f3673b);
        if (a2 != null) {
            a2.deleteAnnotation(pDFAnnotation);
        }
    }

    public void a(SOPageListener sOPageListener) {
        if (!this.m.contains(sOPageListener)) {
            this.m.add(sOPageListener);
        }
    }

    public void a(SOPoint[] sOPointArr, float f2, int i2) {
        PDFPage a2 = a(this.f3673b);
        if (a2 != null) {
            PDFAnnotation createAnnotation = a2.createAnnotation(15);
            createAnnotation.setBorder(f2);
            createAnnotation.setColor(d(i2));
            int length = sOPointArr.length;
            int[] iArr = new int[2];
            iArr[1] = length * 2;
            iArr[0] = 1;
            float[][] fArr = (float[][]) Array.newInstance(Float.TYPE, iArr);
            for (int i3 = 0; i3 < length; i3++) {
                float[] fArr2 = fArr[0];
                int i4 = i3 * 2;
                SOPoint sOPoint = sOPointArr[i3];
                fArr2[i4] = sOPoint.x;
                fArr2[i4 + 1] = sOPoint.y;
            }
            createAnnotation.setInkList(fArr);
            createAnnotation.update();
            this.d.b(true);
        }
    }

    public float[] a(Rect rect) {
        float f2 = rect.x0;
        float f3 = rect.y0;
        float f4 = rect.x1;
        float f5 = rect.y1;
        return new float[]{f2, f3, f4, f3, f2, f5, f4, f5};
    }

    public float[][] a(Rect[] rectArr) {
        int length = rectArr.length;
        int[] iArr = new int[2];
        iArr[1] = 8;
        iArr[0] = length;
        float[][] fArr = (float[][]) Array.newInstance(Float.TYPE, iArr);
        int i2 = 0;
        for (Rect a2 : rectArr) {
            fArr[i2] = a(a2);
            i2++;
        }
        return fArr;
    }
}
