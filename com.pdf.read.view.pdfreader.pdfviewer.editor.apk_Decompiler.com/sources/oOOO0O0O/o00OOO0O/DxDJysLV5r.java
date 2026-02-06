package oOOO0O0O.o00OoO0o;

import android.content.Context;
import android.content.pm.PackageInfo;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import oOOO0O0O.OoooO0O.C0758HISPj7KHQ7;
import oOOO0O0O.o00OO0o.C2264OooO0o0;

public abstract class DxDJysLV5r {
    private static final eyd3OXAZgV EMPTY_DIAGNOSTICS = new C2264OooO0o0(3);
    private static final String PROFILE_BASE_DIR = "/data/misc/profiles/cur/0";
    private static final String PROFILE_FILE = "primary.prof";
    private static final String PROFILE_INSTALLER_SKIP_FILE_NAME = "profileinstaller_profileWrittenFor_lastUpdateTime.dat";
    private static final String PROFILE_META_LOCATION = "dexopt/baseline.profm";
    private static final String TAG = "ProfileInstaller";

    public static void HISPj7KHQ7(PackageInfo packageInfo, File file) {
        DataOutputStream dataOutputStream;
        try {
            dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, PROFILE_INSTALLER_SKIP_FILE_NAME)));
            dataOutputStream.writeLong(packageInfo.lastUpdateTime);
            dataOutputStream.close();
            return;
        } catch (IOException unused) {
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public static void Wja3o2vx62(Context context) {
        eyd3OXAZgV(context, new C0758HISPj7KHQ7(2), EMPTY_DIAGNOSTICS, false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0071  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void eyd3OXAZgV(android.content.Context r16, java.util.concurrent.Executor r17, oOOO0O0O.o00OoO0o.eyd3OXAZgV r18, boolean r19) {
        /*
            r1 = r16
            r5 = r18
            android.content.Context r0 = r16.getApplicationContext()
            java.lang.String r2 = r0.getPackageName()
            android.content.pm.ApplicationInfo r3 = r0.getApplicationInfo()
            android.content.res.AssetManager r4 = r0.getAssets()
            java.io.File r0 = new java.io.File
            java.lang.String r3 = r3.sourceDir
            r0.<init>(r3)
            java.lang.String r6 = r0.getName()
            android.content.pm.PackageManager r0 = r16.getPackageManager()
            r8 = 0
            android.content.pm.PackageInfo r9 = r0.getPackageInfo(r2, r8)     // Catch:{ NameNotFoundException -> 0x00d9 }
            java.io.File r10 = r16.getFilesDir()
            java.lang.String r3 = "ProfileInstaller"
            r11 = 1
            if (r19 != 0) goto L_0x008a
            java.io.File r0 = new java.io.File
            java.lang.String r7 = "profileinstaller_profileWrittenFor_lastUpdateTime.dat"
            r0.<init>(r10, r7)
            boolean r7 = r0.exists()
            if (r7 != 0) goto L_0x0040
        L_0x003e:
            r0 = r8
            goto L_0x006e
        L_0x0040:
            java.io.DataInputStream r7 = new java.io.DataInputStream     // Catch:{ IOException -> 0x003e }
            java.io.FileInputStream r12 = new java.io.FileInputStream     // Catch:{ IOException -> 0x003e }
            r12.<init>(r0)     // Catch:{ IOException -> 0x003e }
            r7.<init>(r12)     // Catch:{ IOException -> 0x003e }
            long r12 = r7.readLong()     // Catch:{ all -> 0x0062 }
            r7.close()     // Catch:{ IOException -> 0x003e }
            long r14 = r9.lastUpdateTime
            int r0 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0059
            r0 = r11
            goto L_0x005a
        L_0x0059:
            r0 = r8
        L_0x005a:
            if (r0 == 0) goto L_0x006e
            r7 = 2
            r12 = 0
            r5.SJowARcXwM(r7, r12)
            goto L_0x006e
        L_0x0062:
            r0 = move-exception
            r12 = r0
            r7.close()     // Catch:{ all -> 0x0068 }
            goto L_0x006d
        L_0x0068:
            r0 = move-exception
            r7 = r0
            r12.addSuppressed(r7)     // Catch:{ IOException -> 0x003e }
        L_0x006d:
            throw r12     // Catch:{ IOException -> 0x003e }
        L_0x006e:
            if (r0 != 0) goto L_0x0071
            goto L_0x008a
        L_0x0071:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Skipping profile installation for "
            r0.<init>(r2)
            java.lang.String r2 = r16.getPackageName()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r3, r0)
            oOOO0O0O.o00OoO0o.OyIbF7L6XB.eyd3OXAZgV(r1, r8)
            goto L_0x00d8
        L_0x008a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r7 = "Installing profile for "
            r0.<init>(r7)
            java.lang.String r7 = r16.getPackageName()
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r3, r0)
            java.io.File r7 = new java.io.File
            java.io.File r0 = new java.io.File
            java.lang.String r3 = "/data/misc/profiles/cur/0"
            r0.<init>(r3, r2)
            java.lang.String r2 = "primary.prof"
            r7.<init>(r0, r2)
            oOOO0O0O.o00OoO0o.HISPj7KHQ7 r0 = new oOOO0O0O.o00OoO0o.HISPj7KHQ7
            r2 = r0
            r3 = r4
            r4 = r17
            r5 = r18
            r2.<init>(r3, r4, r5, r6, r7)
            boolean r2 = r0.Wja3o2vx62()
            if (r2 != 0) goto L_0x00c0
            r0 = r8
            goto L_0x00d0
        L_0x00c0:
            oOOO0O0O.o00OoO0o.HISPj7KHQ7 r0 = r0.DxDJysLV5r()
            r0.R7N8DF4OVS()
            boolean r0 = r0.cWbN6pumKk()
            if (r0 == 0) goto L_0x00d0
            HISPj7KHQ7(r9, r10)
        L_0x00d0:
            if (r0 == 0) goto L_0x00d5
            if (r19 == 0) goto L_0x00d5
            r8 = r11
        L_0x00d5:
            oOOO0O0O.o00OoO0o.OyIbF7L6XB.eyd3OXAZgV(r1, r8)
        L_0x00d8:
            return
        L_0x00d9:
            r0 = move-exception
            r2 = r0
            r0 = 7
            r5.SJowARcXwM(r0, r2)
            oOOO0O0O.o00OoO0o.OyIbF7L6XB.eyd3OXAZgV(r1, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OoO0o.DxDJysLV5r.eyd3OXAZgV(android.content.Context, java.util.concurrent.Executor, oOOO0O0O.o00OoO0o.eyd3OXAZgV, boolean):void");
    }
}
