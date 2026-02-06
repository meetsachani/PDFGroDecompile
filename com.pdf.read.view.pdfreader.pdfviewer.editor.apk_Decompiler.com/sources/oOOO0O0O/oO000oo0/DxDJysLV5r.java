package oOOO0O0O.oO000oO0;

import androidx.recyclerview.widget.RecyclerView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class DxDJysLV5r extends RecyclerView.OnScrollListener {
    public final /* synthetic */ MasterDocsFragment HISPj7KHQ7;

    public DxDJysLV5r(MasterDocsFragment masterDocsFragment) {
        this.HISPj7KHQ7 = masterDocsFragment;
    }

    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        HISPj7KHQ7 OooO0O0;
        C8255OooO0o0.OooOOO0(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        MasterDocsFragment masterDocsFragment = this.HISPj7KHQ7;
        if (i == 0) {
            HISPj7KHQ7 OooO0O02 = masterDocsFragment.masterAdapter;
            if (OooO0O02 != null) {
                OooO0O02.OooO(false);
            }
        } else if (i == 1 && (OooO0O0 = masterDocsFragment.masterAdapter) != null) {
            OooO0O0.OooO(true);
        }
    }

    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        C8255OooO0o0.OooOOO0(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        MasterDocsFragment masterDocsFragment = this.HISPj7KHQ7;
        if (i2 > 0) {
            HISPj7KHQ7 OooO0O0 = masterDocsFragment.masterAdapter;
            if (OooO0O0 != null) {
                OooO0O0.OooO(true);
                return;
            }
            return;
        }
        HISPj7KHQ7 OooO0O02 = masterDocsFragment.masterAdapter;
        if (OooO0O02 != null) {
            OooO0O02.OooO(false);
        }
    }
}
