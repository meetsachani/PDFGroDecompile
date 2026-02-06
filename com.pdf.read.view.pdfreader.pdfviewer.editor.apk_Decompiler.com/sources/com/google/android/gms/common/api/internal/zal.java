package com.google.android.gms.common.api.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Iterator;
import java.util.Set;
import oOOO0O0O.OooOo0.C0439OooO00o;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.OoooOo0.C0798eyd3OXAZgV;

public final class zal {
    private final C0798eyd3OXAZgV zaa = new C0787OooOOo();
    private final C0798eyd3OXAZgV zab = new C0787OooOOo();
    private final TaskCompletionSource zac = new TaskCompletionSource();
    private int zad;
    private boolean zae = false;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.OoooOo0.OooOOo, oOOO0O0O.OoooOo0.eyd3OXAZgV] */
    /* JADX WARNING: type inference failed for: r0v3, types: [oOOO0O0O.OoooOo0.OooOOo, oOOO0O0O.OoooOo0.eyd3OXAZgV] */
    public zal(Iterable iterable) {
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            this.zaa.put(((HasApiKey) it2.next()).getApiKey(), (Object) null);
        }
        this.zad = ((C0798eyd3OXAZgV) ((C0439OooO00o) this.zaa.keySet()).o0000OO).size();
    }

    public final Task zaa() {
        return this.zac.getTask();
    }

    public final Set zab() {
        return this.zaa.keySet();
    }

    public final void zac(ApiKey apiKey, ConnectionResult connectionResult, @Nullable String str) {
        this.zaa.put(apiKey, connectionResult);
        this.zab.put(apiKey, str);
        this.zad--;
        if (!connectionResult.isSuccess()) {
            this.zae = true;
        }
        if (this.zad != 0) {
            return;
        }
        if (this.zae) {
            this.zac.setException(new AvailabilityException(this.zaa));
            return;
        }
        this.zac.setResult(this.zab);
    }
}
