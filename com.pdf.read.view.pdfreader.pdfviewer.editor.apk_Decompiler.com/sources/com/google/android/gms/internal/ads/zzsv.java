package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.Nullable;
import java.util.ArrayDeque;
import oOOO0O0O.OoooOo0.C0768BsUTWEAMAI;

final class zzsv extends MediaCodec.Callback {
    private final Object zza = new Object();
    private final HandlerThread zzb;
    private Handler zzc;
    private final C0768BsUTWEAMAI zzd;
    private final C0768BsUTWEAMAI zze;
    private final ArrayDeque zzf;
    private final ArrayDeque zzg;
    @Nullable
    private MediaFormat zzh;
    @Nullable
    private MediaFormat zzi;
    @Nullable
    private MediaCodec.CodecException zzj;
    @Nullable
    private MediaCodec.CryptoException zzk;
    private long zzl;
    private boolean zzm;
    @Nullable
    private IllegalStateException zzn;
    @Nullable
    private zzte zzo;

    public zzsv(HandlerThread handlerThread) {
        this.zzb = handlerThread;
        this.zzd = new C0768BsUTWEAMAI();
        this.zze = new C0768BsUTWEAMAI();
        this.zzf = new ArrayDeque();
        this.zzg = new ArrayDeque();
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public static /* synthetic */ void zzd(com.google.android.gms.internal.ads.zzsv r5) {
        /*
            java.lang.Object r0 = r5.zza
            monitor-enter(r0)
            boolean r1 = r5.zzm     // Catch:{ all -> 0x0009 }
            if (r1 == 0) goto L_0x000b
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            return
        L_0x0009:
            r5 = move-exception
            goto L_0x002f
        L_0x000b:
            long r1 = r5.zzl     // Catch:{ all -> 0x0009 }
            r3 = -1
            long r1 = r1 + r3
            r5.zzl = r1     // Catch:{ all -> 0x0009 }
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L_0x001a
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            return
        L_0x001a:
            if (r1 >= 0) goto L_0x002a
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0009 }
            r1.<init>()     // Catch:{ all -> 0x0009 }
            monitor-enter(r0)     // Catch:{ all -> 0x0009 }
            r5.zzn = r1     // Catch:{ all -> 0x0027 }
            monitor-exit(r0)     // Catch:{ all -> 0x0027 }
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            return
        L_0x0027:
            r5 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0027 }
            throw r5     // Catch:{ all -> 0x0009 }
        L_0x002a:
            r5.zzj()     // Catch:{ all -> 0x0009 }
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            return
        L_0x002f:
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzsv.zzd(com.google.android.gms.internal.ads.zzsv):void");
    }

    private final void zzi(MediaFormat mediaFormat) {
        this.zze.HISPj7KHQ7(-2);
        this.zzg.add(mediaFormat);
    }

    private final void zzj() {
        ArrayDeque arrayDeque = this.zzg;
        if (!arrayDeque.isEmpty()) {
            this.zzi = (MediaFormat) arrayDeque.getLast();
        }
        this.zzd.Wja3o2vx62();
        this.zze.Wja3o2vx62();
        this.zzf.clear();
        arrayDeque.clear();
    }

    private final void zzk() {
        IllegalStateException illegalStateException = this.zzn;
        if (illegalStateException == null) {
            MediaCodec.CodecException codecException = this.zzj;
            if (codecException == null) {
                MediaCodec.CryptoException cryptoException = this.zzk;
                if (cryptoException != null) {
                    this.zzk = null;
                    throw cryptoException;
                }
                return;
            }
            this.zzj = null;
            throw codecException;
        }
        this.zzn = null;
        throw illegalStateException;
    }

    private final boolean zzl() {
        return this.zzl > 0 || this.zzm;
    }

    public final void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.zza) {
            this.zzk = cryptoException;
        }
    }

    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.zza) {
            this.zzj = codecException;
        }
    }

    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        synchronized (this.zza) {
            try {
                this.zzd.HISPj7KHQ7(i);
                zzte zzte = this.zzo;
                if (zzte != null) {
                    zztp zztp = ((zztm) zzte).zza;
                    if (zztp.zzo != null) {
                        zztp.zzo.zza();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.zza) {
            try {
                MediaFormat mediaFormat = this.zzi;
                if (mediaFormat != null) {
                    zzi(mediaFormat);
                    this.zzi = null;
                }
                this.zze.HISPj7KHQ7(i);
                this.zzf.add(bufferInfo);
                zzte zzte = this.zzo;
                if (zzte != null) {
                    zztp zztp = ((zztm) zzte).zza;
                    if (zztp.zzo != null) {
                        zztp.zzo.zza();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.zza) {
            zzi(mediaFormat);
            this.zzi = null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x001f, code lost:
        return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int zza() {
        /*
            r4 = this;
            java.lang.Object r0 = r4.zza
            monitor-enter(r0)
            r4.zzk()     // Catch:{ all -> 0x000f }
            boolean r1 = r4.zzl()     // Catch:{ all -> 0x000f }
            r2 = -1
            if (r1 == 0) goto L_0x0011
            monitor-exit(r0)     // Catch:{ all -> 0x000f }
            return r2
        L_0x000f:
            r1 = move-exception
            goto L_0x0020
        L_0x0011:
            oOOO0O0O.OoooOo0.BsUTWEAMAI r1 = r4.zzd     // Catch:{ all -> 0x000f }
            boolean r3 = r1.eyd3OXAZgV()     // Catch:{ all -> 0x000f }
            if (r3 == 0) goto L_0x001a
            goto L_0x001e
        L_0x001a:
            int r2 = r1.DxDJysLV5r()     // Catch:{ all -> 0x000f }
        L_0x001e:
            monitor-exit(r0)     // Catch:{ all -> 0x000f }
            return r2
        L_0x0020:
            monitor-exit(r0)     // Catch:{ all -> 0x000f }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzsv.zza():int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004a, code lost:
        return r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int zzb(android.media.MediaCodec.BufferInfo r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.zza
            monitor-enter(r0)
            r9.zzk()     // Catch:{ all -> 0x000f }
            boolean r1 = r9.zzl()     // Catch:{ all -> 0x000f }
            r2 = -1
            if (r1 == 0) goto L_0x0011
            monitor-exit(r0)     // Catch:{ all -> 0x000f }
            return r2
        L_0x000f:
            r10 = move-exception
            goto L_0x004b
        L_0x0011:
            oOOO0O0O.OoooOo0.BsUTWEAMAI r1 = r9.zze     // Catch:{ all -> 0x000f }
            boolean r3 = r1.eyd3OXAZgV()     // Catch:{ all -> 0x000f }
            if (r3 == 0) goto L_0x001b
            monitor-exit(r0)     // Catch:{ all -> 0x000f }
            return r2
        L_0x001b:
            int r1 = r1.DxDJysLV5r()     // Catch:{ all -> 0x000f }
            if (r1 < 0) goto L_0x003b
            android.media.MediaFormat r2 = r9.zzh     // Catch:{ all -> 0x000f }
            com.google.android.gms.internal.ads.zzdd.zzb(r2)     // Catch:{ all -> 0x000f }
            java.util.ArrayDeque r2 = r9.zzf     // Catch:{ all -> 0x000f }
            java.lang.Object r2 = r2.remove()     // Catch:{ all -> 0x000f }
            android.media.MediaCodec$BufferInfo r2 = (android.media.MediaCodec.BufferInfo) r2     // Catch:{ all -> 0x000f }
            int r4 = r2.offset     // Catch:{ all -> 0x000f }
            int r5 = r2.size     // Catch:{ all -> 0x000f }
            long r6 = r2.presentationTimeUs     // Catch:{ all -> 0x000f }
            int r8 = r2.flags     // Catch:{ all -> 0x000f }
            r3 = r10
            r3.set(r4, r5, r6, r8)     // Catch:{ all -> 0x000f }
            goto L_0x0049
        L_0x003b:
            r10 = -2
            if (r1 != r10) goto L_0x0049
            java.util.ArrayDeque r1 = r9.zzg     // Catch:{ all -> 0x000f }
            java.lang.Object r1 = r1.remove()     // Catch:{ all -> 0x000f }
            android.media.MediaFormat r1 = (android.media.MediaFormat) r1     // Catch:{ all -> 0x000f }
            r9.zzh = r1     // Catch:{ all -> 0x000f }
            r1 = r10
        L_0x0049:
            monitor-exit(r0)     // Catch:{ all -> 0x000f }
            return r1
        L_0x004b:
            monitor-exit(r0)     // Catch:{ all -> 0x000f }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzsv.zzb(android.media.MediaCodec$BufferInfo):int");
    }

    public final MediaFormat zzc() {
        MediaFormat mediaFormat;
        synchronized (this.zza) {
            try {
                mediaFormat = this.zzh;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    public final void zze() {
        synchronized (this.zza) {
            this.zzl++;
            Handler handler = this.zzc;
            String str = zzex.zza;
            handler.post(new zzsu(this));
        }
    }

    public final void zzf(MediaCodec mediaCodec) {
        zzdd.zzf(this.zzc == null);
        HandlerThread handlerThread = this.zzb;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        mediaCodec.setCallback(this, handler);
        this.zzc = handler;
    }

    public final void zzg(zzte zzte) {
        synchronized (this.zza) {
            this.zzo = zzte;
        }
    }

    public final void zzh() {
        synchronized (this.zza) {
            this.zzm = true;
            this.zzb.quit();
            zzj();
        }
    }
}
