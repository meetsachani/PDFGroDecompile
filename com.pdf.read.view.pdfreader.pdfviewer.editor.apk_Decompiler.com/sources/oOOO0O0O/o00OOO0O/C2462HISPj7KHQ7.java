package oOOO0O0O.o00OoO0o;

import android.content.res.AssetManager;
import android.os.Build;
import androidx.profileinstaller.HISPj7KHQ7;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.Executor;
import oOOO0O0O.Oooo000.C0588OooO0o0;

/* renamed from: oOOO0O0O.o00OoO0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2462HISPj7KHQ7 {
    private final String mApkName;
    private final AssetManager mAssetManager;
    private final File mCurProfile;
    private final byte[] mDesiredVersion;
    private boolean mDeviceSupportsAotProfile = false;
    private final eyd3OXAZgV mDiagnostics;
    private final Executor mExecutor;
    private Wja3o2vx62[] mProfile;
    private final String mProfileMetaSourceLocation;
    private final String mProfileSourceLocation;
    private byte[] mTranscodedProfile;

    public C2462HISPj7KHQ7(AssetManager assetManager, Executor executor, eyd3OXAZgV eyd3oxazgv, String str, File file) {
        byte[] bArr;
        this.mAssetManager = assetManager;
        this.mExecutor = executor;
        this.mDiagnostics = eyd3oxazgv;
        this.mApkName = str;
        this.mProfileSourceLocation = "dexopt/baseline.prof";
        this.mProfileMetaSourceLocation = "dexopt/baseline.profm";
        this.mCurProfile = file;
        int i = Build.VERSION.SDK_INT;
        if (i < 31) {
            switch (i) {
                case 28:
                case 29:
                case 30:
                    bArr = OooO00o.Wja3o2vx62;
                    break;
                default:
                    bArr = null;
                    break;
            }
        } else {
            bArr = OooO00o.HISPj7KHQ7;
        }
        this.mDesiredVersion = bArr;
    }

    public final void BsUTWEAMAI(int i, Serializable serializable) {
        this.mExecutor.execute(new C0588OooO0o0((Object) this, i, (Object) serializable, 5));
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x002c A[SYNTHETIC, Splitter:B:15:0x002c] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0096 A[SYNTHETIC, Splitter:B:54:0x0096] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x00c8 A[Catch:{ all -> 0x00b7, all -> 0x00c3, FileNotFoundException -> 0x00b5, IOException -> 0x00b3, IllegalStateException -> 0x00b1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x00e5 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x00e6 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o00OoO0o.C2462HISPj7KHQ7 DxDJysLV5r() {
        /*
            r10 = this;
            boolean r0 = r10.mDeviceSupportsAotProfile
            if (r0 == 0) goto L_0x00e7
            byte[] r0 = r10.mDesiredVersion
            if (r0 != 0) goto L_0x0009
            return r10
        L_0x0009:
            android.content.res.AssetManager r0 = r10.mAssetManager
            r1 = 0
            r2 = 7
            java.lang.String r3 = r10.mProfileSourceLocation     // Catch:{ FileNotFoundException -> 0x0016, IOException -> 0x0014 }
            java.io.FileInputStream r0 = r10.eyd3OXAZgV(r0, r3)     // Catch:{ FileNotFoundException -> 0x0016, IOException -> 0x0014 }
            goto L_0x0025
        L_0x0014:
            r0 = move-exception
            goto L_0x0018
        L_0x0016:
            r0 = move-exception
            goto L_0x001e
        L_0x0018:
            oOOO0O0O.o00OoO0o.eyd3OXAZgV r3 = r10.mDiagnostics
            r3.SJowARcXwM(r2, r0)
            goto L_0x0024
        L_0x001e:
            oOOO0O0O.o00OoO0o.eyd3OXAZgV r3 = r10.mDiagnostics
            r4 = 6
            r3.SJowARcXwM(r4, r0)
        L_0x0024:
            r0 = r1
        L_0x0025:
            java.lang.String r3 = "Invalid magic"
            r4 = 4
            r5 = 8
            if (r0 == 0) goto L_0x0080
            byte[] r6 = androidx.profileinstaller.HISPj7KHQ7.HISPj7KHQ7     // Catch:{ IOException -> 0x0051, IllegalStateException -> 0x004f }
            byte[] r7 = oOOO0O0O.o00OoO0o.OooO00o.eyd3OXAZgV(r0, r4)     // Catch:{ IOException -> 0x0051, IllegalStateException -> 0x004f }
            boolean r6 = java.util.Arrays.equals(r6, r7)     // Catch:{ IOException -> 0x0051, IllegalStateException -> 0x004f }
            if (r6 == 0) goto L_0x0053
            byte[] r6 = oOOO0O0O.o00OoO0o.OooO00o.eyd3OXAZgV(r0, r4)     // Catch:{ IOException -> 0x0051, IllegalStateException -> 0x004f }
            java.lang.String r7 = r10.mApkName     // Catch:{ IOException -> 0x0051, IllegalStateException -> 0x004f }
            oOOO0O0O.o00OoO0o.Wja3o2vx62[] r6 = androidx.profileinstaller.HISPj7KHQ7.cWbN6pumKk(r0, r6, r7)     // Catch:{ IOException -> 0x0051, IllegalStateException -> 0x004f }
            r0.close()     // Catch:{ IOException -> 0x0046 }
            goto L_0x0072
        L_0x0046:
            r0 = move-exception
            oOOO0O0O.o00OoO0o.eyd3OXAZgV r7 = r10.mDiagnostics
            r7.SJowARcXwM(r2, r0)
            goto L_0x0072
        L_0x004d:
            r1 = move-exception
            goto L_0x0075
        L_0x004f:
            r6 = move-exception
            goto L_0x0059
        L_0x0051:
            r6 = move-exception
            goto L_0x0069
        L_0x0053:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch:{ IOException -> 0x0051, IllegalStateException -> 0x004f }
            r6.<init>(r3)     // Catch:{ IOException -> 0x0051, IllegalStateException -> 0x004f }
            throw r6     // Catch:{ IOException -> 0x0051, IllegalStateException -> 0x004f }
        L_0x0059:
            oOOO0O0O.o00OoO0o.eyd3OXAZgV r7 = r10.mDiagnostics     // Catch:{ all -> 0x004d }
            r7.SJowARcXwM(r5, r6)     // Catch:{ all -> 0x004d }
            r0.close()     // Catch:{ IOException -> 0x0062 }
            goto L_0x0071
        L_0x0062:
            r0 = move-exception
            oOOO0O0O.o00OoO0o.eyd3OXAZgV r6 = r10.mDiagnostics
            r6.SJowARcXwM(r2, r0)
            goto L_0x0071
        L_0x0069:
            oOOO0O0O.o00OoO0o.eyd3OXAZgV r7 = r10.mDiagnostics     // Catch:{ all -> 0x004d }
            r7.SJowARcXwM(r2, r6)     // Catch:{ all -> 0x004d }
            r0.close()     // Catch:{ IOException -> 0x0062 }
        L_0x0071:
            r6 = r1
        L_0x0072:
            r10.mProfile = r6
            goto L_0x0080
        L_0x0075:
            r0.close()     // Catch:{ IOException -> 0x0079 }
            goto L_0x007f
        L_0x0079:
            r0 = move-exception
            oOOO0O0O.o00OoO0o.eyd3OXAZgV r3 = r10.mDiagnostics
            r3.SJowARcXwM(r2, r0)
        L_0x007f:
            throw r1
        L_0x0080:
            oOOO0O0O.o00OoO0o.Wja3o2vx62[] r0 = r10.mProfile
            if (r0 == 0) goto L_0x00e6
            int r6 = android.os.Build.VERSION.SDK_INT
            r7 = 31
            if (r6 < r7) goto L_0x00e6
            byte[] r6 = r10.mDesiredVersion
            android.content.res.AssetManager r7 = r10.mAssetManager     // Catch:{ FileNotFoundException -> 0x00b5, IOException -> 0x00b3, IllegalStateException -> 0x00b1 }
            java.lang.String r8 = r10.mProfileMetaSourceLocation     // Catch:{ FileNotFoundException -> 0x00b5, IOException -> 0x00b3, IllegalStateException -> 0x00b1 }
            java.io.FileInputStream r7 = r10.eyd3OXAZgV(r7, r8)     // Catch:{ FileNotFoundException -> 0x00b5, IOException -> 0x00b3, IllegalStateException -> 0x00b1 }
            if (r7 == 0) goto L_0x00c8
            byte[] r8 = androidx.profileinstaller.HISPj7KHQ7.Wja3o2vx62     // Catch:{ all -> 0x00b7 }
            byte[] r9 = oOOO0O0O.o00OoO0o.OooO00o.eyd3OXAZgV(r7, r4)     // Catch:{ all -> 0x00b7 }
            boolean r8 = java.util.Arrays.equals(r8, r9)     // Catch:{ all -> 0x00b7 }
            if (r8 == 0) goto L_0x00b9
            byte[] r3 = oOOO0O0O.o00OoO0o.OooO00o.eyd3OXAZgV(r7, r4)     // Catch:{ all -> 0x00b7 }
            oOOO0O0O.o00OoO0o.Wja3o2vx62[] r0 = androidx.profileinstaller.HISPj7KHQ7.DxDJysLV5r(r7, r3, r6, r0)     // Catch:{ all -> 0x00b7 }
            r10.mProfile = r0     // Catch:{ all -> 0x00b7 }
            r7.close()     // Catch:{ FileNotFoundException -> 0x00b5, IOException -> 0x00b3, IllegalStateException -> 0x00b1 }
            r1 = r10
            goto L_0x00e3
        L_0x00b1:
            r0 = move-exception
            goto L_0x00ce
        L_0x00b3:
            r0 = move-exception
            goto L_0x00d6
        L_0x00b5:
            r0 = move-exception
            goto L_0x00dc
        L_0x00b7:
            r0 = move-exception
            goto L_0x00bf
        L_0x00b9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x00b7 }
            r0.<init>(r3)     // Catch:{ all -> 0x00b7 }
            throw r0     // Catch:{ all -> 0x00b7 }
        L_0x00bf:
            r7.close()     // Catch:{ all -> 0x00c3 }
            goto L_0x00c7
        L_0x00c3:
            r3 = move-exception
            r0.addSuppressed(r3)     // Catch:{ FileNotFoundException -> 0x00b5, IOException -> 0x00b3, IllegalStateException -> 0x00b1 }
        L_0x00c7:
            throw r0     // Catch:{ FileNotFoundException -> 0x00b5, IOException -> 0x00b3, IllegalStateException -> 0x00b1 }
        L_0x00c8:
            if (r7 == 0) goto L_0x00e3
            r7.close()     // Catch:{ FileNotFoundException -> 0x00b5, IOException -> 0x00b3, IllegalStateException -> 0x00b1 }
            goto L_0x00e3
        L_0x00ce:
            r10.mProfile = r1
            oOOO0O0O.o00OoO0o.eyd3OXAZgV r2 = r10.mDiagnostics
            r2.SJowARcXwM(r5, r0)
            goto L_0x00e3
        L_0x00d6:
            oOOO0O0O.o00OoO0o.eyd3OXAZgV r3 = r10.mDiagnostics
            r3.SJowARcXwM(r2, r0)
            goto L_0x00e3
        L_0x00dc:
            oOOO0O0O.o00OoO0o.eyd3OXAZgV r2 = r10.mDiagnostics
            r3 = 9
            r2.SJowARcXwM(r3, r0)
        L_0x00e3:
            if (r1 == 0) goto L_0x00e6
            return r1
        L_0x00e6:
            return r10
        L_0x00e7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This device doesn't support aot. Did you call deviceSupportsAotProfile()?"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OoO0o.C2462HISPj7KHQ7.DxDJysLV5r():oOOO0O0O.o00OoO0o.HISPj7KHQ7");
    }

    public final void R7N8DF4OVS() {
        ByteArrayOutputStream byteArrayOutputStream;
        Wja3o2vx62[] wja3o2vx62Arr = this.mProfile;
        byte[] bArr = this.mDesiredVersion;
        if (wja3o2vx62Arr != null && bArr != null) {
            if (this.mDeviceSupportsAotProfile) {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    byteArrayOutputStream.write(HISPj7KHQ7.HISPj7KHQ7);
                    byteArrayOutputStream.write(bArr);
                    if (!HISPj7KHQ7.OyIbF7L6XB(byteArrayOutputStream, bArr, wja3o2vx62Arr)) {
                        this.mDiagnostics.SJowARcXwM(5, (Serializable) null);
                        this.mProfile = null;
                        byteArrayOutputStream.close();
                        return;
                    }
                    this.mTranscodedProfile = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    this.mProfile = null;
                    return;
                } catch (IOException e) {
                    this.mDiagnostics.SJowARcXwM(7, e);
                } catch (IllegalStateException e2) {
                    this.mDiagnostics.SJowARcXwM(8, e2);
                } catch (Throwable th) {
                    th.addSuppressed(th);
                }
            } else {
                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
            }
        } else {
            return;
        }
        throw th;
    }

    public final boolean Wja3o2vx62() {
        if (this.mDesiredVersion == null) {
            BsUTWEAMAI(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.mCurProfile.exists()) {
            try {
                if (!this.mCurProfile.createNewFile()) {
                    BsUTWEAMAI(4, (Serializable) null);
                    return false;
                }
            } catch (IOException unused) {
                BsUTWEAMAI(4, (Serializable) null);
                return false;
            }
        } else if (!this.mCurProfile.canWrite()) {
            BsUTWEAMAI(4, (Serializable) null);
            return false;
        }
        this.mDeviceSupportsAotProfile = true;
        return true;
    }

    public final boolean cWbN6pumKk() {
        ByteArrayInputStream byteArrayInputStream;
        FileOutputStream fileOutputStream;
        FileChannel channel;
        FileLock tryLock;
        byte[] bArr = this.mTranscodedProfile;
        if (bArr == null) {
            return false;
        }
        if (this.mDeviceSupportsAotProfile) {
            try {
                byteArrayInputStream = new ByteArrayInputStream(bArr);
                fileOutputStream = new FileOutputStream(this.mCurProfile);
                channel = fileOutputStream.getChannel();
                tryLock = channel.tryLock();
                if (tryLock != null) {
                    if (tryLock.isValid()) {
                        byte[] bArr2 = new byte[512];
                        while (true) {
                            int read = byteArrayInputStream.read(bArr2);
                            if (read > 0) {
                                fileOutputStream.write(bArr2, 0, read);
                            } else {
                                BsUTWEAMAI(1, (Serializable) null);
                                tryLock.close();
                                channel.close();
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                this.mTranscodedProfile = null;
                                this.mProfile = null;
                                return true;
                            }
                        }
                    }
                }
                throw new IOException("Unable to acquire a lock on the underlying file channel.");
            } catch (FileNotFoundException e) {
                BsUTWEAMAI(6, e);
                this.mTranscodedProfile = null;
                this.mProfile = null;
                return false;
            } catch (IOException e2) {
                BsUTWEAMAI(7, e2);
                this.mTranscodedProfile = null;
                this.mProfile = null;
                return false;
            } catch (Throwable th) {
                this.mTranscodedProfile = null;
                this.mProfile = null;
                throw th;
            }
        } else {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
        throw th;
        throw th;
        throw th;
        throw th;
    }

    public final FileInputStream eyd3OXAZgV(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null && message.contains("compressed")) {
                this.mDiagnostics.OooO0o();
            }
            return null;
        }
    }
}
