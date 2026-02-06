package oOOO0O0O.o00ooO0O;

import com.google.android.gms.internal.play_billing.zzai;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00ooO0O.cWbN6pumKk  reason: case insensitive filesystem */
public final class C3370cWbN6pumKk {
    private String zza;
    private String zzb;
    private List zzc;
    private ArrayList zzd;
    private boolean zze;
    private C3331OooO00o zzf;

    public C3370cWbN6pumKk() {
        C3331OooO00o oooO00o = new C3331OooO00o();
        oooO00o.zzc = true;
        this.zzf = oooO00o;
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [java.lang.Object, oOOO0O0O.o00ooO0O.OooO0OO] */
    public final C3333OooO0OO HISPj7KHQ7() {
        ArrayList arrayList = this.zzd;
        boolean z = true;
        boolean z2 = arrayList != null && !arrayList.isEmpty();
        List list = this.zzc;
        boolean z3 = list != null && !list.isEmpty();
        if (!z2 && !z3) {
            throw new IllegalArgumentException("Details of the products must be provided.");
        } else if (!z2 || !z3) {
            if (!z2) {
                C3366OyIbF7L6XB oyIbF7L6XB = (C3366OyIbF7L6XB) this.zzc.get(0);
                int i = 0;
                while (i < this.zzc.size()) {
                    C3366OyIbF7L6XB oyIbF7L6XB2 = (C3366OyIbF7L6XB) this.zzc.get(i);
                    if (oyIbF7L6XB2 == null) {
                        throw new IllegalArgumentException("ProductDetailsParams cannot be null.");
                    } else if (i == 0 || oyIbF7L6XB2.HISPj7KHQ7().BsUTWEAMAI().equals(oyIbF7L6XB.HISPj7KHQ7().BsUTWEAMAI()) || oyIbF7L6XB2.HISPj7KHQ7().BsUTWEAMAI().equals("play_pass_subs")) {
                        i++;
                    } else {
                        throw new IllegalArgumentException("All products should have same ProductType.");
                    }
                }
                String SJowARcXwM = oyIbF7L6XB.HISPj7KHQ7().SJowARcXwM();
                for (C3366OyIbF7L6XB oyIbF7L6XB3 : this.zzc) {
                    if (!oyIbF7L6XB.HISPj7KHQ7().BsUTWEAMAI().equals("play_pass_subs") && !oyIbF7L6XB3.HISPj7KHQ7().BsUTWEAMAI().equals("play_pass_subs") && !SJowARcXwM.equals(oyIbF7L6XB3.HISPj7KHQ7().SJowARcXwM())) {
                        throw new IllegalArgumentException("All products must have the same package name.");
                    }
                }
            } else if (this.zzd.contains((Object) null)) {
                throw new IllegalArgumentException("SKU cannot be null.");
            } else if (this.zzd.size() > 1) {
                C2371HISPj7KHQ7.OooOo00(this.zzd.get(0));
                throw null;
            }
            ? obj = new Object();
            if (!z2) {
                if (!z3 || ((C3366OyIbF7L6XB) this.zzc.get(0)).HISPj7KHQ7().SJowARcXwM().isEmpty()) {
                    z = false;
                }
                obj.zza = z;
                obj.zzb = this.zza;
                obj.zzc = this.zzb;
                obj.zzd = this.zzf.HISPj7KHQ7();
                ArrayList arrayList2 = this.zzd;
                obj.zzf = arrayList2 != null ? new ArrayList(arrayList2) : new ArrayList();
                obj.zzg = this.zze;
                List list2 = this.zzc;
                obj.zze = list2 != null ? zzai.zzj(list2) : zzai.zzk();
                return obj;
            }
            C2371HISPj7KHQ7.OooOo00(this.zzd.get(0));
            throw null;
        } else {
            throw new IllegalArgumentException("Set SkuDetails or ProductDetailsParams, not both.");
        }
    }

    public final void Wja3o2vx62(ArrayList arrayList) {
        this.zzc = new ArrayList(arrayList);
    }
}
