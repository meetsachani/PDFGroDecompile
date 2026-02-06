package oOOO0O0O.o0OOo00;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.backends.BackendResponse$Status;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import oOOO0O0O.o00ooOO.C3409eyd3OXAZgV;
import oOOO0O0O.o0OO.R7N8DF4OVS;
import oOOO0O0O.o0OOOo.C4049eyd3OXAZgV;
import oOOO0O0O.o0OOOoO0.C4092Wja3o2vx62;
import oOOO0O0O.o0OOOoOo.C4095OooO0o0;
import oOOO0O0O.o0OOOoOo.OooOOO0;
import oOOO0O0O.o0OOOoo0.BsUTWEAMAI;
import oOOO0O0O.o0OOOoo0.C4113eyd3OXAZgV;
import oOOO0O0O.o0OOOoo0.OooO0OO;
import oOOO0O0O.o0OOOooO.C4123Wja3o2vx62;
import oOOO0O0O.o0OOOooo.C4126HISPj7KHQ7;
import oOOO0O0O.o0OOo00O.C4132OooO0o0;
import oOOO0O0O.o0OOo00O.DxDJysLV5r;
import oOOO0O0O.o0OOo00O.OooO;
import oOOO0O0O.o0OOo00O.eyd3OXAZgV;
import oOOO0O0O.o0OOo00o.C4137Wja3o2vx62;
import oOOO0O0O.o0OOo0O0.C4214HISPj7KHQ7;

public final class OooO00o {
    private static final String CLIENT_HEALTH_METRICS_LOG_SOURCE = "GDT_CLIENT_METRICS";
    private static final String LOG_TAG = "Uploader";
    private final BsUTWEAMAI backendRegistry;
    private final DxDJysLV5r clientHealthMetricsStore;
    private final C4214HISPj7KHQ7 clock;
    private final Context context;
    private final oOOO0O0O.o0OOo00O.BsUTWEAMAI eventStore;
    private final Executor executor;
    private final C4137Wja3o2vx62 guard;
    private final C4214HISPj7KHQ7 uptimeClock;
    private final C4129OooO0o0 workScheduler;

    public OooO00o(Context context2, BsUTWEAMAI bsUTWEAMAI, oOOO0O0O.o0OOo00O.BsUTWEAMAI bsUTWEAMAI2, C4129OooO0o0 oooO0o0, Executor executor2, C4137Wja3o2vx62 wja3o2vx62, C4214HISPj7KHQ7 hISPj7KHQ7, C4214HISPj7KHQ7 hISPj7KHQ72, DxDJysLV5r dxDJysLV5r) {
        this.context = context2;
        this.backendRegistry = bsUTWEAMAI;
        this.eventStore = bsUTWEAMAI2;
        this.workScheduler = oooO0o0;
        this.executor = executor2;
        this.guard = wja3o2vx62;
        this.clock = hISPj7KHQ7;
        this.uptimeClock = hISPj7KHQ72;
        this.clientHealthMetricsStore = dxDJysLV5r;
    }

    public static void BsUTWEAMAI(OooO00o oooO00o, Iterable iterable) {
        OooO oooO = (OooO) oooO00o.eventStore;
        oooO.getClass();
        if (iterable.iterator().hasNext()) {
            oooO.OooO0oo().compileStatement("DELETE FROM events WHERE _id in " + OooO.Oooo0o0(iterable)).execute();
        }
    }

    public static Boolean DxDJysLV5r(OooO00o oooO00o, C4095OooO0o0 oooO0o0) {
        Boolean bool;
        Cursor rawQuery;
        OooO oooO = (OooO) oooO00o.eventStore;
        SQLiteDatabase OooO0oo = oooO.OooO0oo();
        OooO0oo.beginTransaction();
        try {
            Long OooOOOo = OooO.OooOOOo(OooO0oo, oooO0o0);
            if (OooOOOo == null) {
                bool = Boolean.FALSE;
            } else {
                rawQuery = oooO.OooO0oo().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{OooOOOo.toString()});
                Boolean valueOf = Boolean.valueOf(rawQuery.moveToNext());
                rawQuery.close();
                bool = valueOf;
            }
            OooO0oo.setTransactionSuccessful();
            OooO0oo.endTransaction();
            return bool;
        } catch (Throwable th) {
            OooO0oo.endTransaction();
            throw th;
        }
    }

    public static ArrayList HISPj7KHQ7(OooO00o oooO00o, C4095OooO0o0 oooO0o0) {
        OooO oooO = (OooO) oooO00o.eventStore;
        SQLiteDatabase OooO0oo = oooO.OooO0oo();
        OooO0oo.beginTransaction();
        try {
            ArrayList Wja3o2vx62 = OooO.Wja3o2vx62(oooO, oooO0o0, OooO0oo);
            OooO0oo.setTransactionSuccessful();
            return Wja3o2vx62;
        } finally {
            OooO0oo.endTransaction();
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:10|11) */
    /* JADX WARNING: Code restructure failed: missing block: B:11:?, code lost:
        r4.workScheduler.Wja3o2vx62(r5, r6 + 1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x004c, code lost:
        r7.run();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004f, code lost:
        throw r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0041, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:10:0x0043 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void OyIbF7L6XB(oOOO0O0O.o0OOo00.OooO00o r4, oOOO0O0O.o0OOOoOo.C4095OooO0o0 r5, int r6, java.lang.Runnable r7) {
        /*
            r4.getClass()
            oOOO0O0O.o0OOo00o.Wja3o2vx62 r0 = r4.guard     // Catch:{ SynchronizationException -> 0x0043 }
            oOOO0O0O.o0OOo00O.BsUTWEAMAI r1 = r4.eventStore     // Catch:{ SynchronizationException -> 0x0043 }
            java.util.Objects.requireNonNull(r1)     // Catch:{ SynchronizationException -> 0x0043 }
            oOOO0O0O.o0OO.R7N8DF4OVS r2 = new oOOO0O0O.o0OO.R7N8DF4OVS     // Catch:{ SynchronizationException -> 0x0043 }
            r3 = 12
            r2.<init>(r1, r3)     // Catch:{ SynchronizationException -> 0x0043 }
            oOOO0O0O.o0OOo00O.OooO r0 = (oOOO0O0O.o0OOo00O.OooO) r0     // Catch:{ SynchronizationException -> 0x0043 }
            r0.Oooo000(r2)     // Catch:{ SynchronizationException -> 0x0043 }
            android.content.Context r0 = r4.context     // Catch:{ SynchronizationException -> 0x0043 }
            java.lang.String r1 = "connectivity"
            java.lang.Object r0 = r0.getSystemService(r1)     // Catch:{ SynchronizationException -> 0x0043 }
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0     // Catch:{ SynchronizationException -> 0x0043 }
            android.net.NetworkInfo r0 = r0.getActiveNetworkInfo()     // Catch:{ SynchronizationException -> 0x0043 }
            if (r0 == 0) goto L_0x0030
            boolean r0 = r0.isConnected()     // Catch:{ SynchronizationException -> 0x0043 }
            if (r0 == 0) goto L_0x0030
            r4.OooO00o(r5, r6)     // Catch:{ SynchronizationException -> 0x0043 }
            goto L_0x003d
        L_0x0030:
            oOOO0O0O.o0OOo00o.Wja3o2vx62 r0 = r4.guard     // Catch:{ SynchronizationException -> 0x0043 }
            com.facebook.internal.BsUTWEAMAI r1 = new com.facebook.internal.BsUTWEAMAI     // Catch:{ SynchronizationException -> 0x0043 }
            r2 = 3
            r1.<init>((java.lang.Object) r4, (java.lang.Object) r5, (int) r6, (int) r2)     // Catch:{ SynchronizationException -> 0x0043 }
            oOOO0O0O.o0OOo00O.OooO r0 = (oOOO0O0O.o0OOo00O.OooO) r0     // Catch:{ SynchronizationException -> 0x0043 }
            r0.Oooo000(r1)     // Catch:{ SynchronizationException -> 0x0043 }
        L_0x003d:
            r7.run()
            goto L_0x004b
        L_0x0041:
            r4 = move-exception
            goto L_0x004c
        L_0x0043:
            oOOO0O0O.o0OOo00.OooO0o0 r4 = r4.workScheduler     // Catch:{ all -> 0x0041 }
            int r6 = r6 + 1
            r4.Wja3o2vx62(r5, r6)     // Catch:{ all -> 0x0041 }
            goto L_0x003d
        L_0x004b:
            return
        L_0x004c:
            r7.run()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo00.OooO00o.OyIbF7L6XB(oOOO0O0O.o0OOo00.OooO00o, oOOO0O0O.o0OOOoOo.OooO0o0, int, java.lang.Runnable):void");
    }

    public static /* synthetic */ void SJowARcXwM(OooO00o oooO00o, HashMap hashMap) {
        oooO00o.getClass();
        for (Map.Entry entry : hashMap.entrySet()) {
            ((OooO) oooO00o.clientHealthMetricsStore).OooOoOO((long) ((Integer) entry.getValue()).intValue(), LogEventDropped$Reason.INVALID_PAYLOD, (String) entry.getKey());
        }
    }

    public static void Wja3o2vx62(OooO00o oooO00o, Iterable iterable, C4095OooO0o0 oooO0o0, long j) {
        OooO oooO = (OooO) oooO00o.eventStore;
        oooO.getClass();
        if (iterable.iterator().hasNext()) {
            oooO.OooOOoo(new com.facebook.login.BsUTWEAMAI(22, oooO, "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + OooO.Oooo0o0(iterable)));
        }
        OooO oooO2 = (OooO) oooO00o.eventStore;
        oooO2.getClass();
        oooO2.OooOOoo(new C4132OooO0o0(oooO00o.clock.getTime() + j, oooO0o0));
    }

    public static void cWbN6pumKk(OooO00o oooO00o, C4095OooO0o0 oooO0o0, long j) {
        OooO oooO = (OooO) oooO00o.eventStore;
        oooO.getClass();
        oooO.OooOOoo(new C4132OooO0o0(oooO00o.clock.getTime() + j, oooO0o0));
    }

    public static void eyd3OXAZgV(OooO00o oooO00o) {
        OooO oooO = (OooO) oooO00o.clientHealthMetricsStore;
        SQLiteDatabase OooO0oo = oooO.OooO0oo();
        OooO0oo.beginTransaction();
        try {
            OooO.OyIbF7L6XB(oooO, OooO0oo);
            OooO0oo.setTransactionSuccessful();
        } finally {
            OooO0oo.endTransaction();
        }
    }

    /* JADX WARNING: type inference failed for: r2v13, types: [oOOO0O0O.o0OOOoo0.HISPj7KHQ7, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v17, types: [oOOO0O0O.o0OOOoOo.OyIbF7L6XB, java.lang.Object] */
    public final void OooO00o(C4095OooO0o0 oooO0o0, int i) {
        C4113eyd3OXAZgV eyd3oxazgv;
        OooO0OO HISPj7KHQ7 = ((oOOO0O0O.o0OOOoo0.OooO00o) this.backendRegistry).HISPj7KHQ7(oooO0o0.Wja3o2vx62());
        new C4113eyd3OXAZgV(BackendResponse$Status.OK, 0);
        long j = 0;
        while (true) {
            if (((Boolean) ((OooO) this.guard).Oooo000(new cWbN6pumKk(this, oooO0o0, 0))).booleanValue()) {
                Iterable<eyd3OXAZgV> iterable = (Iterable) ((OooO) this.guard).Oooo000(new cWbN6pumKk(this, oooO0o0, 1));
                if (iterable.iterator().hasNext()) {
                    if (HISPj7KHQ7 == null) {
                        C4126HISPj7KHQ7.HISPj7KHQ7(LOG_TAG, "Unknown backend for %s, deleting event batch for it...", oooO0o0);
                        eyd3oxazgv = new C4113eyd3OXAZgV(BackendResponse$Status.FATAL_ERROR, -1);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (eyd3OXAZgV HISPj7KHQ72 : iterable) {
                            arrayList.add(HISPj7KHQ72.HISPj7KHQ7());
                        }
                        if (oooO0o0.eyd3OXAZgV() != null) {
                            C4137Wja3o2vx62 wja3o2vx62 = this.guard;
                            DxDJysLV5r dxDJysLV5r = this.clientHealthMetricsStore;
                            Objects.requireNonNull(dxDJysLV5r);
                            C4123Wja3o2vx62 wja3o2vx622 = (C4123Wja3o2vx62) ((OooO) wja3o2vx62).Oooo000(new R7N8DF4OVS(dxDJysLV5r, 11));
                            ? obj = new Object();
                            obj.DxDJysLV5r(new HashMap());
                            obj.cWbN6pumKk(this.clock.getTime());
                            obj.OooO0Oo(this.uptimeClock.getTime());
                            obj.OooO0OO(CLIENT_HEALTH_METRICS_LOG_SOURCE);
                            C4049eyd3OXAZgV eyd3oxazgv2 = new C4049eyd3OXAZgV("proto");
                            wja3o2vx622.getClass();
                            obj.R7N8DF4OVS(new oOOO0O0O.o0OOOoOo.OooO(eyd3oxazgv2, OooOOO0.HISPj7KHQ7(wja3o2vx622)));
                            arrayList.add(((C4092Wja3o2vx62) HISPj7KHQ7).Wja3o2vx62(obj.Wja3o2vx62()));
                        }
                        ? obj2 = new Object();
                        obj2.Wja3o2vx62(arrayList);
                        obj2.eyd3OXAZgV(oooO0o0.eyd3OXAZgV());
                        eyd3oxazgv = ((C4092Wja3o2vx62) HISPj7KHQ7).DxDJysLV5r(obj2.HISPj7KHQ7());
                    }
                    if (eyd3oxazgv.Wja3o2vx62() == BackendResponse$Status.TRANSIENT_ERROR) {
                        ((OooO) this.guard).Oooo000(new SJowARcXwM(this, (Iterable) iterable, oooO0o0, j));
                        this.workScheduler.HISPj7KHQ7(oooO0o0, i + 1, true);
                        return;
                    }
                    ((OooO) this.guard).Oooo000(new com.facebook.login.BsUTWEAMAI(20, this, iterable));
                    if (eyd3oxazgv.Wja3o2vx62() == BackendResponse$Status.OK) {
                        long max = Math.max(j, eyd3oxazgv.HISPj7KHQ7());
                        if (oooO0o0.eyd3OXAZgV() != null) {
                            ((OooO) this.guard).Oooo000(new R7N8DF4OVS(this, 10));
                        }
                        j = max;
                    } else if (eyd3oxazgv.Wja3o2vx62() == BackendResponse$Status.INVALID_PAYLOAD) {
                        HashMap hashMap = new HashMap();
                        for (eyd3OXAZgV HISPj7KHQ73 : iterable) {
                            String OooO0O0 = HISPj7KHQ73.HISPj7KHQ7().OooO0O0();
                            if (!hashMap.containsKey(OooO0O0)) {
                                hashMap.put(OooO0O0, 1);
                            } else {
                                hashMap.put(OooO0O0, Integer.valueOf(((Integer) hashMap.get(OooO0O0)).intValue() + 1));
                            }
                        }
                        ((OooO) this.guard).Oooo000(new com.facebook.login.BsUTWEAMAI(21, this, hashMap));
                    }
                } else {
                    return;
                }
            } else {
                ((OooO) this.guard).Oooo000(new OyIbF7L6XB((Object) this, j, (Object) oooO0o0));
                return;
            }
        }
    }

    public final void OooO0O0(C4095OooO0o0 oooO0o0, int i, Runnable runnable) {
        this.executor.execute(new C3409eyd3OXAZgV(i, 1, this, oooO0o0, runnable));
    }
}
