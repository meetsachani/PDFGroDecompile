package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;

public final class zzgff {
    private final List zza = new ArrayList();
    private final zzgnh zzb = zzgnh.zza;
    private boolean zzc = false;

    /* access modifiers changed from: private */
    public final void zzd() {
        for (zzgfd zzi : this.zza) {
            zzi.zza = false;
        }
    }

    public final zzgff zza(zzgfd zzgfd) {
        if (zzgfd.zzf == null) {
            if (zzgfd.zza) {
                zzd();
            }
            zzgfd.zzf = this;
            this.zza.add(zzgfd);
            return this;
        }
        throw new IllegalStateException("Entry has already been added to a KeysetHandle.Builder");
    }

    public final zzgfi zzb() throws GeneralSecurityException {
        byte b2;
        int i;
        char c = 1;
        if (!this.zzc) {
            this.zzc = true;
            List<zzgfd> list = this.zza;
            zzguj zzc2 = zzgun.zzc();
            ArrayList arrayList = new ArrayList(list.size());
            byte b3 = 0;
            int i2 = 0;
            while (i2 < list.size() - 1) {
                int i3 = i2 + 1;
                if (((zzgfd) list.get(i2)).zze != zzgfe.zza || ((zzgfd) list.get(i3)).zze == zzgfe.zza) {
                    i2 = i3;
                } else {
                    throw new GeneralSecurityException("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
                }
            }
            HashSet hashSet = new HashSet();
            Integer num = null;
            for (zzgfd zzgfd : list) {
                zzgfb unused = zzgfd.zzb;
                if (zzgfd.zze != null) {
                    if (zzgfd.zze == zzgfe.zza) {
                        b2 = b3;
                        while (true) {
                            if (b2 != 0 && !hashSet.contains(Integer.valueOf(b2))) {
                                break;
                            }
                            int i4 = zzgpj.zza;
                            b2 = b3;
                            while (b2 == 0) {
                                byte[] zzb2 = zzgpa.zzb(4);
                                b2 = (zzb2[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((zzb2[b3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((zzb2[c] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((zzb2[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
                            }
                        }
                    } else {
                        zzgfe unused2 = zzgfd.zze;
                        b2 = b3;
                    }
                    Integer valueOf = Integer.valueOf(b2);
                    if (!hashSet.contains(valueOf)) {
                        hashSet.add(valueOf);
                        zzgez unused3 = zzgfd.zzc;
                        zzgez zza2 = zzgno.zzb().zza(zzgfd.zzd, c != zzgfd.zzd.zza() ? null : valueOf);
                        zzgfg zzgfg = r14;
                        zzgfg zzgfg2 = new zzgfg(zza2, zzgfd.zzb, b2, zzgfd.zza, (zzgfh) null);
                        zzgfb zzb3 = zzgfd.zzb;
                        zzgox zzgox = (zzgox) zzgny.zzc().zzd(zza2, zzgox.class, zzgfn.zza());
                        Integer zzf = zzgox.zzf();
                        if (zzf == null || zzf.intValue() == b2) {
                            zzgfb zzgfb = zzgfb.zza;
                            if (zzgfb.equals(zzb3)) {
                                i = 3;
                            } else if (zzgfb.zzb.equals(zzb3)) {
                                i = 4;
                            } else if (zzgfb.zzc.equals(zzb3)) {
                                i = 5;
                            } else {
                                throw new IllegalStateException("Unknown key status");
                            }
                            zzguk zzc3 = zzgul.zzc();
                            zzgty zza3 = zzgub.zza();
                            zza3.zzb(zzgox.zzg());
                            zza3.zzc(zzgox.zze());
                            zza3.zza(zzgox.zzb());
                            zzc3.zza(zza3);
                            zzc3.zzd(i);
                            zzc3.zzb(b2);
                            zzc3.zzc(zzgox.zzc());
                            zzc2.zza((zzgul) zzc3.zzbr());
                            if (zzgfd.zza) {
                                if (num != null) {
                                    throw new GeneralSecurityException("Two primaries were set");
                                } else if (zzgfd.zzb == zzgfb) {
                                    num = valueOf;
                                } else {
                                    throw new GeneralSecurityException("Primary key is not enabled");
                                }
                            }
                            arrayList.add(zzgfg);
                            c = 1;
                            b3 = 0;
                        } else {
                            throw new GeneralSecurityException("Wrong ID set for key with ID requirement");
                        }
                    } else {
                        throw new GeneralSecurityException(OooOOO0.SJowARcXwM("Id ", b2, " is used twice in the keyset"));
                    }
                } else {
                    throw new GeneralSecurityException("No ID was set (with withFixedId or withRandomId)");
                }
            }
            if (num != null) {
                zzc2.zzb(num.intValue());
                zzgun zzgun = (zzgun) zzc2.zzbr();
                zzgfi.zzj(zzgun);
                return new zzgfi(zzgun, arrayList, this.zzb);
            }
            throw new GeneralSecurityException("No primary was set");
        }
        throw new GeneralSecurityException("KeysetHandle.Builder#build must only be called once");
    }
}
