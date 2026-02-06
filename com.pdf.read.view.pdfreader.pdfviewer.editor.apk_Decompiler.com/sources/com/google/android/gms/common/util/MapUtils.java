package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.HashMap;
import oOOO0O0O.OoooOoo.C0810OooO0o;

@KeepForSdk
public class MapUtils {
    @KeepForSdk
    public static void writeStringMapToJson(@NonNull StringBuilder sb, @NonNull HashMap<String, String> hashMap) {
        sb.append("{");
        boolean z = true;
        for (String next : hashMap.keySet()) {
            if (!z) {
                sb.append(",");
            }
            String str = hashMap.get(next);
            C0810OooO0o.OooOOoo(sb, "\"", next, "\":");
            if (str == null) {
                sb.append("null");
            } else {
                C0810OooO0o.OooOOoo(sb, "\"", str, "\"");
            }
            z = false;
        }
        sb.append("}");
    }
}
