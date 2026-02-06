package oOOO0O0O.o0oooo00;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import com.grow.commondata.utils.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import kotlin.Unit;
import oOOO0O0O.o0o0OoO.C6308Wja3o2vx62;
import oOOO0O0O.oO000oOO.C7240HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oooo00.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C7106BsUTWEAMAI extends OooO0OO {
    @Nullable
    private final ArrayList<C7240HISPj7KHQ7> colorModelArrayList;
    private int lastPost;
    @Nullable
    private final C7129eyd3OXAZgV listener;

    public C7106BsUTWEAMAI(ArrayList arrayList, int i, C7129eyd3OXAZgV eyd3oxazgv) {
        this.colorModelArrayList = arrayList;
        this.lastPost = i;
        this.listener = eyd3oxazgv;
    }

    public static Unit HISPj7KHQ7(C7106BsUTWEAMAI bsUTWEAMAI, C7107DxDJysLV5r dxDJysLV5r, C7240HISPj7KHQ7 hISPj7KHQ7, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        bsUTWEAMAI.notifyItemChanged(bsUTWEAMAI.lastPost);
        bsUTWEAMAI.notifyItemChanged(dxDJysLV5r.getAdapterPosition());
        bsUTWEAMAI.lastPost = dxDJysLV5r.getAdapterPosition();
        C7129eyd3OXAZgV eyd3oxazgv = bsUTWEAMAI.listener;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.onColorChanged(hISPj7KHQ7.HISPj7KHQ7());
        }
        return Unit.INSTANCE;
    }

    public final int getItemCount() {
        ArrayList<C7240HISPj7KHQ7> arrayList = this.colorModelArrayList;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        C7107DxDJysLV5r dxDJysLV5r = (C7107DxDJysLV5r) oooOO0o;
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "holder");
        ArrayList<C7240HISPj7KHQ7> arrayList = this.colorModelArrayList;
        C8255OooO0o0.OooOO0(arrayList);
        C7240HISPj7KHQ7 hISPj7KHQ7 = arrayList.get(i);
        C8255OooO0o0.OooOO0o(hISPj7KHQ7, "get(...)");
        C7240HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7;
        if (hISPj7KHQ72.eyd3OXAZgV()) {
            dxDJysLV5r.HISPj7KHQ7().setImageResource(R.drawable.ic_color_choosed_main);
        } else {
            dxDJysLV5r.HISPj7KHQ7().setImageResource(R.drawable.ic_color_choosed);
        }
        dxDJysLV5r.Wja3o2vx62().setBackgroundResource(hISPj7KHQ72.Wja3o2vx62());
        if (this.lastPost == i) {
            dxDJysLV5r.HISPj7KHQ7().setVisibility(0);
        } else {
            dxDJysLV5r.HISPj7KHQ7().setVisibility(8);
        }
        View view = dxDJysLV5r.itemView;
        C8255OooO0o0.OooOO0o(view, "itemView");
        HISPj7KHQ7.eyd3OXAZgV(view, new C6308Wja3o2vx62(this, 5, dxDJysLV5r, hISPj7KHQ72));
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_color, viewGroup, false);
        C8255OooO0o0.OooOO0(inflate);
        return new C7107DxDJysLV5r(inflate);
    }
}
