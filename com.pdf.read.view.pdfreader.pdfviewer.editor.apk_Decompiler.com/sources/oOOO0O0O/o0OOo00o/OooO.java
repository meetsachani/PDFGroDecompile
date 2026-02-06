package oOOO0O0O.o0OOo00O;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import oOOO0O0O.o0OOOo.C4049eyd3OXAZgV;
import oOOO0O0O.o0OOOoOo.C4095OooO0o0;
import oOOO0O0O.o0OOOoOo.C4099OooOOOo;
import oOOO0O0O.o0OOOoOo.OooO00o;
import oOOO0O0O.o0OOOoOo.OyIbF7L6XB;
import oOOO0O0O.o0OOOooO.C4114BsUTWEAMAI;
import oOOO0O0O.o0OOOooO.C4115DxDJysLV5r;
import oOOO0O0O.o0OOOooO.C4116HISPj7KHQ7;
import oOOO0O0O.o0OOOooO.C4117OooO00o;
import oOOO0O0O.o0OOOooO.C4119OooO0OO;
import oOOO0O0O.o0OOOooO.C4120OyIbF7L6XB;
import oOOO0O0O.o0OOOooO.C4121R7N8DF4OVS;
import oOOO0O0O.o0OOOooO.C4122SJowARcXwM;
import oOOO0O0O.o0OOOooO.C4123Wja3o2vx62;
import oOOO0O0O.o0OOOooO.C4124cWbN6pumKk;
import oOOO0O0O.o0OOOooO.C4125eyd3OXAZgV;
import oOOO0O0O.o0OOOooo.C4126HISPj7KHQ7;
import oOOO0O0O.o0OOo00o.C4136HISPj7KHQ7;
import oOOO0O0O.o0OOo00o.C4137Wja3o2vx62;
import oOOO0O0O.o0OOo0O0.C4214HISPj7KHQ7;
import oOOO0O0O.o0OooOo.C4757HISPj7KHQ7;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

public final class OooO implements BsUTWEAMAI, C4137Wja3o2vx62, DxDJysLV5r {
    private static final int LOCK_RETRY_BACK_OFF_MILLIS = 50;
    private static final String LOG_TAG = "SQLiteEventStore";
    private static final C4049eyd3OXAZgV PROTOBUF_ENCODING = new C4049eyd3OXAZgV("proto");
    private final R7N8DF4OVS config;
    private final C4214HISPj7KHQ7 monotonicClock;
    private final C8196HISPj7KHQ7 packageName;
    private final OooOOO0 schemaManager;
    private final C4214HISPj7KHQ7 wallClock;

    public OooO(C4214HISPj7KHQ7 hISPj7KHQ7, C4214HISPj7KHQ7 hISPj7KHQ72, R7N8DF4OVS r7n8df4ovs, OooOOO0 oooOOO0, C8196HISPj7KHQ7 hISPj7KHQ73) {
        this.schemaManager = oooOOO0;
        this.wallClock = hISPj7KHQ7;
        this.monotonicClock = hISPj7KHQ72;
        this.config = r7n8df4ovs;
        this.packageName = hISPj7KHQ73;
    }

    public static Long DxDJysLV5r(OooO oooO, OooO00o oooO00o, C4095OooO0o0 oooO0o0, SQLiteDatabase sQLiteDatabase) {
        long j;
        if (oooO.OooO0oo().compileStatement("PRAGMA page_size").simpleQueryForLong() * oooO.OooO0oo().compileStatement("PRAGMA page_count").simpleQueryForLong() >= oooO.config.BsUTWEAMAI()) {
            oooO.OooOoOO(1, LogEventDropped$Reason.CACHE_FULL, oooO00o.OooO0O0());
            return -1L;
        }
        Long OooOOOo = OooOOOo(sQLiteDatabase, oooO0o0);
        if (OooOOOo != null) {
            j = OooOOOo.longValue();
        } else {
            ContentValues contentValues = new ContentValues();
            contentValues.put("backend_name", oooO0o0.Wja3o2vx62());
            contentValues.put("priority", Integer.valueOf(C4757HISPj7KHQ7.HISPj7KHQ7(oooO0o0.DxDJysLV5r())));
            contentValues.put("next_request_ms", 0);
            if (oooO0o0.eyd3OXAZgV() != null) {
                contentValues.put("extras", Base64.encodeToString(oooO0o0.eyd3OXAZgV(), 0));
            }
            j = sQLiteDatabase.insert("transport_contexts", (String) null, contentValues);
        }
        int DxDJysLV5r = oooO.config.DxDJysLV5r();
        byte[] HISPj7KHQ7 = oooO00o.DxDJysLV5r().HISPj7KHQ7();
        boolean z = HISPj7KHQ7.length <= DxDJysLV5r;
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put(SDKConstants.PARAM_CONTEXT_CONTEXT_ID, Long.valueOf(j));
        contentValues2.put("transport_name", oooO00o.OooO0O0());
        contentValues2.put("timestamp_ms", Long.valueOf(oooO00o.BsUTWEAMAI()));
        contentValues2.put("uptime_ms", Long.valueOf(oooO00o.OooO0OO()));
        contentValues2.put("payload_encoding", oooO00o.DxDJysLV5r().Wja3o2vx62().HISPj7KHQ7());
        contentValues2.put("code", oooO00o.eyd3OXAZgV());
        contentValues2.put("num_attempts", 0);
        contentValues2.put("inline", Boolean.valueOf(z));
        contentValues2.put("payload", z ? HISPj7KHQ7 : new byte[0]);
        contentValues2.put("product_id", oooO00o.OyIbF7L6XB());
        contentValues2.put("pseudonymous_id", oooO00o.OooO00o());
        contentValues2.put("experiment_ids_clear_blob", oooO00o.R7N8DF4OVS());
        contentValues2.put("experiment_ids_encrypted_blob", oooO00o.cWbN6pumKk());
        long insert = sQLiteDatabase.insert("events", (String) null, contentValues2);
        if (!z) {
            int ceil = (int) Math.ceil(((double) HISPj7KHQ7.length) / ((double) DxDJysLV5r));
            for (int i = 1; i <= ceil; i++) {
                byte[] copyOfRange = Arrays.copyOfRange(HISPj7KHQ7, (i - 1) * DxDJysLV5r, Math.min(i * DxDJysLV5r, HISPj7KHQ7.length));
                ContentValues contentValues3 = new ContentValues();
                contentValues3.put("event_id", Long.valueOf(insert));
                contentValues3.put("sequence_num", Integer.valueOf(i));
                contentValues3.put("bytes", copyOfRange);
                sQLiteDatabase.insert("event_payloads", (String) null, contentValues3);
            }
        }
        for (Map.Entry entry : Collections.unmodifiableMap(oooO00o.Wja3o2vx62()).entrySet()) {
            ContentValues contentValues4 = new ContentValues();
            contentValues4.put("event_id", Long.valueOf(insert));
            contentValues4.put("name", (String) entry.getKey());
            contentValues4.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", (String) null, contentValues4);
        }
        return Long.valueOf(insert);
    }

    public static Long OooOOOo(SQLiteDatabase sQLiteDatabase, C4095OooO0o0 oooO0o0) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(new String[]{oooO0o0.Wja3o2vx62(), String.valueOf(C4757HISPj7KHQ7.HISPj7KHQ7(oooO0o0.DxDJysLV5r()))}));
        if (oooO0o0.eyd3OXAZgV() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(oooO0o0.eyd3OXAZgV(), 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor query = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), (String) null, (String) null, (String) null);
        try {
            Cursor cursor = query;
            return !cursor.moveToNext() ? null : Long.valueOf(cursor.getLong(0));
        } finally {
            query.close();
        }
    }

    public static C4049eyd3OXAZgV Oooo00O(String str) {
        return str == null ? PROTOBUF_ENCODING : new C4049eyd3OXAZgV(str);
    }

    public static Object Oooo0o(Cursor cursor, C4133OooO0oO oooO0oO) {
        try {
            return oooO0oO.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static String Oooo0o0(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            sb.append(((eyd3OXAZgV) it2.next()).Wja3o2vx62());
            if (it2.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static /* synthetic */ void OyIbF7L6XB(OooO oooO, SQLiteDatabase sQLiteDatabase) {
        oooO.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + oooO.wallClock.getTime()).execute();
    }

    /* JADX INFO: finally extract failed */
    public static ArrayList Wja3o2vx62(OooO oooO, C4095OooO0o0 oooO0o0, SQLiteDatabase sQLiteDatabase) {
        ArrayList OooOo0o = oooO.OooOo0o(sQLiteDatabase, oooO0o0, oooO.config.eyd3OXAZgV());
        for (Priority priority : Priority.values()) {
            if (priority != oooO0o0.DxDJysLV5r()) {
                int eyd3OXAZgV = oooO.config.eyd3OXAZgV() - OooOo0o.size();
                if (eyd3OXAZgV <= 0) {
                    break;
                }
                OooOo0o.addAll(oooO.OooOo0o(sQLiteDatabase, oooO0o0.BsUTWEAMAI(priority), eyd3OXAZgV));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < OooOo0o.size(); i++) {
            sb.append(((eyd3OXAZgV) OooOo0o.get(i)).Wja3o2vx62());
            if (i < OooOo0o.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor query = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), (String[]) null, (String) null, (String) null, (String) null);
        try {
            Cursor cursor = query;
            while (cursor.moveToNext()) {
                long j = cursor.getLong(0);
                Set set = (Set) hashMap.get(Long.valueOf(j));
                if (set == null) {
                    set = new HashSet();
                    hashMap.put(Long.valueOf(j), set);
                }
                set.add(new C4134OooO0oo(cursor.getString(1), cursor.getString(2)));
            }
            query.close();
            ListIterator listIterator = OooOo0o.listIterator();
            while (listIterator.hasNext()) {
                eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) listIterator.next();
                if (hashMap.containsKey(Long.valueOf(eyd3oxazgv.Wja3o2vx62()))) {
                    OyIbF7L6XB OooO0Oo = eyd3oxazgv.HISPj7KHQ7().OooO0Oo();
                    for (C4134OooO0oo oooO0oo : (Set) hashMap.get(Long.valueOf(eyd3oxazgv.Wja3o2vx62()))) {
                        OooO0Oo.HISPj7KHQ7(oooO0oo.HISPj7KHQ7, oooO0oo.Wja3o2vx62);
                    }
                    listIterator.set(new eyd3OXAZgV(eyd3oxazgv.Wja3o2vx62(), eyd3oxazgv.eyd3OXAZgV(), OooO0Oo.Wja3o2vx62()));
                }
            }
            return OooOo0o;
        } catch (Throwable th) {
            query.close();
            throw th;
        }
    }

    public static C4123Wja3o2vx62 eyd3OXAZgV(OooO oooO, HashMap hashMap, C4116HISPj7KHQ7 hISPj7KHQ7, Cursor cursor) {
        oooO.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            int i = cursor.getInt(1);
            LogEventDropped$Reason logEventDropped$Reason = LogEventDropped$Reason.REASON_UNKNOWN;
            if (i != logEventDropped$Reason.getNumber()) {
                LogEventDropped$Reason logEventDropped$Reason2 = LogEventDropped$Reason.MESSAGE_TOO_OLD;
                if (i != logEventDropped$Reason2.getNumber()) {
                    logEventDropped$Reason2 = LogEventDropped$Reason.CACHE_FULL;
                    if (i != logEventDropped$Reason2.getNumber()) {
                        logEventDropped$Reason2 = LogEventDropped$Reason.PAYLOAD_TOO_BIG;
                        if (i != logEventDropped$Reason2.getNumber()) {
                            logEventDropped$Reason2 = LogEventDropped$Reason.MAX_RETRIES_REACHED;
                            if (i != logEventDropped$Reason2.getNumber()) {
                                logEventDropped$Reason2 = LogEventDropped$Reason.INVALID_PAYLOD;
                                if (i != logEventDropped$Reason2.getNumber()) {
                                    logEventDropped$Reason2 = LogEventDropped$Reason.SERVER_ERROR;
                                    if (i != logEventDropped$Reason2.getNumber()) {
                                        C4126HISPj7KHQ7.HISPj7KHQ7(LOG_TAG, "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i));
                                    }
                                }
                            }
                        }
                    }
                }
                logEventDropped$Reason = logEventDropped$Reason2;
            }
            long j = cursor.getLong(2);
            if (!hashMap.containsKey(string)) {
                hashMap.put(string, new ArrayList());
            }
            int i2 = C4121R7N8DF4OVS.HISPj7KHQ7;
            C4114BsUTWEAMAI bsUTWEAMAI = new C4114BsUTWEAMAI();
            bsUTWEAMAI.eyd3OXAZgV(logEventDropped$Reason);
            bsUTWEAMAI.Wja3o2vx62(j);
            ((List) hashMap.get(string)).add(bsUTWEAMAI.HISPj7KHQ7());
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            int i3 = C4122SJowARcXwM.HISPj7KHQ7;
            C4124cWbN6pumKk cwbn6pumkk = new C4124cWbN6pumKk();
            cwbn6pumkk.eyd3OXAZgV((String) entry.getKey());
            cwbn6pumkk.Wja3o2vx62((List) entry.getValue());
            hISPj7KHQ7.HISPj7KHQ7(cwbn6pumkk.HISPj7KHQ7());
        }
        hISPj7KHQ7.BsUTWEAMAI((C4119OooO0OO) oooO.OooOOoo(new OooO0o(oooO.wallClock.getTime())));
        int i4 = C4115DxDJysLV5r.HISPj7KHQ7;
        C4125eyd3OXAZgV eyd3oxazgv = new C4125eyd3OXAZgV();
        int i5 = C4117OooO00o.HISPj7KHQ7;
        C4120OyIbF7L6XB oyIbF7L6XB = new C4120OyIbF7L6XB();
        oyIbF7L6XB.Wja3o2vx62(oooO.OooO0oo().compileStatement("PRAGMA page_size").simpleQueryForLong() * oooO.OooO0oo().compileStatement("PRAGMA page_count").simpleQueryForLong());
        oyIbF7L6XB.eyd3OXAZgV(R7N8DF4OVS.HISPj7KHQ7.BsUTWEAMAI());
        eyd3oxazgv.Wja3o2vx62(oyIbF7L6XB.HISPj7KHQ7());
        hISPj7KHQ7.DxDJysLV5r(eyd3oxazgv.HISPj7KHQ7());
        hISPj7KHQ7.eyd3OXAZgV((String) oooO.packageName.get());
        return hISPj7KHQ7.Wja3o2vx62();
    }

    public final int OooO0O0() {
        Cursor rawQuery;
        long time = this.wallClock.getTime() - this.config.Wja3o2vx62();
        SQLiteDatabase OooO0oo = OooO0oo();
        OooO0oo.beginTransaction();
        try {
            String[] strArr = {String.valueOf(time)};
            rawQuery = OooO0oo.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
            Cursor cursor = rawQuery;
            while (cursor.moveToNext()) {
                int i = cursor.getInt(0);
                OooOoOO((long) i, LogEventDropped$Reason.MESSAGE_TOO_OLD, cursor.getString(1));
            }
            rawQuery.close();
            int delete = OooO0oo.delete("events", "timestamp_ms < ?", strArr);
            OooO0oo.setTransactionSuccessful();
            OooO0oo.endTransaction();
            return delete;
        } catch (Throwable th) {
            OooO0oo.endTransaction();
            throw th;
        }
    }

    public final SQLiteDatabase OooO0oo() {
        OooOOO0 oooOOO0 = this.schemaManager;
        Objects.requireNonNull(oooOOO0);
        long time = this.monotonicClock.getTime();
        while (true) {
            try {
                return oooOOO0.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (this.monotonicClock.getTime() < ((long) this.config.HISPj7KHQ7()) + time) {
                    SystemClock.sleep(50);
                } else {
                    throw new SynchronizationException("Timed out while trying to open db.", e);
                }
            }
        }
    }

    /* JADX INFO: finally extract failed */
    public final long OooOOO(C4099OooOOOo oooOOOo) {
        Cursor rawQuery = OooO0oo().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{oooOOOo.Wja3o2vx62(), String.valueOf(C4757HISPj7KHQ7.HISPj7KHQ7(oooOOOo.DxDJysLV5r()))});
        try {
            Cursor cursor = rawQuery;
            Long valueOf = cursor.moveToNext() ? Long.valueOf(cursor.getLong(0)) : 0L;
            rawQuery.close();
            return valueOf.longValue();
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    public final Object OooOOoo(C4133OooO0oO oooO0oO) {
        SQLiteDatabase OooO0oo = OooO0oo();
        OooO0oo.beginTransaction();
        try {
            Object apply = oooO0oO.apply(OooO0oo);
            OooO0oo.setTransactionSuccessful();
            return apply;
        } finally {
            OooO0oo.endTransaction();
        }
    }

    public final ArrayList OooOo0o(SQLiteDatabase sQLiteDatabase, C4095OooO0o0 oooO0o0, int i) {
        ArrayList arrayList = new ArrayList();
        Long OooOOOo = OooOOOo(sQLiteDatabase, oooO0o0);
        if (OooOOOo == null) {
            return arrayList;
        }
        Oooo0o(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{OooOOOo.toString()}, (String) null, (String) null, (String) null, String.valueOf(i)), new oOOO0O0O.o00o0000.OyIbF7L6XB(this, 10, arrayList, oooO0o0));
        return arrayList;
    }

    public final void OooOoOO(long j, LogEventDropped$Reason logEventDropped$Reason, String str) {
        OooOOoo(new oOOO0O0O.o0OOo00.OyIbF7L6XB((Object) str, j, (Object) logEventDropped$Reason));
    }

    public final Object Oooo000(C4136HISPj7KHQ7 hISPj7KHQ7) {
        SQLiteDatabase OooO0oo = OooO0oo();
        long time = this.monotonicClock.getTime();
        while (true) {
            try {
                OooO0oo.beginTransaction();
                try {
                    Object execute = hISPj7KHQ7.execute();
                    OooO0oo.setTransactionSuccessful();
                    return execute;
                } finally {
                    OooO0oo.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (this.monotonicClock.getTime() < ((long) this.config.HISPj7KHQ7()) + time) {
                    SystemClock.sleep(50);
                } else {
                    throw new SynchronizationException("Timed out while trying to acquire the lock.", e);
                }
            }
        }
    }

    public final void close() {
        this.schemaManager.close();
    }
}
