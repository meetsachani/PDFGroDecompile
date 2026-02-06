package com.google.android.gms.ads.internal.util.client;

import android.util.JsonWriter;
import com.facebook.internal.NativeProtocol;

public final /* synthetic */ class zzi implements zzk {
    public final /* synthetic */ String zza;

    public /* synthetic */ zzi(String str) {
        this.zza = str;
    }

    public final void zza(JsonWriter jsonWriter) {
        int i = zzl.zza;
        jsonWriter.name("params").beginObject();
        String str = this.zza;
        if (str != null) {
            jsonWriter.name(NativeProtocol.BRIDGE_ARG_ERROR_DESCRIPTION).value(str);
        }
        jsonWriter.endObject();
    }
}
