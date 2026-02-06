package oOOO0O0O.o0OoOOo0;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OoOOo0.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C5056OyIbF7L6XB implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float o0000OO;
    public final /* synthetic */ float o0000OO0;
    public final /* synthetic */ float o0000OOO;
    public final /* synthetic */ float o0000OOo;
    public final /* synthetic */ float o0000Oo;
    public final /* synthetic */ float o0000Oo0;
    public final /* synthetic */ float o0000OoO;
    public final /* synthetic */ Matrix o0000o0;
    public final /* synthetic */ C5054OooO0o0 o0000o0O;

    public C5056OyIbF7L6XB(C5054OooO0o0 oooO0o0, float f, float f2, float f3, float f4, float f5, float f6, float f7, Matrix matrix) {
        this.o0000o0O = oooO0o0;
        this.o0000OO0 = f;
        this.o0000OO = f2;
        this.o0000OOO = f3;
        this.o0000OOo = f4;
        this.o0000Oo0 = f5;
        this.o0000Oo = f6;
        this.o0000OoO = f7;
        this.o0000o0 = matrix;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        C5054OooO0o0 oooO0o0 = this.o0000o0O;
        oooO0o0.OooO0OO.setAlpha(C5010HISPj7KHQ7.Wja3o2vx62(this.o0000OO0, this.o0000OO, 0.0f, 0.2f, floatValue));
        float f = this.o0000OOO;
        float f2 = this.o0000OOo;
        float HISPj7KHQ7 = C5010HISPj7KHQ7.HISPj7KHQ7(f, f2, floatValue);
        FloatingActionButton floatingActionButton = oooO0o0.OooO0OO;
        floatingActionButton.setScaleX(HISPj7KHQ7);
        floatingActionButton.setScaleY(C5010HISPj7KHQ7.HISPj7KHQ7(this.o0000Oo0, f2, floatValue));
        float f3 = this.o0000Oo;
        float f4 = this.o0000OoO;
        oooO0o0.imageMatrixScale = C5010HISPj7KHQ7.HISPj7KHQ7(f3, f4, floatValue);
        float HISPj7KHQ72 = C5010HISPj7KHQ7.HISPj7KHQ7(f3, f4, floatValue);
        Matrix matrix = this.o0000o0;
        oooO0o0.DxDJysLV5r(HISPj7KHQ72, matrix);
        floatingActionButton.setImageMatrix(matrix);
    }
}
