package oOOO0O0O.o00OoOO0;

import android.content.Context;
import android.content.Intent;
import androidx.room.BsUTWEAMAI;
import androidx.room.RoomDatabase$JournalMode;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KClass;
import oOOO0O0O.o00OoOo0.C2529HISPj7KHQ7;
import oOOO0O0O.o00OoOo0.C2530Wja3o2vx62;
import oOOO0O0O.o00Ooo0O.C2620Wja3o2vx62;
import oOOO0O0O.o00Ooo0o.C2626R7N8DF4OVS;
import oOOO0O0O.o00o0Oo.C2811OooO0oo;
import oOOO0O0O.o00o0Oo.C2816Wja3o2vx62;
import oOOO0O0O.o00o0oOO.C2925OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

public final class OooOo00 {
    private boolean allowDestructiveMigrationForAllTables;
    private boolean allowDestructiveMigrationOnDowngrade;
    private boolean allowMainThreadQueries;
    private TimeUnit autoCloseTimeUnit;
    private long autoCloseTimeout = -1;
    private final List<C2529HISPj7KHQ7> autoMigrationSpecs = new ArrayList();
    private final List<C2476OooOo0> callbacks = new ArrayList();
    private final Context context;
    private String copyFromAssetPath;
    private File copyFromFile;
    private Callable<InputStream> copyFromInputStream;
    private C2620Wja3o2vx62 driver;
    private final Function0<BsUTWEAMAI> factory;
    private boolean inMemoryTrackingTableMode = true;
    private RoomDatabase$JournalMode journalMode = RoomDatabase$JournalMode.AUTOMATIC;
    private final KClass<BsUTWEAMAI> klass;
    private final C2478OooOo0o migrationContainer = new C2478OooOo0o();
    private final Set<Integer> migrationStartAndEndVersions = new LinkedHashSet();
    private Set<Integer> migrationsNotRequiredFrom = new LinkedHashSet();
    private Intent multiInstanceInvalidationIntent;
    private final String name;
    private OooOo prepackagedDatabaseCallback;
    private C2480OooOoO0 queryCallback;
    private C9869SJowARcXwM queryCallbackCoroutineContext;
    private Executor queryCallbackExecutor;
    private C9869SJowARcXwM queryCoroutineContext;
    private Executor queryExecutor;
    private boolean requireMigration = true;
    private C2626R7N8DF4OVS supportOpenHelperFactory;
    private Executor transactionExecutor;
    private final List<Object> typeConverters = new ArrayList();

    public OooOo00(Context context2, Class cls, String str) {
        C8255OooO0o0.OooOOO0(context2, "context");
        this.klass = C8256OooO0oO.Wja3o2vx62(cls);
        this.context = context2;
        this.name = str;
        this.factory = null;
    }

    public final void BsUTWEAMAI() {
        this.requireMigration = false;
        this.allowDestructiveMigrationOnDowngrade = true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v22, resolved type: androidx.room.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v18, resolved type: oOOO0O0O.o00OoOo.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v21, resolved type: oOOO0O0O.o00OoOo.OyIbF7L6XB} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.room.BsUTWEAMAI DxDJysLV5r() {
        /*
            r32 = this;
            r1 = r32
            java.util.concurrent.Executor r0 = r1.queryExecutor
            if (r0 != 0) goto L_0x0013
            java.util.concurrent.Executor r2 = r1.transactionExecutor
            if (r2 != 0) goto L_0x0013
            java.util.concurrent.Executor r0 = oOOO0O0O.OoooO0O.C0759Wja3o2vx62.DxDJysLV5r()
            r1.transactionExecutor = r0
            r1.queryExecutor = r0
            goto L_0x0022
        L_0x0013:
            if (r0 == 0) goto L_0x001c
            java.util.concurrent.Executor r2 = r1.transactionExecutor
            if (r2 != 0) goto L_0x001c
            r1.transactionExecutor = r0
            goto L_0x0022
        L_0x001c:
            if (r0 != 0) goto L_0x0022
            java.util.concurrent.Executor r0 = r1.transactionExecutor
            r1.queryExecutor = r0
        L_0x0022:
            java.util.Set<java.lang.Integer> r0 = r1.migrationStartAndEndVersions
            java.util.Set<java.lang.Integer> r2 = r1.migrationsNotRequiredFrom
            java.lang.String r3 = "migrationStartAndEndVersions"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r3)
            java.lang.String r3 = "migrationsNotRequiredFrom"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r3)
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            r4 = 1
            r3 = r3 ^ r4
            if (r3 == 0) goto L_0x006b
            java.util.Iterator r0 = r0.iterator()
        L_0x003f:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x006b
            java.lang.Object r3 = r0.next()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            boolean r5 = r2.contains(r5)
            r5 = r5 ^ r4
            if (r5 == 0) goto L_0x005b
            goto L_0x003f
        L_0x005b:
            java.lang.String r0 = "Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: "
            java.lang.String r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.cWbN6pumKk(r3, r0)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            throw r2
        L_0x006b:
            oOOO0O0O.o00Ooo0O.Wja3o2vx62 r0 = r1.driver
            r2 = 0
            if (r0 != 0) goto L_0x007c
            oOOO0O0O.o00Ooo0o.R7N8DF4OVS r3 = r1.supportOpenHelperFactory
            if (r3 != 0) goto L_0x007c
            oOOO0O0O.o00OO0o.OooO0o0 r0 = new oOOO0O0O.o00OO0o.OooO0o0
            r3 = 10
            r0.<init>((int) r3)
            goto L_0x0086
        L_0x007c:
            if (r0 != 0) goto L_0x0081
            oOOO0O0O.o00Ooo0o.R7N8DF4OVS r0 = r1.supportOpenHelperFactory
            goto L_0x0086
        L_0x0081:
            oOOO0O0O.o00Ooo0o.R7N8DF4OVS r0 = r1.supportOpenHelperFactory
            if (r0 != 0) goto L_0x027d
            r0 = r2
        L_0x0086:
            long r5 = r1.autoCloseTimeout
            r7 = 0
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            r7 = 0
            if (r3 <= 0) goto L_0x0091
            r3 = r4
            goto L_0x0092
        L_0x0091:
            r3 = r7
        L_0x0092:
            java.lang.String r8 = r1.copyFromAssetPath
            if (r8 != 0) goto L_0x00a1
            java.io.File r8 = r1.copyFromFile
            if (r8 != 0) goto L_0x00a1
            java.util.concurrent.Callable<java.io.InputStream> r8 = r1.copyFromInputStream
            if (r8 == 0) goto L_0x009f
            goto L_0x00a1
        L_0x009f:
            r8 = r7
            goto L_0x00a2
        L_0x00a1:
            r8 = r4
        L_0x00a2:
            java.lang.String r9 = "Required value was null."
            if (r0 == 0) goto L_0x0111
            if (r3 == 0) goto L_0x00d2
            java.lang.String r10 = r1.name
            if (r10 == 0) goto L_0x00c6
            androidx.room.support.HISPj7KHQ7 r10 = new androidx.room.support.HISPj7KHQ7
            java.util.concurrent.TimeUnit r11 = r1.autoCloseTimeUnit
            if (r11 == 0) goto L_0x00bc
            r10.<init>(r5, r11)
            oOOO0O0O.o00OoOo.OyIbF7L6XB r5 = new oOOO0O0O.o00OoOo.OyIbF7L6XB
            r5.<init>(r0, r10)
            r0 = r5
            goto L_0x00d2
        L_0x00bc:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r9.toString()
            r0.<init>(r2)
            throw r0
        L_0x00c6:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Cannot create auto-closing database for an in-memory database."
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x00d2:
            if (r8 == 0) goto L_0x010f
            java.lang.String r5 = r1.name
            if (r5 == 0) goto L_0x0103
            java.lang.String r5 = r1.copyFromAssetPath
            if (r5 != 0) goto L_0x00de
            r6 = r7
            goto L_0x00df
        L_0x00de:
            r6 = r4
        L_0x00df:
            java.io.File r10 = r1.copyFromFile
            if (r10 != 0) goto L_0x00e5
            r11 = r7
            goto L_0x00e6
        L_0x00e5:
            r11 = r4
        L_0x00e6:
            java.util.concurrent.Callable<java.io.InputStream> r12 = r1.copyFromInputStream
            if (r12 != 0) goto L_0x00eb
            goto L_0x00ec
        L_0x00eb:
            r7 = r4
        L_0x00ec:
            int r6 = r6 + r11
            int r6 = r6 + r7
            if (r6 != r4) goto L_0x00f7
            oOOO0O0O.o00OoOo.OooO0O0 r6 = new oOOO0O0O.o00OoOo.OooO0O0
            r6.<init>(r5, r10, r12, r0)
            r0 = r6
            goto L_0x010f
        L_0x00f7:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations."
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x0103:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Cannot create from asset or file for an in-memory database."
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x010f:
            r13 = r0
            goto L_0x0112
        L_0x0111:
            r13 = r2
        L_0x0112:
            if (r13 != 0) goto L_0x0135
            r0 = r3 ^ 1
            if (r0 == 0) goto L_0x0129
            r0 = r8 ^ 1
            if (r0 == 0) goto L_0x011d
            goto L_0x0135
        L_0x011d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Pre-Package Database is not supported when an SQLiteDriver is configured."
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x0129:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Auto Closing Database is not supported when an SQLiteDriver is configured."
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x0135:
            oOOO0O0O.o00OoOO0.DxDJysLV5r r0 = new oOOO0O0O.o00OoOO0.DxDJysLV5r
            android.content.Context r11 = r1.context
            java.lang.String r12 = r1.name
            oOOO0O0O.o00OoOO0.OooOo0o r14 = r1.migrationContainer
            java.util.List<oOOO0O0O.o00OoOO0.OooOo0> r15 = r1.callbacks
            boolean r3 = r1.allowMainThreadQueries
            androidx.room.RoomDatabase$JournalMode r5 = r1.journalMode
            androidx.room.RoomDatabase$JournalMode r17 = r5.resolve$room_runtime_release(r11)
            java.util.concurrent.Executor r5 = r1.queryExecutor
            if (r5 == 0) goto L_0x0273
            java.util.concurrent.Executor r6 = r1.transactionExecutor
            if (r6 == 0) goto L_0x0269
            android.content.Intent r7 = r1.multiInstanceInvalidationIntent
            r20 = r7
            boolean r7 = r1.requireMigration
            r21 = r7
            boolean r7 = r1.allowDestructiveMigrationOnDowngrade
            r22 = r7
            java.util.Set<java.lang.Integer> r7 = r1.migrationsNotRequiredFrom
            r23 = r7
            java.lang.String r7 = r1.copyFromAssetPath
            r24 = r7
            java.io.File r7 = r1.copyFromFile
            r25 = r7
            java.util.concurrent.Callable<java.io.InputStream> r7 = r1.copyFromInputStream
            r26 = r7
            java.util.List<java.lang.Object> r7 = r1.typeConverters
            r27 = r7
            java.util.List<oOOO0O0O.o00OoOo0.HISPj7KHQ7> r7 = r1.autoMigrationSpecs
            r28 = r7
            boolean r7 = r1.allowDestructiveMigrationForAllTables
            r29 = r7
            oOOO0O0O.o00Ooo0O.Wja3o2vx62 r7 = r1.driver
            r30 = r7
            oOOO0O0O.oOo00OoO.SJowARcXwM r7 = r1.queryCoroutineContext
            r31 = r7
            r10 = r0
            r16 = r3
            r18 = r5
            r19 = r6
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            boolean r3 = r1.inMemoryTrackingTableMode
            r0.DxDJysLV5r(r3)
            kotlin.jvm.functions.Function0<androidx.room.BsUTWEAMAI> r3 = r1.factory
            if (r3 == 0) goto L_0x019a
            java.lang.Object r3 = r3.invoke()
            androidx.room.BsUTWEAMAI r3 = (androidx.room.BsUTWEAMAI) r3
            if (r3 != 0) goto L_0x020a
        L_0x019a:
            kotlin.reflect.KClass<androidx.room.BsUTWEAMAI> r3 = r1.klass
            java.lang.Class r3 = oOOO0O0O.o00oo000.OooO0O0.OooOO0o(r3)
            java.lang.Package r5 = r3.getPackage()
            if (r5 == 0) goto L_0x01ac
            java.lang.String r5 = r5.getName()
            if (r5 != 0) goto L_0x01ae
        L_0x01ac:
            java.lang.String r5 = ""
        L_0x01ae:
            java.lang.String r6 = r3.getCanonicalName()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r6)
            int r7 = r5.length()
            if (r7 != 0) goto L_0x01bc
            goto L_0x01ca
        L_0x01bc:
            int r7 = r5.length()
            int r7 = r7 + r4
            java.lang.String r6 = r6.substring(r7)
            java.lang.String r7 = "substring(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r7)
        L_0x01ca:
            r7 = 95
            r8 = 46
            java.lang.String r6 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00oO0O(r6, r8, r7)
            java.lang.String r7 = "_Impl"
            java.lang.String r6 = r6.concat(r7)
            int r7 = r5.length()     // Catch:{ ClassNotFoundException -> 0x0212, IllegalAccessException -> 0x0210, InstantiationException -> 0x020e }
            if (r7 != 0) goto L_0x01e0
            r5 = r6
            goto L_0x01f2
        L_0x01e0:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ ClassNotFoundException -> 0x0212, IllegalAccessException -> 0x0210, InstantiationException -> 0x020e }
            r7.<init>()     // Catch:{ ClassNotFoundException -> 0x0212, IllegalAccessException -> 0x0210, InstantiationException -> 0x020e }
            r7.append(r5)     // Catch:{ ClassNotFoundException -> 0x0212, IllegalAccessException -> 0x0210, InstantiationException -> 0x020e }
            r7.append(r8)     // Catch:{ ClassNotFoundException -> 0x0212, IllegalAccessException -> 0x0210, InstantiationException -> 0x020e }
            r7.append(r6)     // Catch:{ ClassNotFoundException -> 0x0212, IllegalAccessException -> 0x0210, InstantiationException -> 0x020e }
            java.lang.String r5 = r7.toString()     // Catch:{ ClassNotFoundException -> 0x0212, IllegalAccessException -> 0x0210, InstantiationException -> 0x020e }
        L_0x01f2:
            java.lang.ClassLoader r7 = r3.getClassLoader()     // Catch:{ ClassNotFoundException -> 0x0212, IllegalAccessException -> 0x0210, InstantiationException -> 0x020e }
            java.lang.Class r4 = java.lang.Class.forName(r5, r4, r7)     // Catch:{ ClassNotFoundException -> 0x0212, IllegalAccessException -> 0x0210, InstantiationException -> 0x020e }
            java.lang.String r5 = "null cannot be cast to non-null type java.lang.Class<T of androidx.room.util.KClassUtil.findAndInstantiateDatabaseImpl>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r4, r5)     // Catch:{ ClassNotFoundException -> 0x0212, IllegalAccessException -> 0x0210, InstantiationException -> 0x020e }
            java.lang.reflect.Constructor r4 = r4.getDeclaredConstructor(r2)     // Catch:{ ClassNotFoundException -> 0x0212, IllegalAccessException -> 0x0210, InstantiationException -> 0x020e }
            java.lang.Object r2 = r4.newInstance(r2)     // Catch:{ ClassNotFoundException -> 0x0212, IllegalAccessException -> 0x0210, InstantiationException -> 0x020e }
            r3 = r2
            androidx.room.BsUTWEAMAI r3 = (androidx.room.BsUTWEAMAI) r3
        L_0x020a:
            r3.OooOOOo(r0)
            return r3
        L_0x020e:
            r0 = move-exception
            goto L_0x0214
        L_0x0210:
            r0 = move-exception
            goto L_0x022c
        L_0x0212:
            r0 = move-exception
            goto L_0x0244
        L_0x0214:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Failed to create an instance of "
            r4.<init>(r5)
            java.lang.String r3 = r3.getCanonicalName()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.<init>(r3, r0)
            throw r2
        L_0x022c:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Cannot access the constructor "
            r4.<init>(r5)
            java.lang.String r3 = r3.getCanonicalName()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.<init>(r3, r0)
            throw r2
        L_0x0244:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Cannot find implementation for "
            r4.<init>(r5)
            java.lang.String r3 = r3.getCanonicalName()
            r4.append(r3)
            java.lang.String r3 = ". "
            r4.append(r3)
            r4.append(r6)
            java.lang.String r3 = " does not exist. Is Room annotation processor correctly configured?"
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.<init>(r3, r0)
            throw r2
        L_0x0269:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r9.toString()
            r0.<init>(r2)
            throw r0
        L_0x0273:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r9.toString()
            r0.<init>(r2)
            throw r0
        L_0x027d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "A RoomDatabase cannot be configured with both a SQLiteDriver and a SupportOpenHelper.Factory."
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OoOO0.OooOo00.DxDJysLV5r():androidx.room.BsUTWEAMAI");
    }

    public final void HISPj7KHQ7() {
        this.callbacks.add(C2816Wja3o2vx62.HISPj7KHQ7);
    }

    public final void R7N8DF4OVS(C2811OooO0oo oooO0oo) {
        this.supportOpenHelperFactory = oooO0oo;
    }

    public final void Wja3o2vx62(C2530Wja3o2vx62... wja3o2vx62Arr) {
        for (C2530Wja3o2vx62 wja3o2vx62 : wja3o2vx62Arr) {
            this.migrationStartAndEndVersions.add(Integer.valueOf(wja3o2vx62.HISPj7KHQ7));
            this.migrationStartAndEndVersions.add(Integer.valueOf(wja3o2vx62.Wja3o2vx62));
        }
        C2478OooOo0o oooOo0o = this.migrationContainer;
        C2530Wja3o2vx62[] wja3o2vx62Arr2 = (C2530Wja3o2vx62[]) Arrays.copyOf(wja3o2vx62Arr, wja3o2vx62Arr.length);
        oooOo0o.getClass();
        C8255OooO0o0.OooOOO0(wja3o2vx62Arr2, "migrations");
        for (C2530Wja3o2vx62 HISPj7KHQ7 : wja3o2vx62Arr2) {
            oooOo0o.HISPj7KHQ7(HISPj7KHQ7);
        }
    }

    public final void cWbN6pumKk(C2925OooO0oO oooO0oO) {
        if (this.queryCoroutineContext == null) {
            this.queryExecutor = oooO0oO;
            return;
        }
        throw new IllegalArgumentException("This builder has already been configured with a CoroutineContext. A RoomDatabasecan only be configured with either an Executor or a CoroutineContext.".toString());
    }

    public final void eyd3OXAZgV() {
        this.allowMainThreadQueries = true;
    }
}
