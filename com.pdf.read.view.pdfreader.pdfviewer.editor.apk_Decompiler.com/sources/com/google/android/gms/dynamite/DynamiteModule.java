package com.google.android.gms.dynamite;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.common.util.PlatformVersion;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

@KeepForSdk
public final class DynamiteModule {
    @KeepForSdk
    public static final int LOCAL = -1;
    @KeepForSdk
    public static final int NONE = 0;
    @KeepForSdk
    public static final int NO_SELECTION = 0;
    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION = new zzi();
    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = new zzj();
    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_HIGHEST_OR_REMOTE_VERSION = new zzk();
    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_LOCAL = new zzg();
    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_REMOTE = new zzf();
    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_REMOTE_VERSION_NO_FORCE_STAGING = new zzh();
    @KeepForSdk
    public static final int REMOTE = 1;
    @NonNull
    public static final VersionPolicy zza = new zzl();
    private static Boolean zzb = null;
    private static String zzc = null;
    private static boolean zzd = false;
    private static int zze = -1;
    private static Boolean zzf;
    private static final ThreadLocal zzg = new ThreadLocal();
    private static final ThreadLocal zzh = new zzd();
    private static final VersionPolicy.IVersions zzi = new zze();
    private static zzp zzk;
    private static zzq zzl;
    private final Context zzj;

    @DynamiteApi
    public static class DynamiteLoaderClassLoader {
        @NonNull
        public static ClassLoader sClassLoader;
    }

    @KeepForSdk
    public static class LoadingException extends Exception {
        public /* synthetic */ LoadingException(String str, zzo zzo) {
            super(str);
        }

        public /* synthetic */ LoadingException(String str, Throwable th, zzo zzo) {
            super(str, th);
        }
    }

    public interface VersionPolicy {

        @KeepForSdk
        public interface IVersions {
            int zza(@NonNull Context context, @NonNull String str);

            int zzb(@NonNull Context context, @NonNull String str, boolean z) throws LoadingException;
        }

        @KeepForSdk
        public static class SelectionResult {
            @KeepForSdk
            public int localVersion = 0;
            @KeepForSdk
            public int remoteVersion = 0;
            @KeepForSdk
            public int selection = 0;
        }

        @NonNull
        @KeepForSdk
        SelectionResult selectModule(@NonNull Context context, @NonNull String str, @NonNull IVersions iVersions) throws LoadingException;
    }

    private DynamiteModule(Context context) {
        Preconditions.checkNotNull(context);
        this.zzj = context;
    }

    @KeepForSdk
    public static int getLocalVersion(@NonNull Context context, @NonNull String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = loadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = loadClass.getDeclaredField("MODULE_VERSION");
            if (Objects.equal(declaredField.get((Object) null), str)) {
                return declaredField2.getInt((Object) null);
            }
            String valueOf = String.valueOf(declaredField.get((Object) null));
            Log.e("DynamiteModule", "Module descriptor id '" + valueOf + "' didn't match expected id '" + str + "'");
            return 0;
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e.getMessage())));
            return 0;
        }
    }

    @KeepForSdk
    public static int getRemoteVersion(@NonNull Context context, @NonNull String str) {
        return zza(context, str, false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:153:0x02b7  */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x02bd  */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x02c6  */
    @androidx.annotation.NonNull
    @com.google.android.gms.common.annotation.KeepForSdk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.dynamite.DynamiteModule load(@androidx.annotation.NonNull android.content.Context r22, @androidx.annotation.NonNull com.google.android.gms.dynamite.DynamiteModule.VersionPolicy r23, @androidx.annotation.NonNull java.lang.String r24) throws com.google.android.gms.dynamite.DynamiteModule.LoadingException {
        /*
            r1 = r22
            r2 = r23
            r3 = r24
            java.lang.String r0 = "No acceptable module "
            java.lang.String r4 = "VersionPolicy returned invalid code:"
            java.lang.String r5 = "Selected remote version of "
            java.lang.String r6 = "Selected remote version of "
            java.lang.String r7 = "Considering local module "
            android.content.Context r8 = r22.getApplicationContext()
            r9 = 0
            if (r8 == 0) goto L_0x02cf
            java.lang.ThreadLocal r10 = zzg
            java.lang.Object r11 = r10.get()
            com.google.android.gms.dynamite.zzm r11 = (com.google.android.gms.dynamite.zzm) r11
            com.google.android.gms.dynamite.zzm r12 = new com.google.android.gms.dynamite.zzm
            r12.<init>(r9)
            r10.set(r12)
            java.lang.ThreadLocal r13 = zzh
            java.lang.Object r14 = r13.get()
            java.lang.Long r14 = (java.lang.Long) r14
            long r15 = r14.longValue()
            r17 = 0
            long r19 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x026c }
            java.lang.Long r9 = java.lang.Long.valueOf(r19)     // Catch:{ all -> 0x026c }
            r13.set(r9)     // Catch:{ all -> 0x026c }
            com.google.android.gms.dynamite.DynamiteModule$VersionPolicy$IVersions r9 = zzi     // Catch:{ all -> 0x026c }
            com.google.android.gms.dynamite.DynamiteModule$VersionPolicy$SelectionResult r9 = r2.selectModule(r1, r3, r9)     // Catch:{ all -> 0x026c }
            java.lang.String r13 = "DynamiteModule"
            r19 = r0
            int r0 = r9.localVersion     // Catch:{ all -> 0x026c }
            r20 = r4
            int r4 = r9.remoteVersion     // Catch:{ all -> 0x026c }
            r21 = r11
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x008a }
            r11.<init>(r7)     // Catch:{ all -> 0x008a }
            r11.append(r3)     // Catch:{ all -> 0x008a }
            java.lang.String r7 = ":"
            r11.append(r7)     // Catch:{ all -> 0x008a }
            r11.append(r0)     // Catch:{ all -> 0x008a }
            java.lang.String r0 = " and remote module "
            r11.append(r0)     // Catch:{ all -> 0x008a }
            r11.append(r3)     // Catch:{ all -> 0x008a }
            java.lang.String r0 = ":"
            r11.append(r0)     // Catch:{ all -> 0x008a }
            r11.append(r4)     // Catch:{ all -> 0x008a }
            java.lang.String r0 = r11.toString()     // Catch:{ all -> 0x008a }
            android.util.Log.i(r13, r0)     // Catch:{ all -> 0x008a }
            int r0 = r9.selection     // Catch:{ all -> 0x008a }
            if (r0 == 0) goto L_0x0086
            r4 = -1
            if (r0 != r4) goto L_0x008f
            int r0 = r9.localVersion     // Catch:{ all -> 0x008a }
            if (r0 == 0) goto L_0x0086
            r0 = r4
            goto L_0x008f
        L_0x0086:
            r11 = r21
            goto L_0x0285
        L_0x008a:
            r0 = move-exception
            r11 = r21
            goto L_0x02b3
        L_0x008f:
            r7 = 1
            if (r0 != r7) goto L_0x0096
            int r11 = r9.remoteVersion     // Catch:{ all -> 0x008a }
            if (r11 == 0) goto L_0x0086
        L_0x0096:
            if (r0 != r4) goto L_0x009e
            com.google.android.gms.dynamite.DynamiteModule r0 = zzc(r8, r3)     // Catch:{ all -> 0x008a }
            goto L_0x0243
        L_0x009e:
            if (r0 != r7) goto L_0x026e
            r11 = 0
            int r0 = r9.remoteVersion     // Catch:{ LoadingException -> 0x0207 }
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r13 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r13)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            boolean r19 = zzf(r22)     // Catch:{ all -> 0x01ee }
            if (r19 == 0) goto L_0x01f0
            java.lang.Boolean r19 = zzb     // Catch:{ all -> 0x01ee }
            monitor-exit(r13)     // Catch:{ all -> 0x01ee }
            if (r19 == 0) goto L_0x01e5
            boolean r13 = r19.booleanValue()     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            r7 = 2
            if (r13 == 0) goto L_0x015d
            java.lang.String r5 = "DynamiteModule"
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            r13.<init>(r6)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            r13.append(r3)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            java.lang.String r6 = ", version >= "
            r13.append(r6)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            r13.append(r0)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            java.lang.String r6 = r13.toString()     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            android.util.Log.i(r5, r6)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r5 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r5)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            com.google.android.gms.dynamite.zzq r6 = zzl     // Catch:{ all -> 0x015a }
            monitor-exit(r5)     // Catch:{ all -> 0x015a }
            if (r6 == 0) goto L_0x0151
            java.lang.Object r5 = r10.get()     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            com.google.android.gms.dynamite.zzm r5 = (com.google.android.gms.dynamite.zzm) r5     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            if (r5 == 0) goto L_0x0148
            android.database.Cursor r10 = r5.zza     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            if (r10 == 0) goto L_0x0148
            android.content.Context r10 = r22.getApplicationContext()     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            android.database.Cursor r5 = r5.zza     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            r13 = 0
            com.google.android.gms.dynamic.ObjectWrapper.wrap(r13)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r13 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r13)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            int r4 = zze     // Catch:{ all -> 0x0145 }
            if (r4 < r7) goto L_0x00f8
            r7 = 1
            goto L_0x00f9
        L_0x00f8:
            r7 = r11
        L_0x00f9:
            monitor-exit(r13)     // Catch:{ all -> 0x0145 }
            if (r7 == 0) goto L_0x0119
            java.lang.String r4 = "DynamiteModule"
            java.lang.String r7 = "Dynamite loader version >= 2, using loadModule2NoCrashUtils"
            android.util.Log.v(r4, r7)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            com.google.android.gms.dynamic.IObjectWrapper r4 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r10)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            com.google.android.gms.dynamic.IObjectWrapper r5 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r5)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            com.google.android.gms.dynamic.IObjectWrapper r0 = r6.zzf(r4, r3, r0, r5)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            goto L_0x012c
        L_0x0110:
            r0 = move-exception
            goto L_0x01fb
        L_0x0113:
            r0 = move-exception
            goto L_0x0209
        L_0x0116:
            r0 = move-exception
            goto L_0x020a
        L_0x0119:
            java.lang.String r4 = "DynamiteModule"
            java.lang.String r7 = "Dynamite loader version < 2, falling back to loadModule2"
            android.util.Log.w(r4, r7)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            com.google.android.gms.dynamic.IObjectWrapper r4 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r10)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            com.google.android.gms.dynamic.IObjectWrapper r5 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r5)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            com.google.android.gms.dynamic.IObjectWrapper r0 = r6.zze(r4, r3, r0, r5)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
        L_0x012c:
            java.lang.Object r0 = com.google.android.gms.dynamic.ObjectWrapper.unwrap(r0)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            if (r0 == 0) goto L_0x013c
            com.google.android.gms.dynamite.DynamiteModule r4 = new com.google.android.gms.dynamite.DynamiteModule     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            r4.<init>(r0)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
        L_0x0139:
            r0 = r4
            goto L_0x0243
        L_0x013c:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r0 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            java.lang.String r4 = "Failed to get module context"
            r5 = 0
            r0.<init>(r4, r5)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            throw r0     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
        L_0x0145:
            r0 = move-exception
            monitor-exit(r13)     // Catch:{ all -> 0x0145 }
            throw r0     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
        L_0x0148:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r0 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            java.lang.String r4 = "No result cursor"
            r5 = 0
            r0.<init>(r4, r5)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            throw r0     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
        L_0x0151:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r0 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            java.lang.String r4 = "DynamiteLoaderV2 was not cached."
            r5 = 0
            r0.<init>(r4, r5)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            throw r0     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
        L_0x015a:
            r0 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x015a }
            throw r0     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
        L_0x015d:
            java.lang.String r4 = "DynamiteModule"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            r6.<init>(r5)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            r6.append(r3)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            java.lang.String r5 = ", version >= "
            r6.append(r5)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            r6.append(r0)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            java.lang.String r5 = r6.toString()     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            android.util.Log.i(r4, r5)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            com.google.android.gms.dynamite.zzp r4 = zzg(r22)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            if (r4 == 0) goto L_0x01dc
            int r5 = r4.zze()     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            r6 = 3
            if (r5 < r6) goto L_0x01a3
            java.lang.Object r5 = r10.get()     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            com.google.android.gms.dynamite.zzm r5 = (com.google.android.gms.dynamite.zzm) r5     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            if (r5 == 0) goto L_0x019a
            com.google.android.gms.dynamic.IObjectWrapper r6 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r22)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            android.database.Cursor r5 = r5.zza     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            com.google.android.gms.dynamic.IObjectWrapper r5 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r5)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            com.google.android.gms.dynamic.IObjectWrapper r0 = r4.zzi(r6, r3, r0, r5)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            goto L_0x01c4
        L_0x019a:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r0 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            java.lang.String r4 = "No cached result cursor holder"
            r5 = 0
            r0.<init>(r4, r5)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            throw r0     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
        L_0x01a3:
            if (r5 != r7) goto L_0x01b5
            java.lang.String r5 = "DynamiteModule"
            java.lang.String r6 = "IDynamite loader version = 2"
            android.util.Log.w(r5, r6)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            com.google.android.gms.dynamic.IObjectWrapper r5 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r22)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            com.google.android.gms.dynamic.IObjectWrapper r0 = r4.zzj(r5, r3, r0)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            goto L_0x01c4
        L_0x01b5:
            java.lang.String r5 = "DynamiteModule"
            java.lang.String r6 = "Dynamite loader version < 2, falling back to createModuleContext"
            android.util.Log.w(r5, r6)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            com.google.android.gms.dynamic.IObjectWrapper r5 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r22)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            com.google.android.gms.dynamic.IObjectWrapper r0 = r4.zzh(r5, r3, r0)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
        L_0x01c4:
            java.lang.Object r0 = com.google.android.gms.dynamic.ObjectWrapper.unwrap(r0)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            if (r0 == 0) goto L_0x01d3
            com.google.android.gms.dynamite.DynamiteModule r4 = new com.google.android.gms.dynamite.DynamiteModule     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            r4.<init>(r0)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            goto L_0x0139
        L_0x01d3:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r0 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            java.lang.String r4 = "Failed to load remote module."
            r5 = 0
            r0.<init>(r4, r5)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            throw r0     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
        L_0x01dc:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r0 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            java.lang.String r4 = "Failed to create IDynamiteLoader."
            r5 = 0
            r0.<init>(r4, r5)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            throw r0     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
        L_0x01e5:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r0 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            java.lang.String r4 = "Failed to determine which loading route to use."
            r5 = 0
            r0.<init>(r4, r5)     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
            throw r0     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
        L_0x01ee:
            r0 = move-exception
            goto L_0x01f9
        L_0x01f0:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r0 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ all -> 0x01ee }
            java.lang.String r4 = "Remote loading disabled"
            r5 = 0
            r0.<init>(r4, r5)     // Catch:{ all -> 0x01ee }
            throw r0     // Catch:{ all -> 0x01ee }
        L_0x01f9:
            monitor-exit(r13)     // Catch:{ all -> 0x01ee }
            throw r0     // Catch:{ RemoteException -> 0x0116, LoadingException -> 0x0113, all -> 0x0110 }
        L_0x01fb:
            com.google.android.gms.common.util.CrashUtils.addDynamiteErrorToDropBox(r1, r0)     // Catch:{ LoadingException -> 0x0207 }
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r4 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ LoadingException -> 0x0207 }
            java.lang.String r5 = "Failed to load remote module."
            r6 = 0
            r4.<init>(r5, r0, r6)     // Catch:{ LoadingException -> 0x0207 }
            throw r4     // Catch:{ LoadingException -> 0x0207 }
        L_0x0207:
            r0 = move-exception
            goto L_0x0213
        L_0x0209:
            throw r0     // Catch:{ LoadingException -> 0x0207 }
        L_0x020a:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r4 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ LoadingException -> 0x0207 }
            java.lang.String r5 = "Failed to load remote module."
            r6 = 0
            r4.<init>(r5, r0, r6)     // Catch:{ LoadingException -> 0x0207 }
            throw r4     // Catch:{ LoadingException -> 0x0207 }
        L_0x0213:
            java.lang.String r4 = "DynamiteModule"
            java.lang.String r5 = r0.getMessage()     // Catch:{ all -> 0x008a }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x008a }
            r6.<init>()     // Catch:{ all -> 0x008a }
            java.lang.String r7 = "Failed to load remote module: "
            r6.append(r7)     // Catch:{ all -> 0x008a }
            r6.append(r5)     // Catch:{ all -> 0x008a }
            java.lang.String r5 = r6.toString()     // Catch:{ all -> 0x008a }
            android.util.Log.w(r4, r5)     // Catch:{ all -> 0x008a }
            int r4 = r9.localVersion     // Catch:{ all -> 0x008a }
            if (r4 == 0) goto L_0x0261
            com.google.android.gms.dynamite.zzn r5 = new com.google.android.gms.dynamite.zzn     // Catch:{ all -> 0x008a }
            r5.<init>(r4, r11)     // Catch:{ all -> 0x008a }
            com.google.android.gms.dynamite.DynamiteModule$VersionPolicy$SelectionResult r1 = r2.selectModule(r1, r3, r5)     // Catch:{ all -> 0x008a }
            int r1 = r1.selection     // Catch:{ all -> 0x008a }
            r2 = -1
            if (r1 != r2) goto L_0x0261
            com.google.android.gms.dynamite.DynamiteModule r0 = zzc(r8, r3)     // Catch:{ all -> 0x008a }
        L_0x0243:
            int r1 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r1 != 0) goto L_0x024d
            java.lang.ThreadLocal r1 = zzh
            r1.remove()
            goto L_0x0252
        L_0x024d:
            java.lang.ThreadLocal r1 = zzh
            r1.set(r14)
        L_0x0252:
            android.database.Cursor r1 = r12.zza
            if (r1 == 0) goto L_0x0259
            r1.close()
        L_0x0259:
            java.lang.ThreadLocal r1 = zzg
            r11 = r21
            r1.set(r11)
            return r0
        L_0x0261:
            r11 = r21
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r1 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ all -> 0x026c }
            java.lang.String r2 = "Remote load failed. No local fallback found."
            r3 = 0
            r1.<init>(r2, r0, r3)     // Catch:{ all -> 0x026c }
            throw r1     // Catch:{ all -> 0x026c }
        L_0x026c:
            r0 = move-exception
            goto L_0x02b3
        L_0x026e:
            r11 = r21
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r1 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ all -> 0x026c }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x026c }
            r3 = r20
            r2.<init>(r3)     // Catch:{ all -> 0x026c }
            r2.append(r0)     // Catch:{ all -> 0x026c }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x026c }
            r2 = 0
            r1.<init>(r0, r2)     // Catch:{ all -> 0x026c }
            throw r1     // Catch:{ all -> 0x026c }
        L_0x0285:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r0 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ all -> 0x026c }
            int r1 = r9.localVersion     // Catch:{ all -> 0x026c }
            int r2 = r9.remoteVersion     // Catch:{ all -> 0x026c }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x026c }
            r5 = r19
            r4.<init>(r5)     // Catch:{ all -> 0x026c }
            r4.append(r3)     // Catch:{ all -> 0x026c }
            java.lang.String r3 = " found. Local version is "
            r4.append(r3)     // Catch:{ all -> 0x026c }
            r4.append(r1)     // Catch:{ all -> 0x026c }
            java.lang.String r1 = " and remote version is "
            r4.append(r1)     // Catch:{ all -> 0x026c }
            r4.append(r2)     // Catch:{ all -> 0x026c }
            java.lang.String r1 = "."
            r4.append(r1)     // Catch:{ all -> 0x026c }
            java.lang.String r1 = r4.toString()     // Catch:{ all -> 0x026c }
            r2 = 0
            r0.<init>(r1, r2)     // Catch:{ all -> 0x026c }
            throw r0     // Catch:{ all -> 0x026c }
        L_0x02b3:
            int r1 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r1 != 0) goto L_0x02bd
            java.lang.ThreadLocal r1 = zzh
            r1.remove()
            goto L_0x02c2
        L_0x02bd:
            java.lang.ThreadLocal r1 = zzh
            r1.set(r14)
        L_0x02c2:
            android.database.Cursor r1 = r12.zza
            if (r1 == 0) goto L_0x02c9
            r1.close()
        L_0x02c9:
            java.lang.ThreadLocal r1 = zzg
            r1.set(r11)
            throw r0
        L_0x02cf:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r0 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException
            java.lang.String r1 = "null application Context"
            r2 = 0
            r0.<init>(r1, r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.load(android.content.Context, com.google.android.gms.dynamite.DynamiteModule$VersionPolicy, java.lang.String):com.google.android.gms.dynamite.DynamiteModule");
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
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:52:0x00a0=Splitter:B:52:0x00a0, B:33:0x005c=Splitter:B:33:0x005c, B:18:0x003e=Splitter:B:18:0x003e} */
    public static int zza(@androidx.annotation.NonNull android.content.Context r10, @androidx.annotation.NonNull java.lang.String r11, boolean r12) {
        /*
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r0 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r0)     // Catch:{ all -> 0x00e9 }
            java.lang.Boolean r1 = zzb     // Catch:{ all -> 0x004b }
            r2 = 0
            r3 = 0
            if (r1 != 0) goto L_0x00dd
            android.content.Context r1 = r10.getApplicationContext()     // Catch:{ ClassNotFoundException -> 0x00be, IllegalAccessException -> 0x00bc, NoSuchFieldException -> 0x00ba }
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch:{ ClassNotFoundException -> 0x00be, IllegalAccessException -> 0x00bc, NoSuchFieldException -> 0x00ba }
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader> r4 = com.google.android.gms.dynamite.DynamiteModule.DynamiteLoaderClassLoader.class
            java.lang.String r4 = r4.getName()     // Catch:{ ClassNotFoundException -> 0x00be, IllegalAccessException -> 0x00bc, NoSuchFieldException -> 0x00ba }
            java.lang.Class r1 = r1.loadClass(r4)     // Catch:{ ClassNotFoundException -> 0x00be, IllegalAccessException -> 0x00bc, NoSuchFieldException -> 0x00ba }
            java.lang.String r4 = "sClassLoader"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r4)     // Catch:{ ClassNotFoundException -> 0x00be, IllegalAccessException -> 0x00bc, NoSuchFieldException -> 0x00ba }
            java.lang.Class r4 = r1.getDeclaringClass()     // Catch:{ ClassNotFoundException -> 0x00be, IllegalAccessException -> 0x00bc, NoSuchFieldException -> 0x00ba }
            monitor-enter(r4)     // Catch:{ ClassNotFoundException -> 0x00be, IllegalAccessException -> 0x00bc, NoSuchFieldException -> 0x00ba }
            java.lang.Object r5 = r1.get(r2)     // Catch:{ all -> 0x0036 }
            java.lang.ClassLoader r5 = (java.lang.ClassLoader) r5     // Catch:{ all -> 0x0036 }
            java.lang.ClassLoader r6 = java.lang.ClassLoader.getSystemClassLoader()     // Catch:{ all -> 0x0036 }
            if (r5 != r6) goto L_0x0039
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0036 }
            goto L_0x00b6
        L_0x0036:
            r1 = move-exception
            goto L_0x00b8
        L_0x0039:
            if (r5 == 0) goto L_0x0042
            zzd(r5)     // Catch:{ LoadingException -> 0x003e }
        L_0x003e:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x0036 }
            goto L_0x00b6
        L_0x0042:
            boolean r5 = zzf(r10)     // Catch:{ all -> 0x0036 }
            if (r5 != 0) goto L_0x004e
            monitor-exit(r4)     // Catch:{ all -> 0x0036 }
            monitor-exit(r0)     // Catch:{ all -> 0x004b }
            return r3
        L_0x004b:
            r11 = move-exception
            goto L_0x01cb
        L_0x004e:
            boolean r5 = zzd     // Catch:{ all -> 0x0036 }
            if (r5 != 0) goto L_0x00ad
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x0036 }
            boolean r6 = r5.equals(r2)     // Catch:{ all -> 0x0036 }
            if (r6 == 0) goto L_0x005b
            goto L_0x00ad
        L_0x005b:
            r6 = 1
            int r6 = zzb(r10, r11, r12, r6)     // Catch:{ LoadingException -> 0x00a3 }
            java.lang.String r7 = zzc     // Catch:{ LoadingException -> 0x00a3 }
            if (r7 == 0) goto L_0x00a0
            boolean r7 = r7.isEmpty()     // Catch:{ LoadingException -> 0x00a3 }
            if (r7 == 0) goto L_0x006b
            goto L_0x00a0
        L_0x006b:
            java.lang.ClassLoader r7 = com.google.android.gms.dynamite.zzb.zza()     // Catch:{ LoadingException -> 0x00a3 }
            if (r7 == 0) goto L_0x0072
            goto L_0x0095
        L_0x0072:
            int r7 = android.os.Build.VERSION.SDK_INT     // Catch:{ LoadingException -> 0x00a3 }
            r8 = 29
            if (r7 < r8) goto L_0x0087
            dalvik.system.DelegateLastClassLoader r7 = new dalvik.system.DelegateLastClassLoader     // Catch:{ LoadingException -> 0x00a3 }
            java.lang.String r8 = zzc     // Catch:{ LoadingException -> 0x00a3 }
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r8)     // Catch:{ LoadingException -> 0x00a3 }
            java.lang.ClassLoader r9 = java.lang.ClassLoader.getSystemClassLoader()     // Catch:{ LoadingException -> 0x00a3 }
            r7.<init>(r8, r9)     // Catch:{ LoadingException -> 0x00a3 }
            goto L_0x0095
        L_0x0087:
            com.google.android.gms.dynamite.zzc r7 = new com.google.android.gms.dynamite.zzc     // Catch:{ LoadingException -> 0x00a3 }
            java.lang.String r8 = zzc     // Catch:{ LoadingException -> 0x00a3 }
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r8)     // Catch:{ LoadingException -> 0x00a3 }
            java.lang.ClassLoader r9 = java.lang.ClassLoader.getSystemClassLoader()     // Catch:{ LoadingException -> 0x00a3 }
            r7.<init>(r8, r9)     // Catch:{ LoadingException -> 0x00a3 }
        L_0x0095:
            zzd(r7)     // Catch:{ LoadingException -> 0x00a3 }
            r1.set(r2, r7)     // Catch:{ LoadingException -> 0x00a3 }
            zzb = r5     // Catch:{ LoadingException -> 0x00a3 }
            monitor-exit(r4)     // Catch:{ all -> 0x0036 }
            monitor-exit(r0)     // Catch:{ all -> 0x004b }
            return r6
        L_0x00a0:
            monitor-exit(r4)     // Catch:{ all -> 0x0036 }
            monitor-exit(r0)     // Catch:{ all -> 0x004b }
            return r6
        L_0x00a3:
            java.lang.ClassLoader r5 = java.lang.ClassLoader.getSystemClassLoader()     // Catch:{ all -> 0x0036 }
            r1.set(r2, r5)     // Catch:{ all -> 0x0036 }
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0036 }
            goto L_0x00b6
        L_0x00ad:
            java.lang.ClassLoader r5 = java.lang.ClassLoader.getSystemClassLoader()     // Catch:{ all -> 0x0036 }
            r1.set(r2, r5)     // Catch:{ all -> 0x0036 }
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0036 }
        L_0x00b6:
            monitor-exit(r4)     // Catch:{ all -> 0x0036 }
            goto L_0x00db
        L_0x00b8:
            monitor-exit(r4)     // Catch:{ all -> 0x0036 }
            throw r1     // Catch:{ ClassNotFoundException -> 0x00be, IllegalAccessException -> 0x00bc, NoSuchFieldException -> 0x00ba }
        L_0x00ba:
            r1 = move-exception
            goto L_0x00bf
        L_0x00bc:
            r1 = move-exception
            goto L_0x00bf
        L_0x00be:
            r1 = move-exception
        L_0x00bf:
            java.lang.String r4 = "DynamiteModule"
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x004b }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x004b }
            r5.<init>()     // Catch:{ all -> 0x004b }
            java.lang.String r6 = "Failed to load module via V2: "
            r5.append(r6)     // Catch:{ all -> 0x004b }
            r5.append(r1)     // Catch:{ all -> 0x004b }
            java.lang.String r1 = r5.toString()     // Catch:{ all -> 0x004b }
            android.util.Log.w(r4, r1)     // Catch:{ all -> 0x004b }
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x004b }
        L_0x00db:
            zzb = r1     // Catch:{ all -> 0x004b }
        L_0x00dd:
            monitor-exit(r0)     // Catch:{ all -> 0x004b }
            boolean r0 = r1.booleanValue()     // Catch:{ all -> 0x00e9 }
            if (r0 == 0) goto L_0x0108
            int r10 = zzb(r10, r11, r12, r3)     // Catch:{ LoadingException -> 0x00ec }
            return r10
        L_0x00e9:
            r11 = move-exception
            goto L_0x01cd
        L_0x00ec:
            r11 = move-exception
            java.lang.String r12 = "DynamiteModule"
            java.lang.String r11 = r11.getMessage()     // Catch:{ all -> 0x00e9 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e9 }
            r0.<init>()     // Catch:{ all -> 0x00e9 }
            java.lang.String r1 = "Failed to retrieve remote module version: "
            r0.append(r1)     // Catch:{ all -> 0x00e9 }
            r0.append(r11)     // Catch:{ all -> 0x00e9 }
            java.lang.String r11 = r0.toString()     // Catch:{ all -> 0x00e9 }
            android.util.Log.w(r12, r11)     // Catch:{ all -> 0x00e9 }
            return r3
        L_0x0108:
            com.google.android.gms.dynamite.zzp r4 = zzg(r10)     // Catch:{ all -> 0x00e9 }
            if (r4 != 0) goto L_0x0110
            goto L_0x01c2
        L_0x0110:
            int r0 = r4.zze()     // Catch:{ RemoteException -> 0x012b }
            r1 = 3
            if (r0 < r1) goto L_0x017d
            java.lang.ThreadLocal r0 = zzg     // Catch:{ RemoteException -> 0x012b }
            java.lang.Object r0 = r0.get()     // Catch:{ RemoteException -> 0x012b }
            com.google.android.gms.dynamite.zzm r0 = (com.google.android.gms.dynamite.zzm) r0     // Catch:{ RemoteException -> 0x012b }
            if (r0 == 0) goto L_0x012e
            android.database.Cursor r0 = r0.zza     // Catch:{ RemoteException -> 0x012b }
            if (r0 == 0) goto L_0x012e
            int r3 = r0.getInt(r3)     // Catch:{ RemoteException -> 0x012b }
            goto L_0x01c2
        L_0x012b:
            r11 = move-exception
            goto L_0x01a2
        L_0x012e:
            com.google.android.gms.dynamic.IObjectWrapper r5 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r10)     // Catch:{ RemoteException -> 0x012b }
            java.lang.ThreadLocal r0 = zzh     // Catch:{ RemoteException -> 0x012b }
            java.lang.Object r0 = r0.get()     // Catch:{ RemoteException -> 0x012b }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ RemoteException -> 0x012b }
            long r8 = r0.longValue()     // Catch:{ RemoteException -> 0x012b }
            r6 = r11
            r7 = r12
            com.google.android.gms.dynamic.IObjectWrapper r11 = r4.zzk(r5, r6, r7, r8)     // Catch:{ RemoteException -> 0x012b }
            java.lang.Object r11 = com.google.android.gms.dynamic.ObjectWrapper.unwrap(r11)     // Catch:{ RemoteException -> 0x012b }
            android.database.Cursor r11 = (android.database.Cursor) r11     // Catch:{ RemoteException -> 0x012b }
            if (r11 == 0) goto L_0x016c
            boolean r12 = r11.moveToFirst()     // Catch:{ RemoteException -> 0x0162, all -> 0x0160 }
            if (r12 != 0) goto L_0x0153
            goto L_0x016c
        L_0x0153:
            int r12 = r11.getInt(r3)     // Catch:{ RemoteException -> 0x0162, all -> 0x0160 }
            if (r12 <= 0) goto L_0x0164
            boolean r0 = zze(r11)     // Catch:{ RemoteException -> 0x0162, all -> 0x0160 }
            if (r0 == 0) goto L_0x0164
            goto L_0x0165
        L_0x0160:
            r12 = move-exception
            goto L_0x0179
        L_0x0162:
            r12 = move-exception
            goto L_0x017b
        L_0x0164:
            r2 = r11
        L_0x0165:
            if (r2 == 0) goto L_0x016a
            r2.close()     // Catch:{ all -> 0x00e9 }
        L_0x016a:
            r3 = r12
            goto L_0x01c2
        L_0x016c:
            java.lang.String r12 = "DynamiteModule"
            java.lang.String r0 = "Failed to retrieve remote module version."
            android.util.Log.w(r12, r0)     // Catch:{ RemoteException -> 0x0162, all -> 0x0160 }
            if (r11 == 0) goto L_0x01c2
            r11.close()     // Catch:{ all -> 0x00e9 }
            goto L_0x01c2
        L_0x0179:
            r2 = r11
            goto L_0x01c5
        L_0x017b:
            r2 = r11
            goto L_0x01a3
        L_0x017d:
            r1 = 2
            if (r0 != r1) goto L_0x0190
            java.lang.String r0 = "DynamiteModule"
            java.lang.String r1 = "IDynamite loader version = 2, no high precision latency measurement."
            android.util.Log.w(r0, r1)     // Catch:{ RemoteException -> 0x012b }
            com.google.android.gms.dynamic.IObjectWrapper r0 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r10)     // Catch:{ RemoteException -> 0x012b }
            int r3 = r4.zzg(r0, r11, r12)     // Catch:{ RemoteException -> 0x012b }
            goto L_0x01c2
        L_0x0190:
            java.lang.String r0 = "DynamiteModule"
            java.lang.String r1 = "IDynamite loader version < 2, falling back to getModuleVersion2"
            android.util.Log.w(r0, r1)     // Catch:{ RemoteException -> 0x012b }
            com.google.android.gms.dynamic.IObjectWrapper r0 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r10)     // Catch:{ RemoteException -> 0x012b }
            int r3 = r4.zzf(r0, r11, r12)     // Catch:{ RemoteException -> 0x012b }
            goto L_0x01c2
        L_0x01a0:
            r12 = r11
            goto L_0x01c5
        L_0x01a2:
            r12 = r11
        L_0x01a3:
            java.lang.String r11 = "DynamiteModule"
            java.lang.String r12 = r12.getMessage()     // Catch:{ all -> 0x01c3 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x01c3 }
            r0.<init>()     // Catch:{ all -> 0x01c3 }
            java.lang.String r1 = "Failed to retrieve remote module version: "
            r0.append(r1)     // Catch:{ all -> 0x01c3 }
            r0.append(r12)     // Catch:{ all -> 0x01c3 }
            java.lang.String r12 = r0.toString()     // Catch:{ all -> 0x01c3 }
            android.util.Log.w(r11, r12)     // Catch:{ all -> 0x01c3 }
            if (r2 == 0) goto L_0x01c2
            r2.close()     // Catch:{ all -> 0x00e9 }
        L_0x01c2:
            return r3
        L_0x01c3:
            r11 = move-exception
            goto L_0x01a0
        L_0x01c5:
            if (r2 == 0) goto L_0x01ca
            r2.close()     // Catch:{ all -> 0x00e9 }
        L_0x01ca:
            throw r12     // Catch:{ all -> 0x00e9 }
        L_0x01cb:
            monitor-exit(r0)     // Catch:{ all -> 0x004b }
            throw r11     // Catch:{ all -> 0x00e9 }
        L_0x01cd:
            com.google.android.gms.common.util.CrashUtils.addDynamiteErrorToDropBox(r10, r11)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.zza(android.content.Context, java.lang.String, boolean):int");
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0056 */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x0177  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00e8 A[SYNTHETIC, Splitter:B:60:0x00e8] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static int zzb(android.content.Context r12, java.lang.String r13, boolean r14, boolean r15) throws com.google.android.gms.dynamite.DynamiteModule.LoadingException {
        /*
            r0 = 0
            java.lang.ThreadLocal r1 = zzh     // Catch:{ Exception -> 0x005d, all -> 0x005a }
            java.lang.Object r1 = r1.get()     // Catch:{ Exception -> 0x005d, all -> 0x005a }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ Exception -> 0x005d, all -> 0x005a }
            long r1 = r1.longValue()     // Catch:{ Exception -> 0x005d, all -> 0x005a }
            java.lang.String r3 = "api_force_staging"
            java.lang.String r4 = "api"
            r5 = 1
            if (r5 == r14) goto L_0x0015
            r3 = r4
        L_0x0015:
            android.net.Uri$Builder r14 = new android.net.Uri$Builder     // Catch:{ Exception -> 0x005d, all -> 0x005a }
            r14.<init>()     // Catch:{ Exception -> 0x005d, all -> 0x005a }
            java.lang.String r4 = "content"
            android.net.Uri$Builder r14 = r14.scheme(r4)     // Catch:{ Exception -> 0x005d, all -> 0x005a }
            java.lang.String r4 = "com.google.android.gms.chimera"
            android.net.Uri$Builder r14 = r14.authority(r4)     // Catch:{ Exception -> 0x005d, all -> 0x005a }
            android.net.Uri$Builder r14 = r14.path(r3)     // Catch:{ Exception -> 0x005d, all -> 0x005a }
            android.net.Uri$Builder r13 = r14.appendPath(r13)     // Catch:{ Exception -> 0x005d, all -> 0x005a }
            java.lang.String r14 = "requestStartUptime"
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch:{ Exception -> 0x005d, all -> 0x005a }
            android.net.Uri$Builder r13 = r13.appendQueryParameter(r14, r1)     // Catch:{ Exception -> 0x005d, all -> 0x005a }
            android.net.Uri r7 = r13.build()     // Catch:{ Exception -> 0x005d, all -> 0x005a }
            android.content.ContentResolver r12 = r12.getContentResolver()     // Catch:{ Exception -> 0x005d, all -> 0x005a }
            android.content.ContentProviderClient r12 = r12.acquireUnstableContentProviderClient(r7)     // Catch:{ Exception -> 0x005d, all -> 0x005a }
            r13 = 2
            r14 = 0
            if (r12 != 0) goto L_0x004b
        L_0x0048:
            r4 = r0
            goto L_0x00e6
        L_0x004b:
            r10 = 0
            r11 = 0
            r8 = 0
            r9 = 0
            r6 = r12
            android.database.Cursor r1 = r6.query(r7, r8, r9, r10, r11)     // Catch:{ RemoteException -> 0x0056, all -> 0x00d7 }
            if (r1 != 0) goto L_0x0060
        L_0x0056:
            r12.release()     // Catch:{ Exception -> 0x005d, all -> 0x005a }
            goto L_0x0048
        L_0x005a:
            r12 = move-exception
            goto L_0x0175
        L_0x005d:
            r12 = move-exception
            goto L_0x0154
        L_0x0060:
            int r2 = r1.getCount()     // Catch:{ all -> 0x0096 }
            int r3 = r1.getColumnCount()     // Catch:{ all -> 0x0096 }
            android.database.MatrixCursor r4 = new android.database.MatrixCursor     // Catch:{ all -> 0x0096 }
            java.lang.String[] r6 = r1.getColumnNames()     // Catch:{ all -> 0x0096 }
            r4.<init>(r6, r2)     // Catch:{ all -> 0x0096 }
            r6 = r14
        L_0x0072:
            if (r6 >= r2) goto L_0x00d0
            boolean r7 = r1.moveToPosition(r6)     // Catch:{ all -> 0x0096 }
            if (r7 == 0) goto L_0x00c8
            java.lang.Object[] r7 = new java.lang.Object[r3]     // Catch:{ all -> 0x0096 }
            r8 = r14
        L_0x007d:
            if (r8 >= r3) goto L_0x00c2
            int r9 = r1.getType(r8)     // Catch:{ all -> 0x0096 }
            if (r9 == 0) goto L_0x00bd
            if (r9 == r5) goto L_0x00b2
            if (r9 == r13) goto L_0x00a7
            r10 = 3
            if (r9 == r10) goto L_0x00a0
            r10 = 4
            if (r9 != r10) goto L_0x0098
            byte[] r9 = r1.getBlob(r8)     // Catch:{ all -> 0x0096 }
            r7[r8] = r9     // Catch:{ all -> 0x0096 }
            goto L_0x00bf
        L_0x0096:
            r2 = move-exception
            goto L_0x00d9
        L_0x0098:
            android.os.RemoteException r2 = new android.os.RemoteException     // Catch:{ all -> 0x0096 }
            java.lang.String r3 = "Unknown column type"
            r2.<init>(r3)     // Catch:{ all -> 0x0096 }
            throw r2     // Catch:{ all -> 0x0096 }
        L_0x00a0:
            java.lang.String r9 = r1.getString(r8)     // Catch:{ all -> 0x0096 }
            r7[r8] = r9     // Catch:{ all -> 0x0096 }
            goto L_0x00bf
        L_0x00a7:
            double r9 = r1.getDouble(r8)     // Catch:{ all -> 0x0096 }
            java.lang.Double r9 = java.lang.Double.valueOf(r9)     // Catch:{ all -> 0x0096 }
            r7[r8] = r9     // Catch:{ all -> 0x0096 }
            goto L_0x00bf
        L_0x00b2:
            long r9 = r1.getLong(r8)     // Catch:{ all -> 0x0096 }
            java.lang.Long r9 = java.lang.Long.valueOf(r9)     // Catch:{ all -> 0x0096 }
            r7[r8] = r9     // Catch:{ all -> 0x0096 }
            goto L_0x00bf
        L_0x00bd:
            r7[r8] = r0     // Catch:{ all -> 0x0096 }
        L_0x00bf:
            int r8 = r8 + 1
            goto L_0x007d
        L_0x00c2:
            r4.addRow(r7)     // Catch:{ all -> 0x0096 }
            int r6 = r6 + 1
            goto L_0x0072
        L_0x00c8:
            android.os.RemoteException r2 = new android.os.RemoteException     // Catch:{ all -> 0x0096 }
            java.lang.String r3 = "Cursor read incomplete (ContentProvider dead?)"
            r2.<init>(r3)     // Catch:{ all -> 0x0096 }
            throw r2     // Catch:{ all -> 0x0096 }
        L_0x00d0:
            r1.close()     // Catch:{ RemoteException -> 0x0056, all -> 0x00d7 }
            r12.release()     // Catch:{ Exception -> 0x005d, all -> 0x005a }
            goto L_0x00e6
        L_0x00d7:
            r13 = move-exception
            goto L_0x00e2
        L_0x00d9:
            r1.close()     // Catch:{ all -> 0x00dd }
            goto L_0x00e1
        L_0x00dd:
            r1 = move-exception
            r2.addSuppressed(r1)     // Catch:{ RemoteException -> 0x0056, all -> 0x00d7 }
        L_0x00e1:
            throw r2     // Catch:{ RemoteException -> 0x0056, all -> 0x00d7 }
        L_0x00e2:
            r12.release()     // Catch:{ Exception -> 0x005d, all -> 0x005a }
            throw r13     // Catch:{ Exception -> 0x005d, all -> 0x005a }
        L_0x00e6:
            if (r4 == 0) goto L_0x0145
            boolean r12 = r4.moveToFirst()     // Catch:{ Exception -> 0x013b }
            if (r12 == 0) goto L_0x0145
            int r12 = r4.getInt(r14)     // Catch:{ Exception -> 0x013b }
            if (r12 <= 0) goto L_0x012c
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r1 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r1)     // Catch:{ Exception -> 0x013b }
            java.lang.String r13 = r4.getString(r13)     // Catch:{ all -> 0x010c }
            zzc = r13     // Catch:{ all -> 0x010c }
            java.lang.String r13 = "loaderVersion"
            int r13 = r4.getColumnIndex(r13)     // Catch:{ all -> 0x010c }
            if (r13 < 0) goto L_0x010e
            int r13 = r4.getInt(r13)     // Catch:{ all -> 0x010c }
            zze = r13     // Catch:{ all -> 0x010c }
            goto L_0x010e
        L_0x010c:
            r12 = move-exception
            goto L_0x012a
        L_0x010e:
            java.lang.String r13 = "disableStandaloneDynamiteLoader2"
            int r13 = r4.getColumnIndex(r13)     // Catch:{ all -> 0x010c }
            if (r13 < 0) goto L_0x0121
            int r13 = r4.getInt(r13)     // Catch:{ all -> 0x010c }
            if (r13 == 0) goto L_0x011d
            goto L_0x011e
        L_0x011d:
            r5 = r14
        L_0x011e:
            zzd = r5     // Catch:{ all -> 0x010c }
            r14 = r5
        L_0x0121:
            monitor-exit(r1)     // Catch:{ all -> 0x010c }
            boolean r13 = zze(r4)     // Catch:{ Exception -> 0x013b }
            if (r13 == 0) goto L_0x012c
            r4 = r0
            goto L_0x012c
        L_0x012a:
            monitor-exit(r1)     // Catch:{ all -> 0x010c }
            throw r12     // Catch:{ Exception -> 0x013b }
        L_0x012c:
            if (r15 == 0) goto L_0x013f
            if (r14 != 0) goto L_0x0131
            goto L_0x013f
        L_0x0131:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r12 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ Exception -> 0x013b }
            java.lang.String r13 = "forcing fallback to container DynamiteLoader impl"
            r12.<init>(r13, r0)     // Catch:{ Exception -> 0x013b }
            throw r12     // Catch:{ Exception -> 0x013b }
        L_0x0139:
            r12 = move-exception
            goto L_0x013d
        L_0x013b:
            r12 = move-exception
            goto L_0x0155
        L_0x013d:
            r0 = r4
            goto L_0x0175
        L_0x013f:
            if (r4 == 0) goto L_0x0144
            r4.close()
        L_0x0144:
            return r12
        L_0x0145:
            java.lang.String r12 = "DynamiteModule"
            java.lang.String r13 = "Failed to retrieve remote module version."
            android.util.Log.w(r12, r13)     // Catch:{ Exception -> 0x013b }
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r12 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ Exception -> 0x013b }
            java.lang.String r13 = "Failed to connect to dynamite module ContentResolver."
            r12.<init>(r13, r0)     // Catch:{ Exception -> 0x013b }
            throw r12     // Catch:{ Exception -> 0x013b }
        L_0x0154:
            r4 = r0
        L_0x0155:
            boolean r13 = r12 instanceof com.google.android.gms.dynamite.DynamiteModule.LoadingException     // Catch:{ all -> 0x0139 }
            if (r13 == 0) goto L_0x015a
            throw r12     // Catch:{ all -> 0x0139 }
        L_0x015a:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r13 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ all -> 0x0139 }
            java.lang.String r14 = r12.getMessage()     // Catch:{ all -> 0x0139 }
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ all -> 0x0139 }
            r15.<init>()     // Catch:{ all -> 0x0139 }
            java.lang.String r1 = "V2 version check failed: "
            r15.append(r1)     // Catch:{ all -> 0x0139 }
            r15.append(r14)     // Catch:{ all -> 0x0139 }
            java.lang.String r14 = r15.toString()     // Catch:{ all -> 0x0139 }
            r13.<init>(r14, r12, r0)     // Catch:{ all -> 0x0139 }
            throw r13     // Catch:{ all -> 0x0139 }
        L_0x0175:
            if (r0 == 0) goto L_0x017a
            r0.close()
        L_0x017a:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.zzb(android.content.Context, java.lang.String, boolean, boolean):int");
    }

    private static DynamiteModule zzc(Context context, String str) {
        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
        return new DynamiteModule(context);
    }

    private static void zzd(ClassLoader classLoader) throws LoadingException {
        zzq zzq;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor((Class[]) null).newInstance((Object[]) null);
            if (iBinder == null) {
                zzq = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                zzq = queryLocalInterface instanceof zzq ? (zzq) queryLocalInterface : new zzq(iBinder);
            }
            zzl = zzq;
        } catch (ClassNotFoundException e) {
            e = e;
            throw new LoadingException("Failed to instantiate dynamite loader", e, (zzo) null);
        } catch (IllegalAccessException e2) {
            e = e2;
            throw new LoadingException("Failed to instantiate dynamite loader", e, (zzo) null);
        } catch (InstantiationException e3) {
            e = e3;
            throw new LoadingException("Failed to instantiate dynamite loader", e, (zzo) null);
        } catch (InvocationTargetException e4) {
            e = e4;
            throw new LoadingException("Failed to instantiate dynamite loader", e, (zzo) null);
        } catch (NoSuchMethodException e5) {
            e = e5;
            throw new LoadingException("Failed to instantiate dynamite loader", e, (zzo) null);
        }
    }

    private static boolean zze(Cursor cursor) {
        zzm zzm = (zzm) zzg.get();
        if (zzm == null || zzm.zza != null) {
            return false;
        }
        zzm.zza = cursor;
        return true;
    }

    private static boolean zzf(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals((Object) null) || bool.equals(zzf)) {
            return true;
        }
        boolean z = false;
        if (zzf == null) {
            ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", true != PlatformVersion.isAtLeastQ() ? 0 : 268435456);
            if (GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context, 10000000) == 0 && resolveContentProvider != null && "com.google.android.gms".equals(resolveContentProvider.packageName)) {
                z = true;
            }
            zzf = Boolean.valueOf(z);
            if (z && (applicationInfo = resolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                zzd = true;
            }
        }
        if (!z) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z;
    }

    private static zzp zzg(Context context) {
        zzp zzp;
        synchronized (DynamiteModule.class) {
            zzp zzp2 = zzk;
            if (zzp2 != null) {
                return zzp2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    zzp = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    zzp = queryLocalInterface instanceof zzp ? (zzp) queryLocalInterface : new zzp(iBinder);
                }
                if (zzp != null) {
                    zzk = zzp;
                    return zzp;
                }
            } catch (Exception e) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e.getMessage());
            }
        }
        return null;
    }

    @NonNull
    @KeepForSdk
    public Context getModuleContext() {
        return this.zzj;
    }

    @NonNull
    @KeepForSdk
    public IBinder instantiate(@NonNull String str) throws LoadingException {
        try {
            return (IBinder) this.zzj.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            throw new LoadingException("Failed to instantiate module class: ".concat(String.valueOf(str)), e, (zzo) null);
        }
    }
}
