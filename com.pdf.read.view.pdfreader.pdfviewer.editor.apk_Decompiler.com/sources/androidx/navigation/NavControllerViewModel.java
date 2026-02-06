package androidx.navigation;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOooo0o.C3508OooOo0o;

public final class NavControllerViewModel extends ViewModel implements C3508OooOo0o {
    /* access modifiers changed from: private */
    public static final ViewModelProvider.Factory FACTORY = new Object();
    public static final /* synthetic */ int o0000OO0 = 0;
    private final Map<String, ViewModelStore> viewModelStores = new LinkedHashMap();

    public final ViewModelStore BsUTWEAMAI(String str) {
        C8255OooO0o0.OooOOO0(str, "backStackEntryId");
        ViewModelStore viewModelStore = this.viewModelStores.get(str);
        if (viewModelStore != null) {
            return viewModelStore;
        }
        ViewModelStore viewModelStore2 = new ViewModelStore();
        this.viewModelStores.put(str, viewModelStore2);
        return viewModelStore2;
    }

    public final void DxDJysLV5r(String str) {
        C8255OooO0o0.OooOOO0(str, "backStackEntryId");
        ViewModelStore remove = this.viewModelStores.remove(str);
        if (remove != null) {
            remove.clear();
        }
    }

    public final void onCleared() {
        for (ViewModelStore clear : this.viewModelStores.values()) {
            clear.clear();
        }
        this.viewModelStores.clear();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavControllerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} ViewModelStores (");
        Iterator<String> it2 = this.viewModelStores.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "sb.toString()");
        return sb2;
    }
}
