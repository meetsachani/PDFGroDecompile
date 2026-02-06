package androidx.lifecycle;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public class ViewModelStore {
    private final Map<String, ViewModel> map = new LinkedHashMap();

    public final void clear() {
        for (ViewModel clear$lifecycle_viewmodel_release : this.map.values()) {
            clear$lifecycle_viewmodel_release.clear$lifecycle_viewmodel_release();
        }
        this.map.clear();
    }

    public final ViewModel get(String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        return this.map.get(str);
    }

    public final Set<String> keys() {
        return new HashSet(this.map.keySet());
    }

    public final void put(String str, ViewModel viewModel) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(viewModel, "viewModel");
        ViewModel put = this.map.put(str, viewModel);
        if (put != null) {
            put.clear$lifecycle_viewmodel_release();
        }
    }
}
