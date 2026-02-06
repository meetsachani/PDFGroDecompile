package oOOO0O0O.o0oOoo0O;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.R;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o00OoO.C2408OooOooo;
import oOOO0O0O.o0oOoo.C6413Wja3o2vx62;
import oOOO0O0O.o0oooo00.C7123OooOOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oOoo0O.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6424Wja3o2vx62 extends C2408OooOooo {
    @NotNull
    private final C6413Wja3o2vx62 mAdapter;

    public C6424Wja3o2vx62(C6413Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "mAdapter");
        this.mAdapter = wja3o2vx62;
    }

    public final int DxDJysLV5r(RecyclerView recyclerView, C0372OooOO0o oooOO0o) {
        C8255OooO0o0.OooOOO0(recyclerView, "recyclerView");
        C8255OooO0o0.OooOOO0(oooOO0o, "viewHolder");
        return recyclerView.getLayoutManager() instanceof GridLayoutManager ? 983055 : 208947;
    }

    public final void HISPj7KHQ7(RecyclerView recyclerView, C0372OooOO0o oooOO0o) {
        C8255OooO0o0.OooOOO0(recyclerView, "recyclerView");
        C8255OooO0o0.OooOOO0(oooOO0o, "viewHolder");
        View view = oooOO0o.itemView;
        Object tag = view.getTag(R.id.item_touch_helper_previous_elevation);
        if (tag instanceof Float) {
            float floatValue = ((Float) tag).floatValue();
            int i = C1550OoooOo0.HISPj7KHQ7;
            C1545OoooO00.OooO0OO(view, floatValue);
        }
        view.setTag(R.id.item_touch_helper_previous_elevation, (Object) null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        oooOO0o.itemView.setAlpha(1.0f);
    }

    public final void R7N8DF4OVS(Canvas canvas, RecyclerView recyclerView, C0372OooOO0o oooOO0o, float f, float f2, int i, boolean z) {
        C8255OooO0o0.OooOOO0(canvas, "canvas");
        C8255OooO0o0.OooOOO0(recyclerView, "recyclerView");
        C8255OooO0o0.OooOOO0(oooOO0o, "viewHolder");
        if (i == 1) {
            oooOO0o.itemView.setAlpha((float) (((double) 1.0f) - (Math.abs((double) f) / ((double) oooOO0o.itemView.getWidth()))));
            oooOO0o.itemView.setTranslationX(f);
            return;
        }
        View view = oooOO0o.itemView;
        if (z && view.getTag(R.id.item_touch_helper_previous_elevation) == null) {
            int i2 = C1550OoooOo0.HISPj7KHQ7;
            Float valueOf = Float.valueOf(C1545OoooO00.BsUTWEAMAI(view));
            int childCount = recyclerView.getChildCount();
            float f3 = 0.0f;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = recyclerView.getChildAt(i3);
                if (childAt != view) {
                    int i4 = C1550OoooOo0.HISPj7KHQ7;
                    float BsUTWEAMAI = C1545OoooO00.BsUTWEAMAI(childAt);
                    if (BsUTWEAMAI > f3) {
                        f3 = BsUTWEAMAI;
                    }
                }
            }
            C1545OoooO00.OooO0OO(view, f3 + 1.0f);
            view.setTag(R.id.item_touch_helper_previous_elevation, valueOf);
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
    }

    public final void SJowARcXwM(C0372OooOO0o oooOO0o) {
        C8255OooO0o0.OooOOO0(oooOO0o, "viewHolder");
        C6413Wja3o2vx62 wja3o2vx62 = this.mAdapter;
        oooOO0o.getAdapterPosition();
        wja3o2vx62.getClass();
    }

    public final boolean cWbN6pumKk(RecyclerView recyclerView, C0372OooOO0o oooOO0o, C0372OooOO0o oooOO0o2) {
        C8255OooO0o0.OooOOO0(recyclerView, "recyclerView");
        C8255OooO0o0.OooOOO0(oooOO0o, "viewHolder");
        if (oooOO0o.getItemViewType() != oooOO0o2.getItemViewType()) {
            return false;
        }
        ((C7123OooOOOO) this.mAdapter).eyd3OXAZgV(oooOO0o.getAdapterPosition(), oooOO0o2.getAdapterPosition());
        return true;
    }
}
