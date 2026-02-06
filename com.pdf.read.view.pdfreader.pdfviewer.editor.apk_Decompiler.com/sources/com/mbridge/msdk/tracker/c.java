package com.mbridge.msdk.tracker;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

class c {
    private final b a;

    /* renamed from: b  reason: collision with root package name */
    private final String f6004b;
    private final Object c = new Object();

    public c(b bVar, String str) {
        this.a = bVar;
        this.f6004b = str;
    }

    private static boolean c(SQLiteDatabase sQLiteDatabase) {
        return sQLiteDatabase == null || !sQLiteDatabase.isOpen() || sQLiteDatabase.isReadOnly();
    }

    private static void d(SQLiteDatabase sQLiteDatabase) {
        if (!y.b((Object) sQLiteDatabase)) {
            try {
                sQLiteDatabase.setTransactionSuccessful();
            } catch (Exception e) {
                if (a.a) {
                    Log.e("TrackManager", "transactionSuccess: ", e);
                }
            }
        }
    }

    public long a(i iVar) {
        SQLiteDatabase sQLiteDatabase;
        synchronized (this.c) {
            long j = -1;
            if (y.b((Object) this.a)) {
                return -1;
            }
            try {
                sQLiteDatabase = this.a.getWritableDatabase();
            } catch (Exception e) {
                if (a.a) {
                    Log.e("TrackManager", "insert getWritableDatabase: " + e.getMessage());
                }
                sQLiteDatabase = null;
            } catch (Throwable th) {
                b(sQLiteDatabase);
                throw th;
            }
            if (c(sQLiteDatabase)) {
                return -1;
            }
            try {
                a(sQLiteDatabase);
                ContentValues contentValues = new ContentValues(16);
                e a2 = iVar.a();
                contentValues.put("name", a2.b());
                contentValues.put("type", Integer.valueOf(a2.h()));
                contentValues.put("time_stamp", Long.valueOf(a2.g()));
                contentValues.put("properties", a2.d().toString());
                contentValues.put("priority", Integer.valueOf(a2.c()));
                contentValues.put("state", Integer.valueOf(iVar.e()));
                contentValues.put("report_count", Integer.valueOf(iVar.c()));
                contentValues.put("uuid", a2.i());
                contentValues.put("ignore_max_timeout", Integer.valueOf(a2.k() ^ true ? 1 : 0));
                contentValues.put("ignore_max_retry_times", Integer.valueOf(a2.j() ^ true ? 1 : 0));
                contentValues.put("invalid_time", Long.valueOf(iVar.b()));
                j = sQLiteDatabase.insert(this.f6004b, (String) null, contentValues);
                d(sQLiteDatabase);
                b(sQLiteDatabase);
            } catch (Exception e2) {
                if (a.a) {
                    Log.e("TrackManager", "insert: " + e2.getMessage());
                }
                b(sQLiteDatabase);
                return j;
            }
        }
    }

    public int b() {
        SQLiteDatabase sQLiteDatabase;
        synchronized (this.c) {
            int i = 0;
            if (y.b((Object) this.a)) {
                return 0;
            }
            try {
                sQLiteDatabase = this.a.getWritableDatabase();
            } catch (Exception e) {
                if (a.a) {
                    Log.e("TrackManager", "getAvailableCount getWritableDatabase: " + e.getMessage());
                }
                sQLiteDatabase = null;
            } catch (Throwable th) {
                b(sQLiteDatabase);
                y.a((Cursor) null);
                throw th;
            }
            if (c(sQLiteDatabase)) {
                return 0;
            }
            try {
                a(sQLiteDatabase);
                Cursor query = sQLiteDatabase.query(this.f6004b, (String[]) null, "state = ? OR state = ?", new String[]{String.valueOf(3), String.valueOf(0)}, (String) null, (String) null, (String) null, (String) null);
                if (query != null && query.moveToNext()) {
                    i = Math.max(query.getCount(), 0);
                }
                d(sQLiteDatabase);
                b(sQLiteDatabase);
                y.a(query);
            } catch (Exception e2) {
                if (a.a) {
                    Log.e("TrackManager", "getAvailableCount: " + e2.getMessage());
                }
                b(sQLiteDatabase);
                y.a((Cursor) null);
                return i;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00a7, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(java.util.List<com.mbridge.msdk.tracker.i> r7) {
        /*
            r6 = this;
            java.lang.String r0 = "updateReportStateSuccess getWritableDatabase: "
            java.lang.Object r1 = r6.c
            monitor-enter(r1)
            com.mbridge.msdk.tracker.b r2 = r6.a     // Catch:{ all -> 0x001c }
            boolean r2 = com.mbridge.msdk.tracker.y.b((java.lang.Object) r2)     // Catch:{ all -> 0x001c }
            if (r2 != 0) goto L_0x00a6
            boolean r2 = com.mbridge.msdk.tracker.y.b((java.util.List<?>) r7)     // Catch:{ all -> 0x001c }
            if (r2 == 0) goto L_0x0015
            goto L_0x00a6
        L_0x0015:
            com.mbridge.msdk.tracker.b r2 = r6.a     // Catch:{ Exception -> 0x001f }
            android.database.sqlite.SQLiteDatabase r0 = r2.getWritableDatabase()     // Catch:{ Exception -> 0x001f }
            goto L_0x003a
        L_0x001c:
            r7 = move-exception
            goto L_0x00a8
        L_0x001f:
            r2 = move-exception
            boolean r3 = com.mbridge.msdk.tracker.a.a     // Catch:{ all -> 0x001c }
            if (r3 == 0) goto L_0x0039
            java.lang.String r3 = "TrackManager"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x001c }
            r4.<init>(r0)     // Catch:{ all -> 0x001c }
            java.lang.String r0 = r2.getMessage()     // Catch:{ all -> 0x001c }
            r4.append(r0)     // Catch:{ all -> 0x001c }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x001c }
            android.util.Log.e(r3, r0)     // Catch:{ all -> 0x001c }
        L_0x0039:
            r0 = 0
        L_0x003a:
            boolean r2 = c((android.database.sqlite.SQLiteDatabase) r0)     // Catch:{ all -> 0x001c }
            if (r2 == 0) goto L_0x0042
            monitor-exit(r1)     // Catch:{ all -> 0x001c }
            return
        L_0x0042:
            a((android.database.sqlite.SQLiteDatabase) r0)     // Catch:{ Exception -> 0x0076 }
            java.util.Iterator r7 = r7.iterator()     // Catch:{ Exception -> 0x0076 }
        L_0x0049:
            boolean r2 = r7.hasNext()     // Catch:{ Exception -> 0x0076 }
            if (r2 == 0) goto L_0x0078
            java.lang.Object r2 = r7.next()     // Catch:{ Exception -> 0x0076 }
            com.mbridge.msdk.tracker.i r2 = (com.mbridge.msdk.tracker.i) r2     // Catch:{ Exception -> 0x0076 }
            android.content.ContentValues r3 = new android.content.ContentValues     // Catch:{ Exception -> 0x0076 }
            r3.<init>()     // Catch:{ Exception -> 0x0076 }
            java.lang.String r4 = "state"
            r5 = 2
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ Exception -> 0x0076 }
            r3.put(r4, r5)     // Catch:{ Exception -> 0x0076 }
            java.lang.String r4 = "uuid = ?"
            java.lang.String r2 = r2.f()     // Catch:{ Exception -> 0x0076 }
            java.lang.String[] r2 = new java.lang.String[]{r2}     // Catch:{ Exception -> 0x0076 }
            java.lang.String r5 = r6.f6004b     // Catch:{ Exception -> 0x0076 }
            r0.update(r5, r3, r4, r2)     // Catch:{ Exception -> 0x0076 }
            goto L_0x0049
        L_0x0074:
            r7 = move-exception
            goto L_0x00a2
        L_0x0076:
            r7 = move-exception
            goto L_0x007f
        L_0x0078:
            d(r0)     // Catch:{ Exception -> 0x0076 }
            b((android.database.sqlite.SQLiteDatabase) r0)     // Catch:{ all -> 0x001c }
            goto L_0x00a0
        L_0x007f:
            boolean r2 = com.mbridge.msdk.tracker.a.a     // Catch:{ all -> 0x0074 }
            if (r2 == 0) goto L_0x009d
            java.lang.String r2 = "TrackManager"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0074 }
            r3.<init>()     // Catch:{ all -> 0x0074 }
            java.lang.String r4 = "updateReportStateSuccess: "
            r3.append(r4)     // Catch:{ all -> 0x0074 }
            java.lang.String r7 = r7.getMessage()     // Catch:{ all -> 0x0074 }
            r3.append(r7)     // Catch:{ all -> 0x0074 }
            java.lang.String r7 = r3.toString()     // Catch:{ all -> 0x0074 }
            android.util.Log.e(r2, r7)     // Catch:{ all -> 0x0074 }
        L_0x009d:
            b((android.database.sqlite.SQLiteDatabase) r0)     // Catch:{ all -> 0x001c }
        L_0x00a0:
            monitor-exit(r1)     // Catch:{ all -> 0x001c }
            return
        L_0x00a2:
            b((android.database.sqlite.SQLiteDatabase) r0)     // Catch:{ all -> 0x001c }
            throw r7     // Catch:{ all -> 0x001c }
        L_0x00a6:
            monitor-exit(r1)     // Catch:{ all -> 0x001c }
            return
        L_0x00a8:
            monitor-exit(r1)     // Catch:{ all -> 0x001c }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.tracker.c.c(java.util.List):void");
    }

    public void c() {
        SQLiteDatabase sQLiteDatabase;
        synchronized (this.c) {
            if (!y.b((Object) this.a)) {
                try {
                    sQLiteDatabase = this.a.getWritableDatabase();
                } catch (Exception e) {
                    if (a.a) {
                        Log.e("TrackManager", "updateReportStateForReporting getWritableDatabase: " + e.getMessage());
                    }
                    sQLiteDatabase = null;
                } catch (Throwable th) {
                    b(sQLiteDatabase);
                    throw th;
                }
                if (!c(sQLiteDatabase)) {
                    try {
                        a(sQLiteDatabase);
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("state", 3);
                        contentValues.put("report_error_message", "update from reporting");
                        sQLiteDatabase.update(this.f6004b, contentValues, "state = ?", new String[]{String.valueOf(1)});
                        d(sQLiteDatabase);
                        b(sQLiteDatabase);
                    } catch (Exception e2) {
                        if (a.a) {
                            Log.e("TrackManager", "updateReportStateForReporting: " + e2.getMessage());
                        }
                        b(sQLiteDatabase);
                    }
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00a7, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(java.util.List<com.mbridge.msdk.tracker.i> r7) {
        /*
            r6 = this;
            java.lang.String r0 = "updateReportStateReporting getWritableDatabase: "
            java.lang.Object r1 = r6.c
            monitor-enter(r1)
            com.mbridge.msdk.tracker.b r2 = r6.a     // Catch:{ all -> 0x001c }
            boolean r2 = com.mbridge.msdk.tracker.y.b((java.lang.Object) r2)     // Catch:{ all -> 0x001c }
            if (r2 != 0) goto L_0x00a6
            boolean r2 = com.mbridge.msdk.tracker.y.b((java.util.List<?>) r7)     // Catch:{ all -> 0x001c }
            if (r2 == 0) goto L_0x0015
            goto L_0x00a6
        L_0x0015:
            com.mbridge.msdk.tracker.b r2 = r6.a     // Catch:{ Exception -> 0x001f }
            android.database.sqlite.SQLiteDatabase r0 = r2.getWritableDatabase()     // Catch:{ Exception -> 0x001f }
            goto L_0x003a
        L_0x001c:
            r7 = move-exception
            goto L_0x00a8
        L_0x001f:
            r2 = move-exception
            boolean r3 = com.mbridge.msdk.tracker.a.a     // Catch:{ all -> 0x001c }
            if (r3 == 0) goto L_0x0039
            java.lang.String r3 = "TrackManager"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x001c }
            r4.<init>(r0)     // Catch:{ all -> 0x001c }
            java.lang.String r0 = r2.getMessage()     // Catch:{ all -> 0x001c }
            r4.append(r0)     // Catch:{ all -> 0x001c }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x001c }
            android.util.Log.e(r3, r0)     // Catch:{ all -> 0x001c }
        L_0x0039:
            r0 = 0
        L_0x003a:
            boolean r2 = c((android.database.sqlite.SQLiteDatabase) r0)     // Catch:{ all -> 0x001c }
            if (r2 == 0) goto L_0x0042
            monitor-exit(r1)     // Catch:{ all -> 0x001c }
            return
        L_0x0042:
            a((android.database.sqlite.SQLiteDatabase) r0)     // Catch:{ Exception -> 0x0076 }
            java.util.Iterator r7 = r7.iterator()     // Catch:{ Exception -> 0x0076 }
        L_0x0049:
            boolean r2 = r7.hasNext()     // Catch:{ Exception -> 0x0076 }
            if (r2 == 0) goto L_0x0078
            java.lang.Object r2 = r7.next()     // Catch:{ Exception -> 0x0076 }
            com.mbridge.msdk.tracker.i r2 = (com.mbridge.msdk.tracker.i) r2     // Catch:{ Exception -> 0x0076 }
            android.content.ContentValues r3 = new android.content.ContentValues     // Catch:{ Exception -> 0x0076 }
            r3.<init>()     // Catch:{ Exception -> 0x0076 }
            java.lang.String r4 = "state"
            r5 = 1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ Exception -> 0x0076 }
            r3.put(r4, r5)     // Catch:{ Exception -> 0x0076 }
            java.lang.String r4 = "uuid = ?"
            java.lang.String r2 = r2.f()     // Catch:{ Exception -> 0x0076 }
            java.lang.String[] r2 = new java.lang.String[]{r2}     // Catch:{ Exception -> 0x0076 }
            java.lang.String r5 = r6.f6004b     // Catch:{ Exception -> 0x0076 }
            r0.update(r5, r3, r4, r2)     // Catch:{ Exception -> 0x0076 }
            goto L_0x0049
        L_0x0074:
            r7 = move-exception
            goto L_0x00a2
        L_0x0076:
            r7 = move-exception
            goto L_0x007f
        L_0x0078:
            d(r0)     // Catch:{ Exception -> 0x0076 }
            b((android.database.sqlite.SQLiteDatabase) r0)     // Catch:{ all -> 0x001c }
            goto L_0x00a0
        L_0x007f:
            boolean r2 = com.mbridge.msdk.tracker.a.a     // Catch:{ all -> 0x0074 }
            if (r2 == 0) goto L_0x009d
            java.lang.String r2 = "TrackManager"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0074 }
            r3.<init>()     // Catch:{ all -> 0x0074 }
            java.lang.String r4 = "updateReportStateReporting: "
            r3.append(r4)     // Catch:{ all -> 0x0074 }
            java.lang.String r7 = r7.getMessage()     // Catch:{ all -> 0x0074 }
            r3.append(r7)     // Catch:{ all -> 0x0074 }
            java.lang.String r7 = r3.toString()     // Catch:{ all -> 0x0074 }
            android.util.Log.e(r2, r7)     // Catch:{ all -> 0x0074 }
        L_0x009d:
            b((android.database.sqlite.SQLiteDatabase) r0)     // Catch:{ all -> 0x001c }
        L_0x00a0:
            monitor-exit(r1)     // Catch:{ all -> 0x001c }
            return
        L_0x00a2:
            b((android.database.sqlite.SQLiteDatabase) r0)     // Catch:{ all -> 0x001c }
            throw r7     // Catch:{ all -> 0x001c }
        L_0x00a6:
            monitor-exit(r1)     // Catch:{ all -> 0x001c }
            return
        L_0x00a8:
            monitor-exit(r1)     // Catch:{ all -> 0x001c }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.tracker.c.b(java.util.List):void");
    }

    /* JADX WARNING: type inference failed for: r5v2, types: [java.util.List<com.mbridge.msdk.tracker.i>] */
    /* JADX WARNING: type inference failed for: r5v4 */
    /* JADX WARNING: type inference failed for: r5v8, types: [java.util.List] */
    /* JADX WARNING: type inference failed for: r5v11 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0087 A[Catch:{ all -> 0x007e }] */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<com.mbridge.msdk.tracker.i> a(int r18) {
        /*
            r17 = this;
            r1 = r17
            java.lang.String r2 = "getAvailable: "
            java.lang.String r3 = "getAvailable getWritableDatabase: "
            java.lang.Object r4 = r1.c
            monitor-enter(r4)
            com.mbridge.msdk.tracker.b r0 = r1.a     // Catch:{ all -> 0x0014 }
            boolean r0 = com.mbridge.msdk.tracker.y.b((java.lang.Object) r0)     // Catch:{ all -> 0x0014 }
            r5 = 0
            if (r0 == 0) goto L_0x0017
            monitor-exit(r4)     // Catch:{ all -> 0x0014 }
            return r5
        L_0x0014:
            r0 = move-exception
            goto L_0x00ac
        L_0x0017:
            com.mbridge.msdk.tracker.b r0 = r1.a     // Catch:{ Exception -> 0x001f }
            android.database.sqlite.SQLiteDatabase r0 = r0.getWritableDatabase()     // Catch:{ Exception -> 0x001f }
            r3 = r0
            goto L_0x003a
        L_0x001f:
            r0 = move-exception
            boolean r6 = com.mbridge.msdk.tracker.a.a     // Catch:{ all -> 0x0014 }
            if (r6 == 0) goto L_0x0039
            java.lang.String r6 = "TrackManager"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x0014 }
            r7.<init>(r3)     // Catch:{ all -> 0x0014 }
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x0014 }
            r7.append(r0)     // Catch:{ all -> 0x0014 }
            java.lang.String r0 = r7.toString()     // Catch:{ all -> 0x0014 }
            android.util.Log.e(r6, r0)     // Catch:{ all -> 0x0014 }
        L_0x0039:
            r3 = r5
        L_0x003a:
            boolean r0 = c((android.database.sqlite.SQLiteDatabase) r3)     // Catch:{ all -> 0x0014 }
            if (r0 == 0) goto L_0x0042
            monitor-exit(r4)     // Catch:{ all -> 0x0014 }
            return r5
        L_0x0042:
            a((android.database.sqlite.SQLiteDatabase) r3)     // Catch:{ Exception -> 0x0080 }
            java.lang.String r10 = "state = ? OR state = ?"
            r0 = 0
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ Exception -> 0x0080 }
            r6 = 3
            java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch:{ Exception -> 0x0080 }
            java.lang.String[] r11 = new java.lang.String[]{r0, r6}     // Catch:{ Exception -> 0x0080 }
            java.lang.String r14 = "priority DESC"
            java.lang.String r8 = r1.f6004b     // Catch:{ Exception -> 0x0080 }
            java.lang.String r15 = java.lang.String.valueOf(r18)     // Catch:{ Exception -> 0x0080 }
            r9 = 0
            r12 = 0
            r13 = 0
            r7 = r3
            android.database.Cursor r6 = r7.query(r8, r9, r10, r11, r12, r13, r14, r15)     // Catch:{ Exception -> 0x0080 }
            java.util.List r5 = com.mbridge.msdk.tracker.y.b((android.database.Cursor) r6)     // Catch:{ Exception -> 0x0076, all -> 0x0073 }
            d(r3)     // Catch:{ Exception -> 0x0076, all -> 0x0073 }
            b((android.database.sqlite.SQLiteDatabase) r3)     // Catch:{ all -> 0x0014 }
            com.mbridge.msdk.tracker.y.a((android.database.Cursor) r6)     // Catch:{ all -> 0x0014 }
            goto L_0x00a3
        L_0x0073:
            r0 = move-exception
            r5 = r6
            goto L_0x00a5
        L_0x0076:
            r0 = move-exception
            r16 = r6
            r6 = r0
            r0 = r5
            r5 = r16
            goto L_0x0083
        L_0x007e:
            r0 = move-exception
            goto L_0x00a5
        L_0x0080:
            r0 = move-exception
            r6 = r0
            r0 = r5
        L_0x0083:
            boolean r7 = com.mbridge.msdk.tracker.a.a     // Catch:{ all -> 0x007e }
            if (r7 == 0) goto L_0x009c
            java.lang.String r7 = "TrackManager"
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x007e }
            r8.<init>(r2)     // Catch:{ all -> 0x007e }
            java.lang.String r2 = r6.getMessage()     // Catch:{ all -> 0x007e }
            r8.append(r2)     // Catch:{ all -> 0x007e }
            java.lang.String r2 = r8.toString()     // Catch:{ all -> 0x007e }
            android.util.Log.e(r7, r2)     // Catch:{ all -> 0x007e }
        L_0x009c:
            b((android.database.sqlite.SQLiteDatabase) r3)     // Catch:{ all -> 0x0014 }
            com.mbridge.msdk.tracker.y.a((android.database.Cursor) r5)     // Catch:{ all -> 0x0014 }
            r5 = r0
        L_0x00a3:
            monitor-exit(r4)     // Catch:{ all -> 0x0014 }
            return r5
        L_0x00a5:
            b((android.database.sqlite.SQLiteDatabase) r3)     // Catch:{ all -> 0x0014 }
            com.mbridge.msdk.tracker.y.a((android.database.Cursor) r5)     // Catch:{ all -> 0x0014 }
            throw r0     // Catch:{ all -> 0x0014 }
        L_0x00ac:
            monitor-exit(r4)     // Catch:{ all -> 0x0014 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.tracker.c.a(int):java.util.List");
    }

    private static void b(SQLiteDatabase sQLiteDatabase) {
        if (!y.b((Object) sQLiteDatabase) && sQLiteDatabase.inTransaction()) {
            try {
                sQLiteDatabase.endTransaction();
            } catch (Exception e) {
                if (a.a) {
                    Log.e("TrackManager", "endTransaction: ", e);
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00c7, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(java.util.List<com.mbridge.msdk.tracker.i> r7) {
        /*
            r6 = this;
            java.lang.String r0 = "updateReportStateFailed getWritableDatabase: "
            java.lang.Object r1 = r6.c
            monitor-enter(r1)
            com.mbridge.msdk.tracker.b r2 = r6.a     // Catch:{ all -> 0x001c }
            boolean r2 = com.mbridge.msdk.tracker.y.b((java.lang.Object) r2)     // Catch:{ all -> 0x001c }
            if (r2 != 0) goto L_0x00c6
            boolean r2 = com.mbridge.msdk.tracker.y.b((java.util.List<?>) r7)     // Catch:{ all -> 0x001c }
            if (r2 == 0) goto L_0x0015
            goto L_0x00c6
        L_0x0015:
            com.mbridge.msdk.tracker.b r2 = r6.a     // Catch:{ Exception -> 0x001f }
            android.database.sqlite.SQLiteDatabase r0 = r2.getWritableDatabase()     // Catch:{ Exception -> 0x001f }
            goto L_0x003a
        L_0x001c:
            r7 = move-exception
            goto L_0x00c8
        L_0x001f:
            r2 = move-exception
            boolean r3 = com.mbridge.msdk.tracker.a.a     // Catch:{ all -> 0x001c }
            if (r3 == 0) goto L_0x0039
            java.lang.String r3 = "TrackManager"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x001c }
            r4.<init>(r0)     // Catch:{ all -> 0x001c }
            java.lang.String r0 = r2.getMessage()     // Catch:{ all -> 0x001c }
            r4.append(r0)     // Catch:{ all -> 0x001c }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x001c }
            android.util.Log.e(r3, r0)     // Catch:{ all -> 0x001c }
        L_0x0039:
            r0 = 0
        L_0x003a:
            boolean r2 = c((android.database.sqlite.SQLiteDatabase) r0)     // Catch:{ all -> 0x001c }
            if (r2 == 0) goto L_0x0042
            monitor-exit(r1)     // Catch:{ all -> 0x001c }
            return
        L_0x0042:
            a((android.database.sqlite.SQLiteDatabase) r0)     // Catch:{ Exception -> 0x0086 }
            java.util.Iterator r7 = r7.iterator()     // Catch:{ Exception -> 0x0086 }
        L_0x0049:
            boolean r2 = r7.hasNext()     // Catch:{ Exception -> 0x0086 }
            if (r2 == 0) goto L_0x0098
            java.lang.Object r2 = r7.next()     // Catch:{ Exception -> 0x0086 }
            com.mbridge.msdk.tracker.i r2 = (com.mbridge.msdk.tracker.i) r2     // Catch:{ Exception -> 0x0086 }
            android.content.ContentValues r3 = new android.content.ContentValues     // Catch:{ Exception -> 0x0086 }
            r3.<init>()     // Catch:{ Exception -> 0x0086 }
            java.lang.String r4 = "state"
            int r5 = r2.e()     // Catch:{ Exception -> 0x0086 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ Exception -> 0x0086 }
            r3.put(r4, r5)     // Catch:{ Exception -> 0x0086 }
            java.lang.String r4 = "report_count"
            int r5 = r2.c()     // Catch:{ Exception -> 0x0086 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ Exception -> 0x0086 }
            r3.put(r4, r5)     // Catch:{ Exception -> 0x0086 }
            java.lang.String r4 = r2.d()     // Catch:{ Exception -> 0x0086 }
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x0086 }
            if (r5 != 0) goto L_0x0088
            java.lang.String r5 = "report_error_message"
            r3.put(r5, r4)     // Catch:{ Exception -> 0x0086 }
            goto L_0x0088
        L_0x0084:
            r7 = move-exception
            goto L_0x00c2
        L_0x0086:
            r7 = move-exception
            goto L_0x009f
        L_0x0088:
            java.lang.String r4 = "uuid = ?"
            java.lang.String r2 = r2.f()     // Catch:{ Exception -> 0x0086 }
            java.lang.String[] r2 = new java.lang.String[]{r2}     // Catch:{ Exception -> 0x0086 }
            java.lang.String r5 = r6.f6004b     // Catch:{ Exception -> 0x0086 }
            r0.update(r5, r3, r4, r2)     // Catch:{ Exception -> 0x0086 }
            goto L_0x0049
        L_0x0098:
            d(r0)     // Catch:{ Exception -> 0x0086 }
            b((android.database.sqlite.SQLiteDatabase) r0)     // Catch:{ all -> 0x001c }
            goto L_0x00c0
        L_0x009f:
            boolean r2 = com.mbridge.msdk.tracker.a.a     // Catch:{ all -> 0x0084 }
            if (r2 == 0) goto L_0x00bd
            java.lang.String r2 = "TrackManager"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0084 }
            r3.<init>()     // Catch:{ all -> 0x0084 }
            java.lang.String r4 = "updateReportStateFailed: "
            r3.append(r4)     // Catch:{ all -> 0x0084 }
            java.lang.String r7 = r7.getMessage()     // Catch:{ all -> 0x0084 }
            r3.append(r7)     // Catch:{ all -> 0x0084 }
            java.lang.String r7 = r3.toString()     // Catch:{ all -> 0x0084 }
            android.util.Log.e(r2, r7)     // Catch:{ all -> 0x0084 }
        L_0x00bd:
            b((android.database.sqlite.SQLiteDatabase) r0)     // Catch:{ all -> 0x001c }
        L_0x00c0:
            monitor-exit(r1)     // Catch:{ all -> 0x001c }
            return
        L_0x00c2:
            b((android.database.sqlite.SQLiteDatabase) r0)     // Catch:{ all -> 0x001c }
            throw r7     // Catch:{ all -> 0x001c }
        L_0x00c6:
            monitor-exit(r1)     // Catch:{ all -> 0x001c }
            return
        L_0x00c8:
            monitor-exit(r1)     // Catch:{ all -> 0x001c }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.tracker.c.a(java.util.List):void");
    }

    public int a() {
        SQLiteDatabase sQLiteDatabase;
        synchronized (this.c) {
            int i = -1;
            if (y.b((Object) this.a)) {
                return -1;
            }
            try {
                sQLiteDatabase = this.a.getWritableDatabase();
            } catch (Exception e) {
                if (a.a) {
                    Log.e("TrackManager", "deleteInvalidEvents getWritableDatabase: " + e.getMessage());
                }
                sQLiteDatabase = null;
            } catch (Throwable th) {
                b(sQLiteDatabase);
                throw th;
            }
            if (c(sQLiteDatabase)) {
                return -1;
            }
            try {
                a(sQLiteDatabase);
                i = sQLiteDatabase.delete(this.f6004b, "state = ? OR state = ?", new String[]{String.valueOf(-1), String.valueOf(2)});
                d(sQLiteDatabase);
                b(sQLiteDatabase);
            } catch (Exception e2) {
                if (a.a) {
                    Log.e("TrackManager", "deleteInvalidEvents: " + e2.getMessage());
                }
                b(sQLiteDatabase);
                return i;
            }
        }
    }

    private static void a(SQLiteDatabase sQLiteDatabase) {
        if (!y.b((Object) sQLiteDatabase)) {
            try {
                sQLiteDatabase.beginTransaction();
            } catch (Exception e) {
                if (a.a) {
                    Log.e("TrackManager", "beginTransaction: ", e);
                }
            }
        }
    }
}
