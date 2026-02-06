package oOOO0O0O.o0oo0000;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.OooOO0O;
import androidx.fragment.app.OooOOO0;
import com.grow.pdfpro.photopick.internal.entity.Item;
import java.util.ArrayList;
import oOOO0O0O.o0oOoooo.C6441HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooO00o extends OooOOO0 {
    @NotNull
    private final ArrayList<Item> mItems = new ArrayList<>();
    @Nullable
    private final OyIbF7L6XB mListener;

    public OooO00o(OooOO0O oooOO0O) {
        super(oooOO0O);
    }

    public final C6441HISPj7KHQ7 HISPj7KHQ7(int i) {
        C6441HISPj7KHQ7 hISPj7KHQ7 = new C6441HISPj7KHQ7();
        Bundle bundle = new Bundle();
        bundle.putParcelable("args_item", this.mItems.get(i));
        hISPj7KHQ7.setArguments(bundle);
        return hISPj7KHQ7;
    }

    public final void Wja3o2vx62(ArrayList arrayList) {
        this.mItems.addAll(arrayList);
    }

    public final Item eyd3OXAZgV(int i) {
        return this.mItems.get(i);
    }

    public final int getCount() {
        return this.mItems.size();
    }

    public final void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        C8255OooO0o0.OooOOO0(viewGroup, "container");
        C8255OooO0o0.OooOOO0(obj, "object");
        super.setPrimaryItem(viewGroup, i, obj);
    }
}
