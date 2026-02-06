package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Objects;

public abstract class zztp extends zzic {
    private static final byte[] zzb = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    @Nullable
    private zzti zzA;
    private int zzB;
    private boolean zzC;
    private boolean zzD;
    private boolean zzE;
    private boolean zzF;
    private boolean zzG;
    private long zzH;
    private boolean zzI;
    private long zzJ;
    private int zzK;
    private int zzL;
    @Nullable
    private ByteBuffer zzM;
    private boolean zzN;
    private boolean zzO;
    private boolean zzP;
    private boolean zzQ;
    private boolean zzR;
    private boolean zzS;
    private int zzT;
    private int zzU;
    private int zzV;
    private boolean zzW;
    private boolean zzX;
    private boolean zzY;
    private long zzZ;
    protected zzid zza;
    private long zzaa;
    private boolean zzab;
    private boolean zzac;
    private boolean zzad;
    private zztn zzae;
    private long zzaf;
    private boolean zzag;
    private boolean zzah;
    private boolean zzai;
    private long zzaj;
    private long zzak;
    @Nullable
    private zzsi zzal;
    @Nullable
    private zzsi zzam;
    private final zztd zzc;
    private final zztr zzd;
    private final float zze;
    private final zzhs zzf = new zzhs(0, 0);
    private final zzhs zzg = new zzhs(0, 0);
    private final zzhs zzh = new zzhs(2, 0);
    private final zzsw zzi;
    private final MediaCodec.BufferInfo zzj;
    private final ArrayDeque zzk;
    private final zzrv zzl;
    @Nullable
    private zzz zzm;
    private zzz zzn;
    /* access modifiers changed from: private */
    public zzlz zzo;
    @Nullable
    private MediaCrypto zzp;
    private long zzq;
    private float zzr;
    private float zzs;
    @Nullable
    private zztf zzt;
    @Nullable
    private zzz zzu;
    @Nullable
    private MediaFormat zzv;
    private boolean zzw;
    private float zzx;
    @Nullable
    private ArrayDeque zzy;
    @Nullable
    private zztl zzz;

    public zztp(int i, zztd zztd, zztr zztr, boolean z, float f) {
        super(i);
        this.zzc = zztd;
        zztr.getClass();
        this.zzd = zztr;
        this.zze = f;
        zzsw zzsw = new zzsw();
        this.zzi = zzsw;
        this.zzj = new MediaCodec.BufferInfo();
        this.zzr = 1.0f;
        this.zzs = 1.0f;
        this.zzq = C.TIME_UNSET;
        this.zzk = new ArrayDeque();
        this.zzae = zztn.zza;
        zzsw.zzj(0);
        zzsw.zzc.order(ByteOrder.nativeOrder());
        this.zzl = new zzrv();
        this.zzx = -1.0f;
        this.zzB = 0;
        this.zzT = 0;
        this.zzK = -1;
        this.zzL = -1;
        this.zzJ = C.TIME_UNSET;
        this.zzZ = C.TIME_UNSET;
        this.zzaa = C.TIME_UNSET;
        this.zzaf = C.TIME_UNSET;
        this.zzH = C.TIME_UNSET;
        this.zzU = 0;
        this.zzV = 0;
        this.zza = new zzid();
        this.zzaj = C.TIME_UNSET;
        this.zzak = C.TIME_UNSET;
    }

    public static boolean zzaY(zzz zzz2) {
        return zzz2.zzN == 0;
    }

    private final void zzaf() {
        this.zzP = false;
        zzal();
    }

    private final void zzag() throws zzin {
        if (this.zzW) {
            this.zzU = 1;
            this.zzV = 3;
            return;
        }
        zzaM();
        zzaJ();
    }

    private final void zzah() {
        try {
            zztf zztf = this.zzt;
            zzdd.zzb(zztf);
            zztf.zzj();
        } finally {
            zzaN();
        }
    }

    private final void zzai() throws zzin {
        int i = this.zzV;
        if (i == 1) {
            zzah();
        } else if (i == 2) {
            zzah();
            zzbc();
        } else if (i != 3) {
            this.zzac = true;
            zzau();
        } else {
            zzaM();
            zzaJ();
        }
    }

    private final void zzal() {
        zzam();
        this.zzR = false;
        this.zzi.zzb();
        this.zzh.zzb();
        this.zzQ = false;
        this.zzl.zzb();
    }

    private final void zzam() {
        this.zzZ = C.TIME_UNSET;
        this.zzaa = C.TIME_UNSET;
        this.zzaf = C.TIME_UNSET;
    }

    private final void zzas() {
        this.zzK = -1;
        this.zzg.zzc = null;
    }

    private final void zzba() {
        this.zzL = -1;
        this.zzM = null;
    }

    private final void zzbb(zztn zztn) {
        this.zzae = zztn;
        if (zztn.zzd != C.TIME_UNSET) {
            this.zzag = true;
        }
    }

    private final void zzbc() throws zzin {
        zzsi zzsi = this.zzam;
        zzsi.getClass();
        this.zzal = zzsi;
        this.zzU = 0;
        this.zzV = 0;
    }

    private final boolean zzbd() throws zzin {
        if (this.zzW) {
            this.zzU = 1;
            if (this.zzD) {
                this.zzV = 3;
                return false;
            }
            this.zzV = 2;
        } else {
            zzbc();
        }
        return true;
    }

    private final boolean zzbe() {
        if (this.zzt == null) {
            return false;
        }
        if (zzaX()) {
            zzaM();
            return true;
        } else if (zzaV()) {
            zzah();
            return false;
        } else {
            long j = this.zzak;
            if (j == C.TIME_UNSET || zzcW() > j || this.zzaf >= j) {
                return false;
            }
            this.zzai = true;
            this.zzak = C.TIME_UNSET;
            return false;
        }
    }

    private final boolean zzbf() {
        return this.zzL >= 0;
    }

    private final boolean zzbg(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        zzz zzz2 = this.zzn;
        if (zzz2 == null || !Objects.equals(zzz2.zzo, MimeTypes.AUDIO_OPUS)) {
            return true;
        }
        return !zzaeq.zzf(j, j2);
    }

    private final boolean zzbh(int i) throws zzin {
        zzkv zzl2 = zzl();
        zzhs zzhs = this.zzf;
        zzhs.zzb();
        int zzcV = zzcV(zzl2, zzhs, i | 4);
        if (zzcV == -5) {
            zzae(zzl2);
            return true;
        } else if (zzcV != -4 || !zzhs.zzf()) {
            return false;
        } else {
            this.zzab = true;
            zzai();
            return false;
        }
    }

    private final boolean zzbi(long j) {
        return this.zzq == C.TIME_UNSET || zzcX().zzb() - j < this.zzq;
    }

    private final boolean zzbj(@Nullable zzz zzz2) throws zzin {
        if (!(this.zzt == null || this.zzV == 3 || zzcU() == 0)) {
            float f = this.zzs;
            zzz2.getClass();
            float zzaa2 = zzaa(f, zzz2, zzU());
            float f2 = this.zzx;
            if (f2 != zzaa2) {
                if (zzaa2 == -1.0f) {
                    zzag();
                    return false;
                } else if (f2 != -1.0f || zzaa2 > this.zze) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", zzaa2);
                    zztf zztf = this.zzt;
                    zztf.getClass();
                    zztf.zzq(bundle);
                    this.zzx = zzaa2;
                }
            }
        }
        return true;
    }

    public void zzA(long j, boolean z) throws zzin {
        this.zzab = false;
        this.zzac = false;
        if (this.zzP) {
            zzal();
        } else {
            zzaP();
        }
        zzet zzet = this.zzae.zze;
        if (zzet.zza() > 0) {
            this.zzad = true;
        }
        zzet.zze();
        this.zzk.clear();
    }

    public void zzD() {
        try {
            zzaf();
            zzaM();
        } finally {
            this.zzam = null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003d, code lost:
        if (r7 >= r5) goto L_0x003f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void zzG(com.google.android.gms.internal.ads.zzz[] r13, long r14, long r16, com.google.android.gms.internal.ads.zzvh r18) throws com.google.android.gms.internal.ads.zzin {
        /*
            r12 = this;
            r0 = r12
            com.google.android.gms.internal.ads.zztn r1 = r0.zzae
            long r1 = r1.zzd
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L_0x0027
            com.google.android.gms.internal.ads.zztn r1 = new com.google.android.gms.internal.ads.zztn
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.zzbb(r1)
            boolean r1 = r0.zzah
            if (r1 == 0) goto L_0x005b
            r12.zzat()
            return
        L_0x0027:
            java.util.ArrayDeque r1 = r0.zzk
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L_0x005c
            long r5 = r0.zzZ
            int r2 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r2 == 0) goto L_0x003f
            long r7 = r0.zzaf
            int r2 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r2 == 0) goto L_0x005c
            int r2 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r2 < 0) goto L_0x005c
        L_0x003f:
            com.google.android.gms.internal.ads.zztn r1 = new com.google.android.gms.internal.ads.zztn
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.zzbb(r1)
            com.google.android.gms.internal.ads.zztn r1 = r0.zzae
            long r1 = r1.zzd
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L_0x005b
            r12.zzat()
        L_0x005b:
            return
        L_0x005c:
            com.google.android.gms.internal.ads.zztn r9 = new com.google.android.gms.internal.ads.zztn
            long r3 = r0.zzZ
            r2 = r9
            r5 = r14
            r7 = r16
            r2.<init>(r3, r5, r7)
            r1.add(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zztp.zzG(com.google.android.gms.internal.ads.zzz[], long, long, com.google.android.gms.internal.ads.zzvh):void");
    }

    public void zzN(float f, float f2) throws zzin {
        this.zzr = f;
        this.zzs = f2;
        zzbj(this.zzu);
    }

    /* JADX WARNING: type inference failed for: r3v1 */
    /* JADX WARNING: type inference failed for: r3v42 */
    /* JADX WARNING: type inference failed for: r3v52 */
    /* JADX WARNING: type inference failed for: r3v59 */
    /* JADX WARNING: type inference failed for: r3v65 */
    /* JADX WARNING: type inference failed for: r3v66 */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x01de, code lost:
        r15.zzQ = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x0205, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x0206, code lost:
        r13 = false;
        r14 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:193:0x029b, code lost:
        r1 = r9;
        r4 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:217:0x02fb, code lost:
        if (r15.zzn != null) goto L_0x02fd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:269:0x03ae, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:274:0x03ba, code lost:
        r1 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:284:0x03d9, code lost:
        r3 = r3;
        r3 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:285:?, code lost:
        r5 = r4.zzt;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:286:0x03db, code lost:
        if (r5 == null) goto L_0x03e6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:288:0x03e0, code lost:
        if (r4.zzU == 2) goto L_0x03e6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:290:0x03e4, code lost:
        if (r4.zzab == false) goto L_0x03e9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:293:0x03eb, code lost:
        if (r4.zzK >= 0) goto L_0x0400;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:295:?, code lost:
        r3 = r5.zza();
        r4.zzK = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:296:0x03f3, code lost:
        if (r3 < 0) goto L_0x03e6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:297:0x03f5, code lost:
        r6 = r4.zzg;
        r6.zzc = r5.zzf(r3);
        r6.zzb();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:301:0x0403, code lost:
        if (r4.zzU != 1) goto L_0x0421;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:304:0x0407, code lost:
        if (r4.zzG != false) goto L_0x041e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:305:0x0409, code lost:
        r4.zzX = true;
        r5.zzk(r4.zzK, 0, 0, 0, 4);
        zzas();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:306:0x0419, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:307:0x041a, code lost:
        r2 = r0;
        r1 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:308:0x041e, code lost:
        r4.zzU = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:311:0x0423, code lost:
        if (r4.zzE == false) goto L_0x044f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:312:0x0425, code lost:
        r3 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:314:?, code lost:
        r4.zzE = false;
        r6 = r4.zzg.zzc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:315:0x042c, code lost:
        r6.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:317:?, code lost:
        r6.put(zzb);
        r5.zzk(r4.zzK, 0, 38, 0, 0);
        zzas();
        r4.zzW = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:318:0x0446, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:319:0x0447, code lost:
        r2 = r0;
        r1 = true;
        r3 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:320:0x044b, code lost:
        r0 = e;
        r3 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:322:0x044f, code lost:
        r3 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:325:0x0452, code lost:
        if (r4.zzT != 1) goto L_0x047b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:326:0x0454, code lost:
        r14 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:328:?, code lost:
        r6 = r4.zzu;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:329:0x0457, code lost:
        r6.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:332:0x0460, code lost:
        if (r14 >= r6.zzr.size()) goto L_0x0479;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:333:0x0462, code lost:
        r6 = (byte[]) r4.zzu.zzr.get(r14);
        r7 = r4.zzg.zzc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:334:0x0470, code lost:
        r7.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:336:?, code lost:
        r7.put(r6);
        r14 = r14 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:337:0x0479, code lost:
        r4.zzT = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:339:?, code lost:
        r6 = r4.zzg;
        r7 = r6.zzc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:340:0x047f, code lost:
        r7.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:342:?, code lost:
        r7 = r7.position();
        r8 = zzl();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:344:?, code lost:
        r6 = r4.zzcV(r8, r6, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:346:0x048f, code lost:
        if (r6 != -3) goto L_0x049d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:349:0x0495, code lost:
        if (zzR() == false) goto L_0x05c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:350:0x0497, code lost:
        r4.zzaa = r4.zzZ;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:352:0x049e, code lost:
        if (r6 != -5) goto L_0x04b0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:354:0x04a2, code lost:
        if (r4.zzT != 2) goto L_0x04ab;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:355:0x04a4, code lost:
        r4.zzg.zzb();
        r4.zzT = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:356:0x04ab, code lost:
        r4.zzae(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:358:?, code lost:
        r6 = r4.zzg;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:359:0x04b6, code lost:
        if (r6.zzf() == false) goto L_0x04e5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:361:?, code lost:
        r4.zzaa = r4.zzZ;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:362:0x04be, code lost:
        if (r4.zzT != 2) goto L_0x04c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:363:0x04c0, code lost:
        r6.zzb();
        r4.zzT = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:364:0x04c5, code lost:
        r4.zzab = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:365:0x04c9, code lost:
        if (r4.zzW != false) goto L_0x04d0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:366:0x04cb, code lost:
        zzai();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:368:0x04d2, code lost:
        if (r4.zzG != false) goto L_0x05c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:369:0x04d4, code lost:
        r4.zzX = true;
        r5.zzk(r4.zzK, 0, 0, 0, 4);
        zzas();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:372:0x04e7, code lost:
        if (r4.zzW != false) goto L_0x04fa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:375:0x04ed, code lost:
        if (r6.zzg() != false) goto L_0x04fa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:376:0x04ef, code lost:
        r6.zzb();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:377:0x04f4, code lost:
        if (r4.zzT != 2) goto L_0x05b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:378:0x04f6, code lost:
        r4.zzT = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:381:0x04fe, code lost:
        if (r4.zzaU(r6) != false) goto L_0x05b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:382:0x0500, code lost:
        r8 = r6.zzl();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:383:0x0504, code lost:
        if (r8 == false) goto L_0x050b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:385:?, code lost:
        r6.zzb.zzb(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:387:?, code lost:
        r9 = r6.zze;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:388:0x050f, code lost:
        if (r4.zzad == false) goto L_0x0538;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:390:?, code lost:
        r7 = r4.zzk;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:391:0x0517, code lost:
        if (r7.isEmpty() != false) goto L_0x052a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:392:0x0519, code lost:
        r7 = ((com.google.android.gms.internal.ads.zztn) r7.peekLast()).zze;
        r11 = r4.zzm;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:393:0x0523, code lost:
        r11.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:395:?, code lost:
        r7.zzd(r9, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:396:0x052a, code lost:
        r7 = r4.zzae.zze;
        r11 = r4.zzm;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:397:0x0530, code lost:
        r11.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:399:?, code lost:
        r7.zzd(r9, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0086, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:400:0x0536, code lost:
        r4.zzad = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:402:?, code lost:
        r14 = java.lang.Math.max(r4.zzZ, r9);
        r4.zzZ = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:403:0x0544, code lost:
        if (zzR() != false) goto L_0x054c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:406:0x054a, code lost:
        if (r6.zzh() == false) goto L_0x054e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:408:?, code lost:
        r4.zzaa = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:409:0x054e, code lost:
        r6.zzk();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:410:0x0555, code lost:
        if (r6.zze() == false) goto L_0x055a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:412:?, code lost:
        r4.zzan(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:414:?, code lost:
        r4.zzaL(r6);
        r11 = r4.zzay(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:415:0x0565, code lost:
        if (android.os.Build.VERSION.SDK_INT < 34) goto L_0x056b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:417:0x0569, code lost:
        if ((r11 & 32) != 0) goto L_0x0578;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:418:0x056b, code lost:
        zzo();
        r4.zzak = java.lang.Math.max(r4.zzak, r6.zze);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:419:0x0578, code lost:
        if (r8 == false) goto L_0x058a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:420:0x057a, code lost:
        r5.zzl(r4.zzK, 0, r6.zzb, r9, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:421:0x0585, code lost:
        r0 = e;
        r3 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:423:0x058a, code lost:
        r7 = r4.zzK;
        r6 = r6.zzc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:424:0x058e, code lost:
        r6.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:426:?, code lost:
        r5.zzk(r7, 0, r6.limit(), r9, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:427:0x059b, code lost:
        zzas();
        r4.zzW = true;
        r4.zzT = 0;
        r4.zza.zzc++;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:428:0x05ab, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:429:0x05ac, code lost:
        r4.zzao(r0);
        r4.zzbh(0);
        zzah();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:433:0x05be, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:434:0x05bf, code lost:
        r3 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:435:0x05c1, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:436:0x05c2, code lost:
        r3 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x008d, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:445:0x05d9, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:446:0x05da, code lost:
        r3 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:456:0x05f5, code lost:
        r0 = e;
        r3 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:458:0x05f8, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:459:0x05f9, code lost:
        r1 = true;
        r3 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:460:0x05fb, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:461:0x05fc, code lost:
        r3 = false;
        r1 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00a7, code lost:
        r14 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:?, code lost:
        r15.zzac = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00aa, code lost:
        r13 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x00d4, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x00d5, code lost:
        r13 = false;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:327:0x0455, B:449:0x05e0] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:327:0x0455, B:452:0x05ec] */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:239:0x0331 A[SYNTHETIC, Splitter:B:239:0x0331] */
    /* JADX WARNING: Removed duplicated region for block: B:252:0x0383  */
    /* JADX WARNING: Removed duplicated region for block: B:269:0x03ae A[Catch:{ CryptoException -> 0x03ae, IllegalStateException -> 0x03aa }, ExcHandler: CryptoException (e android.media.MediaCodec$CryptoException), PHI: r4 
      PHI: (r4v14 com.google.android.gms.internal.ads.zztp) = (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v27 com.google.android.gms.internal.ads.zztp) binds: [B:302:0x0405, B:294:0x03ed, B:256:0x0389] A[DONT_GENERATE, DONT_INLINE], Splitter:B:256:0x0389] */
    /* JADX WARNING: Removed duplicated region for block: B:278:0x03c6 A[LOOP:2: B:158:0x022d->B:278:0x03c6, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:320:0x044b A[ExcHandler: CryptoException (e android.media.MediaCodec$CryptoException), PHI: r3 r4 
      PHI: (r3v13 boolean) = (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v29 boolean), (r3v31 boolean), (r3v31 boolean), (r3v31 boolean), (r3v31 boolean), (r3v53 boolean), (r3v55 boolean), (r3v56 boolean), (r3v61 boolean) binds: [B:323:0x0450, B:324:?, B:338:0x047b, B:339:?, B:341:0x0482, B:343:0x048a, B:357:0x04b0, B:370:0x04e5, B:371:?, B:379:0x04fa, B:386:0x050b, B:387:?, B:401:0x0538, B:413:0x055a, B:425:0x0591, B:411:0x0557, B:412:?, B:407:0x054c, B:404:0x0546, B:389:0x0511, B:398:0x0533, B:394:0x0526, B:384:0x0506, B:385:?, B:373:0x04e9, B:360:0x04b8, B:347:0x0491, B:327:0x0455, B:328:?, B:330:0x045a, B:335:0x0473, B:313:0x0426, B:314:?, B:316:0x042f, B:317:?, B:449:0x05e0, B:450:?, B:452:0x05ec, B:284:0x03d9] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r4v8 com.google.android.gms.internal.ads.zztp) = (r4v7 com.google.android.gms.internal.ads.zztp), (r4v7 com.google.android.gms.internal.ads.zztp), (r4v7 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp), (r4v11 com.google.android.gms.internal.ads.zztp) binds: [B:449:0x05e0, B:450:?, B:452:0x05ec, B:284:0x03d9, B:323:0x0450, B:324:?, B:338:0x047b, B:339:?, B:341:0x0482, B:343:0x048a, B:357:0x04b0, B:370:0x04e5, B:371:?, B:379:0x04fa, B:386:0x050b, B:387:?, B:401:0x0538, B:413:0x055a, B:425:0x0591, B:411:0x0557, B:412:?, B:407:0x054c, B:404:0x0546, B:389:0x0511, B:398:0x0533, B:394:0x0526, B:384:0x0506, B:385:?, B:373:0x04e9, B:360:0x04b8, B:347:0x0491, B:327:0x0455, B:328:?, B:330:0x045a, B:335:0x0473, B:313:0x0426, B:314:?, B:316:0x042f, B:317:?] A[DONT_GENERATE, DONT_INLINE], Splitter:B:327:0x0455] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x008d A[ExcHandler: CryptoException (e android.media.MediaCodec$CryptoException), PHI: r15 
      PHI: (r15v15 com.google.android.gms.internal.ads.zztp) = (r15v13 com.google.android.gms.internal.ads.zztp), (r15v13 com.google.android.gms.internal.ads.zztp), (r15v11 com.google.android.gms.internal.ads.zztp), (r15v11 com.google.android.gms.internal.ads.zztp), (r15v22 com.google.android.gms.internal.ads.zztp), (r15v22 com.google.android.gms.internal.ads.zztp) binds: [B:56:0x00a8, B:57:?, B:29:0x0040, B:30:?, B:37:0x007f, B:38:?] A[DONT_GENERATE, DONT_INLINE], Splitter:B:29:0x0040] */
    /* JADX WARNING: Removed duplicated region for block: B:445:0x05d9 A[ExcHandler: CryptoException (e android.media.MediaCodec$CryptoException), PHI: r13 r15 
      PHI: (r13v2 boolean) = (r13v1 boolean), (r13v1 boolean), (r13v1 boolean), (r13v4 boolean), (r13v4 boolean), (r13v4 boolean), (r13v4 boolean), (r13v4 boolean), (r13v4 boolean) binds: [B:153:0x021c, B:154:?, B:156:0x0220, B:160:0x0232, B:222:0x030b, B:236:0x032b, B:237:?, B:246:0x034a, B:247:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r15v2 com.google.android.gms.internal.ads.zztp) = (r15v0 com.google.android.gms.internal.ads.zztp), (r15v0 com.google.android.gms.internal.ads.zztp), (r15v0 com.google.android.gms.internal.ads.zztp), (r15v4 com.google.android.gms.internal.ads.zztp), (r15v4 com.google.android.gms.internal.ads.zztp), (r15v4 com.google.android.gms.internal.ads.zztp), (r15v4 com.google.android.gms.internal.ads.zztp), (r15v4 com.google.android.gms.internal.ads.zztp), (r15v4 com.google.android.gms.internal.ads.zztp) binds: [B:153:0x021c, B:154:?, B:156:0x0220, B:160:0x0232, B:222:0x030b, B:236:0x032b, B:237:?, B:246:0x034a, B:247:?] A[DONT_GENERATE, DONT_INLINE], Splitter:B:153:0x021c] */
    /* JADX WARNING: Removed duplicated region for block: B:469:0x060c  */
    /* JADX WARNING: Removed duplicated region for block: B:477:0x062f  */
    /* JADX WARNING: Removed duplicated region for block: B:478:0x0631  */
    /* JADX WARNING: Removed duplicated region for block: B:480:0x0634  */
    /* JADX WARNING: Removed duplicated region for block: B:483:0x0643  */
    /* JADX WARNING: Removed duplicated region for block: B:484:0x0646  */
    /* JADX WARNING: Removed duplicated region for block: B:504:0x03d6 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x00d4 A[Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }, ExcHandler: CryptoException (e android.media.MediaCodec$CryptoException), Splitter:B:52:0x00a3] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void zzW(long r28, long r30) throws com.google.android.gms.internal.ads.zzin {
        /*
            r27 = this;
            r15 = r27
            r14 = 0
            r13 = 1
            boolean r1 = r15.zzac     // Catch:{ CryptoException -> 0x0604, IllegalStateException -> 0x0600 }
            if (r1 == 0) goto L_0x0019
            r27.zzau()     // Catch:{ CryptoException -> 0x0013, IllegalStateException -> 0x000c }
            return
        L_0x000c:
            r0 = move-exception
            r2 = r0
            r1 = r13
            r3 = r14
        L_0x0010:
            r4 = r15
            goto L_0x0607
        L_0x0013:
            r0 = move-exception
            r1 = r0
            r3 = r14
        L_0x0016:
            r4 = r15
            goto L_0x0650
        L_0x0019:
            com.google.android.gms.internal.ads.zzz r1 = r15.zzm     // Catch:{ CryptoException -> 0x0604, IllegalStateException -> 0x0600 }
            r11 = 2
            if (r1 != 0) goto L_0x0026
            boolean r1 = r15.zzbh(r11)     // Catch:{ CryptoException -> 0x0013, IllegalStateException -> 0x000c }
            if (r1 == 0) goto L_0x0025
            goto L_0x0026
        L_0x0025:
            return
        L_0x0026:
            r27.zzaJ()     // Catch:{ CryptoException -> 0x0604, IllegalStateException -> 0x0600 }
            boolean r1 = r15.zzP     // Catch:{ CryptoException -> 0x0604, IllegalStateException -> 0x0600 }
            if (r1 == 0) goto L_0x0216
            java.lang.String r1 = "bypassRender"
            android.os.Trace.beginSection(r1)     // Catch:{ CryptoException -> 0x0212, IllegalStateException -> 0x020a }
        L_0x0032:
            boolean r1 = r15.zzac     // Catch:{ CryptoException -> 0x0212, IllegalStateException -> 0x020a }
            r1 = r1 ^ r13
            com.google.android.gms.internal.ads.zzdd.zzf(r1)     // Catch:{ CryptoException -> 0x0212, IllegalStateException -> 0x020a }
            com.google.android.gms.internal.ads.zzsw r11 = r15.zzi     // Catch:{ CryptoException -> 0x0212, IllegalStateException -> 0x020a }
            boolean r1 = r11.zzq()     // Catch:{ CryptoException -> 0x0212, IllegalStateException -> 0x020a }
            if (r1 == 0) goto L_0x00a1
            java.nio.ByteBuffer r7 = r11.zzc     // Catch:{ CryptoException -> 0x008d, IllegalStateException -> 0x0086 }
            int r8 = r15.zzL     // Catch:{ CryptoException -> 0x008d, IllegalStateException -> 0x0086 }
            int r10 = r11.zzm()     // Catch:{ CryptoException -> 0x008d, IllegalStateException -> 0x0086 }
            long r4 = r11.zze     // Catch:{ CryptoException -> 0x008d, IllegalStateException -> 0x0086 }
            long r1 = r27.zzcW()     // Catch:{ CryptoException -> 0x008d, IllegalStateException -> 0x0086 }
            long r12 = r11.zzn()     // Catch:{ CryptoException -> 0x008d, IllegalStateException -> 0x0086 }
            boolean r13 = r15.zzbg(r1, r12)     // Catch:{ CryptoException -> 0x008d, IllegalStateException -> 0x0086 }
            boolean r18 = r11.zzf()     // Catch:{ CryptoException -> 0x008d, IllegalStateException -> 0x0086 }
            com.google.android.gms.internal.ads.zzz r12 = r15.zzn     // Catch:{ CryptoException -> 0x008d, IllegalStateException -> 0x0086 }
            r12.getClass()
            r6 = 0
            r9 = 0
            r1 = r27
            r2 = r28
            r19 = r4
            r4 = r30
            r17 = r11
            r21 = r12
            r11 = r19
            r14 = r18
            r15 = r21
            boolean r1 = r1.zzav(r2, r4, r6, r7, r8, r9, r10, r11, r13, r14, r15)     // Catch:{ CryptoException -> 0x0097, IllegalStateException -> 0x0093 }
            if (r1 == 0) goto L_0x009b
            long r1 = r17.zzn()     // Catch:{ CryptoException -> 0x0097, IllegalStateException -> 0x0093 }
            r15 = r27
            r15.zzaK(r1)     // Catch:{ CryptoException -> 0x008d, IllegalStateException -> 0x0086 }
            r17.zzb()     // Catch:{ CryptoException -> 0x008d, IllegalStateException -> 0x0086 }
            goto L_0x00a3
        L_0x0086:
            r0 = move-exception
        L_0x0087:
            r2 = r0
            r4 = r15
        L_0x0089:
            r1 = 1
        L_0x008a:
            r3 = 0
            goto L_0x0607
        L_0x008d:
            r0 = move-exception
        L_0x008e:
            r1 = r0
            r4 = r15
        L_0x0090:
            r3 = 0
            goto L_0x0650
        L_0x0093:
            r0 = move-exception
            r15 = r27
            goto L_0x0087
        L_0x0097:
            r0 = move-exception
            r15 = r27
            goto L_0x008e
        L_0x009b:
            r15 = r27
            r13 = 0
            r14 = 1
            goto L_0x01fd
        L_0x00a1:
            r17 = r11
        L_0x00a3:
            boolean r1 = r15.zzab     // Catch:{ CryptoException -> 0x00d4, IllegalStateException -> 0x0205 }
            if (r1 == 0) goto L_0x00b2
            r14 = 1
            r15.zzac = r14     // Catch:{ CryptoException -> 0x008d, IllegalStateException -> 0x00ad }
            r13 = 0
            goto L_0x01fd
        L_0x00ad:
            r0 = move-exception
            r2 = r0
            r1 = r14
            r4 = r15
            goto L_0x008a
        L_0x00b2:
            r14 = 1
            boolean r1 = r15.zzQ     // Catch:{ CryptoException -> 0x00d4, IllegalStateException -> 0x00d1 }
            if (r1 == 0) goto L_0x00d7
            com.google.android.gms.internal.ads.zzhs r1 = r15.zzh     // Catch:{ CryptoException -> 0x00d4, IllegalStateException -> 0x00d1 }
            r2 = r17
            boolean r1 = r2.zzp(r1)     // Catch:{ CryptoException -> 0x00d4, IllegalStateException -> 0x00d1 }
            com.google.android.gms.internal.ads.zzdd.zzf(r1)     // Catch:{ CryptoException -> 0x00d4, IllegalStateException -> 0x00d1 }
            r13 = 0
            r15.zzQ = r13     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            goto L_0x00da
        L_0x00c6:
            r0 = move-exception
        L_0x00c7:
            r2 = r0
            r3 = r13
            r1 = r14
            goto L_0x0010
        L_0x00cc:
            r0 = move-exception
        L_0x00cd:
            r1 = r0
            r3 = r13
            goto L_0x0016
        L_0x00d1:
            r0 = move-exception
            r13 = 0
            goto L_0x00c7
        L_0x00d4:
            r0 = move-exception
            r13 = 0
            goto L_0x00cd
        L_0x00d7:
            r2 = r17
            r13 = 0
        L_0x00da:
            boolean r1 = r15.zzR     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r1 == 0) goto L_0x00f8
            boolean r1 = r2.zzq()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r1 != 0) goto L_0x00f1
            r27.zzaf()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r15.zzR = r13     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r27.zzaJ()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            boolean r1 = r15.zzP     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r1 == 0) goto L_0x01fd
            goto L_0x00f8
        L_0x00f1:
            r26 = r14
            r14 = r13
            r13 = r26
            goto L_0x0032
        L_0x00f8:
            boolean r1 = r15.zzab     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r1 = r1 ^ r14
            com.google.android.gms.internal.ads.zzdd.zzf(r1)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            com.google.android.gms.internal.ads.zzkv r1 = r27.zzl()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            com.google.android.gms.internal.ads.zzhs r3 = r15.zzh     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r3.zzb()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
        L_0x0107:
            r3.zzb()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            int r4 = r15.zzcV(r1, r3, r13)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r12 = -5
            if (r4 == r12) goto L_0x01e1
            r5 = -4
            if (r4 == r5) goto L_0x0120
            boolean r1 = r27.zzR()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r1 == 0) goto L_0x01e4
            long r3 = r15.zzZ     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r15.zzaa = r3     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            goto L_0x01e4
        L_0x0120:
            boolean r4 = r3.zzf()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r4 == 0) goto L_0x012e
            r15.zzab = r14     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            long r3 = r15.zzZ     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r15.zzaa = r3     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            goto L_0x01e4
        L_0x012e:
            long r4 = r15.zzZ     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            long r6 = r3.zze     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            long r4 = java.lang.Math.max(r4, r6)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r15.zzZ = r4     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            boolean r6 = r27.zzR()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r6 != 0) goto L_0x0146
            com.google.android.gms.internal.ads.zzhs r6 = r15.zzg     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            boolean r6 = r6.zzh()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r6 == 0) goto L_0x0148
        L_0x0146:
            r15.zzaa = r4     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
        L_0x0148:
            boolean r4 = r15.zzad     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            java.lang.String r5 = "audio/opus"
            if (r4 == 0) goto L_0x018c
            com.google.android.gms.internal.ads.zzz r4 = r15.zzm     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r4.getClass()
            r15.zzn = r4     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            java.lang.String r4 = r4.zzo     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            boolean r4 = java.util.Objects.equals(r4, r5)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r4 == 0) goto L_0x0184
            com.google.android.gms.internal.ads.zzz r4 = r15.zzn     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            java.util.List r4 = r4.zzr     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            boolean r4 = r4.isEmpty()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r4 != 0) goto L_0x0184
            com.google.android.gms.internal.ads.zzz r4 = r15.zzn     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            java.util.List r4 = r4.zzr     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            java.lang.Object r4 = r4.get(r13)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            byte[] r4 = (byte[]) r4     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            int r4 = com.google.android.gms.internal.ads.zzaeq.zza(r4)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            com.google.android.gms.internal.ads.zzz r6 = r15.zzn     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            com.google.android.gms.internal.ads.zzx r6 = r6.zzb()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r6.zzM(r4)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            com.google.android.gms.internal.ads.zzz r4 = r6.zzan()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r15.zzn = r4     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
        L_0x0184:
            com.google.android.gms.internal.ads.zzz r4 = r15.zzn     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r6 = 0
            r15.zzar(r4, r6)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r15.zzad = r13     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
        L_0x018c:
            r3.zzk()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            com.google.android.gms.internal.ads.zzz r4 = r15.zzn     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r4 == 0) goto L_0x01bd
            java.lang.String r4 = r4.zzo     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            boolean r4 = java.util.Objects.equals(r4, r5)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r4 == 0) goto L_0x01bd
            boolean r4 = r3.zze()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r4 == 0) goto L_0x01a8
            com.google.android.gms.internal.ads.zzz r4 = r15.zzn     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r3.zza = r4     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r15.zzan(r3)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
        L_0x01a8:
            long r4 = r27.zzcW()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            long r6 = r3.zze     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            boolean r4 = com.google.android.gms.internal.ads.zzaeq.zzf(r4, r6)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r4 == 0) goto L_0x01bd
            com.google.android.gms.internal.ads.zzrv r4 = r15.zzl     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            com.google.android.gms.internal.ads.zzz r5 = r15.zzn     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            java.util.List r5 = r5.zzr     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r4.zza(r3, r5)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
        L_0x01bd:
            boolean r4 = r2.zzq()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r4 != 0) goto L_0x01c4
            goto L_0x01d8
        L_0x01c4:
            long r4 = r27.zzcW()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            long r6 = r2.zzn()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            boolean r6 = r15.zzbg(r4, r6)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            long r7 = r3.zze     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            boolean r4 = r15.zzbg(r4, r7)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r6 != r4) goto L_0x01de
        L_0x01d8:
            boolean r4 = r2.zzp(r3)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r4 != 0) goto L_0x0107
        L_0x01de:
            r15.zzQ = r14     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            goto L_0x01e4
        L_0x01e1:
            r15.zzae(r1)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
        L_0x01e4:
            boolean r1 = r2.zzq()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r1 == 0) goto L_0x01ed
            r2.zzk()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
        L_0x01ed:
            boolean r1 = r2.zzq()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r1 != 0) goto L_0x00f1
            boolean r1 = r15.zzab     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r1 != 0) goto L_0x00f1
            boolean r1 = r15.zzR     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r1 == 0) goto L_0x01fd
            goto L_0x00f1
        L_0x01fd:
            android.os.Trace.endSection()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r3 = r13
            r1 = r14
            r4 = r15
            goto L_0x05ef
        L_0x0205:
            r0 = move-exception
            r13 = 0
            r14 = 1
            goto L_0x00c7
        L_0x020a:
            r0 = move-exception
            r26 = r14
            r14 = r13
            r13 = r26
            goto L_0x00c7
        L_0x0212:
            r0 = move-exception
            r13 = r14
            goto L_0x00cd
        L_0x0216:
            r12 = -5
            r26 = r14
            r14 = r13
            r13 = r26
            com.google.android.gms.internal.ads.zztf r1 = r15.zzt     // Catch:{ CryptoException -> 0x05d9, IllegalStateException -> 0x05fb }
            if (r1 == 0) goto L_0x05de
            com.google.android.gms.internal.ads.zzdj r1 = r27.zzcX()     // Catch:{ CryptoException -> 0x05d9, IllegalStateException -> 0x05d5 }
            long r9 = r1.zzb()     // Catch:{ CryptoException -> 0x05d9, IllegalStateException -> 0x05d5 }
            java.lang.String r1 = "drainAndFeed"
            android.os.Trace.beginSection(r1)     // Catch:{ CryptoException -> 0x05d9, IllegalStateException -> 0x05d5 }
        L_0x022d:
            com.google.android.gms.internal.ads.zztf r6 = r15.zzt     // Catch:{ CryptoException -> 0x05d9, IllegalStateException -> 0x05d5 }
            r6.getClass()
            boolean r1 = r27.zzbf()     // Catch:{ CryptoException -> 0x05d9, IllegalStateException -> 0x05d5 }
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r1 != 0) goto L_0x030b
            android.media.MediaCodec$BufferInfo r1 = r15.zzj     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            int r4 = r6.zzb(r1)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r4 >= 0) goto L_0x029f
            r1 = -2
            if (r4 != r1) goto L_0x0274
            r15.zzY = r14     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            com.google.android.gms.internal.ads.zztf r1 = r15.zzt     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r1.getClass()
            android.media.MediaFormat r1 = r1.zzc()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            int r2 = r15.zzB     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r2 == 0) goto L_0x026f
            java.lang.String r2 = "width"
            int r2 = r1.getInteger(r2)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r3 = 32
            if (r2 != r3) goto L_0x026f
            java.lang.String r2 = "height"
            int r2 = r1.getInteger(r2)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r2 != r3) goto L_0x026f
            r15.zzF = r14     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
        L_0x026b:
            r1 = r9
            r4 = r15
            goto L_0x03bf
        L_0x026f:
            r15.zzv = r1     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r15.zzw = r14     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            goto L_0x026b
        L_0x0274:
            boolean r1 = r15.zzG     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r1 == 0) goto L_0x0283
            boolean r1 = r15.zzab     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r1 != 0) goto L_0x0280
            int r1 = r15.zzU     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r1 != r11) goto L_0x0283
        L_0x0280:
            r27.zzai()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
        L_0x0283:
            long r4 = r15.zzH     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 == 0) goto L_0x029b
            r1 = 100
            long r4 = r4 + r1
            com.google.android.gms.internal.ads.zzdj r1 = r27.zzcX()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            long r1 = r1.zza()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 >= 0) goto L_0x029b
            r27.zzai()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
        L_0x029b:
            r1 = r9
            r4 = r15
            goto L_0x03d9
        L_0x029f:
            boolean r5 = r15.zzF     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r5 == 0) goto L_0x02a9
            r15.zzF = r13     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r6.zzo(r4, r13)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            goto L_0x026b
        L_0x02a9:
            int r5 = r1.size     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r5 != 0) goto L_0x02b7
            int r5 = r1.flags     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r5 = r5 & 4
            if (r5 == 0) goto L_0x02b7
            r27.zzai()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            goto L_0x029b
        L_0x02b7:
            r15.zzL = r4     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            java.nio.ByteBuffer r4 = r6.zzg(r4)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r15.zzM = r4     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r4 == 0) goto L_0x02d0
            int r5 = r1.offset     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r4.position(r5)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            java.nio.ByteBuffer r4 = r15.zzM     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            int r5 = r1.offset     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            int r7 = r1.size     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            int r5 = r5 + r7
            r4.limit(r5)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
        L_0x02d0:
            long r4 = r1.presentationTimeUs     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            com.google.android.gms.internal.ads.zztn r1 = r15.zzae     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            com.google.android.gms.internal.ads.zzet r1 = r1.zze     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            java.lang.Object r1 = r1.zzc(r4)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            com.google.android.gms.internal.ads.zzz r1 = (com.google.android.gms.internal.ads.zzz) r1     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r1 != 0) goto L_0x02f0
            boolean r4 = r15.zzag     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r4 == 0) goto L_0x02f0
            android.media.MediaFormat r4 = r15.zzv     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r4 == 0) goto L_0x02f0
            com.google.android.gms.internal.ads.zztn r1 = r15.zzae     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            com.google.android.gms.internal.ads.zzet r1 = r1.zze     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            java.lang.Object r1 = r1.zzb()     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            com.google.android.gms.internal.ads.zzz r1 = (com.google.android.gms.internal.ads.zzz) r1     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
        L_0x02f0:
            if (r1 == 0) goto L_0x02f5
            r15.zzn = r1     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            goto L_0x02fd
        L_0x02f5:
            boolean r1 = r15.zzw     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r1 == 0) goto L_0x030b
            com.google.android.gms.internal.ads.zzz r1 = r15.zzn     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            if (r1 == 0) goto L_0x030b
        L_0x02fd:
            com.google.android.gms.internal.ads.zzz r1 = r15.zzn     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r1.getClass()
            android.media.MediaFormat r4 = r15.zzv     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r15.zzar(r1, r4)     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r15.zzw = r13     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r15.zzag = r13     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
        L_0x030b:
            android.media.MediaCodec$BufferInfo r8 = r15.zzj     // Catch:{ CryptoException -> 0x05d9, IllegalStateException -> 0x05d5 }
            long r4 = r8.presentationTimeUs     // Catch:{ CryptoException -> 0x05d9, IllegalStateException -> 0x05d5 }
            long r16 = r27.zzcW()     // Catch:{ CryptoException -> 0x05d9, IllegalStateException -> 0x05d5 }
            int r1 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r1 >= 0) goto L_0x0319
            r1 = r14
            goto L_0x031a
        L_0x0319:
            r1 = r13
        L_0x031a:
            r15.zzN = r1     // Catch:{ CryptoException -> 0x05d9, IllegalStateException -> 0x05d5 }
            long r4 = r15.zzaa     // Catch:{ CryptoException -> 0x05d9, IllegalStateException -> 0x05d5 }
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 == 0) goto L_0x032a
            long r11 = r8.presentationTimeUs     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            int r1 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r1 > 0) goto L_0x032a
            r1 = r14
            goto L_0x032b
        L_0x032a:
            r1 = r13
        L_0x032b:
            r15.zzO = r1     // Catch:{ CryptoException -> 0x05d9, IllegalStateException -> 0x05d5 }
            boolean r1 = r15.zzai     // Catch:{ CryptoException -> 0x05d9, IllegalStateException -> 0x05d5 }
            if (r1 == 0) goto L_0x034a
            long r4 = r15.zzaj     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 == 0) goto L_0x0342
            long r11 = r8.presentationTimeUs     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            int r1 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r1 > 0) goto L_0x0342
            r15.zzai = r13     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r15.zzaj = r2     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            goto L_0x034a
        L_0x0342:
            long r1 = r8.presentationTimeUs     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r15.zzaj = r1     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r15.zzN = r14     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
            r15.zzO = r13     // Catch:{ CryptoException -> 0x00cc, IllegalStateException -> 0x00c6 }
        L_0x034a:
            java.nio.ByteBuffer r7 = r15.zzM     // Catch:{ CryptoException -> 0x05d9, IllegalStateException -> 0x05d5 }
            int r11 = r15.zzL     // Catch:{ CryptoException -> 0x05d9, IllegalStateException -> 0x05d5 }
            int r12 = r8.flags     // Catch:{ CryptoException -> 0x05d9, IllegalStateException -> 0x05d5 }
            long r4 = r8.presentationTimeUs     // Catch:{ CryptoException -> 0x05d9, IllegalStateException -> 0x05d5 }
            boolean r2 = r15.zzN     // Catch:{ CryptoException -> 0x05d9, IllegalStateException -> 0x05d5 }
            boolean r3 = r15.zzO     // Catch:{ CryptoException -> 0x05d9, IllegalStateException -> 0x05d5 }
            com.google.android.gms.internal.ads.zzz r1 = r15.zzn     // Catch:{ CryptoException -> 0x05d9, IllegalStateException -> 0x05d5 }
            r1.getClass()
            r17 = 1
            r18 = r1
            r1 = r27
            r19 = r2
            r20 = r3
            r2 = r28
            r21 = r4
            r4 = r30
            r23 = r8
            r8 = r11
            r10 = r9
            r9 = r12
            r11 = r10
            r10 = r17
            r24 = r11
            r11 = r21
            r13 = r19
            r14 = r20
            r15 = r18
            boolean r1 = r1.zzav(r2, r4, r6, r7, r8, r9, r10, r11, r13, r14, r15)     // Catch:{ CryptoException -> 0x05cf, IllegalStateException -> 0x05ca }
            if (r1 == 0) goto L_0x03d6
            r1 = r23
            long r2 = r1.presentationTimeUs     // Catch:{ CryptoException -> 0x03d2, IllegalStateException -> 0x03ce }
            r4 = r27
            r4.zzaK(r2)     // Catch:{ CryptoException -> 0x03ae, IllegalStateException -> 0x03aa }
            int r1 = r1.flags     // Catch:{ CryptoException -> 0x03ae, IllegalStateException -> 0x03aa }
            r1 = r1 & 4
            if (r1 == 0) goto L_0x0394
            r14 = 1
            goto L_0x0395
        L_0x0394:
            r14 = 0
        L_0x0395:
            if (r14 != 0) goto L_0x03b2
            boolean r1 = r4.zzX     // Catch:{ CryptoException -> 0x03ae, IllegalStateException -> 0x03aa }
            if (r1 == 0) goto L_0x03b2
            boolean r1 = r4.zzO     // Catch:{ CryptoException -> 0x03ae, IllegalStateException -> 0x03aa }
            if (r1 == 0) goto L_0x03b2
            com.google.android.gms.internal.ads.zzdj r1 = r27.zzcX()     // Catch:{ CryptoException -> 0x03ae, IllegalStateException -> 0x03aa }
            long r1 = r1.zza()     // Catch:{ CryptoException -> 0x03ae, IllegalStateException -> 0x03aa }
            r4.zzH = r1     // Catch:{ CryptoException -> 0x03ae, IllegalStateException -> 0x03aa }
            goto L_0x03b2
        L_0x03aa:
            r0 = move-exception
        L_0x03ab:
            r2 = r0
            goto L_0x0089
        L_0x03ae:
            r0 = move-exception
        L_0x03af:
            r1 = r0
            goto L_0x0090
        L_0x03b2:
            r27.zzba()     // Catch:{ CryptoException -> 0x03ae, IllegalStateException -> 0x03aa }
            if (r14 == 0) goto L_0x03bd
            r27.zzai()     // Catch:{ CryptoException -> 0x03ae, IllegalStateException -> 0x03aa }
        L_0x03ba:
            r1 = r24
            goto L_0x03d9
        L_0x03bd:
            r1 = r24
        L_0x03bf:
            boolean r3 = r4.zzbi(r1)     // Catch:{ CryptoException -> 0x03ae, IllegalStateException -> 0x03aa }
            if (r3 != 0) goto L_0x03c6
            goto L_0x03d9
        L_0x03c6:
            r9 = r1
            r15 = r4
            r11 = 2
            r12 = -5
            r13 = 0
            r14 = 1
            goto L_0x022d
        L_0x03ce:
            r0 = move-exception
            r4 = r27
            goto L_0x03ab
        L_0x03d2:
            r0 = move-exception
            r4 = r27
            goto L_0x03af
        L_0x03d6:
            r4 = r27
            goto L_0x03ba
        L_0x03d9:
            com.google.android.gms.internal.ads.zztf r5 = r4.zzt     // Catch:{ CryptoException -> 0x05c1, IllegalStateException -> 0x05be }
            if (r5 == 0) goto L_0x03e6
            int r3 = r4.zzU     // Catch:{ CryptoException -> 0x05c1, IllegalStateException -> 0x05be }
            r12 = 2
            if (r3 == r12) goto L_0x03e6
            boolean r3 = r4.zzab     // Catch:{ CryptoException -> 0x05c1, IllegalStateException -> 0x05be }
            if (r3 == 0) goto L_0x03e9
        L_0x03e6:
            r3 = 0
            goto L_0x05c5
        L_0x03e9:
            int r3 = r4.zzK     // Catch:{ CryptoException -> 0x05c1, IllegalStateException -> 0x05be }
            if (r3 >= 0) goto L_0x0400
            int r3 = r5.zza()     // Catch:{ CryptoException -> 0x03ae, IllegalStateException -> 0x03aa }
            r4.zzK = r3     // Catch:{ CryptoException -> 0x03ae, IllegalStateException -> 0x03aa }
            if (r3 < 0) goto L_0x03e6
            com.google.android.gms.internal.ads.zzhs r6 = r4.zzg     // Catch:{ CryptoException -> 0x03ae, IllegalStateException -> 0x03aa }
            java.nio.ByteBuffer r3 = r5.zzf(r3)     // Catch:{ CryptoException -> 0x03ae, IllegalStateException -> 0x03aa }
            r6.zzc = r3     // Catch:{ CryptoException -> 0x03ae, IllegalStateException -> 0x03aa }
            r6.zzb()     // Catch:{ CryptoException -> 0x03ae, IllegalStateException -> 0x03aa }
        L_0x0400:
            int r3 = r4.zzU     // Catch:{ CryptoException -> 0x05c1, IllegalStateException -> 0x05be }
            r13 = 1
            if (r3 != r13) goto L_0x0421
            boolean r1 = r4.zzG     // Catch:{ CryptoException -> 0x03ae, IllegalStateException -> 0x0419 }
            if (r1 != 0) goto L_0x041e
            r4.zzX = r13     // Catch:{ CryptoException -> 0x03ae, IllegalStateException -> 0x0419 }
            int r6 = r4.zzK     // Catch:{ CryptoException -> 0x03ae, IllegalStateException -> 0x0419 }
            r9 = 0
            r11 = 4
            r7 = 0
            r8 = 0
            r5.zzk(r6, r7, r8, r9, r11)     // Catch:{ CryptoException -> 0x03ae, IllegalStateException -> 0x0419 }
            r27.zzas()     // Catch:{ CryptoException -> 0x03ae, IllegalStateException -> 0x0419 }
            goto L_0x041e
        L_0x0419:
            r0 = move-exception
            r2 = r0
            r1 = r13
            goto L_0x008a
        L_0x041e:
            r4.zzU = r12     // Catch:{ CryptoException -> 0x03ae, IllegalStateException -> 0x0419 }
            goto L_0x03e6
        L_0x0421:
            boolean r3 = r4.zzE     // Catch:{ CryptoException -> 0x05c1, IllegalStateException -> 0x05be }
            if (r3 == 0) goto L_0x044f
            r3 = 0
            r4.zzE = r3     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            com.google.android.gms.internal.ads.zzhs r6 = r4.zzg     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            java.nio.ByteBuffer r6 = r6.zzc     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            r6.getClass()
            byte[] r7 = zzb     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            r6.put(r7)     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            int r6 = r4.zzK     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            r9 = 0
            r11 = 0
            r7 = 0
            r8 = 38
            r5.zzk(r6, r7, r8, r9, r11)     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            r27.zzas()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            r4.zzW = r13     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            goto L_0x05b6
        L_0x0446:
            r0 = move-exception
            r2 = r0
            r1 = r13
            goto L_0x0607
        L_0x044b:
            r0 = move-exception
        L_0x044c:
            r1 = r0
            goto L_0x0650
        L_0x044f:
            r3 = 0
            int r6 = r4.zzT     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            if (r6 != r13) goto L_0x047b
            r14 = r3
        L_0x0455:
            com.google.android.gms.internal.ads.zzz r6 = r4.zzu     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            r6.getClass()
            java.util.List r6 = r6.zzr     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            int r6 = r6.size()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            if (r14 >= r6) goto L_0x0479
            com.google.android.gms.internal.ads.zzz r6 = r4.zzu     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            java.util.List r6 = r6.zzr     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            java.lang.Object r6 = r6.get(r14)     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            byte[] r6 = (byte[]) r6     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            com.google.android.gms.internal.ads.zzhs r7 = r4.zzg     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            java.nio.ByteBuffer r7 = r7.zzc     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            r7.getClass()
            r7.put(r6)     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            int r14 = r14 + 1
            goto L_0x0455
        L_0x0479:
            r4.zzT = r12     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
        L_0x047b:
            com.google.android.gms.internal.ads.zzhs r6 = r4.zzg     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            java.nio.ByteBuffer r7 = r6.zzc     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            r7.getClass()
            int r7 = r7.position()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            com.google.android.gms.internal.ads.zzkv r8 = r27.zzl()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            int r6 = r4.zzcV(r8, r6, r3)     // Catch:{ zzhr -> 0x05ab }
            r9 = -3
            if (r6 != r9) goto L_0x049d
            boolean r1 = r27.zzR()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            if (r1 == 0) goto L_0x05c5
            long r1 = r4.zzZ     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            r4.zzaa = r1     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            goto L_0x05c5
        L_0x049d:
            r14 = -5
            if (r6 != r14) goto L_0x04b0
            int r5 = r4.zzT     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            if (r5 != r12) goto L_0x04ab
            com.google.android.gms.internal.ads.zzhs r5 = r4.zzg     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            r5.zzb()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            r4.zzT = r13     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
        L_0x04ab:
            r4.zzae(r8)     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            goto L_0x05b6
        L_0x04b0:
            com.google.android.gms.internal.ads.zzhs r6 = r4.zzg     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            boolean r8 = r6.zzf()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            if (r8 == 0) goto L_0x04e5
            long r1 = r4.zzZ     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            r4.zzaa = r1     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            int r1 = r4.zzT     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            if (r1 != r12) goto L_0x04c5
            r6.zzb()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            r4.zzT = r13     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
        L_0x04c5:
            r4.zzab = r13     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            boolean r1 = r4.zzW     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            if (r1 != 0) goto L_0x04d0
            r27.zzai()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            goto L_0x05c5
        L_0x04d0:
            boolean r1 = r4.zzG     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            if (r1 != 0) goto L_0x05c5
            r4.zzX = r13     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            int r6 = r4.zzK     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            r9 = 0
            r11 = 4
            r7 = 0
            r8 = 0
            r5.zzk(r6, r7, r8, r9, r11)     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            r27.zzas()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            goto L_0x05c5
        L_0x04e5:
            boolean r8 = r4.zzW     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            if (r8 != 0) goto L_0x04fa
            boolean r8 = r6.zzg()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            if (r8 != 0) goto L_0x04fa
            r6.zzb()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            int r5 = r4.zzT     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            if (r5 != r12) goto L_0x05b6
            r4.zzT = r13     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            goto L_0x05b6
        L_0x04fa:
            boolean r8 = r4.zzaU(r6)     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            if (r8 != 0) goto L_0x05b6
            boolean r8 = r6.zzl()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            if (r8 == 0) goto L_0x050b
            com.google.android.gms.internal.ads.zzhp r9 = r6.zzb     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            r9.zzb(r7)     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
        L_0x050b:
            long r9 = r6.zze     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            boolean r7 = r4.zzad     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            if (r7 == 0) goto L_0x0538
            java.util.ArrayDeque r7 = r4.zzk     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            boolean r11 = r7.isEmpty()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            if (r11 != 0) goto L_0x052a
            java.lang.Object r7 = r7.peekLast()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            com.google.android.gms.internal.ads.zztn r7 = (com.google.android.gms.internal.ads.zztn) r7     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            com.google.android.gms.internal.ads.zzet r7 = r7.zze     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            com.google.android.gms.internal.ads.zzz r11 = r4.zzm     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            r11.getClass()
            r7.zzd(r9, r11)     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            goto L_0x0536
        L_0x052a:
            com.google.android.gms.internal.ads.zztn r7 = r4.zzae     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            com.google.android.gms.internal.ads.zzet r7 = r7.zze     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            com.google.android.gms.internal.ads.zzz r11 = r4.zzm     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            r11.getClass()
            r7.zzd(r9, r11)     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
        L_0x0536:
            r4.zzad = r3     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
        L_0x0538:
            long r14 = r4.zzZ     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            long r14 = java.lang.Math.max(r14, r9)     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            r4.zzZ = r14     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            boolean r7 = r27.zzR()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            if (r7 != 0) goto L_0x054c
            boolean r7 = r6.zzh()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
            if (r7 == 0) goto L_0x054e
        L_0x054c:
            r4.zzaa = r14     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
        L_0x054e:
            r6.zzk()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            boolean r7 = r6.zze()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            if (r7 == 0) goto L_0x055a
            r4.zzan(r6)     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0446 }
        L_0x055a:
            r4.zzaL(r6)     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            int r11 = r4.zzay(r6)     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            int r7 = android.os.Build.VERSION.SDK_INT     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            r14 = 34
            if (r7 < r14) goto L_0x056b
            r7 = r11 & 32
            if (r7 != 0) goto L_0x0578
        L_0x056b:
            r27.zzo()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            long r14 = r4.zzak     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            long r12 = r6.zze     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            long r12 = java.lang.Math.max(r14, r12)     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            r4.zzak = r12     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
        L_0x0578:
            if (r8 == 0) goto L_0x058a
            int r7 = r4.zzK     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            com.google.android.gms.internal.ads.zzhp r8 = r6.zzb     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            r12 = 0
            r6 = r7
            r7 = r12
            r5.zzl(r6, r7, r8, r9, r11)     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            goto L_0x059b
        L_0x0585:
            r0 = move-exception
        L_0x0586:
            r2 = r0
            r1 = 1
            goto L_0x0607
        L_0x058a:
            int r7 = r4.zzK     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            java.nio.ByteBuffer r6 = r6.zzc     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            r6.getClass()
            int r8 = r6.limit()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            r12 = 0
            r6 = r7
            r7 = r12
            r5.zzk(r6, r7, r8, r9, r11)     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
        L_0x059b:
            r27.zzas()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            r5 = 1
            r4.zzW = r5     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            r4.zzT = r3     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            com.google.android.gms.internal.ads.zzid r6 = r4.zza     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            int r7 = r6.zzc     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            int r7 = r7 + r5
            r6.zzc = r7     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            goto L_0x05b6
        L_0x05ab:
            r0 = move-exception
            r5 = r0
            r4.zzao(r5)     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            r4.zzbh(r3)     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            r27.zzah()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
        L_0x05b6:
            boolean r5 = r4.zzbi(r1)     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            if (r5 == 0) goto L_0x05c5
            goto L_0x03d9
        L_0x05be:
            r0 = move-exception
            r3 = 0
            goto L_0x0586
        L_0x05c1:
            r0 = move-exception
            r3 = 0
            goto L_0x044c
        L_0x05c5:
            android.os.Trace.endSection()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x0585 }
            r1 = 1
            goto L_0x05ef
        L_0x05ca:
            r0 = move-exception
            r3 = 0
            r4 = r27
            goto L_0x0586
        L_0x05cf:
            r0 = move-exception
            r3 = 0
            r4 = r27
            goto L_0x044c
        L_0x05d5:
            r0 = move-exception
            r3 = r13
            r4 = r15
            goto L_0x0586
        L_0x05d9:
            r0 = move-exception
            r3 = r13
        L_0x05db:
            r4 = r15
            goto L_0x044c
        L_0x05de:
            r3 = r13
            r4 = r15
            com.google.android.gms.internal.ads.zzid r1 = r4.zza     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x05f8 }
            int r2 = r1.zzd     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x05f8 }
            int r5 = r27.zzd(r28)     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x05f8 }
            int r2 = r2 + r5
            r1.zzd = r2     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x05f8 }
            r1 = 1
            r4.zzbh(r1)     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x05f5 }
        L_0x05ef:
            com.google.android.gms.internal.ads.zzid r2 = r4.zza     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x05f5 }
            r2.zza()     // Catch:{ CryptoException -> 0x044b, IllegalStateException -> 0x05f5 }
            return
        L_0x05f5:
            r0 = move-exception
        L_0x05f6:
            r2 = r0
            goto L_0x0607
        L_0x05f8:
            r0 = move-exception
            r1 = 1
            goto L_0x05f6
        L_0x05fb:
            r0 = move-exception
            r3 = r13
            r1 = r14
        L_0x05fe:
            r4 = r15
            goto L_0x05f6
        L_0x0600:
            r0 = move-exception
            r1 = r13
            r3 = r14
            goto L_0x05fe
        L_0x0604:
            r0 = move-exception
            r3 = r14
            goto L_0x05db
        L_0x0607:
            boolean r5 = r2 instanceof android.media.MediaCodec.CodecException
            if (r5 == 0) goto L_0x060c
            goto L_0x0621
        L_0x060c:
            java.lang.StackTraceElement[] r6 = r2.getStackTrace()
            int r7 = r6.length
            if (r7 <= 0) goto L_0x064f
            r6 = r6[r3]
            java.lang.String r6 = r6.getClassName()
            java.lang.String r7 = "android.media.MediaCodec"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L_0x064f
        L_0x0621:
            r4.zzao(r2)
            if (r5 == 0) goto L_0x0631
            r5 = r2
            android.media.MediaCodec$CodecException r5 = (android.media.MediaCodec.CodecException) r5
            boolean r5 = r5.isRecoverable()
            if (r5 == 0) goto L_0x0631
            r14 = r1
            goto L_0x0632
        L_0x0631:
            r14 = r3
        L_0x0632:
            if (r14 == 0) goto L_0x0637
            r27.zzaM()
        L_0x0637:
            com.google.android.gms.internal.ads.zzti r1 = r4.zzA
            com.google.android.gms.internal.ads.zzth r1 = r4.zzaG(r2, r1)
            int r2 = r1.zza
            r3 = 1101(0x44d, float:1.543E-42)
            if (r2 != r3) goto L_0x0646
            r2 = 4006(0xfa6, float:5.614E-42)
            goto L_0x0648
        L_0x0646:
            r2 = 4003(0xfa3, float:5.61E-42)
        L_0x0648:
            com.google.android.gms.internal.ads.zzz r3 = r4.zzm
            com.google.android.gms.internal.ads.zzin r1 = r4.zzk(r1, r3, r14, r2)
            throw r1
        L_0x064f:
            throw r2
        L_0x0650:
            com.google.android.gms.internal.ads.zzz r2 = r4.zzm
            int r5 = r1.getErrorCode()
            int r5 = com.google.android.gms.internal.ads.zzex.zzl(r5)
            com.google.android.gms.internal.ads.zzin r1 = r4.zzk(r1, r2, r3, r5)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zztp.zzW(long, long):void");
    }

    public boolean zzX() {
        return this.zzac;
    }

    public boolean zzY() {
        if (this.zzm == null) {
            return false;
        }
        if (zzT() || zzbf()) {
            return true;
        }
        return this.zzJ != C.TIME_UNSET && zzcX().zzb() < this.zzJ;
    }

    public final int zzZ(zzz zzz2) throws zzin {
        try {
            return zzab(this.zzd, zzz2);
        } catch (zztw e) {
            throw zzk(e, zzz2, false, 4002);
        }
    }

    public final long zzaA() {
        return this.zzae.zzd;
    }

    public final long zzaB() {
        return this.zzae.zzc;
    }

    @Nullable
    public final MediaFormat zzaC() {
        return this.zzv;
    }

    @Nullable
    public final zzlz zzaE() {
        return this.zzo;
    }

    @Nullable
    public final zztf zzaF() {
        return this.zzt;
    }

    public zzth zzaG(Throwable th, @Nullable zzti zzti) {
        return new zzth(th, zzti);
    }

    @Nullable
    public final zzti zzaH() {
        return this.zzA;
    }

    public final void zzaI() {
        this.zzah = true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: java.util.ArrayDeque} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: java.util.ArrayDeque} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v6, resolved type: com.google.android.gms.internal.ads.zzti} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v8, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v10, resolved type: com.google.android.gms.internal.ads.zzti} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v12, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v14, resolved type: com.google.android.gms.internal.ads.zzti} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v15, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v17, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v21, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v22, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v23, resolved type: android.media.MediaFormat} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v46, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v30, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v48, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v49, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v24, resolved type: com.google.android.gms.internal.ads.zzti} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v27, resolved type: com.google.android.gms.internal.ads.zzti} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v36, resolved type: com.google.android.gms.internal.ads.zzti} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v37, resolved type: com.google.android.gms.internal.ads.zzti} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v53, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v38, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v54, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v40, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v29, resolved type: com.google.android.gms.internal.ads.zzti} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v41, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v43, resolved type: com.google.android.gms.internal.ads.zzti} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v44, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v45, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v47, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v48, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v49, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v50, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v51, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v52, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v53, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v54, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v55, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v56, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v57, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v58, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v59, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v60, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v61, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v62, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v63, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v64, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v65, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v66, resolved type: com.google.android.gms.internal.ads.zzti} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v47, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v30, resolved type: com.google.android.gms.internal.ads.zzti} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v31, resolved type: com.google.android.gms.internal.ads.zzti} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v59, resolved type: com.google.android.gms.internal.ads.zzz} */
    /* JADX WARNING: type inference failed for: r7v0 */
    /* JADX WARNING: type inference failed for: r7v1, types: [com.google.android.gms.internal.ads.zzto, android.media.MediaCrypto] */
    /* JADX WARNING: type inference failed for: r4v1, types: [java.util.ArrayDeque] */
    /* JADX WARNING: type inference failed for: r14v3, types: [java.util.ArrayDeque] */
    /* JADX WARNING: type inference failed for: r14v4 */
    /* JADX WARNING: type inference failed for: r7v2 */
    /* JADX WARNING: type inference failed for: r14v6 */
    /* JADX WARNING: type inference failed for: r10v8 */
    /* JADX WARNING: type inference failed for: r10v9 */
    /* JADX WARNING: type inference failed for: r15v9, types: [boolean] */
    /* JADX WARNING: type inference failed for: r10v14 */
    /* JADX WARNING: type inference failed for: r14v10 */
    /* JADX WARNING: type inference failed for: r10v18 */
    /* JADX WARNING: type inference failed for: r14v16 */
    /* JADX WARNING: type inference failed for: r14v17 */
    /* JADX WARNING: type inference failed for: r15v22, types: [boolean] */
    /* JADX WARNING: type inference failed for: r14v35 */
    /* JADX WARNING: type inference failed for: r14v39 */
    /* JADX WARNING: type inference failed for: r10v48 */
    /* JADX WARNING: type inference failed for: r10v49 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:380:0x0521 A[SYNTHETIC, Splitter:B:380:0x0521] */
    /* JADX WARNING: Removed duplicated region for block: B:402:0x058a A[Catch:{ zztl -> 0x058d }] */
    /* JADX WARNING: Removed duplicated region for block: B:405:0x058f A[Catch:{ zztl -> 0x058d }] */
    /* JADX WARNING: Removed duplicated region for block: B:408:0x059b A[Catch:{ zztl -> 0x058d }] */
    /* JADX WARNING: Removed duplicated region for block: B:419:0x059c A[SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzaJ() throws com.google.android.gms.internal.ads.zzin {
        /*
            r27 = this;
            r8 = r27
            r10 = 32
            r12 = 1
            java.lang.String r13 = "MediaCodecRenderer"
            com.google.android.gms.internal.ads.zztf r0 = r8.zzt
            if (r0 != 0) goto L_0x05bd
            boolean r0 = r8.zzP
            if (r0 != 0) goto L_0x05bd
            com.google.android.gms.internal.ads.zzz r14 = r8.zzm
            if (r14 != 0) goto L_0x0015
            goto L_0x05bd
        L_0x0015:
            boolean r0 = r8.zzaS(r14)
            if (r0 == 0) goto L_0x0046
            r27.zzaf()
            java.lang.String r0 = r14.zzo
            java.lang.String r1 = "audio/mp4a-latm"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x003e
            java.lang.String r1 = "audio/mpeg"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x003e
            java.lang.String r1 = "audio/opus"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L_0x003e
            com.google.android.gms.internal.ads.zzsw r0 = r8.zzi
            r0.zzo(r12)
            goto L_0x0043
        L_0x003e:
            com.google.android.gms.internal.ads.zzsw r0 = r8.zzi
            r0.zzo(r10)
        L_0x0043:
            r8.zzP = r12
            return
        L_0x0046:
            com.google.android.gms.internal.ads.zzsi r0 = r8.zzam
            r8.zzal = r0
            if (r0 == 0) goto L_0x0056
            com.google.android.gms.internal.ads.zzdd.zzf(r12)
            com.google.android.gms.internal.ads.zzsi r0 = r8.zzal
            boolean r1 = com.google.android.gms.internal.ads.zzsj.zza
            r0.zza()
        L_0x0056:
            r15 = 0
            com.google.android.gms.internal.ads.zzz r6 = r8.zzm     // Catch:{ zztl -> 0x0083 }
            r6.getClass()
            java.util.ArrayDeque r0 = r8.zzy     // Catch:{ zztl -> 0x0083 }
            r7 = 0
            if (r0 != 0) goto L_0x0096
            com.google.android.gms.internal.ads.zztr r0 = r8.zzd     // Catch:{ zztw -> 0x0088 }
            java.util.List r0 = r8.zzak(r0, r6, r15)     // Catch:{ zztw -> 0x0088 }
            r0.isEmpty()     // Catch:{ zztw -> 0x0088 }
            java.util.ArrayDeque r1 = new java.util.ArrayDeque     // Catch:{ zztw -> 0x0088 }
            r1.<init>()     // Catch:{ zztw -> 0x0088 }
            r8.zzy = r1     // Catch:{ zztw -> 0x0088 }
            boolean r1 = r0.isEmpty()     // Catch:{ zztw -> 0x0088 }
            if (r1 != 0) goto L_0x008a
            java.util.ArrayDeque r1 = r8.zzy     // Catch:{ zztw -> 0x0088 }
            java.lang.Object r0 = r0.get(r15)     // Catch:{ zztw -> 0x0088 }
            com.google.android.gms.internal.ads.zzti r0 = (com.google.android.gms.internal.ads.zzti) r0     // Catch:{ zztw -> 0x0088 }
            r1.add(r0)     // Catch:{ zztw -> 0x0088 }
            goto L_0x008a
        L_0x0083:
            r0 = move-exception
            r22 = r14
            goto L_0x05b3
        L_0x0088:
            r0 = move-exception
            goto L_0x008d
        L_0x008a:
            r8.zzz = r7     // Catch:{ zztw -> 0x0088 }
            goto L_0x0096
        L_0x008d:
            com.google.android.gms.internal.ads.zztl r1 = new com.google.android.gms.internal.ads.zztl     // Catch:{ zztl -> 0x0083 }
            r2 = -49998(0xffffffffffff3cb2, float:NaN)
            r1.<init>((com.google.android.gms.internal.ads.zzz) r6, (java.lang.Throwable) r0, (boolean) r15, (int) r2)     // Catch:{ zztl -> 0x0083 }
            throw r1     // Catch:{ zztl -> 0x0083 }
        L_0x0096:
            java.util.ArrayDeque r0 = r8.zzy     // Catch:{ zztl -> 0x0083 }
            boolean r0 = r0.isEmpty()     // Catch:{ zztl -> 0x0083 }
            if (r0 != 0) goto L_0x05a5
            java.util.ArrayDeque r4 = r8.zzy     // Catch:{ zztl -> 0x0083 }
            r4.getClass()
        L_0x00a3:
            com.google.android.gms.internal.ads.zztf r0 = r8.zzt     // Catch:{ zztl -> 0x0083 }
            if (r0 != 0) goto L_0x059f
            java.lang.Object r0 = r4.peekFirst()     // Catch:{ zztl -> 0x0083 }
            r5 = r0
            com.google.android.gms.internal.ads.zzti r5 = (com.google.android.gms.internal.ads.zzti) r5     // Catch:{ zztl -> 0x0083 }
            r5.getClass()
            r8.zzaT(r6)     // Catch:{ zztl -> 0x0083 }
            boolean r0 = r8.zzaW(r5)     // Catch:{ zztl -> 0x0083 }
            if (r0 == 0) goto L_0x05bd
            r8.zzA = r5     // Catch:{ Exception -> 0x0107 }
            com.google.android.gms.internal.ads.zzz r0 = r8.zzm     // Catch:{ Exception -> 0x0107 }
            r0.getClass()
            java.lang.String r2 = r5.zza     // Catch:{ Exception -> 0x0107 }
            float r1 = r8.zzs     // Catch:{ Exception -> 0x0107 }
            com.google.android.gms.internal.ads.zzz[] r3 = r27.zzU()     // Catch:{ Exception -> 0x0107 }
            float r1 = r8.zzaa(r1, r0, r3)     // Catch:{ Exception -> 0x0107 }
            float r3 = r8.zze     // Catch:{ Exception -> 0x0107 }
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r16 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r3 > 0) goto L_0x00d7
            r1 = r16
        L_0x00d7:
            com.google.android.gms.internal.ads.zzdj r3 = r27.zzcX()     // Catch:{ Exception -> 0x0107 }
            long r17 = r3.zzb()     // Catch:{ Exception -> 0x0107 }
            com.google.android.gms.internal.ads.zztc r3 = r8.zzaj(r5, r0, r7, r1)     // Catch:{ Exception -> 0x0107 }
            int r15 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x0107 }
            r10 = 31
            if (r15 < r10) goto L_0x0111
            com.google.android.gms.internal.ads.zzph r10 = r27.zzp()     // Catch:{ Exception -> 0x0107 }
            android.media.metrics.LogSessionId r10 = r10.zza()     // Catch:{ Exception -> 0x0107 }
            android.media.metrics.LogSessionId r15 = android.media.metrics.LogSessionId.LOG_SESSION_ID_NONE     // Catch:{ Exception -> 0x0107 }
            boolean r15 = r10.equals(r15)     // Catch:{ Exception -> 0x0107 }
            if (r15 != 0) goto L_0x0111
            android.media.MediaFormat r15 = r3.zzb     // Catch:{ Exception -> 0x0107 }
            java.lang.String r9 = "log-session-id"
            java.lang.String r10 = r10.getStringId()     // Catch:{ Exception -> 0x0107 }
            r15.setString(r9, r10)     // Catch:{ Exception -> 0x0107 }
            goto L_0x0111
        L_0x0107:
            r0 = move-exception
            r15 = r5
            r9 = r6
            r10 = r7
            r22 = r14
            r11 = 2
        L_0x010e:
            r14 = r4
            goto L_0x056f
        L_0x0111:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x0563 }
            r9.<init>()     // Catch:{ all -> 0x0563 }
            java.lang.String r10 = "createCodec:"
            r9.append(r10)     // Catch:{ all -> 0x0563 }
            r9.append(r2)     // Catch:{ all -> 0x0563 }
            java.lang.String r9 = r9.toString()     // Catch:{ all -> 0x0563 }
            android.os.Trace.beginSection(r9)     // Catch:{ all -> 0x0563 }
            com.google.android.gms.internal.ads.zztd r9 = r8.zzc     // Catch:{ all -> 0x0563 }
            com.google.android.gms.internal.ads.zztf r9 = r9.zzd(r3)     // Catch:{ all -> 0x0563 }
            r8.zzt = r9     // Catch:{ all -> 0x0563 }
            com.google.android.gms.internal.ads.zztm r10 = new com.google.android.gms.internal.ads.zztm     // Catch:{ all -> 0x0563 }
            r10.<init>(r8, r7)     // Catch:{ all -> 0x0563 }
            boolean r9 = r9.zzs(r10)     // Catch:{ all -> 0x0563 }
            r8.zzI = r9     // Catch:{ all -> 0x0563 }
            android.os.Trace.endSection()     // Catch:{ Exception -> 0x0107 }
            com.google.android.gms.internal.ads.zzdj r9 = r27.zzcX()     // Catch:{ Exception -> 0x0107 }
            long r9 = r9.zzb()     // Catch:{ Exception -> 0x0107 }
            boolean r15 = r5.zzf(r0)     // Catch:{ Exception -> 0x0107 }
            if (r15 != 0) goto L_0x0499
            java.lang.String r15 = ","
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x048c }
            r7.<init>()     // Catch:{ Exception -> 0x048c }
            java.lang.String r11 = "id="
            r7.append(r11)     // Catch:{ Exception -> 0x048c }
            java.lang.String r11 = r0.zza     // Catch:{ Exception -> 0x048c }
            r7.append(r11)     // Catch:{ Exception -> 0x048c }
            java.lang.String r11 = ", mimeType="
            r7.append(r11)     // Catch:{ Exception -> 0x048c }
            java.lang.String r11 = r0.zzo     // Catch:{ Exception -> 0x048c }
            r7.append(r11)     // Catch:{ Exception -> 0x048c }
            java.lang.String r11 = r0.zzn     // Catch:{ Exception -> 0x048c }
            if (r11 == 0) goto L_0x017a
            java.lang.String r12 = ", container="
            r7.append(r12)     // Catch:{ Exception -> 0x0171 }
            r7.append(r11)     // Catch:{ Exception -> 0x0171 }
            goto L_0x017a
        L_0x0171:
            r0 = move-exception
            r15 = r5
            r9 = r6
            r22 = r14
            r10 = 0
            r11 = 2
            r12 = 1
            goto L_0x010e
        L_0x017a:
            int r11 = r0.zzj     // Catch:{ Exception -> 0x048c }
            r12 = -1
            if (r11 == r12) goto L_0x0187
            java.lang.String r12 = ", bitrate="
            r7.append(r12)     // Catch:{ Exception -> 0x0171 }
            r7.append(r11)     // Catch:{ Exception -> 0x0171 }
        L_0x0187:
            java.lang.String r11 = r0.zzk     // Catch:{ Exception -> 0x048c }
            if (r11 == 0) goto L_0x0193
            java.lang.String r12 = ", codecs="
            r7.append(r12)     // Catch:{ Exception -> 0x0171 }
            r7.append(r11)     // Catch:{ Exception -> 0x0171 }
        L_0x0193:
            com.google.android.gms.internal.ads.zzs r11 = r0.zzs     // Catch:{ Exception -> 0x048c }
            if (r11 == 0) goto L_0x0247
            java.util.LinkedHashSet r12 = new java.util.LinkedHashSet     // Catch:{ Exception -> 0x0241 }
            r12.<init>()     // Catch:{ Exception -> 0x0241 }
            r19 = r4
            r20 = r6
            r4 = 0
        L_0x01a1:
            int r6 = r11.zzb     // Catch:{ Exception -> 0x022d }
            if (r4 >= r6) goto L_0x0231
            com.google.android.gms.internal.ads.zzr r6 = r11.zza(r4)     // Catch:{ Exception -> 0x022d }
            java.util.UUID r6 = r6.zza     // Catch:{ Exception -> 0x022d }
            r21 = r11
            java.util.UUID r11 = com.google.android.gms.internal.ads.zzh.zzb     // Catch:{ Exception -> 0x022d }
            boolean r11 = r6.equals(r11)     // Catch:{ Exception -> 0x022d }
            if (r11 == 0) goto L_0x01cb
            java.lang.String r6 = "cenc"
            r12.add(r6)     // Catch:{ Exception -> 0x01be }
        L_0x01ba:
            r22 = r14
        L_0x01bc:
            r6 = 1
            goto L_0x0223
        L_0x01be:
            r0 = move-exception
            r15 = r5
            r22 = r14
        L_0x01c2:
            r14 = r19
            r9 = r20
            r10 = 0
            r11 = 2
        L_0x01c8:
            r12 = 1
            goto L_0x056f
        L_0x01cb:
            java.util.UUID r11 = com.google.android.gms.internal.ads.zzh.zzc     // Catch:{ Exception -> 0x022d }
            boolean r11 = r6.equals(r11)     // Catch:{ Exception -> 0x022d }
            if (r11 == 0) goto L_0x01d9
            java.lang.String r6 = "clearkey"
            r12.add(r6)     // Catch:{ Exception -> 0x01be }
            goto L_0x01ba
        L_0x01d9:
            java.util.UUID r11 = com.google.android.gms.internal.ads.zzh.zze     // Catch:{ Exception -> 0x022d }
            boolean r11 = r6.equals(r11)     // Catch:{ Exception -> 0x022d }
            if (r11 == 0) goto L_0x01e7
            java.lang.String r6 = "playready"
            r12.add(r6)     // Catch:{ Exception -> 0x01be }
            goto L_0x01ba
        L_0x01e7:
            java.util.UUID r11 = com.google.android.gms.internal.ads.zzh.zzd     // Catch:{ Exception -> 0x022d }
            boolean r11 = r6.equals(r11)     // Catch:{ Exception -> 0x022d }
            if (r11 == 0) goto L_0x01f5
            java.lang.String r6 = "widevine"
            r12.add(r6)     // Catch:{ Exception -> 0x01be }
            goto L_0x01ba
        L_0x01f5:
            java.util.UUID r11 = com.google.android.gms.internal.ads.zzh.zza     // Catch:{ Exception -> 0x022d }
            boolean r11 = r6.equals(r11)     // Catch:{ Exception -> 0x022d }
            if (r11 == 0) goto L_0x0203
            java.lang.String r6 = "universal"
            r12.add(r6)     // Catch:{ Exception -> 0x01be }
            goto L_0x01ba
        L_0x0203:
            java.lang.String r6 = r6.toString()     // Catch:{ Exception -> 0x022d }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x022d }
            r11.<init>()     // Catch:{ Exception -> 0x022d }
            r22 = r14
            java.lang.String r14 = "unknown ("
            r11.append(r14)     // Catch:{ Exception -> 0x022a }
            r11.append(r6)     // Catch:{ Exception -> 0x022a }
            java.lang.String r6 = ")"
            r11.append(r6)     // Catch:{ Exception -> 0x022a }
            java.lang.String r6 = r11.toString()     // Catch:{ Exception -> 0x022a }
            r12.add(r6)     // Catch:{ Exception -> 0x022a }
            goto L_0x01bc
        L_0x0223:
            int r4 = r4 + r6
            r11 = r21
            r14 = r22
            goto L_0x01a1
        L_0x022a:
            r0 = move-exception
        L_0x022b:
            r15 = r5
            goto L_0x01c2
        L_0x022d:
            r0 = move-exception
        L_0x022e:
            r22 = r14
            goto L_0x022b
        L_0x0231:
            r22 = r14
            java.lang.String r4 = ", drm=["
            r7.append(r4)     // Catch:{ Exception -> 0x022a }
            com.google.android.gms.internal.ads.zzfvh.zzb(r7, r12, r15)     // Catch:{ Exception -> 0x022a }
            r4 = 93
            r7.append(r4)     // Catch:{ Exception -> 0x022a }
            goto L_0x024d
        L_0x0241:
            r0 = move-exception
            r19 = r4
            r20 = r6
            goto L_0x022e
        L_0x0247:
            r19 = r4
            r20 = r6
            r22 = r14
        L_0x024d:
            int r4 = r0.zzv     // Catch:{ Exception -> 0x0489 }
            java.lang.String r6 = "x"
            r11 = -1
            if (r4 == r11) goto L_0x0266
            int r12 = r0.zzw     // Catch:{ Exception -> 0x022a }
            if (r12 == r11) goto L_0x0266
            java.lang.String r11 = ", res="
            r7.append(r11)     // Catch:{ Exception -> 0x022a }
            r7.append(r4)     // Catch:{ Exception -> 0x022a }
            r7.append(r6)     // Catch:{ Exception -> 0x022a }
            r7.append(r12)     // Catch:{ Exception -> 0x022a }
        L_0x0266:
            int r4 = r0.zzx     // Catch:{ Exception -> 0x0489 }
            r11 = -1
            if (r4 == r11) goto L_0x027d
            int r12 = r0.zzy     // Catch:{ Exception -> 0x022a }
            if (r12 == r11) goto L_0x027d
            java.lang.String r11 = ", decRes="
            r7.append(r11)     // Catch:{ Exception -> 0x022a }
            r7.append(r4)     // Catch:{ Exception -> 0x022a }
            r7.append(r6)     // Catch:{ Exception -> 0x022a }
            r7.append(r12)     // Catch:{ Exception -> 0x022a }
        L_0x027d:
            float r4 = r0.zzB     // Catch:{ Exception -> 0x0489 }
            double r11 = (double) r4     // Catch:{ Exception -> 0x0489 }
            int r6 = com.google.android.gms.internal.ads.zzgbj.zza     // Catch:{ Exception -> 0x0489 }
            r23 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            r25 = r9
            double r9 = r11 + r23
            r14 = r5
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r9 = java.lang.Math.copySign(r9, r5)     // Catch:{ Exception -> 0x0486 }
            r23 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
            int r9 = (r9 > r23 ? 1 : (r9 == r23 ? 0 : -1))
            if (r9 <= 0) goto L_0x02c7
            int r9 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r9 == 0) goto L_0x02c7
            boolean r9 = java.lang.Double.isNaN(r11)     // Catch:{ Exception -> 0x02a9 }
            if (r9 == 0) goto L_0x02ad
            boolean r5 = java.lang.Double.isNaN(r5)     // Catch:{ Exception -> 0x02a9 }
            if (r5 != 0) goto L_0x02c7
            goto L_0x02ad
        L_0x02a9:
            r0 = move-exception
        L_0x02aa:
            r15 = r14
            goto L_0x01c2
        L_0x02ad:
            java.lang.String r5 = ", par="
            r7.append(r5)     // Catch:{ Exception -> 0x02a9 }
            java.lang.String r5 = "%.3f"
            java.lang.Float r4 = java.lang.Float.valueOf(r4)     // Catch:{ Exception -> 0x02a9 }
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch:{ Exception -> 0x02a9 }
            java.lang.String r6 = com.google.android.gms.internal.ads.zzex.zza     // Catch:{ Exception -> 0x02a9 }
            java.util.Locale r6 = java.util.Locale.US     // Catch:{ Exception -> 0x02a9 }
            java.lang.String r4 = java.lang.String.format(r6, r5, r4)     // Catch:{ Exception -> 0x02a9 }
            r7.append(r4)     // Catch:{ Exception -> 0x02a9 }
        L_0x02c7:
            com.google.android.gms.internal.ads.zzk r4 = r0.zzE     // Catch:{ Exception -> 0x0486 }
            if (r4 == 0) goto L_0x02e3
            boolean r5 = r4.zze()     // Catch:{ Exception -> 0x02a9 }
            if (r5 != 0) goto L_0x02d7
            boolean r5 = r4.zzf()     // Catch:{ Exception -> 0x02a9 }
            if (r5 == 0) goto L_0x02e3
        L_0x02d7:
            java.lang.String r5 = ", color="
            r7.append(r5)     // Catch:{ Exception -> 0x02a9 }
            java.lang.String r4 = r4.zzd()     // Catch:{ Exception -> 0x02a9 }
            r7.append(r4)     // Catch:{ Exception -> 0x02a9 }
        L_0x02e3:
            float r4 = r0.zzz     // Catch:{ Exception -> 0x0486 }
            int r5 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r5 == 0) goto L_0x02f1
            java.lang.String r5 = ", fps="
            r7.append(r5)     // Catch:{ Exception -> 0x02a9 }
            r7.append(r4)     // Catch:{ Exception -> 0x02a9 }
        L_0x02f1:
            int r4 = r0.zzF     // Catch:{ Exception -> 0x0486 }
            r5 = -1
            if (r4 == r5) goto L_0x02fe
            java.lang.String r5 = ", maxSubLayers="
            r7.append(r5)     // Catch:{ Exception -> 0x02a9 }
            r7.append(r4)     // Catch:{ Exception -> 0x02a9 }
        L_0x02fe:
            int r4 = r0.zzG     // Catch:{ Exception -> 0x0486 }
            r5 = -1
            if (r4 == r5) goto L_0x030b
            java.lang.String r5 = ", channels="
            r7.append(r5)     // Catch:{ Exception -> 0x02a9 }
            r7.append(r4)     // Catch:{ Exception -> 0x02a9 }
        L_0x030b:
            int r4 = r0.zzH     // Catch:{ Exception -> 0x0486 }
            r5 = -1
            if (r4 == r5) goto L_0x0318
            java.lang.String r5 = ", sample_rate="
            r7.append(r5)     // Catch:{ Exception -> 0x02a9 }
            r7.append(r4)     // Catch:{ Exception -> 0x02a9 }
        L_0x0318:
            java.lang.String r4 = r0.zzd     // Catch:{ Exception -> 0x0486 }
            if (r4 == 0) goto L_0x0324
            java.lang.String r5 = ", language="
            r7.append(r5)     // Catch:{ Exception -> 0x02a9 }
            r7.append(r4)     // Catch:{ Exception -> 0x02a9 }
        L_0x0324:
            java.util.List r4 = r0.zzc     // Catch:{ Exception -> 0x0486 }
            boolean r5 = r4.isEmpty()     // Catch:{ Exception -> 0x0486 }
            java.lang.String r6 = "]"
            if (r5 != 0) goto L_0x0342
            java.lang.String r5 = ", labels=["
            r7.append(r5)     // Catch:{ Exception -> 0x02a9 }
            com.google.android.gms.internal.ads.zzw r5 = new com.google.android.gms.internal.ads.zzw     // Catch:{ Exception -> 0x02a9 }
            r5.<init>()     // Catch:{ Exception -> 0x02a9 }
            java.util.List r4 = com.google.android.gms.internal.ads.zzfzg.zzc(r4, r5)     // Catch:{ Exception -> 0x02a9 }
            com.google.android.gms.internal.ads.zzfvh.zzb(r7, r4, r15)     // Catch:{ Exception -> 0x02a9 }
            r7.append(r6)     // Catch:{ Exception -> 0x02a9 }
        L_0x0342:
            int r4 = r0.zze     // Catch:{ Exception -> 0x0486 }
            if (r4 == 0) goto L_0x036b
            java.lang.String r5 = ", selectionFlags=["
            r7.append(r5)     // Catch:{ Exception -> 0x02a9 }
            java.lang.String r5 = com.google.android.gms.internal.ads.zzex.zza     // Catch:{ Exception -> 0x02a9 }
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ Exception -> 0x02a9 }
            r5.<init>()     // Catch:{ Exception -> 0x02a9 }
            r9 = 1
            r10 = r4 & 1
            if (r10 == 0) goto L_0x035c
            java.lang.String r9 = "default"
            r5.add(r9)     // Catch:{ Exception -> 0x02a9 }
        L_0x035c:
            r9 = 2
            r4 = r4 & r9
            if (r4 == 0) goto L_0x0365
            java.lang.String r4 = "forced"
            r5.add(r4)     // Catch:{ Exception -> 0x02a9 }
        L_0x0365:
            com.google.android.gms.internal.ads.zzfvh.zzb(r7, r5, r15)     // Catch:{ Exception -> 0x02a9 }
            r7.append(r6)     // Catch:{ Exception -> 0x02a9 }
        L_0x036b:
            int r4 = r0.zzf     // Catch:{ Exception -> 0x0486 }
            r5 = 32768(0x8000, float:4.5918E-41)
            if (r4 == 0) goto L_0x041f
            java.lang.String r9 = ", roleFlags=["
            r7.append(r9)     // Catch:{ Exception -> 0x041a }
            java.lang.String r9 = com.google.android.gms.internal.ads.zzex.zza     // Catch:{ Exception -> 0x041a }
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch:{ Exception -> 0x041a }
            r9.<init>()     // Catch:{ Exception -> 0x041a }
            r10 = 1
            r11 = r4 & 1
            if (r11 == 0) goto L_0x0388
            java.lang.String r10 = "main"
            r9.add(r10)     // Catch:{ Exception -> 0x02a9 }
        L_0x0388:
            r10 = 2
            r11 = r4 & 2
            if (r11 == 0) goto L_0x0392
            java.lang.String r10 = "alt"
            r9.add(r10)     // Catch:{ Exception -> 0x02a9 }
        L_0x0392:
            r10 = 4
            r11 = r4 & 4
            if (r11 == 0) goto L_0x039c
            java.lang.String r10 = "supplementary"
            r9.add(r10)     // Catch:{ Exception -> 0x02a9 }
        L_0x039c:
            r10 = r4 & 8
            if (r10 == 0) goto L_0x03a5
            java.lang.String r10 = "commentary"
            r9.add(r10)     // Catch:{ Exception -> 0x02a9 }
        L_0x03a5:
            r10 = r4 & 16
            if (r10 == 0) goto L_0x03ae
            java.lang.String r10 = "dub"
            r9.add(r10)     // Catch:{ Exception -> 0x02a9 }
        L_0x03ae:
            r10 = 32
            r11 = r4 & 32
            if (r11 == 0) goto L_0x03b9
            java.lang.String r11 = "emergency"
            r9.add(r11)     // Catch:{ Exception -> 0x02a9 }
        L_0x03b9:
            r11 = r4 & 64
            if (r11 == 0) goto L_0x03c2
            java.lang.String r11 = "caption"
            r9.add(r11)     // Catch:{ Exception -> 0x02a9 }
        L_0x03c2:
            r11 = r4 & 128(0x80, float:1.794E-43)
            if (r11 == 0) goto L_0x03cb
            java.lang.String r11 = "subtitle"
            r9.add(r11)     // Catch:{ Exception -> 0x02a9 }
        L_0x03cb:
            r11 = r4 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L_0x03d4
            java.lang.String r11 = "sign"
            r9.add(r11)     // Catch:{ Exception -> 0x02a9 }
        L_0x03d4:
            r11 = r4 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x03dd
            java.lang.String r11 = "describes-video"
            r9.add(r11)     // Catch:{ Exception -> 0x02a9 }
        L_0x03dd:
            r11 = r4 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L_0x03e6
            java.lang.String r11 = "describes-music"
            r9.add(r11)     // Catch:{ Exception -> 0x02a9 }
        L_0x03e6:
            r11 = r4 & 2048(0x800, float:2.87E-42)
            if (r11 == 0) goto L_0x03ef
            java.lang.String r11 = "enhanced-intelligibility"
            r9.add(r11)     // Catch:{ Exception -> 0x02a9 }
        L_0x03ef:
            r11 = r4 & 4096(0x1000, float:5.74E-42)
            if (r11 == 0) goto L_0x03f8
            java.lang.String r11 = "transcribes-dialog"
            r9.add(r11)     // Catch:{ Exception -> 0x02a9 }
        L_0x03f8:
            r11 = r4 & 8192(0x2000, float:1.14794E-41)
            if (r11 == 0) goto L_0x0401
            java.lang.String r11 = "easy-read"
            r9.add(r11)     // Catch:{ Exception -> 0x02a9 }
        L_0x0401:
            r11 = r4 & 16384(0x4000, float:2.2959E-41)
            if (r11 == 0) goto L_0x040a
            java.lang.String r11 = "trick-play"
            r9.add(r11)     // Catch:{ Exception -> 0x02a9 }
        L_0x040a:
            r11 = r4 & r5
            if (r11 == 0) goto L_0x0413
            java.lang.String r11 = "auxiliary"
            r9.add(r11)     // Catch:{ Exception -> 0x02a9 }
        L_0x0413:
            com.google.android.gms.internal.ads.zzfvh.zzb(r7, r9, r15)     // Catch:{ Exception -> 0x02a9 }
            r7.append(r6)     // Catch:{ Exception -> 0x02a9 }
            goto L_0x0421
        L_0x041a:
            r0 = move-exception
        L_0x041b:
            r10 = 32
            goto L_0x02aa
        L_0x041f:
            r10 = 32
        L_0x0421:
            r4 = r4 & r5
            if (r4 == 0) goto L_0x045d
            java.lang.String r4 = ", auxiliaryTrackType="
            r7.append(r4)     // Catch:{ Exception -> 0x0459 }
            int r4 = r0.zzg     // Catch:{ Exception -> 0x0459 }
            java.lang.String r5 = com.google.android.gms.internal.ads.zzex.zza     // Catch:{ Exception -> 0x0459 }
            if (r4 == 0) goto L_0x0452
            r5 = 1
            if (r4 == r5) goto L_0x044e
            r5 = 2
            if (r4 == r5) goto L_0x044a
            r5 = 3
            if (r4 == r5) goto L_0x0446
            r9 = 4
            if (r4 != r9) goto L_0x043e
            java.lang.String r4 = "depth metadata"
            goto L_0x0455
        L_0x043e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ Exception -> 0x02a9 }
            java.lang.String r1 = "Unsupported auxiliary track type"
            r0.<init>(r1)     // Catch:{ Exception -> 0x02a9 }
            throw r0     // Catch:{ Exception -> 0x02a9 }
        L_0x0446:
            r9 = 4
            java.lang.String r4 = "depth-inverse"
            goto L_0x0455
        L_0x044a:
            r9 = 4
            java.lang.String r4 = "depth-linear"
            goto L_0x0455
        L_0x044e:
            r9 = 4
            java.lang.String r4 = "original"
            goto L_0x0455
        L_0x0452:
            r9 = 4
            java.lang.String r4 = "undefined"
        L_0x0455:
            r7.append(r4)     // Catch:{ Exception -> 0x02a9 }
            goto L_0x045e
        L_0x0459:
            r0 = move-exception
            r9 = 4
            goto L_0x02aa
        L_0x045d:
            r9 = 4
        L_0x045e:
            java.lang.String r4 = r7.toString()     // Catch:{ Exception -> 0x02a9 }
            java.lang.String r5 = com.google.android.gms.internal.ads.zzex.zza     // Catch:{ Exception -> 0x02a9 }
            java.util.Locale r5 = java.util.Locale.US     // Catch:{ Exception -> 0x02a9 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x02a9 }
            r5.<init>()     // Catch:{ Exception -> 0x02a9 }
            java.lang.String r7 = "Format exceeds selected codec's capabilities ["
            r5.append(r7)     // Catch:{ Exception -> 0x02a9 }
            r5.append(r4)     // Catch:{ Exception -> 0x02a9 }
            java.lang.String r4 = ", "
            r5.append(r4)     // Catch:{ Exception -> 0x02a9 }
            r5.append(r2)     // Catch:{ Exception -> 0x02a9 }
            r5.append(r6)     // Catch:{ Exception -> 0x02a9 }
            java.lang.String r4 = r5.toString()     // Catch:{ Exception -> 0x02a9 }
            com.google.android.gms.internal.ads.zzea.zzf(r13, r4)     // Catch:{ Exception -> 0x02a9 }
            goto L_0x04a5
        L_0x0486:
            r0 = move-exception
        L_0x0487:
            r9 = 4
            goto L_0x041b
        L_0x0489:
            r0 = move-exception
            r14 = r5
            goto L_0x0487
        L_0x048c:
            r0 = move-exception
            r19 = r4
            r20 = r6
            r22 = r14
            r9 = 4
            r10 = 32
            r14 = r5
            goto L_0x02aa
        L_0x0499:
            r19 = r4
            r20 = r6
            r25 = r9
            r22 = r14
            r9 = 4
            r10 = 32
            r14 = r5
        L_0x04a5:
            r8.zzx = r1     // Catch:{ Exception -> 0x02a9 }
            r8.zzu = r0     // Catch:{ Exception -> 0x02a9 }
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x02a9 }
            r1 = 0
            r8.zzB = r1     // Catch:{ Exception -> 0x02a9 }
            r1 = 29
            if (r0 != r1) goto L_0x04bc
            java.lang.String r4 = "c2.android.aac.decoder"
            boolean r4 = r4.equals(r2)     // Catch:{ Exception -> 0x02a9 }
            if (r4 == 0) goto L_0x04bc
            r4 = 1
            goto L_0x04bd
        L_0x04bc:
            r4 = 0
        L_0x04bd:
            r8.zzC = r4     // Catch:{ Exception -> 0x02a9 }
            r4 = 0
            r8.zzD = r4     // Catch:{ Exception -> 0x02a9 }
            java.lang.String r4 = r14.zza     // Catch:{ Exception -> 0x02a9 }
            if (r0 > r1) goto L_0x04f9
            java.lang.String r0 = "OMX.broadcom.video_decoder.tunnel"
            boolean r0 = r0.equals(r4)     // Catch:{ Exception -> 0x02a9 }
            if (r0 != 0) goto L_0x04f7
            java.lang.String r0 = "OMX.broadcom.video_decoder.tunnel.secure"
            boolean r0 = r0.equals(r4)     // Catch:{ Exception -> 0x02a9 }
            if (r0 != 0) goto L_0x04f7
            java.lang.String r0 = "OMX.bcm.vdec.avc.tunnel"
            boolean r0 = r0.equals(r4)     // Catch:{ Exception -> 0x02a9 }
            if (r0 != 0) goto L_0x04f7
            java.lang.String r0 = "OMX.bcm.vdec.avc.tunnel.secure"
            boolean r0 = r0.equals(r4)     // Catch:{ Exception -> 0x02a9 }
            if (r0 != 0) goto L_0x04f7
            java.lang.String r0 = "OMX.bcm.vdec.hevc.tunnel"
            boolean r0 = r0.equals(r4)     // Catch:{ Exception -> 0x02a9 }
            if (r0 != 0) goto L_0x04f7
            java.lang.String r0 = "OMX.bcm.vdec.hevc.tunnel.secure"
            boolean r0 = r0.equals(r4)     // Catch:{ Exception -> 0x02a9 }
            if (r0 != 0) goto L_0x04f7
            goto L_0x04f9
        L_0x04f7:
            r0 = 1
            goto L_0x0513
        L_0x04f9:
            java.lang.String r0 = "Amazon"
            java.lang.String r1 = android.os.Build.MANUFACTURER     // Catch:{ Exception -> 0x02a9 }
            boolean r0 = r0.equals(r1)     // Catch:{ Exception -> 0x02a9 }
            if (r0 == 0) goto L_0x0512
            java.lang.String r0 = "AFTS"
            java.lang.String r1 = android.os.Build.MODEL     // Catch:{ Exception -> 0x02a9 }
            boolean r0 = r0.equals(r1)     // Catch:{ Exception -> 0x02a9 }
            if (r0 == 0) goto L_0x0512
            boolean r0 = r14.zzf     // Catch:{ Exception -> 0x02a9 }
            if (r0 == 0) goto L_0x0512
            goto L_0x04f7
        L_0x0512:
            r0 = 0
        L_0x0513:
            r8.zzG = r0     // Catch:{ Exception -> 0x02a9 }
            com.google.android.gms.internal.ads.zztf r0 = r8.zzt     // Catch:{ Exception -> 0x02a9 }
            r0.getClass()
            int r0 = r27.zzcU()     // Catch:{ Exception -> 0x02a9 }
            r11 = 2
            if (r0 != r11) goto L_0x0538
            com.google.android.gms.internal.ads.zzdj r0 = r27.zzcX()     // Catch:{ Exception -> 0x052f }
            long r0 = r0.zzb()     // Catch:{ Exception -> 0x052f }
            r4 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 + r4
            r8.zzJ = r0     // Catch:{ Exception -> 0x052f }
            goto L_0x0538
        L_0x052f:
            r0 = move-exception
            r15 = r14
            r14 = r19
            r9 = r20
            r10 = 0
            goto L_0x01c8
        L_0x0538:
            com.google.android.gms.internal.ads.zzid r0 = r8.zza     // Catch:{ Exception -> 0x052f }
            int r1 = r0.zza     // Catch:{ Exception -> 0x052f }
            r12 = 1
            int r1 = r1 + r12
            r0.zza = r1     // Catch:{ Exception -> 0x055b }
            long r6 = r25 - r17
            r1 = r27
            r15 = r14
            r14 = r19
            r4 = r25
            r9 = r20
            r10 = 0
            r1.zzap(r2, r3, r4, r6)     // Catch:{ Exception -> 0x0559 }
        L_0x054f:
            r6 = r9
            r7 = r10
            r4 = r14
            r14 = r22
            r10 = 32
            r15 = 0
            goto L_0x00a3
        L_0x0559:
            r0 = move-exception
            goto L_0x056f
        L_0x055b:
            r0 = move-exception
            r15 = r14
            r14 = r19
            r9 = r20
            r10 = 0
            goto L_0x056f
        L_0x0563:
            r0 = move-exception
            r15 = r5
            r9 = r6
            r10 = r7
            r22 = r14
            r11 = 2
            r14 = r4
            android.os.Trace.endSection()     // Catch:{ Exception -> 0x0559 }
            throw r0     // Catch:{ Exception -> 0x0559 }
        L_0x056f:
            java.lang.String r1 = r15.zza     // Catch:{ zztl -> 0x058d }
            java.lang.String r2 = "Failed to initialize decoder: "
            java.lang.String r1 = r2.concat(r1)     // Catch:{ zztl -> 0x058d }
            com.google.android.gms.internal.ads.zzea.zzg(r13, r1, r0)     // Catch:{ zztl -> 0x058d }
            r14.removeFirst()     // Catch:{ zztl -> 0x058d }
            com.google.android.gms.internal.ads.zztl r1 = new com.google.android.gms.internal.ads.zztl     // Catch:{ zztl -> 0x058d }
            r2 = 0
            r1.<init>((com.google.android.gms.internal.ads.zzz) r9, (java.lang.Throwable) r0, (boolean) r2, (com.google.android.gms.internal.ads.zzti) r15)     // Catch:{ zztl -> 0x058d }
            r8.zzao(r1)     // Catch:{ zztl -> 0x058d }
            com.google.android.gms.internal.ads.zztl r0 = r8.zzz     // Catch:{ zztl -> 0x058d }
            if (r0 != 0) goto L_0x058f
            r8.zzz = r1     // Catch:{ zztl -> 0x058d }
            goto L_0x0595
        L_0x058d:
            r0 = move-exception
            goto L_0x05b3
        L_0x058f:
            com.google.android.gms.internal.ads.zztl r0 = com.google.android.gms.internal.ads.zztl.zza(r0, r1)     // Catch:{ zztl -> 0x058d }
            r8.zzz = r0     // Catch:{ zztl -> 0x058d }
        L_0x0595:
            boolean r0 = r14.isEmpty()     // Catch:{ zztl -> 0x058d }
            if (r0 != 0) goto L_0x059c
            goto L_0x054f
        L_0x059c:
            com.google.android.gms.internal.ads.zztl r0 = r8.zzz     // Catch:{ zztl -> 0x058d }
            throw r0     // Catch:{ zztl -> 0x058d }
        L_0x059f:
            r10 = r7
            r22 = r14
            r8.zzy = r10     // Catch:{ zztl -> 0x058d }
            return
        L_0x05a5:
            r9 = r6
            r10 = r7
            r22 = r14
            com.google.android.gms.internal.ads.zztl r0 = new com.google.android.gms.internal.ads.zztl     // Catch:{ zztl -> 0x058d }
            r1 = -49999(0xffffffffffff3cb1, float:NaN)
            r2 = 0
            r0.<init>((com.google.android.gms.internal.ads.zzz) r9, (java.lang.Throwable) r10, (boolean) r2, (int) r1)     // Catch:{ zztl -> 0x058d }
            throw r0     // Catch:{ zztl -> 0x058d }
        L_0x05b3:
            r1 = 4001(0xfa1, float:5.607E-42)
            r2 = r22
            r3 = 0
            com.google.android.gms.internal.ads.zzin r0 = r8.zzk(r0, r2, r3, r1)
            throw r0
        L_0x05bd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zztp.zzaJ():void");
    }

    public void zzaK(long j) {
        this.zzaf = j;
        while (true) {
            ArrayDeque arrayDeque = this.zzk;
            if (!arrayDeque.isEmpty() && j >= ((zztn) arrayDeque.peek()).zzb) {
                zztn zztn = (zztn) arrayDeque.poll();
                zztn.getClass();
                zzbb(zztn);
                zzat();
            } else {
                return;
            }
        }
    }

    public void zzaL(zzhs zzhs) throws zzin {
    }

    public final void zzaM() {
        try {
            zztf zztf = this.zzt;
            if (zztf != null) {
                zztf.zzm();
                this.zza.zzb++;
                zzti zzti = this.zzA;
                zzti.getClass();
                zzaq(zzti.zza);
            }
        } finally {
            this.zzt = null;
            this.zzp = null;
            this.zzal = null;
            zzaO();
        }
    }

    public void zzaN() {
        zzas();
        zzba();
        zzam();
        this.zzJ = C.TIME_UNSET;
        this.zzX = false;
        this.zzH = C.TIME_UNSET;
        this.zzW = false;
        this.zzE = false;
        this.zzF = false;
        this.zzN = false;
        this.zzO = false;
        this.zzU = 0;
        this.zzV = 0;
        this.zzT = this.zzS ? 1 : 0;
        this.zzai = false;
        this.zzaj = C.TIME_UNSET;
        this.zzak = C.TIME_UNSET;
    }

    public final void zzaO() {
        zzaN();
        this.zzy = null;
        this.zzA = null;
        this.zzu = null;
        this.zzv = null;
        this.zzw = false;
        this.zzY = false;
        this.zzx = -1.0f;
        this.zzB = 0;
        this.zzC = false;
        this.zzD = false;
        this.zzG = false;
        this.zzI = false;
        this.zzS = false;
        this.zzT = 0;
    }

    public final boolean zzaP() throws zzin {
        boolean zzbe = zzbe();
        if (zzbe) {
            zzaJ();
        }
        return zzbe;
    }

    public final boolean zzaQ() {
        return this.zzai;
    }

    public final boolean zzaR() {
        return this.zzP;
    }

    public final boolean zzaS(zzz zzz2) {
        return this.zzam == null && zzaw(zzz2);
    }

    public boolean zzaT(zzz zzz2) throws zzin {
        return true;
    }

    public boolean zzaU(zzhs zzhs) {
        return false;
    }

    public boolean zzaV() {
        return true;
    }

    public boolean zzaW(zzti zzti) {
        return true;
    }

    public boolean zzaX() {
        int i = this.zzV;
        if (i == 3 || ((this.zzC && !this.zzY) || (this.zzD && this.zzX))) {
            return true;
        }
        if (i != 2) {
            return false;
        }
        try {
            zzbc();
            return false;
        } catch (zzin e) {
            zzea.zzg("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
            return true;
        }
    }

    public final boolean zzaZ() throws zzin {
        return zzbj(this.zzu);
    }

    public float zzaa(float f, zzz zzz2, zzz[] zzzArr) {
        throw null;
    }

    public abstract int zzab(zztr zztr, zzz zzz2) throws zztw;

    public long zzac(long j, long j2, boolean z) {
        return 10000;
    }

    public zzie zzad(zzti zzti, zzz zzz2, zzz zzz3) {
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x007f, code lost:
        if (zzbd() == false) goto L_0x0081;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00ae, code lost:
        if (zzbd() == false) goto L_0x0081;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00c0, code lost:
        if (zzbd() == false) goto L_0x0081;
     */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x00eb A[RETURN] */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.android.gms.internal.ads.zzie zzae(com.google.android.gms.internal.ads.zzkv r13) throws com.google.android.gms.internal.ads.zzin {
        /*
            r12 = this;
            r0 = 1
            r12.zzad = r0
            com.google.android.gms.internal.ads.zzz r1 = r13.zza
            r1.getClass()
            java.lang.String r2 = r1.zzo
            r3 = 0
            if (r2 == 0) goto L_0x00fb
            java.lang.String r4 = "video/av01"
            boolean r4 = r2.equals(r4)
            r5 = 0
            if (r4 != 0) goto L_0x001e
            java.lang.String r4 = "video/x-vnd.on2.vp9"
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L_0x0031
        L_0x001e:
            java.util.List r2 = r1.zzr
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L_0x0031
            com.google.android.gms.internal.ads.zzx r1 = r1.zzb()
            r1.zzT(r5)
            com.google.android.gms.internal.ads.zzz r1 = r1.zzan()
        L_0x0031:
            r9 = r1
            com.google.android.gms.internal.ads.zzsi r13 = r13.zzb
            r12.zzam = r13
            r12.zzm = r9
            boolean r13 = r12.zzP
            if (r13 == 0) goto L_0x003f
            r12.zzR = r0
            return r5
        L_0x003f:
            com.google.android.gms.internal.ads.zztf r13 = r12.zzt
            if (r13 != 0) goto L_0x0049
            r12.zzy = r5
            r12.zzaJ()
            return r5
        L_0x0049:
            com.google.android.gms.internal.ads.zzti r1 = r12.zzA
            r1.getClass()
            com.google.android.gms.internal.ads.zzz r8 = r12.zzu
            r8.getClass()
            com.google.android.gms.internal.ads.zzsi r2 = r12.zzal
            com.google.android.gms.internal.ads.zzsi r4 = r12.zzam
            if (r2 != r4) goto L_0x00ec
            if (r4 == r2) goto L_0x005d
            r2 = r0
            goto L_0x005e
        L_0x005d:
            r2 = r3
        L_0x005e:
            com.google.android.gms.internal.ads.zzie r4 = r12.zzad(r1, r8, r9)
            int r5 = r4.zzd
            r6 = 3
            if (r5 == 0) goto L_0x00d3
            r7 = 16
            r10 = 2
            if (r5 == r0) goto L_0x00b1
            if (r5 == r10) goto L_0x0085
            boolean r0 = r12.zzbj(r9)
            if (r0 != 0) goto L_0x0077
        L_0x0074:
            r11 = r7
            goto L_0x00d7
        L_0x0077:
            r12.zzu = r9
            if (r2 == 0) goto L_0x0083
            boolean r0 = r12.zzbd()
            if (r0 != 0) goto L_0x0083
        L_0x0081:
            r11 = r10
            goto L_0x00d7
        L_0x0083:
            r11 = r3
            goto L_0x00d7
        L_0x0085:
            boolean r11 = r12.zzbj(r9)
            if (r11 != 0) goto L_0x008c
            goto L_0x0074
        L_0x008c:
            r12.zzS = r0
            r12.zzT = r0
            int r7 = r12.zzB
            if (r7 == r10) goto L_0x00a4
            if (r7 != r0) goto L_0x00a3
            int r7 = r9.zzv
            int r11 = r8.zzv
            if (r7 != r11) goto L_0x00a3
            int r7 = r9.zzw
            int r11 = r8.zzw
            if (r7 != r11) goto L_0x00a3
            goto L_0x00a4
        L_0x00a3:
            r0 = r3
        L_0x00a4:
            r12.zzE = r0
            r12.zzu = r9
            if (r2 == 0) goto L_0x0083
            boolean r0 = r12.zzbd()
            if (r0 != 0) goto L_0x0083
            goto L_0x0081
        L_0x00b1:
            boolean r11 = r12.zzbj(r9)
            if (r11 != 0) goto L_0x00b8
            goto L_0x0074
        L_0x00b8:
            r12.zzu = r9
            if (r2 == 0) goto L_0x00c3
            boolean r0 = r12.zzbd()
            if (r0 != 0) goto L_0x0083
            goto L_0x0081
        L_0x00c3:
            boolean r2 = r12.zzW
            if (r2 == 0) goto L_0x0083
            r12.zzU = r0
            boolean r2 = r12.zzD
            if (r2 == 0) goto L_0x00d0
            r12.zzV = r6
            goto L_0x0081
        L_0x00d0:
            r12.zzV = r0
            goto L_0x0083
        L_0x00d3:
            r12.zzag()
            goto L_0x0083
        L_0x00d7:
            if (r5 == 0) goto L_0x00eb
            com.google.android.gms.internal.ads.zztf r0 = r12.zzt
            if (r0 != r13) goto L_0x00e1
            int r13 = r12.zzV
            if (r13 != r6) goto L_0x00eb
        L_0x00e1:
            java.lang.String r7 = r1.zza
            com.google.android.gms.internal.ads.zzie r13 = new com.google.android.gms.internal.ads.zzie
            r10 = 0
            r6 = r13
            r6.<init>(r7, r8, r9, r10, r11)
            return r13
        L_0x00eb:
            return r4
        L_0x00ec:
            r12.zzag()
            java.lang.String r7 = r1.zza
            com.google.android.gms.internal.ads.zzie r13 = new com.google.android.gms.internal.ads.zzie
            r10 = 0
            r11 = 128(0x80, float:1.794E-43)
            r6 = r13
            r6.<init>(r7, r8, r9, r10, r11)
            return r13
        L_0x00fb:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Sample MIME type is null."
            r13.<init>(r0)
            r0 = 4005(0xfa5, float:5.612E-42)
            com.google.android.gms.internal.ads.zzin r13 = r12.zzk(r13, r1, r3, r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zztp.zzae(com.google.android.gms.internal.ads.zzkv):com.google.android.gms.internal.ads.zzie");
    }

    public abstract zztc zzaj(zzti zzti, zzz zzz2, @Nullable MediaCrypto mediaCrypto, float f);

    public abstract List zzak(zztr zztr, zzz zzz2, boolean z) throws zztw;

    public void zzan(zzhs zzhs) throws zzin {
        throw null;
    }

    public void zzao(Exception exc) {
        throw null;
    }

    public void zzap(String str, zztc zztc, long j, long j2) {
        throw null;
    }

    public void zzaq(String str) {
        throw null;
    }

    public void zzar(zzz zzz2, @Nullable MediaFormat mediaFormat) throws zzin {
        throw null;
    }

    public void zzat() {
    }

    public void zzau() throws zzin {
        throw null;
    }

    public abstract boolean zzav(long j, long j2, @Nullable zztf zztf, @Nullable ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, zzz zzz2) throws zzin;

    public boolean zzaw(zzz zzz2) {
        return false;
    }

    public final float zzax() {
        return this.zzr;
    }

    public int zzay(zzhs zzhs) {
        return 0;
    }

    public final long zzaz() {
        return this.zzaa;
    }

    public final int zze() {
        return 8;
    }

    public final long zzf(long j, long j2) {
        return zzac(j, j2, this.zzI);
    }

    public void zzv(int i, @Nullable Object obj) throws zzin {
        if (i == 11) {
            zzlz zzlz = (zzlz) obj;
            zzlz.getClass();
            this.zzo = zzlz;
        }
    }

    public void zzy() {
        this.zzm = null;
        zzbb(zztn.zza);
        this.zzk.clear();
        if (this.zzP) {
            zzaf();
        } else {
            zzbe();
        }
    }

    public void zzz(boolean z, boolean z2) throws zzin {
        this.zza = new zzid();
    }
}
