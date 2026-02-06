package com.ironsource;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class ha extends SQLiteOpenHelper {
    private static ga a = new ga();

    public ha(Context context) {
        super(context, "reports", (SQLiteDatabase.CursorFactory) null, 1);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0035  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.database.Cursor a(int r4) {
        /*
            java.lang.String r0 = "SELECT * FROM REPORTSWHERE id= "
            com.ironsource.ha r1 = new com.ironsource.ha
            com.ironsource.q9 r2 = com.ironsource.q9.d()
            android.content.Context r2 = r2.a()
            r1.<init>(r2)
            r2 = 0
            com.ironsource.ga r3 = a     // Catch:{ all -> 0x0032 }
            android.database.sqlite.SQLiteDatabase r1 = r3.a(r1)     // Catch:{ all -> 0x0032 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x002f }
            r3.<init>(r0)     // Catch:{ all -> 0x002f }
            r3.append(r4)     // Catch:{ all -> 0x002f }
            java.lang.String r4 = ";"
            r3.append(r4)     // Catch:{ all -> 0x002f }
            java.lang.String r4 = r3.toString()     // Catch:{ all -> 0x002f }
            android.database.Cursor r4 = r1.rawQuery(r4, r2)     // Catch:{ all -> 0x002f }
            r1.close()
            return r4
        L_0x002f:
            r4 = move-exception
            r2 = r1
            goto L_0x0033
        L_0x0032:
            r4 = move-exception
        L_0x0033:
            if (r2 == 0) goto L_0x0038
            r2.close()
        L_0x0038:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.ha.a(int):android.database.Cursor");
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0051  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.ironsource.mc b(int r5) {
        /*
            java.lang.String r0 = "SELECT * FROM REPORTSWHERE id= "
            com.ironsource.ha r1 = new com.ironsource.ha
            com.ironsource.q9 r2 = com.ironsource.q9.d()
            android.content.Context r2 = r2.a()
            r1.<init>(r2)
            r2 = 0
            com.ironsource.ga r3 = a     // Catch:{ all -> 0x004e }
            android.database.sqlite.SQLiteDatabase r1 = r3.a(r1)     // Catch:{ all -> 0x004e }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x004b }
            r3.<init>(r0)     // Catch:{ all -> 0x004b }
            r3.append(r5)     // Catch:{ all -> 0x004b }
            java.lang.String r5 = ";"
            r3.append(r5)     // Catch:{ all -> 0x004b }
            java.lang.String r5 = r3.toString()     // Catch:{ all -> 0x004b }
            android.database.Cursor r5 = r1.rawQuery(r5, r2)     // Catch:{ all -> 0x004b }
            r0 = 0
            int r0 = r5.getInt(r0)     // Catch:{ all -> 0x004b }
            r2 = 1
            java.lang.String r2 = r5.getString(r2)     // Catch:{ all -> 0x004b }
            r3 = 2
            java.lang.String r3 = r5.getString(r3)     // Catch:{ all -> 0x004b }
            r4 = 3
            java.lang.String r4 = r5.getString(r4)     // Catch:{ all -> 0x004b }
            r5.close()     // Catch:{ all -> 0x004b }
            com.ironsource.mc r5 = new com.ironsource.mc     // Catch:{ all -> 0x004b }
            r5.<init>(r0, r2, r3, r4)     // Catch:{ all -> 0x004b }
            r1.close()
            return r5
        L_0x004b:
            r5 = move-exception
            r2 = r1
            goto L_0x004f
        L_0x004e:
            r5 = move-exception
        L_0x004f:
            if (r2 == 0) goto L_0x0054
            r2.close()
        L_0x0054:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.ha.b(int):com.ironsource.mc");
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.database.Cursor c() {
        /*
            com.ironsource.ha r0 = new com.ironsource.ha
            com.ironsource.q9 r1 = com.ironsource.q9.d()
            android.content.Context r1 = r1.a()
            r0.<init>(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r1 = "SELECT * FROM REPORTS;"
            r2 = 0
            com.ironsource.ga r3 = a     // Catch:{ all -> 0x0026 }
            android.database.sqlite.SQLiteDatabase r0 = r3.a(r0)     // Catch:{ all -> 0x0026 }
            android.database.Cursor r1 = r0.rawQuery(r1, r2)     // Catch:{ all -> 0x0023 }
            r0.close()
            return r1
        L_0x0023:
            r1 = move-exception
            r2 = r0
            goto L_0x0027
        L_0x0026:
            r1 = move-exception
        L_0x0027:
            if (r2 == 0) goto L_0x002c
            r2.close()
        L_0x002c:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.ha.c():android.database.Cursor");
    }

    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS REPORTS(id INTEGER PRIMARY KEY AUTOINCREMENT , stack_trace TEXT NOT NULL, crash_date TEXT NOT NULL,crashType TEXT NOT NULL );");
    }

    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    public static void a() {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabase = a.a(true, new ha(q9.d().a()));
            sQLiteDatabase.execSQL("DELETE FROM REPORTS WHERE id >= 0;");
            sQLiteDatabase.close();
        } catch (Throwable th) {
            if (sQLiteDatabase != null) {
                sQLiteDatabase.close();
            }
            throw th;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0055  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List<com.ironsource.mc> b() {
        /*
            com.ironsource.ha r0 = new com.ironsource.ha
            com.ironsource.q9 r1 = com.ironsource.q9.d()
            android.content.Context r1 = r1.a()
            r0.<init>(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r2 = "SELECT * FROM REPORTS ;"
            r3 = 0
            com.ironsource.ga r4 = a     // Catch:{ all -> 0x0052 }
            android.database.sqlite.SQLiteDatabase r0 = r4.a(r0)     // Catch:{ all -> 0x0052 }
            android.database.Cursor r2 = r0.rawQuery(r2, r3)     // Catch:{ all -> 0x0048 }
            boolean r3 = r2.moveToFirst()     // Catch:{ all -> 0x0048 }
            if (r3 == 0) goto L_0x004b
        L_0x0025:
            r3 = 0
            int r3 = r2.getInt(r3)     // Catch:{ all -> 0x0048 }
            r4 = 1
            java.lang.String r4 = r2.getString(r4)     // Catch:{ all -> 0x0048 }
            r5 = 2
            java.lang.String r5 = r2.getString(r5)     // Catch:{ all -> 0x0048 }
            r6 = 3
            java.lang.String r6 = r2.getString(r6)     // Catch:{ all -> 0x0048 }
            com.ironsource.mc r7 = new com.ironsource.mc     // Catch:{ all -> 0x0048 }
            r7.<init>(r3, r4, r5, r6)     // Catch:{ all -> 0x0048 }
            r1.add(r7)     // Catch:{ all -> 0x0048 }
            boolean r3 = r2.moveToNext()     // Catch:{ all -> 0x0048 }
            if (r3 != 0) goto L_0x0025
            goto L_0x004b
        L_0x0048:
            r1 = move-exception
            r3 = r0
            goto L_0x0053
        L_0x004b:
            r2.close()     // Catch:{ all -> 0x0048 }
            r0.close()
            return r1
        L_0x0052:
            r1 = move-exception
        L_0x0053:
            if (r3 == 0) goto L_0x0058
            r3.close()
        L_0x0058:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.ha.b():java.util.List");
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x004d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(com.ironsource.mc r6) {
        /*
            com.ironsource.ha r0 = new com.ironsource.ha
            com.ironsource.q9 r1 = com.ironsource.q9.d()
            android.content.Context r1 = r1.a()
            r0.<init>(r1)
            r1 = 0
            com.ironsource.ga r2 = a     // Catch:{ all -> 0x004a }
            r3 = 1
            android.database.sqlite.SQLiteDatabase r0 = r2.a(r3, r0)     // Catch:{ all -> 0x004a }
            r0.beginTransaction()     // Catch:{ all -> 0x0047 }
            android.content.ContentValues r2 = new android.content.ContentValues     // Catch:{ all -> 0x0047 }
            r2.<init>()     // Catch:{ all -> 0x0047 }
            java.lang.String r3 = r6.e()     // Catch:{ all -> 0x0047 }
            java.lang.String r4 = r6.b()     // Catch:{ all -> 0x0047 }
            java.lang.String r6 = r6.d()     // Catch:{ all -> 0x0047 }
            java.lang.String r5 = "stack_trace"
            r2.put(r5, r3)     // Catch:{ all -> 0x0047 }
            java.lang.String r3 = "crash_date"
            r2.put(r3, r4)     // Catch:{ all -> 0x0047 }
            java.lang.String r3 = "crashType"
            r2.put(r3, r6)     // Catch:{ all -> 0x0047 }
            java.lang.String r6 = "REPORTS"
            r0.insert(r6, r1, r2)     // Catch:{ all -> 0x0047 }
            r0.setTransactionSuccessful()     // Catch:{ all -> 0x0047 }
            r0.endTransaction()
            r0.close()
            return
        L_0x0047:
            r6 = move-exception
            r1 = r0
            goto L_0x004b
        L_0x004a:
            r6 = move-exception
        L_0x004b:
            if (r1 == 0) goto L_0x0053
            r1.endTransaction()
            r1.close()
        L_0x0053:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.ha.a(com.ironsource.mc):void");
    }
}
