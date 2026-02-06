package com.google.firebase.analytics;

import android.os.Bundle;
import android.os.Parcelable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class ParametersBuilder {
    private final Bundle zza = new Bundle();

    public final Bundle getBundle() {
        return this.zza;
    }

    public final void param(String str, double d) {
        C8255OooO0o0.OooOOO0(str, "key");
        this.zza.putDouble(str, d);
    }

    public final void param(String str, long j) {
        C8255OooO0o0.OooOOO0(str, "key");
        this.zza.putLong(str, j);
    }

    public final void param(String str, Bundle bundle) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(bundle, "value");
        this.zza.putBundle(str, bundle);
    }

    public final void param(String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "value");
        this.zza.putString(str, str2);
    }

    public final void param(String str, Bundle[] bundleArr) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(bundleArr, "value");
        this.zza.putParcelableArray(str, (Parcelable[]) bundleArr);
    }
}
