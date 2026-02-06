package oOOO0O0O.o0oooo0o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.ToolItem;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oooo0o.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7138Wja3o2vx62 extends OooO0OO {
    /* access modifiers changed from: private */
    @NotNull
    public final Function1<Integer, Unit> onClick;
    @NotNull
    private final List<ToolItem> tools;

    public C7138Wja3o2vx62(List list, eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(list, EventKeys.tools);
        this.tools = list;
        this.onClick = eyd3oxazgv;
    }

    public final int getItemCount() {
        return this.tools.size();
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        C7137HISPj7KHQ7 hISPj7KHQ7 = (C7137HISPj7KHQ7) oooOO0o;
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "holder");
        hISPj7KHQ7.HISPj7KHQ7(this.tools.get(i));
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_tool, viewGroup, false);
        C8255OooO0o0.OooOO0(inflate);
        return new C7137HISPj7KHQ7(this, inflate);
    }
}
