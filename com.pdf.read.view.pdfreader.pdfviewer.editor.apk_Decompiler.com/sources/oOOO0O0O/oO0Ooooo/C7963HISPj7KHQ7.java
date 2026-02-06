package oOOO0O0O.oO0OoOOO;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.round_corner.CornersHolder;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0OoOOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7963HISPj7KHQ7 {
    @NotNull
    private final CornersHolder cornersHolder;
    @NotNull
    private final Path path = new Path();
    @NotNull
    private RectF rectF = new RectF(0.0f, 0.0f, 0.0f, 0.0f);

    public C7963HISPj7KHQ7(CornersHolder cornersHolder2) {
        this.cornersHolder = cornersHolder2;
    }

    public final void HISPj7KHQ7(Canvas canvas, Function1 function1) {
        C8255OooO0o0.OooOOO0(canvas, "canvas");
        int save = canvas.save();
        canvas.clipPath(this.path);
        function1.invoke(canvas);
        canvas.restoreToCount(save);
    }

    public final void Wja3o2vx62(int i, int i2) {
        this.rectF = new RectF(0.0f, 0.0f, (float) i, (float) i2);
        this.path.reset();
        Path path2 = this.path;
        RectF rectF2 = this.rectF;
        float topLeftCornerRadius = this.cornersHolder.getTopLeftCornerRadius();
        float topRightCornerRadius = this.cornersHolder.getTopRightCornerRadius();
        float bottomRightCornerRadius = this.cornersHolder.getBottomRightCornerRadius();
        float bottomLeftCornerRadius = this.cornersHolder.getBottomLeftCornerRadius();
        C8255OooO0o0.OooOOO0(path2, "<this>");
        C8255OooO0o0.OooOOO0(rectF2, "rectF");
        path2.addRoundRect(rectF2, new float[]{topLeftCornerRadius, topLeftCornerRadius, topRightCornerRadius, topRightCornerRadius, bottomRightCornerRadius, bottomRightCornerRadius, bottomLeftCornerRadius, bottomLeftCornerRadius}, Path.Direction.CW);
        this.path.close();
    }
}
