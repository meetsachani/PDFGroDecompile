package androidx.datastore.core;

import androidx.datastore.core.okio.Wja3o2vx62;
import androidx.datastore.core.okio.eyd3OXAZgV;
import java.util.List;
import kotlin.HISPj7KHQ7;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000o0OO.C1618OooOOo;
import oOOO0O0O.o000o0OO.C1619OooOOo0;
import oOOO0O0O.o000o0OO.C1623SJowARcXwM;
import oOOO0O0O.o000o0OO.C1625cWbN6pumKk;
import oOOO0O0O.o000o0OO.C1626eyd3OXAZgV;
import oOOO0O0O.o000o0OO.OooO0o;
import oOOO0O0O.o000o0OO.OooOOO;
import oOOO0O0O.o000o0OO.OooOOOO;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoo0.C8493OoooOOo;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7;
import oOOO0O0O.oO0oo0OO.C8596eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class R7N8DF4OVS implements C1625cWbN6pumKk {
    private static final String BUG_MESSAGE = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542";
    private int collectorCounter;
    private C8395OoooOoO collectorJob;
    private final C8593HISPj7KHQ7 collectorMutex = C8596eyd3OXAZgV.HISPj7KHQ7();
    private final C8218SJowARcXwM coordinator$delegate;
    private final C1626eyd3OXAZgV corruptionHandler;
    private final C8507R7N8DF4OVS data = new C8493OoooOOo(new DataStoreImpl$data$1(this, (C9872eyd3OXAZgV<? super DataStoreImpl$data$1>) null));
    /* access modifiers changed from: private */
    public final C1623SJowARcXwM inMemoryCache = new C1623SJowARcXwM();
    /* access modifiers changed from: private */
    public final DxDJysLV5r readAndInit;
    private final C8365OooOo0 scope;
    /* access modifiers changed from: private */
    public final OooOOO storage;
    /* access modifiers changed from: private */
    public final C8218SJowARcXwM storageConnectionDelegate;
    /* access modifiers changed from: private */
    public final OooO00o writeActor;

    public R7N8DF4OVS(Wja3o2vx62 wja3o2vx62, List list, C1626eyd3OXAZgV eyd3oxazgv, C8365OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "scope");
        this.storage = wja3o2vx62;
        this.corruptionHandler = eyd3oxazgv;
        this.scope = oooOo0;
        this.readAndInit = new DxDJysLV5r(this, list);
        this.storageConnectionDelegate = HISPj7KHQ7.Wja3o2vx62(new DataStoreImpl$storageConnectionDelegate$1(this));
        this.coordinator$delegate = HISPj7KHQ7.Wja3o2vx62(new DataStoreImpl$coordinator$2(this));
        this.writeActor = new OooO00o(oooOo0, new DataStoreImpl$writeActor$1(this), DataStoreImpl$writeActor$2.INSTANCE, new DataStoreImpl$writeActor$3(this, (C9872eyd3OXAZgV<? super DataStoreImpl$writeActor$3>) null));
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object OooO00o(androidx.datastore.core.R7N8DF4OVS r8, boolean r9, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            r8.getClass()
            boolean r0 = r10 instanceof androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$1
            if (r0 == 0) goto L_0x0016
            r0 = r10
            androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$1 r0 = (androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$1 r0 = new androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$1
            r0.<init>(r8, r10)
        L_0x001b:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0054
            if (r2 == r5) goto L_0x0046
            if (r2 == r4) goto L_0x003d
            if (r2 != r3) goto L_0x0035
            java.lang.Object r8 = r0.L$0
            androidx.datastore.core.R7N8DF4OVS r8 = (androidx.datastore.core.R7N8DF4OVS) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x00c4
        L_0x0035:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x003d:
            java.lang.Object r8 = r0.L$0
            androidx.datastore.core.R7N8DF4OVS r8 = (androidx.datastore.core.R7N8DF4OVS) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x00aa
        L_0x0046:
            boolean r9 = r0.Z$0
            java.lang.Object r8 = r0.L$1
            oOOO0O0O.o000o0OO.OooOOO0 r8 = (oOOO0O0O.o000o0OO.OooOOO0) r8
            java.lang.Object r2 = r0.L$0
            androidx.datastore.core.R7N8DF4OVS r2 = (androidx.datastore.core.R7N8DF4OVS) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x007a
        L_0x0054:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            oOOO0O0O.o000o0OO.SJowARcXwM r10 = r8.inMemoryCache
            oOOO0O0O.o000o0OO.OooOOO0 r10 = r10.HISPj7KHQ7()
            boolean r2 = r10 instanceof oOOO0O0O.o000o0OO.C1617OooOOOo
            r2 = r2 ^ r5
            if (r2 == 0) goto L_0x00df
            oOOO0O0O.o000o0OO.OooO0o r2 = r8.OooO0Oo()
            r0.L$0 = r8
            r0.L$1 = r10
            r0.Z$0 = r9
            r0.label = r5
            java.lang.Object r2 = r2.eyd3OXAZgV(r0)
            if (r2 != r1) goto L_0x0076
            goto L_0x00de
        L_0x0076:
            r7 = r2
            r2 = r8
            r8 = r10
            r10 = r7
        L_0x007a:
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            boolean r5 = r8 instanceof oOOO0O0O.o000o0OO.C1607DxDJysLV5r
            if (r5 == 0) goto L_0x0089
            int r6 = r8.HISPj7KHQ7()
            goto L_0x008a
        L_0x0089:
            r6 = -1
        L_0x008a:
            if (r5 == 0) goto L_0x0090
            if (r10 != r6) goto L_0x0090
            r1 = r8
            goto L_0x00de
        L_0x0090:
            r8 = 0
            if (r9 == 0) goto L_0x00ad
            oOOO0O0O.o000o0OO.OooO0o r9 = r2.OooO0Oo()
            androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$3 r10 = new androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$3
            r10.<init>(r2, r8)
            r0.L$0 = r2
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r10 = r9.HISPj7KHQ7(r10, r0)
            if (r10 != r1) goto L_0x00a9
            goto L_0x00de
        L_0x00a9:
            r8 = r2
        L_0x00aa:
            kotlin.Pair r10 = (kotlin.Pair) r10
            goto L_0x00c6
        L_0x00ad:
            oOOO0O0O.o000o0OO.OooO0o r9 = r2.OooO0Oo()
            androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4 r10 = new androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4
            r10.<init>(r2, r6, r8)
            r0.L$0 = r2
            r0.L$1 = r8
            r0.label = r3
            java.lang.Object r10 = r9.BsUTWEAMAI(r10, r0)
            if (r10 != r1) goto L_0x00c3
            goto L_0x00de
        L_0x00c3:
            r8 = r2
        L_0x00c4:
            kotlin.Pair r10 = (kotlin.Pair) r10
        L_0x00c6:
            java.lang.Object r9 = r10.component1()
            r1 = r9
            oOOO0O0O.o000o0OO.OooOOO0 r1 = (oOOO0O0O.o000o0OO.OooOOO0) r1
            java.lang.Object r9 = r10.component2()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L_0x00de
            oOOO0O0O.o000o0OO.SJowARcXwM r8 = r8.inMemoryCache
            r8.eyd3OXAZgV(r1)
        L_0x00de:
            return r1
        L_0x00df:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.R7N8DF4OVS.OooO00o(androidx.datastore.core.R7N8DF4OVS, boolean, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00a2, code lost:
        if (r11 == null) goto L_0x00a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00a4, code lost:
        r2 = r11.hashCode();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00a9, code lost:
        r2 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00aa, code lost:
        r5 = r9.OooO0Oo();
        r0.L$0 = r9;
        r0.L$1 = r11;
        r0.Z$0 = r10;
        r0.I$0 = r2;
        r0.label = 2;
        r5 = r5.eyd3OXAZgV(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00bd, code lost:
        if (r5 != r1) goto L_0x00c1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00c1, code lost:
        r8 = r5;
        r5 = r9;
        r9 = r2;
        r2 = r11;
        r11 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00e7, code lost:
        r11 = ((java.lang.Number) r11).intValue();
        r2 = r9.OooO0Oo();
        r5 = new androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2(r9, r11, (oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV<? super androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2>) null);
        r0.L$0 = r9;
        r0.Z$0 = r10;
        r0.label = 4;
        r11 = r2.BsUTWEAMAI(r5, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0101, code lost:
        if (r11 != r1) goto L_0x0105;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:?, code lost:
        return new oOOO0O0O.o000o0OO.C1607DxDJysLV5r(r2, r9, ((java.lang.Number) r11).intValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:?, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:?, code lost:
        return (oOOO0O0O.o000o0OO.C1607DxDJysLV5r) r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:?, code lost:
        return r1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object OooO0O0(androidx.datastore.core.R7N8DF4OVS r9, boolean r10, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r11) {
        /*
            r9.getClass()
            boolean r0 = r11 instanceof androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$1
            if (r0 == 0) goto L_0x0016
            r0 = r11
            androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$1 r0 = (androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$1 r0 = new androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$1
            r0.<init>(r9, r11)
        L_0x001b:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 0
            switch(r2) {
                case 0: goto L_0x008e;
                case 1: goto L_0x0084;
                case 2: goto L_0x0072;
                case 3: goto L_0x0067;
                case 4: goto L_0x0059;
                case 5: goto L_0x0042;
                case 6: goto L_0x002e;
                default: goto L_0x0026;
            }
        L_0x0026:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x002e:
            java.lang.Object r9 = r0.L$2
            kotlin.jvm.internal.Ref$IntRef r9 = (kotlin.jvm.internal.Ref$IntRef) r9
            java.lang.Object r10 = r0.L$1
            kotlin.jvm.internal.Ref$ObjectRef r10 = (kotlin.jvm.internal.Ref$ObjectRef) r10
            java.lang.Object r0 = r0.L$0
            androidx.datastore.core.CorruptionException r0 = (androidx.datastore.core.CorruptionException) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)     // Catch:{ all -> 0x003f }
            goto L_0x015e
        L_0x003f:
            r9 = move-exception
            goto L_0x0172
        L_0x0042:
            boolean r9 = r0.Z$0
            java.lang.Object r10 = r0.L$3
            kotlin.jvm.internal.Ref$ObjectRef r10 = (kotlin.jvm.internal.Ref$ObjectRef) r10
            java.lang.Object r2 = r0.L$2
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref$ObjectRef) r2
            java.lang.Object r5 = r0.L$1
            androidx.datastore.core.CorruptionException r5 = (androidx.datastore.core.CorruptionException) r5
            java.lang.Object r6 = r0.L$0
            androidx.datastore.core.R7N8DF4OVS r6 = (androidx.datastore.core.R7N8DF4OVS) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x012b
        L_0x0059:
            boolean r10 = r0.Z$0
            java.lang.Object r9 = r0.L$0
            androidx.datastore.core.R7N8DF4OVS r9 = (androidx.datastore.core.R7N8DF4OVS) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)     // Catch:{ CorruptionException -> 0x0064 }
            goto L_0x0105
        L_0x0064:
            r11 = move-exception
            goto L_0x010a
        L_0x0067:
            boolean r10 = r0.Z$0
            java.lang.Object r9 = r0.L$0
            androidx.datastore.core.R7N8DF4OVS r9 = (androidx.datastore.core.R7N8DF4OVS) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)     // Catch:{ CorruptionException -> 0x0064 }
            goto L_0x00e7
        L_0x0072:
            int r9 = r0.I$0
            boolean r10 = r0.Z$0
            java.lang.Object r2 = r0.L$1
            java.lang.Object r5 = r0.L$0
            androidx.datastore.core.R7N8DF4OVS r5 = (androidx.datastore.core.R7N8DF4OVS) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)     // Catch:{ CorruptionException -> 0x0080 }
            goto L_0x00c6
        L_0x0080:
            r11 = move-exception
            r9 = r5
            goto L_0x010a
        L_0x0084:
            boolean r10 = r0.Z$0
            java.lang.Object r9 = r0.L$0
            androidx.datastore.core.R7N8DF4OVS r9 = (androidx.datastore.core.R7N8DF4OVS) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)     // Catch:{ CorruptionException -> 0x0064 }
            goto L_0x00a2
        L_0x008e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            if (r10 == 0) goto L_0x00d4
            r0.L$0 = r9     // Catch:{ CorruptionException -> 0x0064 }
            r0.Z$0 = r10     // Catch:{ CorruptionException -> 0x0064 }
            r11 = 1
            r0.label = r11     // Catch:{ CorruptionException -> 0x0064 }
            java.lang.Object r11 = r9.OooO0oO(r0)     // Catch:{ CorruptionException -> 0x0064 }
            if (r11 != r1) goto L_0x00a2
            goto L_0x016d
        L_0x00a2:
            if (r11 == 0) goto L_0x00a9
            int r2 = r11.hashCode()     // Catch:{ CorruptionException -> 0x0064 }
            goto L_0x00aa
        L_0x00a9:
            r2 = r3
        L_0x00aa:
            oOOO0O0O.o000o0OO.OooO0o r5 = r9.OooO0Oo()     // Catch:{ CorruptionException -> 0x0064 }
            r0.L$0 = r9     // Catch:{ CorruptionException -> 0x0064 }
            r0.L$1 = r11     // Catch:{ CorruptionException -> 0x0064 }
            r0.Z$0 = r10     // Catch:{ CorruptionException -> 0x0064 }
            r0.I$0 = r2     // Catch:{ CorruptionException -> 0x0064 }
            r6 = 2
            r0.label = r6     // Catch:{ CorruptionException -> 0x0064 }
            java.lang.Object r5 = r5.eyd3OXAZgV(r0)     // Catch:{ CorruptionException -> 0x0064 }
            if (r5 != r1) goto L_0x00c1
            goto L_0x016d
        L_0x00c1:
            r8 = r5
            r5 = r9
            r9 = r2
            r2 = r11
            r11 = r8
        L_0x00c6:
            java.lang.Number r11 = (java.lang.Number) r11     // Catch:{ CorruptionException -> 0x0080 }
            int r11 = r11.intValue()     // Catch:{ CorruptionException -> 0x0080 }
            oOOO0O0O.o000o0OO.DxDJysLV5r r6 = new oOOO0O0O.o000o0OO.DxDJysLV5r     // Catch:{ CorruptionException -> 0x0080 }
            r6.<init>(r2, r9, r11)     // Catch:{ CorruptionException -> 0x0080 }
            r1 = r6
            goto L_0x016d
        L_0x00d4:
            oOOO0O0O.o000o0OO.OooO0o r11 = r9.OooO0Oo()     // Catch:{ CorruptionException -> 0x0064 }
            r0.L$0 = r9     // Catch:{ CorruptionException -> 0x0064 }
            r0.Z$0 = r10     // Catch:{ CorruptionException -> 0x0064 }
            r2 = 3
            r0.label = r2     // Catch:{ CorruptionException -> 0x0064 }
            java.lang.Object r11 = r11.eyd3OXAZgV(r0)     // Catch:{ CorruptionException -> 0x0064 }
            if (r11 != r1) goto L_0x00e7
            goto L_0x016d
        L_0x00e7:
            java.lang.Number r11 = (java.lang.Number) r11     // Catch:{ CorruptionException -> 0x0064 }
            int r11 = r11.intValue()     // Catch:{ CorruptionException -> 0x0064 }
            oOOO0O0O.o000o0OO.OooO0o r2 = r9.OooO0Oo()     // Catch:{ CorruptionException -> 0x0064 }
            androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2 r5 = new androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2     // Catch:{ CorruptionException -> 0x0064 }
            r5.<init>(r9, r11, r4)     // Catch:{ CorruptionException -> 0x0064 }
            r0.L$0 = r9     // Catch:{ CorruptionException -> 0x0064 }
            r0.Z$0 = r10     // Catch:{ CorruptionException -> 0x0064 }
            r11 = 4
            r0.label = r11     // Catch:{ CorruptionException -> 0x0064 }
            java.lang.Object r11 = r2.BsUTWEAMAI(r5, r0)     // Catch:{ CorruptionException -> 0x0064 }
            if (r11 != r1) goto L_0x0105
            goto L_0x016d
        L_0x0105:
            oOOO0O0O.o000o0OO.DxDJysLV5r r11 = (oOOO0O0O.o000o0OO.C1607DxDJysLV5r) r11     // Catch:{ CorruptionException -> 0x0064 }
            r1 = r11
            goto L_0x016d
        L_0x010a:
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            oOOO0O0O.o000o0OO.eyd3OXAZgV r5 = r9.corruptionHandler
            r0.L$0 = r9
            r0.L$1 = r11
            r0.L$2 = r2
            r0.L$3 = r2
            r0.Z$0 = r10
            r6 = 5
            r0.label = r6
            java.lang.Object r5 = r5.cWbN6pumKk(r11)
            if (r5 != r1) goto L_0x0125
            goto L_0x016d
        L_0x0125:
            r6 = r9
            r9 = r10
            r10 = r2
            r8 = r5
            r5 = r11
            r11 = r8
        L_0x012b:
            r10.element = r11
            kotlin.jvm.internal.Ref$IntRef r10 = new kotlin.jvm.internal.Ref$IntRef
            r10.<init>()
            androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$3 r11 = new androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$3     // Catch:{ all -> 0x0170 }
            r11.<init>(r2, r6, r10, r4)     // Catch:{ all -> 0x0170 }
            r0.L$0 = r5     // Catch:{ all -> 0x0170 }
            r0.L$1 = r2     // Catch:{ all -> 0x0170 }
            r0.L$2 = r10     // Catch:{ all -> 0x0170 }
            r0.L$3 = r4     // Catch:{ all -> 0x0170 }
            r7 = 6
            r0.label = r7     // Catch:{ all -> 0x0170 }
            if (r9 == 0) goto L_0x014c
            r6.getClass()     // Catch:{ all -> 0x0170 }
            java.lang.Object r9 = r11.invoke(r0)     // Catch:{ all -> 0x0170 }
            goto L_0x0159
        L_0x014c:
            oOOO0O0O.o000o0OO.OooO0o r9 = r6.OooO0Oo()     // Catch:{ all -> 0x0170 }
            androidx.datastore.core.DataStoreImpl$doWithWriteFileLock$3 r6 = new androidx.datastore.core.DataStoreImpl$doWithWriteFileLock$3     // Catch:{ all -> 0x0170 }
            r6.<init>(r11, r4)     // Catch:{ all -> 0x0170 }
            java.lang.Object r9 = r9.HISPj7KHQ7(r6, r0)     // Catch:{ all -> 0x0170 }
        L_0x0159:
            if (r9 != r1) goto L_0x015c
            goto L_0x016d
        L_0x015c:
            r9 = r10
            r10 = r2
        L_0x015e:
            oOOO0O0O.o000o0OO.DxDJysLV5r r1 = new oOOO0O0O.o000o0OO.DxDJysLV5r
            T r10 = r10.element
            if (r10 == 0) goto L_0x0168
            int r3 = r10.hashCode()
        L_0x0168:
            int r9 = r9.element
            r1.<init>(r10, r3, r9)
        L_0x016d:
            return r1
        L_0x016e:
            r0 = r5
            goto L_0x0172
        L_0x0170:
            r9 = move-exception
            goto L_0x016e
        L_0x0172:
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0O0(r0, r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.R7N8DF4OVS.OooO0O0(androidx.datastore.core.R7N8DF4OVS, boolean, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static final Object OooO0OO(R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV eyd3oxazgv) {
        return kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r7n8df4ovs.scope.getCoroutineContext(), new DataStoreImpl$readState$2(r7n8df4ovs, false, (C9872eyd3OXAZgV<? super DataStoreImpl$readState$2>) null), eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0056 A[Catch:{ all -> 0x0065 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object OyIbF7L6XB(androidx.datastore.core.R7N8DF4OVS r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof androidx.datastore.core.DataStoreImpl$incrementCollector$1
            if (r0 == 0) goto L_0x0016
            r0 = r6
            androidx.datastore.core.DataStoreImpl$incrementCollector$1 r0 = (androidx.datastore.core.DataStoreImpl$incrementCollector$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            androidx.datastore.core.DataStoreImpl$incrementCollector$1 r0 = new androidx.datastore.core.DataStoreImpl$incrementCollector$1
            r0.<init>(r5, r6)
        L_0x001b:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x003d
            if (r2 != r4) goto L_0x0035
            java.lang.Object r5 = r0.L$1
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r5 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r5
            java.lang.Object r0 = r0.L$0
            androidx.datastore.core.R7N8DF4OVS r0 = (androidx.datastore.core.R7N8DF4OVS) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            r6 = r5
            r5 = r0
            goto L_0x004f
        L_0x0035:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x003d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r6 = r5.collectorMutex
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r0 = r6.Wja3o2vx62(r3, r0)
            if (r0 != r1) goto L_0x004f
            goto L_0x006e
        L_0x004f:
            int r0 = r5.collectorCounter     // Catch:{ all -> 0x0065 }
            int r0 = r0 + r4
            r5.collectorCounter = r0     // Catch:{ all -> 0x0065 }
            if (r0 != r4) goto L_0x0067
            oOOO0O0O.oO0oOoO0.OooOo0 r0 = r5.scope     // Catch:{ all -> 0x0065 }
            androidx.datastore.core.DataStoreImpl$incrementCollector$2$1 r1 = new androidx.datastore.core.DataStoreImpl$incrementCollector$2$1     // Catch:{ all -> 0x0065 }
            r1.<init>(r5, r3)     // Catch:{ all -> 0x0065 }
            r2 = 3
            oOOO0O0O.oO0oOoO0.o0ooOOo r0 = kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r0, r3, r3, r1, r2)     // Catch:{ all -> 0x0065 }
            r5.collectorJob = r0     // Catch:{ all -> 0x0065 }
            goto L_0x0067
        L_0x0065:
            r5 = move-exception
            goto L_0x006f
        L_0x0067:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0065 }
            r6.OyIbF7L6XB(r3)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x006e:
            return r1
        L_0x006f:
            r6.OyIbF7L6XB(r3)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.R7N8DF4OVS.OyIbF7L6XB(androidx.datastore.core.R7N8DF4OVS, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x010a  */
    /* JADX WARNING: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object SJowARcXwM(androidx.datastore.core.R7N8DF4OVS r9, oOOO0O0O.o000o0OO.C1614OooO0oO r10, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r11) {
        /*
            r9.getClass()
            boolean r0 = r11 instanceof androidx.datastore.core.DataStoreImpl$handleUpdate$1
            if (r0 == 0) goto L_0x0016
            r0 = r11
            androidx.datastore.core.DataStoreImpl$handleUpdate$1 r0 = (androidx.datastore.core.DataStoreImpl$handleUpdate$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            androidx.datastore.core.DataStoreImpl$handleUpdate$1 r0 = new androidx.datastore.core.DataStoreImpl$handleUpdate$1
            r0.<init>(r9, r11)
        L_0x001b:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L_0x005a
            if (r2 == r6) goto L_0x0055
            if (r2 == r5) goto L_0x0041
            if (r2 != r4) goto L_0x0039
            java.lang.Object r9 = r0.L$0
            oOOO0O0O.oO0oOoO0.OooO r9 = (oOOO0O0O.oO0oOoO0.C8345OooO) r9
        L_0x0031:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)     // Catch:{ all -> 0x0036 }
            goto L_0x00d2
        L_0x0036:
            r10 = move-exception
            goto L_0x00f6
        L_0x0039:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0041:
            java.lang.Object r9 = r0.L$2
            oOOO0O0O.oO0oOoO0.OooO r9 = (oOOO0O0O.oO0oOoO0.C8345OooO) r9
            java.lang.Object r10 = r0.L$1
            androidx.datastore.core.R7N8DF4OVS r10 = (androidx.datastore.core.R7N8DF4OVS) r10
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.o000o0OO.OooO0oO r2 = (oOOO0O0O.o000o0OO.C1614OooO0oO) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)     // Catch:{ all -> 0x0036 }
            r11 = r9
            r9 = r10
            r10 = r2
            goto L_0x00b2
        L_0x0055:
            java.lang.Object r9 = r0.L$0
            oOOO0O0O.oO0oOoO0.OooO r9 = (oOOO0O0O.oO0oOoO0.C8345OooO) r9
            goto L_0x0031
        L_0x005a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            oOOO0O0O.oO0oOoO0.OooO r11 = r10.HISPj7KHQ7()
            oOOO0O0O.o000o0OO.SJowARcXwM r2 = r9.inMemoryCache     // Catch:{ all -> 0x0092 }
            oOOO0O0O.o000o0OO.OooOOO0 r2 = r2.HISPj7KHQ7()     // Catch:{ all -> 0x0092 }
            boolean r7 = r2 instanceof oOOO0O0O.o000o0OO.C1607DxDJysLV5r     // Catch:{ all -> 0x0092 }
            if (r7 == 0) goto L_0x0094
            kotlin.jvm.functions.Function2 r2 = r10.DxDJysLV5r()     // Catch:{ all -> 0x0092 }
            oOOO0O0O.oOo00OoO.SJowARcXwM r10 = r10.Wja3o2vx62()     // Catch:{ all -> 0x0092 }
            r0.L$0 = r11     // Catch:{ all -> 0x0092 }
            r0.label = r6     // Catch:{ all -> 0x0092 }
            oOOO0O0O.o000o0OO.OooO0o r4 = r9.OooO0Oo()     // Catch:{ all -> 0x008e }
            androidx.datastore.core.DataStoreImpl$transformAndWrite$2 r5 = new androidx.datastore.core.DataStoreImpl$transformAndWrite$2     // Catch:{ all -> 0x008e }
            r5.<init>(r9, r10, r2, r3)     // Catch:{ all -> 0x008e }
            java.lang.Object r9 = r4.HISPj7KHQ7(r5, r0)     // Catch:{ all -> 0x008e }
            if (r9 != r1) goto L_0x0088
            goto L_0x010f
        L_0x0088:
            r8 = r11
            r11 = r9
            r9 = r8
            goto L_0x00d2
        L_0x008c:
            r10 = r9
            goto L_0x0090
        L_0x008e:
            r9 = move-exception
            goto L_0x008c
        L_0x0090:
            r9 = r11
            goto L_0x00f6
        L_0x0092:
            r10 = move-exception
            goto L_0x0090
        L_0x0094:
            boolean r7 = r2 instanceof oOOO0O0O.o000o0OO.OooOO0     // Catch:{ all -> 0x0092 }
            if (r7 == 0) goto L_0x0099
            goto L_0x009b
        L_0x0099:
            boolean r6 = r2 instanceof oOOO0O0O.o000o0OO.C1617OooOOOo     // Catch:{ all -> 0x0092 }
        L_0x009b:
            if (r6 == 0) goto L_0x00e5
            oOOO0O0O.o000o0OO.OooOOO0 r6 = r10.eyd3OXAZgV()     // Catch:{ all -> 0x0092 }
            if (r2 != r6) goto L_0x00d9
            r0.L$0 = r10     // Catch:{ all -> 0x0092 }
            r0.L$1 = r9     // Catch:{ all -> 0x0092 }
            r0.L$2 = r11     // Catch:{ all -> 0x0092 }
            r0.label = r5     // Catch:{ all -> 0x0092 }
            java.lang.Object r2 = r9.OooO0o(r0)     // Catch:{ all -> 0x0092 }
            if (r2 != r1) goto L_0x00b2
            goto L_0x010f
        L_0x00b2:
            kotlin.jvm.functions.Function2 r2 = r10.DxDJysLV5r()     // Catch:{ all -> 0x0092 }
            oOOO0O0O.oOo00OoO.SJowARcXwM r10 = r10.Wja3o2vx62()     // Catch:{ all -> 0x0092 }
            r0.L$0 = r11     // Catch:{ all -> 0x0092 }
            r0.L$1 = r3     // Catch:{ all -> 0x0092 }
            r0.L$2 = r3     // Catch:{ all -> 0x0092 }
            r0.label = r4     // Catch:{ all -> 0x0092 }
            oOOO0O0O.o000o0OO.OooO0o r4 = r9.OooO0Oo()     // Catch:{ all -> 0x00d7 }
            androidx.datastore.core.DataStoreImpl$transformAndWrite$2 r5 = new androidx.datastore.core.DataStoreImpl$transformAndWrite$2     // Catch:{ all -> 0x00d7 }
            r5.<init>(r9, r10, r2, r3)     // Catch:{ all -> 0x00d7 }
            java.lang.Object r9 = r4.HISPj7KHQ7(r5, r0)     // Catch:{ all -> 0x00d7 }
            if (r9 != r1) goto L_0x0088
            goto L_0x010f
        L_0x00d2:
            java.lang.Object r10 = kotlin.Result.m4391constructorimpl(r11)     // Catch:{ all -> 0x0036 }
            goto L_0x00fe
        L_0x00d7:
            r9 = move-exception
            goto L_0x008c
        L_0x00d9:
            java.lang.String r9 = "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$2>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r2, r9)     // Catch:{ all -> 0x0092 }
            oOOO0O0O.o000o0OO.OooOO0 r2 = (oOOO0O0O.o000o0OO.OooOO0) r2     // Catch:{ all -> 0x0092 }
            java.lang.Throwable r9 = r2.Wja3o2vx62()     // Catch:{ all -> 0x0092 }
            throw r9     // Catch:{ all -> 0x0092 }
        L_0x00e5:
            boolean r9 = r2 instanceof oOOO0O0O.o000o0OO.C1612OooO0Oo     // Catch:{ all -> 0x0092 }
            if (r9 == 0) goto L_0x00f0
            oOOO0O0O.o000o0OO.OooO0Oo r2 = (oOOO0O0O.o000o0OO.C1612OooO0Oo) r2     // Catch:{ all -> 0x0092 }
            java.lang.Throwable r9 = r2.Wja3o2vx62()     // Catch:{ all -> 0x0092 }
            throw r9     // Catch:{ all -> 0x0092 }
        L_0x00f0:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException     // Catch:{ all -> 0x0092 }
            r9.<init>()     // Catch:{ all -> 0x0092 }
            throw r9     // Catch:{ all -> 0x0092 }
        L_0x00f6:
            kotlin.Result$Failure r10 = kotlin.Wja3o2vx62.HISPj7KHQ7(r10)
            java.lang.Object r10 = kotlin.Result.m4391constructorimpl(r10)
        L_0x00fe:
            java.lang.Throwable r11 = kotlin.Result.m4394exceptionOrNullimpl(r10)
            oOOO0O0O.oO0oOoO0.OooOO0 r9 = (oOOO0O0O.oO0oOoO0.C8354OooOO0) r9
            if (r11 != 0) goto L_0x010a
            r9.OoooOOO(r10)
            goto L_0x010d
        L_0x010a:
            r9.Ooooooo(r11)
        L_0x010d:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x010f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.R7N8DF4OVS.SJowARcXwM(androidx.datastore.core.R7N8DF4OVS, oOOO0O0O.o000o0OO.OooO0oO, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0057 A[Catch:{ all -> 0x0061 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object Wja3o2vx62(androidx.datastore.core.R7N8DF4OVS r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof androidx.datastore.core.DataStoreImpl$decrementCollector$1
            if (r0 == 0) goto L_0x0016
            r0 = r6
            androidx.datastore.core.DataStoreImpl$decrementCollector$1 r0 = (androidx.datastore.core.DataStoreImpl$decrementCollector$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            androidx.datastore.core.DataStoreImpl$decrementCollector$1 r0 = new androidx.datastore.core.DataStoreImpl$decrementCollector$1
            r0.<init>(r5, r6)
        L_0x001b:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x003d
            if (r2 != r4) goto L_0x0035
            java.lang.Object r5 = r0.L$1
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r5 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r5
            java.lang.Object r0 = r0.L$0
            androidx.datastore.core.R7N8DF4OVS r0 = (androidx.datastore.core.R7N8DF4OVS) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            r6 = r5
            r5 = r0
            goto L_0x004f
        L_0x0035:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x003d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r6 = r5.collectorMutex
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r0 = r6.Wja3o2vx62(r3, r0)
            if (r0 != r1) goto L_0x004f
            goto L_0x006a
        L_0x004f:
            int r0 = r5.collectorCounter     // Catch:{ all -> 0x0061 }
            int r0 = r0 + -1
            r5.collectorCounter = r0     // Catch:{ all -> 0x0061 }
            if (r0 != 0) goto L_0x0063
            oOOO0O0O.oO0oOoO0.OoooOoO r0 = r5.collectorJob     // Catch:{ all -> 0x0061 }
            if (r0 == 0) goto L_0x005e
            r0.Wja3o2vx62(r3)     // Catch:{ all -> 0x0061 }
        L_0x005e:
            r5.collectorJob = r3     // Catch:{ all -> 0x0061 }
            goto L_0x0063
        L_0x0061:
            r5 = move-exception
            goto L_0x006b
        L_0x0063:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0061 }
            r6.OyIbF7L6XB(r3)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x006a:
            return r1
        L_0x006b:
            r6.OyIbF7L6XB(r3)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.R7N8DF4OVS.Wja3o2vx62(androidx.datastore.core.R7N8DF4OVS, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final Object HISPj7KHQ7(Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        C1618OooOOo oooOOo = (C1618OooOOo) eyd3oxazgv.getContext().get(C1619OooOOo0.o0000OO0);
        if (oooOOo != null) {
            oooOOo.HISPj7KHQ7(this);
        }
        return kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(new C1618OooOOo(oooOOo, this), new DataStoreImpl$updateData$2(this, function2, (C9872eyd3OXAZgV<? super DataStoreImpl$updateData$2>) null), eyd3oxazgv);
    }

    public final OooO0o OooO0Oo() {
        return (OooO0o) this.coordinator$delegate.getValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0069 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooO0o(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1 r0 = (androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1 r0 = new androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1
            r0.<init>(r5, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0042
            if (r2 == r4) goto L_0x003a
            if (r2 != r3) goto L_0x0032
            int r1 = r0.I$0
            java.lang.Object r0 = r0.L$0
            androidx.datastore.core.R7N8DF4OVS r0 = (androidx.datastore.core.R7N8DF4OVS) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)     // Catch:{ all -> 0x0030 }
            goto L_0x006a
        L_0x0030:
            r6 = move-exception
            goto L_0x0071
        L_0x0032:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x003a:
            java.lang.Object r2 = r0.L$0
            androidx.datastore.core.R7N8DF4OVS r2 = (androidx.datastore.core.R7N8DF4OVS) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0055
        L_0x0042:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            oOOO0O0O.o000o0OO.OooO0o r6 = r5.OooO0Oo()
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r6.eyd3OXAZgV(r0)
            if (r6 != r1) goto L_0x0054
            return r1
        L_0x0054:
            r2 = r5
        L_0x0055:
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            androidx.datastore.core.DxDJysLV5r r4 = r2.readAndInit     // Catch:{ all -> 0x006d }
            r0.L$0 = r2     // Catch:{ all -> 0x006d }
            r0.I$0 = r6     // Catch:{ all -> 0x006d }
            r0.label = r3     // Catch:{ all -> 0x006d }
            java.lang.Object r6 = r4.eyd3OXAZgV(r0)     // Catch:{ all -> 0x006d }
            if (r6 != r1) goto L_0x006a
            return r1
        L_0x006a:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x006d:
            r0 = move-exception
            r1 = r6
            r6 = r0
            r0 = r2
        L_0x0071:
            oOOO0O0O.o000o0OO.SJowARcXwM r0 = r0.inMemoryCache
            oOOO0O0O.o000o0OO.OooOO0 r2 = new oOOO0O0O.o000o0OO.OooOO0
            r2.<init>(r6, r1)
            r0.eyd3OXAZgV(r2)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.R7N8DF4OVS.OooO0o(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final OooOOOO OooO0o0() {
        return (OooOOOO) this.storageConnectionDelegate.getValue();
    }

    public final Object OooO0oO(C9872eyd3OXAZgV eyd3oxazgv) {
        return ((eyd3OXAZgV) OooO0o0()).Wja3o2vx62(new StorageConnectionKt$readData$2((C9872eyd3OXAZgV<? super StorageConnectionKt$readData$2>) null), eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooO0oo(java.lang.Object r12, boolean r13, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof androidx.datastore.core.DataStoreImpl$writeData$1
            if (r0 == 0) goto L_0x0013
            r0 = r14
            androidx.datastore.core.DataStoreImpl$writeData$1 r0 = (androidx.datastore.core.DataStoreImpl$writeData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.datastore.core.DataStoreImpl$writeData$1 r0 = new androidx.datastore.core.DataStoreImpl$writeData$1
            r0.<init>(r11, r14)
        L_0x0018:
            java.lang.Object r14 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            java.lang.Object r12 = r0.L$0
            kotlin.jvm.internal.Ref$IntRef r12 = (kotlin.jvm.internal.Ref$IntRef) r12
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x0058
        L_0x002b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x0033:
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            kotlin.jvm.internal.Ref$IntRef r14 = new kotlin.jvm.internal.Ref$IntRef
            r14.<init>()
            oOOO0O0O.o000o0OO.OooOOOO r2 = r11.OooO0o0()
            androidx.datastore.core.DataStoreImpl$writeData$2 r10 = new androidx.datastore.core.DataStoreImpl$writeData$2
            r9 = 0
            r4 = r10
            r5 = r14
            r6 = r11
            r7 = r12
            r8 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            r0.L$0 = r14
            r0.label = r3
            androidx.datastore.core.okio.eyd3OXAZgV r2 = (androidx.datastore.core.okio.eyd3OXAZgV) r2
            java.lang.Object r12 = r2.eyd3OXAZgV(r10, r0)
            if (r12 != r1) goto L_0x0057
            return r1
        L_0x0057:
            r12 = r14
        L_0x0058:
            int r12 = r12.element
            java.lang.Integer r13 = new java.lang.Integer
            r13.<init>(r12)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.R7N8DF4OVS.OooO0oo(java.lang.Object, boolean, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final C8507R7N8DF4OVS getData() {
        return this.data;
    }
}
