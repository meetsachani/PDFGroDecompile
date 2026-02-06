package oOOO0O0O.o0oooOoO;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ImageView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.MergeChooseFileActivity;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0oooooo.C7164OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooOoO.OooOO0o  reason: case insensitive filesystem */
public final class C7050OooOO0o implements TextWatcher {
    public final /* synthetic */ MergeChooseFileActivity o0000OO;
    public final /* synthetic */ C7164OooOOO0 o0000OO0;

    public C7050OooOO0o(C7164OooOOO0 oooOOO0, MergeChooseFileActivity mergeChooseFileActivity) {
        this.o0000OO0 = oooOOO0;
        this.o0000OO = mergeChooseFileActivity;
    }

    public final void afterTextChanged(Editable editable) {
        int i = (editable == null || editable.length() != 0) ? R.drawable.serch_close : R.drawable.img_search_screen;
        ImageView imageView = this.o0000OO0.R7N8DF4OVS;
        C8255OooO0o0.OooOO0o(imageView, "ivClearSearch");
        OooO0O0.OooOoOO(imageView, i);
        String obj = editable != null ? editable.toString() : null;
        if (obj == null) {
            obj = "";
        }
        int i2 = MergeChooseFileActivity.o0000OOO;
        this.o0000OO.OooO(obj);
    }

    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
