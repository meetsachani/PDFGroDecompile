package oOOO0O0O.oOOO0oo;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KClass;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7;
import org.koin.core.scope.HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOO0oo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C9234HISPj7KHQ7 {
    public static final ViewModel HISPj7KHQ7(KClass kClass, ViewModelStore viewModelStore, String str, CreationExtras creationExtras, C9249HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72, Function0 function0) {
        String str2;
        C8255OooO0o0.OooOOO0(kClass, "vmClass");
        C8255OooO0o0.OooOOO0(viewModelStore, "viewModelStore");
        C8255OooO0o0.OooOOO0(creationExtras, "extras");
        C8255OooO0o0.OooOOO0(hISPj7KHQ72, "scope");
        Class OooOO0o = OooO0O0.OooOO0o(kClass);
        ViewModelProvider viewModelProvider = new ViewModelProvider(viewModelStore, new org.koin.androidx.viewmodel.factory.HISPj7KHQ7(kClass, hISPj7KHQ72, hISPj7KHQ7, function0), creationExtras);
        String canonicalName = OooOO0o.getCanonicalName();
        if (str == null) {
            if (hISPj7KHQ7 != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(hISPj7KHQ7.getValue());
                if (canonicalName == null || (str2 = "_".concat(canonicalName)) == null) {
                    str2 = "";
                }
                sb.append(str2);
                str = sb.toString();
            } else {
                str = null;
            }
        }
        return str != null ? viewModelProvider.get(str, OooOO0o) : viewModelProvider.get(OooOO0o);
    }
}
