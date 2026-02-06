package oOOO0O0O.o00000Oo;

import android.graphics.Paint;
import android.graphics.PathEffect;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00000Oo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C1086BsUTWEAMAI implements OooOo {
    private int _blendMode = OooO00o.SrcOver;
    private C1093OooOO0o internalColorFilter;
    private Paint internalPaint = new Paint(7);
    private Shader internalShader;
    private C1103OooOoOO pathEffect;

    public final C1093OooOO0o BsUTWEAMAI() {
        return this.internalColorFilter;
    }

    public final long DxDJysLV5r() {
        Paint paint = this.internalPaint;
        C8255OooO0o0.OooOOO0(paint, "<this>");
        return C6676OooO0o.OooOoO0(paint.getColor());
    }

    public final Paint HISPj7KHQ7() {
        return this.internalPaint;
    }

    public final void OooO(Shader shader) {
        this.internalShader = shader;
        Paint paint = this.internalPaint;
        C8255OooO0o0.OooOOO0(paint, "<this>");
        paint.setShader(shader);
    }

    public final float OooO00o() {
        Paint paint = this.internalPaint;
        C8255OooO0o0.OooOOO0(paint, "<this>");
        return paint.getStrokeMiter();
    }

    public final float OooO0O0() {
        Paint paint = this.internalPaint;
        C8255OooO0o0.OooOOO0(paint, "<this>");
        return paint.getStrokeWidth();
    }

    public final void OooO0OO(float f) {
        Paint paint = this.internalPaint;
        C8255OooO0o0.OooOOO0(paint, "<this>");
        paint.setAlpha((int) ((float) Math.rint((double) (f * 255.0f))));
    }

    public final void OooO0Oo(int i) {
        this._blendMode = i;
        Paint paint = this.internalPaint;
        C8255OooO0o0.OooOOO0(paint, "$this$setNativeBlendMode");
        if (Build.VERSION.SDK_INT >= 29) {
            C1117OoooO.HISPj7KHQ7.HISPj7KHQ7(paint, i);
        } else {
            paint.setXfermode(new PorterDuffXfermode(SJowARcXwM.Oooo0OO(i)));
        }
    }

    public final void OooO0o(C1093OooOO0o oooOO0o) {
        this.internalColorFilter = oooOO0o;
        Paint paint = this.internalPaint;
        C8255OooO0o0.OooOOO0(paint, "<this>");
        paint.setColorFilter(oooOO0o != null ? oooOO0o.HISPj7KHQ7() : null);
    }

    public final void OooO0o0(long j) {
        Paint paint = this.internalPaint;
        C8255OooO0o0.OooOOO0(paint, "$this$setNativeColor");
        paint.setColor(C6676OooO0o.o0000O00(j));
    }

    public final void OooO0oO(int i) {
        Paint paint = this.internalPaint;
        C8255OooO0o0.OooOOO0(paint, "$this$setNativeFilterQuality");
        paint.setFilterBitmap(!OooOOO0.eyd3OXAZgV(i, OooOOO0.None));
    }

    public final void OooO0oo() {
        Paint paint = this.internalPaint;
        C8255OooO0o0.OooOOO0(paint, "<this>");
        paint.setPathEffect((PathEffect) null);
    }

    public final void OooOO0(int i) {
        Paint paint = this.internalPaint;
        C8255OooO0o0.OooOOO0(paint, "$this$setNativeStrokeCap");
        paint.setStrokeCap(C1116Oooo0oo.DxDJysLV5r(i, C1116Oooo0oo.Square) ? Paint.Cap.SQUARE : C1116Oooo0oo.DxDJysLV5r(i, C1116Oooo0oo.Round) ? Paint.Cap.ROUND : C1116Oooo0oo.DxDJysLV5r(i, C1116Oooo0oo.Butt) ? Paint.Cap.BUTT : Paint.Cap.BUTT);
    }

    public final void OooOO0O(int i) {
        Paint paint = this.internalPaint;
        C8255OooO0o0.OooOOO0(paint, "$this$setNativeStrokeJoin");
        paint.setStrokeJoin(C1108Oooo.DxDJysLV5r(i, C1108Oooo.Miter) ? Paint.Join.MITER : C1108Oooo.DxDJysLV5r(i, C1108Oooo.Bevel) ? Paint.Join.BEVEL : C1108Oooo.DxDJysLV5r(i, C1108Oooo.Round) ? Paint.Join.ROUND : Paint.Join.MITER);
    }

    public final void OooOO0o(float f) {
        Paint paint = this.internalPaint;
        C8255OooO0o0.OooOOO0(paint, "<this>");
        paint.setStrokeMiter(f);
    }

    public final void OooOOO(int i) {
        Paint paint = this.internalPaint;
        C8255OooO0o0.OooOOO0(paint, "$this$setNativeStyle");
        paint.setStyle(i == C1102OooOoO0.Stroke ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    public final void OooOOO0(float f) {
        Paint paint = this.internalPaint;
        C8255OooO0o0.OooOOO0(paint, "<this>");
        paint.setStrokeWidth(f);
    }

    public final int OyIbF7L6XB() {
        Paint paint = this.internalPaint;
        C8255OooO0o0.OooOOO0(paint, "<this>");
        Paint.Join strokeJoin = paint.getStrokeJoin();
        int i = strokeJoin == null ? -1 : C1121R7N8DF4OVS.Wja3o2vx62[strokeJoin.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? C1108Oooo.Miter : C1108Oooo.Round : C1108Oooo.Bevel : C1108Oooo.Miter;
    }

    public final int R7N8DF4OVS() {
        Paint paint = this.internalPaint;
        C8255OooO0o0.OooOOO0(paint, "<this>");
        return !paint.isFilterBitmap() ? OooOOO0.None : OooOOO0.Low;
    }

    public final int SJowARcXwM() {
        Paint paint = this.internalPaint;
        C8255OooO0o0.OooOOO0(paint, "<this>");
        Paint.Cap strokeCap = paint.getStrokeCap();
        int i = strokeCap == null ? -1 : C1121R7N8DF4OVS.HISPj7KHQ7[strokeCap.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? C1116Oooo0oo.Butt : C1116Oooo0oo.Square : C1116Oooo0oo.Round : C1116Oooo0oo.Butt;
    }

    public final float Wja3o2vx62() {
        Paint paint = this.internalPaint;
        C8255OooO0o0.OooOOO0(paint, "<this>");
        return ((float) paint.getAlpha()) / 255.0f;
    }

    public final Shader cWbN6pumKk() {
        return this.internalShader;
    }

    public final int eyd3OXAZgV() {
        return this._blendMode;
    }
}
