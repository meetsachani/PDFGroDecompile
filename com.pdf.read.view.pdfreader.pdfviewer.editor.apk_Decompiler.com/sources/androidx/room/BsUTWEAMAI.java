package androidx.room;

import android.os.Looper;
import androidx.room.support.HISPj7KHQ7;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlin.NotImplementedError;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KClass;
import oOOO0O0O.o00OoOO.C2463HISPj7KHQ7;
import oOOO0O0O.o00OoOO0.C2465DxDJysLV5r;
import oOOO0O0O.o00OoOO0.C2473OooOOo;
import oOOO0O0O.o00OoOO0.C2475OooOOoo;
import oOOO0O0O.o00OoOO0.C2477OooOo0O;
import oOOO0O0O.o00OoOOo.C2509HISPj7KHQ7;
import oOOO0O0O.o00Ooo0o.C2624OooO00o;
import oOOO0O0O.o00Ooo0o.C2628Wja3o2vx62;
import oOOO0O0O.o00Ooo0o.C2629cWbN6pumKk;
import oOOO0O0O.o00OooO0.C2641eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class BsUTWEAMAI {
    public static final C2477OooOo0O Companion = new Object();
    private boolean allowMainThreadQueries;
    private HISPj7KHQ7 autoCloser;
    private final C2463HISPj7KHQ7 closeBarrier = new C2463HISPj7KHQ7(new RoomDatabase$closeBarrier$1(this));
    /* access modifiers changed from: private */
    public C2473OooOOo connectionManager;
    private C8365OooOo0 coroutineScope;
    private Executor internalQueryExecutor;
    private Wja3o2vx62 internalTracker;
    private Executor internalTransactionExecutor;
    private final ThreadLocal<Integer> suspendingTransactionId = new ThreadLocal<>();
    private C9869SJowARcXwM transactionContext;
    private final Map<KClass<?>, Object> typeConverters = new LinkedHashMap();
    private boolean useTempTrackingTable = true;

    public static final void Wja3o2vx62(BsUTWEAMAI bsUTWEAMAI) {
        C8365OooOo0 oooOo0 = bsUTWEAMAI.coroutineScope;
        if (oooOo0 != null) {
            C6887OooO0oo.OooO0oo(oooOo0, (CancellationException) null);
            bsUTWEAMAI.OooO0o0().OooOO0();
            C2473OooOOo oooOOo = bsUTWEAMAI.connectionManager;
            if (oooOOo != null) {
                oooOOo.Wja3o2vx62();
            } else {
                C8255OooO0o0.Ooooo00("connectionManager");
                throw null;
            }
        } else {
            C8255OooO0o0.Ooooo00("coroutineScope");
            throw null;
        }
    }

    public final void BsUTWEAMAI() {
        if (OooOOO() && !OooOOOO() && this.suspendingTransactionId.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.".toString());
        }
    }

    public final void DxDJysLV5r() {
        if (!this.allowMainThreadQueries) {
            if (!(!(Looper.getMainLooper().getThread() == Thread.currentThread()))) {
                throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.".toString());
            }
        }
    }

    public Map OooO() {
        return kotlin.collections.HISPj7KHQ7.BsUTWEAMAI();
    }

    public final void OooO00o() {
        HISPj7KHQ7 hISPj7KHQ7 = this.autoCloser;
        if (hISPj7KHQ7 == null) {
            OooO0o().getWritableDatabase().OooOooo();
            if (!OooOOOO()) {
                OooO0o0().OooO0oO();
                return;
            }
            return;
        }
        hISPj7KHQ7.BsUTWEAMAI(new C2475OooOOoo(this, 0));
    }

    public List OooO0O0(LinkedHashMap linkedHashMap) {
        return EmptyList.INSTANCE;
    }

    public final C2463HISPj7KHQ7 OooO0OO() {
        return this.closeBarrier;
    }

    public final C8365OooOo0 OooO0Oo() {
        C8365OooOo0 oooOo0 = this.coroutineScope;
        if (oooOo0 != null) {
            return oooOo0;
        }
        C8255OooO0o0.Ooooo00("coroutineScope");
        throw null;
    }

    public final C2629cWbN6pumKk OooO0o() {
        C2473OooOOo oooOOo = this.connectionManager;
        if (oooOOo != null) {
            C2629cWbN6pumKk eyd3OXAZgV = oooOOo.eyd3OXAZgV();
            if (eyd3OXAZgV != null) {
                return eyd3OXAZgV;
            }
            throw new IllegalStateException("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.".toString());
        }
        C8255OooO0o0.Ooooo00("connectionManager");
        throw null;
    }

    public final Wja3o2vx62 OooO0o0() {
        Wja3o2vx62 wja3o2vx62 = this.internalTracker;
        if (wja3o2vx62 != null) {
            return wja3o2vx62;
        }
        C8255OooO0o0.Ooooo00("internalTracker");
        throw null;
    }

    public final C9869SJowARcXwM OooO0oO() {
        C8365OooOo0 oooOo0 = this.coroutineScope;
        if (oooOo0 != null) {
            return oooOo0.getCoroutineContext();
        }
        C8255OooO0o0.Ooooo00("coroutineScope");
        throw null;
    }

    public Set OooO0oo() {
        return EmptySet.INSTANCE;
    }

    public final ThreadLocal OooOO0() {
        return this.suspendingTransactionId;
    }

    public final C9869SJowARcXwM OooOO0O() {
        C9869SJowARcXwM sJowARcXwM = this.transactionContext;
        if (sJowARcXwM != null) {
            return sJowARcXwM;
        }
        C8255OooO0o0.Ooooo00("transactionContext");
        throw null;
    }

    public final Executor OooOO0o() {
        Executor executor = this.internalTransactionExecutor;
        if (executor != null) {
            return executor;
        }
        C8255OooO0o0.Ooooo00("internalTransactionExecutor");
        throw null;
    }

    public final boolean OooOOO() {
        C2473OooOOo oooOOo = this.connectionManager;
        if (oooOOo != null) {
            return oooOOo.eyd3OXAZgV() != null;
        }
        C8255OooO0o0.Ooooo00("connectionManager");
        throw null;
    }

    public final boolean OooOOO0() {
        return this.useTempTrackingTable;
    }

    public final boolean OooOOOO() {
        return OooOOoo() && OooO0o().getWritableDatabase().o000OOo();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00dc, code lost:
        throw new java.lang.IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.".toString());
     */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x035e  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x0365  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x0381  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x03a6  */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x03c1  */
    /* JADX WARNING: Removed duplicated region for block: B:175:0x0231 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:185:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0229 A[LOOP:9: B:64:0x01fc->B:75:0x0229, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOOo(oOOO0O0O.o00OoOO0.C2465DxDJysLV5r r15) {
        /*
            r14 = this;
            boolean r0 = r15.eyd3OXAZgV()
            r14.useTempTrackingTable = r0
            r0 = 0
            r1 = 1
            kotlin.NotImplementedError r2 = new kotlin.NotImplementedError     // Catch:{ NotImplementedError -> 0x000e }
            r2.<init>(r0, r1, r0)     // Catch:{ NotImplementedError -> 0x000e }
            throw r2     // Catch:{ NotImplementedError -> 0x000e }
        L_0x000e:
            oOOO0O0O.o00OoOO0.OooOOo r2 = new oOOO0O0O.o00OoOO0.OooOOo
            oOOO0O0O.o00OoOO0.OooOOoo r3 = new oOOO0O0O.o00OoOO0.OooOOoo
            r4 = 1
            r3.<init>(r14, r4)
            r2.<init>(r15, r3)
            r14.connectionManager = r2
            androidx.room.Wja3o2vx62 r2 = r14.SJowARcXwM()
            r14.internalTracker = r2
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.util.Set r3 = r14.OooO0oo()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r5 = 10
            int r6 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r3, r5)
            r4.<init>(r6)
            java.util.Iterator r3 = r3.iterator()
        L_0x003b:
            boolean r6 = r3.hasNext()
            java.lang.String r7 = "<this>"
            if (r6 == 0) goto L_0x0054
            java.lang.Object r6 = r3.next()
            java.lang.Class r6 = (java.lang.Class) r6
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r7)
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r6 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r6)
            r4.add(r6)
            goto L_0x003b
        L_0x0054:
            java.util.Set r3 = oOOO0O0O.oO0oO0.OooOO0.o000OoO(r4)
            int r4 = r3.size()
            boolean[] r6 = new boolean[r4]
            java.util.Iterator r3 = r3.iterator()
        L_0x0062:
            boolean r8 = r3.hasNext()
            r9 = -1
            java.util.List r10 = r15.OooO0oo
            if (r8 == 0) goto L_0x00bb
            java.lang.Object r8 = r3.next()
            kotlin.reflect.KClass r8 = (kotlin.reflect.KClass) r8
            r11 = r10
            java.util.Collection r11 = (java.util.Collection) r11
            int r11 = r11.size()
            int r11 = r11 + r9
            if (r11 < 0) goto L_0x0090
        L_0x007b:
            int r12 = r11 + -1
            java.lang.Object r13 = r10.get(r11)
            boolean r13 = r8.isInstance(r13)
            if (r13 == 0) goto L_0x008b
            r6[r11] = r1
            r9 = r11
            goto L_0x0090
        L_0x008b:
            if (r12 >= 0) goto L_0x008e
            goto L_0x0090
        L_0x008e:
            r11 = r12
            goto L_0x007b
        L_0x0090:
            if (r9 < 0) goto L_0x009a
            java.lang.Object r9 = r10.get(r9)
            r2.put(r8, r9)
            goto L_0x0062
        L_0x009a:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r0 = "A required auto migration spec ("
            r15.<init>(r0)
            java.lang.String r0 = r8.getQualifiedName()
            r15.append(r0)
            java.lang.String r0 = ") is missing in the database configuration."
            r15.append(r0)
            java.lang.String r15 = r15.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r15 = r15.toString()
            r0.<init>(r15)
            throw r0
        L_0x00bb:
            java.util.Collection r10 = (java.util.Collection) r10
            int r3 = r10.size()
            int r3 = r3 + r9
            if (r3 < 0) goto L_0x00dd
        L_0x00c4:
            int r8 = r3 + -1
            if (r3 >= r4) goto L_0x00d1
            boolean r3 = r6[r3]
            if (r3 == 0) goto L_0x00d1
            if (r8 >= 0) goto L_0x00cf
            goto L_0x00dd
        L_0x00cf:
            r3 = r8
            goto L_0x00c4
        L_0x00d1:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder."
            java.lang.String r0 = r0.toString()
            r15.<init>(r0)
            throw r15
        L_0x00dd:
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            int r4 = r2.size()
            int r4 = oOOO0O0O.oO0oO0.C8190OooOoO0.Wja3o2vx62(r4)
            r3.<init>(r4)
            java.util.Set r2 = r2.entrySet()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L_0x00f4:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0112
            java.lang.Object r4 = r2.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r6 = r4.getKey()
            kotlin.reflect.KClass r6 = (kotlin.reflect.KClass) r6
            java.lang.Class r6 = oOOO0O0O.o00oo000.OooO0O0.OooOO0o(r6)
            java.lang.Object r4 = r4.getValue()
            r3.put(r6, r4)
            goto L_0x00f4
        L_0x0112:
            java.util.List r2 = r14.OooO0O0(r3)
            java.util.Iterator r2 = r2.iterator()
        L_0x011a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x015a
            java.lang.Object r3 = r2.next()
            oOOO0O0O.o00OoOo0.Wja3o2vx62 r3 = (oOOO0O0O.o00OoOo0.C2530Wja3o2vx62) r3
            int r4 = r3.HISPj7KHQ7
            oOOO0O0O.o00OoOO0.OooOo0o r6 = r15.DxDJysLV5r
            java.util.Map r8 = r6.Wja3o2vx62()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r4)
            boolean r10 = r8.containsKey(r10)
            if (r10 == 0) goto L_0x0153
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r4 = r8.get(r4)
            java.util.Map r4 = (java.util.Map) r4
            if (r4 != 0) goto L_0x0148
            java.util.Map r4 = kotlin.collections.HISPj7KHQ7.BsUTWEAMAI()
        L_0x0148:
            int r8 = r3.Wja3o2vx62
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            boolean r4 = r4.containsKey(r8)
            goto L_0x0154
        L_0x0153:
            r4 = 0
        L_0x0154:
            if (r4 != 0) goto L_0x011a
            r6.HISPj7KHQ7(r3)
            goto L_0x011a
        L_0x015a:
            java.util.Map r2 = r14.OooO()
            java.util.Set r2 = r2.entrySet()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            int r3 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r2, r5)
            int r3 = oOOO0O0O.oO0oO0.C8190OooOoO0.Wja3o2vx62(r3)
            r4 = 16
            if (r3 >= r4) goto L_0x0171
            r3 = r4
        L_0x0171:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>(r3)
            java.util.Iterator r2 = r2.iterator()
        L_0x017a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x01d0
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r6 = r3.getKey()
            java.lang.Class r6 = (java.lang.Class) r6
            java.lang.Object r3 = r3.getValue()
            java.util.List r3 = (java.util.List) r3
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r7)
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r6 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r6)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r8 = new java.util.ArrayList
            int r10 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r3, r5)
            r8.<init>(r10)
            java.util.Iterator r3 = r3.iterator()
        L_0x01a8:
            boolean r10 = r3.hasNext()
            if (r10 == 0) goto L_0x01bf
            java.lang.Object r10 = r3.next()
            java.lang.Class r10 = (java.lang.Class) r10
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r7)
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r10 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r10)
            r8.add(r10)
            goto L_0x01a8
        L_0x01bf:
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r6, r8)
            java.lang.Object r6 = r3.getFirst()
            java.lang.Object r3 = r3.getSecond()
            r4.put(r6, r3)
            goto L_0x017a
        L_0x01d0:
            int r2 = r4.size()
            boolean[] r2 = new boolean[r2]
            java.util.Set r3 = r4.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L_0x01de:
            boolean r4 = r3.hasNext()
            java.util.List r5 = r15.OooO0oO
            if (r4 == 0) goto L_0x025e
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r6 = r4.getKey()
            kotlin.reflect.KClass r6 = (kotlin.reflect.KClass) r6
            java.lang.Object r4 = r4.getValue()
            java.util.List r4 = (java.util.List) r4
            java.util.Iterator r4 = r4.iterator()
        L_0x01fc:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L_0x01de
            java.lang.Object r7 = r4.next()
            kotlin.reflect.KClass r7 = (kotlin.reflect.KClass) r7
            r8 = r5
            java.util.Collection r8 = (java.util.Collection) r8
            int r8 = r8.size()
            int r8 = r8 + r9
            if (r8 < 0) goto L_0x0226
        L_0x0212:
            int r10 = r8 + -1
            java.lang.Object r11 = r5.get(r8)
            boolean r11 = r7.isInstance(r11)
            if (r11 == 0) goto L_0x0221
            r2[r8] = r1
            goto L_0x0227
        L_0x0221:
            if (r10 >= 0) goto L_0x0224
            goto L_0x0226
        L_0x0224:
            r8 = r10
            goto L_0x0212
        L_0x0226:
            r8 = r9
        L_0x0227:
            if (r8 < 0) goto L_0x0231
            java.lang.Object r8 = r5.get(r8)
            r14.eyd3OXAZgV(r7, r8)
            goto L_0x01fc
        L_0x0231:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r0 = "A required type converter ("
            r15.<init>(r0)
            java.lang.String r0 = r7.getQualifiedName()
            r15.append(r0)
            java.lang.String r0 = ") for "
            r15.append(r0)
            java.lang.String r0 = r6.getQualifiedName()
            r15.append(r0)
            java.lang.String r0 = " is missing in the database configuration."
            r15.append(r0)
            java.lang.String r15 = r15.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r15 = r15.toString()
            r0.<init>(r15)
            throw r0
        L_0x025e:
            r3 = r5
            java.util.Collection r3 = (java.util.Collection) r3
            int r3 = r3.size()
            int r3 = r3 + r9
            if (r3 < 0) goto L_0x0290
        L_0x0268:
            int r4 = r3 + -1
            boolean r6 = r2[r3]
            if (r6 == 0) goto L_0x0273
            if (r4 >= 0) goto L_0x0271
            goto L_0x0290
        L_0x0271:
            r3 = r4
            goto L_0x0268
        L_0x0273:
            java.lang.Object r15 = r5.get(r3)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected type converter "
            r1.<init>(r2)
            r1.append(r15)
            java.lang.String r15 = ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder."
            r1.append(r15)
            java.lang.String r15 = r1.toString()
            r0.<init>(r15)
            throw r0
        L_0x0290:
            java.lang.String r2 = "coroutineScope"
            oOOO0O0O.oOo00OoO.SJowARcXwM r3 = r15.OooOO0O
            if (r3 == 0) goto L_0x0303
            oOOO0O0O.oOo00OoO.DxDJysLV5r r4 = oOOO0O0O.oOo00OoO.C9864DxDJysLV5r.o0000OO0
            oOOO0O0O.oOo00OoO.R7N8DF4OVS r4 = r3.get(r4)
            java.lang.String r5 = "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r4, r5)
            kotlinx.coroutines.eyd3OXAZgV r4 = (kotlinx.coroutines.eyd3OXAZgV) r4
            boolean r5 = r4 instanceof kotlinx.coroutines.cWbN6pumKk
            if (r5 == 0) goto L_0x02ab
            r5 = r4
            kotlinx.coroutines.cWbN6pumKk r5 = (kotlinx.coroutines.cWbN6pumKk) r5
            goto L_0x02ac
        L_0x02ab:
            r5 = r0
        L_0x02ac:
            if (r5 == 0) goto L_0x02b4
            java.util.concurrent.Executor r5 = r5.OooO0O0()
            if (r5 != 0) goto L_0x02b9
        L_0x02b4:
            oOOO0O0O.oO0oOoO0.OooOoo r5 = new oOOO0O0O.oO0oOoO0.OooOoo
            r5.<init>(r4)
        L_0x02b9:
            r14.internalQueryExecutor = r5
            oOOO0O0O.o00OoOO0.Oooo0 r6 = new oOOO0O0O.o00OoOO0.Oooo0
            r6.<init>(r5)
            r14.internalTransactionExecutor = r6
            oOOO0O0O.oO0oOoO0.OooOOo0 r5 = oOOO0O0O.oO0oOoO0.C8362OooOOo0.o0000OO
            oOOO0O0O.oOo00OoO.R7N8DF4OVS r5 = r3.get(r5)
            oOOO0O0O.oO0oOoO0.OoooOoO r5 = (oOOO0O0O.oO0oOoO0.C8395OoooOoO) r5
            oOOO0O0O.oO0oOoO0.o0ooOoO r6 = new oOOO0O0O.oO0oOoO0.o0ooOoO
            r6.<init>(r5)
            oOOO0O0O.oOo00OoO.SJowARcXwM r3 = r3.plus(r6)
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r3 = com.moloco.sdk.internal.publisher.C6887OooO0oo.HISPj7KHQ7(r3)
            r14.coroutineScope = r3
            boolean r3 = r14.OooOOO()
            if (r3 == 0) goto L_0x02f4
            oOOO0O0O.oO0oOoO0.OooOo0 r3 = r14.coroutineScope
            if (r3 == 0) goto L_0x02f0
            oOOO0O0O.oOo00OoO.SJowARcXwM r3 = r3.getCoroutineContext()
            kotlinx.coroutines.eyd3OXAZgV r1 = r4.limitedParallelism(r1)
            oOOO0O0O.oOo00OoO.SJowARcXwM r1 = r3.plus(r1)
            goto L_0x02fc
        L_0x02f0:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r2)
            throw r0
        L_0x02f4:
            oOOO0O0O.oO0oOoO0.OooOo0 r1 = r14.coroutineScope
            if (r1 == 0) goto L_0x02ff
            oOOO0O0O.oOo00OoO.SJowARcXwM r1 = r1.getCoroutineContext()
        L_0x02fc:
            r14.transactionContext = r1
            goto L_0x0338
        L_0x02ff:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r2)
            throw r0
        L_0x0303:
            java.util.concurrent.Executor r1 = r15.SJowARcXwM
            r14.internalQueryExecutor = r1
            oOOO0O0O.o00OoOO0.Oooo0 r1 = new oOOO0O0O.o00OoOO0.Oooo0
            java.util.concurrent.Executor r3 = r15.OyIbF7L6XB
            r1.<init>(r3)
            r14.internalTransactionExecutor = r1
            java.util.concurrent.Executor r1 = r14.internalQueryExecutor
            if (r1 == 0) goto L_0x03cf
            kotlinx.coroutines.eyd3OXAZgV r1 = oOOO0O0O.o0000O0.DxDJysLV5r.OooO0o(r1)
            oOOO0O0O.oO0oOoO0.o0ooOoO r3 = oOOO0O0O.o00oo000.OooO0O0.HISPj7KHQ7()
            oOOO0O0O.oOo00OoO.SJowARcXwM r1 = r1.plus(r3)
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r1 = com.moloco.sdk.internal.publisher.C6887OooO0oo.HISPj7KHQ7(r1)
            r14.coroutineScope = r1
            oOOO0O0O.oOo00OoO.SJowARcXwM r1 = r1.getCoroutineContext()
            java.util.concurrent.Executor r3 = r14.internalTransactionExecutor
            if (r3 == 0) goto L_0x03c9
            kotlinx.coroutines.eyd3OXAZgV r3 = oOOO0O0O.o0000O0.DxDJysLV5r.OooO0o(r3)
            oOOO0O0O.oOo00OoO.SJowARcXwM r1 = r1.plus(r3)
            r14.transactionContext = r1
        L_0x0338:
            boolean r1 = r15.R7N8DF4OVS
            r14.allowMainThreadQueries = r1
            oOOO0O0O.o00OoOO0.OooOOo r1 = r14.connectionManager
            java.lang.String r3 = "connectionManager"
            if (r1 == 0) goto L_0x03c5
            oOOO0O0O.o00Ooo0o.cWbN6pumKk r1 = r1.eyd3OXAZgV()
            if (r1 != 0) goto L_0x034a
        L_0x0348:
            r1 = r0
            goto L_0x035a
        L_0x034a:
            boolean r4 = r1 instanceof oOOO0O0O.o00OoOo.C2518OooO00o
            if (r4 == 0) goto L_0x034f
            goto L_0x035a
        L_0x034f:
            boolean r4 = r1 instanceof oOOO0O0O.o00OoOO0.C2464BsUTWEAMAI
            if (r4 == 0) goto L_0x0348
            oOOO0O0O.o00OoOO0.BsUTWEAMAI r1 = (oOOO0O0O.o00OoOO0.C2464BsUTWEAMAI) r1
            oOOO0O0O.o00Ooo0o.cWbN6pumKk r1 = r1.getDelegate()
            goto L_0x034a
        L_0x035a:
            oOOO0O0O.o00OoOo.OooO00o r1 = (oOOO0O0O.o00OoOo.C2518OooO00o) r1
            if (r1 == 0) goto L_0x0361
            r1.eyd3OXAZgV(r15)
        L_0x0361:
            oOOO0O0O.o00OoOO0.OooOOo r1 = r14.connectionManager
            if (r1 == 0) goto L_0x03c1
            oOOO0O0O.o00Ooo0o.cWbN6pumKk r1 = r1.eyd3OXAZgV()
            if (r1 != 0) goto L_0x036d
        L_0x036b:
            r1 = r0
            goto L_0x037d
        L_0x036d:
            boolean r3 = r1 instanceof oOOO0O0O.o00OoOo.C2525SJowARcXwM
            if (r3 == 0) goto L_0x0372
            goto L_0x037d
        L_0x0372:
            boolean r3 = r1 instanceof oOOO0O0O.o00OoOO0.C2464BsUTWEAMAI
            if (r3 == 0) goto L_0x036b
            oOOO0O0O.o00OoOO0.BsUTWEAMAI r1 = (oOOO0O0O.o00OoOO0.C2464BsUTWEAMAI) r1
            oOOO0O0O.o00Ooo0o.cWbN6pumKk r1 = r1.getDelegate()
            goto L_0x036d
        L_0x037d:
            oOOO0O0O.o00OoOo.SJowARcXwM r1 = (oOOO0O0O.o00OoOo.C2525SJowARcXwM) r1
            if (r1 == 0) goto L_0x03a2
            androidx.room.support.HISPj7KHQ7 r3 = r1.Wja3o2vx62()
            r14.autoCloser = r3
            androidx.room.support.HISPj7KHQ7 r3 = r1.Wja3o2vx62()
            oOOO0O0O.oO0oOoO0.OooOo0 r4 = r14.coroutineScope
            if (r4 == 0) goto L_0x039e
            r3.SJowARcXwM(r4)
            androidx.room.Wja3o2vx62 r0 = r14.OooO0o0()
            androidx.room.support.HISPj7KHQ7 r1 = r1.Wja3o2vx62()
            r0.OooO(r1)
            goto L_0x03a2
        L_0x039e:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r2)
            throw r0
        L_0x03a2:
            android.content.Intent r0 = r15.OooO00o
            if (r0 == 0) goto L_0x03c0
            java.lang.String r1 = r15.Wja3o2vx62
            if (r1 == 0) goto L_0x03b4
            androidx.room.Wja3o2vx62 r2 = r14.OooO0o0()
            android.content.Context r15 = r15.HISPj7KHQ7
            r2.OooO0OO(r15, r1, r0)
            goto L_0x03c0
        L_0x03b4:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Required value was null."
            java.lang.String r0 = r0.toString()
            r15.<init>(r0)
            throw r15
        L_0x03c0:
            return
        L_0x03c1:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r3)
            throw r0
        L_0x03c5:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r3)
            throw r0
        L_0x03c9:
            java.lang.String r15 = "internalTransactionExecutor"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r15)
            throw r0
        L_0x03cf:
            java.lang.String r15 = "internalQueryExecutor"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r15)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.BsUTWEAMAI.OooOOOo(oOOO0O0O.o00OoOO0.DxDJysLV5r):void");
    }

    public final void OooOOo(C2641eyd3OXAZgV eyd3oxazgv) {
        OooO0o0().OooO0Oo(new C2509HISPj7KHQ7(eyd3oxazgv));
    }

    public final void OooOOo0() {
        DxDJysLV5r();
        C2628Wja3o2vx62 writableDatabase = OooO0o().getWritableDatabase();
        if (!writableDatabase.o000OOo()) {
            androidx.room.coroutines.HISPj7KHQ7.HISPj7KHQ7(new InvalidationTracker$syncBlocking$1(OooO0o0(), (C9872eyd3OXAZgV<? super InvalidationTracker$syncBlocking$1>) null));
        }
        if (writableDatabase.o00000()) {
            writableDatabase.OooOo();
        } else {
            writableDatabase.cWbN6pumKk();
        }
    }

    public final boolean OooOOoo() {
        C2473OooOOo oooOOo = this.connectionManager;
        if (oooOOo != null) {
            return oooOOo.DxDJysLV5r();
        }
        C8255OooO0o0.Ooooo00("connectionManager");
        throw null;
    }

    public final void OooOo0() {
        OooO0o().getWritableDatabase().OooOo0O();
    }

    public final Object OooOo00(Callable callable) {
        R7N8DF4OVS();
        try {
            Object call = callable.call();
            OooOo0();
            return call;
        } finally {
            OooO00o();
        }
    }

    public final Object OooOo0O(boolean z, Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        C2473OooOOo oooOOo = this.connectionManager;
        if (oooOOo != null) {
            return oooOOo.BsUTWEAMAI(z, function2, eyd3oxazgv);
        }
        C8255OooO0o0.Ooooo00("connectionManager");
        throw null;
    }

    public C2629cWbN6pumKk OyIbF7L6XB(C2465DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "config");
        throw new NotImplementedError((String) null, 1, (C8263OyIbF7L6XB) null);
    }

    public final void R7N8DF4OVS() {
        DxDJysLV5r();
        HISPj7KHQ7 hISPj7KHQ7 = this.autoCloser;
        if (hISPj7KHQ7 == null) {
            OooOOo0();
        } else {
            hISPj7KHQ7.BsUTWEAMAI(new C2475OooOOoo(this, 2));
        }
    }

    public abstract Wja3o2vx62 SJowARcXwM();

    public final C2624OooO00o cWbN6pumKk(String str) {
        C8255OooO0o0.OooOOO0(str, "sql");
        DxDJysLV5r();
        BsUTWEAMAI();
        return OooO0o().getWritableDatabase().OoooOoo(str);
    }

    public final void eyd3OXAZgV(KClass kClass, Object obj) {
        C8255OooO0o0.OooOOO0(kClass, "kclass");
        C8255OooO0o0.OooOOO0(obj, "converter");
        this.typeConverters.put(kClass, obj);
    }
}
