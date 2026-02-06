package com.google.android.gms.common.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.ApiKey;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.OooOo0.C0439OooO00o;
import oOOO0O0O.OoooOo0.C0798eyd3OXAZgV;
import oOOO0O0O.o000ooo0.OooOOO0;

public class AvailabilityException extends Exception {
    private final C0798eyd3OXAZgV zaa;

    public AvailabilityException(@NonNull C0798eyd3OXAZgV eyd3oxazgv) {
        this.zaa = eyd3oxazgv;
    }

    @NonNull
    public ConnectionResult getConnectionResult(@NonNull GoogleApi<? extends Api.ApiOptions> googleApi) {
        C0798eyd3OXAZgV eyd3oxazgv = this.zaa;
        ApiKey<? extends Api.ApiOptions> apiKey = googleApi.getApiKey();
        Object obj = eyd3oxazgv.get(apiKey);
        Preconditions.checkArgument(obj != null, OooOOO0.OooO00o("The given API (", apiKey.zaa(), ") was not part of the availability request."));
        return (ConnectionResult) Preconditions.checkNotNull((ConnectionResult) this.zaa.get(apiKey));
    }

    @NonNull
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = ((C0439OooO00o) this.zaa.keySet()).iterator();
        boolean z = true;
        while (it2.hasNext()) {
            ApiKey apiKey = (ApiKey) it2.next();
            ConnectionResult connectionResult = (ConnectionResult) Preconditions.checkNotNull((ConnectionResult) this.zaa.get(apiKey));
            z &= !connectionResult.isSuccess();
            arrayList.add(apiKey.zaa() + ": " + String.valueOf(connectionResult));
        }
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("None of the queried APIs are available. ");
        } else {
            sb.append("Some of the queried APIs are unavailable. ");
        }
        sb.append(TextUtils.join("; ", arrayList));
        return sb.toString();
    }

    @NonNull
    public ConnectionResult getConnectionResult(@NonNull HasApiKey<? extends Api.ApiOptions> hasApiKey) {
        C0798eyd3OXAZgV eyd3oxazgv = this.zaa;
        ApiKey<? extends Api.ApiOptions> apiKey = hasApiKey.getApiKey();
        Object obj = eyd3oxazgv.get(apiKey);
        Preconditions.checkArgument(obj != null, OooOOO0.OooO00o("The given API (", apiKey.zaa(), ") was not part of the availability request."));
        return (ConnectionResult) Preconditions.checkNotNull((ConnectionResult) this.zaa.get(apiKey));
    }
}
