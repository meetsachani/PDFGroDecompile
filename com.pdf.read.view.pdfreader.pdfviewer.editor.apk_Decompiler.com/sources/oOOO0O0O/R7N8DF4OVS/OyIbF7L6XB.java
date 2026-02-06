package oOOO0O0O.R7N8DF4OVS;

import com.moloco.sdk.acm.db.HISPj7KHQ7;
import oOOO0O0O.OooOO0.C0416OooOoO;

public final class OyIbF7L6XB {
    private final SJowARcXwM a;

    /* renamed from: b  reason: collision with root package name */
    private final OooO00o f3634b;

    public OyIbF7L6XB(OooO00o oooO00o, SJowARcXwM sJowARcXwM) {
        this.a = sJowARcXwM;
        this.f3634b = oooO00o;
    }

    public final C0416OooOoO HISPj7KHQ7() {
        Class<C0416OooOoO> cls = C0416OooOoO.class;
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            String concat = "android.archv1.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName);
            C0416OooOoO HISPj7KHQ7 = this.f3634b.HISPj7KHQ7(concat);
            if (cls.isInstance(HISPj7KHQ7)) {
                return HISPj7KHQ7;
            }
            ((HISPj7KHQ7) this.a).getClass();
            C0416OooOoO oooOoO = new C0416OooOoO();
            this.f3634b.eyd3OXAZgV(concat, oooOoO);
            return oooOoO;
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
