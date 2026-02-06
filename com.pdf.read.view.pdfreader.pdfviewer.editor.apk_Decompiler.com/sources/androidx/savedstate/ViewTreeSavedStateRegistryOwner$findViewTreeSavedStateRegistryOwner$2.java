package androidx.savedstate;

import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00Ooo00.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ViewTreeSavedStateRegistryOwner$findViewTreeSavedStateRegistryOwner$2 extends Lambda implements Function1<View, SJowARcXwM> {
    public static final ViewTreeSavedStateRegistryOwner$findViewTreeSavedStateRegistryOwner$2 INSTANCE = new ViewTreeSavedStateRegistryOwner$findViewTreeSavedStateRegistryOwner$2();

    public ViewTreeSavedStateRegistryOwner$findViewTreeSavedStateRegistryOwner$2() {
        super(1);
    }

    public final SJowARcXwM invoke(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        Object tag = view.getTag(R.id.view_tree_saved_state_registry_owner);
        if (tag instanceof SJowARcXwM) {
            return (SJowARcXwM) tag;
        }
        return null;
    }
}
