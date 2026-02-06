package com.mbridge.msdk.video.dynview.shape;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;

public class a extends ShapeDrawable {
    private int a;

    /* renamed from: b  reason: collision with root package name */
    private float f6076b;
    private float c;
    private int d;
    private int e;
    private Bitmap f;
    private Bitmap g;
    private boolean h;
    private Paint i;
    private Matrix j;

    public static class b implements c {
        /* access modifiers changed from: private */
        public RectShape a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public Bitmap f6077b;
        /* access modifiers changed from: private */
        public Bitmap c;
        /* access modifiers changed from: private */
        public boolean d;
        /* access modifiers changed from: private */
        public int e;
        /* access modifiers changed from: private */
        public int f;
        /* access modifiers changed from: private */
        public int g;
        /* access modifiers changed from: private */
        public float h;
        /* access modifiers changed from: private */
        public float i;

        private b() {
            this.f = 100;
            this.g = 10;
            this.a = new RectShape();
        }

        public c a(Bitmap bitmap) {
            this.c = bitmap;
            return this;
        }

        public c b(Bitmap bitmap) {
            this.f6077b = bitmap;
            return this;
        }

        public c a(boolean z) {
            this.d = z;
            return this;
        }

        public c b(float f2) {
            this.h = f2;
            return this;
        }

        public c a(int i2) {
            this.e = i2;
            return this;
        }

        public c a(float f2) {
            this.i = f2;
            return this;
        }

        public a a() {
            return new a(this);
        }
    }

    public interface c {
        c a(float f);

        c a(Bitmap bitmap);

        c a(boolean z);

        c b(Bitmap bitmap);
    }

    private void a(Canvas canvas) {
        float f2 = this.f6076b / 2.0f;
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.lineTo(0.0f, this.c);
        path.lineTo((f2 - ((float) this.d)) - ((float) this.e), this.c);
        path.lineTo((((float) this.d) + f2) - ((float) this.e), 0.0f);
        if (this.h) {
            try {
                a(canvas, path);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } else {
            Bitmap bitmap = this.f;
            if (bitmap != null && !bitmap.isRecycled()) {
                try {
                    a(canvas, path, this.f);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
        Path path2 = new Path();
        path2.moveTo(((float) this.d) + f2 + ((float) this.e), 0.0f);
        path2.lineTo(this.f6076b, 0.0f);
        path2.lineTo(this.f6076b, this.c);
        path2.lineTo((f2 - ((float) this.d)) + ((float) this.e), this.c);
        if (this.h) {
            try {
                a(canvas, path2);
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        } else {
            Bitmap bitmap2 = this.g;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                try {
                    a(canvas, path2, this.g);
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
            }
        }
    }

    private void b(Canvas canvas) {
        float f2 = this.c / 2.0f;
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.lineTo(0.0f, (((float) this.d) + f2) - ((float) this.e));
        path.lineTo(this.f6076b, (f2 - ((float) this.d)) - ((float) this.e));
        path.lineTo(this.f6076b, 0.0f);
        if (this.h) {
            try {
                a(canvas, path);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } else {
            Bitmap bitmap = this.f;
            if (bitmap != null && !bitmap.isRecycled()) {
                try {
                    a(canvas, path, this.f);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
        Path path2 = new Path();
        path2.moveTo(0.0f, ((float) this.d) + f2 + ((float) this.e));
        path2.lineTo(0.0f, this.c);
        path2.lineTo(this.f6076b, this.c);
        path2.lineTo(this.f6076b, (f2 - ((float) this.d)) + ((float) this.e));
        if (this.h) {
            try {
                a(canvas, path2);
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        } else {
            Bitmap bitmap2 = this.g;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                try {
                    a(canvas, path2, this.g);
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
            }
        }
    }

    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.a == 1) {
            b(canvas);
        } else {
            a(canvas);
        }
    }

    public int getOpacity() {
        return -3;
    }

    private a(b bVar) {
        super(bVar.a);
        this.h = false;
        this.f = bVar.f6077b;
        this.g = bVar.c;
        this.h = bVar.d;
        this.a = bVar.e;
        this.d = bVar.f;
        this.e = bVar.g;
        this.f6076b = bVar.h;
        this.c = bVar.i;
        Paint paint = new Paint();
        this.i = paint;
        paint.setStyle(Paint.Style.FILL);
        this.i.setAntiAlias(true);
        this.j = new Matrix();
    }

    private void a(Canvas canvas, Path path, Bitmap bitmap) {
        if (canvas != null && path != null && bitmap != null && !bitmap.isRecycled()) {
            if (!(bitmap.getWidth() == 0 || bitmap.getHeight() == 0)) {
                float max = Math.max(this.f6076b / ((float) bitmap.getWidth()), this.c / ((float) bitmap.getHeight()));
                if (this.j == null) {
                    this.j = new Matrix();
                }
                this.j.reset();
                this.j.preScale(max, max);
            }
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
            bitmapShader.setLocalMatrix(this.j);
            this.i.setShader(bitmapShader);
            canvas.drawPath(path, this.i);
        }
    }

    private void a(Canvas canvas, Path path) {
        this.i.setColor(Color.parseColor("#40EAEAEA"));
        canvas.drawPath(path, this.i);
    }

    public static b a() {
        return new b();
    }
}
