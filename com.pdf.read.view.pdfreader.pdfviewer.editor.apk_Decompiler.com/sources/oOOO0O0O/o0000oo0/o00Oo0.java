package oOOO0O0O.o0000Oo0;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.compose.ui.platform.C0351OooO0oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class o00Oo0 extends ViewOutlineProvider {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ o00Oo0(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final void getOutline(View view, Outline outline) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C8255OooO0o0.OooOOO0(view, "view");
                C8255OooO0o0.OooOOO0(outline, "outline");
                Outline eyd3OXAZgV = ((C0351OooO0oo) view).outlineResolver.eyd3OXAZgV();
                C8255OooO0o0.OooOO0(eyd3OXAZgV);
                outline.set(eyd3OXAZgV);
                return;
            case 1:
                C8255OooO0o0.OooOOO0(view, "view");
                C8255OooO0o0.OooOOO0(outline, "result");
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                return;
            case 2:
                C8255OooO0o0.OooOOO0(view, "view");
                C8255OooO0o0.OooOOO0(outline, "result");
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                return;
            default:
                C8255OooO0o0.OooOOO0(view, "view");
                C8255OooO0o0.OooOOO0(outline, "result");
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                return;
        }
    }
}
