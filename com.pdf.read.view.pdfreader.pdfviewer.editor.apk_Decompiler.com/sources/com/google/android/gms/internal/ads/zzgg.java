package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.FileInputStream;
import java.io.IOException;

public final class zzgg extends zzgc {
    private final ContentResolver zza;
    @Nullable
    private Uri zzb;
    @Nullable
    private AssetFileDescriptor zzc;
    @Nullable
    private FileInputStream zzd;
    private long zze;
    private boolean zzf;

    public zzgg(Context context) {
        super(false);
        this.zza = context.getContentResolver();
    }

    public final int zza(byte[] bArr, int i, int i2) throws zzgf {
        if (i2 == 0) {
            return 0;
        }
        long j = this.zze;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, (long) i2);
            } catch (IOException e) {
                throw new zzgf(e, 2000);
            }
        }
        FileInputStream fileInputStream = this.zzd;
        String str = zzex.zza;
        int read = fileInputStream.read(bArr, i, i2);
        if (read == -1) {
            return -1;
        }
        long j2 = this.zze;
        if (j2 != -1) {
            this.zze = j2 - ((long) read);
        }
        zzg(read);
        return read;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00f2, code lost:
        r2 = 2005;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0031, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00f8, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0032, code lost:
        r2 = 2000;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0036, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x0036 A[Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }, ExcHandler: zzgf (r0v2 'e' com.google.android.gms.internal.ads.zzgf A[CUSTOM_DECLARE, Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }]), Splitter:B:1:0x0007] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long zzb(com.google.android.gms.internal.ads.zzgo r18) throws com.google.android.gms.internal.ads.zzgf {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            java.lang.String r2 = "Could not open file descriptor for: "
            r4 = 1
            android.net.Uri r5 = r0.zza     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            android.net.Uri r5 = r5.normalizeScheme()     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            r1.zzb = r5     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            r17.zzi(r18)     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            java.lang.String r6 = r5.getScheme()     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            java.lang.String r7 = "content"
            boolean r6 = java.util.Objects.equals(r6, r7)     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            if (r6 == 0) goto L_0x0039
            android.os.Bundle r6 = new android.os.Bundle     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            r6.<init>()     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            java.lang.String r7 = "android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT"
            r6.putBoolean(r7, r4)     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            android.content.ContentResolver r7 = r1.zza     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            java.lang.String r8 = "*/*"
            android.content.res.AssetFileDescriptor r6 = r7.openTypedAssetFileDescriptor(r5, r8, r6)     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            goto L_0x0041
        L_0x0031:
            r0 = move-exception
            r2 = 2000(0x7d0, float:2.803E-42)
            goto L_0x00ea
        L_0x0036:
            r0 = move-exception
            goto L_0x00f8
        L_0x0039:
            android.content.ContentResolver r6 = r1.zza     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            java.lang.String r7 = "r"
            android.content.res.AssetFileDescriptor r6 = r6.openAssetFileDescriptor(r5, r7)     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
        L_0x0041:
            r1.zzc = r6     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            if (r6 == 0) goto L_0x00d4
            long r7 = r6.getLength()     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            java.io.FileDescriptor r5 = r6.getFileDescriptor()     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            r2.<init>(r5)     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            r1.zzd = r2     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            r9 = -1
            int r5 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            r11 = 2008(0x7d8, float:2.814E-42)
            r12 = 0
            if (r5 == 0) goto L_0x006a
            long r13 = r0.zze     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            int r13 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            if (r13 > 0) goto L_0x0064
            goto L_0x006a
        L_0x0064:
            com.google.android.gms.internal.ads.zzgf r0 = new com.google.android.gms.internal.ads.zzgf     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            r0.<init>(r12, r11)     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            throw r0     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
        L_0x006a:
            long r13 = r6.getStartOffset()     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            long r3 = r0.zze     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            r15 = r7
            long r6 = r13 + r3
            long r6 = r2.skip(r6)     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            long r6 = r6 - r13
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 != 0) goto L_0x00ce
            r3 = 0
            if (r5 != 0) goto L_0x00a2
            java.nio.channels.FileChannel r2 = r2.getChannel()     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            long r5 = r2.size()     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            int r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r7 != 0) goto L_0x0090
            r1.zze = r9     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            r5 = r9
            goto L_0x00aa
        L_0x0090:
            long r13 = r2.position()     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            long r5 = r5 - r13
            r1.zze = r5     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            int r2 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r2 < 0) goto L_0x009c
            goto L_0x00aa
        L_0x009c:
            com.google.android.gms.internal.ads.zzgf r0 = new com.google.android.gms.internal.ads.zzgf     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            r0.<init>(r12, r11)     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            throw r0     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
        L_0x00a2:
            long r5 = r15 - r6
            r1.zze = r5     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            int r2 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r2 < 0) goto L_0x00c8
        L_0x00aa:
            long r2 = r0.zzf
            int r4 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r4 == 0) goto L_0x00bc
            int r7 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r7 != 0) goto L_0x00b6
            r5 = r2
            goto L_0x00ba
        L_0x00b6:
            long r5 = java.lang.Math.min(r5, r2)
        L_0x00ba:
            r1.zze = r5
        L_0x00bc:
            r5 = 1
            r1.zzf = r5
            r17.zzj(r18)
            if (r4 == 0) goto L_0x00c5
            return r2
        L_0x00c5:
            long r2 = r1.zze
            return r2
        L_0x00c8:
            com.google.android.gms.internal.ads.zzgf r0 = new com.google.android.gms.internal.ads.zzgf     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            r0.<init>(r12, r11)     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            throw r0     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
        L_0x00ce:
            com.google.android.gms.internal.ads.zzgf r0 = new com.google.android.gms.internal.ads.zzgf     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            r0.<init>(r12, r11)     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            throw r0     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
        L_0x00d4:
            com.google.android.gms.internal.ads.zzgf r0 = new com.google.android.gms.internal.ads.zzgf     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            java.io.IOException r3 = new java.io.IOException     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            java.lang.String r4 = java.lang.String.valueOf(r5)     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            java.lang.String r2 = r2.concat(r4)     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            r3.<init>(r2)     // Catch:{ zzgf -> 0x0036, IOException -> 0x0031 }
            r2 = 2000(0x7d0, float:2.803E-42)
            r0.<init>(r3, r2)     // Catch:{ zzgf -> 0x0036, IOException -> 0x00e9 }
            throw r0     // Catch:{ zzgf -> 0x0036, IOException -> 0x00e9 }
        L_0x00e9:
            r0 = move-exception
        L_0x00ea:
            com.google.android.gms.internal.ads.zzgf r3 = new com.google.android.gms.internal.ads.zzgf
            boolean r4 = r0 instanceof java.io.FileNotFoundException
            r5 = 1
            if (r5 == r4) goto L_0x00f2
            goto L_0x00f4
        L_0x00f2:
            r2 = 2005(0x7d5, float:2.81E-42)
        L_0x00f4:
            r3.<init>(r0, r2)
            throw r3
        L_0x00f8:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgg.zzb(com.google.android.gms.internal.ads.zzgo):long");
    }

    @Nullable
    public final Uri zzc() {
        return this.zzb;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001c, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001e, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0031, code lost:
        throw new com.google.android.gms.internal.ads.zzgf(r3, 2000);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0042, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0055, code lost:
        throw new com.google.android.gms.internal.ads.zzgf(r3, 2000);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0056, code lost:
        r5.zzc = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x005a, code lost:
        if (r5.zzf != false) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x005c, code lost:
        r5.zzf = false;
        zzh();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0061, code lost:
        throw r1;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:8:0x0014, B:17:0x002c, B:24:0x003a] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzd() throws com.google.android.gms.internal.ads.zzgf {
        /*
            r5 = this;
            r0 = 0
            r5.zzb = r0
            r1 = 2000(0x7d0, float:2.803E-42)
            r2 = 0
            java.io.FileInputStream r3 = r5.zzd     // Catch:{ IOException -> 0x0010 }
            if (r3 == 0) goto L_0x0012
            r3.close()     // Catch:{ IOException -> 0x0010 }
            goto L_0x0012
        L_0x000e:
            r3 = move-exception
            goto L_0x0038
        L_0x0010:
            r3 = move-exception
            goto L_0x0032
        L_0x0012:
            r5.zzd = r0
            android.content.res.AssetFileDescriptor r3 = r5.zzc     // Catch:{ IOException -> 0x001e }
            if (r3 == 0) goto L_0x0020
            r3.close()     // Catch:{ IOException -> 0x001e }
            goto L_0x0020
        L_0x001c:
            r1 = move-exception
            goto L_0x0056
        L_0x001e:
            r3 = move-exception
            goto L_0x002c
        L_0x0020:
            r5.zzc = r0
            boolean r0 = r5.zzf
            if (r0 == 0) goto L_0x002b
            r5.zzf = r2
            r5.zzh()
        L_0x002b:
            return
        L_0x002c:
            com.google.android.gms.internal.ads.zzgf r4 = new com.google.android.gms.internal.ads.zzgf     // Catch:{ all -> 0x001c }
            r4.<init>(r3, r1)     // Catch:{ all -> 0x001c }
            throw r4     // Catch:{ all -> 0x001c }
        L_0x0032:
            com.google.android.gms.internal.ads.zzgf r4 = new com.google.android.gms.internal.ads.zzgf     // Catch:{ all -> 0x000e }
            r4.<init>(r3, r1)     // Catch:{ all -> 0x000e }
            throw r4     // Catch:{ all -> 0x000e }
        L_0x0038:
            r5.zzd = r0
            android.content.res.AssetFileDescriptor r4 = r5.zzc     // Catch:{ IOException -> 0x0042 }
            if (r4 == 0) goto L_0x0044
            r4.close()     // Catch:{ IOException -> 0x0042 }
            goto L_0x0044
        L_0x0042:
            r3 = move-exception
            goto L_0x0050
        L_0x0044:
            r5.zzc = r0
            boolean r0 = r5.zzf
            if (r0 == 0) goto L_0x004f
            r5.zzf = r2
            r5.zzh()
        L_0x004f:
            throw r3
        L_0x0050:
            com.google.android.gms.internal.ads.zzgf r4 = new com.google.android.gms.internal.ads.zzgf     // Catch:{ all -> 0x001c }
            r4.<init>(r3, r1)     // Catch:{ all -> 0x001c }
            throw r4     // Catch:{ all -> 0x001c }
        L_0x0056:
            r5.zzc = r0
            boolean r0 = r5.zzf
            if (r0 == 0) goto L_0x0061
            r5.zzf = r2
            r5.zzh()
        L_0x0061:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgg.zzd():void");
    }
}
