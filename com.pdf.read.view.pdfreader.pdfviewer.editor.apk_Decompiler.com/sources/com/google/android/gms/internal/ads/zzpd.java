package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.Executor;
import oOOO0O0O.o00O00o.C1938OooO;
import oOOO0O0O.o00O00o.C1946OooO0oo;

public final class zzpd implements zzmr, zzpe {
    private boolean zzA;
    private final Context zza;
    private final Executor zzb = zzde.zza();
    private final zzpf zzc;
    private final PlaybackSession zzd;
    private final long zze = SystemClock.elapsedRealtime();
    private final zzbk zzf = new zzbk();
    private final zzbj zzg = new zzbj();
    private final HashMap zzh = new HashMap();
    private final HashMap zzi = new HashMap();
    @Nullable
    private String zzj;
    @Nullable
    private PlaybackMetrics.Builder zzk;
    private int zzl;
    private int zzm = 0;
    private int zzn = 0;
    @Nullable
    private zzba zzo;
    @Nullable
    private zzpc zzp;
    @Nullable
    private zzpc zzq;
    @Nullable
    private zzpc zzr;
    @Nullable
    private zzz zzs;
    @Nullable
    private zzz zzt;
    @Nullable
    private zzz zzu;
    private boolean zzv;
    private boolean zzw;
    private int zzx;
    private int zzy;
    private int zzz;

    private zzpd(Context context, PlaybackSession playbackSession) {
        this.zza = context.getApplicationContext();
        this.zzd = playbackSession;
        zzow zzow = new zzow(zzow.zza);
        this.zzc = zzow;
        zzow.zzh(this);
    }

    private final void zzA(zzbl zzbl, @Nullable zzvh zzvh) {
        int zza2;
        PlaybackMetrics.Builder builder = this.zzk;
        if (zzvh != null && (zza2 = zzbl.zza(zzvh.zza)) != -1) {
            zzbj zzbj = this.zzg;
            int i = 0;
            zzbl.zzd(zza2, zzbj, false);
            zzbk zzbk = this.zzf;
            zzbl.zze(zzbj.zzc, zzbk, 0);
            zzak zzak = zzbk.zzd.zzb;
            int i2 = 2;
            if (zzak != null) {
                int zzo2 = zzex.zzo(zzak.zza);
                i = zzo2 != 0 ? zzo2 != 1 ? zzo2 != 2 ? 1 : 4 : 5 : 3;
            }
            builder.setStreamType(i);
            long j = zzbk.zzm;
            if (j != C.TIME_UNSET && !zzbk.zzk && !zzbk.zzi && !zzbk.zzb()) {
                builder.setMediaDurationMillis(zzex.zzv(j));
            }
            if (true != zzbk.zzb()) {
                i2 = 1;
            }
            builder.setPlaybackType(i2);
            this.zzA = true;
        }
    }

    private final void zzB(long j, @Nullable zzz zzz2, int i) {
        if (!Objects.equals(this.zzs, zzz2)) {
            int i2 = this.zzs == null ? 1 : 0;
            this.zzs = zzz2;
            zzC(1, j, zzz2, i2);
        }
    }

    private final void zzC(int i, long j, @Nullable zzz zzz2, int i2) {
        TrackChangeEvent.Builder OooO0o = C1946OooO0oo.OooO0Oo(i).setTimeSinceCreatedMillis(j - this.zze);
        if (zzz2 != null) {
            OooO0o.setTrackState(1);
            OooO0o.setTrackChangeReason(i2 != 1 ? 1 : 2);
            String str = zzz2.zzn;
            if (str != null) {
                OooO0o.setContainerMimeType(str);
            }
            String str2 = zzz2.zzo;
            if (str2 != null) {
                OooO0o.setSampleMimeType(str2);
            }
            String str3 = zzz2.zzk;
            if (str3 != null) {
                OooO0o.setCodecName(str3);
            }
            int i3 = zzz2.zzj;
            if (i3 != -1) {
                OooO0o.setBitrate(i3);
            }
            int i4 = zzz2.zzv;
            if (i4 != -1) {
                OooO0o.setWidth(i4);
            }
            int i5 = zzz2.zzw;
            if (i5 != -1) {
                OooO0o.setHeight(i5);
            }
            int i6 = zzz2.zzG;
            if (i6 != -1) {
                OooO0o.setChannelCount(i6);
            }
            int i7 = zzz2.zzH;
            if (i7 != -1) {
                OooO0o.setAudioSampleRate(i7);
            }
            String str4 = zzz2.zzd;
            if (str4 != null) {
                String str5 = zzex.zza;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                OooO0o.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    OooO0o.setLanguageRegion((String) obj);
                }
            }
            float f = zzz2.zzz;
            if (f != -1.0f) {
                OooO0o.setVideoFrameRate(f);
            }
        } else {
            OooO0o.setTrackState(0);
        }
        this.zzA = true;
        this.zzb.execute(new zzox(this, OooO0o.build()));
    }

    private final boolean zzD(@Nullable zzpc zzpc) {
        if (zzpc == null) {
            return false;
        }
        return zzpc.zzc.equals(this.zzc.zze());
    }

    @Nullable
    public static zzpd zzb(Context context) {
        MediaMetricsManager SJowARcXwM = C1938OooO.SJowARcXwM(context.getSystemService("media_metrics"));
        if (SJowARcXwM == null) {
            return null;
        }
        return new zzpd(context, SJowARcXwM.createPlaybackSession());
    }

    private static int zzw(int i) {
        switch (zzex.zzl(i)) {
            case 6002:
                return 24;
            case 6003:
                return 28;
            case 6004:
                return 25;
            case 6005:
                return 26;
            default:
                return 27;
        }
    }

    private final void zzx() {
        PlaybackMetrics.Builder builder = this.zzk;
        if (builder != null && this.zzA) {
            builder.setAudioUnderrunCount(this.zzz);
            this.zzk.setVideoFramesDropped(this.zzx);
            this.zzk.setVideoFramesPlayed(this.zzy);
            Long l = (Long) this.zzh.get(this.zzj);
            this.zzk.setNetworkTransferDurationMillis(l == null ? 0 : l.longValue());
            Long l2 = (Long) this.zzi.get(this.zzj);
            this.zzk.setNetworkBytesRead(l2 == null ? 0 : l2.longValue());
            this.zzk.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            this.zzb.execute(new zzpa(this, this.zzk.build()));
        }
        this.zzk = null;
        this.zzj = null;
        this.zzz = 0;
        this.zzx = 0;
        this.zzy = 0;
        this.zzs = null;
        this.zzt = null;
        this.zzu = null;
        this.zzA = false;
    }

    private final void zzy(long j, @Nullable zzz zzz2, int i) {
        if (!Objects.equals(this.zzt, zzz2)) {
            int i2 = this.zzt == null ? 1 : 0;
            this.zzt = zzz2;
            zzC(0, j, zzz2, i2);
        }
    }

    private final void zzz(long j, @Nullable zzz zzz2, int i) {
        if (!Objects.equals(this.zzu, zzz2)) {
            int i2 = this.zzu == null ? 1 : 0;
            this.zzu = zzz2;
            zzC(2, j, zzz2, i2);
        }
    }

    public final LogSessionId zza() {
        return this.zzd.getSessionId();
    }

    public final /* synthetic */ void zze(zzmp zzmp, zzz zzz2, zzie zzie) {
    }

    public final void zzf(zzmp zzmp, int i, long j, long j2) {
        zzvh zzvh = zzmp.zzd;
        if (zzvh != null) {
            String zzf2 = this.zzc.zzf(zzmp.zzb, zzvh);
            HashMap hashMap = this.zzi;
            Long l = (Long) hashMap.get(zzf2);
            HashMap hashMap2 = this.zzh;
            Long l2 = (Long) hashMap2.get(zzf2);
            long j3 = 0;
            hashMap.put(zzf2, Long.valueOf((l == null ? 0 : l.longValue()) + j));
            if (l2 != null) {
                j3 = l2.longValue();
            }
            hashMap2.put(zzf2, Long.valueOf(j3 + ((long) i)));
        }
    }

    public final void zzg(zzmp zzmp, zzvd zzvd) {
        zzvh zzvh = zzmp.zzd;
        if (zzvh != null) {
            zzz zzz2 = zzvd.zzb;
            zzz2.getClass();
            zzpc zzpc = new zzpc(zzz2, 0, this.zzc.zzf(zzmp.zzb, zzvh));
            int i = zzvd.zza;
            if (i != 0) {
                if (i == 1) {
                    this.zzq = zzpc;
                    return;
                } else if (i != 2) {
                    if (i == 3) {
                        this.zzr = zzpc;
                        return;
                    }
                    return;
                }
            }
            this.zzp = zzpc;
        }
    }

    public final /* synthetic */ void zzh(zzmp zzmp, int i, long j) {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:129:0x01e8, code lost:
        if (r12 != 1) goto L_0x01ec;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzi(com.google.android.gms.internal.ads.zzbh r20, com.google.android.gms.internal.ads.zzmq r21) {
        /*
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = 1
            int r3 = r21.zzb()
            if (r3 != 0) goto L_0x000d
            goto L_0x03c9
        L_0x000d:
            r3 = 0
            r4 = r3
        L_0x000f:
            int r5 = r21.zzb()
            r6 = 11
            if (r4 >= r5) goto L_0x0038
            int r5 = r1.zza(r4)
            com.google.android.gms.internal.ads.zzmp r7 = r1.zzc(r5)
            if (r5 != 0) goto L_0x0027
            com.google.android.gms.internal.ads.zzpf r5 = r0.zzc
            r5.zzk(r7)
            goto L_0x0036
        L_0x0027:
            if (r5 != r6) goto L_0x0031
            com.google.android.gms.internal.ads.zzpf r5 = r0.zzc
            int r6 = r0.zzl
            r5.zzj(r7, r6)
            goto L_0x0036
        L_0x0031:
            com.google.android.gms.internal.ads.zzpf r5 = r0.zzc
            r5.zzi(r7)
        L_0x0036:
            int r4 = r4 + r2
            goto L_0x000f
        L_0x0038:
            long r4 = android.os.SystemClock.elapsedRealtime()
            boolean r7 = r1.zzd(r3)
            if (r7 == 0) goto L_0x0051
            com.google.android.gms.internal.ads.zzmp r7 = r1.zzc(r3)
            android.media.metrics.PlaybackMetrics$Builder r8 = r0.zzk
            if (r8 == 0) goto L_0x0051
            com.google.android.gms.internal.ads.zzbl r8 = r7.zzb
            com.google.android.gms.internal.ads.zzvh r7 = r7.zzd
            r0.zzA(r8, r7)
        L_0x0051:
            r7 = 2
            boolean r8 = r1.zzd(r7)
            r10 = 3
            r11 = 0
            if (r8 == 0) goto L_0x00ca
            android.media.metrics.PlaybackMetrics$Builder r8 = r0.zzk
            if (r8 == 0) goto L_0x00ca
            com.google.android.gms.internal.ads.zzbt r8 = r20.zzp()
            com.google.android.gms.internal.ads.zzfyq r8 = r8.zza()
            int r12 = r8.size()
            r13 = r3
        L_0x006b:
            if (r13 >= r12) goto L_0x0090
            java.lang.Object r14 = r8.get(r13)
            com.google.android.gms.internal.ads.zzbs r14 = (com.google.android.gms.internal.ads.zzbs) r14
            r15 = r3
        L_0x0074:
            int r6 = r14.zza
            int r16 = r13 + 1
            if (r15 >= r6) goto L_0x008b
            boolean r6 = r14.zzd(r15)
            if (r6 == 0) goto L_0x0089
            com.google.android.gms.internal.ads.zzz r6 = r14.zzb(r15)
            com.google.android.gms.internal.ads.zzs r6 = r6.zzs
            if (r6 == 0) goto L_0x0089
            goto L_0x0091
        L_0x0089:
            int r15 = r15 + r2
            goto L_0x0074
        L_0x008b:
            r13 = r16
            r6 = 11
            goto L_0x006b
        L_0x0090:
            r6 = r11
        L_0x0091:
            if (r6 == 0) goto L_0x00ca
            android.media.metrics.PlaybackMetrics$Builder r8 = r0.zzk
            java.lang.String r12 = com.google.android.gms.internal.ads.zzex.zza
            android.media.metrics.PlaybackMetrics$Builder r8 = oOOO0O0O.o00O00o.C1946OooO0oo.OooO00o(r8)
            r12 = r3
        L_0x009c:
            int r13 = r6.zzb
            if (r12 >= r13) goto L_0x00c6
            com.google.android.gms.internal.ads.zzr r13 = r6.zza(r12)
            java.util.UUID r13 = r13.zza
            java.util.UUID r14 = com.google.android.gms.internal.ads.zzh.zzd
            boolean r14 = r13.equals(r14)
            if (r14 == 0) goto L_0x00b0
            r6 = r10
            goto L_0x00c7
        L_0x00b0:
            java.util.UUID r14 = com.google.android.gms.internal.ads.zzh.zze
            boolean r14 = r13.equals(r14)
            if (r14 == 0) goto L_0x00ba
            r6 = r7
            goto L_0x00c7
        L_0x00ba:
            java.util.UUID r14 = com.google.android.gms.internal.ads.zzh.zzc
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L_0x00c4
            r6 = 6
            goto L_0x00c7
        L_0x00c4:
            int r12 = r12 + r2
            goto L_0x009c
        L_0x00c6:
            r6 = r2
        L_0x00c7:
            r8.setDrmType(r6)
        L_0x00ca:
            r6 = 1011(0x3f3, float:1.417E-42)
            boolean r6 = r1.zzd(r6)
            if (r6 == 0) goto L_0x00d7
            int r6 = r0.zzz
            int r6 = r6 + r2
            r0.zzz = r6
        L_0x00d7:
            com.google.android.gms.internal.ads.zzba r6 = r0.zzo
            r16 = 9
            if (r6 != 0) goto L_0x00df
            goto L_0x0273
        L_0x00df:
            android.content.Context r8 = r0.zza
            int r9 = r6.zza
            r12 = 1001(0x3e9, float:1.403E-42)
            if (r9 != r12) goto L_0x00ec
            r8 = 20
        L_0x00e9:
            r9 = r3
            goto L_0x0249
        L_0x00ec:
            r12 = r6
            com.google.android.gms.internal.ads.zzin r12 = (com.google.android.gms.internal.ads.zzin) r12
            int r13 = r12.zzc
            if (r13 != r2) goto L_0x00f5
            r13 = r2
            goto L_0x00f6
        L_0x00f5:
            r13 = r3
        L_0x00f6:
            int r12 = r12.zzg
            java.lang.Throwable r14 = r6.getCause()
            r14.getClass()
            boolean r15 = r14 instanceof java.io.IOException
            r17 = 23
            if (r15 == 0) goto L_0x01e2
            boolean r12 = r14 instanceof com.google.android.gms.internal.ads.zzhc
            if (r12 == 0) goto L_0x0111
            com.google.android.gms.internal.ads.zzhc r14 = (com.google.android.gms.internal.ads.zzhc) r14
            int r8 = r14.zzc
            r9 = r8
            r8 = 5
            goto L_0x0249
        L_0x0111:
            boolean r12 = r14 instanceof com.google.android.gms.internal.ads.zzhb
            if (r12 != 0) goto L_0x0119
            boolean r12 = r14 instanceof com.google.android.gms.internal.ads.zzaz
            if (r12 == 0) goto L_0x011e
        L_0x0119:
            r9 = r3
            r8 = 11
            goto L_0x0249
        L_0x011e:
            boolean r12 = r14 instanceof com.google.android.gms.internal.ads.zzha
            if (r12 != 0) goto L_0x01af
            boolean r13 = r14 instanceof com.google.android.gms.internal.ads.zzhk
            if (r13 == 0) goto L_0x0128
            goto L_0x01af
        L_0x0128:
            r8 = 1002(0x3ea, float:1.404E-42)
            if (r9 != r8) goto L_0x012f
            r8 = 21
            goto L_0x00e9
        L_0x012f:
            boolean r8 = r14 instanceof com.google.android.gms.internal.ads.zzsa
            if (r8 == 0) goto L_0x017d
            java.lang.Throwable r8 = r14.getCause()
            r8.getClass()
            boolean r9 = r8 instanceof android.media.MediaDrm.MediaDrmStateException
            if (r9 == 0) goto L_0x0153
            android.media.MediaDrm$MediaDrmStateException r8 = (android.media.MediaDrm.MediaDrmStateException) r8
            java.lang.String r8 = r8.getDiagnosticInfo()
            int r8 = com.google.android.gms.internal.ads.zzex.zzm(r8)
            int r9 = zzw(r8)
        L_0x014c:
            r18 = r9
            r9 = r8
            r8 = r18
            goto L_0x0249
        L_0x0153:
            boolean r9 = r8 instanceof android.media.MediaDrmResetException
            if (r9 == 0) goto L_0x015a
            r8 = 27
            goto L_0x00e9
        L_0x015a:
            boolean r9 = r8 instanceof android.media.NotProvisionedException
            if (r9 == 0) goto L_0x0161
            r8 = 24
            goto L_0x00e9
        L_0x0161:
            boolean r9 = r8 instanceof android.media.DeniedByServerException
            if (r9 == 0) goto L_0x0168
            r8 = 29
            goto L_0x00e9
        L_0x0168:
            boolean r9 = r8 instanceof com.google.android.gms.internal.ads.zzsk
            if (r9 == 0) goto L_0x0171
        L_0x016c:
            r9 = r3
            r8 = r17
            goto L_0x0249
        L_0x0171:
            boolean r8 = r8 instanceof com.google.android.gms.internal.ads.zzrz
            if (r8 == 0) goto L_0x0179
            r8 = 28
            goto L_0x00e9
        L_0x0179:
            r8 = 30
            goto L_0x00e9
        L_0x017d:
            boolean r8 = r14 instanceof com.google.android.gms.internal.ads.zzgx
            if (r8 == 0) goto L_0x01aa
            java.lang.Throwable r8 = r14.getCause()
            boolean r8 = r8 instanceof java.io.FileNotFoundException
            if (r8 == 0) goto L_0x01aa
            java.lang.Throwable r8 = r14.getCause()
            r8.getClass()
            java.lang.Throwable r8 = r8.getCause()
            boolean r9 = r8 instanceof android.system.ErrnoException
            r12 = 31
            if (r9 == 0) goto L_0x01a6
            android.system.ErrnoException r8 = (android.system.ErrnoException) r8
            int r8 = r8.errno
            int r9 = android.system.OsConstants.EACCES
            if (r8 != r9) goto L_0x01a6
            r8 = 32
            goto L_0x00e9
        L_0x01a6:
            r9 = r3
            r8 = r12
            goto L_0x0249
        L_0x01aa:
            r9 = r3
            r8 = r16
            goto L_0x0249
        L_0x01af:
            com.google.android.gms.internal.ads.zzel r8 = com.google.android.gms.internal.ads.zzel.zzb(r8)
            int r8 = r8.zza()
            if (r8 != r2) goto L_0x01bd
            r9 = r3
            r8 = r10
            goto L_0x0249
        L_0x01bd:
            java.lang.Throwable r8 = r14.getCause()
            boolean r9 = r8 instanceof java.net.UnknownHostException
            if (r9 == 0) goto L_0x01c9
            r9 = r3
            r8 = 6
            goto L_0x0249
        L_0x01c9:
            boolean r8 = r8 instanceof java.net.SocketTimeoutException
            if (r8 == 0) goto L_0x01d1
            r9 = r3
            r8 = 7
            goto L_0x0249
        L_0x01d1:
            if (r12 == 0) goto L_0x01dd
            com.google.android.gms.internal.ads.zzha r14 = (com.google.android.gms.internal.ads.zzha) r14
            int r8 = r14.zzb
            if (r8 != r2) goto L_0x01dd
            r9 = r3
            r8 = 4
            goto L_0x0249
        L_0x01dd:
            r9 = r3
            r8 = 8
            goto L_0x0249
        L_0x01e2:
            if (r13 == 0) goto L_0x01ec
            r8 = 35
            if (r12 == 0) goto L_0x00e9
            if (r12 != r2) goto L_0x01ec
            goto L_0x00e9
        L_0x01ec:
            if (r13 == 0) goto L_0x01f4
            if (r12 != r10) goto L_0x01f4
            r8 = 15
            goto L_0x00e9
        L_0x01f4:
            if (r13 == 0) goto L_0x01fa
            if (r12 != r7) goto L_0x01fa
            goto L_0x016c
        L_0x01fa:
            boolean r8 = r14 instanceof com.google.android.gms.internal.ads.zztl
            if (r8 == 0) goto L_0x020a
            com.google.android.gms.internal.ads.zztl r14 = (com.google.android.gms.internal.ads.zztl) r14
            java.lang.String r8 = r14.zzd
            int r8 = com.google.android.gms.internal.ads.zzex.zzm(r8)
            r9 = r8
            r8 = 13
            goto L_0x0249
        L_0x020a:
            boolean r8 = r14 instanceof com.google.android.gms.internal.ads.zzth
            r9 = 14
            if (r8 == 0) goto L_0x0216
            com.google.android.gms.internal.ads.zzth r14 = (com.google.android.gms.internal.ads.zzth) r14
            int r8 = r14.zza
            goto L_0x014c
        L_0x0216:
            boolean r8 = r14 instanceof java.lang.OutOfMemoryError
            if (r8 == 0) goto L_0x021d
            r8 = r9
            goto L_0x00e9
        L_0x021d:
            boolean r8 = r14 instanceof com.google.android.gms.internal.ads.zzqk
            if (r8 == 0) goto L_0x0229
            com.google.android.gms.internal.ads.zzqk r14 = (com.google.android.gms.internal.ads.zzqk) r14
            int r8 = r14.zza
            r9 = 17
            goto L_0x014c
        L_0x0229:
            boolean r8 = r14 instanceof com.google.android.gms.internal.ads.zzqn
            if (r8 == 0) goto L_0x0235
            com.google.android.gms.internal.ads.zzqn r14 = (com.google.android.gms.internal.ads.zzqn) r14
            int r8 = r14.zza
            r9 = 18
            goto L_0x014c
        L_0x0235:
            boolean r8 = r14 instanceof android.media.MediaCodec.CryptoException
            if (r8 == 0) goto L_0x0245
            android.media.MediaCodec$CryptoException r14 = (android.media.MediaCodec.CryptoException) r14
            int r8 = r14.getErrorCode()
            int r9 = zzw(r8)
            goto L_0x014c
        L_0x0245:
            r8 = 22
            goto L_0x00e9
        L_0x0249:
            android.media.metrics.PlaybackErrorEvent$Builder r12 = oOOO0O0O.o00O00o.C1946OooO0oo.DxDJysLV5r()
            long r13 = r0.zze
            long r13 = r4 - r13
            android.media.metrics.PlaybackErrorEvent$Builder r12 = r12.setTimeSinceCreatedMillis(r13)
            android.media.metrics.PlaybackErrorEvent$Builder r8 = r12.setErrorCode(r8)
            android.media.metrics.PlaybackErrorEvent$Builder r8 = r8.setSubErrorCode(r9)
            android.media.metrics.PlaybackErrorEvent$Builder r6 = r8.setException(r6)
            android.media.metrics.PlaybackErrorEvent r6 = r6.build()
            java.util.concurrent.Executor r8 = r0.zzb
            com.google.android.gms.internal.ads.zzoz r9 = new com.google.android.gms.internal.ads.zzoz
            r9.<init>(r0, r6)
            r8.execute(r9)
            r0.zzA = r2
            r0.zzo = r11
        L_0x0273:
            boolean r6 = r1.zzd(r7)
            if (r6 == 0) goto L_0x029f
            com.google.android.gms.internal.ads.zzbt r6 = r20.zzp()
            boolean r8 = r6.zzb(r7)
            boolean r9 = r6.zzb(r2)
            boolean r6 = r6.zzb(r10)
            if (r8 != 0) goto L_0x0290
            if (r9 != 0) goto L_0x0290
            if (r6 == 0) goto L_0x029f
            r6 = r2
        L_0x0290:
            if (r8 != 0) goto L_0x0295
            r0.zzB(r4, r11, r3)
        L_0x0295:
            if (r9 != 0) goto L_0x029a
            r0.zzy(r4, r11, r3)
        L_0x029a:
            if (r6 != 0) goto L_0x029f
            r0.zzz(r4, r11, r3)
        L_0x029f:
            com.google.android.gms.internal.ads.zzpc r6 = r0.zzp
            boolean r6 = r0.zzD(r6)
            if (r6 == 0) goto L_0x02b5
            com.google.android.gms.internal.ads.zzpc r6 = r0.zzp
            com.google.android.gms.internal.ads.zzz r6 = r6.zza
            int r8 = r6.zzw
            r9 = -1
            if (r8 == r9) goto L_0x02b5
            r0.zzB(r4, r6, r3)
            r0.zzp = r11
        L_0x02b5:
            com.google.android.gms.internal.ads.zzpc r6 = r0.zzq
            boolean r6 = r0.zzD(r6)
            if (r6 == 0) goto L_0x02c6
            com.google.android.gms.internal.ads.zzpc r6 = r0.zzq
            com.google.android.gms.internal.ads.zzz r6 = r6.zza
            r0.zzy(r4, r6, r3)
            r0.zzq = r11
        L_0x02c6:
            com.google.android.gms.internal.ads.zzpc r6 = r0.zzr
            boolean r6 = r0.zzD(r6)
            if (r6 == 0) goto L_0x02d7
            com.google.android.gms.internal.ads.zzpc r6 = r0.zzr
            com.google.android.gms.internal.ads.zzz r6 = r6.zza
            r0.zzz(r4, r6, r3)
            r0.zzr = r11
        L_0x02d7:
            android.content.Context r6 = r0.zza
            com.google.android.gms.internal.ads.zzel r6 = com.google.android.gms.internal.ads.zzel.zzb(r6)
            int r6 = r6.zza()
            switch(r6) {
                case 0: goto L_0x02f8;
                case 1: goto L_0x02f5;
                case 2: goto L_0x02f3;
                case 3: goto L_0x02f1;
                case 4: goto L_0x02ef;
                case 5: goto L_0x02ed;
                case 6: goto L_0x02e4;
                case 7: goto L_0x02eb;
                case 8: goto L_0x02e4;
                case 9: goto L_0x02e8;
                case 10: goto L_0x02e6;
                default: goto L_0x02e4;
            }
        L_0x02e4:
            r12 = r2
            goto L_0x02f9
        L_0x02e6:
            r12 = 7
            goto L_0x02f9
        L_0x02e8:
            r12 = 8
            goto L_0x02f9
        L_0x02eb:
            r12 = r10
            goto L_0x02f9
        L_0x02ed:
            r12 = 6
            goto L_0x02f9
        L_0x02ef:
            r12 = 5
            goto L_0x02f9
        L_0x02f1:
            r12 = 4
            goto L_0x02f9
        L_0x02f3:
            r12 = r7
            goto L_0x02f9
        L_0x02f5:
            r12 = r16
            goto L_0x02f9
        L_0x02f8:
            r12 = r3
        L_0x02f9:
            int r6 = r0.zzn
            if (r12 == r6) goto L_0x031d
            r0.zzn = r12
            android.media.metrics.NetworkEvent$Builder r6 = oOOO0O0O.o00000Oo.C1110Oooo00o.OooO00o()
            android.media.metrics.NetworkEvent$Builder r6 = r6.setNetworkType(r12)
            long r8 = r0.zze
            long r8 = r4 - r8
            android.media.metrics.NetworkEvent$Builder r6 = r6.setTimeSinceCreatedMillis(r8)
            android.media.metrics.NetworkEvent r6 = r6.build()
            java.util.concurrent.Executor r8 = r0.zzb
            com.google.android.gms.internal.ads.zzoy r9 = new com.google.android.gms.internal.ads.zzoy
            r9.<init>(r0, r6)
            r8.execute(r9)
        L_0x031d:
            int r6 = r20.zzg()
            if (r6 == r7) goto L_0x0325
            r0.zzv = r3
        L_0x0325:
            r6 = r20
            com.google.android.gms.internal.ads.zzmk r6 = (com.google.android.gms.internal.ads.zzmk) r6
            com.google.android.gms.internal.ads.zzin r6 = r6.zzD()
            r8 = 10
            if (r6 != 0) goto L_0x0334
            r0.zzw = r3
            goto L_0x033c
        L_0x0334:
            boolean r3 = r1.zzd(r8)
            if (r3 == 0) goto L_0x033c
            r0.zzw = r2
        L_0x033c:
            int r3 = r20.zzg()
            boolean r6 = r0.zzv
            if (r6 == 0) goto L_0x0346
            r6 = 5
            goto L_0x0391
        L_0x0346:
            boolean r6 = r0.zzw
            if (r6 == 0) goto L_0x034d
            r6 = 13
            goto L_0x0391
        L_0x034d:
            r6 = 4
            if (r3 != r6) goto L_0x0353
            r6 = 11
            goto L_0x0391
        L_0x0353:
            r9 = 12
            if (r3 != r7) goto L_0x0373
            int r3 = r0.zzm
            if (r3 == 0) goto L_0x035f
            if (r3 == r7) goto L_0x035f
            if (r3 != r9) goto L_0x0361
        L_0x035f:
            r6 = r7
            goto L_0x0391
        L_0x0361:
            boolean r3 = r20.zzv()
            if (r3 != 0) goto L_0x0369
            r6 = 7
            goto L_0x0391
        L_0x0369:
            int r3 = r20.zzh()
            if (r3 == 0) goto L_0x0371
            r6 = r8
            goto L_0x0391
        L_0x0371:
            r6 = 6
            goto L_0x0391
        L_0x0373:
            if (r3 != r10) goto L_0x0387
            boolean r3 = r20.zzv()
            if (r3 != 0) goto L_0x037c
            goto L_0x0391
        L_0x037c:
            int r3 = r20.zzh()
            if (r3 == 0) goto L_0x0385
            r6 = r16
            goto L_0x0391
        L_0x0385:
            r6 = r10
            goto L_0x0391
        L_0x0387:
            if (r3 != r2) goto L_0x038f
            int r3 = r0.zzm
            if (r3 == 0) goto L_0x038f
            r6 = r9
            goto L_0x0391
        L_0x038f:
            int r6 = r0.zzm
        L_0x0391:
            int r3 = r0.zzm
            if (r3 == r6) goto L_0x03b8
            r0.zzm = r6
            r0.zzA = r2
            android.media.metrics.PlaybackStateEvent$Builder r2 = oOOO0O0O.o00O00o.C1946OooO0oo.OooO0OO()
            int r3 = r0.zzm
            android.media.metrics.PlaybackStateEvent$Builder r2 = r2.setState(r3)
            long r6 = r0.zze
            long r4 = r4 - r6
            android.media.metrics.PlaybackStateEvent$Builder r2 = r2.setTimeSinceCreatedMillis(r4)
            android.media.metrics.PlaybackStateEvent r2 = r2.build()
            java.util.concurrent.Executor r3 = r0.zzb
            com.google.android.gms.internal.ads.zzpb r4 = new com.google.android.gms.internal.ads.zzpb
            r4.<init>(r0, r2)
            r3.execute(r4)
        L_0x03b8:
            r2 = 1028(0x404, float:1.44E-42)
            boolean r3 = r1.zzd(r2)
            if (r3 == 0) goto L_0x03c9
            com.google.android.gms.internal.ads.zzpf r3 = r0.zzc
            com.google.android.gms.internal.ads.zzmp r1 = r1.zzc(r2)
            r3.zzg(r1)
        L_0x03c9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzpd.zzi(com.google.android.gms.internal.ads.zzbh, com.google.android.gms.internal.ads.zzmq):void");
    }

    public final void zzj(zzmp zzmp, zzuy zzuy, zzvd zzvd, IOException iOException, boolean z) {
    }

    public final /* synthetic */ void zzk(zzmp zzmp, int i) {
    }

    public final void zzl(zzmp zzmp, zzba zzba) {
        this.zzo = zzba;
    }

    public final void zzm(zzmp zzmp, zzbf zzbf, zzbf zzbf2, int i) {
        if (i == 1) {
            this.zzv = true;
            i = 1;
        }
        this.zzl = i;
    }

    public final /* synthetic */ void zzn(zzmp zzmp, Object obj, long j) {
    }

    public final void zzo(zzmp zzmp, zzid zzid) {
        this.zzx += zzid.zzg;
        this.zzy += zzid.zze;
    }

    public final /* synthetic */ void zzp(zzmp zzmp, zzz zzz2, zzie zzie) {
    }

    public final void zzq(zzmp zzmp, zzcd zzcd) {
        zzpc zzpc = this.zzp;
        if (zzpc != null) {
            zzz zzz2 = zzpc.zza;
            if (zzz2.zzw == -1) {
                zzx zzb2 = zzz2.zzb();
                zzb2.zzam(zzcd.zzb);
                zzb2.zzQ(zzcd.zzc);
                this.zzp = new zzpc(zzb2.zzan(), 0, zzpc.zzc);
            }
        }
    }

    public final void zzu(zzmp zzmp, String str) {
        zzvh zzvh = zzmp.zzd;
        if (zzvh == null || !zzvh.zzb()) {
            zzx();
            this.zzj = str;
            this.zzk = C1938OooO.OyIbF7L6XB().setPlayerName("AndroidXMedia3").setPlayerVersion("1.8.0-alpha01");
            zzA(zzmp.zzb, zzvh);
        }
    }

    public final void zzv(zzmp zzmp, String str, boolean z) {
        zzvh zzvh = zzmp.zzd;
        if ((zzvh == null || !zzvh.zzb()) && str.equals(this.zzj)) {
            zzx();
        }
        this.zzh.remove(str);
        this.zzi.remove(str);
    }
}
