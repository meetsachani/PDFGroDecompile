package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.widget.ImageView;
import com.squareup.picasso.Picasso;

final class t extends BitmapDrawable {
    private static final Paint e = new Paint();
    Drawable a;

    /* renamed from: b  reason: collision with root package name */
    long f6875b;
    boolean c;
    int d = 255;
    private final boolean f;
    private final float g;
    private final Picasso.d h;

    public t(Context context, Bitmap bitmap, Drawable drawable, Picasso.d dVar, boolean z, boolean z2) {
        super(context.getResources(), bitmap);
        this.f = z2;
        this.g = context.getResources().getDisplayMetrics().density;
        this.h = dVar;
        if (dVar != Picasso.d.MEMORY && !z) {
            this.a = drawable;
            this.c = true;
            this.f6875b = SystemClock.uptimeMillis();
        }
    }

    private static Path a(Point point, int i) {
        Point point2 = new Point(point.x + i, point.y);
        Point point3 = new Point(point.x, point.y + i);
        Path path = new Path();
        path.moveTo((float) point.x, (float) point.y);
        path.lineTo((float) point2.x, (float) point2.y);
        path.lineTo((float) point3.x, (float) point3.y);
        return path;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void draw(android.graphics.Canvas r5) {
        /*
            r4 = this;
            boolean r0 = r4.c
            if (r0 != 0) goto L_0x0005
            goto L_0x001c
        L_0x0005:
            long r0 = android.os.SystemClock.uptimeMillis()
            long r2 = r4.f6875b
            long r0 = r0 - r2
            float r0 = (float) r0
            r1 = 1128792064(0x43480000, float:200.0)
            float r0 = r0 / r1
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 < 0) goto L_0x0020
            r0 = 0
            r4.c = r0
            r0 = 0
            r4.a = r0
        L_0x001c:
            super.draw(r5)
            goto L_0x0037
        L_0x0020:
            android.graphics.drawable.Drawable r1 = r4.a
            if (r1 == 0) goto L_0x0027
            r1.draw(r5)
        L_0x0027:
            int r1 = r4.d
            float r1 = (float) r1
            float r1 = r1 * r0
            int r0 = (int) r1
            super.setAlpha(r0)
            super.draw(r5)
            int r0 = r4.d
            super.setAlpha(r0)
        L_0x0037:
            boolean r0 = r4.f
            if (r0 == 0) goto L_0x003e
            r4.a(r5)
        L_0x003e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.picasso.t.draw(android.graphics.Canvas):void");
    }

    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        super.onBoundsChange(rect);
    }

    public void setAlpha(int i) {
        this.d = i;
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setAlpha(i);
        }
        super.setAlpha(i);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
        super.setColorFilter(colorFilter);
    }

    private void a(Canvas canvas) {
        Paint paint = e;
        paint.setColor(-1);
        canvas.drawPath(a(new Point(0, 0), (int) (this.g * 16.0f)), paint);
        paint.setColor(this.h.d);
        canvas.drawPath(a(new Point(0, 0), (int) (this.g * 15.0f)), paint);
    }

    public static void a(ImageView imageView, Context context, Bitmap bitmap, Picasso.d dVar, boolean z, boolean z2) {
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof AnimationDrawable) {
            ((AnimationDrawable) drawable).stop();
        }
        imageView.setImageDrawable(new t(context, bitmap, drawable, dVar, z, z2));
    }

    public static void a(ImageView imageView, Drawable drawable) {
        imageView.setImageDrawable(drawable);
        if (imageView.getDrawable() instanceof AnimationDrawable) {
            ((AnimationDrawable) imageView.getDrawable()).start();
        }
    }
}
