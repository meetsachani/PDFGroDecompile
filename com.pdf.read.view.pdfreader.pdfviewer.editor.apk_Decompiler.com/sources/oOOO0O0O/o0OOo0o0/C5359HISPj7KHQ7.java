package oOOO0O0O.o0Ooo0o0;

import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00oO0o.C3038OoooO;

/* renamed from: oOOO0O0O.o0Ooo0o0.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C5359HISPj7KHQ7 {
    private static final Map zza;
    private static final Map zzb;

    static {
        HashMap hashMap = new HashMap();
        zza = hashMap;
        HashMap hashMap2 = new HashMap();
        zzb = hashMap2;
        hashMap.put(-1, "The Play Store app is either not installed or not the official version.");
        hashMap.put(-2, "Call first requestReviewFlow to get the ReviewInfo.");
        hashMap.put(-100, "Retry with an exponential backoff. Consider filing a bug if fails consistently.");
        hashMap2.put(-1, "PLAY_STORE_NOT_FOUND");
        hashMap2.put(-2, "INVALID_REQUEST");
        hashMap2.put(-100, "INTERNAL_ERROR");
    }

    public static String HISPj7KHQ7(int i) {
        Map map = zza;
        Integer valueOf = Integer.valueOf(i);
        return !map.containsKey(valueOf) ? "" : C3038OoooO.OooO0o((String) map.get(valueOf), " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#", (String) zzb.get(valueOf), ")");
    }
}
