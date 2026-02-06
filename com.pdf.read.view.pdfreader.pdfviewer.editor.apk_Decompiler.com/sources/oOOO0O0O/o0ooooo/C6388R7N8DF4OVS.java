package oOOO0O0O.o0oOoOo;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import com.bumptech.glide.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import kotlin.Unit;
import oOOO0O0O.o0O000oo.C3601OooO0o0;
import oOOO0O0O.o0O00OO.OooO;
import oOOO0O0O.o0O0O0oO.C3763HISPj7KHQ7;
import oOOO0O0O.o0o0OoO.C6308Wja3o2vx62;
import oOOO0O0O.o0oOoo.C6410OyIbF7L6XB;
import oOOO0O0O.o0oooooO.C7146HISPj7KHQ7;
import oOOO0O0O.oO0Ooooo.C8065Wja3o2vx62;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oOoOo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C6388R7N8DF4OVS extends OooO0OO {
    public boolean HISPj7KHQ7;
    @Nullable
    private ArrayList<C7146HISPj7KHQ7> arrayList;
    @NotNull
    private Context mContext;
    @Nullable
    private final C6410OyIbF7L6XB mListener;

    public C6388R7N8DF4OVS(Context context, ArrayList arrayList2, C6410OyIbF7L6XB oyIbF7L6XB) {
        C8255OooO0o0.OooOOO0(context, "mContext");
        this.mContext = context;
        this.arrayList = arrayList2;
        this.mListener = oyIbF7L6XB;
    }

    public static Unit HISPj7KHQ7(C7146HISPj7KHQ7 hISPj7KHQ7, C6385BsUTWEAMAI bsUTWEAMAI, C6388R7N8DF4OVS r7n8df4ovs, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        int i = C8065Wja3o2vx62.HISPj7KHQ7;
        C8065Wja3o2vx62.DxDJysLV5r(view);
        boolean z = true;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.eyd3OXAZgV = !hISPj7KHQ7.eyd3OXAZgV;
        }
        bsUTWEAMAI.eyd3OXAZgV().setVisibility((hISPj7KHQ7 == null || !hISPj7KHQ7.eyd3OXAZgV) ? 8 : 0);
        AppCompatCheckBox HISPj7KHQ72 = bsUTWEAMAI.HISPj7KHQ7();
        if (hISPj7KHQ7 == null || !hISPj7KHQ7.eyd3OXAZgV) {
            z = false;
        }
        HISPj7KHQ72.setChecked(z);
        C6410OyIbF7L6XB oyIbF7L6XB = r7n8df4ovs.mListener;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.Wja3o2vx62();
        }
        return Unit.INSTANCE;
    }

    public final void BsUTWEAMAI() {
        ArrayList<C7146HISPj7KHQ7> arrayList2 = this.arrayList;
        if (arrayList2 != null) {
            for (C7146HISPj7KHQ7 hISPj7KHQ7 : arrayList2) {
                hISPj7KHQ7.eyd3OXAZgV = false;
            }
        }
        this.HISPj7KHQ7 = false;
        notifyDataSetChanged();
    }

    public final void DxDJysLV5r() {
        ArrayList<C7146HISPj7KHQ7> arrayList2 = this.arrayList;
        if (arrayList2 != null) {
            for (C7146HISPj7KHQ7 hISPj7KHQ7 : arrayList2) {
                hISPj7KHQ7.eyd3OXAZgV = true;
            }
        }
        this.HISPj7KHQ7 = true;
        notifyDataSetChanged();
    }

    public final ArrayList Wja3o2vx62() {
        ArrayList arrayList2 = new ArrayList();
        ArrayList<C7146HISPj7KHQ7> arrayList3 = this.arrayList;
        if (arrayList3 != null) {
            int i = 0;
            for (T next : arrayList3) {
                int i2 = i + 1;
                if (i >= 0) {
                    if (((C7146HISPj7KHQ7) next).eyd3OXAZgV) {
                        arrayList2.add(Integer.valueOf(i));
                    }
                    i = i2;
                } else {
                    OooOO0O.o00oO0O();
                    throw null;
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList eyd3OXAZgV() {
        ArrayList arrayList2 = new ArrayList();
        ArrayList<C7146HISPj7KHQ7> arrayList3 = this.arrayList;
        if (arrayList3 != null) {
            for (C7146HISPj7KHQ7 hISPj7KHQ7 : arrayList3) {
                if (hISPj7KHQ7.eyd3OXAZgV) {
                    arrayList2.add(hISPj7KHQ7);
                }
            }
        }
        return arrayList2;
    }

    public final int getItemCount() {
        ArrayList<C7146HISPj7KHQ7> arrayList2 = this.arrayList;
        if (arrayList2 != null) {
            return arrayList2.size();
        }
        return 0;
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        C6385BsUTWEAMAI bsUTWEAMAI = (C6385BsUTWEAMAI) oooOO0o;
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "holder");
        ArrayList<C7146HISPj7KHQ7> arrayList2 = this.arrayList;
        Uri uri = null;
        C7146HISPj7KHQ7 hISPj7KHQ7 = arrayList2 != null ? arrayList2.get(i) : null;
        C3601OooO0o0 OooO0OO = HISPj7KHQ7.OooO0OO(this.mContext);
        if (hISPj7KHQ7 != null) {
            uri = hISPj7KHQ7.Wja3o2vx62;
        }
        OooO0OO.Wja3o2vx62(Drawable.class).Ooooo0o(uri).HISPj7KHQ7(new C3763HISPj7KHQ7().BsUTWEAMAI(OooO.HISPj7KHQ7)).OoooOoo(bsUTWEAMAI.Wja3o2vx62());
        bsUTWEAMAI.DxDJysLV5r().setText(String.valueOf(i + 1));
        if (hISPj7KHQ7 == null || !hISPj7KHQ7.eyd3OXAZgV) {
            bsUTWEAMAI.eyd3OXAZgV().setVisibility(8);
            bsUTWEAMAI.HISPj7KHQ7().setChecked(false);
        } else {
            bsUTWEAMAI.eyd3OXAZgV().setVisibility(0);
            bsUTWEAMAI.HISPj7KHQ7().setChecked(true);
        }
        View[] viewArr = {bsUTWEAMAI.itemView, bsUTWEAMAI.HISPj7KHQ7()};
        for (int i2 = 0; i2 < 2; i2++) {
            View view = viewArr[i2];
            C8255OooO0o0.OooOO0(view);
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(view, new C6308Wja3o2vx62(hISPj7KHQ7, 2, bsUTWEAMAI, this));
        }
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_preview, viewGroup, false);
        C8255OooO0o0.OooOO0o(inflate, "inflate(...)");
        return new C6385BsUTWEAMAI(inflate);
    }
}
