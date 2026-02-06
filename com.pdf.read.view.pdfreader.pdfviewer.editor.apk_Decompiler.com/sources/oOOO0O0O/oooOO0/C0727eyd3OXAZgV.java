package oOOO0O0O.OoooO0;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;

/* renamed from: oOOO0O0O.OoooO0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C0727eyd3OXAZgV extends Drawable {
    public final ActionBarContainer HISPj7KHQ7;

    public C0727eyd3OXAZgV(ActionBarContainer actionBarContainer) {
        this.HISPj7KHQ7 = actionBarContainer;
    }

    public final void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.HISPj7KHQ7;
        if (actionBarContainer.o0000OOo) {
            Drawable drawable = actionBarContainer.o0000OOO;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.o0000OO0;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Drawable drawable3 = actionBarContainer.o0000OO;
        if (drawable3 != null && actionBarContainer.o0000Oo0) {
            drawable3.draw(canvas);
        }
    }

    public final int getOpacity() {
        return 0;
    }

    public final void getOutline(Outline outline) {
        ActionBarContainer actionBarContainer = this.HISPj7KHQ7;
        if (!actionBarContainer.o0000OOo) {
            Drawable drawable = actionBarContainer.o0000OO0;
            if (drawable != null) {
                drawable.getOutline(outline);
            }
        } else if (actionBarContainer.o0000OOO != null) {
            actionBarContainer.o0000OO0.getOutline(outline);
        }
    }

    public final void setAlpha(int i) {
    }

    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
