package oOOO0O0O.o0o0OoO;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0oooooo.C7179OooOoo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0o0OoO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C6306DxDJysLV5r extends OooO0OO {
    /* access modifiers changed from: private */
    @Nullable
    public final Context context;
    @NotNull
    private final ArrayList<MasterDocsEntity> documentList;
    @NotNull
    private final Function1<MasterDocsEntity, Unit> onItemClick;

    public C6306DxDJysLV5r(Context context2, ArrayList arrayList, eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(arrayList, "documentList");
        this.context = context2;
        this.documentList = arrayList;
        this.onItemClick = eyd3oxazgv;
    }

    public final int getItemCount() {
        return this.documentList.size();
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        C6309eyd3OXAZgV eyd3oxazgv = (C6309eyd3OXAZgV) oooOO0o;
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "holder");
        if (i >= 0 && i < this.documentList.size()) {
            MasterDocsEntity masterDocsEntity = this.documentList.get(i);
            C8255OooO0o0.OooOO0o(masterDocsEntity, "get(...)");
            eyd3oxazgv.HISPj7KHQ7(masterDocsEntity, this.onItemClick);
        }
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        return new C6309eyd3OXAZgV(this, C7179OooOoo0.eyd3OXAZgV(LayoutInflater.from(viewGroup.getContext()), viewGroup));
    }
}
