package oOOO0O0O.o0OoOooO;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import oOOO0O0O.o0OoOoo.C5138HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OoOooO.OooO  reason: case insensitive filesystem */
public final class C5145OooO extends C5158OooOOO0 {
    private final C5155OooOO0O operation;
    private final float startX;
    private final float startY;

    public C5145OooO(C5155OooOO0O oooOO0O, float f, float f2) {
        this.operation = oooOO0O;
        this.startX = f;
        this.startY = f2;
    }

    public final void HISPj7KHQ7(Matrix matrix, C5138HISPj7KHQ7 hISPj7KHQ7, int i, Canvas canvas) {
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot((double) (this.operation.y - this.startY), (double) (this.operation.x - this.startX)), 0.0f);
        Matrix matrix2 = this.HISPj7KHQ7;
        matrix2.set(matrix);
        matrix2.preTranslate(this.startX, this.startY);
        matrix2.preRotate(Wja3o2vx62());
        hISPj7KHQ7.Wja3o2vx62(canvas, matrix2, rectF, i);
    }

    public final float Wja3o2vx62() {
        return (float) Math.toDegrees(Math.atan((double) ((this.operation.y - this.startY) / (this.operation.x - this.startX))));
    }
}
