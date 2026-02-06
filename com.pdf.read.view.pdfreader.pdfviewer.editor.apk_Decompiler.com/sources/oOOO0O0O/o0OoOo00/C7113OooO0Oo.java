package oOOO0O0O.o0oooo00;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oO000Ooo.OooOo00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oooo00.OooO0Oo  reason: case insensitive filesystem */
public final class C7113OooO0Oo extends OooO0OO {
    @NotNull
    private List<C7111OooO0O0> fileTypes;
    /* access modifiers changed from: private */
    @NotNull
    public Context mContext;
    /* access modifiers changed from: private */
    @NotNull
    public final Function1<C7111OooO0O0, Unit> onSetClickListener;

    public C7113OooO0Oo(Context context, List list, eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(context, "mContext");
        C8255OooO0o0.OooOOO0(list, "fileTypes");
        this.mContext = context;
        this.fileTypes = list;
        this.onSetClickListener = eyd3oxazgv;
    }

    public final int getItemCount() {
        return this.fileTypes.size();
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        C7112OooO0OO oooO0OO = (C7112OooO0OO) oooOO0o;
        C8255OooO0o0.OooOOO0(oooO0OO, "holder");
        oooO0OO.HISPj7KHQ7(this.fileTypes.get(i));
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_file_type, viewGroup, false);
        int i2 = R.id.btnSetDefault;
        TextView textView = (TextView) HISPj7KHQ7.OooOO0o(R.id.btnSetDefault, inflate);
        if (textView != null) {
            i2 = R.id.clTick;
            AppCompatImageView appCompatImageView = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.clTick, inflate);
            if (appCompatImageView != null) {
                i2 = R.id.tvFileType;
                TextView textView2 = (TextView) HISPj7KHQ7.OooOO0o(R.id.tvFileType, inflate);
                if (textView2 != null) {
                    return new C7112OooO0OO(this, new OooOo00((ConstraintLayout) inflate, textView, appCompatImageView, textView2));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i2)));
    }
}
