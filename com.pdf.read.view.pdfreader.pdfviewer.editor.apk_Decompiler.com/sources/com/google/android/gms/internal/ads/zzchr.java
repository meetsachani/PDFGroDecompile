package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.net.Uri;

public final class zzchr implements zzhgr {
    private zzchr(zzchh zzchh) {
    }

    public static zzchr zza(zzchh zzchh) {
        return new zzchr(zzchh);
    }

    public final /* synthetic */ Object zzb() {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setPackage("com.android.vending");
        intent.setData(Uri.parse("https://play.google.com/d"));
        return intent;
    }
}
