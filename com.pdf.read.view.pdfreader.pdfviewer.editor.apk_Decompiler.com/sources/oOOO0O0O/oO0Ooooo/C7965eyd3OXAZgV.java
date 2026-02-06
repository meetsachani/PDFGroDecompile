package oOOO0O0O.oO0OoOOO;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.round_corner.CornersHolder;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0OoOOO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7965eyd3OXAZgV extends ViewOutlineProvider {
    @NotNull
    private final CornersHolder cornersHolder;

    public C7965eyd3OXAZgV(CornersHolder cornersHolder2) {
        this.cornersHolder = cornersHolder2;
    }

    public final void getOutline(View view, Outline outline) {
        C8255OooO0o0.OooOOO0(view, "view");
        C8255OooO0o0.OooOOO0(outline, "outline");
        Path path = new Path();
        RectF rectF = new RectF(0.0f, 0.0f, (float) view.getMeasuredWidth(), (float) view.getMeasuredHeight());
        CornersHolder cornersHolder2 = this.cornersHolder;
        C8255OooO0o0.OooOOO0(cornersHolder2, "cornersHolder");
        float topLeftCornerRadius = cornersHolder2.getTopLeftCornerRadius();
        float topRightCornerRadius = cornersHolder2.getTopRightCornerRadius();
        float bottomRightCornerRadius = cornersHolder2.getBottomRightCornerRadius();
        float bottomLeftCornerRadius = cornersHolder2.getBottomLeftCornerRadius();
        path.addRoundRect(rectF, new float[]{topLeftCornerRadius, topLeftCornerRadius, topRightCornerRadius, topRightCornerRadius, bottomRightCornerRadius, bottomRightCornerRadius, bottomLeftCornerRadius, bottomLeftCornerRadius}, Path.Direction.CW);
        path.close();
        if (DeviceExtKt.BsUTWEAMAI()) {
            outline.setPath(path);
        } else {
            outline.setConvexPath(path);
        }
    }
}
