package com.artifex.sonui.editor;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import com.artifex.solib.SODoc;
import com.artifex.solib.SOPoint;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class DocPdfPageView extends DocPageView {

    /* renamed from: b  reason: collision with root package name */
    private DisplayMetrics f3798b = new DisplayMetrics();
    private ArrayList<InkAnnotation> c;

    public class InkAnnotation {

        /* renamed from: b  reason: collision with root package name */
        private float f3799b;
        private int c;
        private ArrayList<PointF> d = new ArrayList<>();

        public InkAnnotation(int i, float f) {
            this.c = i;
            this.f3799b = f;
        }

        public void add(PointF pointF) {
            this.d.add(new SOPoint(pointF, this.d.size() == 0 ? 0 : 1));
        }

        public void draw(Canvas canvas) {
            Path path = new Path();
            PointF pointF = new PointF();
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setDither(true);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.FILL);
            paint.setStrokeWidth(this.f3799b * ((float) DocPdfPageView.this.getFactor()));
            paint.setColor(this.c);
            if (this.d.size() >= 2) {
                Iterator<PointF> it2 = this.d.iterator();
                DocPdfPageView.this.pageToView(it2.next(), pointF);
                float f = pointF.x;
                float f2 = pointF.y;
                path.moveTo(f, f2);
                while (it2.hasNext()) {
                    DocPdfPageView.this.pageToView(it2.next(), pointF);
                    float f3 = pointF.x;
                    float f4 = pointF.y;
                    path.quadTo(f, f2, (f3 + f) / 2.0f, (f4 + f2) / 2.0f);
                    f = f3;
                    f2 = f4;
                }
                path.lineTo(f, f2);
                paint.setStyle(Paint.Style.STROKE);
                canvas.drawPath(path, paint);
                return;
            }
            DocPdfPageView.this.pageToView(this.d.get(0), pointF);
            canvas.drawCircle(pointF.x, pointF.y, (this.f3799b * DocPdfPageView.this.mScale) / 2.0f, paint);
        }

        public int getLineColor() {
            return this.c;
        }

        public float getLineThickness() {
            return this.f3799b;
        }

        public Rect getRect() {
            Iterator<PointF> it2 = this.d.iterator();
            Rect rect = null;
            int i = 0;
            while (it2.hasNext()) {
                PointF next = it2.next();
                i++;
                if (i == 1) {
                    float f = next.x;
                    float f2 = next.y;
                    rect = new Rect((int) f, (int) f2, (int) f, (int) f2);
                } else {
                    rect.union((int) next.x, (int) next.y);
                }
            }
            return rect;
        }

        public SOPoint[] points() {
            return (SOPoint[]) this.d.toArray(new SOPoint[0]);
        }

        public void setLineColor(int i) {
            this.c = i;
        }

        public void setLineThickness(float f) {
            this.f3799b = f;
        }
    }

    public DocPdfPageView(Context context, SODoc sODoc) {
        super(context, sODoc);
        ((Activity) getContext()).getWindowManager().getDefaultDisplay().getRealMetrics(this.f3798b);
    }

    private void a(Canvas canvas) {
        if (this.c != null) {
            int minInkSize = getMinInkSize();
            Iterator<InkAnnotation> it2 = this.c.iterator();
            while (it2.hasNext()) {
                InkAnnotation next = it2.next();
                Rect rect = next.getRect();
                if (rect.width() >= minInkSize || rect.height() >= minInkSize) {
                    next.draw(canvas);
                }
            }
        }
    }

    private int getMinInkSize() {
        return viewToPage((int) (((float) this.f3798b.densityDpi) * 0.1f));
    }

    public void clearInk() {
        if (this.c != null) {
            invalidate();
            this.c.clear();
        }
    }

    public void continueDrawInk(float f, float f2) {
        ArrayList<InkAnnotation> arrayList = this.c;
        if (arrayList != null && arrayList.size() > 0) {
            ((InkAnnotation) C2371HISPj7KHQ7.BsUTWEAMAI(1, this.c)).add(screenToPage(new PointF(f, f2)));
            invalidate();
        }
    }

    public void createNote(float f, float f2) {
        getDoc().createTextAnnotationAt(screenToPage(new PointF(f, f2)), getPageNumber());
        invalidate();
    }

    public void drawSearchHighlight(Canvas canvas) {
    }

    public void drawSelection(Canvas canvas) {
    }

    public void endDrawInk() {
        ArrayList<InkAnnotation> arrayList = this.c;
        if (arrayList != null && arrayList.size() > 0) {
            int minInkSize = getMinInkSize();
            Rect rect = ((InkAnnotation) C2371HISPj7KHQ7.BsUTWEAMAI(1, this.c)).getRect();
            if (rect.width() < minInkSize && rect.height() < minInkSize) {
                ArrayList<InkAnnotation> arrayList2 = this.c;
                arrayList2.remove(arrayList2.size() - 1);
                invalidate();
            }
        }
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isValid() && this.mPage != null) {
            a(canvas);
            drawSelection(canvas);
            drawSearchHighlight(canvas);
        }
    }

    public void saveInk() {
        ArrayList<InkAnnotation> arrayList = this.c;
        if (arrayList != null) {
            Iterator<InkAnnotation> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                InkAnnotation next = it2.next();
                getDoc().createInkAnnotation(getPageNumber(), next.points(), next.getLineThickness(), next.getLineColor());
            }
        }
        ArrayList<InkAnnotation> arrayList2 = this.c;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        invalidate();
    }

    public void setInkLineColor(int i) {
        ArrayList<InkAnnotation> arrayList = this.c;
        if (arrayList != null) {
            Iterator<InkAnnotation> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().setLineColor(i);
            }
            invalidate();
        }
    }

    public void setInkLineThickness(float f) {
        ArrayList<InkAnnotation> arrayList = this.c;
        if (arrayList != null) {
            Iterator<InkAnnotation> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().setLineThickness(f);
            }
            invalidate();
        }
    }

    public void startDrawInk(float f, float f2, int i, float f3) {
        if (this.c == null) {
            this.c = new ArrayList<>();
        }
        InkAnnotation inkAnnotation = new InkAnnotation(i, f3);
        this.c.add(inkAnnotation);
        inkAnnotation.add(screenToPage(new PointF(f, f2)));
        invalidate();
    }
}
