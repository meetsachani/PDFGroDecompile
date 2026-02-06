package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.HashMap;

public final class zzfqe {
    private static final HashMap zza = new HashMap();
    private final Context zzb;
    private final zzfqf zzc;
    private final zzfoi zzd;
    private final zzfod zze;
    @Nullable
    private zzfpt zzf;
    private final Object zzg = new Object();

    public zzfqe(@NonNull Context context, @NonNull zzfqf zzfqf, @NonNull zzfoi zzfoi, @NonNull zzfod zzfod, boolean z) {
        this.zzb = context;
        this.zzc = zzfqf;
        this.zzd = zzfoi;
        this.zze = zzfod;
    }

    private final synchronized Class zzd(@NonNull zzfpu zzfpu) throws zzfqd {
        try {
            String zzk = zzfpu.zza().zzk();
            HashMap hashMap = zza;
            Class cls = (Class) hashMap.get(zzk);
            if (cls != null) {
                return cls;
            }
            if (this.zze.zza(zzfpu.zzc())) {
                try {
                    File zzb2 = zzfpu.zzb();
                    if (!zzb2.exists()) {
                        zzb2.mkdirs();
                    }
                    Class<?> loadClass = new DexClassLoader(zzfpu.zzc().getAbsolutePath(), zzb2.getAbsolutePath(), (String) null, this.zzb.getClassLoader()).loadClass("com.google.ccc.abuse.droidguard.DroidGuard");
                    hashMap.put(zzk, loadClass);
                    return loadClass;
                } catch (ClassNotFoundException e) {
                    e = e;
                    throw new zzfqd(2008, e);
                } catch (SecurityException e2) {
                    e = e2;
                    throw new zzfqd(2008, e);
                } catch (IllegalArgumentException e3) {
                    e = e3;
                    throw new zzfqd(2008, e);
                }
            } else {
                throw new zzfqd(2026, "VM did not pass signature verification");
            }
        } catch (GeneralSecurityException e4) {
            throw new zzfqd(2026, (Throwable) e4);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Nullable
    public final zzfol zza() {
        zzfpt zzfpt;
        synchronized (this.zzg) {
            zzfpt = this.zzf;
        }
        return zzfpt;
    }

    @Nullable
    public final zzfpu zzb() {
        synchronized (this.zzg) {
            try {
                zzfpt zzfpt = this.zzf;
                if (zzfpt == null) {
                    return null;
                }
                zzfpu zzf2 = zzfpt.zzf();
                return zzf2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean zzc(@NonNull zzfpu zzfpu) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            zzfpt zzfpt = new zzfpt(zzd(zzfpu).getDeclaredConstructor(new Class[]{Context.class, String.class, byte[].class, Object.class, Bundle.class, Integer.TYPE}).newInstance(new Object[]{this.zzb, "msa-r", zzfpu.zze(), null, new Bundle(), 2}), zzfpu, this.zzc, this.zzd, false);
            if (zzfpt.zzh()) {
                int zze2 = zzfpt.zze();
                if (zze2 == 0) {
                    synchronized (this.zzg) {
                        zzfpt zzfpt2 = this.zzf;
                        if (zzfpt2 != null) {
                            try {
                                zzfpt2.zzg();
                            } catch (zzfqd e) {
                                this.zzd.zzc(e.zza(), -1, e);
                            }
                        }
                        this.zzf = zzfpt;
                    }
                    this.zzd.zzd(IronSourceError.ERROR_CAPPING_VALIDATION_FAILED, System.currentTimeMillis() - currentTimeMillis);
                    return true;
                }
                throw new zzfqd(4001, "ci: " + zze2);
            }
            throw new zzfqd(4000, "init failed");
        } catch (Exception e2) {
            throw new zzfqd(2004, (Throwable) e2);
        } catch (zzfqd e3) {
            this.zzd.zzc(e3.zza(), System.currentTimeMillis() - currentTimeMillis, e3);
            return false;
        } catch (Exception e4) {
            this.zzd.zzc(4010, System.currentTimeMillis() - currentTimeMillis, e4);
            return false;
        }
    }
}
