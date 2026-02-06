package com.bytedance.sdk.openadsdk.core;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.EM.Bm;
import com.bytedance.sdk.openadsdk.EM.EM;
import com.bytedance.sdk.openadsdk.EM.VH;
import com.bytedance.sdk.openadsdk.EM.YWK;
import com.bytedance.sdk.openadsdk.EM.sWS;
import com.bytedance.sdk.openadsdk.EM.vZ;
import java.util.ArrayList;
import java.util.Iterator;

class rJU {
    /* access modifiers changed from: private */
    public static final Object Eq = new Object();
    private Eq Is;
    /* access modifiers changed from: private */
    public Context vDE;

    public class vDE extends AbstractCursor {
        private vDE() {
        }

        public String[] getColumnNames() {
            return new String[0];
        }

        public int getCount() {
            return 0;
        }

        public double getDouble(int i) {
            return 0.0d;
        }

        public float getFloat(int i) {
            return 0.0f;
        }

        public int getInt(int i) {
            return 0;
        }

        public long getLong(int i) {
            return 0;
        }

        public short getShort(int i) {
            return 0;
        }

        public String getString(int i) {
            return null;
        }

        public boolean isNull(int i) {
            return true;
        }
    }

    public rJU(Context context) {
        Context context2;
        if (context == null) {
            try {
                context2 = uQ.Is();
            } catch (Throwable unused) {
                return;
            }
        } else {
            context2 = context.getApplicationContext();
        }
        this.vDE = context2;
        if (this.Is == null) {
            this.Is = new Eq();
        }
    }

    /* access modifiers changed from: private */
    public Context Eq() {
        Context context = this.vDE;
        return context == null ? uQ.Is() : context;
    }

    public class Eq {
        private SQLiteDatabase vDE = null;

        public Eq() {
        }

        private synchronized void eV() {
            try {
                synchronized (rJU.Eq) {
                    SQLiteDatabase sQLiteDatabase = this.vDE;
                    if (sQLiteDatabase != null) {
                        if (!sQLiteDatabase.isOpen()) {
                        }
                    }
                    rJU rju = rJU.this;
                    SQLiteDatabase writableDatabase = new Is(rju.Eq()).getWritableDatabase();
                    this.vDE = writableDatabase;
                    writableDatabase.setLockingEnabled(false);
                }
            } catch (Throwable th) {
                ySz.Eq("DBHelper", th.getMessage());
                if (rJU()) {
                    throw th;
                }
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0011, code lost:
            return false;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private synchronized boolean rJU() {
            /*
                r1 = this;
                monitor-enter(r1)
                android.database.sqlite.SQLiteDatabase r0 = r1.vDE     // Catch:{ all -> 0x000e }
                if (r0 == 0) goto L_0x0010
                boolean r0 = r0.inTransaction()     // Catch:{ all -> 0x000e }
                if (r0 == 0) goto L_0x0010
                monitor-exit(r1)
                r0 = 1
                return r0
            L_0x000e:
                r0 = move-exception
                goto L_0x0013
            L_0x0010:
                monitor-exit(r1)
                r0 = 0
                return r0
            L_0x0013:
                monitor-exit(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.rJU.Eq.rJU():boolean");
        }

        public synchronized void EM() {
            eV();
            SQLiteDatabase sQLiteDatabase = this.vDE;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.endTransaction();
            }
        }

        public synchronized void Eq() {
            eV();
            SQLiteDatabase sQLiteDatabase = this.vDE;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.setTransactionSuccessful();
            }
        }

        public SQLiteDatabase Is() {
            eV();
            return this.vDE;
        }

        public synchronized void vDE() {
            eV();
            SQLiteDatabase sQLiteDatabase = this.vDE;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.beginTransaction();
            }
        }

        public synchronized void Is(String str) throws SQLException {
            try {
                eV();
                this.vDE.execSQL(str);
            } catch (Throwable th) {
                if (rJU()) {
                    throw th;
                }
            }
        }

        public synchronized Cursor Is(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            Cursor cursor;
            try {
                eV();
                cursor = this.vDE.query(str, strArr, str2, strArr2, str3, str4, str5);
            } catch (Throwable th) {
                ySz.Eq("DBHelper", th.getMessage());
                vDE vde = new vDE();
                if (!rJU()) {
                    cursor = vde;
                } else {
                    throw th;
                }
            }
            return cursor;
        }

        public synchronized int Is(String str, ContentValues contentValues, String str2, String[] strArr) {
            int i;
            try {
                eV();
                i = this.vDE.update(str, contentValues, str2, strArr);
            } catch (Exception e) {
                ySz.Eq("DBHelper", e.getMessage());
                if (!rJU()) {
                    i = 0;
                } else {
                    throw e;
                }
            }
            return i;
        }

        public synchronized long Is(String str, String str2, ContentValues contentValues) {
            long j;
            try {
                eV();
                j = this.vDE.replace(str, str2, contentValues);
            } catch (Exception e) {
                ySz.Eq("DBHelper", e.getMessage());
                if (!rJU()) {
                    j = -1;
                } else {
                    throw e;
                }
            }
            return j;
        }

        public synchronized int Is(String str, String str2, String[] strArr) {
            int i;
            try {
                eV();
                i = this.vDE.delete(str, str2, strArr);
            } catch (Exception e) {
                ySz.Eq("DBHelper", e.getMessage());
                if (!rJU()) {
                    i = 0;
                } else {
                    throw e;
                }
            }
            return i;
        }
    }

    public Eq Is() {
        return this.Is;
    }

    public class Is extends SQLiteOpenHelper {
        final Context Is;

        public Is(Context context) {
            super(context, "ttopensdk.db", (SQLiteDatabase.CursorFactory) null, 11);
            this.Is = context;
        }

        /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.String[], android.database.Cursor] */
        /* JADX WARNING: type inference failed for: r1v1, types: [android.database.Cursor] */
        /* JADX WARNING: type inference failed for: r1v2, types: [android.database.Cursor] */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x002f, code lost:
            if (r1 != 0) goto L_0x0031;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0031, code lost:
            r1.close();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x003b, code lost:
            if (r1 == 0) goto L_0x003e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x003e, code lost:
            return r0;
         */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private java.util.ArrayList<java.lang.String> EM(android.database.sqlite.SQLiteDatabase r4) {
            /*
                r3 = this;
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1 = 0
                java.lang.String r2 = "select name from sqlite_master where type='table' order by name"
                android.database.Cursor r1 = r4.rawQuery(r2, r1)     // Catch:{ Exception -> 0x003b, all -> 0x002d }
                if (r1 == 0) goto L_0x002f
            L_0x000e:
                boolean r4 = r1.moveToNext()     // Catch:{ Exception -> 0x003b, all -> 0x002d }
                if (r4 == 0) goto L_0x002f
                r4 = 0
                java.lang.String r4 = r1.getString(r4)     // Catch:{ Exception -> 0x003b, all -> 0x002d }
                java.lang.String r2 = "android_metadata"
                boolean r2 = r4.equals(r2)     // Catch:{ Exception -> 0x003b, all -> 0x002d }
                if (r2 != 0) goto L_0x000e
                java.lang.String r2 = "sqlite_sequence"
                boolean r2 = r4.equals(r2)     // Catch:{ Exception -> 0x003b, all -> 0x002d }
                if (r2 != 0) goto L_0x000e
                r0.add(r4)     // Catch:{ Exception -> 0x003b, all -> 0x002d }
                goto L_0x000e
            L_0x002d:
                r4 = move-exception
                goto L_0x0035
            L_0x002f:
                if (r1 == 0) goto L_0x003e
            L_0x0031:
                r1.close()
                goto L_0x003e
            L_0x0035:
                if (r1 == 0) goto L_0x003a
                r1.close()
            L_0x003a:
                throw r4
            L_0x003b:
                if (r1 == 0) goto L_0x003e
                goto L_0x0031
            L_0x003e:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.rJU.Is.EM(android.database.sqlite.SQLiteDatabase):java.util.ArrayList");
        }

        private void Eq(SQLiteDatabase sQLiteDatabase) {
            ArrayList<String> EM = EM(sQLiteDatabase);
            if (EM != null && EM.size() > 0) {
                Iterator<String> it2 = EM.iterator();
                while (it2.hasNext()) {
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + it2.next() + " ;");
                }
            }
        }

        private void Is(SQLiteDatabase sQLiteDatabase, Context context) {
            sQLiteDatabase.execSQL(EM.Is());
            sQLiteDatabase.execSQL(VH.Eq());
            sQLiteDatabase.execSQL(Bm.Is());
            sQLiteDatabase.execSQL(vZ.Is());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.Xfp.vDE.Is());
            sQLiteDatabase.execSQL(YWK.Eq());
            sQLiteDatabase.execSQL(com.bytedance.sdk.component.adexpress.Is.vDE.vDE.Eq());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.core.nO.Is.Eq.Eq());
            sQLiteDatabase.execSQL(sWS.Is());
        }

        private void vDE(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.core.nO.Is.Eq.EM());
        }

        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                Is(sQLiteDatabase, this.Is);
            } catch (Throwable th) {
                ySz.Eq("DBHelper", th.getMessage());
            }
        }

        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            if (i > i2) {
                try {
                    Eq(sQLiteDatabase);
                    Is(sQLiteDatabase, rJU.this.vDE);
                } catch (Throwable th) {
                    ySz.Eq(th.getMessage(), new Object[0]);
                }
            }
        }

        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            if (i > i2) {
                try {
                    Eq(sQLiteDatabase);
                } catch (Throwable unused) {
                }
            }
            Is(sQLiteDatabase, rJU.this.vDE);
            switch (i) {
                case 1:
                    Is(sQLiteDatabase);
                    break;
                case 2:
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'ad_video_info';");
                    Is(sQLiteDatabase);
                    break;
                case 3:
                    sQLiteDatabase.execSQL(Bm.Is());
                    Is(sQLiteDatabase);
                    break;
                case 4:
                    sQLiteDatabase.execSQL(com.bytedance.sdk.component.adexpress.Is.vDE.vDE.Eq());
                    Is(sQLiteDatabase);
                    break;
                case 5:
                    sQLiteDatabase.execSQL(vZ.Is());
                    Is(sQLiteDatabase);
                    break;
                case 6:
                    Is(sQLiteDatabase);
                    break;
            }
            if (i < 11) {
                try {
                    vDE(sQLiteDatabase);
                    com.bytedance.sdk.openadsdk.Xfp.vDE.Is(sQLiteDatabase);
                } catch (Throwable th) {
                    ySz.Eq("DBHelper", th.getMessage());
                }
            }
        }

        private void Is(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(EM.vDE());
            sQLiteDatabase.execSQL(VH.EM());
            sQLiteDatabase.execSQL(Bm.vDE());
            sQLiteDatabase.execSQL(vZ.vDE());
        }
    }
}
