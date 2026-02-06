package oOOO0O0O.o00ooO0O;

import android.text.TextUtils;

/* renamed from: oOOO0O0O.o00ooO0O.OooO00o  reason: case insensitive filesystem */
public final class C3331OooO00o {
    private String zza;
    private String zzb;
    /* access modifiers changed from: private */
    public boolean zzc;
    private int zzd = 0;

    public final C3332OooO0O0 HISPj7KHQ7() {
        boolean z = !TextUtils.isEmpty(this.zza) || !TextUtils.isEmpty((CharSequence) null);
        boolean isEmpty = true ^ TextUtils.isEmpty(this.zzb);
        if (z && isEmpty) {
            throw new IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
        } else if (this.zzc || z || isEmpty) {
            C3332OooO0O0 oooO0O0 = new C3332OooO0O0();
            oooO0O0.zza = this.zza;
            oooO0O0.zzc = this.zzd;
            oooO0O0.zzb = this.zzb;
            return oooO0O0;
        } else {
            throw new IllegalArgumentException("Old SKU purchase information(token/id) or original external transaction id must be provided.");
        }
    }
}
