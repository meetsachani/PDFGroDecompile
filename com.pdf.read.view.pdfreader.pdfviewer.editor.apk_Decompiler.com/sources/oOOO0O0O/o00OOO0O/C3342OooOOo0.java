package oOOO0O0O.o00ooO0O;

import com.google.android.gms.internal.play_billing.zzai;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: oOOO0O0O.o00ooO0O.OooOOo0  reason: case insensitive filesystem */
public final class C3342OooOOo0 {
    /* access modifiers changed from: private */
    public zzai zza;

    public final void HISPj7KHQ7(List list) {
        if (!list.isEmpty()) {
            HashSet hashSet = new HashSet();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C3343OooOOoo oooOOoo = (C3343OooOOoo) it2.next();
                if (!"play_pass_subs".equals(oooOOoo.Wja3o2vx62())) {
                    hashSet.add(oooOOoo.Wja3o2vx62());
                }
            }
            if (hashSet.size() <= 1) {
                this.zza = zzai.zzj(list);
                return;
            }
            throw new IllegalArgumentException("All products should be of the same product type.");
        }
        throw new IllegalArgumentException("Product list cannot be empty.");
    }
}
