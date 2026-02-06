package com.mbridge.msdk.foundation.db;

import com.mbridge.msdk.out.Campaign;

public class h extends a<Campaign> {
    private static final String a = "com.mbridge.msdk.foundation.db.h";

    /* renamed from: b  reason: collision with root package name */
    private static h f5537b;

    private h(f fVar) {
        super(fVar);
    }

    public static h a(f fVar) {
        if (f5537b == null) {
            synchronized (h.class) {
                try {
                    if (f5537b == null) {
                        f5537b = new h(fVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f5537b;
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:8:0x0031 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized void c(java.lang.String r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            android.database.sqlite.SQLiteDatabase r0 = r4.getWritableDatabase()     // Catch:{ all -> 0x0031 }
            if (r0 != 0) goto L_0x0009
            monitor-exit(r4)
            return
        L_0x0009:
            android.content.ContentValues r0 = new android.content.ContentValues     // Catch:{ all -> 0x0031 }
            r0.<init>()     // Catch:{ all -> 0x0031 }
            java.lang.String r1 = "first_insert_timestamp"
            r2 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0031 }
            r0.put(r1, r3)     // Catch:{ all -> 0x0031 }
            java.lang.String r1 = "play_time"
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0031 }
            r0.put(r1, r2)     // Catch:{ all -> 0x0031 }
            java.lang.String r1 = "unit_id = ?"
            android.database.sqlite.SQLiteDatabase r2 = r4.getWritableDatabase()     // Catch:{ all -> 0x0031 }
            java.lang.String r3 = "dailyplaycap"
            java.lang.String[] r5 = new java.lang.String[]{r5}     // Catch:{ all -> 0x0031 }
            r2.update(r3, r0, r1, r5)     // Catch:{ all -> 0x0031 }
            goto L_0x0038
        L_0x0031:
            java.lang.String r5 = a     // Catch:{ all -> 0x003a }
            java.lang.String r0 = "resetTimeAndTimestamp error"
            com.mbridge.msdk.foundation.tools.o0.c(r5, r0)     // Catch:{ all -> 0x003a }
        L_0x0038:
            monitor-exit(r4)
            return
        L_0x003a:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.h.c(java.lang.String):void");
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.String, android.database.Cursor] */
    /* JADX WARNING: type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARNING: type inference failed for: r1v3 */
    /* JADX WARNING: type inference failed for: r1v5 */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00a8, code lost:
        if (r1 != 0) goto L_0x00b0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00ae, code lost:
        if (r1 == 0) goto L_0x00b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x00ba */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void b(java.lang.String r16) {
        /*
            r15 = this;
            monitor-enter(r15)
            r1 = 0
            android.database.sqlite.SQLiteDatabase r0 = r15.getWritableDatabase()     // Catch:{ Exception -> 0x005b }
            if (r0 != 0) goto L_0x000a
            monitor-exit(r15)
            return
        L_0x000a:
            android.content.ContentValues r0 = new android.content.ContentValues     // Catch:{ Exception -> 0x005b }
            r0.<init>()     // Catch:{ Exception -> 0x005b }
            long r2 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x005b }
            boolean r4 = r15.a((java.lang.String) r16)     // Catch:{ Exception -> 0x005b }
            r5 = 1
            if (r4 == 0) goto L_0x0086
            java.lang.String r4 = "SELECT * FROM dailyplaycap where unit_id = ?"
            android.database.sqlite.SQLiteDatabase r7 = r15.getReadableDatabase()     // Catch:{ Exception -> 0x005b }
            java.lang.String[] r8 = new java.lang.String[]{r16}     // Catch:{ Exception -> 0x005b }
            android.database.Cursor r1 = r7.rawQuery(r4, r8)     // Catch:{ Exception -> 0x005b }
            r7 = 0
            if (r1 == 0) goto L_0x005d
            int r4 = r1.getCount()     // Catch:{ Exception -> 0x005b }
            if (r4 <= 0) goto L_0x005d
            r1.moveToFirst()     // Catch:{ Exception -> 0x005b }
            java.lang.String r4 = "first_insert_timestamp"
            int r4 = r1.getColumnIndex(r4)     // Catch:{ Exception -> 0x005b }
            long r9 = r1.getLong(r4)     // Catch:{ Exception -> 0x005b }
            java.lang.String r4 = "play_time"
            int r4 = r1.getColumnIndex(r4)     // Catch:{ Exception -> 0x005b }
            int r4 = r1.getInt(r4)     // Catch:{ Exception -> 0x005b }
            long r11 = (long) r4     // Catch:{ Exception -> 0x005b }
            r13 = 86400000(0x5265c00, double:4.2687272E-316)
            long r13 = r2 - r13
            int r4 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r4 <= 0) goto L_0x005f
            r15.c(r16)     // Catch:{ Exception -> 0x005b }
            r11 = r7
            goto L_0x005f
        L_0x0059:
            r0 = move-exception
            goto L_0x00b5
        L_0x005b:
            r0 = move-exception
            goto L_0x00ab
        L_0x005d:
            r9 = r7
            r11 = r9
        L_0x005f:
            int r4 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r4 != 0) goto L_0x006c
            java.lang.String r4 = "first_insert_timestamp"
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch:{ Exception -> 0x005b }
            r0.put(r4, r2)     // Catch:{ Exception -> 0x005b }
        L_0x006c:
            java.lang.String r2 = "play_time"
            long r11 = r11 + r5
            java.lang.Long r3 = java.lang.Long.valueOf(r11)     // Catch:{ Exception -> 0x005b }
            r0.put(r2, r3)     // Catch:{ Exception -> 0x005b }
            java.lang.String r2 = "unit_id = ?"
            android.database.sqlite.SQLiteDatabase r3 = r15.getWritableDatabase()     // Catch:{ Exception -> 0x005b }
            java.lang.String r4 = "dailyplaycap"
            java.lang.String[] r5 = new java.lang.String[]{r16}     // Catch:{ Exception -> 0x005b }
            r3.update(r4, r0, r2, r5)     // Catch:{ Exception -> 0x005b }
            goto L_0x00a8
        L_0x0086:
            java.lang.String r4 = "first_insert_timestamp"
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch:{ Exception -> 0x005b }
            r0.put(r4, r2)     // Catch:{ Exception -> 0x005b }
            java.lang.String r2 = "play_time"
            java.lang.Long r3 = java.lang.Long.valueOf(r5)     // Catch:{ Exception -> 0x005b }
            r0.put(r2, r3)     // Catch:{ Exception -> 0x005b }
            java.lang.String r2 = "unit_id"
            r3 = r16
            r0.put(r2, r3)     // Catch:{ Exception -> 0x005b }
            android.database.sqlite.SQLiteDatabase r2 = r15.getWritableDatabase()     // Catch:{ Exception -> 0x005b }
            java.lang.String r3 = "dailyplaycap"
            r2.insert(r3, r1, r0)     // Catch:{ Exception -> 0x005b }
        L_0x00a8:
            if (r1 == 0) goto L_0x00b3
            goto L_0x00b0
        L_0x00ab:
            r0.printStackTrace()     // Catch:{ all -> 0x0059 }
            if (r1 == 0) goto L_0x00b3
        L_0x00b0:
            r1.close()     // Catch:{ all -> 0x00b3 }
        L_0x00b3:
            monitor-exit(r15)
            return
        L_0x00b5:
            if (r1 == 0) goto L_0x00ba
            r1.close()     // Catch:{ all -> 0x00ba }
        L_0x00ba:
            throw r0     // Catch:{ all -> 0x00bb }
        L_0x00bb:
            r0 = move-exception
            r1 = r0
            monitor-exit(r15)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.h.b(java.lang.String):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0024, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean a(java.lang.String r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            r0 = 0
            java.lang.String r1 = "SELECT play_time FROM dailyplaycap WHERE unit_id= ?"
            android.database.sqlite.SQLiteDatabase r2 = r3.getReadableDatabase()     // Catch:{ all -> 0x0025 }
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch:{ all -> 0x0025 }
            android.database.Cursor r4 = r2.rawQuery(r1, r4)     // Catch:{ all -> 0x0025 }
            if (r4 == 0) goto L_0x001e
            int r1 = r4.getCount()     // Catch:{ all -> 0x0025 }
            if (r1 <= 0) goto L_0x001e
            r4.close()     // Catch:{ all -> 0x0025 }
            monitor-exit(r3)
            r4 = 1
            return r4
        L_0x001e:
            if (r4 == 0) goto L_0x0023
            r4.close()     // Catch:{ all -> 0x0025 }
        L_0x0023:
            monitor-exit(r3)
            return r0
        L_0x0025:
            monitor-exit(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.h.a(java.lang.String):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0055, code lost:
        if (r1 != null) goto L_0x006b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0069, code lost:
        if (r1 == null) goto L_0x006e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        r1.close();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean a(java.lang.String r12, int r13) {
        /*
            r11 = this;
            java.lang.String r0 = "isOverCap is error"
            r1 = 0
            r2 = 0
            java.lang.String r3 = "SELECT * FROM dailyplaycap where unit_id = ?"
            android.database.sqlite.SQLiteDatabase r4 = r11.getReadableDatabase()     // Catch:{ all -> 0x004b }
            java.lang.String[] r5 = new java.lang.String[]{r12}     // Catch:{ all -> 0x004b }
            android.database.Cursor r1 = r4.rawQuery(r3, r5)     // Catch:{ all -> 0x004b }
            if (r1 == 0) goto L_0x0055
            int r3 = r1.getCount()     // Catch:{ all -> 0x004b }
            if (r3 <= 0) goto L_0x0055
            boolean r3 = r1.moveToFirst()     // Catch:{ all -> 0x004b }
            if (r3 == 0) goto L_0x0055
            java.lang.String r3 = "first_insert_timestamp"
            int r3 = r1.getColumnIndex(r3)     // Catch:{ all -> 0x004b }
            long r3 = r1.getLong(r3)     // Catch:{ all -> 0x004b }
            java.lang.String r5 = "play_time"
            int r5 = r1.getColumnIndex(r5)     // Catch:{ all -> 0x004b }
            int r5 = r1.getInt(r5)     // Catch:{ all -> 0x004b }
            long r5 = (long) r5     // Catch:{ all -> 0x004b }
            r7 = 0
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 == 0) goto L_0x0055
            long r7 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x004b }
            r9 = 86400000(0x5265c00, double:4.2687272E-316)
            long r7 = r7 - r9
            int r3 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x004d
            r11.c(r12)     // Catch:{ all -> 0x004b }
            goto L_0x0055
        L_0x004b:
            r12 = move-exception
            goto L_0x0058
        L_0x004d:
            if (r13 <= 0) goto L_0x0055
            long r12 = (long) r13
            int r12 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r12 < 0) goto L_0x0055
            r2 = 1
        L_0x0055:
            if (r1 == 0) goto L_0x006e
            goto L_0x006b
        L_0x0058:
            java.lang.String r13 = a     // Catch:{ all -> 0x006f }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x006f }
            r3.<init>(r0)     // Catch:{ all -> 0x006f }
            r3.append(r12)     // Catch:{ all -> 0x006f }
            java.lang.String r12 = r3.toString()     // Catch:{ all -> 0x006f }
            com.mbridge.msdk.foundation.tools.o0.c(r13, r12)     // Catch:{ all -> 0x006f }
            if (r1 == 0) goto L_0x006e
        L_0x006b:
            r1.close()     // Catch:{ all -> 0x006e }
        L_0x006e:
            return r2
        L_0x006f:
            r12 = move-exception
            if (r1 == 0) goto L_0x0075
            r1.close()     // Catch:{ all -> 0x0075 }
        L_0x0075:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.h.a(java.lang.String, int):boolean");
    }
}
