package oOOO0O0O.o00o0oO;

import android.database.Cursor;
import androidx.room.BsUTWEAMAI;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.impl.model.WorkSpec;
import java.util.ArrayList;
import oOOO0O0O.o00OoOO0.C2484OooOooO;
import oOOO0O0O.o00OoOO0.C2486Oooo00O;
import oOOO0O0O.o00OoOO0.C2491R7N8DF4OVS;
import oOOO0O0O.o00OoOO0.C2494cWbN6pumKk;
import oOOO0O0O.o00Ooo0o.C2624OooO00o;
import oOOO0O0O.o00o0Oo0.C2819BsUTWEAMAI;
import oOOO0O0O.o00o0Oo0.C2847cWbN6pumKk;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

/* renamed from: oOOO0O0O.o00o0oO.OooO0oo  reason: case insensitive filesystem */
public final class C2901OooO0oo implements C2898OooO0o {
    private final BsUTWEAMAI __db;
    private final C2494cWbN6pumKk __insertionAdapterOfWorkSpec;
    private final C2486Oooo00O __preparedStmtOfDelete;
    private final C2486Oooo00O __preparedStmtOfIncrementGeneration;
    private final C2486Oooo00O __preparedStmtOfIncrementPeriodCount;
    private final C2486Oooo00O __preparedStmtOfIncrementWorkSpecRunAttemptCount;
    private final C2486Oooo00O __preparedStmtOfMarkWorkSpecScheduled;
    private final C2486Oooo00O __preparedStmtOfPruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast;
    private final C2486Oooo00O __preparedStmtOfResetScheduledState;
    private final C2486Oooo00O __preparedStmtOfResetWorkSpecRunAttemptCount;
    private final C2486Oooo00O __preparedStmtOfSetLastEnqueuedTime;
    private final C2486Oooo00O __preparedStmtOfSetOutput;
    private final C2486Oooo00O __preparedStmtOfSetState;
    private final C2491R7N8DF4OVS __updateAdapterOfWorkSpec;

    public C2901OooO0oo(BsUTWEAMAI bsUTWEAMAI) {
        this.__db = bsUTWEAMAI;
        this.__insertionAdapterOfWorkSpec = new C2907Wja3o2vx62(bsUTWEAMAI, 5);
        this.__updateAdapterOfWorkSpec = new C2900OooO0oO(bsUTWEAMAI, 0);
        this.__preparedStmtOfDelete = new com.moloco.sdk.acm.db.BsUTWEAMAI(bsUTWEAMAI, 10);
        this.__preparedStmtOfSetState = new com.moloco.sdk.acm.db.BsUTWEAMAI(bsUTWEAMAI, 11);
        this.__preparedStmtOfIncrementPeriodCount = new com.moloco.sdk.acm.db.BsUTWEAMAI(bsUTWEAMAI, 12);
        this.__preparedStmtOfSetOutput = new com.moloco.sdk.acm.db.BsUTWEAMAI(bsUTWEAMAI, 13);
        this.__preparedStmtOfSetLastEnqueuedTime = new com.moloco.sdk.acm.db.BsUTWEAMAI(bsUTWEAMAI, 14);
        this.__preparedStmtOfIncrementWorkSpecRunAttemptCount = new com.moloco.sdk.acm.db.BsUTWEAMAI(bsUTWEAMAI, 15);
        this.__preparedStmtOfResetWorkSpecRunAttemptCount = new com.moloco.sdk.acm.db.BsUTWEAMAI(bsUTWEAMAI, 16);
        this.__preparedStmtOfMarkWorkSpecScheduled = new com.moloco.sdk.acm.db.BsUTWEAMAI(bsUTWEAMAI, 6);
        this.__preparedStmtOfResetScheduledState = new com.moloco.sdk.acm.db.BsUTWEAMAI(bsUTWEAMAI, 7);
        this.__preparedStmtOfPruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast = new com.moloco.sdk.acm.db.BsUTWEAMAI(bsUTWEAMAI, 8);
        this.__preparedStmtOfIncrementGeneration = new com.moloco.sdk.acm.db.BsUTWEAMAI(bsUTWEAMAI, 9);
    }

    public final ArrayList BsUTWEAMAI(long j) {
        C2484OooOooO oooOooO;
        boolean z;
        int i;
        boolean z2;
        int i2;
        boolean z3;
        int i3;
        boolean z4;
        int i4;
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(1, "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
        Wja3o2vx62.ooOO(1, j);
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            int OooOoOO = C4651Wja3o2vx62.OooOoOO(o00000o0, "id");
            int OooOoOO2 = C4651Wja3o2vx62.OooOoOO(o00000o0, "state");
            int OooOoOO3 = C4651Wja3o2vx62.OooOoOO(o00000o0, "worker_class_name");
            int OooOoOO4 = C4651Wja3o2vx62.OooOoOO(o00000o0, "input_merger_class_name");
            int OooOoOO5 = C4651Wja3o2vx62.OooOoOO(o00000o0, "input");
            int OooOoOO6 = C4651Wja3o2vx62.OooOoOO(o00000o0, "output");
            int OooOoOO7 = C4651Wja3o2vx62.OooOoOO(o00000o0, "initial_delay");
            int OooOoOO8 = C4651Wja3o2vx62.OooOoOO(o00000o0, "interval_duration");
            int OooOoOO9 = C4651Wja3o2vx62.OooOoOO(o00000o0, "flex_duration");
            int OooOoOO10 = C4651Wja3o2vx62.OooOoOO(o00000o0, "run_attempt_count");
            int OooOoOO11 = C4651Wja3o2vx62.OooOoOO(o00000o0, "backoff_policy");
            int OooOoOO12 = C4651Wja3o2vx62.OooOoOO(o00000o0, "backoff_delay_duration");
            int OooOoOO13 = C4651Wja3o2vx62.OooOoOO(o00000o0, "last_enqueue_time");
            int OooOoOO14 = C4651Wja3o2vx62.OooOoOO(o00000o0, "minimum_retention_duration");
            oooOooO = Wja3o2vx62;
            try {
                int OooOoOO15 = C4651Wja3o2vx62.OooOoOO(o00000o0, "schedule_requested_at");
                int OooOoOO16 = C4651Wja3o2vx62.OooOoOO(o00000o0, "run_in_foreground");
                int OooOoOO17 = C4651Wja3o2vx62.OooOoOO(o00000o0, "out_of_quota_policy");
                int OooOoOO18 = C4651Wja3o2vx62.OooOoOO(o00000o0, "period_count");
                int OooOoOO19 = C4651Wja3o2vx62.OooOoOO(o00000o0, "generation");
                int OooOoOO20 = C4651Wja3o2vx62.OooOoOO(o00000o0, "required_network_type");
                int OooOoOO21 = C4651Wja3o2vx62.OooOoOO(o00000o0, "requires_charging");
                int OooOoOO22 = C4651Wja3o2vx62.OooOoOO(o00000o0, "requires_device_idle");
                int OooOoOO23 = C4651Wja3o2vx62.OooOoOO(o00000o0, "requires_battery_not_low");
                int OooOoOO24 = C4651Wja3o2vx62.OooOoOO(o00000o0, "requires_storage_not_low");
                int OooOoOO25 = C4651Wja3o2vx62.OooOoOO(o00000o0, "trigger_content_update_delay");
                int OooOoOO26 = C4651Wja3o2vx62.OooOoOO(o00000o0, "trigger_max_content_delay");
                int OooOoOO27 = C4651Wja3o2vx62.OooOoOO(o00000o0, "content_uri_triggers");
                int i5 = OooOoOO14;
                ArrayList arrayList = new ArrayList(o00000o0.getCount());
                while (o00000o0.moveToNext()) {
                    byte[] bArr = null;
                    String string = o00000o0.isNull(OooOoOO) ? null : o00000o0.getString(OooOoOO);
                    WorkInfo$State Oooo0o = C8259OooOO0O.Oooo0o(o00000o0.getInt(OooOoOO2));
                    String string2 = o00000o0.isNull(OooOoOO3) ? null : o00000o0.getString(OooOoOO3);
                    String string3 = o00000o0.isNull(OooOoOO4) ? null : o00000o0.getString(OooOoOO4);
                    C2847cWbN6pumKk HISPj7KHQ7 = C2847cWbN6pumKk.HISPj7KHQ7(o00000o0.isNull(OooOoOO5) ? null : o00000o0.getBlob(OooOoOO5));
                    C2847cWbN6pumKk HISPj7KHQ72 = C2847cWbN6pumKk.HISPj7KHQ7(o00000o0.isNull(OooOoOO6) ? null : o00000o0.getBlob(OooOoOO6));
                    long j2 = o00000o0.getLong(OooOoOO7);
                    long j3 = o00000o0.getLong(OooOoOO8);
                    long j4 = o00000o0.getLong(OooOoOO9);
                    int i6 = o00000o0.getInt(OooOoOO10);
                    BackoffPolicy Oooo0O0 = C8259OooOO0O.Oooo0O0(o00000o0.getInt(OooOoOO11));
                    long j5 = o00000o0.getLong(OooOoOO12);
                    long j6 = o00000o0.getLong(OooOoOO13);
                    int i7 = i5;
                    long j7 = o00000o0.getLong(i7);
                    int i8 = OooOoOO;
                    int i9 = OooOoOO15;
                    long j8 = o00000o0.getLong(i9);
                    OooOoOO15 = i9;
                    int i10 = OooOoOO16;
                    int i11 = o00000o0.getInt(i10);
                    OooOoOO16 = i10;
                    int i12 = OooOoOO17;
                    boolean z5 = i11 != 0;
                    OutOfQuotaPolicy Oooo0o0 = C8259OooOO0O.Oooo0o0(o00000o0.getInt(i12));
                    OooOoOO17 = i12;
                    int i13 = OooOoOO18;
                    int i14 = o00000o0.getInt(i13);
                    OooOoOO18 = i13;
                    int i15 = OooOoOO19;
                    int i16 = o00000o0.getInt(i15);
                    OooOoOO19 = i15;
                    int i17 = OooOoOO20;
                    NetworkType Oooo0OO = C8259OooOO0O.Oooo0OO(o00000o0.getInt(i17));
                    OooOoOO20 = i17;
                    int i18 = OooOoOO21;
                    if (o00000o0.getInt(i18) != 0) {
                        OooOoOO21 = i18;
                        i = OooOoOO22;
                        z = true;
                    } else {
                        OooOoOO21 = i18;
                        i = OooOoOO22;
                        z = false;
                    }
                    if (o00000o0.getInt(i) != 0) {
                        OooOoOO22 = i;
                        i2 = OooOoOO23;
                        z2 = true;
                    } else {
                        OooOoOO22 = i;
                        i2 = OooOoOO23;
                        z2 = false;
                    }
                    if (o00000o0.getInt(i2) != 0) {
                        OooOoOO23 = i2;
                        i3 = OooOoOO24;
                        z3 = true;
                    } else {
                        OooOoOO23 = i2;
                        i3 = OooOoOO24;
                        z3 = false;
                    }
                    if (o00000o0.getInt(i3) != 0) {
                        OooOoOO24 = i3;
                        i4 = OooOoOO25;
                        z4 = true;
                    } else {
                        OooOoOO24 = i3;
                        i4 = OooOoOO25;
                        z4 = false;
                    }
                    long j9 = o00000o0.getLong(i4);
                    OooOoOO25 = i4;
                    int i19 = OooOoOO26;
                    long j10 = o00000o0.getLong(i19);
                    OooOoOO26 = i19;
                    int i20 = OooOoOO27;
                    if (!o00000o0.isNull(i20)) {
                        bArr = o00000o0.getBlob(i20);
                    }
                    OooOoOO27 = i20;
                    arrayList.add(new WorkSpec(string, Oooo0o, string2, string3, HISPj7KHQ7, HISPj7KHQ72, j2, j3, j4, new C2819BsUTWEAMAI(Oooo0OO, z, z2, z3, z4, j9, j10, C8259OooOO0O.OooO0o0(bArr)), i6, Oooo0O0, j5, j6, j7, j8, z5, Oooo0o0, i14, i16));
                    OooOoOO = i8;
                    i5 = i7;
                }
                o00000o0.close();
                oooOooO.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                o00000o0.close();
                oooOooO.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            oooOooO = Wja3o2vx62;
            o00000o0.close();
            oooOooO.release();
            throw th;
        }
    }

    public final ArrayList DxDJysLV5r(String str) {
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(1, "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
        if (str == null) {
            Wja3o2vx62.o0OO00O(1);
        } else {
            Wja3o2vx62.OoooOo0(1, str);
        }
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            ArrayList arrayList = new ArrayList(o00000o0.getCount());
            while (o00000o0.moveToNext()) {
                arrayList.add(C2847cWbN6pumKk.HISPj7KHQ7(o00000o0.isNull(0) ? null : o00000o0.getBlob(0)));
            }
            return arrayList;
        } finally {
            o00000o0.close();
            Wja3o2vx62.release();
        }
    }

    public final void HISPj7KHQ7(String str) {
        this.__db.BsUTWEAMAI();
        C2624OooO00o HISPj7KHQ7 = this.__preparedStmtOfDelete.HISPj7KHQ7();
        if (str == null) {
            HISPj7KHQ7.o0OO00O(1);
        } else {
            HISPj7KHQ7.OoooOo0(1, str);
        }
        this.__db.R7N8DF4OVS();
        try {
            HISPj7KHQ7.OooO();
            this.__db.OooOo0();
        } finally {
            this.__db.OooO00o();
            this.__preparedStmtOfDelete.DxDJysLV5r(HISPj7KHQ7);
        }
    }

    public final int OooO() {
        this.__db.BsUTWEAMAI();
        C2624OooO00o HISPj7KHQ7 = this.__preparedStmtOfResetScheduledState.HISPj7KHQ7();
        this.__db.R7N8DF4OVS();
        try {
            int OooO = HISPj7KHQ7.OooO();
            this.__db.OooOo0();
            return OooO;
        } finally {
            this.__db.OooO00o();
            this.__preparedStmtOfResetScheduledState.DxDJysLV5r(HISPj7KHQ7);
        }
    }

    public final ArrayList OooO00o(String str) {
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
        if (str == null) {
            Wja3o2vx62.o0OO00O(1);
        } else {
            Wja3o2vx62.OoooOo0(1, str);
        }
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            ArrayList arrayList = new ArrayList(o00000o0.getCount());
            while (o00000o0.moveToNext()) {
                arrayList.add(o00000o0.isNull(0) ? null : o00000o0.getString(0));
            }
            return arrayList;
        } finally {
            o00000o0.close();
            Wja3o2vx62.release();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v1, resolved type: androidx.work.impl.model.WorkSpec} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v2, resolved type: byte[]} */
    /* JADX WARNING: type inference failed for: r29v0 */
    /* JADX WARNING: type inference failed for: r30v1, types: [androidx.work.impl.model.WorkSpec] */
    /* JADX WARNING: type inference failed for: r29v5 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.work.impl.model.WorkSpec OooO0O0(java.lang.String r59) {
        /*
            r58 = this;
            r1 = r58
            r0 = r59
            java.lang.String r2 = "SELECT * FROM workspec WHERE id=?"
            r3 = 1
            oOOO0O0O.o00OoOO0.OooOooO r2 = oOOO0O0O.o00OoOO0.C2484OooOooO.Wja3o2vx62(r3, r2)
            if (r0 != 0) goto L_0x0011
            r2.o0OO00O(r3)
            goto L_0x0014
        L_0x0011:
            r2.OoooOo0(r3, r0)
        L_0x0014:
            androidx.room.BsUTWEAMAI r0 = r1.__db
            r0.BsUTWEAMAI()
            androidx.room.BsUTWEAMAI r0 = r1.__db
            android.database.Cursor r4 = oOOO0O0O.o0OoooOo.C5505OooOOO0.o00000o0(r0, r2)
            java.lang.String r0 = "id"
            int r0 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r0)     // Catch:{ all -> 0x01fb }
            java.lang.String r5 = "state"
            int r5 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r5)     // Catch:{ all -> 0x01fb }
            java.lang.String r6 = "worker_class_name"
            int r6 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r6)     // Catch:{ all -> 0x01fb }
            java.lang.String r7 = "input_merger_class_name"
            int r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r7)     // Catch:{ all -> 0x01fb }
            java.lang.String r8 = "input"
            int r8 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r8)     // Catch:{ all -> 0x01fb }
            java.lang.String r9 = "output"
            int r9 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r9)     // Catch:{ all -> 0x01fb }
            java.lang.String r10 = "initial_delay"
            int r10 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r10)     // Catch:{ all -> 0x01fb }
            java.lang.String r11 = "interval_duration"
            int r11 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r11)     // Catch:{ all -> 0x01fb }
            java.lang.String r12 = "flex_duration"
            int r12 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r12)     // Catch:{ all -> 0x01fb }
            java.lang.String r13 = "run_attempt_count"
            int r13 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r13)     // Catch:{ all -> 0x01fb }
            java.lang.String r14 = "backoff_policy"
            int r14 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r14)     // Catch:{ all -> 0x01fb }
            java.lang.String r15 = "backoff_delay_duration"
            int r15 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r15)     // Catch:{ all -> 0x01fb }
            java.lang.String r3 = "last_enqueue_time"
            int r3 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r3)     // Catch:{ all -> 0x01fb }
            java.lang.String r1 = "minimum_retention_duration"
            int r1 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r1)     // Catch:{ all -> 0x01fb }
            r16 = r2
            java.lang.String r2 = "schedule_requested_at"
            int r2 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r2)     // Catch:{ all -> 0x01f2 }
            r59 = r2
            java.lang.String r2 = "run_in_foreground"
            int r2 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r2)     // Catch:{ all -> 0x01f2 }
            r17 = r2
            java.lang.String r2 = "out_of_quota_policy"
            int r2 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r2)     // Catch:{ all -> 0x01f2 }
            r18 = r2
            java.lang.String r2 = "period_count"
            int r2 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r2)     // Catch:{ all -> 0x01f2 }
            r19 = r2
            java.lang.String r2 = "generation"
            int r2 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r2)     // Catch:{ all -> 0x01f2 }
            r20 = r2
            java.lang.String r2 = "required_network_type"
            int r2 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r2)     // Catch:{ all -> 0x01f2 }
            r21 = r2
            java.lang.String r2 = "requires_charging"
            int r2 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r2)     // Catch:{ all -> 0x01f2 }
            r22 = r2
            java.lang.String r2 = "requires_device_idle"
            int r2 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r2)     // Catch:{ all -> 0x01f2 }
            r23 = r2
            java.lang.String r2 = "requires_battery_not_low"
            int r2 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r2)     // Catch:{ all -> 0x01f2 }
            r24 = r2
            java.lang.String r2 = "requires_storage_not_low"
            int r2 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r2)     // Catch:{ all -> 0x01f2 }
            r25 = r2
            java.lang.String r2 = "trigger_content_update_delay"
            int r2 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r2)     // Catch:{ all -> 0x01f2 }
            r26 = r2
            java.lang.String r2 = "trigger_max_content_delay"
            int r2 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r2)     // Catch:{ all -> 0x01f2 }
            r27 = r2
            java.lang.String r2 = "content_uri_triggers"
            int r2 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r4, r2)     // Catch:{ all -> 0x01f2 }
            boolean r28 = r4.moveToFirst()     // Catch:{ all -> 0x01f2 }
            r29 = 0
            if (r28 == 0) goto L_0x01f4
            boolean r28 = r4.isNull(r0)     // Catch:{ all -> 0x01f2 }
            if (r28 == 0) goto L_0x00ec
            r31 = r29
            goto L_0x00f2
        L_0x00ec:
            java.lang.String r0 = r4.getString(r0)     // Catch:{ all -> 0x01f2 }
            r31 = r0
        L_0x00f2:
            int r0 = r4.getInt(r5)     // Catch:{ all -> 0x01f2 }
            androidx.work.WorkInfo$State r32 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.Oooo0o(r0)     // Catch:{ all -> 0x01f2 }
            boolean r0 = r4.isNull(r6)     // Catch:{ all -> 0x01f2 }
            if (r0 == 0) goto L_0x0103
            r33 = r29
            goto L_0x0109
        L_0x0103:
            java.lang.String r0 = r4.getString(r6)     // Catch:{ all -> 0x01f2 }
            r33 = r0
        L_0x0109:
            boolean r0 = r4.isNull(r7)     // Catch:{ all -> 0x01f2 }
            if (r0 == 0) goto L_0x0112
            r34 = r29
            goto L_0x0118
        L_0x0112:
            java.lang.String r0 = r4.getString(r7)     // Catch:{ all -> 0x01f2 }
            r34 = r0
        L_0x0118:
            boolean r0 = r4.isNull(r8)     // Catch:{ all -> 0x01f2 }
            if (r0 == 0) goto L_0x0121
            r0 = r29
            goto L_0x0125
        L_0x0121:
            byte[] r0 = r4.getBlob(r8)     // Catch:{ all -> 0x01f2 }
        L_0x0125:
            oOOO0O0O.o00o0Oo0.cWbN6pumKk r35 = oOOO0O0O.o00o0Oo0.C2847cWbN6pumKk.HISPj7KHQ7(r0)     // Catch:{ all -> 0x01f2 }
            boolean r0 = r4.isNull(r9)     // Catch:{ all -> 0x01f2 }
            if (r0 == 0) goto L_0x0132
            r0 = r29
            goto L_0x0136
        L_0x0132:
            byte[] r0 = r4.getBlob(r9)     // Catch:{ all -> 0x01f2 }
        L_0x0136:
            oOOO0O0O.o00o0Oo0.cWbN6pumKk r36 = oOOO0O0O.o00o0Oo0.C2847cWbN6pumKk.HISPj7KHQ7(r0)     // Catch:{ all -> 0x01f2 }
            long r37 = r4.getLong(r10)     // Catch:{ all -> 0x01f2 }
            long r39 = r4.getLong(r11)     // Catch:{ all -> 0x01f2 }
            long r41 = r4.getLong(r12)     // Catch:{ all -> 0x01f2 }
            int r44 = r4.getInt(r13)     // Catch:{ all -> 0x01f2 }
            int r0 = r4.getInt(r14)     // Catch:{ all -> 0x01f2 }
            androidx.work.BackoffPolicy r45 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.Oooo0O0(r0)     // Catch:{ all -> 0x01f2 }
            long r46 = r4.getLong(r15)     // Catch:{ all -> 0x01f2 }
            long r48 = r4.getLong(r3)     // Catch:{ all -> 0x01f2 }
            long r50 = r4.getLong(r1)     // Catch:{ all -> 0x01f2 }
            r0 = r59
            long r52 = r4.getLong(r0)     // Catch:{ all -> 0x01f2 }
            r0 = r17
            int r0 = r4.getInt(r0)     // Catch:{ all -> 0x01f2 }
            r1 = 0
            if (r0 == 0) goto L_0x0172
            r0 = r18
            r54 = 1
            goto L_0x0176
        L_0x0172:
            r54 = r1
            r0 = r18
        L_0x0176:
            int r0 = r4.getInt(r0)     // Catch:{ all -> 0x01f2 }
            androidx.work.OutOfQuotaPolicy r55 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.Oooo0o0(r0)     // Catch:{ all -> 0x01f2 }
            r0 = r19
            int r56 = r4.getInt(r0)     // Catch:{ all -> 0x01f2 }
            r0 = r20
            int r57 = r4.getInt(r0)     // Catch:{ all -> 0x01f2 }
            r0 = r21
            int r0 = r4.getInt(r0)     // Catch:{ all -> 0x01f2 }
            androidx.work.NetworkType r6 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.Oooo0OO(r0)     // Catch:{ all -> 0x01f2 }
            r0 = r22
            int r0 = r4.getInt(r0)     // Catch:{ all -> 0x01f2 }
            if (r0 == 0) goto L_0x01a0
            r0 = r23
            r7 = 1
            goto L_0x01a3
        L_0x01a0:
            r7 = r1
            r0 = r23
        L_0x01a3:
            int r0 = r4.getInt(r0)     // Catch:{ all -> 0x01f2 }
            if (r0 == 0) goto L_0x01ad
            r0 = r24
            r8 = 1
            goto L_0x01b0
        L_0x01ad:
            r8 = r1
            r0 = r24
        L_0x01b0:
            int r0 = r4.getInt(r0)     // Catch:{ all -> 0x01f2 }
            if (r0 == 0) goto L_0x01ba
            r0 = r25
            r9 = 1
            goto L_0x01bd
        L_0x01ba:
            r9 = r1
            r0 = r25
        L_0x01bd:
            int r0 = r4.getInt(r0)     // Catch:{ all -> 0x01f2 }
            if (r0 == 0) goto L_0x01c7
            r0 = r26
            r10 = 1
            goto L_0x01ca
        L_0x01c7:
            r10 = r1
            r0 = r26
        L_0x01ca:
            long r11 = r4.getLong(r0)     // Catch:{ all -> 0x01f2 }
            r0 = r27
            long r13 = r4.getLong(r0)     // Catch:{ all -> 0x01f2 }
            boolean r0 = r4.isNull(r2)     // Catch:{ all -> 0x01f2 }
            if (r0 == 0) goto L_0x01db
            goto L_0x01df
        L_0x01db:
            byte[] r29 = r4.getBlob(r2)     // Catch:{ all -> 0x01f2 }
        L_0x01df:
            java.util.LinkedHashSet r15 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooO0o0(r29)     // Catch:{ all -> 0x01f2 }
            oOOO0O0O.o00o0Oo0.BsUTWEAMAI r43 = new oOOO0O0O.o00o0Oo0.BsUTWEAMAI     // Catch:{ all -> 0x01f2 }
            r5 = r43
            r5.<init>(r6, r7, r8, r9, r10, r11, r13, r15)     // Catch:{ all -> 0x01f2 }
            androidx.work.impl.model.WorkSpec r29 = new androidx.work.impl.model.WorkSpec     // Catch:{ all -> 0x01f2 }
            r30 = r29
            r30.<init>(r31, r32, r33, r34, r35, r36, r37, r39, r41, r43, r44, r45, r46, r48, r50, r52, r54, r55, r56, r57)     // Catch:{ all -> 0x01f2 }
            goto L_0x01f4
        L_0x01f2:
            r0 = move-exception
            goto L_0x01fe
        L_0x01f4:
            r4.close()
            r16.release()
            return r29
        L_0x01fb:
            r0 = move-exception
            r16 = r2
        L_0x01fe:
            r4.close()
            r16.release()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o0oO.C2901OooO0oo.OooO0O0(java.lang.String):androidx.work.impl.model.WorkSpec");
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [oOOO0O0O.o00o0oO.OooO0o0, java.lang.Object] */
    public final ArrayList OooO0OO(String str) {
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            Wja3o2vx62.o0OO00O(1);
        } else {
            Wja3o2vx62.OoooOo0(1, str);
        }
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            ArrayList arrayList = new ArrayList(o00000o0.getCount());
            while (o00000o0.moveToNext()) {
                String string = o00000o0.isNull(0) ? null : o00000o0.getString(0);
                WorkInfo$State Oooo0o = C8259OooOO0O.Oooo0o(o00000o0.getInt(1));
                C8255OooO0o0.OooOOO0(string, "id");
                C8255OooO0o0.OooOOO0(Oooo0o, "state");
                ? obj = new Object();
                obj.HISPj7KHQ7 = string;
                obj.Wja3o2vx62 = Oooo0o;
                arrayList.add(obj);
            }
            return arrayList;
        } finally {
            o00000o0.close();
            Wja3o2vx62.release();
        }
    }

    public final boolean OooO0Oo() {
        boolean z = false;
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            if (o00000o0.moveToFirst() && o00000o0.getInt(0) != 0) {
                z = true;
            }
            return z;
        } finally {
            o00000o0.close();
            Wja3o2vx62.release();
        }
    }

    public final int OooO0o(String str) {
        this.__db.BsUTWEAMAI();
        C2624OooO00o HISPj7KHQ7 = this.__preparedStmtOfIncrementWorkSpecRunAttemptCount.HISPj7KHQ7();
        if (str == null) {
            HISPj7KHQ7.o0OO00O(1);
        } else {
            HISPj7KHQ7.OoooOo0(1, str);
        }
        this.__db.R7N8DF4OVS();
        try {
            int OooO = HISPj7KHQ7.OooO();
            this.__db.OooOo0();
            return OooO;
        } finally {
            this.__db.OooO00o();
            this.__preparedStmtOfIncrementWorkSpecRunAttemptCount.DxDJysLV5r(HISPj7KHQ7);
        }
    }

    public final void OooO0o0(String str) {
        this.__db.BsUTWEAMAI();
        C2624OooO00o HISPj7KHQ7 = this.__preparedStmtOfIncrementPeriodCount.HISPj7KHQ7();
        if (str == null) {
            HISPj7KHQ7.o0OO00O(1);
        } else {
            HISPj7KHQ7.OoooOo0(1, str);
        }
        this.__db.R7N8DF4OVS();
        try {
            HISPj7KHQ7.OooO();
            this.__db.OooOo0();
        } finally {
            this.__db.OooO00o();
            this.__preparedStmtOfIncrementPeriodCount.DxDJysLV5r(HISPj7KHQ7);
        }
    }

    public final void OooO0oO(WorkSpec workSpec) {
        this.__db.BsUTWEAMAI();
        this.__db.R7N8DF4OVS();
        try {
            this.__insertionAdapterOfWorkSpec.R7N8DF4OVS(workSpec);
            this.__db.OooOo0();
        } finally {
            this.__db.OooO00o();
        }
    }

    public final int OooO0oo(long j, String str) {
        this.__db.BsUTWEAMAI();
        C2624OooO00o HISPj7KHQ7 = this.__preparedStmtOfMarkWorkSpecScheduled.HISPj7KHQ7();
        HISPj7KHQ7.ooOO(1, j);
        if (str == null) {
            HISPj7KHQ7.o0OO00O(2);
        } else {
            HISPj7KHQ7.OoooOo0(2, str);
        }
        this.__db.R7N8DF4OVS();
        try {
            int OooO = HISPj7KHQ7.OooO();
            this.__db.OooOo0();
            return OooO;
        } finally {
            this.__db.OooO00o();
            this.__preparedStmtOfMarkWorkSpecScheduled.DxDJysLV5r(HISPj7KHQ7);
        }
    }

    public final int OooOO0(String str) {
        this.__db.BsUTWEAMAI();
        C2624OooO00o HISPj7KHQ7 = this.__preparedStmtOfResetWorkSpecRunAttemptCount.HISPj7KHQ7();
        if (str == null) {
            HISPj7KHQ7.o0OO00O(1);
        } else {
            HISPj7KHQ7.OoooOo0(1, str);
        }
        this.__db.R7N8DF4OVS();
        try {
            int OooO = HISPj7KHQ7.OooO();
            this.__db.OooOo0();
            return OooO;
        } finally {
            this.__db.OooO00o();
            this.__preparedStmtOfResetWorkSpecRunAttemptCount.DxDJysLV5r(HISPj7KHQ7);
        }
    }

    public final void OooOO0O(long j, String str) {
        this.__db.BsUTWEAMAI();
        C2624OooO00o HISPj7KHQ7 = this.__preparedStmtOfSetLastEnqueuedTime.HISPj7KHQ7();
        HISPj7KHQ7.ooOO(1, j);
        if (str == null) {
            HISPj7KHQ7.o0OO00O(2);
        } else {
            HISPj7KHQ7.OoooOo0(2, str);
        }
        this.__db.R7N8DF4OVS();
        try {
            HISPj7KHQ7.OooO();
            this.__db.OooOo0();
        } finally {
            this.__db.OooO00o();
            this.__preparedStmtOfSetLastEnqueuedTime.DxDJysLV5r(HISPj7KHQ7);
        }
    }

    public final void OooOO0o(String str, C2847cWbN6pumKk cwbn6pumkk) {
        this.__db.BsUTWEAMAI();
        C2624OooO00o HISPj7KHQ7 = this.__preparedStmtOfSetOutput.HISPj7KHQ7();
        byte[] eyd3OXAZgV = C2847cWbN6pumKk.eyd3OXAZgV(cwbn6pumkk);
        if (eyd3OXAZgV == null) {
            HISPj7KHQ7.o0OO00O(1);
        } else {
            HISPj7KHQ7.o00o0O(1, eyd3OXAZgV);
        }
        if (str == null) {
            HISPj7KHQ7.o0OO00O(2);
        } else {
            HISPj7KHQ7.OoooOo0(2, str);
        }
        this.__db.R7N8DF4OVS();
        try {
            HISPj7KHQ7.OooO();
            this.__db.OooOo0();
        } finally {
            this.__db.OooO00o();
            this.__preparedStmtOfSetOutput.DxDJysLV5r(HISPj7KHQ7);
        }
    }

    public final int OooOOO0(WorkInfo$State workInfo$State, String str) {
        this.__db.BsUTWEAMAI();
        C2624OooO00o HISPj7KHQ7 = this.__preparedStmtOfSetState.HISPj7KHQ7();
        HISPj7KHQ7.ooOO(1, (long) C8259OooOO0O.oo000o(workInfo$State));
        if (str == null) {
            HISPj7KHQ7.o0OO00O(2);
        } else {
            HISPj7KHQ7.OoooOo0(2, str);
        }
        this.__db.R7N8DF4OVS();
        try {
            int OooO = HISPj7KHQ7.OooO();
            this.__db.OooOo0();
            return OooO;
        } finally {
            this.__db.OooO00o();
            this.__preparedStmtOfSetState.DxDJysLV5r(HISPj7KHQ7);
        }
    }

    public final ArrayList OyIbF7L6XB(String str) {
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            Wja3o2vx62.o0OO00O(1);
        } else {
            Wja3o2vx62.OoooOo0(1, str);
        }
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            ArrayList arrayList = new ArrayList(o00000o0.getCount());
            while (o00000o0.moveToNext()) {
                arrayList.add(o00000o0.isNull(0) ? null : o00000o0.getString(0));
            }
            return arrayList;
        } finally {
            o00000o0.close();
            Wja3o2vx62.release();
        }
    }

    public final ArrayList R7N8DF4OVS() {
        C2484OooOooO oooOooO;
        boolean z;
        int i;
        boolean z2;
        int i2;
        boolean z3;
        int i3;
        boolean z4;
        int i4;
        boolean z5;
        int i5;
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(0, "SELECT * FROM workspec WHERE state=1");
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            int OooOoOO = C4651Wja3o2vx62.OooOoOO(o00000o0, "id");
            int OooOoOO2 = C4651Wja3o2vx62.OooOoOO(o00000o0, "state");
            int OooOoOO3 = C4651Wja3o2vx62.OooOoOO(o00000o0, "worker_class_name");
            int OooOoOO4 = C4651Wja3o2vx62.OooOoOO(o00000o0, "input_merger_class_name");
            int OooOoOO5 = C4651Wja3o2vx62.OooOoOO(o00000o0, "input");
            int OooOoOO6 = C4651Wja3o2vx62.OooOoOO(o00000o0, "output");
            int OooOoOO7 = C4651Wja3o2vx62.OooOoOO(o00000o0, "initial_delay");
            int OooOoOO8 = C4651Wja3o2vx62.OooOoOO(o00000o0, "interval_duration");
            int OooOoOO9 = C4651Wja3o2vx62.OooOoOO(o00000o0, "flex_duration");
            int OooOoOO10 = C4651Wja3o2vx62.OooOoOO(o00000o0, "run_attempt_count");
            int OooOoOO11 = C4651Wja3o2vx62.OooOoOO(o00000o0, "backoff_policy");
            int OooOoOO12 = C4651Wja3o2vx62.OooOoOO(o00000o0, "backoff_delay_duration");
            int OooOoOO13 = C4651Wja3o2vx62.OooOoOO(o00000o0, "last_enqueue_time");
            int OooOoOO14 = C4651Wja3o2vx62.OooOoOO(o00000o0, "minimum_retention_duration");
            oooOooO = Wja3o2vx62;
            try {
                int OooOoOO15 = C4651Wja3o2vx62.OooOoOO(o00000o0, "schedule_requested_at");
                int OooOoOO16 = C4651Wja3o2vx62.OooOoOO(o00000o0, "run_in_foreground");
                int OooOoOO17 = C4651Wja3o2vx62.OooOoOO(o00000o0, "out_of_quota_policy");
                int OooOoOO18 = C4651Wja3o2vx62.OooOoOO(o00000o0, "period_count");
                int OooOoOO19 = C4651Wja3o2vx62.OooOoOO(o00000o0, "generation");
                int OooOoOO20 = C4651Wja3o2vx62.OooOoOO(o00000o0, "required_network_type");
                int OooOoOO21 = C4651Wja3o2vx62.OooOoOO(o00000o0, "requires_charging");
                int OooOoOO22 = C4651Wja3o2vx62.OooOoOO(o00000o0, "requires_device_idle");
                int OooOoOO23 = C4651Wja3o2vx62.OooOoOO(o00000o0, "requires_battery_not_low");
                int OooOoOO24 = C4651Wja3o2vx62.OooOoOO(o00000o0, "requires_storage_not_low");
                int OooOoOO25 = C4651Wja3o2vx62.OooOoOO(o00000o0, "trigger_content_update_delay");
                int OooOoOO26 = C4651Wja3o2vx62.OooOoOO(o00000o0, "trigger_max_content_delay");
                int OooOoOO27 = C4651Wja3o2vx62.OooOoOO(o00000o0, "content_uri_triggers");
                int i6 = OooOoOO14;
                ArrayList arrayList = new ArrayList(o00000o0.getCount());
                while (o00000o0.moveToNext()) {
                    byte[] bArr = null;
                    String string = o00000o0.isNull(OooOoOO) ? null : o00000o0.getString(OooOoOO);
                    WorkInfo$State Oooo0o = C8259OooOO0O.Oooo0o(o00000o0.getInt(OooOoOO2));
                    String string2 = o00000o0.isNull(OooOoOO3) ? null : o00000o0.getString(OooOoOO3);
                    String string3 = o00000o0.isNull(OooOoOO4) ? null : o00000o0.getString(OooOoOO4);
                    C2847cWbN6pumKk HISPj7KHQ7 = C2847cWbN6pumKk.HISPj7KHQ7(o00000o0.isNull(OooOoOO5) ? null : o00000o0.getBlob(OooOoOO5));
                    C2847cWbN6pumKk HISPj7KHQ72 = C2847cWbN6pumKk.HISPj7KHQ7(o00000o0.isNull(OooOoOO6) ? null : o00000o0.getBlob(OooOoOO6));
                    long j = o00000o0.getLong(OooOoOO7);
                    long j2 = o00000o0.getLong(OooOoOO8);
                    long j3 = o00000o0.getLong(OooOoOO9);
                    int i7 = o00000o0.getInt(OooOoOO10);
                    BackoffPolicy Oooo0O0 = C8259OooOO0O.Oooo0O0(o00000o0.getInt(OooOoOO11));
                    long j4 = o00000o0.getLong(OooOoOO12);
                    long j5 = o00000o0.getLong(OooOoOO13);
                    int i8 = i6;
                    long j6 = o00000o0.getLong(i8);
                    int i9 = OooOoOO;
                    int i10 = OooOoOO15;
                    long j7 = o00000o0.getLong(i10);
                    OooOoOO15 = i10;
                    int i11 = OooOoOO16;
                    if (o00000o0.getInt(i11) != 0) {
                        OooOoOO16 = i11;
                        i = OooOoOO17;
                        z = true;
                    } else {
                        OooOoOO16 = i11;
                        i = OooOoOO17;
                        z = false;
                    }
                    OutOfQuotaPolicy Oooo0o0 = C8259OooOO0O.Oooo0o0(o00000o0.getInt(i));
                    OooOoOO17 = i;
                    int i12 = OooOoOO18;
                    int i13 = o00000o0.getInt(i12);
                    OooOoOO18 = i12;
                    int i14 = OooOoOO19;
                    int i15 = o00000o0.getInt(i14);
                    OooOoOO19 = i14;
                    int i16 = OooOoOO20;
                    NetworkType Oooo0OO = C8259OooOO0O.Oooo0OO(o00000o0.getInt(i16));
                    OooOoOO20 = i16;
                    int i17 = OooOoOO21;
                    if (o00000o0.getInt(i17) != 0) {
                        OooOoOO21 = i17;
                        i2 = OooOoOO22;
                        z2 = true;
                    } else {
                        OooOoOO21 = i17;
                        i2 = OooOoOO22;
                        z2 = false;
                    }
                    if (o00000o0.getInt(i2) != 0) {
                        OooOoOO22 = i2;
                        i3 = OooOoOO23;
                        z3 = true;
                    } else {
                        OooOoOO22 = i2;
                        i3 = OooOoOO23;
                        z3 = false;
                    }
                    if (o00000o0.getInt(i3) != 0) {
                        OooOoOO23 = i3;
                        i4 = OooOoOO24;
                        z4 = true;
                    } else {
                        OooOoOO23 = i3;
                        i4 = OooOoOO24;
                        z4 = false;
                    }
                    if (o00000o0.getInt(i4) != 0) {
                        OooOoOO24 = i4;
                        i5 = OooOoOO25;
                        z5 = true;
                    } else {
                        OooOoOO24 = i4;
                        i5 = OooOoOO25;
                        z5 = false;
                    }
                    long j8 = o00000o0.getLong(i5);
                    OooOoOO25 = i5;
                    int i18 = OooOoOO26;
                    long j9 = o00000o0.getLong(i18);
                    OooOoOO26 = i18;
                    int i19 = OooOoOO27;
                    if (!o00000o0.isNull(i19)) {
                        bArr = o00000o0.getBlob(i19);
                    }
                    OooOoOO27 = i19;
                    arrayList.add(new WorkSpec(string, Oooo0o, string2, string3, HISPj7KHQ7, HISPj7KHQ72, j, j2, j3, new C2819BsUTWEAMAI(Oooo0OO, z2, z3, z4, z5, j8, j9, C8259OooOO0O.OooO0o0(bArr)), i7, Oooo0O0, j4, j5, j6, j7, z, Oooo0o0, i13, i15));
                    OooOoOO = i9;
                    i6 = i8;
                }
                o00000o0.close();
                oooOooO.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                o00000o0.close();
                oooOooO.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            oooOooO = Wja3o2vx62;
            o00000o0.close();
            oooOooO.release();
            throw th;
        }
    }

    public final WorkInfo$State SJowARcXwM(String str) {
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(1, "SELECT state FROM workspec WHERE id=?");
        if (str == null) {
            Wja3o2vx62.o0OO00O(1);
        } else {
            Wja3o2vx62.OoooOo0(1, str);
        }
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            WorkInfo$State workInfo$State = null;
            if (o00000o0.moveToFirst()) {
                Integer valueOf = o00000o0.isNull(0) ? null : Integer.valueOf(o00000o0.getInt(0));
                if (valueOf != null) {
                    workInfo$State = C8259OooOO0O.Oooo0o(valueOf.intValue());
                }
            }
            return workInfo$State;
        } finally {
            o00000o0.close();
            Wja3o2vx62.release();
        }
    }

    public final ArrayList Wja3o2vx62() {
        C2484OooOooO oooOooO;
        boolean z;
        int i;
        boolean z2;
        int i2;
        boolean z3;
        int i3;
        boolean z4;
        int i4;
        boolean z5;
        int i5;
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(1, "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
        Wja3o2vx62.ooOO(1, (long) 200);
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            int OooOoOO = C4651Wja3o2vx62.OooOoOO(o00000o0, "id");
            int OooOoOO2 = C4651Wja3o2vx62.OooOoOO(o00000o0, "state");
            int OooOoOO3 = C4651Wja3o2vx62.OooOoOO(o00000o0, "worker_class_name");
            int OooOoOO4 = C4651Wja3o2vx62.OooOoOO(o00000o0, "input_merger_class_name");
            int OooOoOO5 = C4651Wja3o2vx62.OooOoOO(o00000o0, "input");
            int OooOoOO6 = C4651Wja3o2vx62.OooOoOO(o00000o0, "output");
            int OooOoOO7 = C4651Wja3o2vx62.OooOoOO(o00000o0, "initial_delay");
            int OooOoOO8 = C4651Wja3o2vx62.OooOoOO(o00000o0, "interval_duration");
            int OooOoOO9 = C4651Wja3o2vx62.OooOoOO(o00000o0, "flex_duration");
            int OooOoOO10 = C4651Wja3o2vx62.OooOoOO(o00000o0, "run_attempt_count");
            int OooOoOO11 = C4651Wja3o2vx62.OooOoOO(o00000o0, "backoff_policy");
            int OooOoOO12 = C4651Wja3o2vx62.OooOoOO(o00000o0, "backoff_delay_duration");
            int OooOoOO13 = C4651Wja3o2vx62.OooOoOO(o00000o0, "last_enqueue_time");
            int OooOoOO14 = C4651Wja3o2vx62.OooOoOO(o00000o0, "minimum_retention_duration");
            oooOooO = Wja3o2vx62;
            try {
                int OooOoOO15 = C4651Wja3o2vx62.OooOoOO(o00000o0, "schedule_requested_at");
                int OooOoOO16 = C4651Wja3o2vx62.OooOoOO(o00000o0, "run_in_foreground");
                int OooOoOO17 = C4651Wja3o2vx62.OooOoOO(o00000o0, "out_of_quota_policy");
                int OooOoOO18 = C4651Wja3o2vx62.OooOoOO(o00000o0, "period_count");
                int OooOoOO19 = C4651Wja3o2vx62.OooOoOO(o00000o0, "generation");
                int OooOoOO20 = C4651Wja3o2vx62.OooOoOO(o00000o0, "required_network_type");
                int OooOoOO21 = C4651Wja3o2vx62.OooOoOO(o00000o0, "requires_charging");
                int OooOoOO22 = C4651Wja3o2vx62.OooOoOO(o00000o0, "requires_device_idle");
                int OooOoOO23 = C4651Wja3o2vx62.OooOoOO(o00000o0, "requires_battery_not_low");
                int OooOoOO24 = C4651Wja3o2vx62.OooOoOO(o00000o0, "requires_storage_not_low");
                int OooOoOO25 = C4651Wja3o2vx62.OooOoOO(o00000o0, "trigger_content_update_delay");
                int OooOoOO26 = C4651Wja3o2vx62.OooOoOO(o00000o0, "trigger_max_content_delay");
                int OooOoOO27 = C4651Wja3o2vx62.OooOoOO(o00000o0, "content_uri_triggers");
                int i6 = OooOoOO14;
                ArrayList arrayList = new ArrayList(o00000o0.getCount());
                while (o00000o0.moveToNext()) {
                    byte[] bArr = null;
                    String string = o00000o0.isNull(OooOoOO) ? null : o00000o0.getString(OooOoOO);
                    WorkInfo$State Oooo0o = C8259OooOO0O.Oooo0o(o00000o0.getInt(OooOoOO2));
                    String string2 = o00000o0.isNull(OooOoOO3) ? null : o00000o0.getString(OooOoOO3);
                    String string3 = o00000o0.isNull(OooOoOO4) ? null : o00000o0.getString(OooOoOO4);
                    C2847cWbN6pumKk HISPj7KHQ7 = C2847cWbN6pumKk.HISPj7KHQ7(o00000o0.isNull(OooOoOO5) ? null : o00000o0.getBlob(OooOoOO5));
                    C2847cWbN6pumKk HISPj7KHQ72 = C2847cWbN6pumKk.HISPj7KHQ7(o00000o0.isNull(OooOoOO6) ? null : o00000o0.getBlob(OooOoOO6));
                    long j = o00000o0.getLong(OooOoOO7);
                    long j2 = o00000o0.getLong(OooOoOO8);
                    long j3 = o00000o0.getLong(OooOoOO9);
                    int i7 = o00000o0.getInt(OooOoOO10);
                    BackoffPolicy Oooo0O0 = C8259OooOO0O.Oooo0O0(o00000o0.getInt(OooOoOO11));
                    long j4 = o00000o0.getLong(OooOoOO12);
                    long j5 = o00000o0.getLong(OooOoOO13);
                    int i8 = i6;
                    long j6 = o00000o0.getLong(i8);
                    int i9 = OooOoOO;
                    int i10 = OooOoOO15;
                    long j7 = o00000o0.getLong(i10);
                    OooOoOO15 = i10;
                    int i11 = OooOoOO16;
                    if (o00000o0.getInt(i11) != 0) {
                        OooOoOO16 = i11;
                        i = OooOoOO17;
                        z = true;
                    } else {
                        OooOoOO16 = i11;
                        i = OooOoOO17;
                        z = false;
                    }
                    OutOfQuotaPolicy Oooo0o0 = C8259OooOO0O.Oooo0o0(o00000o0.getInt(i));
                    OooOoOO17 = i;
                    int i12 = OooOoOO18;
                    int i13 = o00000o0.getInt(i12);
                    OooOoOO18 = i12;
                    int i14 = OooOoOO19;
                    int i15 = o00000o0.getInt(i14);
                    OooOoOO19 = i14;
                    int i16 = OooOoOO20;
                    NetworkType Oooo0OO = C8259OooOO0O.Oooo0OO(o00000o0.getInt(i16));
                    OooOoOO20 = i16;
                    int i17 = OooOoOO21;
                    if (o00000o0.getInt(i17) != 0) {
                        OooOoOO21 = i17;
                        i2 = OooOoOO22;
                        z2 = true;
                    } else {
                        OooOoOO21 = i17;
                        i2 = OooOoOO22;
                        z2 = false;
                    }
                    if (o00000o0.getInt(i2) != 0) {
                        OooOoOO22 = i2;
                        i3 = OooOoOO23;
                        z3 = true;
                    } else {
                        OooOoOO22 = i2;
                        i3 = OooOoOO23;
                        z3 = false;
                    }
                    if (o00000o0.getInt(i3) != 0) {
                        OooOoOO23 = i3;
                        i4 = OooOoOO24;
                        z4 = true;
                    } else {
                        OooOoOO23 = i3;
                        i4 = OooOoOO24;
                        z4 = false;
                    }
                    if (o00000o0.getInt(i4) != 0) {
                        OooOoOO24 = i4;
                        i5 = OooOoOO25;
                        z5 = true;
                    } else {
                        OooOoOO24 = i4;
                        i5 = OooOoOO25;
                        z5 = false;
                    }
                    long j8 = o00000o0.getLong(i5);
                    OooOoOO25 = i5;
                    int i18 = OooOoOO26;
                    long j9 = o00000o0.getLong(i18);
                    OooOoOO26 = i18;
                    int i19 = OooOoOO27;
                    if (!o00000o0.isNull(i19)) {
                        bArr = o00000o0.getBlob(i19);
                    }
                    OooOoOO27 = i19;
                    arrayList.add(new WorkSpec(string, Oooo0o, string2, string3, HISPj7KHQ7, HISPj7KHQ72, j, j2, j3, new C2819BsUTWEAMAI(Oooo0OO, z2, z3, z4, z5, j8, j9, C8259OooOO0O.OooO0o0(bArr)), i7, Oooo0O0, j4, j5, j6, j7, z, Oooo0o0, i13, i15));
                    OooOoOO = i9;
                    i6 = i8;
                }
                o00000o0.close();
                oooOooO.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                o00000o0.close();
                oooOooO.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            oooOooO = Wja3o2vx62;
            o00000o0.close();
            oooOooO.release();
            throw th;
        }
    }

    public final ArrayList cWbN6pumKk() {
        C2484OooOooO oooOooO;
        boolean z;
        int i;
        boolean z2;
        int i2;
        boolean z3;
        int i3;
        boolean z4;
        int i4;
        boolean z5;
        int i5;
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            int OooOoOO = C4651Wja3o2vx62.OooOoOO(o00000o0, "id");
            int OooOoOO2 = C4651Wja3o2vx62.OooOoOO(o00000o0, "state");
            int OooOoOO3 = C4651Wja3o2vx62.OooOoOO(o00000o0, "worker_class_name");
            int OooOoOO4 = C4651Wja3o2vx62.OooOoOO(o00000o0, "input_merger_class_name");
            int OooOoOO5 = C4651Wja3o2vx62.OooOoOO(o00000o0, "input");
            int OooOoOO6 = C4651Wja3o2vx62.OooOoOO(o00000o0, "output");
            int OooOoOO7 = C4651Wja3o2vx62.OooOoOO(o00000o0, "initial_delay");
            int OooOoOO8 = C4651Wja3o2vx62.OooOoOO(o00000o0, "interval_duration");
            int OooOoOO9 = C4651Wja3o2vx62.OooOoOO(o00000o0, "flex_duration");
            int OooOoOO10 = C4651Wja3o2vx62.OooOoOO(o00000o0, "run_attempt_count");
            int OooOoOO11 = C4651Wja3o2vx62.OooOoOO(o00000o0, "backoff_policy");
            int OooOoOO12 = C4651Wja3o2vx62.OooOoOO(o00000o0, "backoff_delay_duration");
            int OooOoOO13 = C4651Wja3o2vx62.OooOoOO(o00000o0, "last_enqueue_time");
            int OooOoOO14 = C4651Wja3o2vx62.OooOoOO(o00000o0, "minimum_retention_duration");
            oooOooO = Wja3o2vx62;
            try {
                int OooOoOO15 = C4651Wja3o2vx62.OooOoOO(o00000o0, "schedule_requested_at");
                int OooOoOO16 = C4651Wja3o2vx62.OooOoOO(o00000o0, "run_in_foreground");
                int OooOoOO17 = C4651Wja3o2vx62.OooOoOO(o00000o0, "out_of_quota_policy");
                int OooOoOO18 = C4651Wja3o2vx62.OooOoOO(o00000o0, "period_count");
                int OooOoOO19 = C4651Wja3o2vx62.OooOoOO(o00000o0, "generation");
                int OooOoOO20 = C4651Wja3o2vx62.OooOoOO(o00000o0, "required_network_type");
                int OooOoOO21 = C4651Wja3o2vx62.OooOoOO(o00000o0, "requires_charging");
                int OooOoOO22 = C4651Wja3o2vx62.OooOoOO(o00000o0, "requires_device_idle");
                int OooOoOO23 = C4651Wja3o2vx62.OooOoOO(o00000o0, "requires_battery_not_low");
                int OooOoOO24 = C4651Wja3o2vx62.OooOoOO(o00000o0, "requires_storage_not_low");
                int OooOoOO25 = C4651Wja3o2vx62.OooOoOO(o00000o0, "trigger_content_update_delay");
                int OooOoOO26 = C4651Wja3o2vx62.OooOoOO(o00000o0, "trigger_max_content_delay");
                int OooOoOO27 = C4651Wja3o2vx62.OooOoOO(o00000o0, "content_uri_triggers");
                int i6 = OooOoOO14;
                ArrayList arrayList = new ArrayList(o00000o0.getCount());
                while (o00000o0.moveToNext()) {
                    byte[] bArr = null;
                    String string = o00000o0.isNull(OooOoOO) ? null : o00000o0.getString(OooOoOO);
                    WorkInfo$State Oooo0o = C8259OooOO0O.Oooo0o(o00000o0.getInt(OooOoOO2));
                    String string2 = o00000o0.isNull(OooOoOO3) ? null : o00000o0.getString(OooOoOO3);
                    String string3 = o00000o0.isNull(OooOoOO4) ? null : o00000o0.getString(OooOoOO4);
                    C2847cWbN6pumKk HISPj7KHQ7 = C2847cWbN6pumKk.HISPj7KHQ7(o00000o0.isNull(OooOoOO5) ? null : o00000o0.getBlob(OooOoOO5));
                    C2847cWbN6pumKk HISPj7KHQ72 = C2847cWbN6pumKk.HISPj7KHQ7(o00000o0.isNull(OooOoOO6) ? null : o00000o0.getBlob(OooOoOO6));
                    long j = o00000o0.getLong(OooOoOO7);
                    long j2 = o00000o0.getLong(OooOoOO8);
                    long j3 = o00000o0.getLong(OooOoOO9);
                    int i7 = o00000o0.getInt(OooOoOO10);
                    BackoffPolicy Oooo0O0 = C8259OooOO0O.Oooo0O0(o00000o0.getInt(OooOoOO11));
                    long j4 = o00000o0.getLong(OooOoOO12);
                    long j5 = o00000o0.getLong(OooOoOO13);
                    int i8 = i6;
                    long j6 = o00000o0.getLong(i8);
                    int i9 = OooOoOO;
                    int i10 = OooOoOO15;
                    long j7 = o00000o0.getLong(i10);
                    OooOoOO15 = i10;
                    int i11 = OooOoOO16;
                    if (o00000o0.getInt(i11) != 0) {
                        OooOoOO16 = i11;
                        i = OooOoOO17;
                        z = true;
                    } else {
                        OooOoOO16 = i11;
                        i = OooOoOO17;
                        z = false;
                    }
                    OutOfQuotaPolicy Oooo0o0 = C8259OooOO0O.Oooo0o0(o00000o0.getInt(i));
                    OooOoOO17 = i;
                    int i12 = OooOoOO18;
                    int i13 = o00000o0.getInt(i12);
                    OooOoOO18 = i12;
                    int i14 = OooOoOO19;
                    int i15 = o00000o0.getInt(i14);
                    OooOoOO19 = i14;
                    int i16 = OooOoOO20;
                    NetworkType Oooo0OO = C8259OooOO0O.Oooo0OO(o00000o0.getInt(i16));
                    OooOoOO20 = i16;
                    int i17 = OooOoOO21;
                    if (o00000o0.getInt(i17) != 0) {
                        OooOoOO21 = i17;
                        i2 = OooOoOO22;
                        z2 = true;
                    } else {
                        OooOoOO21 = i17;
                        i2 = OooOoOO22;
                        z2 = false;
                    }
                    if (o00000o0.getInt(i2) != 0) {
                        OooOoOO22 = i2;
                        i3 = OooOoOO23;
                        z3 = true;
                    } else {
                        OooOoOO22 = i2;
                        i3 = OooOoOO23;
                        z3 = false;
                    }
                    if (o00000o0.getInt(i3) != 0) {
                        OooOoOO23 = i3;
                        i4 = OooOoOO24;
                        z4 = true;
                    } else {
                        OooOoOO23 = i3;
                        i4 = OooOoOO24;
                        z4 = false;
                    }
                    if (o00000o0.getInt(i4) != 0) {
                        OooOoOO24 = i4;
                        i5 = OooOoOO25;
                        z5 = true;
                    } else {
                        OooOoOO24 = i4;
                        i5 = OooOoOO25;
                        z5 = false;
                    }
                    long j8 = o00000o0.getLong(i5);
                    OooOoOO25 = i5;
                    int i18 = OooOoOO26;
                    long j9 = o00000o0.getLong(i18);
                    OooOoOO26 = i18;
                    int i19 = OooOoOO27;
                    if (!o00000o0.isNull(i19)) {
                        bArr = o00000o0.getBlob(i19);
                    }
                    OooOoOO27 = i19;
                    arrayList.add(new WorkSpec(string, Oooo0o, string2, string3, HISPj7KHQ7, HISPj7KHQ72, j, j2, j3, new C2819BsUTWEAMAI(Oooo0OO, z2, z3, z4, z5, j8, j9, C8259OooOO0O.OooO0o0(bArr)), i7, Oooo0O0, j4, j5, j6, j7, z, Oooo0o0, i13, i15));
                    OooOoOO = i9;
                    i6 = i8;
                }
                o00000o0.close();
                oooOooO.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                o00000o0.close();
                oooOooO.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            oooOooO = Wja3o2vx62;
            o00000o0.close();
            oooOooO.release();
            throw th;
        }
    }

    public final ArrayList eyd3OXAZgV(int i) {
        C2484OooOooO oooOooO;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        boolean z5;
        int i6;
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(1, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))");
        Wja3o2vx62.ooOO(1, (long) i);
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            int OooOoOO = C4651Wja3o2vx62.OooOoOO(o00000o0, "id");
            int OooOoOO2 = C4651Wja3o2vx62.OooOoOO(o00000o0, "state");
            int OooOoOO3 = C4651Wja3o2vx62.OooOoOO(o00000o0, "worker_class_name");
            int OooOoOO4 = C4651Wja3o2vx62.OooOoOO(o00000o0, "input_merger_class_name");
            int OooOoOO5 = C4651Wja3o2vx62.OooOoOO(o00000o0, "input");
            int OooOoOO6 = C4651Wja3o2vx62.OooOoOO(o00000o0, "output");
            int OooOoOO7 = C4651Wja3o2vx62.OooOoOO(o00000o0, "initial_delay");
            int OooOoOO8 = C4651Wja3o2vx62.OooOoOO(o00000o0, "interval_duration");
            int OooOoOO9 = C4651Wja3o2vx62.OooOoOO(o00000o0, "flex_duration");
            int OooOoOO10 = C4651Wja3o2vx62.OooOoOO(o00000o0, "run_attempt_count");
            int OooOoOO11 = C4651Wja3o2vx62.OooOoOO(o00000o0, "backoff_policy");
            int OooOoOO12 = C4651Wja3o2vx62.OooOoOO(o00000o0, "backoff_delay_duration");
            int OooOoOO13 = C4651Wja3o2vx62.OooOoOO(o00000o0, "last_enqueue_time");
            int OooOoOO14 = C4651Wja3o2vx62.OooOoOO(o00000o0, "minimum_retention_duration");
            oooOooO = Wja3o2vx62;
            try {
                int OooOoOO15 = C4651Wja3o2vx62.OooOoOO(o00000o0, "schedule_requested_at");
                int OooOoOO16 = C4651Wja3o2vx62.OooOoOO(o00000o0, "run_in_foreground");
                int OooOoOO17 = C4651Wja3o2vx62.OooOoOO(o00000o0, "out_of_quota_policy");
                int OooOoOO18 = C4651Wja3o2vx62.OooOoOO(o00000o0, "period_count");
                int OooOoOO19 = C4651Wja3o2vx62.OooOoOO(o00000o0, "generation");
                int OooOoOO20 = C4651Wja3o2vx62.OooOoOO(o00000o0, "required_network_type");
                int OooOoOO21 = C4651Wja3o2vx62.OooOoOO(o00000o0, "requires_charging");
                int OooOoOO22 = C4651Wja3o2vx62.OooOoOO(o00000o0, "requires_device_idle");
                int OooOoOO23 = C4651Wja3o2vx62.OooOoOO(o00000o0, "requires_battery_not_low");
                int OooOoOO24 = C4651Wja3o2vx62.OooOoOO(o00000o0, "requires_storage_not_low");
                int OooOoOO25 = C4651Wja3o2vx62.OooOoOO(o00000o0, "trigger_content_update_delay");
                int OooOoOO26 = C4651Wja3o2vx62.OooOoOO(o00000o0, "trigger_max_content_delay");
                int OooOoOO27 = C4651Wja3o2vx62.OooOoOO(o00000o0, "content_uri_triggers");
                int i7 = OooOoOO14;
                ArrayList arrayList = new ArrayList(o00000o0.getCount());
                while (o00000o0.moveToNext()) {
                    byte[] bArr = null;
                    String string = o00000o0.isNull(OooOoOO) ? null : o00000o0.getString(OooOoOO);
                    WorkInfo$State Oooo0o = C8259OooOO0O.Oooo0o(o00000o0.getInt(OooOoOO2));
                    String string2 = o00000o0.isNull(OooOoOO3) ? null : o00000o0.getString(OooOoOO3);
                    String string3 = o00000o0.isNull(OooOoOO4) ? null : o00000o0.getString(OooOoOO4);
                    C2847cWbN6pumKk HISPj7KHQ7 = C2847cWbN6pumKk.HISPj7KHQ7(o00000o0.isNull(OooOoOO5) ? null : o00000o0.getBlob(OooOoOO5));
                    C2847cWbN6pumKk HISPj7KHQ72 = C2847cWbN6pumKk.HISPj7KHQ7(o00000o0.isNull(OooOoOO6) ? null : o00000o0.getBlob(OooOoOO6));
                    long j = o00000o0.getLong(OooOoOO7);
                    long j2 = o00000o0.getLong(OooOoOO8);
                    long j3 = o00000o0.getLong(OooOoOO9);
                    int i8 = o00000o0.getInt(OooOoOO10);
                    BackoffPolicy Oooo0O0 = C8259OooOO0O.Oooo0O0(o00000o0.getInt(OooOoOO11));
                    long j4 = o00000o0.getLong(OooOoOO12);
                    long j5 = o00000o0.getLong(OooOoOO13);
                    int i9 = i7;
                    long j6 = o00000o0.getLong(i9);
                    int i10 = OooOoOO;
                    int i11 = OooOoOO15;
                    long j7 = o00000o0.getLong(i11);
                    OooOoOO15 = i11;
                    int i12 = OooOoOO16;
                    if (o00000o0.getInt(i12) != 0) {
                        OooOoOO16 = i12;
                        i2 = OooOoOO17;
                        z = true;
                    } else {
                        OooOoOO16 = i12;
                        i2 = OooOoOO17;
                        z = false;
                    }
                    OutOfQuotaPolicy Oooo0o0 = C8259OooOO0O.Oooo0o0(o00000o0.getInt(i2));
                    OooOoOO17 = i2;
                    int i13 = OooOoOO18;
                    int i14 = o00000o0.getInt(i13);
                    OooOoOO18 = i13;
                    int i15 = OooOoOO19;
                    int i16 = o00000o0.getInt(i15);
                    OooOoOO19 = i15;
                    int i17 = OooOoOO20;
                    NetworkType Oooo0OO = C8259OooOO0O.Oooo0OO(o00000o0.getInt(i17));
                    OooOoOO20 = i17;
                    int i18 = OooOoOO21;
                    if (o00000o0.getInt(i18) != 0) {
                        OooOoOO21 = i18;
                        i3 = OooOoOO22;
                        z2 = true;
                    } else {
                        OooOoOO21 = i18;
                        i3 = OooOoOO22;
                        z2 = false;
                    }
                    if (o00000o0.getInt(i3) != 0) {
                        OooOoOO22 = i3;
                        i4 = OooOoOO23;
                        z3 = true;
                    } else {
                        OooOoOO22 = i3;
                        i4 = OooOoOO23;
                        z3 = false;
                    }
                    if (o00000o0.getInt(i4) != 0) {
                        OooOoOO23 = i4;
                        i5 = OooOoOO24;
                        z4 = true;
                    } else {
                        OooOoOO23 = i4;
                        i5 = OooOoOO24;
                        z4 = false;
                    }
                    if (o00000o0.getInt(i5) != 0) {
                        OooOoOO24 = i5;
                        i6 = OooOoOO25;
                        z5 = true;
                    } else {
                        OooOoOO24 = i5;
                        i6 = OooOoOO25;
                        z5 = false;
                    }
                    long j8 = o00000o0.getLong(i6);
                    OooOoOO25 = i6;
                    int i19 = OooOoOO26;
                    long j9 = o00000o0.getLong(i19);
                    OooOoOO26 = i19;
                    int i20 = OooOoOO27;
                    if (!o00000o0.isNull(i20)) {
                        bArr = o00000o0.getBlob(i20);
                    }
                    OooOoOO27 = i20;
                    arrayList.add(new WorkSpec(string, Oooo0o, string2, string3, HISPj7KHQ7, HISPj7KHQ72, j, j2, j3, new C2819BsUTWEAMAI(Oooo0OO, z2, z3, z4, z5, j8, j9, C8259OooOO0O.OooO0o0(bArr)), i8, Oooo0O0, j4, j5, j6, j7, z, Oooo0o0, i14, i16));
                    OooOoOO = i10;
                    i7 = i9;
                }
                o00000o0.close();
                oooOooO.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                o00000o0.close();
                oooOooO.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            oooOooO = Wja3o2vx62;
            o00000o0.close();
            oooOooO.release();
            throw th;
        }
    }
}
