package oOOO0O0O.o00OoOO0;

import java.util.List;
import oOOO0O0O.o00Ooo0o.C2630eyd3OXAZgV;
import oOOO0O0O.o00OooO0.C2641eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OoOO0.OooOoo  reason: case insensitive filesystem */
public final class C2482OooOoo extends C2630eyd3OXAZgV {
    private final List<C2476OooOo0> callbacks;
    private C2465DxDJysLV5r configuration;
    private final C2481OooOoOO delegate;
    private final String identityHash;
    private final String legacyHash;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2482OooOoo(C2465DxDJysLV5r dxDJysLV5r, C2481OooOoOO oooOoOO, String str, String str2) {
        super(oooOoOO.HISPj7KHQ7);
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "configuration");
        this.callbacks = dxDJysLV5r.BsUTWEAMAI;
        this.configuration = dxDJysLV5r;
        this.delegate = oooOoOO;
        this.identityHash = str;
        this.legacyHash = str2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0071, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0072, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0075, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00e0, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00e1, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00e4, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void BsUTWEAMAI(oOOO0O0O.o00OooO0.C2641eyd3OXAZgV r6) {
        /*
            r5 = this;
            oOOO0O0O.o00Ooo0o.HISPj7KHQ7 r0 = new oOOO0O0O.o00Ooo0o.HISPj7KHQ7
            java.lang.String r1 = "SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'"
            r0.<init>(r1)
            android.database.Cursor r0 = r6.Oooo0O0(r0)
            java.io.Closeable r0 = (java.io.Closeable) r0
            r1 = r0
            android.database.Cursor r1 = (android.database.Cursor) r1     // Catch:{ all -> 0x001f }
            boolean r2 = r1.moveToFirst()     // Catch:{ all -> 0x001f }
            r3 = 0
            if (r2 == 0) goto L_0x0022
            int r1 = r1.getInt(r3)     // Catch:{ all -> 0x001f }
            if (r1 == 0) goto L_0x0022
            r1 = 1
            goto L_0x0023
        L_0x001f:
            r6 = move-exception
            goto L_0x00df
        L_0x0022:
            r1 = r3
        L_0x0023:
            r2 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r2)
            if (r1 == 0) goto L_0x0076
            oOOO0O0O.o00Ooo0o.HISPj7KHQ7 r0 = new oOOO0O0O.o00Ooo0o.HISPj7KHQ7
            java.lang.String r1 = "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"
            r0.<init>(r1)
            android.database.Cursor r0 = r6.Oooo0O0(r0)
            java.io.Closeable r0 = (java.io.Closeable) r0
            r1 = r0
            android.database.Cursor r1 = (android.database.Cursor) r1     // Catch:{ all -> 0x0044 }
            boolean r4 = r1.moveToFirst()     // Catch:{ all -> 0x0044 }
            if (r4 == 0) goto L_0x0046
            java.lang.String r1 = r1.getString(r3)     // Catch:{ all -> 0x0044 }
            goto L_0x0047
        L_0x0044:
            r6 = move-exception
            goto L_0x0070
        L_0x0046:
            r1 = r2
        L_0x0047:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r2)
            java.lang.String r0 = r5.identityHash
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r1)
            if (r0 != 0) goto L_0x00a7
            java.lang.String r0 = r5.legacyHash
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r1)
            if (r0 == 0) goto L_0x005b
            goto L_0x00a7
        L_0x005b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: "
            r0.<init>(r2)
            java.lang.String r2 = r5.identityHash
            java.lang.String r3 = ", found: "
            java.lang.String r0 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOO0O(r0, r2, r3, r1)
            r6.<init>(r0)
            throw r6
        L_0x0070:
            throw r6     // Catch:{ all -> 0x0071 }
        L_0x0071:
            r1 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r6)
            throw r1
        L_0x0076:
            oOOO0O0O.o00OoOO0.OooOoOO r0 = r5.delegate
            oOOO0O0O.o00OoOO0.OooOoo0 r0 = r0.R7N8DF4OVS(r6)
            boolean r1 = r0.Wja3o2vx62
            if (r1 == 0) goto L_0x00c9
            oOOO0O0O.o00OoOO0.OooOoOO r0 = r5.delegate
            r0.getClass()
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"
            r6.OooO0Oo(r0)
            java.lang.String r0 = r5.identityHash
            java.lang.String r1 = "hash"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '"
            r1.<init>(r3)
            r1.append(r0)
            java.lang.String r0 = "')"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r6.OooO0Oo(r0)
        L_0x00a7:
            oOOO0O0O.o00OoOO0.OooOoOO r0 = r5.delegate
            r0.DxDJysLV5r(r6)
            java.util.List<oOOO0O0O.o00OoOO0.OooOo0> r0 = r5.callbacks
            if (r0 == 0) goto L_0x00c6
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x00b6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x00c6
            java.lang.Object r1 = r0.next()
            oOOO0O0O.o00OoOO0.OooOo0 r1 = (oOOO0O0O.o00OoOO0.C2476OooOo0) r1
            r1.HISPj7KHQ7(r6)
            goto L_0x00b6
        L_0x00c6:
            r5.configuration = r2
            return
        L_0x00c9:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Pre-packaged database has an invalid schema: "
            r1.<init>(r2)
            java.lang.String r0 = r0.HISPj7KHQ7
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r6.<init>(r0)
            throw r6
        L_0x00df:
            throw r6     // Catch:{ all -> 0x00e0 }
        L_0x00e0:
            r1 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r6)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OoOO0.C2482OooOoo.BsUTWEAMAI(oOOO0O0O.o00OooO0.eyd3OXAZgV):void");
    }

    public final void DxDJysLV5r(C2641eyd3OXAZgV eyd3oxazgv, int i, int i2) {
        R7N8DF4OVS(eyd3oxazgv, i, i2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x007a, code lost:
        r0 = r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void R7N8DF4OVS(oOOO0O0O.o00OooO0.C2641eyd3OXAZgV r12, int r13, int r14) {
        /*
            r11 = this;
            oOOO0O0O.o00OoOO0.DxDJysLV5r r0 = r11.configuration
            if (r0 == 0) goto L_0x00ed
            oOOO0O0O.o00OoOO0.OooOo0o r0 = r0.DxDJysLV5r
            r0.getClass()
            java.lang.String r1 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            if (r13 != r14) goto L_0x0014
            kotlin.collections.EmptyList r0 = kotlin.collections.EmptyList.INSTANCE
            goto L_0x007b
        L_0x0014:
            r1 = 0
            r2 = 1
            if (r14 <= r13) goto L_0x001a
            r3 = r2
            goto L_0x001b
        L_0x001a:
            r3 = r1
        L_0x001b:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r5 = r13
        L_0x0021:
            if (r3 == 0) goto L_0x0026
            if (r5 >= r14) goto L_0x007a
            goto L_0x0028
        L_0x0026:
            if (r5 <= r14) goto L_0x007a
        L_0x0028:
            if (r3 == 0) goto L_0x002f
            kotlin.Pair r6 = r0.eyd3OXAZgV(r5)
            goto L_0x0033
        L_0x002f:
            kotlin.Pair r6 = r0.DxDJysLV5r(r5)
        L_0x0033:
            r7 = 0
            if (r6 != 0) goto L_0x0038
        L_0x0036:
            r0 = r7
            goto L_0x007b
        L_0x0038:
            java.lang.Object r8 = r6.component1()
            java.util.Map r8 = (java.util.Map) r8
            java.lang.Object r6 = r6.component2()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L_0x0048:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L_0x0076
            java.lang.Object r9 = r6.next()
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            if (r3 == 0) goto L_0x0061
            int r10 = r5 + 1
            if (r10 > r9) goto L_0x0048
            if (r9 > r14) goto L_0x0048
            goto L_0x0065
        L_0x0061:
            if (r14 > r9) goto L_0x0048
            if (r9 >= r5) goto L_0x0048
        L_0x0065:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r9)
            java.lang.Object r5 = r8.get(r5)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r5)
            r4.add(r5)
            r6 = r2
            r5 = r9
            goto L_0x0077
        L_0x0076:
            r6 = r1
        L_0x0077:
            if (r6 != 0) goto L_0x0021
            goto L_0x0036
        L_0x007a:
            r0 = r4
        L_0x007b:
            if (r0 == 0) goto L_0x00ed
            oOOO0O0O.o00OoOO0.OooOoOO r13 = r11.delegate
            r13.BsUTWEAMAI(r12)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r13 = r0.iterator()
        L_0x0088:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L_0x00a4
            java.lang.Object r14 = r13.next()
            oOOO0O0O.o00OoOo0.Wja3o2vx62 r14 = (oOOO0O0O.o00OoOo0.C2530Wja3o2vx62) r14
            oOOO0O0O.o00OoOOo.HISPj7KHQ7 r0 = new oOOO0O0O.o00OoOOo.HISPj7KHQ7
            r0.<init>(r12)
            r14.getClass()
            oOOO0O0O.o00Ooo0o.Wja3o2vx62 r0 = r0.Wja3o2vx62()
            r14.HISPj7KHQ7(r0)
            goto L_0x0088
        L_0x00a4:
            oOOO0O0O.o00OoOO0.OooOoOO r13 = r11.delegate
            oOOO0O0O.o00OoOO0.OooOoo0 r13 = r13.R7N8DF4OVS(r12)
            boolean r14 = r13.Wja3o2vx62
            if (r14 == 0) goto L_0x00d7
            oOOO0O0O.o00OoOO0.OooOoOO r13 = r11.delegate
            r13.getClass()
            java.lang.String r13 = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"
            r12.OooO0Oo(r13)
            java.lang.String r13 = r11.identityHash
            java.lang.String r14 = "hash"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r14)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r0 = "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '"
            r14.<init>(r0)
            r14.append(r13)
            java.lang.String r13 = "')"
            r14.append(r13)
            java.lang.String r13 = r14.toString()
            r12.OooO0Oo(r13)
            goto L_0x01c2
        L_0x00d7:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r0 = "Migration didn't properly handle: "
            r14.<init>(r0)
            java.lang.String r13 = r13.HISPj7KHQ7
            r14.append(r13)
            java.lang.String r13 = r14.toString()
            r12.<init>(r13)
            throw r12
        L_0x00ed:
            oOOO0O0O.o00OoOO0.DxDJysLV5r r0 = r11.configuration
            if (r0 == 0) goto L_0x01c3
            boolean r1 = oOOO0O0O.o0ooO00o.C6676OooO0o.o0ooOoO(r0, r13, r14)
            if (r1 != 0) goto L_0x01c3
            boolean r13 = r0.OooO
            if (r13 == 0) goto L_0x019e
            oOOO0O0O.o00Ooo0o.HISPj7KHQ7 r13 = new oOOO0O0O.o00Ooo0o.HISPj7KHQ7
            java.lang.String r14 = "SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'"
            r13.<init>(r14)
            android.database.Cursor r13 = r12.Oooo0O0(r13)
            java.io.Closeable r13 = (java.io.Closeable) r13
            r14 = r13
            android.database.Cursor r14 = (android.database.Cursor) r14     // Catch:{ all -> 0x0146 }
            kotlin.collections.builders.ListBuilder r0 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOo0o()     // Catch:{ all -> 0x0146 }
        L_0x010f:
            boolean r1 = r14.moveToNext()     // Catch:{ all -> 0x0146 }
            if (r1 == 0) goto L_0x0148
            r1 = 0
            java.lang.String r2 = r14.getString(r1)     // Catch:{ all -> 0x0146 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2)     // Catch:{ all -> 0x0146 }
            java.lang.String r3 = "sqlite_"
            boolean r1 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r2, r3, r1)     // Catch:{ all -> 0x0146 }
            if (r1 != 0) goto L_0x010f
            java.lang.String r1 = "android_metadata"
            boolean r1 = r2.equals(r1)     // Catch:{ all -> 0x0146 }
            if (r1 == 0) goto L_0x012e
            goto L_0x010f
        L_0x012e:
            r1 = 1
            java.lang.String r1 = r14.getString(r1)     // Catch:{ all -> 0x0146 }
            java.lang.String r3 = "view"
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r3)     // Catch:{ all -> 0x0146 }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch:{ all -> 0x0146 }
            kotlin.Pair r3 = new kotlin.Pair     // Catch:{ all -> 0x0146 }
            r3.<init>(r2, r1)     // Catch:{ all -> 0x0146 }
            r0.add(r3)     // Catch:{ all -> 0x0146 }
            goto L_0x010f
        L_0x0146:
            r12 = move-exception
            goto L_0x0198
        L_0x0148:
            java.util.List r14 = r0.build()     // Catch:{ all -> 0x0146 }
            r0 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r13, r0)
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.Iterator r13 = r14.iterator()
        L_0x0156:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L_0x01a3
            java.lang.Object r14 = r13.next()
            kotlin.Pair r14 = (kotlin.Pair) r14
            java.lang.Object r0 = r14.component1()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r14 = r14.component2()
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto L_0x0186
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r1 = "DROP VIEW IF EXISTS "
            r14.<init>(r1)
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            r12.OooO0Oo(r14)
            goto L_0x0156
        L_0x0186:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r1 = "DROP TABLE IF EXISTS "
            r14.<init>(r1)
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            r12.OooO0Oo(r14)
            goto L_0x0156
        L_0x0198:
            throw r12     // Catch:{ all -> 0x0199 }
        L_0x0199:
            r14 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r13, r12)
            throw r14
        L_0x019e:
            oOOO0O0O.o00OoOO0.OooOoOO r13 = r11.delegate
            r13.Wja3o2vx62(r12)
        L_0x01a3:
            java.util.List<oOOO0O0O.o00OoOO0.OooOo0> r13 = r11.callbacks
            if (r13 == 0) goto L_0x01bd
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r13 = r13.iterator()
        L_0x01ad:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L_0x01bd
            java.lang.Object r14 = r13.next()
            oOOO0O0O.o00OoOO0.OooOo0 r14 = (oOOO0O0O.o00OoOO0.C2476OooOo0) r14
            r14.getClass()
            goto L_0x01ad
        L_0x01bd:
            oOOO0O0O.o00OoOO0.OooOoOO r13 = r11.delegate
            r13.HISPj7KHQ7(r12)
        L_0x01c2:
            return
        L_0x01c3:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "A migration from "
            java.lang.String r1 = " to "
            java.lang.String r2 = " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods."
            java.lang.String r13 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.BsUTWEAMAI(r13, r14, r0, r1, r2)
            r12.<init>(r13)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OoOO0.C2482OooOoo.R7N8DF4OVS(oOOO0O0O.o00OooO0.eyd3OXAZgV, int, int):void");
    }

    public final void Wja3o2vx62(C2641eyd3OXAZgV eyd3oxazgv) {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0090, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0091, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0094, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void eyd3OXAZgV(oOOO0O0O.o00OooO0.C2641eyd3OXAZgV r5) {
        /*
            r4 = this;
            oOOO0O0O.o00Ooo0o.HISPj7KHQ7 r0 = new oOOO0O0O.o00Ooo0o.HISPj7KHQ7
            java.lang.String r1 = "SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'"
            r0.<init>(r1)
            android.database.Cursor r0 = r5.Oooo0O0(r0)
            java.io.Closeable r0 = (java.io.Closeable) r0
            r1 = r0
            android.database.Cursor r1 = (android.database.Cursor) r1     // Catch:{ all -> 0x001f }
            boolean r2 = r1.moveToFirst()     // Catch:{ all -> 0x001f }
            r3 = 0
            if (r2 == 0) goto L_0x0021
            int r1 = r1.getInt(r3)     // Catch:{ all -> 0x001f }
            if (r1 != 0) goto L_0x0021
            r3 = 1
            goto L_0x0021
        L_0x001f:
            r5 = move-exception
            goto L_0x008f
        L_0x0021:
            r1 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r1)
            oOOO0O0O.o00OoOO0.OooOoOO r0 = r4.delegate
            r0.HISPj7KHQ7(r5)
            if (r3 != 0) goto L_0x004d
            oOOO0O0O.o00OoOO0.OooOoOO r0 = r4.delegate
            oOOO0O0O.o00OoOO0.OooOoo0 r0 = r0.R7N8DF4OVS(r5)
            boolean r1 = r0.Wja3o2vx62
            if (r1 == 0) goto L_0x0037
            goto L_0x004d
        L_0x0037:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Pre-packaged database has an invalid schema: "
            r1.<init>(r2)
            java.lang.String r0 = r0.HISPj7KHQ7
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r5.<init>(r0)
            throw r5
        L_0x004d:
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"
            r5.OooO0Oo(r0)
            java.lang.String r0 = r4.identityHash
            java.lang.String r1 = "hash"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '"
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = "')"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r5.OooO0Oo(r0)
            oOOO0O0O.o00OoOO0.OooOoOO r5 = r4.delegate
            r5.eyd3OXAZgV()
            java.util.List<oOOO0O0O.o00OoOO0.OooOo0> r5 = r4.callbacks
            if (r5 == 0) goto L_0x008e
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L_0x007e:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x008e
            java.lang.Object r0 = r5.next()
            oOOO0O0O.o00OoOO0.OooOo0 r0 = (oOOO0O0O.o00OoOO0.C2476OooOo0) r0
            r0.getClass()
            goto L_0x007e
        L_0x008e:
            return
        L_0x008f:
            throw r5     // Catch:{ all -> 0x0090 }
        L_0x0090:
            r1 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r5)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OoOO0.C2482OooOoo.eyd3OXAZgV(oOOO0O0O.o00OooO0.eyd3OXAZgV):void");
    }
}
