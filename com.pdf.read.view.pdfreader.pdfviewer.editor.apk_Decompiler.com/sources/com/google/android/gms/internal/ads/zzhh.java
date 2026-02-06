package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.RawResourceDataSource;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class zzhh extends zzgc {
    private final Context zza;
    @Nullable
    private zzgo zzb;
    @Nullable
    private AssetFileDescriptor zzc;
    @Nullable
    private InputStream zzd;
    private long zze;
    private boolean zzf;

    public zzhh(Context context) {
        super(false);
        this.zza = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i) {
        return Uri.parse("rawresource:///" + i);
    }

    private static int zzk(String str) throws zzhg {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new zzhg("Resource identifier must be an integer.", (Throwable) null, 1004);
        }
    }

    private static AssetFileDescriptor zzl(Context context, zzgo zzgo) throws zzhg {
        Resources resources;
        int i;
        Uri normalizeScheme = zzgo.zza.normalizeScheme();
        if (TextUtils.equals(RawResourceDataSource.RAW_RESOURCE_SCHEME, normalizeScheme.getScheme())) {
            resources = context.getResources();
            List<String> pathSegments = normalizeScheme.getPathSegments();
            if (pathSegments.size() == 1) {
                i = zzk(pathSegments.get(0));
            } else {
                throw new zzhg(C2371HISPj7KHQ7.cWbN6pumKk(pathSegments.size(), "rawresource:// URI must have exactly one path element, found "));
            }
        } else if (TextUtils.equals("android.resource", normalizeScheme.getScheme())) {
            String path = normalizeScheme.getPath();
            path.getClass();
            if (path.startsWith(RemoteSettings.FORWARD_SLASH_STRING)) {
                path = path.substring(1);
            }
            String packageName = TextUtils.isEmpty(normalizeScheme.getHost()) ? context.getPackageName() : normalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resources = context.getResources();
            } else {
                try {
                    resources = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e) {
                    throw new zzhg("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e, 2005);
                }
            }
            if (path.matches("\\d+")) {
                i = zzk(path);
            } else {
                i = resources.getIdentifier(C0810OooO0o.OooO0oo(packageName, ":", path), "raw", (String) null);
                if (i == 0) {
                    throw new zzhg("Resource not found.", (Throwable) null, 2005);
                }
            }
        } else {
            throw new zzhg(OooOOO0.OooO00o("Unsupported URI scheme (", normalizeScheme.getScheme(), "). Only android.resource is supported."), (Throwable) null, 1004);
        }
        try {
            AssetFileDescriptor openRawResourceFd = resources.openRawResourceFd(i);
            if (openRawResourceFd != null) {
                return openRawResourceFd;
            }
            throw new zzhg("Resource is compressed: ".concat(String.valueOf(normalizeScheme)), (Throwable) null, 2000);
        } catch (Resources.NotFoundException e2) {
            throw new zzhg((String) null, e2, 2005);
        }
    }

    public final int zza(byte[] bArr, int i, int i2) throws zzhg {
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
                throw new zzhg((String) null, e, 2000);
            }
        }
        InputStream inputStream = this.zzd;
        String str = zzex.zza;
        int read = inputStream.read(bArr, i, i2);
        if (read != -1) {
            long j2 = this.zze;
            if (j2 != -1) {
                this.zze = j2 - ((long) read);
            }
            zzg(read);
            return read;
        } else if (this.zze == -1) {
            return -1;
        } else {
            throw new zzhg("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
    }

    public final long zzb(zzgo zzgo) throws zzhg {
        long j;
        this.zzb = zzgo;
        zzi(zzgo);
        AssetFileDescriptor zzl = zzl(this.zza, zzgo);
        this.zzc = zzl;
        long length = zzl.getLength();
        FileInputStream fileInputStream = new FileInputStream(this.zzc.getFileDescriptor());
        this.zzd = fileInputStream;
        int i = (length > -1 ? 1 : (length == -1 ? 0 : -1));
        if (i != 0) {
            try {
                if (zzgo.zze > length) {
                    throw new zzhg((String) null, (Throwable) null, 2008);
                }
            } catch (zzhg e) {
                throw e;
            } catch (IOException e2) {
                throw new zzhg((String) null, e2, 2000);
            }
        }
        long startOffset = this.zzc.getStartOffset();
        long j2 = zzgo.zze;
        long skip = fileInputStream.skip(startOffset + j2) - startOffset;
        if (skip == j2) {
            if (i == 0) {
                FileChannel channel = fileInputStream.getChannel();
                if (channel.size() == 0) {
                    this.zze = -1;
                    j = -1;
                } else {
                    j = channel.size() - channel.position();
                    this.zze = j;
                    if (j < 0) {
                        throw new zzhg((String) null, (Throwable) null, 2008);
                    }
                }
            } else {
                j = length - skip;
                this.zze = j;
                if (j < 0) {
                    throw new zzgk(2008);
                }
            }
            long j3 = zzgo.zzf;
            int i2 = (j3 > -1 ? 1 : (j3 == -1 ? 0 : -1));
            if (i2 != 0) {
                this.zze = j == -1 ? j3 : Math.min(j, j3);
            }
            this.zzf = true;
            zzj(zzgo);
            return i2 != 0 ? j3 : this.zze;
        }
        throw new zzhg((String) null, (Throwable) null, 2008);
    }

    @Nullable
    public final Uri zzc() {
        zzgo zzgo = this.zzb;
        if (zzgo != null) {
            return zzgo.zza;
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001c, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001e, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0031, code lost:
        throw new com.google.android.gms.internal.ads.zzhg((java.lang.String) null, r3, 2000);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0042, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0055, code lost:
        throw new com.google.android.gms.internal.ads.zzhg((java.lang.String) null, r3, 2000);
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
    public final void zzd() throws com.google.android.gms.internal.ads.zzhg {
        /*
            r5 = this;
            r0 = 0
            r5.zzb = r0
            r1 = 2000(0x7d0, float:2.803E-42)
            r2 = 0
            java.io.InputStream r3 = r5.zzd     // Catch:{ IOException -> 0x0010 }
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
            com.google.android.gms.internal.ads.zzhg r4 = new com.google.android.gms.internal.ads.zzhg     // Catch:{ all -> 0x001c }
            r4.<init>(r0, r3, r1)     // Catch:{ all -> 0x001c }
            throw r4     // Catch:{ all -> 0x001c }
        L_0x0032:
            com.google.android.gms.internal.ads.zzhg r4 = new com.google.android.gms.internal.ads.zzhg     // Catch:{ all -> 0x000e }
            r4.<init>(r0, r3, r1)     // Catch:{ all -> 0x000e }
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
            com.google.android.gms.internal.ads.zzhg r4 = new com.google.android.gms.internal.ads.zzhg     // Catch:{ all -> 0x001c }
            r4.<init>(r0, r3, r1)     // Catch:{ all -> 0x001c }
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzhh.zzd():void");
    }
}
