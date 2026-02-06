package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.media3.common.PlaybackException;
import com.google.android.gms.common.Scopes;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.PriorityQueue;

public final class zzaba extends zztp implements zzabr {
    private static final int[] zzb = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private static boolean zzc;
    private static boolean zzd;
    private int zzA;
    private int zzB;
    @Nullable
    private zzmh zzC;
    private boolean zzD;
    private long zzE;
    private int zzF;
    private long zzG;
    private zzcd zzH;
    @Nullable
    private zzcd zzI;
    private int zzJ;
    private int zzK;
    @Nullable
    private zzabp zzL;
    private long zzM;
    private long zzN;
    private boolean zzO;
    private final Context zze;
    private final boolean zzf;
    private final zzaci zzg;
    private final boolean zzh;
    private final zzabs zzi;
    private final zzabq zzj;
    private final PriorityQueue zzk;
    private zzaaz zzl;
    private boolean zzm;
    private boolean zzn;
    private zzaco zzo = null;
    private boolean zzp;
    private int zzq;
    private List zzr;
    /* access modifiers changed from: private */
    @Nullable
    public Surface zzs;
    @Nullable
    private zzabd zzt;
    private zzeo zzu;
    private boolean zzv;
    private int zzw;
    private int zzx;
    private long zzy;
    private int zzz;

    public zzaba(zzaay zzaay) {
        super(2, zzaay.zzd, zzaay.zzc, false, 30.0f);
        Context applicationContext = zzaay.zza.getApplicationContext();
        this.zze = applicationContext;
        this.zzg = new zzaci(zzaay.zze, zzaay.zzf);
        this.zzf = this.zzo == null;
        this.zzi = new zzabs(applicationContext, this, 0);
        this.zzj = new zzabq();
        this.zzh = "NVIDIA".equals(Build.MANUFACTURER);
        this.zzu = zzeo.zza;
        this.zzw = 1;
        this.zzx = 0;
        this.zzH = zzcd.zza;
        this.zzK = 0;
        this.zzI = null;
        this.zzJ = -1000;
        this.zzM = C.TIME_UNSET;
        this.zzN = C.TIME_UNSET;
        this.zzk = new PriorityQueue();
        this.zzC = null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x007e, code lost:
        if (r3.equals("video/av01") != false) goto L_0x008c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00d7, code lost:
        return ((r0 * r1) * 3) / r10;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int zzaf(com.google.android.gms.internal.ads.zzti r11, com.google.android.gms.internal.ads.zzz r12) {
        /*
            int r0 = r12.zzv
            int r1 = r12.zzw
            r2 = -1
            if (r0 == r2) goto L_0x00d8
            if (r1 != r2) goto L_0x000b
            goto L_0x00d8
        L_0x000b:
            java.lang.String r3 = r12.zzo
            r3.getClass()
            java.lang.String r4 = "video/dolby-vision"
            boolean r4 = r4.equals(r3)
            java.lang.String r5 = "video/avc"
            java.lang.String r6 = "video/av01"
            r7 = 2
            r8 = 1
            java.lang.String r9 = "video/hevc"
            if (r4 == 0) goto L_0x0042
            int r3 = com.google.android.gms.internal.ads.zzuc.zza
            android.util.Pair r12 = com.google.android.gms.internal.ads.zzdk.zza(r12)
            if (r12 == 0) goto L_0x0041
            java.lang.Object r12 = r12.first
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r3 = 512(0x200, float:7.175E-43)
            if (r12 == r3) goto L_0x003f
            if (r12 == r8) goto L_0x003f
            if (r12 != r7) goto L_0x0039
            goto L_0x003f
        L_0x0039:
            r3 = 1024(0x400, float:1.435E-42)
            if (r12 != r3) goto L_0x0041
            r3 = r6
            goto L_0x0042
        L_0x003f:
            r3 = r5
            goto L_0x0042
        L_0x0041:
            r3 = r9
        L_0x0042:
            int r12 = r3.hashCode()
            r4 = 3
            r10 = 4
            switch(r12) {
                case -1664118616: goto L_0x0081;
                case -1662735862: goto L_0x007a;
                case -1662541442: goto L_0x0072;
                case 1187890754: goto L_0x0068;
                case 1331836730: goto L_0x0060;
                case 1599127256: goto L_0x0056;
                case 1599127257: goto L_0x004c;
                default: goto L_0x004b;
            }
        L_0x004b:
            goto L_0x008b
        L_0x004c:
            java.lang.String r12 = "video/x-vnd.on2.vp9"
            boolean r12 = r3.equals(r12)
            if (r12 == 0) goto L_0x008b
            r7 = 6
            goto L_0x008c
        L_0x0056:
            java.lang.String r12 = "video/x-vnd.on2.vp8"
            boolean r12 = r3.equals(r12)
            if (r12 == 0) goto L_0x008b
            r7 = r4
            goto L_0x008c
        L_0x0060:
            boolean r12 = r3.equals(r5)
            if (r12 == 0) goto L_0x008b
            r7 = 5
            goto L_0x008c
        L_0x0068:
            java.lang.String r12 = "video/mp4v-es"
            boolean r12 = r3.equals(r12)
            if (r12 == 0) goto L_0x008b
            r7 = r8
            goto L_0x008c
        L_0x0072:
            boolean r12 = r3.equals(r9)
            if (r12 == 0) goto L_0x008b
            r7 = r10
            goto L_0x008c
        L_0x007a:
            boolean r12 = r3.equals(r6)
            if (r12 == 0) goto L_0x008b
            goto L_0x008c
        L_0x0081:
            java.lang.String r12 = "video/3gpp"
            boolean r12 = r3.equals(r12)
            if (r12 == 0) goto L_0x008b
            r7 = 0
            goto L_0x008c
        L_0x008b:
            r7 = r2
        L_0x008c:
            switch(r7) {
                case 0: goto L_0x00d4;
                case 1: goto L_0x00d4;
                case 2: goto L_0x00d4;
                case 3: goto L_0x00d4;
                case 4: goto L_0x00ca;
                case 5: goto L_0x0093;
                case 6: goto L_0x0090;
                default: goto L_0x008f;
            }
        L_0x008f:
            goto L_0x00d8
        L_0x0090:
            r10 = 8
            goto L_0x00d4
        L_0x0093:
            java.lang.String r12 = android.os.Build.MODEL
            java.lang.String r3 = "BRAVIA 4K 2015"
            boolean r3 = r3.equals(r12)
            if (r3 != 0) goto L_0x00d8
            java.lang.String r3 = "Amazon"
            java.lang.String r4 = android.os.Build.MANUFACTURER
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x00bb
            java.lang.String r3 = "KFSOWI"
            boolean r3 = r3.equals(r12)
            if (r3 != 0) goto L_0x00d8
            java.lang.String r3 = "AFTS"
            boolean r12 = r3.equals(r12)
            if (r12 == 0) goto L_0x00bb
            boolean r11 = r11.zzf
            if (r11 != 0) goto L_0x00d8
        L_0x00bb:
            java.lang.String r11 = com.google.android.gms.internal.ads.zzex.zza
            int r0 = r0 + 15
            int r1 = r1 + 15
            int r0 = r0 / 16
            int r1 = r1 / 16
            int r1 = r1 * r0
            int r1 = r1 * 768
            int r1 = r1 / r10
            return r1
        L_0x00ca:
            int r0 = r0 * r1
            int r0 = r0 * r4
            int r0 = r0 / r10
            r11 = 2097152(0x200000, float:2.938736E-39)
            int r11 = java.lang.Math.max(r11, r0)
            return r11
        L_0x00d4:
            int r0 = r0 * r1
            int r0 = r0 * r4
            int r0 = r0 / r10
            return r0
        L_0x00d8:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaba.zzaf(com.google.android.gms.internal.ads.zzti, com.google.android.gms.internal.ads.zzz):int");
    }

    public static int zzag(zzti zzti, zzz zzz2) {
        int i = zzz2.zzp;
        if (i == -1) {
            return zzaf(zzti, zzz2);
        }
        List list = zzz2.zzr;
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += ((byte[]) list.get(i3)).length;
        }
        return i + i2;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x007e, code lost:
        r0 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:?, code lost:
        zzd = r0;
        zzc = true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean zzbe(java.lang.String r11) {
        /*
            java.lang.String r0 = "OMX.google"
            boolean r11 = r11.startsWith(r0)
            r0 = 0
            if (r11 == 0) goto L_0x000a
            return r0
        L_0x000a:
            java.lang.Class<com.google.android.gms.internal.ads.zzaba> r11 = com.google.android.gms.internal.ads.zzaba.class
            monitor-enter(r11)
            boolean r1 = zzc     // Catch:{ all -> 0x0081 }
            if (r1 != 0) goto L_0x00f0
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x0081 }
            r2 = 28
            r3 = -1
            r4 = 3
            r5 = 2
            r6 = 7
            r7 = 4
            r8 = 6
            r9 = 5
            r10 = 1
            if (r1 > r2) goto L_0x0084
            java.lang.String r1 = android.os.Build.DEVICE     // Catch:{ all -> 0x0081 }
            int r2 = r1.hashCode()     // Catch:{ all -> 0x0081 }
            switch(r2) {
                case -1339091551: goto L_0x006f;
                case -1220081023: goto L_0x0065;
                case -1220066608: goto L_0x005b;
                case -1012436106: goto L_0x0051;
                case -760312546: goto L_0x0047;
                case -64886864: goto L_0x003d;
                case 3415681: goto L_0x0033;
                case 825323514: goto L_0x0029;
                default: goto L_0x0028;
            }
        L_0x0028:
            goto L_0x0079
        L_0x0029:
            java.lang.String r2 = "machuca"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0079
            r1 = r9
            goto L_0x007a
        L_0x0033:
            java.lang.String r2 = "once"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0079
            r1 = r8
            goto L_0x007a
        L_0x003d:
            java.lang.String r2 = "magnolia"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0079
            r1 = r7
            goto L_0x007a
        L_0x0047:
            java.lang.String r2 = "aquaman"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0079
            r1 = r0
            goto L_0x007a
        L_0x0051:
            java.lang.String r2 = "oneday"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0079
            r1 = r6
            goto L_0x007a
        L_0x005b:
            java.lang.String r2 = "dangalUHD"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0079
            r1 = r5
            goto L_0x007a
        L_0x0065:
            java.lang.String r2 = "dangalFHD"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0079
            r1 = r4
            goto L_0x007a
        L_0x006f:
            java.lang.String r2 = "dangal"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0079
            r1 = r10
            goto L_0x007a
        L_0x0079:
            r1 = r3
        L_0x007a:
            switch(r1) {
                case 0: goto L_0x007e;
                case 1: goto L_0x007e;
                case 2: goto L_0x007e;
                case 3: goto L_0x007e;
                case 4: goto L_0x007e;
                case 5: goto L_0x007e;
                case 6: goto L_0x007e;
                case 7: goto L_0x007e;
                default: goto L_0x007d;
            }
        L_0x007d:
            goto L_0x0084
        L_0x007e:
            r0 = r10
            goto L_0x00ec
        L_0x0081:
            r0 = move-exception
            goto L_0x00f4
        L_0x0084:
            java.lang.String r1 = android.os.Build.MODEL     // Catch:{ all -> 0x0081 }
            int r2 = r1.hashCode()     // Catch:{ all -> 0x0081 }
            switch(r2) {
                case -349662828: goto L_0x00e0;
                case -321033677: goto L_0x00d6;
                case 2006354: goto L_0x00cc;
                case 2006367: goto L_0x00c2;
                case 2006371: goto L_0x00b8;
                case 1785421873: goto L_0x00ae;
                case 1785421876: goto L_0x00a4;
                case 1798172390: goto L_0x0099;
                case 2119412532: goto L_0x008f;
                default: goto L_0x008d;
            }
        L_0x008d:
            goto L_0x00e9
        L_0x008f:
            java.lang.String r2 = "AFTEUFF014"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x00e9
            r3 = r9
            goto L_0x00e9
        L_0x0099:
            java.lang.String r2 = "AFTSO001"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x00e9
            r3 = 8
            goto L_0x00e9
        L_0x00a4:
            java.lang.String r2 = "AFTEU014"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x00e9
            r3 = r7
            goto L_0x00e9
        L_0x00ae:
            java.lang.String r2 = "AFTEU011"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x00e9
            r3 = r4
            goto L_0x00e9
        L_0x00b8:
            java.lang.String r2 = "AFTR"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x00e9
            r3 = r5
            goto L_0x00e9
        L_0x00c2:
            java.lang.String r2 = "AFTN"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x00e9
            r3 = r10
            goto L_0x00e9
        L_0x00cc:
            java.lang.String r2 = "AFTA"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x00e9
            r3 = r0
            goto L_0x00e9
        L_0x00d6:
            java.lang.String r2 = "AFTKMST12"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x00e9
            r3 = r6
            goto L_0x00e9
        L_0x00e0:
            java.lang.String r2 = "AFTJMST12"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x00e9
            r3 = r8
        L_0x00e9:
            switch(r3) {
                case 0: goto L_0x007e;
                case 1: goto L_0x007e;
                case 2: goto L_0x007e;
                case 3: goto L_0x007e;
                case 4: goto L_0x007e;
                case 5: goto L_0x007e;
                case 6: goto L_0x007e;
                case 7: goto L_0x007e;
                case 8: goto L_0x007e;
                default: goto L_0x00ec;
            }
        L_0x00ec:
            zzd = r0     // Catch:{ all -> 0x0081 }
            zzc = r10     // Catch:{ all -> 0x0081 }
        L_0x00f0:
            monitor-exit(r11)     // Catch:{ all -> 0x0081 }
            boolean r11 = zzd
            return r11
        L_0x00f4:
            monitor-exit(r11)     // Catch:{ all -> 0x0081 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaba.zzbe(java.lang.String):boolean");
    }

    public static final boolean zzbf(zzti zzti) {
        return Build.VERSION.SDK_INT >= 35 && zzti.zzh;
    }

    @Nullable
    private final Surface zzbg(zzti zzti) {
        zzaco zzaco = this.zzo;
        if (zzaco != null) {
            return zzaco.zzb();
        }
        Surface surface = this.zzs;
        if (surface != null) {
            return surface;
        }
        if (zzbf(zzti)) {
            return null;
        }
        zzdd.zzf(zzbd(zzti));
        zzabd zzabd = this.zzt;
        if (!(zzabd == null || zzabd.zza == zzti.zzf)) {
            zzbl();
        }
        if (this.zzt == null) {
            this.zzt = zzabd.zza(this.zze, zzti.zzf);
        }
        return this.zzt;
    }

    private static List zzbh(Context context, zztr zztr, zzz zzz2, boolean z, boolean z2) throws zztw {
        String str = zzz2.zzo;
        if (str == null) {
            return zzfyq.zzn();
        }
        if ("video/dolby-vision".equals(str) && !zzaax.zza(context)) {
            List zzc2 = zzuc.zzc(zztr, zzz2, z, z2);
            if (!zzc2.isEmpty()) {
                return zzc2;
            }
        }
        return zzuc.zze(zztr, zzz2, z, z2);
    }

    private final void zzbi() {
        zzcd zzcd = this.zzI;
        if (zzcd != null) {
            this.zzg.zzt(zzcd);
        }
    }

    private final void zzbj(long j, long j2, zzz zzz2) {
        zzabp zzabp = this.zzL;
        if (zzabp != null) {
            zzabp.zzcT(j, j2, zzz2, zzaC());
        }
    }

    /* access modifiers changed from: private */
    public final void zzbk() {
        this.zzg.zzq(this.zzs);
        this.zzv = true;
    }

    private final void zzbl() {
        zzabd zzabd = this.zzt;
        if (zzabd != null) {
            zzabd.release();
            this.zzt = null;
        }
    }

    private final void zzbm(@Nullable Object obj) throws zzin {
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        if (this.zzs != surface) {
            this.zzs = surface;
            if (this.zzo == null) {
                this.zzi.zzk(surface);
            }
            this.zzv = false;
            int zzcU = zzcU();
            zztf zzaF = zzaF();
            if (zzaF != null && this.zzo == null) {
                zzti zzaH = zzaH();
                zzaH.getClass();
                if (!zzbn(zzaH) || this.zzm) {
                    zzaM();
                    zzaJ();
                } else {
                    Surface zzbg = zzbg(zzaH);
                    if (zzbg != null) {
                        zzaF.zzp(zzbg);
                    } else if (Build.VERSION.SDK_INT >= 35) {
                        zzaF.zzi();
                    } else {
                        throw new IllegalStateException();
                    }
                }
            }
            if (surface != null) {
                zzbi();
            } else {
                this.zzI = null;
                zzaco zzaco = this.zzo;
                if (zzaco != null) {
                    zzaco.zzi();
                }
            }
            if (zzcU == 2) {
                zzaco zzaco2 = this.zzo;
                if (zzaco2 != null) {
                    zzaco2.zzk(true);
                } else {
                    this.zzi.zzc(true);
                }
            }
        } else if (surface != null) {
            zzbi();
            Surface surface2 = this.zzs;
            if (surface2 != null && this.zzv) {
                this.zzg.zzq(surface2);
            }
        }
    }

    private final boolean zzbn(zzti zzti) {
        if (this.zzo != null) {
            return true;
        }
        Surface surface = this.zzs;
        return (surface != null && surface.isValid()) || zzbf(zzti) || zzbd(zzti);
    }

    private final boolean zzbo(zzhs zzhs) {
        return zzhs.zze < zzcW();
    }

    public final void zzA(long j, boolean z) throws zzin {
        zzaco zzaco = this.zzo;
        if (zzaco != null && !z) {
            zzaco.zzj(true);
        }
        super.zzA(j, z);
        if (this.zzo == null) {
            this.zzi.zzg();
        }
        if (z) {
            zzaco zzaco2 = this.zzo;
            if (zzaco2 != null) {
                zzaco2.zzk(false);
            } else {
                this.zzi.zzc(false);
            }
        }
        this.zzA = 0;
    }

    public final void zzB() {
        zzaco zzaco = this.zzo;
        if (zzaco != null && this.zzf) {
            zzaco.zzn();
        }
    }

    public final void zzD() {
        try {
            super.zzD();
        } finally {
            this.zzp = false;
            this.zzM = C.TIME_UNSET;
            zzbl();
        }
    }

    public final void zzE() {
        this.zzz = 0;
        this.zzy = zzcX().zzb();
        this.zzE = 0;
        this.zzF = 0;
        zzaco zzaco = this.zzo;
        if (zzaco != null) {
            zzaco.zzx();
        } else {
            this.zzi.zzd();
        }
    }

    public final void zzF() {
        if (this.zzz > 0) {
            long zzb2 = zzcX().zzb();
            this.zzg.zzn(this.zzz, zzb2 - this.zzy);
            this.zzz = 0;
            this.zzy = zzb2;
        }
        int i = this.zzF;
        if (i != 0) {
            this.zzg.zzr(this.zzE, i);
            this.zzE = 0;
            this.zzF = 0;
        }
        zzaco zzaco = this.zzo;
        if (zzaco != null) {
            zzaco.zzy();
        } else {
            this.zzi.zze();
        }
    }

    public final void zzG(zzz[] zzzArr, long j, long j2, zzvh zzvh) throws zzin {
        super.zzG(zzzArr, j, j2, zzvh);
        zzbl zzi2 = zzi();
        if (zzi2.zzo()) {
            this.zzN = C.TIME_UNSET;
        } else {
            this.zzN = zzi2.zzn(zzvh.zza, new zzbj()).zzd;
        }
    }

    public final void zzN(float f, float f2) throws zzin {
        super.zzN(f, f2);
        zzaco zzaco = this.zzo;
        if (zzaco != null) {
            zzaco.zzt(f);
        } else {
            this.zzi.zzl(f);
        }
    }

    public final String zzV() {
        return "MediaCodecVideoRenderer";
    }

    public final void zzW(long j, long j2) throws zzin {
        zzaco zzaco = this.zzo;
        if (zzaco != null) {
            try {
                zzaco.zzo(j, j2);
            } catch (zzacn e) {
                throw zzk(e, e.zza, false, 7001);
            }
        }
        super.zzW(j, j2);
    }

    public final boolean zzX() {
        if (!super.zzX()) {
            return false;
        }
        zzaco zzaco = this.zzo;
        if (zzaco != null) {
            return zzaco.zzB();
        }
        return true;
    }

    public final boolean zzY() {
        boolean zzY = super.zzY();
        zzaco zzaco = this.zzo;
        if (zzaco != null) {
            return zzaco.zzD(zzY);
        }
        if (!zzY || zzaF() != null) {
            return this.zzi.zzm(zzY);
        }
        return true;
    }

    public final zzth zzaG(Throwable th, @Nullable zzti zzti) {
        return new zzaau(th, zzti, this.zzs);
    }

    public final void zzaK(long j) {
        super.zzaK(j);
        this.zzB--;
    }

    public final void zzaL(zzhs zzhs) throws zzin {
        int zzay = zzay(zzhs);
        if (Build.VERSION.SDK_INT < 34 || (zzay & 32) == 0) {
            this.zzB++;
        }
    }

    public final void zzaN() {
        super.zzaN();
        this.zzk.clear();
        this.zzB = 0;
        this.zzD = false;
    }

    public final boolean zzaT(zzz zzz2) throws zzin {
        zzaco zzaco = this.zzo;
        if (zzaco == null || zzaco.zzC()) {
            return true;
        }
        try {
            zzaco.zzA(zzz2);
            return true;
        } catch (zzacn e) {
            throw zzk(e, zzz2, false, PlaybackException.ERROR_CODE_VIDEO_FRAME_PROCESSOR_INIT_FAILED);
        }
    }

    public final boolean zzaU(zzhs zzhs) {
        boolean z = false;
        if (!zzR() && !zzhs.zzh() && this.zzN != C.TIME_UNSET) {
            if (this.zzN - (zzhs.zze - zzaA()) > 100000 && zzbo(zzhs)) {
                if (zzhs.zze()) {
                    return false;
                }
                if (zzhs.zzi()) {
                    zzhs.zzb();
                    z = true;
                }
                if (z) {
                    this.zza.zzd++;
                }
            }
        }
        return z;
    }

    public final boolean zzaV() {
        return this.zzC == null || this.zzD || zzaQ() || zzaz() != C.TIME_UNSET;
    }

    public final boolean zzaW(zzti zzti) {
        return zzbn(zzti);
    }

    public final boolean zzaX() {
        zzti zzaH = zzaH();
        if (!(this.zzo == null || zzaH == null)) {
            String str = zzaH.zza;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder")) {
                return true;
            }
        }
        return super.zzaX();
    }

    public final float zzaa(float f, zzz zzz2, zzz[] zzzArr) {
        zzti zzaH;
        float f2 = -1.0f;
        for (zzz zzz3 : zzzArr) {
            float f3 = zzz3.zzz;
            if (f3 != -1.0f) {
                f2 = Math.max(f2, f3);
            }
        }
        float f4 = f2 == -1.0f ? -1.0f : f2 * f;
        if (this.zzC == null || (zzaH = zzaH()) == null) {
            return f4;
        }
        float zza = zzaH.zza(zzz2.zzv, zzz2.zzw);
        return f4 != -1.0f ? Math.max(f4, zza) : zza;
    }

    public final int zzab(zztr zztr, zzz zzz2) throws zztw {
        boolean z;
        String str = zzz2.zzo;
        int i = 128;
        if (!zzay.zzj(str)) {
            return 128;
        }
        Context context = this.zze;
        int i2 = 0;
        boolean z2 = zzz2.zzs != null;
        List zzbh = zzbh(context, zztr, zzz2, z2, false);
        if (z2 && zzbh.isEmpty()) {
            zzbh = zzbh(context, zztr, zzz2, false, false);
        }
        if (zzbh.isEmpty()) {
            return 129;
        }
        if (!zztp.zzaY(zzz2)) {
            return 130;
        }
        zzti zzti = (zzti) zzbh.get(0);
        boolean zzf2 = zzti.zzf(zzz2);
        if (!zzf2) {
            int i3 = 1;
            while (true) {
                if (i3 >= zzbh.size()) {
                    break;
                }
                zzti zzti2 = (zzti) zzbh.get(i3);
                if (zzti2.zzf(zzz2)) {
                    zzf2 = true;
                    z = false;
                    zzti = zzti2;
                    break;
                }
                i3++;
            }
        }
        z = true;
        int i4 = true != zzf2 ? 3 : 4;
        int i5 = true != zzti.zzg(zzz2) ? 8 : 16;
        int i6 = true != zzti.zzg ? 0 : 64;
        if (true != z) {
            i = 0;
        }
        if ("video/dolby-vision".equals(str) && !zzaax.zza(context)) {
            i = 256;
        }
        if (zzf2) {
            List zzbh2 = zzbh(context, zztr, zzz2, z2, true);
            if (!zzbh2.isEmpty()) {
                zzti zzti3 = (zzti) zzuc.zzf(zzbh2, zzz2).get(0);
                if (zzti3.zzf(zzz2) && zzti3.zzg(zzz2)) {
                    i2 = 32;
                }
            }
        }
        return i | i4 | i5 | i2 | i6;
    }

    public final zzie zzad(zzti zzti, zzz zzz2, zzz zzz3) {
        int i;
        int i2;
        zzie zzc2 = zzti.zzc(zzz2, zzz3);
        int i3 = zzc2.zze;
        zzaaz zzaaz = this.zzl;
        zzaaz.getClass();
        if (zzz3.zzv > zzaaz.zza || zzz3.zzw > zzaaz.zzb) {
            i3 |= 256;
        }
        if (zzag(zzti, zzz3) > zzaaz.zzc) {
            i3 |= 64;
        }
        String str = zzti.zza;
        if (i3 != 0) {
            i = i3;
            i2 = 0;
        } else {
            i2 = zzc2.zzd;
            i = 0;
        }
        return new zzie(str, zzz2, zzz3, i2, i);
    }

    @Nullable
    public final zzie zzae(zzkv zzkv) throws zzin {
        zzie zzae = super.zzae(zzkv);
        zzz zzz2 = zzkv.zza;
        zzz2.getClass();
        this.zzg.zzp(zzz2, zzae);
        return zzae;
    }

    public final zztc zzaj(zzti zzti, zzz zzz2, @Nullable MediaCrypto mediaCrypto, float f) {
        int i;
        int i2;
        zzaaz zzaaz;
        Point point;
        int i3;
        boolean z;
        zzz[] zzzArr;
        char c;
        boolean z2;
        int zzaf;
        zzti zzti2 = zzti;
        zzz zzz3 = zzz2;
        float f2 = f;
        zzz[] zzU = zzU();
        int length = zzU.length;
        int zzag = zzag(zzti, zzz2);
        int i4 = zzz3.zzw;
        int i5 = zzz3.zzv;
        if (length == 1) {
            if (!(zzag == -1 || (zzaf = zzaf(zzti, zzz2)) == -1)) {
                zzag = Math.min((int) (((float) zzag) * 1.5f), zzaf);
            }
            zzaaz = new zzaaz(i5, i4, zzag);
            i2 = i4;
            i = i5;
        } else {
            int i6 = i4;
            int i7 = i5;
            int i8 = 0;
            boolean z3 = false;
            while (i8 < length) {
                zzz zzz4 = zzU[i8];
                zzk zzk2 = zzz3.zzE;
                if (zzk2 != null && zzz4.zzE == null) {
                    zzx zzb2 = zzz4.zzb();
                    zzb2.zzF(zzk2);
                    zzz4 = zzb2.zzan();
                }
                if (zzti2.zzc(zzz3, zzz4).zzd != 0) {
                    int i9 = zzz4.zzv;
                    c = 65535;
                    if (i9 != -1) {
                        zzzArr = zzU;
                        if (zzz4.zzw != -1) {
                            z2 = false;
                            z3 |= z2;
                            i7 = Math.max(i7, i9);
                            i6 = Math.max(i6, zzz4.zzw);
                            zzag = Math.max(zzag, zzag(zzti2, zzz4));
                        }
                    } else {
                        zzzArr = zzU;
                    }
                    z2 = true;
                    z3 |= z2;
                    i7 = Math.max(i7, i9);
                    i6 = Math.max(i6, zzz4.zzw);
                    zzag = Math.max(zzag, zzag(zzti2, zzz4));
                } else {
                    zzzArr = zzU;
                    c = 65535;
                }
                i8++;
                char c2 = c;
                zzU = zzzArr;
            }
            if (z3) {
                zzea.zzf("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + i7 + "x" + i6);
                boolean z4 = i4 > i5;
                int i10 = z4 ? i4 : i5;
                int i11 = true != z4 ? i4 : i5;
                int[] iArr = zzb;
                int i12 = 0;
                while (true) {
                    if (i12 >= 9) {
                        i2 = i4;
                        i = i5;
                        break;
                    }
                    float f3 = (float) i11;
                    i2 = i4;
                    float f4 = (float) i10;
                    i = i5;
                    int i13 = iArr[i12];
                    int[] iArr2 = iArr;
                    float f5 = (float) i13;
                    if (i13 <= i10 || (i3 = (int) ((f3 / f4) * f5)) <= i11) {
                        break;
                    }
                    int i14 = true != z4 ? i13 : i3;
                    if (true != z4) {
                        i13 = i3;
                    }
                    point = zzti2.zzb(i14, i13);
                    float f6 = zzz3.zzz;
                    if (point != null) {
                        z = z4;
                        if (zzti2.zzh(point.x, point.y, (double) f6)) {
                            break;
                        }
                    } else {
                        z = z4;
                    }
                    i12++;
                    i4 = i2;
                    i5 = i;
                    iArr = iArr2;
                    z4 = z;
                }
                point = null;
                if (point != null) {
                    i7 = Math.max(i7, point.x);
                    i6 = Math.max(i6, point.y);
                    zzx zzb3 = zzz2.zzb();
                    zzb3.zzam(i7);
                    zzb3.zzQ(i6);
                    zzag = Math.max(zzag, zzaf(zzti2, zzb3.zzan()));
                    zzea.zzf("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + i7 + "x" + i6);
                }
            } else {
                i2 = i4;
                i = i5;
            }
            zzaaz = new zzaaz(i7, i6, zzag);
        }
        String str = zzti2.zzc;
        this.zzl = zzaaz;
        boolean z5 = this.zzh;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i);
        mediaFormat.setInteger("height", i2);
        zzed.zzb(mediaFormat, zzz3.zzr);
        float f7 = zzz3.zzz;
        if (f7 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f7);
        }
        zzed.zza(mediaFormat, "rotation-degrees", zzz3.zzA);
        zzk zzk3 = zzz3.zzE;
        if (zzk3 != null) {
            zzed.zza(mediaFormat, "color-transfer", zzk3.zzd);
            zzed.zza(mediaFormat, "color-standard", zzk3.zzb);
            zzed.zza(mediaFormat, "color-range", zzk3.zzc);
            byte[] bArr = zzk3.zze;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(zzz3.zzo)) {
            int i15 = zzuc.zza;
            Pair zza = zzdk.zza(zzz2);
            if (zza != null) {
                zzed.zza(mediaFormat, Scopes.PROFILE, ((Integer) zza.first).intValue());
            }
        }
        mediaFormat.setInteger("max-width", zzaaz.zza);
        mediaFormat.setInteger("max-height", zzaaz.zzb);
        zzed.zza(mediaFormat, "max-input-size", zzaaz.zzc);
        mediaFormat.setInteger("priority", 0);
        float f8 = f;
        if (f8 != -1.0f) {
            mediaFormat.setFloat("operating-rate", f8);
        }
        if (z5) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (Build.VERSION.SDK_INT >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.zzJ));
        }
        Surface zzbg = zzbg(zzti);
        if (this.zzo != null && !zzex.zzL(this.zze)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return zztc.zzb(zzti2, mediaFormat, zzz3, zzbg, (MediaCrypto) null);
    }

    public final List zzak(zztr zztr, zzz zzz2, boolean z) throws zztw {
        return zzuc.zzf(zzbh(this.zze, zztr, zzz2, false, false), zzz2);
    }

    public final void zzam(zztf zztf, int i, long j, long j2) {
        Trace.beginSection("releaseOutputBuffer");
        zztf.zzn(i, j2);
        Trace.endSection();
        this.zza.zze++;
        this.zzA = 0;
        if (this.zzo == null) {
            zzcd zzcd = this.zzH;
            if (!zzcd.equals(zzcd.zza) && !zzcd.equals(this.zzI)) {
                this.zzI = zzcd;
                this.zzg.zzt(zzcd);
            }
            if (this.zzi.zzn() && this.zzs != null) {
                zzbk();
            }
        }
    }

    public final void zzan(zzhs zzhs) throws zzin {
        if (this.zzn) {
            ByteBuffer byteBuffer = zzhs.zzf;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b2 = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b3 = byteBuffer.get();
                byte b4 = byteBuffer.get();
                byteBuffer.position(0);
                if (b2 != -75 || s != 60 || s2 != 1 || b3 != 4) {
                    return;
                }
                if (b4 == 0 || b4 == 1) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    zztf zzaF = zzaF();
                    zzaF.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    zzaF.zzq(bundle);
                }
            }
        }
    }

    public final void zzao(Exception exc) {
        zzea.zzd("MediaCodecVideoRenderer", "Video codec error", exc);
        this.zzg.zzs(exc);
    }

    public final void zzap(String str, zztc zztc, long j, long j2) {
        this.zzg.zzk(str, j, j2);
        this.zzm = zzbe(str);
        zzti zzaH = zzaH();
        zzaH.getClass();
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 29 && MimeTypes.VIDEO_VP9.equals(zzaH.zzb)) {
            MediaCodecInfo.CodecProfileLevel[] zzi2 = zzaH.zzi();
            int length = zzi2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (zzi2[i].profile == 16384) {
                    z = true;
                    break;
                } else {
                    i++;
                }
            }
        }
        this.zzn = z;
    }

    public final void zzaq(String str) {
        this.zzg.zzl(str);
    }

    public final void zzar(zzz zzz2, @Nullable MediaFormat mediaFormat) {
        zzz zzz3 = zzz2;
        MediaFormat mediaFormat2 = mediaFormat;
        zztf zzaF = zzaF();
        if (zzaF != null) {
            zzaF.zzr(this.zzw);
        }
        mediaFormat.getClass();
        boolean z = mediaFormat2.containsKey("crop-right") && mediaFormat2.containsKey("crop-left") && mediaFormat2.containsKey("crop-bottom") && mediaFormat2.containsKey("crop-top");
        int integer = z ? (mediaFormat2.getInteger("crop-right") - mediaFormat2.getInteger("crop-left")) + 1 : mediaFormat2.getInteger("width");
        int integer2 = z ? (mediaFormat2.getInteger("crop-bottom") - mediaFormat2.getInteger("crop-top")) + 1 : mediaFormat2.getInteger("height");
        float f = zzz3.zzB;
        int i = zzz3.zzA;
        if (i == 90 || i == 270) {
            f = 1.0f / f;
            int i2 = integer2;
            integer2 = integer;
            integer = i2;
        }
        this.zzH = new zzcd(integer, integer2, f);
        zzaco zzaco = this.zzo;
        if (zzaco == null || !this.zzO) {
            this.zzi.zzj(zzz3.zzz);
        } else {
            zzx zzb2 = zzz2.zzb();
            zzb2.zzam(integer);
            zzb2.zzQ(integer2);
            zzb2.zzad(f);
            zzz zzan = zzb2.zzan();
            int i3 = this.zzq;
            List list = this.zzr;
            if (list == null) {
                list = zzfyq.zzn();
            }
            zzaco.zzl(1, zzan, zzaB(), i3, list);
            this.zzq = 2;
        }
        this.zzO = false;
    }

    public final void zzas(zztf zztf, int i, long j) {
        Trace.beginSection("skipVideoBuffer");
        zztf.zzo(i, false);
        Trace.endSection();
        this.zza.zzf++;
    }

    public final void zzat() {
        zzaco zzaco = this.zzo;
        if (zzaco != null) {
            zzaco.zzw();
            long j = this.zzM;
            if (j == C.TIME_UNSET) {
                j = zzaB();
                this.zzM = j;
            }
            this.zzo.zzp(-j);
        } else {
            this.zzi.zzf(2);
        }
        this.zzO = true;
    }

    public final void zzau() {
        zzaco zzaco = this.zzo;
        if (zzaco != null) {
            zzaco.zzw();
        }
    }

    public final boolean zzav(long j, long j2, @Nullable zztf zztf, @Nullable ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, zzz zzz2) throws zzin {
        zztf zztf2 = zztf;
        int i4 = i;
        long j4 = j3;
        zztf.getClass();
        long zzaA = j4 - zzaA();
        int i5 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.zzk;
            Long l = (Long) priorityQueue.peek();
            if (l == null || l.longValue() >= j4) {
                zzba(i5, 0);
                zzaco zzaco = this.zzo;
            } else {
                priorityQueue.poll();
                i5++;
            }
        }
        zzba(i5, 0);
        zzaco zzaco2 = this.zzo;
        if (zzaco2 == null) {
            zzabs zzabs = this.zzi;
            long zzaB = zzaB();
            zzabq zzabq = this.zzj;
            int zza = zzabs.zza(j3, j, j2, zzaB, z, z2, zzabq);
            if (zza == 0) {
                long zzc2 = zzcX().zzc();
                zzbj(zzaA, zzc2, zzz2);
                zzam(zztf, i, zzaA, zzc2);
                zzbb(zzabq.zzc());
                return true;
            } else if (zza == 1) {
                long zzd2 = zzabq.zzd();
                long zzc3 = zzabq.zzc();
                if (zzd2 == this.zzG) {
                    zzas(zztf2, i4, zzaA);
                } else {
                    zzbj(zzaA, zzd2, zzz2);
                    zzam(zztf, i, zzaA, zzd2);
                }
                zzbb(zzc3);
                this.zzG = zzd2;
                return true;
            } else if (zza == 2) {
                Trace.beginSection("dropVideoBuffer");
                zztf2.zzo(i4, false);
                Trace.endSection();
                zzba(0, 1);
                zzbb(zzabq.zzc());
                return true;
            } else if (zza != 3) {
                return false;
            } else {
                zzas(zztf2, i4, zzaA);
                zzbb(zzabq.zzc());
                return true;
            }
        } else if (!z || z2) {
            return zzaco2.zzz(j4, new zzaaw(this, zztf, i, zzaA));
        } else {
            zzas(zztf2, i4, zzaA);
            return true;
        }
    }

    public final int zzay(zzhs zzhs) {
        return (Build.VERSION.SDK_INT < 34 || this.zzC == null || !zzbo(zzhs)) ? 0 : 32;
    }

    public final void zzba(int i, int i2) {
        zzid zzid = this.zza;
        zzid.zzh += i;
        int i3 = i + i2;
        zzid.zzg += i3;
        this.zzz += i3;
        int i4 = this.zzA + i3;
        this.zzA = i4;
        zzid.zzi = Math.max(i4, zzid.zzi);
    }

    public final void zzbb(long j) {
        zzid zzid = this.zza;
        zzid.zzk += j;
        zzid.zzl++;
        this.zzE += j;
        this.zzF++;
    }

    public final boolean zzbc(long j, long j2, long j3, boolean z, boolean z2) throws zzin {
        int zzd2;
        if (this.zzo != null && this.zzf) {
            j2 -= -this.zzM;
        }
        if (j >= -500000 || z || (zzd2 = zzd(j2)) == 0) {
            return false;
        }
        if (z2) {
            zzid zzid = this.zza;
            int i = zzid.zzd + zzd2;
            zzid.zzd = i;
            zzid.zzf += this.zzB;
            zzid.zzd = this.zzk.size() + i;
        } else {
            this.zza.zzj++;
            zzba(this.zzk.size() + zzd2, this.zzB);
        }
        zzaP();
        zzaco zzaco = this.zzo;
        if (zzaco != null) {
            zzaco.zzj(false);
        }
        return true;
    }

    public final boolean zzbd(zzti zzti) {
        if (zzbe(zzti.zza)) {
            return false;
        }
        if (zzti.zzf) {
            return zzabd.zzb(this.zze);
        }
        return true;
    }

    public final void zzu() {
        zzaco zzaco = this.zzo;
        if (zzaco != null) {
            int i = this.zzq;
            if (i == 0 || i == 1) {
                this.zzq = 0;
            } else {
                zzaco.zzh();
            }
        } else {
            this.zzi.zzb();
        }
    }

    public final void zzv(int i, @Nullable Object obj) throws zzin {
        boolean z = true;
        if (i == 1) {
            zzbm(obj);
        } else if (i == 7) {
            obj.getClass();
            zzabp zzabp = (zzabp) obj;
            this.zzL = zzabp;
            zzaco zzaco = this.zzo;
            if (zzaco != null) {
                zzaco.zzv(zzabp);
            }
        } else if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            if (this.zzK != intValue) {
                this.zzK = intValue;
            }
        } else if (i == 4) {
            obj.getClass();
            int intValue2 = ((Integer) obj).intValue();
            this.zzw = intValue2;
            zztf zzaF = zzaF();
            if (zzaF != null) {
                zzaF.zzr(intValue2);
            }
        } else if (i == 5) {
            obj.getClass();
            int intValue3 = ((Integer) obj).intValue();
            this.zzx = intValue3;
            zzaco zzaco2 = this.zzo;
            if (zzaco2 != null) {
                zzaco2.zzq(intValue3);
            } else {
                this.zzi.zzh(intValue3);
            }
        } else if (i == 13) {
            obj.getClass();
            List list = (List) obj;
            if (list.equals(zzbz.zza)) {
                zzaco zzaco3 = this.zzo;
                if (zzaco3 != null && zzaco3.zzC()) {
                    zzaco3.zzm();
                    return;
                }
                return;
            }
            this.zzr = list;
            zzaco zzaco4 = this.zzo;
            if (zzaco4 != null) {
                zzaco4.zzu(list);
            }
        } else if (i != 14) {
            switch (i) {
                case 16:
                    obj.getClass();
                    this.zzJ = ((Integer) obj).intValue();
                    zztf zzaF2 = zzaF();
                    if (zzaF2 != null && Build.VERSION.SDK_INT >= 35) {
                        Bundle bundle = new Bundle();
                        bundle.putInt("importance", Math.max(0, -this.zzJ));
                        zzaF2.zzq(bundle);
                        return;
                    }
                    return;
                case 17:
                    Surface surface = this.zzs;
                    zzbm((Object) null);
                    obj.getClass();
                    ((zzaba) obj).zzv(1, surface);
                    return;
                case 18:
                    boolean z2 = this.zzC != null;
                    zzmh zzmh = (zzmh) obj;
                    this.zzC = zzmh;
                    if (zzmh == null) {
                        z = false;
                    }
                    if (z2 != z) {
                        zzaZ();
                        return;
                    }
                    return;
                default:
                    super.zzv(i, obj);
                    return;
            }
        } else {
            obj.getClass();
            zzeo zzeo = (zzeo) obj;
            if (zzeo.zzb() != 0 && zzeo.zza() != 0) {
                this.zzu = zzeo;
                zzaco zzaco5 = this.zzo;
                if (zzaco5 != null) {
                    Surface surface2 = this.zzs;
                    zzdd.zzb(surface2);
                    zzaco5.zzs(surface2, zzeo);
                }
            }
        }
    }

    public final void zzy() {
        this.zzI = null;
        this.zzN = C.TIME_UNSET;
        this.zzv = false;
        this.zzD = true;
        try {
            super.zzy();
        } finally {
            zzaci zzaci = this.zzg;
            zzaci.zzm(this.zza);
            zzaci.zzt(zzcd.zza);
        }
    }

    public final void zzz(boolean z, boolean z2) throws zzin {
        super.zzz(z, z2);
        zzo();
        this.zzg.zzo(this.zza);
        if (!this.zzp) {
            if (this.zzr != null && this.zzo == null) {
                zzabh zzabh = new zzabh(this.zze, this.zzi);
                zzabh.zze(true);
                zzabh.zzd(zzcX());
                zzabo zzf2 = zzabh.zzf();
                zzf2.zzt(1);
                this.zzo = zzf2.zze(0);
            }
            this.zzp = true;
        }
        boolean z3 = !z2;
        zzaco zzaco = this.zzo;
        if (zzaco != null) {
            zzaco.zzr(new zzaav(this), zzgef.zzc());
            zzabp zzabp = this.zzL;
            if (zzabp != null) {
                this.zzo.zzv(zzabp);
            }
            if (this.zzs != null && !this.zzu.equals(zzeo.zza)) {
                this.zzo.zzs(this.zzs, this.zzu);
            }
            this.zzo.zzq(this.zzx);
            this.zzo.zzt(zzax());
            List list = this.zzr;
            if (list != null) {
                this.zzo.zzu(list);
            }
            this.zzq = z3;
            zzaI();
            return;
        }
        zzabs zzabs = this.zzi;
        zzabs.zzi(zzcX());
        zzabs.zzf(z3 ? 1 : 0);
    }
}
