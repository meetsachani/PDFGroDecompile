package oOOO0O0O.o00o0oOO;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o000Oooo.C1573o0ooOoO;
import oOOO0O0O.o00o0Oo.C2808OooO0Oo;
import oOOO0O0O.o00o0Oo.OooOOO0;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0o00.C2879eyd3OXAZgV;
import oOOO0O0O.o00o0oO.C2896OooO0OO;
import oOOO0O0O.o00o0oO.C2897OooO0Oo;
import oOOO0O0O.o00o0oO.C2898OooO0o;
import oOOO0O0O.o00o0oO.C2901OooO0oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0oOO.cWbN6pumKk  reason: case insensitive filesystem */
public final class C2939cWbN6pumKk implements Runnable {
    private static final int ALARM_ID = -1;
    private static final long BACKOFF_DURATION_MS = 300;
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("ForceStopRunnable");
    private static final long TEN_YEARS = TimeUnit.DAYS.toMillis(3650);
    private final Context mContext;
    private final C2924OooO0o0 mPreferenceUtils;
    private int mRetryCount = 0;
    private final OooOOO0 mWorkManager;

    public C2939cWbN6pumKk(Context context, OooOOO0 oooOOO0) {
        this.mContext = context.getApplicationContext();
        this.mWorkManager = oooOOO0;
        this.mPreferenceUtils = oooOOO0.o0OoOo0();
    }

    public static void eyd3OXAZgV(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        int i = Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i);
        long currentTimeMillis = System.currentTimeMillis() + TEN_YEARS;
        if (alarmManager != null) {
            alarmManager.setExact(0, currentTimeMillis, broadcast);
        }
    }

    public final void HISPj7KHQ7() {
        boolean cWbN6pumKk = C2879eyd3OXAZgV.cWbN6pumKk(this.mContext, this.mWorkManager);
        WorkDatabase o00Ooo = this.mWorkManager.o00Ooo();
        C2898OooO0o OooOoo0 = o00Ooo.OooOoo0();
        C2896OooO0OO OooOoOO = o00Ooo.OooOoOO();
        o00Ooo.R7N8DF4OVS();
        try {
            C2901OooO0oo oooO0oo = (C2901OooO0oo) OooOoo0;
            ArrayList R7N8DF4OVS = oooO0oo.R7N8DF4OVS();
            boolean z = true;
            boolean z2 = !R7N8DF4OVS.isEmpty();
            if (z2) {
                Iterator it2 = R7N8DF4OVS.iterator();
                while (it2.hasNext()) {
                    WorkSpec workSpec = (WorkSpec) it2.next();
                    oooO0oo.OooOOO0(WorkInfo$State.ENQUEUED, workSpec.HISPj7KHQ7);
                    oooO0oo.OooO0oo(-1, workSpec.HISPj7KHQ7);
                }
            }
            ((C2897OooO0Oo) OooOoOO).Wja3o2vx62();
            o00Ooo.OooOo0();
            o00Ooo.OooO00o();
            int i = 0;
            if (!z2 && !cWbN6pumKk) {
                z = false;
            }
            if (this.mWorkManager.o0OoOo0().Wja3o2vx62()) {
                C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(TAG, "Rescheduling Workers.");
                this.mWorkManager.o00oO0o();
                this.mWorkManager.o0OoOo0().DxDJysLV5r();
                return;
            }
            try {
                int i2 = Build.VERSION.SDK_INT;
                int i3 = i2 >= 31 ? 570425344 : 536870912;
                Context context = this.mContext;
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(context, ForceStopRunnable$BroadcastReceiver.class));
                intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i3);
                if (i2 >= 30) {
                    if (broadcast != null) {
                        broadcast.cancel();
                    }
                    List OooO0o0 = ((ActivityManager) this.mContext.getSystemService("activity")).getHistoricalProcessExitReasons((String) null, 0, 0);
                    if (OooO0o0 != null && !OooO0o0.isEmpty()) {
                        long HISPj7KHQ7 = this.mPreferenceUtils.HISPj7KHQ7();
                        while (i < OooO0o0.size()) {
                            ApplicationExitInfo BsUTWEAMAI = C1573o0ooOoO.BsUTWEAMAI(OooO0o0.get(i));
                            if (BsUTWEAMAI.getReason() != 10 || BsUTWEAMAI.getTimestamp() < HISPj7KHQ7) {
                                i++;
                            } else {
                                C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(TAG, "Application was force-stopped, rescheduling.");
                                this.mWorkManager.o00oO0o();
                                this.mPreferenceUtils.eyd3OXAZgV(System.currentTimeMillis());
                            }
                        }
                    }
                } else if (broadcast == null) {
                    eyd3OXAZgV(this.mContext);
                    C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(TAG, "Application was force-stopped, rescheduling.");
                    this.mWorkManager.o00oO0o();
                    this.mPreferenceUtils.eyd3OXAZgV(System.currentTimeMillis());
                }
                if (z) {
                    C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(TAG, "Found unfinished work, scheduling it.");
                    C2808OooO0Oo.Wja3o2vx62(this.mWorkManager.OoooooO(), this.mWorkManager.o00Ooo(), this.mWorkManager.o00O0O());
                }
            } catch (SecurityException e) {
                e = e;
                C2830OooO0oo.BsUTWEAMAI().OooO0OO(TAG, "Ignoring exception", e);
                C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(TAG, "Application was force-stopped, rescheduling.");
                this.mWorkManager.o00oO0o();
                this.mPreferenceUtils.eyd3OXAZgV(System.currentTimeMillis());
            } catch (IllegalArgumentException e2) {
                e = e2;
                C2830OooO0oo.BsUTWEAMAI().OooO0OO(TAG, "Ignoring exception", e);
                C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(TAG, "Application was force-stopped, rescheduling.");
                this.mWorkManager.o00oO0o();
                this.mPreferenceUtils.eyd3OXAZgV(System.currentTimeMillis());
            }
        } catch (Throwable th) {
            o00Ooo.OooO00o();
            throw th;
        }
    }

    public final boolean Wja3o2vx62() {
        this.mWorkManager.OoooooO().getClass();
        if (TextUtils.isEmpty((CharSequence) null)) {
            C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(TAG, "The default process name was not specified.");
            return true;
        }
        Context context = this.mContext;
        int i = C2923OooO0o.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(context, "context");
        boolean OooO0o = C8255OooO0o0.OooO0o(C2917HISPj7KHQ7.HISPj7KHQ7.HISPj7KHQ7(), context.getApplicationInfo().processName);
        C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
        String str = TAG;
        BsUTWEAMAI.HISPj7KHQ7(str, "Is default app process = " + OooO0o);
        return OooO0o;
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x000c */
    /* JADX WARNING: Removed duplicated region for block: B:5:0x000c A[LOOP:0: B:5:0x000c->B:31:0x000c, LOOP_START, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r9 = this;
            boolean r0 = r9.Wja3o2vx62()     // Catch:{ all -> 0x0025 }
            if (r0 != 0) goto L_0x000c
            oOOO0O0O.o00o0Oo.OooOOO0 r0 = r9.mWorkManager
            r0.oo000o()
            return
        L_0x000c:
            android.content.Context r0 = r9.mContext     // Catch:{ SQLiteException -> 0x007e }
            oOOO0O0O.o0ooO00o.C6676OooO0o.o0O0O00(r0)     // Catch:{ SQLiteException -> 0x007e }
            oOOO0O0O.o00o0Oo0.OooO0oo r0 = oOOO0O0O.o00o0Oo0.C2830OooO0oo.BsUTWEAMAI()     // Catch:{ all -> 0x0025 }
            java.lang.String r1 = TAG     // Catch:{ all -> 0x0025 }
            java.lang.String r2 = "Performing cleanup operations."
            r0.HISPj7KHQ7(r1, r2)     // Catch:{ all -> 0x0025 }
            r9.HISPj7KHQ7()     // Catch:{ SQLiteCantOpenDatabaseException -> 0x0034, SQLiteDiskIOException -> 0x0032, SQLiteDatabaseCorruptException -> 0x0030, SQLiteDatabaseLockedException -> 0x002e, SQLiteTableLockedException -> 0x002c, SQLiteConstraintException -> 0x002a, SQLiteAccessPermException -> 0x0028 }
            oOOO0O0O.o00o0Oo.OooOOO0 r0 = r9.mWorkManager
            r0.oo000o()
            return
        L_0x0025:
            r0 = move-exception
            goto L_0x0099
        L_0x0028:
            r0 = move-exception
            goto L_0x0035
        L_0x002a:
            r0 = move-exception
            goto L_0x0035
        L_0x002c:
            r0 = move-exception
            goto L_0x0035
        L_0x002e:
            r0 = move-exception
            goto L_0x0035
        L_0x0030:
            r0 = move-exception
            goto L_0x0035
        L_0x0032:
            r0 = move-exception
            goto L_0x0035
        L_0x0034:
            r0 = move-exception
        L_0x0035:
            int r1 = r9.mRetryCount     // Catch:{ all -> 0x0025 }
            int r1 = r1 + 1
            r9.mRetryCount = r1     // Catch:{ all -> 0x0025 }
            r2 = 3
            if (r1 >= r2) goto L_0x0064
            long r1 = (long) r1     // Catch:{ all -> 0x0025 }
            r3 = 300(0x12c, double:1.48E-321)
            long r1 = r1 * r3
            oOOO0O0O.o00o0Oo0.OooO0oo r5 = oOOO0O0O.o00o0Oo0.C2830OooO0oo.BsUTWEAMAI()     // Catch:{ all -> 0x0025 }
            java.lang.String r6 = TAG     // Catch:{ all -> 0x0025 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x0025 }
            r7.<init>()     // Catch:{ all -> 0x0025 }
            java.lang.String r8 = "Retrying after "
            r7.append(r8)     // Catch:{ all -> 0x0025 }
            r7.append(r1)     // Catch:{ all -> 0x0025 }
            java.lang.String r1 = r7.toString()     // Catch:{ all -> 0x0025 }
            r5.Wja3o2vx62(r6, r1, r0)     // Catch:{ all -> 0x0025 }
            int r0 = r9.mRetryCount     // Catch:{ all -> 0x0025 }
            long r0 = (long) r0
            long r0 = r0 * r3
            java.lang.Thread.sleep(r0)     // Catch:{ InterruptedException -> 0x000c }
            goto L_0x000c
        L_0x0064:
            java.lang.String r1 = "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store."
            oOOO0O0O.o00o0Oo0.OooO0oo r2 = oOOO0O0O.o00o0Oo0.C2830OooO0oo.BsUTWEAMAI()     // Catch:{ all -> 0x0025 }
            java.lang.String r3 = TAG     // Catch:{ all -> 0x0025 }
            r2.DxDJysLV5r(r3, r1, r0)     // Catch:{ all -> 0x0025 }
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0025 }
            r2.<init>(r1, r0)     // Catch:{ all -> 0x0025 }
            oOOO0O0O.o00o0Oo.OooOOO0 r0 = r9.mWorkManager     // Catch:{ all -> 0x0025 }
            oOOO0O0O.o00o0Oo0.Wja3o2vx62 r0 = r0.OoooooO()     // Catch:{ all -> 0x0025 }
            r0.getClass()     // Catch:{ all -> 0x0025 }
            throw r2     // Catch:{ all -> 0x0025 }
        L_0x007e:
            r0 = move-exception
            java.lang.String r1 = "Unexpected SQLite exception during migrations"
            oOOO0O0O.o00o0Oo0.OooO0oo r2 = oOOO0O0O.o00o0Oo0.C2830OooO0oo.BsUTWEAMAI()     // Catch:{ all -> 0x0025 }
            java.lang.String r3 = TAG     // Catch:{ all -> 0x0025 }
            r2.eyd3OXAZgV(r3, r1)     // Catch:{ all -> 0x0025 }
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0025 }
            r2.<init>(r1, r0)     // Catch:{ all -> 0x0025 }
            oOOO0O0O.o00o0Oo.OooOOO0 r0 = r9.mWorkManager     // Catch:{ all -> 0x0025 }
            oOOO0O0O.o00o0Oo0.Wja3o2vx62 r0 = r0.OoooooO()     // Catch:{ all -> 0x0025 }
            r0.getClass()     // Catch:{ all -> 0x0025 }
            throw r2     // Catch:{ all -> 0x0025 }
        L_0x0099:
            oOOO0O0O.o00o0Oo.OooOOO0 r1 = r9.mWorkManager
            r1.oo000o()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o0oOO.C2939cWbN6pumKk.run():void");
    }
}
