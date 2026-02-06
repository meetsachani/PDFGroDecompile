package oOOO0O0O.oO000oO0;

import androidx.recyclerview.widget.RecyclerView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class R7N8DF4OVS extends RecyclerView.OnScrollListener {
    public final /* synthetic */ MasterDocsFragment HISPj7KHQ7;

    public R7N8DF4OVS(MasterDocsFragment masterDocsFragment) {
        this.HISPj7KHQ7 = masterDocsFragment;
    }

    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        C8255OooO0o0.OooOOO0(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            this.HISPj7KHQ7.OooOO0o();
        }
    }
}
