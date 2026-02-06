package oOOO0O0O.o0oo00O0;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import oOOO0O0O.o00OoO.C2432OooooO0;
import oOOO0O0O.o00OoO.C2448o00o0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class BsUTWEAMAI extends C2432OooooO0 {
    private final boolean includeEdge = false;
    private final int spacing;
    private final int spanCount;

    public BsUTWEAMAI(int i, int i2) {
        this.spanCount = i;
        this.spacing = i2;
    }

    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, C2448o00o0O o00o0o) {
        C8255OooO0o0.OooOOO0(rect, "outRect");
        C8255OooO0o0.OooOOO0(view, "view");
        C8255OooO0o0.OooOOO0(recyclerView, "parent");
        C8255OooO0o0.OooOOO0(o00o0o, "state");
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int i = this.spanCount;
        int i2 = childAdapterPosition % i;
        if (this.includeEdge) {
            int i3 = this.spacing;
            rect.left = i3 - ((i3 * i2) / i);
            rect.right = ((i2 + 1) * i3) / i;
            if (childAdapterPosition < i) {
                rect.top = i3;
            }
            rect.bottom = i3;
            return;
        }
        int i4 = this.spacing;
        rect.left = (i4 * i2) / i;
        rect.right = i4 - (((i2 + 1) * i4) / i);
        if (childAdapterPosition >= i) {
            rect.top = i4;
        }
    }
}
