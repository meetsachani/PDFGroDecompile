package androidx.room;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.HISPj7KHQ7;
import kotlin.collections.builders.SetBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o00OoOO0.C2468OooO0o0;
import oOOO0O0O.o00OoOO0.C2490Oooo0o0;
import oOOO0O0O.o00OoOO0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8366OooOo00;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class OooO00o {
    private static final String CREATE_TRACKING_TABLE_SQL = "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)";
    private static final String DROP_TRACKING_TABLE_SQL = "DROP TABLE IF EXISTS room_table_modification_log";
    private static final String INVALIDATED_COLUMN_NAME = "invalidated";
    private static final String RESET_UPDATED_TABLES_SQL = "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1";
    private static final String SELECT_UPDATED_TABLES_SQL = "SELECT * FROM room_table_modification_log WHERE invalidated = 1";
    private static final String TABLE_ID_COLUMN_NAME = "table_id";
    private static final String[] TRIGGERS = {"INSERT", "UPDATE", "DELETE"};
    private static final String UPDATE_TABLE_NAME = "room_table_modification_log";
    /* access modifiers changed from: private */
    public final BsUTWEAMAI database;
    /* access modifiers changed from: private */
    public final OooOOO0 observedTableStates;
    /* access modifiers changed from: private */
    public final DxDJysLV5r observedTableVersions;
    private Function0<Boolean> onAllowRefresh = new C2490Oooo0o0(0);
    private final Function1<Set<Integer>, Unit> onInvalidatedTablesIds;
    private final AtomicBoolean pendingRefresh = new AtomicBoolean(false);
    private final Map<String, String> shadowTablesMap;
    private final Map<String, Integer> tableIdLookup = new LinkedHashMap();
    private final String[] tablesNames;
    private final boolean useTempTable;
    private final Map<String, Set<String>> viewTables;

    public OooO00o(BsUTWEAMAI bsUTWEAMAI, HashMap hashMap, HashMap hashMap2, String[] strArr, boolean z, Function1 function1) {
        String str;
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "database");
        this.database = bsUTWEAMAI;
        this.shadowTablesMap = hashMap;
        this.viewTables = hashMap2;
        this.useTempTable = z;
        this.onInvalidatedTablesIds = function1;
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str2 = strArr[i];
            Locale locale = Locale.ROOT;
            String lowerCase = str2.toLowerCase(locale);
            C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
            this.tableIdLookup.put(lowerCase, Integer.valueOf(i));
            String str3 = this.shadowTablesMap.get(strArr[i]);
            if (str3 != null) {
                str = str3.toLowerCase(locale);
                C8255OooO0o0.OooOO0o(str, "toLowerCase(...)");
            } else {
                str = null;
            }
            if (str != null) {
                lowerCase = str;
            }
            strArr2[i] = lowerCase;
        }
        this.tablesNames = strArr2;
        for (Map.Entry next : this.shadowTablesMap.entrySet()) {
            Locale locale2 = Locale.ROOT;
            String lowerCase2 = ((String) next.getValue()).toLowerCase(locale2);
            C8255OooO0o0.OooOO0o(lowerCase2, "toLowerCase(...)");
            if (this.tableIdLookup.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) next.getKey()).toLowerCase(locale2);
                C8255OooO0o0.OooOO0o(lowerCase3, "toLowerCase(...)");
                Map<String, Integer> map = this.tableIdLookup;
                map.put(lowerCase3, HISPj7KHQ7.R7N8DF4OVS(lowerCase2, map));
            }
        }
        this.observedTableStates = new OooOOO0(this.tablesNames.length);
        this.observedTableVersions = new DxDJysLV5r(this.tablesNames.length);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object BsUTWEAMAI(androidx.room.OooO00o r17, oOOO0O0O.o00OoOO0.C2489Oooo0OO r18, int r19, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r20) {
        /*
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r17.getClass()
            boolean r4 = r3 instanceof androidx.room.TriggerBasedInvalidationTracker$startTrackingTable$1
            if (r4 == 0) goto L_0x001e
            r4 = r3
            androidx.room.TriggerBasedInvalidationTracker$startTrackingTable$1 r4 = (androidx.room.TriggerBasedInvalidationTracker$startTrackingTable$1) r4
            int r5 = r4.label
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L_0x001e
            int r5 = r5 - r6
            r4.label = r5
            goto L_0x0023
        L_0x001e:
            androidx.room.TriggerBasedInvalidationTracker$startTrackingTable$1 r4 = new androidx.room.TriggerBasedInvalidationTracker$startTrackingTable$1
            r4.<init>(r0, r3)
        L_0x0023:
            java.lang.Object r3 = r4.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r5 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r6 = r4.label
            r7 = 2
            r8 = 1
            if (r6 == 0) goto L_0x0068
            if (r6 == r8) goto L_0x0055
            if (r6 != r7) goto L_0x004d
            int r0 = r4.I$2
            int r1 = r4.I$1
            int r2 = r4.I$0
            java.lang.Object r6 = r4.L$3
            java.lang.String[] r6 = (java.lang.String[]) r6
            java.lang.Object r9 = r4.L$2
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r10 = r4.L$1
            oOOO0O0O.o00OoOO0.OooOOOO r10 = (oOOO0O0O.o00OoOO0.OooOOOO) r10
            java.lang.Object r11 = r4.L$0
            androidx.room.OooO00o r11 = (androidx.room.OooO00o) r11
            kotlin.Wja3o2vx62.Wja3o2vx62(r3)
            r3 = r8
            goto L_0x00ef
        L_0x004d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0055:
            int r0 = r4.I$0
            java.lang.Object r1 = r4.L$1
            oOOO0O0O.o00OoOO0.OooOOOO r1 = (oOOO0O0O.o00OoOO0.OooOOOO) r1
            java.lang.Object r2 = r4.L$0
            androidx.room.OooO00o r2 = (androidx.room.OooO00o) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r3)
            r16 = r2
            r2 = r0
            r0 = r16
            goto L_0x008d
        L_0x0068:
            kotlin.Wja3o2vx62.Wja3o2vx62(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "INSERT OR IGNORE INTO room_table_modification_log VALUES("
            r3.<init>(r6)
            r3.append(r2)
            java.lang.String r6 = ", 0)"
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            r4.L$0 = r0
            r4.L$1 = r1
            r4.I$0 = r2
            r4.label = r8
            java.lang.Object r3 = oOOO0O0O.o00OoOO0.C2495eyd3OXAZgV.Wja3o2vx62(r1, r3, r4)
            if (r3 != r5) goto L_0x008d
            goto L_0x00f4
        L_0x008d:
            java.lang.String[] r3 = r0.tablesNames
            r3 = r3[r2]
            java.lang.String[] r6 = TRIGGERS
            int r9 = r6.length
            r10 = 0
            r11 = r0
            r0 = r9
            r9 = r3
            r16 = r10
            r10 = r1
            r1 = r16
        L_0x009d:
            if (r1 >= r0) goto L_0x00f2
            r3 = r6[r1]
            boolean r12 = r11.useTempTable
            if (r12 == 0) goto L_0x00a8
            java.lang.String r12 = "TEMP"
            goto L_0x00aa
        L_0x00a8:
            java.lang.String r12 = ""
        L_0x00aa:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "room_table_modification_trigger_"
            r13.<init>(r14)
            r13.append(r9)
            r14 = 95
            r13.append(r14)
            r13.append(r3)
            java.lang.String r13 = r13.toString()
            java.lang.String r14 = "CREATE "
            java.lang.String r15 = " TRIGGER IF NOT EXISTS `"
            java.lang.String r8 = "` AFTER "
            java.lang.StringBuilder r8 = oOOO0O0O.o000ooo0.OooOOO0.OooO0oo(r14, r12, r15, r13, r8)
            java.lang.String r12 = " ON `"
            java.lang.String r13 = "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = "
            oOOO0O0O.OoooOoo.C0810OooO0o.OooOo00(r8, r3, r12, r9, r13)
            java.lang.String r3 = " AND invalidated = 0; END"
            java.lang.String r3 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0o0(r8, r2, r3)
            r4.L$0 = r11
            r4.L$1 = r10
            r4.L$2 = r9
            r4.L$3 = r6
            r4.I$0 = r2
            r4.I$1 = r1
            r4.I$2 = r0
            r4.label = r7
            java.lang.Object r3 = oOOO0O0O.o00OoOO0.C2495eyd3OXAZgV.Wja3o2vx62(r10, r3, r4)
            if (r3 != r5) goto L_0x00ee
            goto L_0x00f4
        L_0x00ee:
            r3 = 1
        L_0x00ef:
            int r1 = r1 + r3
            r8 = r3
            goto L_0x009d
        L_0x00f2:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
        L_0x00f4:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.OooO00o.BsUTWEAMAI(androidx.room.OooO00o, oOOO0O0O.o00OoOO0.Oooo0OO, int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object HISPj7KHQ7(androidx.room.OooO00o r4, oOOO0O0O.o00OoOO0.OooOOOO r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            r4.getClass()
            boolean r0 = r6 instanceof androidx.room.TriggerBasedInvalidationTracker$checkInvalidatedTables$1
            if (r0 == 0) goto L_0x0016
            r0 = r6
            androidx.room.TriggerBasedInvalidationTracker$checkInvalidatedTables$1 r0 = (androidx.room.TriggerBasedInvalidationTracker$checkInvalidatedTables$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            androidx.room.TriggerBasedInvalidationTracker$checkInvalidatedTables$1 r0 = new androidx.room.TriggerBasedInvalidationTracker$checkInvalidatedTables$1
            r0.<init>(r4, r6)
        L_0x001b:
            java.lang.Object r4 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r6 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0041
            if (r1 == r3) goto L_0x0039
            if (r1 != r2) goto L_0x0031
            java.lang.Object r5 = r0.L$0
            java.util.Set r5 = (java.util.Set) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r4)
            goto L_0x0071
        L_0x0031:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0039:
            java.lang.Object r5 = r0.L$0
            oOOO0O0O.o00OoOO0.OooOOOO r5 = (oOOO0O0O.o00OoOO0.OooOOOO) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r4)
            goto L_0x0057
        L_0x0041:
            kotlin.Wja3o2vx62.Wja3o2vx62(r4)
            oOOO0O0O.o.HISPj7KHQ7 r4 = new oOOO0O0O.o.HISPj7KHQ7
            r1 = 2
            r4.<init>(r1)
            r0.L$0 = r5
            r0.label = r3
            java.lang.String r1 = "SELECT * FROM room_table_modification_log WHERE invalidated = 1"
            java.lang.Object r4 = r5.Wja3o2vx62(r1, r4, r0)
            if (r4 != r6) goto L_0x0057
            goto L_0x0074
        L_0x0057:
            java.util.Set r4 = (java.util.Set) r4
            r1 = r4
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ r3
            if (r1 == 0) goto L_0x0073
            r0.L$0 = r4
            r0.label = r2
            java.lang.String r1 = "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1"
            java.lang.Object r5 = oOOO0O0O.o00OoOO0.C2495eyd3OXAZgV.Wja3o2vx62(r5, r1, r0)
            if (r5 != r6) goto L_0x0070
            goto L_0x0074
        L_0x0070:
            r5 = r4
        L_0x0071:
            r6 = r5
            goto L_0x0074
        L_0x0073:
            r6 = r4
        L_0x0074:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.OooO00o.HISPj7KHQ7(androidx.room.OooO00o, oOOO0O0O.o00OoOO0.OooOOOO, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object R7N8DF4OVS(androidx.room.OooO00o r8, oOOO0O0O.o00OoOO0.C2489Oooo0OO r9, int r10, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r11) {
        /*
            r8.getClass()
            boolean r0 = r11 instanceof androidx.room.TriggerBasedInvalidationTracker$stopTrackingTable$1
            if (r0 == 0) goto L_0x0016
            r0 = r11
            androidx.room.TriggerBasedInvalidationTracker$stopTrackingTable$1 r0 = (androidx.room.TriggerBasedInvalidationTracker$stopTrackingTable$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            androidx.room.TriggerBasedInvalidationTracker$stopTrackingTable$1 r0 = new androidx.room.TriggerBasedInvalidationTracker$stopTrackingTable$1
            r0.<init>(r8, r11)
        L_0x001b:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0044
            if (r2 != r3) goto L_0x003c
            int r8 = r0.I$1
            int r9 = r0.I$0
            java.lang.Object r10 = r0.L$2
            java.lang.String[] r10 = (java.lang.String[]) r10
            java.lang.Object r2 = r0.L$1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r4 = r0.L$0
            oOOO0O0O.o00OoOO0.OooOOOO r4 = (oOOO0O0O.o00OoOO0.OooOOOO) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            r11 = r10
            r10 = r4
            goto L_0x008a
        L_0x003c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0044:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            java.lang.String[] r8 = r8.tablesNames
            r8 = r8[r10]
            java.lang.String[] r10 = TRIGGERS
            int r11 = r10.length
            r2 = 0
            r7 = r2
            r2 = r8
            r8 = r11
            r11 = r10
            r10 = r9
            r9 = r7
        L_0x0055:
            if (r9 >= r8) goto L_0x008c
            r4 = r11[r9]
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "room_table_modification_trigger_"
            r5.<init>(r6)
            r5.append(r2)
            r6 = 95
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "DROP TRIGGER IF EXISTS `"
            r6 = 96
            java.lang.String r4 = oOOO0O0O.o000ooo0.OooOOO0.eyd3OXAZgV(r6, r5, r4)
            r0.L$0 = r10
            r0.L$1 = r2
            r0.L$2 = r11
            r0.I$0 = r9
            r0.I$1 = r8
            r0.label = r3
            java.lang.Object r4 = oOOO0O0O.o00OoOO0.C2495eyd3OXAZgV.Wja3o2vx62(r10, r4, r0)
            if (r4 != r1) goto L_0x008a
            goto L_0x008e
        L_0x008a:
            int r9 = r9 + r3
            goto L_0x0055
        L_0x008c:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x008e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.OooO00o.R7N8DF4OVS(androidx.room.OooO00o, oOOO0O0O.o00OoOO0.Oooo0OO, int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final boolean OooO00o(int[] iArr) {
        C8255OooO0o0.OooOOO0(iArr, "tableIds");
        return this.observedTableStates.DxDJysLV5r(iArr);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: kotlin.jvm.functions.Function0} */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0080, code lost:
        if (r9.isEmpty() == false) goto L_0x0082;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x005d A[Catch:{ all -> 0x0030 }] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x005f A[Catch:{ all -> 0x0030 }] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0063 A[Catch:{ all -> 0x0030 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x007a A[Catch:{ all -> 0x0030 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooO0O0(java.lang.String[] r6, kotlin.jvm.functions.Function0 r7, kotlin.jvm.functions.Function0 r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof androidx.room.TriggerBasedInvalidationTracker$refreshInvalidation$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            androidx.room.TriggerBasedInvalidationTracker$refreshInvalidation$1 r0 = (androidx.room.TriggerBasedInvalidationTracker$refreshInvalidation$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.room.TriggerBasedInvalidationTracker$refreshInvalidation$1 r0 = new androidx.room.TriggerBasedInvalidationTracker$refreshInvalidation$1
            r0.<init>(r5, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003a
            if (r2 != r3) goto L_0x0032
            java.lang.Object r6 = r0.L$1
            int[] r6 = (int[]) r6
            java.lang.Object r7 = r0.L$0
            r8 = r7
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)     // Catch:{ all -> 0x0030 }
            goto L_0x0057
        L_0x0030:
            r6 = move-exception
            goto L_0x008a
        L_0x0032:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x003a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            kotlin.Pair r6 = r5.OooO0oO(r6)
            java.lang.Object r6 = r6.component2()
            int[] r6 = (int[]) r6
            r7.invoke()
            r0.L$0 = r8     // Catch:{ all -> 0x0030 }
            r0.L$1 = r6     // Catch:{ all -> 0x0030 }
            r0.label = r3     // Catch:{ all -> 0x0030 }
            java.lang.Object r9 = r5.SJowARcXwM(r0)     // Catch:{ all -> 0x0030 }
            if (r9 != r1) goto L_0x0057
            return r1
        L_0x0057:
            java.util.Set r9 = (java.util.Set) r9     // Catch:{ all -> 0x0030 }
            int r7 = r6.length     // Catch:{ all -> 0x0030 }
            r0 = 0
            if (r7 != 0) goto L_0x005f
            r7 = r3
            goto L_0x0060
        L_0x005f:
            r7 = r0
        L_0x0060:
            r7 = r7 ^ r3
            if (r7 == 0) goto L_0x007a
            int r7 = r6.length     // Catch:{ all -> 0x0030 }
            r1 = r0
        L_0x0065:
            if (r1 >= r7) goto L_0x0078
            r2 = r6[r1]     // Catch:{ all -> 0x0030 }
            java.lang.Integer r4 = new java.lang.Integer     // Catch:{ all -> 0x0030 }
            r4.<init>(r2)     // Catch:{ all -> 0x0030 }
            boolean r2 = r9.contains(r4)     // Catch:{ all -> 0x0030 }
            if (r2 == 0) goto L_0x0075
            goto L_0x0082
        L_0x0075:
            int r1 = r1 + 1
            goto L_0x0065
        L_0x0078:
            r3 = r0
            goto L_0x0082
        L_0x007a:
            java.util.Collection r9 = (java.util.Collection) r9     // Catch:{ all -> 0x0030 }
            boolean r6 = r9.isEmpty()     // Catch:{ all -> 0x0030 }
            if (r6 != 0) goto L_0x0078
        L_0x0082:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r3)     // Catch:{ all -> 0x0030 }
            r8.invoke()
            return r6
        L_0x008a:
            r8.invoke()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.OooO00o.OooO0O0(java.lang.String[], kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final void OooO0OO(Function0 function0, Function0 function02) {
        C8255OooO0o0.OooOOO0(function0, "onRefreshScheduled");
        C8255OooO0o0.OooOOO0(function02, "onRefreshCompleted");
        if (this.pendingRefresh.compareAndSet(false, true)) {
            function0.invoke();
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(this.database.OooO0Oo(), new C8366OooOo00("Room Invalidation Tracker Refresh"), (CoroutineStart) null, new TriggerBasedInvalidationTracker$refreshInvalidationAsync$3(this, function02, (C9872eyd3OXAZgV<? super TriggerBasedInvalidationTracker$refreshInvalidationAsync$3>) null), 2);
        }
    }

    public final void OooO0Oo() {
        this.observedTableStates.BsUTWEAMAI();
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooO0o(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof androidx.room.TriggerBasedInvalidationTracker$syncTriggers$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            androidx.room.TriggerBasedInvalidationTracker$syncTriggers$1 r0 = (androidx.room.TriggerBasedInvalidationTracker$syncTriggers$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.room.TriggerBasedInvalidationTracker$syncTriggers$1 r0 = new androidx.room.TriggerBasedInvalidationTracker$syncTriggers$1
            r0.<init>(r7, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r0 = r0.L$0
            oOOO0O0O.o00OoOO.HISPj7KHQ7 r0 = (oOOO0O0O.o00OoOO.C2463HISPj7KHQ7) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)     // Catch:{ all -> 0x002b }
            goto L_0x0059
        L_0x002b:
            r8 = move-exception
            goto L_0x0061
        L_0x002d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            androidx.room.BsUTWEAMAI r8 = r7.database
            oOOO0O0O.o00OoOO.HISPj7KHQ7 r8 = r8.OooO0OO()
            boolean r2 = r8.HISPj7KHQ7()
            if (r2 == 0) goto L_0x0065
            androidx.room.BsUTWEAMAI r2 = r7.database     // Catch:{ all -> 0x005d }
            androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1 r4 = new androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1     // Catch:{ all -> 0x005d }
            r5 = 0
            r4.<init>(r7, r5)     // Catch:{ all -> 0x005d }
            r0.L$0 = r8     // Catch:{ all -> 0x005d }
            r0.label = r3     // Catch:{ all -> 0x005d }
            r3 = 0
            java.lang.Object r0 = r2.OooOo0O(r3, r4, r0)     // Catch:{ all -> 0x005d }
            if (r0 != r1) goto L_0x0058
            return r1
        L_0x0058:
            r0 = r8
        L_0x0059:
            r0.Wja3o2vx62()
            goto L_0x0065
        L_0x005d:
            r0 = move-exception
            r6 = r0
            r0 = r8
            r8 = r6
        L_0x0061:
            r0.Wja3o2vx62()
            throw r8
        L_0x0065:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.OooO00o.OooO0o(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final void OooO0o0(C2468OooO0o0 oooO0o0) {
        this.onAllowRefresh = oooO0o0;
    }

    public final Pair OooO0oO(String[] strArr) {
        C8255OooO0o0.OooOOO0(strArr, "names");
        SetBuilder setBuilder = new SetBuilder();
        int i = 0;
        for (String str : strArr) {
            Map<String, Set<String>> map = this.viewTables;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
            Set set = map.get(lowerCase);
            if (set != null) {
                setBuilder.addAll(set);
            } else {
                setBuilder.add(str);
            }
        }
        String[] strArr2 = (String[]) setBuilder.build().toArray(new String[0]);
        int length = strArr2.length;
        int[] iArr = new int[length];
        while (i < length) {
            String str2 = strArr2[i];
            Map<String, Integer> map2 = this.tableIdLookup;
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            C8255OooO0o0.OooOO0o(lowerCase2, "toLowerCase(...)");
            Integer num = map2.get(lowerCase2);
            if (num != null) {
                iArr[i] = num.intValue();
                i++;
            } else {
                throw new IllegalArgumentException("There is no table with name ".concat(str2));
            }
        }
        return new Pair(strArr2, iArr);
    }

    public final boolean OyIbF7L6XB(int[] iArr) {
        return this.observedTableStates.eyd3OXAZgV(iArr);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0093 A[Catch:{ all -> 0x002f }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object SJowARcXwM(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$1 r0 = (androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$1 r0 = new androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$1
            r0.<init>(r7, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003a
            if (r2 != r3) goto L_0x0032
            java.lang.Object r1 = r0.L$1
            oOOO0O0O.o00OoOO.HISPj7KHQ7 r1 = (oOOO0O0O.o00OoOO.C2463HISPj7KHQ7) r1
            java.lang.Object r0 = r0.L$0
            androidx.room.OooO00o r0 = (androidx.room.OooO00o) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)     // Catch:{ all -> 0x002f }
            goto L_0x0087
        L_0x002f:
            r8 = move-exception
            goto L_0x00a3
        L_0x0032:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x003a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            androidx.room.BsUTWEAMAI r8 = r7.database
            oOOO0O0O.o00OoOO.HISPj7KHQ7 r8 = r8.OooO0OO()
            boolean r2 = r8.HISPj7KHQ7()
            if (r2 == 0) goto L_0x00a7
            java.util.concurrent.atomic.AtomicBoolean r2 = r7.pendingRefresh     // Catch:{ all -> 0x00a1 }
            r4 = 0
            boolean r2 = r2.compareAndSet(r3, r4)     // Catch:{ all -> 0x00a1 }
            if (r2 != 0) goto L_0x005b
            kotlin.collections.EmptySet r0 = kotlin.collections.EmptySet.INSTANCE     // Catch:{ all -> 0x00a1 }
            r8.Wja3o2vx62()
            return r0
        L_0x0058:
            r1 = r8
            r8 = r0
            goto L_0x00a3
        L_0x005b:
            kotlin.jvm.functions.Function0<java.lang.Boolean> r2 = r7.onAllowRefresh     // Catch:{ all -> 0x00a1 }
            java.lang.Object r2 = r2.invoke()     // Catch:{ all -> 0x00a1 }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ all -> 0x00a1 }
            boolean r2 = r2.booleanValue()     // Catch:{ all -> 0x00a1 }
            if (r2 != 0) goto L_0x006f
            kotlin.collections.EmptySet r0 = kotlin.collections.EmptySet.INSTANCE     // Catch:{ all -> 0x00a1 }
            r8.Wja3o2vx62()
            return r0
        L_0x006f:
            androidx.room.BsUTWEAMAI r2 = r7.database     // Catch:{ all -> 0x00a1 }
            androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1 r5 = new androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1     // Catch:{ all -> 0x00a1 }
            r6 = 0
            r5.<init>(r7, r6)     // Catch:{ all -> 0x00a1 }
            r0.L$0 = r7     // Catch:{ all -> 0x00a1 }
            r0.L$1 = r8     // Catch:{ all -> 0x00a1 }
            r0.label = r3     // Catch:{ all -> 0x00a1 }
            java.lang.Object r0 = r2.OooOo0O(r4, r5, r0)     // Catch:{ all -> 0x00a1 }
            if (r0 != r1) goto L_0x0084
            return r1
        L_0x0084:
            r1 = r8
            r8 = r0
            r0 = r7
        L_0x0087:
            java.util.Set r8 = (java.util.Set) r8     // Catch:{ all -> 0x002f }
            r2 = r8
            java.util.Collection r2 = (java.util.Collection) r2     // Catch:{ all -> 0x002f }
            boolean r2 = r2.isEmpty()     // Catch:{ all -> 0x002f }
            r2 = r2 ^ r3
            if (r2 == 0) goto L_0x009d
            androidx.room.DxDJysLV5r r2 = r0.observedTableVersions     // Catch:{ all -> 0x002f }
            r2.Wja3o2vx62(r8)     // Catch:{ all -> 0x002f }
            kotlin.jvm.functions.Function1<java.util.Set<java.lang.Integer>, kotlin.Unit> r0 = r0.onInvalidatedTablesIds     // Catch:{ all -> 0x002f }
            r0.invoke(r8)     // Catch:{ all -> 0x002f }
        L_0x009d:
            r1.Wja3o2vx62()
            return r8
        L_0x00a1:
            r0 = move-exception
            goto L_0x0058
        L_0x00a3:
            r1.Wja3o2vx62()
            throw r8
        L_0x00a7:
            kotlin.collections.EmptySet r8 = kotlin.collections.EmptySet.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.OooO00o.SJowARcXwM(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0049, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004a, code lost:
        oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0oo(r0, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x004d, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void cWbN6pumKk(oOOO0O0O.o00OoOOo.C2509HISPj7KHQ7 r7) {
        /*
            r6 = this;
            java.lang.String r0 = "PRAGMA query_only"
            oOOO0O0O.o00OoOOo.SJowARcXwM r0 = r7.o0000(r0)
            r0.OooO0O0()     // Catch:{ all -> 0x0047 }
            r1 = 0
            long r2 = r0.getLong(r1)     // Catch:{ all -> 0x0047 }
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x0016
            r2 = 1
            goto L_0x0017
        L_0x0016:
            r2 = r1
        L_0x0017:
            r3 = 0
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0oo(r0, r3)
            if (r2 != 0) goto L_0x0046
            java.lang.String r0 = "PRAGMA temp_store = MEMORY"
            oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOo0O(r7, r0)
            java.lang.String r0 = "PRAGMA recursive_triggers = 1"
            oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOo0O(r7, r0)
            java.lang.String r0 = "DROP TABLE IF EXISTS room_table_modification_log"
            oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOo0O(r7, r0)
            boolean r0 = r6.useTempTable
            java.lang.String r2 = "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)"
            if (r0 == 0) goto L_0x0036
            oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOo0O(r7, r2)
            goto L_0x0041
        L_0x0036:
            java.lang.String r0 = "TEMP"
            java.lang.String r3 = ""
            java.lang.String r0 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00oO0o(r2, r0, r3, r1)
            oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOo0O(r7, r0)
        L_0x0041:
            oOOO0O0O.o00OoOO0.OooOOO0 r7 = r6.observedTableStates
            r7.HISPj7KHQ7()
        L_0x0046:
            return
        L_0x0047:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x0049 }
        L_0x0049:
            r1 = move-exception
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0oo(r0, r7)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.OooO00o.cWbN6pumKk(oOOO0O0O.o00OoOOo.HISPj7KHQ7):void");
    }
}
