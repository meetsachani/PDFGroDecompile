package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.mbridge.msdk.foundation.same.report.BatchReportMessage;
import com.mbridge.msdk.system.NoProGuard;
import com.mbridge.msdk.util.d;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;

public class BatchReportDao extends a<BatchReportMessage> implements Serializable, NoProGuard {
    private static volatile BatchReportDao instance;
    private final Object lock = new Object();

    public BatchReportDao(f fVar) {
        super(fVar);
    }

    public static BatchReportDao getInstance(f fVar) {
        if (instance == null) {
            synchronized (BatchReportDao.class) {
                try {
                    if (instance == null) {
                        instance = new BatchReportDao(fVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    public void addReportMessage(String str, int i) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        if (d.a(writableDatabase)) {
            try {
                synchronized (this.lock) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("report_message", str);
                    contentValues.put("time", Long.valueOf(System.currentTimeMillis()));
                    contentValues.put("uuid", UUID.randomUUID().toString().replace("-", ""));
                    contentValues.put("report_state", 0);
                    contentValues.put("type", Integer.valueOf(i));
                    writableDatabase.insert("batch_report", (String) null, contentValues);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void deleteBatchReportMessagesByTimestamp(long j) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        if (d.a(writableDatabase)) {
            try {
                synchronized (this.lock) {
                    writableDatabase.execSQL("delete from batch_report where time <= ?", new Object[]{Long.valueOf(j)});
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:20|(0)|33|34) */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0055, code lost:
        r10 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0056, code lost:
        r2 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0062, code lost:
        r10 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x008c, code lost:
        if (r2 != null) goto L_0x008e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        throw r10;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0067 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x0091 */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x008e A[SYNTHETIC, Splitter:B:31:0x008e] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.ArrayList<com.mbridge.msdk.foundation.same.report.BatchReportMessage> getBatchReportMessages(long r10, int r12) {
        /*
            r9 = this;
            android.database.sqlite.SQLiteDatabase r0 = r9.getWritableDatabase()
            boolean r1 = com.mbridge.msdk.util.d.a(r0)
            r2 = 0
            if (r1 != 0) goto L_0x000c
            return r2
        L_0x000c:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.Object r3 = r9.lock
            monitor-enter(r3)
            java.lang.String r4 = "SELECT * FROM batch_report WHERE time <= ? AND report_state = 0 AND type = ? ORDER BY time ASC "
            java.lang.String r5 = java.lang.String.valueOf(r10)     // Catch:{ Exception -> 0x0058 }
            java.lang.String r12 = java.lang.String.valueOf(r12)     // Catch:{ Exception -> 0x0058 }
            java.lang.String[] r12 = new java.lang.String[]{r5, r12}     // Catch:{ Exception -> 0x0058 }
            android.database.Cursor r12 = r0.rawQuery(r4, r12)     // Catch:{ Exception -> 0x0058 }
            if (r12 == 0) goto L_0x005a
        L_0x0028:
            boolean r4 = r12.moveToNext()     // Catch:{ Exception -> 0x0058, all -> 0x0055 }
            if (r4 == 0) goto L_0x005a
            com.mbridge.msdk.foundation.same.report.BatchReportMessage r4 = new com.mbridge.msdk.foundation.same.report.BatchReportMessage     // Catch:{ Exception -> 0x0058, all -> 0x0055 }
            java.lang.String r5 = "uuid"
            int r5 = r12.getColumnIndex(r5)     // Catch:{ Exception -> 0x0058, all -> 0x0055 }
            java.lang.String r5 = r12.getString(r5)     // Catch:{ Exception -> 0x0058, all -> 0x0055 }
            java.lang.String r6 = "report_message"
            int r6 = r12.getColumnIndex(r6)     // Catch:{ Exception -> 0x0058, all -> 0x0055 }
            java.lang.String r6 = r12.getString(r6)     // Catch:{ Exception -> 0x0058, all -> 0x0055 }
            java.lang.String r7 = "time"
            int r7 = r12.getColumnIndex(r7)     // Catch:{ Exception -> 0x0058, all -> 0x0055 }
            long r7 = r12.getLong(r7)     // Catch:{ Exception -> 0x0058, all -> 0x0055 }
            r4.<init>(r5, r6, r7)     // Catch:{ Exception -> 0x0058, all -> 0x0055 }
            r1.add(r4)     // Catch:{ Exception -> 0x0058, all -> 0x0055 }
            goto L_0x0028
        L_0x0055:
            r10 = move-exception
            r2 = r12
            goto L_0x008c
        L_0x0058:
            r12 = move-exception
            goto L_0x0064
        L_0x005a:
            if (r12 == 0) goto L_0x0067
            r12.close()     // Catch:{ Exception -> 0x0067 }
            goto L_0x0067
        L_0x0060:
            r10 = move-exception
            goto L_0x0092
        L_0x0062:
            r10 = move-exception
            goto L_0x008c
        L_0x0064:
            r12.printStackTrace()     // Catch:{ all -> 0x0062 }
        L_0x0067:
            android.content.ContentValues r12 = new android.content.ContentValues     // Catch:{ Exception -> 0x0086 }
            r12.<init>()     // Catch:{ Exception -> 0x0086 }
            java.lang.String r2 = "report_state"
            r4 = 1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x0086 }
            r12.put(r2, r4)     // Catch:{ Exception -> 0x0086 }
            java.lang.String r2 = "batch_report"
            java.lang.String r4 = "time <= ?"
            java.lang.String r10 = java.lang.String.valueOf(r10)     // Catch:{ Exception -> 0x0086 }
            java.lang.String[] r10 = new java.lang.String[]{r10}     // Catch:{ Exception -> 0x0086 }
            r0.update(r2, r12, r4, r10)     // Catch:{ Exception -> 0x0086 }
            goto L_0x008a
        L_0x0086:
            r10 = move-exception
            r10.printStackTrace()     // Catch:{ all -> 0x0060 }
        L_0x008a:
            monitor-exit(r3)     // Catch:{ all -> 0x0060 }
            return r1
        L_0x008c:
            if (r2 == 0) goto L_0x0091
            r2.close()     // Catch:{ Exception -> 0x0091 }
        L_0x0091:
            throw r10     // Catch:{ all -> 0x0060 }
        L_0x0092:
            monitor-exit(r3)     // Catch:{ all -> 0x0060 }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.BatchReportDao.getBatchReportMessages(long, int):java.util.ArrayList");
    }

    public void updateMessagesReportState(ArrayList<BatchReportMessage> arrayList) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        if (arrayList != null && arrayList.size() != 0 && d.a(writableDatabase)) {
            Iterator<BatchReportMessage> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                BatchReportMessage next = it2.next();
                try {
                    synchronized (this.lock) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("report_state", 0);
                        writableDatabase.update("batch_report", contentValues, "uuid = ?", new String[]{next.getUuid()});
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static BatchReportDao getInstance(Context context) {
        if (instance == null) {
            synchronized (BatchReportDao.class) {
                try {
                    if (instance == null) {
                        instance = new BatchReportDao(g.a(context));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }
}
