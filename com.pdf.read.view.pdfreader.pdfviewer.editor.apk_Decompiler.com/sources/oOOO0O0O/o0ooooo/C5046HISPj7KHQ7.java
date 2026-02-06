package oOOO0O0O.o0OoOOo;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.imageview.ShapeableImageView;
import oOOO0O0O.o0OoOooO.C5165SJowARcXwM;

/* renamed from: oOOO0O0O.o0OoOOo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C5046HISPj7KHQ7 extends ViewOutlineProvider {
    public final /* synthetic */ ShapeableImageView HISPj7KHQ7;
    private final Rect rect = new Rect();

    public C5046HISPj7KHQ7(ShapeableImageView shapeableImageView) {
        this.HISPj7KHQ7 = shapeableImageView;
    }

    public final void getOutline(View view, Outline outline) {
        ShapeableImageView shapeableImageView = this.HISPj7KHQ7;
        if (shapeableImageView.shapeAppearanceModel != null) {
            if (shapeableImageView.shadowDrawable == null) {
                shapeableImageView.shadowDrawable = new C5165SJowARcXwM(shapeableImageView.shapeAppearanceModel);
            }
            shapeableImageView.destination.round(this.rect);
            shapeableImageView.shadowDrawable.setBounds(this.rect);
            shapeableImageView.shadowDrawable.getOutline(outline);
        }
    }
}
