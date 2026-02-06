package androidx.sqlite.db.framework;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.facebook.appevents.UserDataStore;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Ooo0o.C2628Wja3o2vx62;
import oOOO0O0O.o00Ooo0o.C2630eyd3OXAZgV;
import oOOO0O0O.o00OooO.C2632Wja3o2vx62;
import oOOO0O0O.o00OooO0.C2633BsUTWEAMAI;
import oOOO0O0O.o00OooO0.C2634DxDJysLV5r;
import oOOO0O0O.o00OooO0.C2641eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 extends SQLiteOpenHelper {
    public static final /* synthetic */ int o0000OO0 = 0;
    private final boolean allowDataLossOnRecovery;
    private final C2630eyd3OXAZgV callback;
    private final Context context;
    private final C2634DxDJysLV5r dbRef;
    private final C2632Wja3o2vx62 lock;
    private boolean migrated;
    private boolean opened;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HISPj7KHQ7(Context context2, String str, C2634DxDJysLV5r dxDJysLV5r, C2630eyd3OXAZgV eyd3oxazgv, boolean z) {
        super(context2, str, (SQLiteDatabase.CursorFactory) null, eyd3oxazgv.HISPj7KHQ7, new C2633BsUTWEAMAI(eyd3oxazgv, dxDJysLV5r));
        C8255OooO0o0.OooOOO0(context2, "context");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "callback");
        this.context = context2;
        this.dbRef = dxDJysLV5r;
        this.callback = eyd3oxazgv;
        this.allowDataLossOnRecovery = z;
        this.lock = new C2632Wja3o2vx62(str == null ? OooOOO0.cWbN6pumKk("toString(...)") : str, context2.getCacheDir(), false);
    }

    public final SQLiteDatabase DxDJysLV5r(boolean z) {
        if (z) {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            C8255OooO0o0.OooOO0(writableDatabase);
            return writableDatabase;
        }
        SQLiteDatabase readableDatabase = getReadableDatabase();
        C8255OooO0o0.OooOO0(readableDatabase);
        return readableDatabase;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:12|11|13|14|15|16|17) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x003c */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.database.sqlite.SQLiteDatabase OyIbF7L6XB(boolean r5) {
        /*
            r4 = this;
            java.lang.String r0 = r4.getDatabaseName()
            boolean r1 = r4.opened
            if (r0 == 0) goto L_0x0032
            if (r1 != 0) goto L_0x0032
            android.content.Context r1 = r4.context
            java.io.File r1 = r1.getDatabasePath(r0)
            java.io.File r1 = r1.getParentFile()
            if (r1 == 0) goto L_0x0032
            r1.mkdirs()
            boolean r2 = r1.isDirectory()
            if (r2 != 0) goto L_0x0032
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid database parent file, not a directory: "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "SupportSQLite"
            android.util.Log.w(r2, r1)
        L_0x0032:
            android.database.sqlite.SQLiteDatabase r5 = r4.DxDJysLV5r(r5)     // Catch:{ all -> 0x0037 }
            return r5
        L_0x0037:
            r1 = 500(0x1f4, double:2.47E-321)
            java.lang.Thread.sleep(r1)     // Catch:{ InterruptedException -> 0x003c }
        L_0x003c:
            android.database.sqlite.SQLiteDatabase r5 = r4.DxDJysLV5r(r5)     // Catch:{ all -> 0x0041 }
            return r5
        L_0x0041:
            r1 = move-exception
            boolean r2 = r1 instanceof androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackException
            if (r2 == 0) goto L_0x0075
            androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackException r1 = (androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackException) r1
            java.lang.Throwable r2 = r1.getCause()
            androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackName r1 = r1.getCallbackName()
            int[] r3 = oOOO0O0O.o00OooO0.C2637R7N8DF4OVS.HISPj7KHQ7
            int r1 = r1.ordinal()
            r1 = r3[r1]
            r3 = 1
            if (r1 == r3) goto L_0x0074
            r3 = 2
            if (r1 == r3) goto L_0x0074
            r3 = 3
            if (r1 == r3) goto L_0x0074
            r3 = 4
            if (r1 == r3) goto L_0x0074
            r3 = 5
            if (r1 != r3) goto L_0x006e
            boolean r1 = r2 instanceof android.database.sqlite.SQLiteException
            if (r1 == 0) goto L_0x006d
            r1 = r2
            goto L_0x0075
        L_0x006d:
            throw r2
        L_0x006e:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L_0x0074:
            throw r2
        L_0x0075:
            boolean r2 = r1 instanceof android.database.sqlite.SQLiteException
            if (r2 == 0) goto L_0x008f
            if (r0 == 0) goto L_0x008f
            boolean r2 = r4.allowDataLossOnRecovery
            if (r2 == 0) goto L_0x008f
            android.content.Context r1 = r4.context
            r1.deleteDatabase(r0)
            android.database.sqlite.SQLiteDatabase r5 = r4.DxDJysLV5r(r5)     // Catch:{ FrameworkSQLiteOpenHelper$OpenHelper$CallbackException -> 0x0089 }
            return r5
        L_0x0089:
            r5 = move-exception
            java.lang.Throwable r5 = r5.getCause()
            throw r5
        L_0x008f:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.sqlite.db.framework.HISPj7KHQ7.OyIbF7L6XB(boolean):android.database.sqlite.SQLiteDatabase");
    }

    public final C2628Wja3o2vx62 Wja3o2vx62(boolean z) {
        try {
            this.lock.HISPj7KHQ7(!this.opened && getDatabaseName() != null);
            this.migrated = false;
            SQLiteDatabase OyIbF7L6XB = OyIbF7L6XB(z);
            if (this.migrated) {
                close();
                C2628Wja3o2vx62 Wja3o2vx62 = Wja3o2vx62(z);
                this.lock.eyd3OXAZgV();
                return Wja3o2vx62;
            }
            C2641eyd3OXAZgV eyd3OXAZgV = eyd3OXAZgV(OyIbF7L6XB);
            this.lock.eyd3OXAZgV();
            return eyd3OXAZgV;
        } catch (Throwable th) {
            this.lock.eyd3OXAZgV();
            throw th;
        }
    }

    public final void close() {
        try {
            this.lock.HISPj7KHQ7(this.lock.processLock);
            super.close();
            this.dbRef.Wja3o2vx62((C2641eyd3OXAZgV) null);
            this.opened = false;
        } finally {
            this.lock.eyd3OXAZgV();
        }
    }

    public final C2641eyd3OXAZgV eyd3OXAZgV(SQLiteDatabase sQLiteDatabase) {
        C8255OooO0o0.OooOOO0(sQLiteDatabase, "sqLiteDatabase");
        return DxDJysLV5r.OooOOO(this.dbRef, sQLiteDatabase);
    }

    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        C8255OooO0o0.OooOOO0(sQLiteDatabase, UserDataStore.DATE_OF_BIRTH);
        if (!this.migrated && this.callback.HISPj7KHQ7 != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            this.callback.Wja3o2vx62(eyd3OXAZgV(sQLiteDatabase));
        } catch (Throwable th) {
            throw new FrameworkSQLiteOpenHelper$OpenHelper$CallbackException(FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.ON_CONFIGURE, th);
        }
    }

    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        C8255OooO0o0.OooOOO0(sQLiteDatabase, "sqLiteDatabase");
        try {
            this.callback.eyd3OXAZgV(eyd3OXAZgV(sQLiteDatabase));
        } catch (Throwable th) {
            throw new FrameworkSQLiteOpenHelper$OpenHelper$CallbackException(FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.ON_CREATE, th);
        }
    }

    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        C8255OooO0o0.OooOOO0(sQLiteDatabase, UserDataStore.DATE_OF_BIRTH);
        this.migrated = true;
        try {
            this.callback.DxDJysLV5r(eyd3OXAZgV(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new FrameworkSQLiteOpenHelper$OpenHelper$CallbackException(FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.ON_DOWNGRADE, th);
        }
    }

    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        C8255OooO0o0.OooOOO0(sQLiteDatabase, UserDataStore.DATE_OF_BIRTH);
        if (!this.migrated) {
            try {
                this.callback.BsUTWEAMAI(eyd3OXAZgV(sQLiteDatabase));
            } catch (Throwable th) {
                throw new FrameworkSQLiteOpenHelper$OpenHelper$CallbackException(FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.ON_OPEN, th);
            }
        }
        this.opened = true;
    }

    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        C8255OooO0o0.OooOOO0(sQLiteDatabase, "sqLiteDatabase");
        this.migrated = true;
        try {
            this.callback.R7N8DF4OVS(eyd3OXAZgV(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new FrameworkSQLiteOpenHelper$OpenHelper$CallbackException(FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.ON_UPGRADE, th);
        }
    }
}
