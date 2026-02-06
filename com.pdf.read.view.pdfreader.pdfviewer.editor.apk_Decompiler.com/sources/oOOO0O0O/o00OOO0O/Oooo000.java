package oOOO0O0O.o00ooO0O;

import android.content.Context;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzga;
import com.google.android.gms.internal.play_billing.zzge;
import com.google.android.gms.internal.play_billing.zzgt;
import com.google.android.gms.internal.play_billing.zzgu;
import com.google.android.gms.internal.play_billing.zzhd;
import com.google.android.gms.internal.play_billing.zzhe;
import com.google.android.gms.internal.play_billing.zzhl;

public final class Oooo000 implements C3352OooOooO {
    private zzgu zzb;
    private final C3355Oooo00O zzc;

    public Oooo000(Context context, zzgu zzgu) {
        this.zzc = new C3355Oooo00O(context);
        this.zzb = zzgu;
    }

    public final void BsUTWEAMAI(zzhl zzhl) {
        if (zzhl != null) {
            try {
                zzhd zzy = zzhe.zzy();
                zzy.zzn(this.zzb);
                zzy.zzo(zzhl);
                this.zzc.HISPj7KHQ7((zzhe) zzy.zzf());
            } catch (Throwable th) {
                zzb.zzl("BillingLogger", "Unable to log.", th);
            }
        }
    }

    public final void DxDJysLV5r(zzge zzge, int i) {
        try {
            zzgt zzgt = (zzgt) this.zzb.zzi();
            zzgt.zzl(i);
            this.zzb = (zzgu) zzgt.zzf();
            eyd3OXAZgV(zzge);
        } catch (Throwable th) {
            zzb.zzl("BillingLogger", "Unable to log.", th);
        }
    }

    public final void HISPj7KHQ7(zzga zzga) {
        if (zzga != null) {
            try {
                zzhd zzy = zzhe.zzy();
                zzy.zzn(this.zzb);
                zzy.zzl(zzga);
                this.zzc.HISPj7KHQ7((zzhe) zzy.zzf());
            } catch (Throwable th) {
                zzb.zzl("BillingLogger", "Unable to log.", th);
            }
        }
    }

    public final void Wja3o2vx62(zzga zzga, int i) {
        try {
            zzgt zzgt = (zzgt) this.zzb.zzi();
            zzgt.zzl(i);
            this.zzb = (zzgu) zzgt.zzf();
            HISPj7KHQ7(zzga);
        } catch (Throwable th) {
            zzb.zzl("BillingLogger", "Unable to log.", th);
        }
    }

    public final void eyd3OXAZgV(zzge zzge) {
        if (zzge != null) {
            try {
                zzhd zzy = zzhe.zzy();
                zzy.zzn(this.zzb);
                zzy.zzm(zzge);
                this.zzc.HISPj7KHQ7((zzhe) zzy.zzf());
            } catch (Throwable th) {
                zzb.zzl("BillingLogger", "Unable to log.", th);
            }
        }
    }
}
