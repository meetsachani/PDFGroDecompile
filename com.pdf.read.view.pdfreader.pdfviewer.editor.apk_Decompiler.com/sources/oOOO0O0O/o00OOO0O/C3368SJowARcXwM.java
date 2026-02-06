package oOOO0O0O.o00ooO0O;

import android.text.TextUtils;
import com.google.android.gms.internal.play_billing.zzaa;

/* renamed from: oOOO0O0O.o00ooO0O.SJowARcXwM  reason: case insensitive filesystem */
public final class C3368SJowARcXwM {
    /* access modifiers changed from: private */
    public OooOOO zza;
    /* access modifiers changed from: private */
    public String zzb;

    public final C3366OyIbF7L6XB HISPj7KHQ7() {
        zzaa.zzc(this.zza, "ProductDetails is required for constructing ProductDetailsParams.");
        if (this.zza.R7N8DF4OVS() != null) {
            zzaa.zzc(this.zzb, "offerToken is required for constructing ProductDetailsParams for subscriptions.");
        }
        return new C3366OyIbF7L6XB(this);
    }

    public final void Wja3o2vx62(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.zzb = str;
            return;
        }
        throw new IllegalArgumentException("offerToken can not be empty");
    }

    public final void eyd3OXAZgV(OooOOO oooOOO) {
        this.zza = oooOOO;
        if (oooOOO.eyd3OXAZgV() != null) {
            oooOOO.eyd3OXAZgV().getClass();
            OooOO0 eyd3OXAZgV = oooOOO.eyd3OXAZgV();
            if (eyd3OXAZgV.DxDJysLV5r() != null) {
                this.zzb = eyd3OXAZgV.DxDJysLV5r();
            }
        }
    }
}
