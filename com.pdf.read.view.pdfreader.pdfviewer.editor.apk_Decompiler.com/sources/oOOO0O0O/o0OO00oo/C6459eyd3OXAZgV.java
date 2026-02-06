package oOOO0O0O.o0oo00Oo;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.C0368OooO0Oo;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import androidx.recyclerview.widget.RecyclerView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00OoO.C2451o0ooOO0;
import oOOO0O0O.o0oOoOoO.C6398OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oo00Oo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C6459eyd3OXAZgV extends OooO0OO {
    @NotNull
    private Context context;
    @NotNull
    private List<? extends Uri> listOfUri = EmptyList.INSTANCE;
    @NotNull
    private Function1<? super Uri, Unit> removeCallback;

    public C6459eyd3OXAZgV(Context context2, C6457HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(context2, "context");
        this.context = context2;
        this.removeCallback = hISPj7KHQ7;
    }

    public final List HISPj7KHQ7() {
        return this.listOfUri;
    }

    public final Function1 Wja3o2vx62() {
        return this.removeCallback;
    }

    public final void eyd3OXAZgV(ArrayList arrayList) {
        if (!C8255OooO0o0.OooO0o(this.listOfUri, arrayList)) {
            this.listOfUri = arrayList;
            notifyDataSetChanged();
        }
    }

    public final int getItemCount() {
        return this.listOfUri.size();
    }

    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        C8255OooO0o0.OooOOO0(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        C0368OooO0Oo itemAnimator = recyclerView.getItemAnimator();
        C2451o0ooOO0 o0oooo0 = itemAnimator instanceof C2451o0ooOO0 ? (C2451o0ooOO0) itemAnimator : null;
        if (o0oooo0 != null) {
            o0oooo0.HISPj7KHQ7 = false;
        }
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        C6458Wja3o2vx62 wja3o2vx62 = (C6458Wja3o2vx62) oooOO0o;
        C8255OooO0o0.OooOOO0(wja3o2vx62, "holder");
        wja3o2vx62.HISPj7KHQ7(i);
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        View inflate = LayoutInflater.from(this.context).inflate(R.layout.item_selected_image_preview, viewGroup, false);
        int i2 = R.id.cardBorder;
        if (((CardView) HISPj7KHQ7.OooOO0o(R.id.cardBorder, inflate)) != null) {
            i2 = R.id.cardImagePreview;
            if (((CardView) HISPj7KHQ7.OooOO0o(R.id.cardImagePreview, inflate)) != null) {
                i2 = R.id.conImagePreview;
                if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.conImagePreview, inflate)) != null) {
                    i2 = R.id.ivPreview;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.ivPreview, inflate);
                    if (appCompatImageView != null) {
                        i2 = R.id.ivRemove;
                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.ivRemove, inflate);
                        if (appCompatImageView2 != null) {
                            return new C6458Wja3o2vx62(this, new C6398OooO0Oo((ConstraintLayout) inflate, appCompatImageView, appCompatImageView2));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i2)));
    }
}
