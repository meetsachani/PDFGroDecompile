package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.os.Build;
import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.CrashConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.lang.reflect.Method;

final class zzqs {
    private long zzA;
    private long zzB;
    private long zzC;
    private long zzD;
    private boolean zzE;
    private long zzF;
    private zzdj zzG;
    boolean zza;
    private final zzqr zzb;
    private final long[] zzc;
    @Nullable
    private AudioTrack zzd;
    private int zze;
    @Nullable
    private zzqq zzf;
    private int zzg;
    private long zzh;
    private float zzi;
    private boolean zzj;
    private long zzk;
    private int zzl;
    private long zzm;
    private long zzn;
    @Nullable
    private Method zzo;
    private long zzp;
    private boolean zzq;
    private boolean zzr;
    private long zzs;
    private long zzt;
    private long zzu;
    private long zzv;
    private int zzw;
    private int zzx;
    private long zzy;
    private long zzz;

    public zzqs(zzqr zzqr) {
        this.zzb = zzqr;
        try {
            this.zzo = AudioTrack.class.getMethod("getLatency", (Class[]) null);
        } catch (NoSuchMethodException unused) {
        }
        this.zzc = new long[10];
        this.zzD = C.TIME_UNSET;
        this.zzC = C.TIME_UNSET;
        this.zzG = zzdj.zza;
    }

    private final long zzl() {
        if (this.zzy != C.TIME_UNSET) {
            return Math.min(this.zzB, zzo());
        }
        long zzb2 = this.zzG.zzb();
        if (zzb2 - this.zzt >= 5) {
            AudioTrack audioTrack = this.zzd;
            audioTrack.getClass();
            int playState = audioTrack.getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
                if (Build.VERSION.SDK_INT <= 29) {
                    if (playbackHeadPosition == 0) {
                        if (this.zzu <= 0 || playState != 3) {
                            playbackHeadPosition = 0;
                        } else if (this.zzz == C.TIME_UNSET) {
                            this.zzz = zzb2;
                        }
                    }
                    this.zzz = C.TIME_UNSET;
                }
                if (this.zzu > playbackHeadPosition) {
                    this.zzv++;
                }
                this.zzu = playbackHeadPosition;
            }
            this.zzt = zzb2;
        }
        return this.zzu + this.zzF + (this.zzv << 32);
    }

    private final long zzm(long j) {
        long max = Math.max(0, (this.zzx == 0 ? this.zzy != C.TIME_UNSET ? zzex.zzt(zzo(), this.zzg) : zzn() : zzex.zzq(j + this.zzm, this.zzi)) - this.zzp);
        return this.zzy != C.TIME_UNSET ? Math.min(zzex.zzt(this.zzB, this.zzg), max) : max;
    }

    private final long zzn() {
        return zzex.zzt(zzl(), this.zzg);
    }

    private final long zzo() {
        AudioTrack audioTrack = this.zzd;
        audioTrack.getClass();
        if (audioTrack.getPlayState() == 2) {
            return this.zzA;
        }
        return this.zzA + zzex.zzp(zzex.zzq(zzex.zzs(this.zzG.zzb()) - this.zzy, this.zzi), this.zzg);
    }

    private final void zzp() {
        this.zzm = 0;
        this.zzx = 0;
        this.zzw = 0;
        this.zzn = 0;
        this.zzC = C.TIME_UNSET;
        this.zzD = C.TIME_UNSET;
        this.zzj = false;
    }

    public final long zza() {
        Method method;
        AudioTrack audioTrack = this.zzd;
        audioTrack.getClass();
        if (audioTrack.getPlayState() == 3) {
            long zzc2 = this.zzG.zzc() / 1000;
            if (zzc2 - this.zzn >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) {
                long zzn2 = zzn();
                if (zzn2 != 0) {
                    long[] jArr = this.zzc;
                    jArr[this.zzw] = zzex.zzr(zzn2, this.zzi) - zzc2;
                    this.zzw = (this.zzw + 1) % 10;
                    int i = this.zzx;
                    if (i < 10) {
                        this.zzx = i + 1;
                    }
                    this.zzn = zzc2;
                    this.zzm = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = this.zzx;
                        if (i2 >= i3) {
                            break;
                        }
                        this.zzm = (jArr[i2] / ((long) i3)) + this.zzm;
                        i2++;
                    }
                }
            }
            if (this.zzr && (method = this.zzo) != null && zzc2 - this.zzs >= 500000) {
                try {
                    AudioTrack audioTrack2 = this.zzd;
                    audioTrack2.getClass();
                    String str = zzex.zza;
                    long intValue = (((long) ((Integer) method.invoke(audioTrack2, (Object[]) null)).intValue()) * 1000) - this.zzh;
                    this.zzp = intValue;
                    long max = Math.max(intValue, 0);
                    this.zzp = max;
                    if (max > 5000000) {
                        this.zzb.zza(max);
                        this.zzp = 0;
                    }
                } catch (Exception unused) {
                    this.zzo = null;
                }
                this.zzs = zzc2;
            }
            zzqq zzqq = this.zzf;
            zzqq.getClass();
            zzqq.zzb(zzc2, this.zzi, zzm(zzc2));
        }
        long zzc3 = this.zzG.zzc() / 1000;
        zzqq zzqq2 = this.zzf;
        zzqq2.getClass();
        boolean zzd2 = zzqq2.zzd();
        long zza2 = zzd2 ? zzqq2.zza(zzc3, this.zzi) : zzm(zzc3);
        if (audioTrack.getPlayState() == 3) {
            if (this.zza) {
                long j = this.zzk;
                if (j != C.TIME_UNSET && zza2 >= j && (zzd2 || !zzqq2.zze())) {
                    long zza3 = this.zzG.zza() - zzex.zzv(zzex.zzr(zza2 - j, this.zzi));
                    this.zzk = C.TIME_UNSET;
                    this.zzb.zzb(zza3);
                }
            }
            long j2 = this.zzD;
            if (j2 != C.TIME_UNSET) {
                long zzq2 = zzex.zzq(zzc3 - j2, this.zzi);
                long j3 = this.zzC + zzq2;
                int i4 = ((zza2 - this.zzC) > 0 ? 1 : ((zza2 - this.zzC) == 0 ? 0 : -1));
                long abs = Math.abs(j3 - zza2);
                if (i4 != 0 && abs < 1000000) {
                    long j4 = (zzq2 * 10) / 100;
                    zza2 = Math.max(j3 - j4, Math.min(zza2, j3 + j4));
                }
            }
            if (!this.zza && !this.zzj) {
                long j5 = this.zzC;
                if (j5 != C.TIME_UNSET && zza2 > j5) {
                    this.zzj = true;
                    String str2 = zzex.zza;
                    this.zzb.zzb(this.zzG.zza() - zzex.zzv(zzex.zzr(zzex.zzv(zza2 - j5), this.zzi)));
                }
            }
            this.zzD = zzc3;
            this.zzC = zza2;
        }
        return zza2;
    }

    public final void zzb(long j) {
        this.zzA = zzl();
        this.zzy = zzex.zzs(this.zzG.zzb());
        this.zzB = j;
    }

    public final void zzc() {
        zzp();
        this.zzd = null;
        this.zzf = null;
    }

    public final void zzd(AudioTrack audioTrack, boolean z, int i, int i2, int i3, boolean z2) {
        this.zzd = audioTrack;
        this.zze = i3;
        this.zzf = new zzqq(audioTrack, this.zzb);
        this.zzg = audioTrack.getSampleRate();
        boolean zzK = zzex.zzK(i);
        this.zzr = zzK;
        this.zzh = zzK ? zzex.zzt((long) (i3 / i2), this.zzg) : -9223372036854775807L;
        this.zzu = 0;
        this.zzv = 0;
        this.zzE = false;
        this.zzF = 0;
        this.zzq = false;
        this.zzy = C.TIME_UNSET;
        this.zzz = C.TIME_UNSET;
        this.zzs = 0;
        this.zzp = 0;
        this.zzi = 1.0f;
        this.zzl = 0;
        this.zzk = C.TIME_UNSET;
        this.zza = z2;
    }

    public final void zze(zzdj zzdj) {
        this.zzG = zzdj;
    }

    public final void zzf() {
        if (this.zzy != C.TIME_UNSET) {
            this.zzy = zzex.zzs(this.zzG.zzb());
        }
        this.zzk = zzn();
        zzqq zzqq = this.zzf;
        zzqq.getClass();
        zzqq.zzc();
    }

    public final boolean zzg(long j) {
        return j > zzex.zzp(zza(), this.zzg);
    }

    public final boolean zzh() {
        AudioTrack audioTrack = this.zzd;
        audioTrack.getClass();
        return audioTrack.getPlayState() == 3;
    }

    public final boolean zzi(long j) {
        return this.zzz != C.TIME_UNSET && j > 0 && this.zzG.zzb() - this.zzz >= 200;
    }

    public final boolean zzj(long j) {
        AudioTrack audioTrack = this.zzd;
        audioTrack.getClass();
        audioTrack.getPlayState();
        AudioTrack audioTrack2 = this.zzd;
        audioTrack2.getClass();
        int underrunCount = audioTrack2.getUnderrunCount();
        boolean z = underrunCount > this.zzl;
        this.zzl = underrunCount;
        if (z) {
            this.zzb.zze(this.zze, zzex.zzv(this.zzh));
        }
        return true;
    }

    public final boolean zzk() {
        zzp();
        if (this.zzy == C.TIME_UNSET) {
            zzqq zzqq = this.zzf;
            zzqq.getClass();
            zzqq.zzc();
            return true;
        }
        this.zzA = zzl();
        return false;
    }
}
