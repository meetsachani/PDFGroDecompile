package androidx.lifecycle;

import android.view.View;
import androidx.lifecycle.viewmodel.R;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoo.C8313OooO0Oo;

public final class ViewTreeViewModelStoreOwner {
    public static final ViewModelStoreOwner get(View view) {
        C8255OooO0o0.OooOOO0(view, "<this>");
        return (ViewModelStoreOwner) C8313OooO0Oo.eyd3OXAZgV(C8313OooO0Oo.SJowARcXwM(C8313OooO0Oo.DxDJysLV5r(ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$1.INSTANCE, view), ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$2.INSTANCE));
    }

    public static final void set(View view, ViewModelStoreOwner viewModelStoreOwner) {
        C8255OooO0o0.OooOOO0(view, "<this>");
        view.setTag(R.id.view_tree_view_model_store_owner, viewModelStoreOwner);
    }
}
