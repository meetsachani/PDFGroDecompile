package oOOO0O0O.o0OOOoo0;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;
import java.util.Map;

public final class OooO00o implements BsUTWEAMAI {
    private static final String BACKEND_KEY_PREFIX = "backend:";
    private static final String TAG = "BackendRegistry";
    private final OyIbF7L6XB backendFactoryProvider;
    private final Map<String, OooO0OO> backends = new HashMap();
    private final cWbN6pumKk creationContextFactory;

    public OooO00o(Context context, cWbN6pumKk cwbn6pumkk) {
        OyIbF7L6XB oyIbF7L6XB = new OyIbF7L6XB(context);
        this.backendFactoryProvider = oyIbF7L6XB;
        this.creationContextFactory = cwbn6pumkk;
    }

    public final synchronized OooO0OO HISPj7KHQ7(String str) {
        if (this.backends.containsKey(str)) {
            return this.backends.get(str);
        }
        CctBackendFactory HISPj7KHQ7 = this.backendFactoryProvider.HISPj7KHQ7(str);
        if (HISPj7KHQ7 == null) {
            return null;
        }
        OooO0OO create = HISPj7KHQ7.create(this.creationContextFactory.HISPj7KHQ7(str));
        this.backends.put(str, create);
        return create;
    }
}
