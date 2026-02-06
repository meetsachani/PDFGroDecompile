package com.google.firebase.analytics.ktx;

import android.os.Bundle;
import android.os.Parcelable;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

@C8197BsUTWEAMAI
public final class ParametersBuilder {
    private final Bundle zza = new Bundle();

    public final Bundle getBundle() {
        return this.zza;
    }

    @C8197BsUTWEAMAI
    public final void param(String str, double d) {
        C8255OooO0o0.OooOOO0(str, "key");
        this.zza.putDouble(str, d);
    }

    @C8197BsUTWEAMAI
    public final void param(String str, long j) {
        C8255OooO0o0.OooOOO0(str, "key");
        this.zza.putLong(str, j);
    }

    @C8197BsUTWEAMAI
    public final void param(String str, Bundle bundle) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(bundle, "value");
        this.zza.putBundle(str, bundle);
    }

    @C8197BsUTWEAMAI
    public final void param(String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "value");
        this.zza.putString(str, str2);
    }

    @C8197BsUTWEAMAI
    public final void param(String str, Bundle[] bundleArr) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(bundleArr, "value");
        this.zza.putParcelableArray(str, (Parcelable[]) bundleArr);
    }
}
