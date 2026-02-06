package oOOO0O0O.o0oOoOo;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import com.bumptech.glide.HISPj7KHQ7;
import com.grow.pdfpro.ui.activities.ReorderPhotoActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Unit;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3601OooO0o0;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0oOoo.C6407BsUTWEAMAI;
import oOOO0O0O.o0oo0O0o.C6497BsUTWEAMAI;
import oOOO0O0O.o0oooooO.C7147Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oOoOo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C6386DxDJysLV5r extends OooO0OO implements C6497BsUTWEAMAI {
    @Nullable
    private final ArrayList<C7147Wja3o2vx62> arrayListPhoto;
    @NotNull
    private final Context mContext;
    @Nullable
    private final C6407BsUTWEAMAI mListener;

    public C6386DxDJysLV5r(Context context, ArrayList arrayList, SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(context, "mContext");
        this.mContext = context;
        this.arrayListPhoto = arrayList;
        this.mListener = sJowARcXwM;
        setHasStableIds(true);
    }

    public static Unit HISPj7KHQ7(C6386DxDJysLV5r dxDJysLV5r, C6390eyd3OXAZgV eyd3oxazgv, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        C6407BsUTWEAMAI bsUTWEAMAI = dxDJysLV5r.mListener;
        if (bsUTWEAMAI != null) {
            int adapterPosition = eyd3oxazgv.getAdapterPosition();
            ReorderPhotoActivity reorderPhotoActivity = (ReorderPhotoActivity) ((SJowARcXwM) bsUTWEAMAI).o0000OO;
            reorderPhotoActivity.arrayListPhoto.remove(adapterPosition);
            C6386DxDJysLV5r OooO0o = reorderPhotoActivity.adapter;
            if (OooO0o != null) {
                OooO0o.notifyItemRemoved(adapterPosition);
            }
            C6386DxDJysLV5r OooO0o2 = reorderPhotoActivity.adapter;
            if (OooO0o2 != null) {
                OooO0o2.notifyDataSetChanged();
            }
            if (reorderPhotoActivity.arrayListPhoto.isEmpty()) {
                reorderPhotoActivity.finish();
            }
        }
        return Unit.INSTANCE;
    }

    public final void Wja3o2vx62(int i, int i2) {
        Collections.swap(this.arrayListPhoto, i, i2);
    }

    public final int getItemCount() {
        ArrayList<C7147Wja3o2vx62> arrayList = this.arrayListPhoto;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final long getItemId(int i) {
        ArrayList<C7147Wja3o2vx62> arrayList = this.arrayListPhoto;
        C8255OooO0o0.OooOO0(arrayList);
        return (long) arrayList.get(i).Wja3o2vx62;
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        C6390eyd3OXAZgV eyd3oxazgv = (C6390eyd3OXAZgV) oooOO0o;
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "holder");
        ArrayList<C7147Wja3o2vx62> arrayList = this.arrayListPhoto;
        String str = null;
        C7147Wja3o2vx62 wja3o2vx62 = arrayList != null ? arrayList.get(i) : null;
        eyd3oxazgv.BsUTWEAMAI().setText(String.valueOf(eyd3oxazgv.getAdapterPosition() + 1));
        C3601OooO0o0 OooO0OO = HISPj7KHQ7.OooO0OO(this.mContext);
        if (wja3o2vx62 != null) {
            str = wja3o2vx62.HISPj7KHQ7;
        }
        OooO0OO.Wja3o2vx62(Drawable.class).OooooO0(str).OoooOoo(eyd3oxazgv.eyd3OXAZgV());
        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(eyd3oxazgv.DxDJysLV5r(), new C2516DxDJysLV5r(8, this, eyd3oxazgv));
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_photo, viewGroup, false);
        C8255OooO0o0.OooOO0(inflate);
        return new C6390eyd3OXAZgV(inflate);
    }
}
