package oOOO0O0O.o00oO00O;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.util.Log;
import cat.ereza.customactivityoncrash.config.CaocConfig;
import com.moloco.sdk.internal.error.crash.HISPj7KHQ7;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Deque;

/* renamed from: oOOO0O0O.o00oO00O.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C2956Wja3o2vx62 {
    private static final String CAOC_HANDLER_PACKAGE_NAME = "cat.ereza.customactivityoncrash";
    private static final String DEFAULT_HANDLER_PACKAGE_NAME = "com.android.internal.os";
    private static final String EXTRA_ACTIVITY_LOG = "cat.ereza.customactivityoncrash.EXTRA_ACTIVITY_LOG";
    private static final String EXTRA_CONFIG = "cat.ereza.customactivityoncrash.EXTRA_CONFIG";
    private static final String EXTRA_CUSTOM_CRASH_DATA = "cat.ereza.customactivityoncrash.EXTRA_CUSTOM_CRASH_DATA";
    private static final String EXTRA_STACK_TRACE = "cat.ereza.customactivityoncrash.EXTRA_STACK_TRACE";
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final String INTENT_ACTION_ERROR_ACTIVITY = "cat.ereza.customactivityoncrash.ERROR";
    private static final String INTENT_ACTION_RESTART_ACTIVITY = "cat.ereza.customactivityoncrash.RESTART";
    private static final int MAX_ACTIVITIES_IN_LOG = 50;
    private static final int MAX_STACK_TRACE_SIZE = 131071;
    private static final String SHARED_PREFERENCES_FIELD_TIMESTAMP = "last_crash_timestamp";
    private static final String SHARED_PREFERENCES_FILE = "custom_activity_on_crash";
    private static final String TAG = "CustomActivityOnCrash";
    private static final int TIME_TO_CONSIDER_FOREGROUND_MS = 500;
    /* access modifiers changed from: private */
    public static final Deque<String> activityLog = new ArrayDeque(50);
    private static Application application;
    /* access modifiers changed from: private */
    public static CaocConfig config = new CaocConfig();
    /* access modifiers changed from: private */
    public static boolean isInBackground = true;
    /* access modifiers changed from: private */
    public static WeakReference<Activity> lastActivityCreated = new WeakReference<>((Object) null);
    /* access modifiers changed from: private */
    public static long lastActivityCreatedTimestamp = 0;

    /* JADX WARNING: Code restructure failed: missing block: B:111:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00f3, code lost:
        r5 = r5.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0100, code lost:
        if (config.getBackgroundMode() == 1) goto L_0x0129;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0104, code lost:
        if (isInBackground == false) goto L_0x0129;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0116, code lost:
        if (lastActivityCreatedTimestamp < (new java.util.Date().getTime() - 500)) goto L_0x0119;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0120, code lost:
        if (config.getBackgroundMode() != 2) goto L_0x0249;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0122, code lost:
        if (r12 == null) goto L_0x0249;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0124, code lost:
        r12.uncaughtException(r13, r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0129, code lost:
        r12 = new android.content.Intent(application, r0);
        r13 = new java.io.StringWriter();
        r14.printStackTrace(new java.io.PrintWriter(r13));
        r13 = r13.toString();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0148, code lost:
        if (r13.length() <= MAX_STACK_TRACE_SIZE) goto L_0x0162;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x014a, code lost:
        r13 = r13.substring(0, 131047) + " [stack trace too large]";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0162, code lost:
        r12.putExtra(EXTRA_STACK_TRACE, r13);
        r13 = config.getCustomCrashDataCollector();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x016d, code lost:
        if (r13 == null) goto L_0x017f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:?, code lost:
        r12.putExtra(EXTRA_CUSTOM_CRASH_DATA, r13.onCrash());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0179, code lost:
        r13 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x017a, code lost:
        android.util.Log.e(TAG, "An unknown error occurred while invoking the custom crash data collector's onCrash. Please check your implementation.", r13);
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x01f4  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0234 A[SYNTHETIC, Splitter:B:91:0x0234] */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0253  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void HISPj7KHQ7(java.lang.Thread.UncaughtExceptionHandler r12, java.lang.Thread r13, java.lang.Throwable r14) {
        /*
            cat.ereza.customactivityoncrash.config.CaocConfig r0 = config
            boolean r0 = r0.isEnabled()
            if (r0 == 0) goto L_0x0268
            java.lang.String r0 = "App has crashed, executing CustomActivityOnCrash's UncaughtExceptionHandler"
            java.lang.String r1 = "CustomActivityOnCrash"
            android.util.Log.e(r1, r0, r14)
            android.app.Application r0 = application
            java.lang.String r2 = "custom_activity_on_crash"
            r3 = 0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r2, r3)
            r4 = -1
            java.lang.String r6 = "last_crash_timestamp"
            long r4 = r0.getLong(r6, r4)
            long r7 = oOOO0O0O.o000ooo0.OooOOO0.Wja3o2vx62()
            int r0 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r0 > 0) goto L_0x0040
            long r7 = r7 - r4
            cat.ereza.customactivityoncrash.config.CaocConfig r0 = config
            int r0 = r0.getMinTimeBetweenCrashesMs()
            long r4 = (long) r0
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r0 >= 0) goto L_0x0040
            java.lang.String r0 = "App already crashed recently, not starting custom error activity because we could enter a restart loop. Are you sure that your app does not crash directly on init?"
            android.util.Log.e(r1, r0, r14)
            if (r12 == 0) goto L_0x0249
            r12.uncaughtException(r13, r14)
            goto L_0x026d
        L_0x0040:
            android.app.Application r0 = application
            long r4 = oOOO0O0O.o000ooo0.OooOOO0.Wja3o2vx62()
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r2, r3)
            android.content.SharedPreferences$Editor r0 = r0.edit()
            android.content.SharedPreferences$Editor r0 = r0.putLong(r6, r4)
            r0.commit()
            cat.ereza.customactivityoncrash.config.CaocConfig r0 = config
            java.lang.Class r0 = r0.getErrorActivityClass()
            r2 = 64
            r4 = 0
            if (r0 != 0) goto L_0x009d
            android.app.Application r0 = application
            android.content.Intent r5 = new android.content.Intent
            r5.<init>()
            java.lang.String r6 = "cat.ereza.customactivityoncrash.ERROR"
            android.content.Intent r5 = r5.setAction(r6)
            java.lang.String r6 = r0.getPackageName()
            android.content.Intent r5 = r5.setPackage(r6)
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            java.util.List r0 = r0.queryIntentActivities(r5, r2)
            boolean r5 = r0.isEmpty()
            if (r5 != 0) goto L_0x0098
            java.lang.Object r0 = r0.get(r3)     // Catch:{ ClassNotFoundException -> 0x0092 }
            android.content.pm.ResolveInfo r0 = (android.content.pm.ResolveInfo) r0     // Catch:{ ClassNotFoundException -> 0x0092 }
            android.content.pm.ActivityInfo r0 = r0.activityInfo     // Catch:{ ClassNotFoundException -> 0x0092 }
            java.lang.String r0 = r0.name     // Catch:{ ClassNotFoundException -> 0x0092 }
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch:{ ClassNotFoundException -> 0x0092 }
            goto L_0x0099
        L_0x0092:
            r0 = move-exception
            java.lang.String r5 = "Failed when resolving the error activity class via intent filter, stack trace follows!"
            android.util.Log.e(r1, r5, r0)
        L_0x0098:
            r0 = r4
        L_0x0099:
            if (r0 != 0) goto L_0x009d
            java.lang.Class<cat.ereza.customactivityoncrash.activity.DefaultErrorActivity> r0 = cat.ereza.customactivityoncrash.activity.DefaultErrorActivity.class
        L_0x009d:
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch:{ IOException -> 0x00b5 }
            java.io.FileReader r6 = new java.io.FileReader     // Catch:{ IOException -> 0x00b5 }
            java.lang.String r7 = "/proc/self/cmdline"
            r6.<init>(r7)     // Catch:{ IOException -> 0x00b5 }
            r5.<init>(r6)     // Catch:{ IOException -> 0x00b5 }
            java.lang.String r6 = r5.readLine()     // Catch:{ IOException -> 0x00b5 }
            java.lang.String r6 = r6.trim()     // Catch:{ IOException -> 0x00b5 }
            r5.close()     // Catch:{ IOException -> 0x00b5 }
            goto L_0x00b6
        L_0x00b5:
            r6 = r4
        L_0x00b6:
            if (r6 == 0) goto L_0x00c1
            java.lang.String r5 = ":error_activity"
            boolean r5 = r6.endsWith(r5)
            if (r5 == 0) goto L_0x00c1
            goto L_0x00e4
        L_0x00c1:
            r5 = r14
        L_0x00c2:
            java.lang.StackTraceElement[] r6 = r5.getStackTrace()
            int r7 = r6.length
            r8 = r3
        L_0x00c8:
            if (r8 >= r7) goto L_0x00f3
            r9 = r6[r8]
            java.lang.String r10 = r9.getClassName()
            java.lang.String r11 = "android.app.ActivityThread"
            boolean r10 = r10.equals(r11)
            if (r10 == 0) goto L_0x00f0
            java.lang.String r9 = r9.getMethodName()
            java.lang.String r10 = "handleBindApplication"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x00f0
        L_0x00e4:
            java.lang.String r0 = "Your application class or your error activity have crashed, the custom activity will not be launched!"
            android.util.Log.e(r1, r0)
            if (r12 == 0) goto L_0x0249
            r12.uncaughtException(r13, r14)
            goto L_0x026d
        L_0x00f0:
            int r8 = r8 + 1
            goto L_0x00c8
        L_0x00f3:
            java.lang.Throwable r5 = r5.getCause()
            if (r5 != 0) goto L_0x00c2
            cat.ereza.customactivityoncrash.config.CaocConfig r5 = config
            int r5 = r5.getBackgroundMode()
            r6 = 1
            if (r5 == r6) goto L_0x0129
            boolean r5 = isInBackground
            if (r5 == 0) goto L_0x0129
            long r5 = lastActivityCreatedTimestamp
            java.util.Date r7 = new java.util.Date
            r7.<init>()
            long r7 = r7.getTime()
            r9 = 500(0x1f4, double:2.47E-321)
            long r7 = r7 - r9
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 < 0) goto L_0x0119
            goto L_0x0129
        L_0x0119:
            cat.ereza.customactivityoncrash.config.CaocConfig r0 = config
            int r0 = r0.getBackgroundMode()
            r1 = 2
            if (r0 != r1) goto L_0x0249
            if (r12 == 0) goto L_0x0249
            r12.uncaughtException(r13, r14)
            goto L_0x026d
        L_0x0129:
            android.content.Intent r12 = new android.content.Intent
            android.app.Application r13 = application
            r12.<init>(r13, r0)
            java.io.StringWriter r13 = new java.io.StringWriter
            r13.<init>()
            java.io.PrintWriter r0 = new java.io.PrintWriter
            r0.<init>(r13)
            r14.printStackTrace(r0)
            java.lang.String r13 = r13.toString()
            int r14 = r13.length()
            r0 = 131071(0x1ffff, float:1.8367E-40)
            if (r14 <= r0) goto L_0x0162
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r0 = 131047(0x1ffe7, float:1.83636E-40)
            java.lang.String r13 = r13.substring(r3, r0)
            r14.append(r13)
            java.lang.String r13 = " [stack trace too large]"
            r14.append(r13)
            java.lang.String r13 = r14.toString()
        L_0x0162:
            java.lang.String r14 = "cat.ereza.customactivityoncrash.EXTRA_STACK_TRACE"
            r12.putExtra(r14, r13)
            cat.ereza.customactivityoncrash.config.CaocConfig r13 = config
            cat.ereza.customactivityoncrash.CustomActivityOnCrash$CustomCrashDataCollector r13 = r13.getCustomCrashDataCollector()
            if (r13 == 0) goto L_0x017f
            java.lang.String r14 = "cat.ereza.customactivityoncrash.EXTRA_CUSTOM_CRASH_DATA"
            java.lang.String r13 = r13.onCrash()     // Catch:{ all -> 0x0179 }
            r12.putExtra(r14, r13)     // Catch:{ all -> 0x0179 }
            goto L_0x017f
        L_0x0179:
            r13 = move-exception
            java.lang.String r14 = "An unknown error occurred while invoking the custom crash data collector's onCrash. Please check your implementation."
            android.util.Log.e(r1, r14, r13)
        L_0x017f:
            cat.ereza.customactivityoncrash.config.CaocConfig r13 = config
            boolean r13 = r13.isTrackActivities()
            if (r13 == 0) goto L_0x01a7
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
        L_0x018c:
            java.util.Deque<java.lang.String> r14 = activityLog
            boolean r0 = r14.isEmpty()
            if (r0 != 0) goto L_0x019e
            java.lang.Object r14 = r14.poll()
            java.lang.String r14 = (java.lang.String) r14
            r13.append(r14)
            goto L_0x018c
        L_0x019e:
            java.lang.String r14 = "cat.ereza.customactivityoncrash.EXTRA_ACTIVITY_LOG"
            java.lang.String r13 = r13.toString()
            r12.putExtra(r14, r13)
        L_0x01a7:
            cat.ereza.customactivityoncrash.config.CaocConfig r13 = config
            boolean r13 = r13.isShowRestartButton()
            if (r13 == 0) goto L_0x021f
            cat.ereza.customactivityoncrash.config.CaocConfig r13 = config
            java.lang.Class r13 = r13.getRestartActivityClass()
            if (r13 != 0) goto L_0x021f
            cat.ereza.customactivityoncrash.config.CaocConfig r13 = config
            android.app.Application r14 = application
            android.content.pm.PackageManager r0 = r14.getPackageManager()
            android.content.Intent r5 = new android.content.Intent
            r5.<init>()
            java.lang.String r6 = "cat.ereza.customactivityoncrash.RESTART"
            android.content.Intent r5 = r5.setAction(r6)
            java.lang.String r6 = r14.getPackageName()
            android.content.Intent r5 = r5.setPackage(r6)
            java.util.List r0 = r0.queryIntentActivities(r5, r2)
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L_0x01f1
            java.lang.Object r0 = r0.get(r3)     // Catch:{ ClassNotFoundException -> 0x01eb }
            android.content.pm.ResolveInfo r0 = (android.content.pm.ResolveInfo) r0     // Catch:{ ClassNotFoundException -> 0x01eb }
            android.content.pm.ActivityInfo r0 = r0.activityInfo     // Catch:{ ClassNotFoundException -> 0x01eb }
            java.lang.String r0 = r0.name     // Catch:{ ClassNotFoundException -> 0x01eb }
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch:{ ClassNotFoundException -> 0x01eb }
            goto L_0x01f2
        L_0x01eb:
            r0 = move-exception
            java.lang.String r2 = "Failed when resolving the restart activity class via intent filter, stack trace follows!"
            android.util.Log.e(r1, r2, r0)
        L_0x01f1:
            r0 = r4
        L_0x01f2:
            if (r0 != 0) goto L_0x021c
            android.content.pm.PackageManager r0 = r14.getPackageManager()
            java.lang.String r14 = r14.getPackageName()
            android.content.Intent r14 = r0.getLaunchIntentForPackage(r14)
            if (r14 == 0) goto L_0x021b
            android.content.ComponentName r0 = r14.getComponent()
            if (r0 == 0) goto L_0x021b
            android.content.ComponentName r14 = r14.getComponent()     // Catch:{ ClassNotFoundException -> 0x0215 }
            java.lang.String r14 = r14.getClassName()     // Catch:{ ClassNotFoundException -> 0x0215 }
            java.lang.Class r4 = java.lang.Class.forName(r14)     // Catch:{ ClassNotFoundException -> 0x0215 }
            goto L_0x021b
        L_0x0215:
            r14 = move-exception
            java.lang.String r0 = "Failed when resolving the restart activity class via getLaunchIntentForPackage, stack trace follows!"
            android.util.Log.e(r1, r0, r14)
        L_0x021b:
            r0 = r4
        L_0x021c:
            r13.setRestartActivityClass(r0)
        L_0x021f:
            java.lang.String r13 = "cat.ereza.customactivityoncrash.EXTRA_CONFIG"
            cat.ereza.customactivityoncrash.config.CaocConfig r14 = config
            r12.putExtra(r13, r14)
            r13 = 268468224(0x10008000, float:2.5342157E-29)
            r12.setFlags(r13)
            cat.ereza.customactivityoncrash.config.CaocConfig r13 = config
            cat.ereza.customactivityoncrash.CustomActivityOnCrash$EventListener r13 = r13.getEventListener()
            if (r13 == 0) goto L_0x0244
            cat.ereza.customactivityoncrash.config.CaocConfig r13 = config     // Catch:{ all -> 0x023e }
            cat.ereza.customactivityoncrash.CustomActivityOnCrash$EventListener r13 = r13.getEventListener()     // Catch:{ all -> 0x023e }
            r13.onLaunchErrorActivity()     // Catch:{ all -> 0x023e }
            goto L_0x0244
        L_0x023e:
            r13 = move-exception
            java.lang.String r14 = "An unknown error occurred while invoking the event listener's onLaunchErrorActivity. Please check your implementation."
            android.util.Log.e(r1, r14, r13)
        L_0x0244:
            android.app.Application r13 = application
            r13.startActivity(r12)
        L_0x0249:
            java.lang.ref.WeakReference<android.app.Activity> r12 = lastActivityCreated
            java.lang.Object r12 = r12.get()
            android.app.Activity r12 = (android.app.Activity) r12
            if (r12 == 0) goto L_0x025b
            r12.finish()
            java.lang.ref.WeakReference<android.app.Activity> r12 = lastActivityCreated
            r12.clear()
        L_0x025b:
            int r12 = android.os.Process.myPid()
            android.os.Process.killProcess(r12)
            r12 = 10
            java.lang.System.exit(r12)
            goto L_0x026d
        L_0x0268:
            if (r12 == 0) goto L_0x026d
            r12.uncaughtException(r13, r14)
        L_0x026d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oO00O.C2956Wja3o2vx62.HISPj7KHQ7(java.lang.Thread$UncaughtExceptionHandler, java.lang.Thread, java.lang.Throwable):void");
    }

    public static void cWbN6pumKk(Context context) {
        if (context == null) {
            try {
                Log.e(TAG, "Install failed: context is null!");
            } catch (Throwable th) {
                Log.e(TAG, "An unknown error occurred while installing CustomActivityOnCrash, it may not have been properly initialized. Please report this as a bug if needed.", th);
            }
        } else {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (defaultUncaughtExceptionHandler == null || !defaultUncaughtExceptionHandler.getClass().getName().startsWith(CAOC_HANDLER_PACKAGE_NAME)) {
                if (defaultUncaughtExceptionHandler != null && !defaultUncaughtExceptionHandler.getClass().getName().startsWith(DEFAULT_HANDLER_PACKAGE_NAME)) {
                    Log.e(TAG, "IMPORTANT WARNING! You already have an UncaughtExceptionHandler, are you sure this is correct? If you use a custom UncaughtExceptionHandler, you must initialize it AFTER CustomActivityOnCrash! Installing anyway, but your original handler will not be called.");
                }
                application = (Application) context.getApplicationContext();
                Thread.setDefaultUncaughtExceptionHandler(new HISPj7KHQ7(defaultUncaughtExceptionHandler, 1));
                application.registerActivityLifecycleCallbacks(new C2955HISPj7KHQ7());
            } else {
                Log.e(TAG, "CustomActivityOnCrash was already installed, doing nothing!");
            }
            Log.i(TAG, "CustomActivityOnCrash has been installed.");
        }
    }
}
