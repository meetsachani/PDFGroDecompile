package com.ironsource;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.provider.BaseColumns;

public class fa extends SQLiteOpenHelper implements bg {
    private static fa f = null;
    private static final String g = " TEXT";
    private static final String h = " INTEGER";
    private static final String i = ",";
    private final ga a = new ga();

    /* renamed from: b  reason: collision with root package name */
    private final int f4754b = 4;
    private final int c = 400;
    private final String d = "DROP TABLE IF EXISTS events";
    private final String e = "CREATE TABLE events (_id INTEGER PRIMARY KEY,eventid INTEGER,timestamp INTEGER,type TEXT,data TEXT )";

    public static abstract class a implements BaseColumns {
        public static final String a = "events";

        /* renamed from: b  reason: collision with root package name */
        public static final int f4755b = 4;
        public static final String c = "eventid";
        public static final String d = "timestamp";
        public static final String e = "type";
        public static final String f = "data";
    }

    public fa(Context context, String str, int i2) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i2);
    }

    private ContentValues a(zb zbVar, String str) {
        if (zbVar == null) {
            return null;
        }
        ContentValues contentValues = new ContentValues(4);
        contentValues.put("eventid", Integer.valueOf(zbVar.c()));
        contentValues.put("timestamp", Long.valueOf(zbVar.d()));
        contentValues.put("type", str);
        contentValues.put("data", zbVar.a());
        return contentValues;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0015, code lost:
        if (r1.isOpen() != false) goto L_0x0034;
     */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x002e A[SYNTHETIC, Splitter:B:20:0x002e] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void b(java.lang.String r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = "type = ?"
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch:{ all -> 0x0018 }
            r1 = 1
            android.database.sqlite.SQLiteDatabase r1 = r3.a((boolean) r1)     // Catch:{ all -> 0x001c }
            java.lang.String r2 = "events"
            r1.delete(r2, r0, r4)     // Catch:{ all -> 0x001a }
            boolean r4 = r1.isOpen()     // Catch:{ all -> 0x0018 }
            if (r4 == 0) goto L_0x0037
            goto L_0x0034
        L_0x0018:
            r4 = move-exception
            goto L_0x0046
        L_0x001a:
            r4 = move-exception
            goto L_0x001e
        L_0x001c:
            r4 = move-exception
            r1 = 0
        L_0x001e:
            com.ironsource.q9 r0 = com.ironsource.q9.d()     // Catch:{ all -> 0x0039 }
            r0.a((java.lang.Throwable) r4)     // Catch:{ all -> 0x0039 }
            java.lang.String r0 = "IronSource"
            java.lang.String r2 = "Exception while clearing events: "
            android.util.Log.e(r0, r2, r4)     // Catch:{ all -> 0x0039 }
            if (r1 == 0) goto L_0x0037
            boolean r4 = r1.isOpen()     // Catch:{ all -> 0x0018 }
            if (r4 == 0) goto L_0x0037
        L_0x0034:
            r1.close()     // Catch:{ all -> 0x0018 }
        L_0x0037:
            monitor-exit(r3)
            return
        L_0x0039:
            r4 = move-exception
            if (r1 == 0) goto L_0x0045
            boolean r0 = r1.isOpen()     // Catch:{ all -> 0x0018 }
            if (r0 == 0) goto L_0x0045
            r1.close()     // Catch:{ all -> 0x0018 }
        L_0x0045:
            throw r4     // Catch:{ all -> 0x0018 }
        L_0x0046:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.fa.b(java.lang.String):void");
    }

    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY,eventid INTEGER,timestamp INTEGER,type TEXT,data TEXT )");
    }

    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS events");
        onCreate(sQLiteDatabase);
    }

    private synchronized SQLiteDatabase a(boolean z) throws Throwable {
        int i2 = 0;
        while (true) {
            if (z) {
                try {
                    return this.a.a(true, this);
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                return this.a.a(false, this);
            }
        }
    }

    public static synchronized fa a(Context context, String str, int i2) {
        fa faVar;
        synchronized (fa.class) {
            try {
                if (f == null) {
                    f = new fa(context, str, i2);
                }
                faVar = f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return faVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0075, code lost:
        if (r1.isOpen() != false) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0099, code lost:
        if (r12 != false) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x009b, code lost:
        r1.close();
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x008a A[SYNTHETIC, Splitter:B:39:0x008a] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0095 A[Catch:{ all -> 0x00a0, all -> 0x006f }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized java.util.ArrayList<com.ironsource.zb> a(java.lang.String r12) {
        /*
            r11 = this;
            monitor-enter(r11)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ all -> 0x006f }
            r0.<init>()     // Catch:{ all -> 0x006f }
            r1 = 0
            r2 = 0
            android.database.sqlite.SQLiteDatabase r1 = r11.a((boolean) r1)     // Catch:{ all -> 0x0078 }
            java.lang.String r6 = "type = ?"
            java.lang.String[] r7 = new java.lang.String[]{r12}     // Catch:{ all -> 0x0060 }
            java.lang.String r10 = "timestamp ASC"
            java.lang.String r4 = "events"
            r8 = 0
            r9 = 0
            r5 = 0
            r3 = r1
            android.database.Cursor r2 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x0060 }
            int r12 = r2.getCount()     // Catch:{ all -> 0x0060 }
            if (r12 <= 0) goto L_0x0065
            r2.moveToFirst()     // Catch:{ all -> 0x0060 }
        L_0x0027:
            boolean r12 = r2.isAfterLast()     // Catch:{ all -> 0x0060 }
            if (r12 != 0) goto L_0x0062
            java.lang.String r12 = "eventid"
            int r12 = r2.getColumnIndex(r12)     // Catch:{ all -> 0x0060 }
            if (r12 >= 0) goto L_0x0036
            goto L_0x0027
        L_0x0036:
            int r12 = r2.getInt(r12)     // Catch:{ all -> 0x0060 }
            java.lang.String r3 = "timestamp"
            int r3 = r2.getColumnIndex(r3)     // Catch:{ all -> 0x0060 }
            if (r3 >= 0) goto L_0x0043
            goto L_0x0027
        L_0x0043:
            long r3 = r2.getLong(r3)     // Catch:{ all -> 0x0060 }
            java.lang.String r5 = "data"
            int r5 = r2.getColumnIndex(r5)     // Catch:{ all -> 0x0060 }
            if (r5 >= 0) goto L_0x0050
            goto L_0x0027
        L_0x0050:
            java.lang.String r5 = r2.getString(r5)     // Catch:{ all -> 0x0060 }
            com.ironsource.zb r6 = new com.ironsource.zb     // Catch:{ all -> 0x0060 }
            r6.<init>((int) r12, (long) r3, (java.lang.String) r5)     // Catch:{ all -> 0x0060 }
            r0.add(r6)     // Catch:{ all -> 0x0060 }
            r2.moveToNext()     // Catch:{ all -> 0x0060 }
            goto L_0x0027
        L_0x0060:
            r12 = move-exception
            goto L_0x007a
        L_0x0062:
            r2.close()     // Catch:{ all -> 0x0060 }
        L_0x0065:
            boolean r12 = r2.isClosed()     // Catch:{ all -> 0x006f }
            if (r12 != 0) goto L_0x0071
            r2.close()     // Catch:{ all -> 0x006f }
            goto L_0x0071
        L_0x006f:
            r12 = move-exception
            goto L_0x00b8
        L_0x0071:
            boolean r12 = r1.isOpen()     // Catch:{ all -> 0x006f }
            if (r12 == 0) goto L_0x009e
            goto L_0x009b
        L_0x0078:
            r12 = move-exception
            r1 = r2
        L_0x007a:
            com.ironsource.q9 r3 = com.ironsource.q9.d()     // Catch:{ all -> 0x00a0 }
            r3.a((java.lang.Throwable) r12)     // Catch:{ all -> 0x00a0 }
            java.lang.String r3 = "IronSource"
            java.lang.String r4 = "Exception while loading events: "
            android.util.Log.e(r3, r4, r12)     // Catch:{ all -> 0x00a0 }
            if (r2 == 0) goto L_0x0093
            boolean r12 = r2.isClosed()     // Catch:{ all -> 0x006f }
            if (r12 != 0) goto L_0x0093
            r2.close()     // Catch:{ all -> 0x006f }
        L_0x0093:
            if (r1 == 0) goto L_0x009e
            boolean r12 = r1.isOpen()     // Catch:{ all -> 0x006f }
            if (r12 == 0) goto L_0x009e
        L_0x009b:
            r1.close()     // Catch:{ all -> 0x006f }
        L_0x009e:
            monitor-exit(r11)
            return r0
        L_0x00a0:
            r12 = move-exception
            if (r2 == 0) goto L_0x00ac
            boolean r0 = r2.isClosed()     // Catch:{ all -> 0x006f }
            if (r0 != 0) goto L_0x00ac
            r2.close()     // Catch:{ all -> 0x006f }
        L_0x00ac:
            if (r1 == 0) goto L_0x00b7
            boolean r0 = r1.isOpen()     // Catch:{ all -> 0x006f }
            if (r0 == 0) goto L_0x00b7
            r1.close()     // Catch:{ all -> 0x006f }
        L_0x00b7:
            throw r12     // Catch:{ all -> 0x006f }
        L_0x00b8:
            monitor-exit(r11)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.fa.a(java.lang.String):java.util.ArrayList");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0037, code lost:
        if (r0.isOpen() != false) goto L_0x0054;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0069, code lost:
        return;
     */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x004d A[SYNTHETIC, Splitter:B:27:0x004d] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void a(java.util.List<com.ironsource.zb> r5, java.lang.String r6) {
        /*
            r4 = this;
            monitor-enter(r4)
            if (r5 == 0) goto L_0x0068
            boolean r0 = r5.isEmpty()     // Catch:{ all -> 0x003a }
            if (r0 == 0) goto L_0x000a
            goto L_0x0068
        L_0x000a:
            r0 = 1
            r1 = 0
            android.database.sqlite.SQLiteDatabase r0 = r4.a((boolean) r0)     // Catch:{ all -> 0x003c }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ all -> 0x002e }
        L_0x0014:
            boolean r2 = r5.hasNext()     // Catch:{ all -> 0x002e }
            if (r2 == 0) goto L_0x0031
            java.lang.Object r2 = r5.next()     // Catch:{ all -> 0x002e }
            com.ironsource.zb r2 = (com.ironsource.zb) r2     // Catch:{ all -> 0x002e }
            android.content.ContentValues r2 = r4.a((com.ironsource.zb) r2, (java.lang.String) r6)     // Catch:{ all -> 0x002e }
            if (r0 == 0) goto L_0x0014
            if (r2 == 0) goto L_0x0014
            java.lang.String r3 = "events"
            r0.insert(r3, r1, r2)     // Catch:{ all -> 0x002e }
            goto L_0x0014
        L_0x002e:
            r5 = move-exception
            r1 = r0
            goto L_0x003d
        L_0x0031:
            if (r0 == 0) goto L_0x0057
            boolean r5 = r0.isOpen()     // Catch:{ all -> 0x003a }
            if (r5 == 0) goto L_0x0057
            goto L_0x0054
        L_0x003a:
            r5 = move-exception
            goto L_0x0066
        L_0x003c:
            r5 = move-exception
        L_0x003d:
            com.ironsource.q9 r6 = com.ironsource.q9.d()     // Catch:{ all -> 0x0059 }
            r6.a((java.lang.Throwable) r5)     // Catch:{ all -> 0x0059 }
            java.lang.String r6 = "IronSource"
            java.lang.String r0 = "Exception while saving events: "
            android.util.Log.e(r6, r0, r5)     // Catch:{ all -> 0x0059 }
            if (r1 == 0) goto L_0x0057
            boolean r5 = r1.isOpen()     // Catch:{ all -> 0x003a }
            if (r5 == 0) goto L_0x0057
            r0 = r1
        L_0x0054:
            r0.close()     // Catch:{ all -> 0x003a }
        L_0x0057:
            monitor-exit(r4)
            return
        L_0x0059:
            r5 = move-exception
            if (r1 == 0) goto L_0x0065
            boolean r6 = r1.isOpen()     // Catch:{ all -> 0x003a }
            if (r6 == 0) goto L_0x0065
            r1.close()     // Catch:{ all -> 0x003a }
        L_0x0065:
            throw r5     // Catch:{ all -> 0x003a }
        L_0x0066:
            monitor-exit(r4)
            throw r5
        L_0x0068:
            monitor-exit(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.fa.a(java.util.List, java.lang.String):void");
    }
}
