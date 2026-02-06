package com.google.android.gms.internal.measurement;

import android.net.Uri;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.OoooOo0.C0798eyd3OXAZgV;

public final class zzjx {
    public static final /* synthetic */ int zza = 0;
    private static final C0798eyd3OXAZgV zzb = new C0787OooOOo();

    public static synchronized Uri zza(String str) {
        synchronized (zzjx.class) {
            C0798eyd3OXAZgV eyd3oxazgv = zzb;
            Uri uri = (Uri) eyd3oxazgv.get("com.google.android.gms.measurement");
            if (uri != null) {
                return uri;
            }
            Uri parse = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.measurement"))));
            eyd3oxazgv.put("com.google.android.gms.measurement", parse);
            return parse;
        }
    }
}
