package oOOO0O0O.o00ooO0O;

import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzfz;
import com.google.android.gms.internal.play_billing.zzga;
import com.google.android.gms.internal.play_billing.zzgd;
import com.google.android.gms.internal.play_billing.zzge;
import com.google.android.gms.internal.play_billing.zzgg;
import com.google.android.gms.internal.play_billing.zzgk;

/* renamed from: oOOO0O0O.o00ooO0O.OooOoo  reason: case insensitive filesystem */
public abstract /* synthetic */ class C3350OooOoo {
    static {
        int i = C3352OooOooO.HISPj7KHQ7;
    }

    public static zzga HISPj7KHQ7(int i, int i2, C3336OooO0o0 oooO0o0) {
        try {
            zzfz zzy = zzga.zzy();
            zzgg zzy2 = zzgk.zzy();
            zzy2.zzn(oooO0o0.Wja3o2vx62());
            zzy2.zzm(oooO0o0.HISPj7KHQ7());
            zzy2.zzo(i);
            zzy.zzl(zzy2);
            zzy.zzn(i2);
            return (zzga) zzy.zzf();
        } catch (Exception e) {
            zzb.zzl("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }

    public static zzga Wja3o2vx62(int i, int i2, C3336OooO0o0 oooO0o0, String str) {
        try {
            zzgg zzy = zzgk.zzy();
            zzy.zzn(oooO0o0.Wja3o2vx62());
            zzy.zzm(oooO0o0.HISPj7KHQ7());
            zzy.zzo(i);
            if (str != null) {
                zzy.zzl(str);
            }
            zzfz zzy2 = zzga.zzy();
            zzy2.zzl(zzy);
            zzy2.zzn(i2);
            return (zzga) zzy2.zzf();
        } catch (Exception e) {
            zzb.zzl("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }

    public static zzge eyd3OXAZgV(int i) {
        try {
            zzgd zzy = zzge.zzy();
            zzy.zzm(i);
            return (zzge) zzy.zzf();
        } catch (Exception e) {
            zzb.zzl("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
