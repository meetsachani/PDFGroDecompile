package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.tools.o0;

public class MBridgeImageView extends ImageView {
    private Xfermode a;

    /* renamed from: b  reason: collision with root package name */
    private int f5475b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private float[] k;
    private float[] l;
    private RectF m;
    private RectF n;
    private boolean o;
    private boolean p;
    private Path q;
    private Paint r;

    public MBridgeImageView(Context context) {
        this(context, (AttributeSet) null);
    }

    private void a(Canvas canvas) {
        a(canvas, this.i, this.j, this.n, this.k);
    }

    private void b() {
        int i2;
        int i3;
        int i4;
        try {
            if (this.k != null && this.l != null) {
                int i5 = 0;
                while (true) {
                    i2 = 2;
                    if (i5 >= 2) {
                        break;
                    }
                    float[] fArr = this.k;
                    float f2 = (float) this.e;
                    fArr[i5] = f2;
                    this.l[i5] = f2 - (((float) this.i) / 2.0f);
                    i5++;
                }
                while (true) {
                    i3 = 4;
                    if (i2 >= 4) {
                        break;
                    }
                    float[] fArr2 = this.k;
                    float f3 = (float) this.f;
                    fArr2[i2] = f3;
                    this.l[i2] = f3 - (((float) this.i) / 2.0f);
                    i2++;
                }
                while (true) {
                    if (i3 >= 6) {
                        break;
                    }
                    float[] fArr3 = this.k;
                    float f4 = (float) this.g;
                    fArr3[i3] = f4;
                    this.l[i3] = f4 - (((float) this.i) / 2.0f);
                    i3++;
                }
                for (i4 = 6; i4 < 8; i4++) {
                    float[] fArr4 = this.k;
                    float f5 = (float) this.h;
                    fArr4[i4] = f5;
                    this.l[i4] = f5 - (((float) this.i) / 2.0f);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void c() {
        RectF rectF = this.n;
        if (rectF != null) {
            float f2 = ((float) this.i) / 2.0f;
            rectF.set(f2, f2, ((float) this.f5475b) - f2, ((float) this.c) - f2);
        }
    }

    private void d() {
        RectF rectF = this.m;
        if (rectF != null) {
            rectF.set(0.0f, 0.0f, (float) this.f5475b, (float) this.c);
        }
    }

    public void onDraw(Canvas canvas) {
        if (canvas != null) {
            try {
                canvas.saveLayer(this.m, (Paint) null, 31);
                int i2 = this.f5475b;
                int i3 = this.i * 2;
                float f2 = (float) i2;
                int i4 = this.c;
                float f3 = (float) i4;
                canvas.scale((((float) (i2 - i3)) * 1.0f) / f2, (((float) (i4 - i3)) * 1.0f) / f3, f2 / 2.0f, f3 / 2.0f);
                super.onDraw(canvas);
                Paint paint = this.r;
                if (paint != null) {
                    paint.reset();
                    this.r.setAntiAlias(true);
                    this.r.setStyle(Paint.Style.FILL);
                    this.r.setXfermode(this.a);
                }
                Path path = this.q;
                if (path != null) {
                    path.reset();
                    this.q.addRoundRect(this.m, this.l, Path.Direction.CCW);
                }
                canvas.drawPath(this.q, this.r);
                Paint paint2 = this.r;
                if (paint2 != null) {
                    paint2.setXfermode((Xfermode) null);
                }
                canvas.restore();
                if (this.o) {
                    a(canvas);
                }
            } catch (Exception e2) {
                o0.a("MBridgeImageView", e2.getMessage());
            }
        }
    }

    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f5475b = i2;
        this.c = i3;
        if (this.p) {
            b();
        } else {
            a();
        }
        c();
        d();
    }

    public void setBorder(int i2, int i3, int i4) {
        this.o = true;
        this.i = i3;
        this.j = i4;
        this.d = i2;
    }

    public void setCornerRadius(int i2) {
        this.d = i2;
    }

    public void setCustomBorder(int i2, int i3, int i4, int i5, int i6, int i7) {
        this.o = true;
        this.p = true;
        this.i = i6;
        this.j = i7;
        this.e = i2;
        this.g = i4;
        this.f = i3;
        this.h = i5;
    }

    public MBridgeImageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(Canvas canvas, int i2, int i3, RectF rectF, float[] fArr) {
        try {
            a(i2, i3);
            Path path = this.q;
            if (path != null) {
                path.addRoundRect(rectF, fArr, Path.Direction.CCW);
            }
            if (canvas != null) {
                canvas.drawPath(this.q, this.r);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public MBridgeImageView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.q = new Path();
        this.r = new Paint();
        this.k = new float[8];
        this.l = new float[8];
        this.n = new RectF();
        this.m = new RectF();
        this.a = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    }

    private void a(int i2, int i3) {
        Path path = this.q;
        if (path != null) {
            path.reset();
        }
        Paint paint = this.r;
        if (paint != null) {
            paint.setStrokeWidth((float) i2);
            this.r.setColor(i3);
            this.r.setStyle(Paint.Style.STROKE);
        }
    }

    private void a() {
        if (this.k != null && this.l != null) {
            int i2 = 0;
            while (true) {
                try {
                    float[] fArr = this.k;
                    if (i2 < fArr.length) {
                        float f2 = (float) this.d;
                        fArr[i2] = f2;
                        this.l[i2] = f2 - (((float) this.i) / 2.0f);
                        i2++;
                    } else {
                        return;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            }
        }
    }
}
