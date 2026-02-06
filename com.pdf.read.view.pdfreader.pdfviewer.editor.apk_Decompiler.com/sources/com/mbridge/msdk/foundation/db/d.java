package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;

public class d extends a<JumpLoaderResult> {
    public static final String a = "d";

    /* renamed from: b  reason: collision with root package name */
    private static d f5533b;

    private d(f fVar) {
        super(fVar);
    }

    public static synchronized d a(f fVar) {
        d dVar;
        synchronized (d.class) {
            try {
                if (f5533b == null) {
                    f5533b = new d(fVar);
                }
                dVar = f5533b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0047, code lost:
        if (r11 != null) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x005b, code lost:
        if (r11 == null) goto L_0x0060;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
        r11.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0061, code lost:
        return null;
     */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0052 A[Catch:{ all -> 0x0042 }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0064 A[SYNTHETIC, Splitter:B:35:0x0064] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized com.mbridge.msdk.click.entity.JumpLoaderResult b(java.lang.String r11, java.lang.String r12) {
        /*
            r10 = this;
            monitor-enter(r10)
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r10.getReadableDatabase()     // Catch:{ Exception -> 0x004c, all -> 0x004a }
            java.lang.String r2 = "campaignclick"
            java.lang.String r4 = "id=? AND unitid=?"
            java.lang.String[] r5 = new java.lang.String[]{r11, r12}     // Catch:{ Exception -> 0x004c, all -> 0x004a }
            r8 = 0
            r9 = 0
            r3 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r11 = r1.query(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x004c, all -> 0x004a }
            if (r11 == 0) goto L_0x0047
            int r12 = r11.getCount()     // Catch:{ Exception -> 0x0045 }
            if (r12 <= 0) goto L_0x0047
            boolean r12 = r11.moveToFirst()     // Catch:{ Exception -> 0x0045 }
            if (r12 == 0) goto L_0x0047
            java.lang.String r12 = "result"
            int r12 = r11.getColumnIndex(r12)     // Catch:{ Exception -> 0x0045 }
            java.lang.String r12 = r11.getString(r12)     // Catch:{ Exception -> 0x0045 }
            boolean r1 = android.text.TextUtils.isEmpty(r12)     // Catch:{ Exception -> 0x0045 }
            if (r1 != 0) goto L_0x0047
            java.lang.Object r12 = com.mbridge.msdk.foundation.tools.u0.a((java.lang.String) r12)     // Catch:{ Exception -> 0x0045 }
            com.mbridge.msdk.click.entity.JumpLoaderResult r12 = (com.mbridge.msdk.click.entity.JumpLoaderResult) r12     // Catch:{ Exception -> 0x0045 }
            r11.close()     // Catch:{ all -> 0x0040 }
            monitor-exit(r10)
            return r12
        L_0x0040:
            r11 = move-exception
            goto L_0x0068
        L_0x0042:
            r12 = move-exception
            r0 = r11
            goto L_0x0062
        L_0x0045:
            r12 = move-exception
            goto L_0x004e
        L_0x0047:
            if (r11 == 0) goto L_0x0060
            goto L_0x005d
        L_0x004a:
            r12 = move-exception
            goto L_0x0062
        L_0x004c:
            r12 = move-exception
            r11 = r0
        L_0x004e:
            boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ all -> 0x0042 }
            if (r1 == 0) goto L_0x005b
            java.lang.String r1 = a     // Catch:{ all -> 0x0042 }
            java.lang.String r12 = r12.getMessage()     // Catch:{ all -> 0x0042 }
            com.mbridge.msdk.foundation.tools.o0.b(r1, r12)     // Catch:{ all -> 0x0042 }
        L_0x005b:
            if (r11 == 0) goto L_0x0060
        L_0x005d:
            r11.close()     // Catch:{ all -> 0x0040 }
        L_0x0060:
            monitor-exit(r10)
            return r0
        L_0x0062:
            if (r0 == 0) goto L_0x0067
            r0.close()     // Catch:{ all -> 0x0040 }
        L_0x0067:
            throw r12     // Catch:{ all -> 0x0040 }
        L_0x0068:
            monitor-exit(r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.d.b(java.lang.String, java.lang.String):com.mbridge.msdk.click.entity.JumpLoaderResult");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0038, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean c(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.String r0 = "SELECT id FROM campaignclick WHERE id= ? AND unitid= ? AND cti + ts > "
            monitor-enter(r5)
            r1 = 0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0030 }
            r2.<init>(r0)     // Catch:{ Exception -> 0x0030 }
            long r3 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0030 }
            r2.append(r3)     // Catch:{ Exception -> 0x0030 }
            java.lang.String r0 = r2.toString()     // Catch:{ Exception -> 0x0030 }
            android.database.sqlite.SQLiteDatabase r2 = r5.getReadableDatabase()     // Catch:{ Exception -> 0x0030 }
            java.lang.String[] r6 = new java.lang.String[]{r6, r7}     // Catch:{ Exception -> 0x0030 }
            android.database.Cursor r6 = r2.rawQuery(r0, r6)     // Catch:{ Exception -> 0x0030 }
            if (r6 == 0) goto L_0x0032
            int r7 = r6.getCount()     // Catch:{ Exception -> 0x0030 }
            if (r7 <= 0) goto L_0x0032
            r6.close()     // Catch:{ Exception -> 0x0030 }
            monitor-exit(r5)
            r6 = 1
            return r6
        L_0x002e:
            r6 = move-exception
            goto L_0x0048
        L_0x0030:
            r6 = move-exception
            goto L_0x0039
        L_0x0032:
            if (r6 == 0) goto L_0x0037
            r6.close()     // Catch:{ Exception -> 0x0030 }
        L_0x0037:
            monitor-exit(r5)
            return r1
        L_0x0039:
            boolean r7 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ all -> 0x002e }
            if (r7 == 0) goto L_0x0046
            java.lang.String r7 = a     // Catch:{ all -> 0x002e }
            java.lang.String r6 = r6.getMessage()     // Catch:{ all -> 0x002e }
            com.mbridge.msdk.foundation.tools.o0.b(r7, r6)     // Catch:{ all -> 0x002e }
        L_0x0046:
            monitor-exit(r5)
            return r1
        L_0x0048:
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.d.c(java.lang.String, java.lang.String):boolean");
    }

    public synchronized void a() {
        try {
            getWritableDatabase().delete("campaignclick", " ( " + System.currentTimeMillis() + " - ts) > cti", (String[]) null);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b(a, e.getMessage());
            }
        }
    }

    public synchronized long a(CampaignEx campaignEx, String str) {
        if (campaignEx == null) {
            return 0;
        }
        try {
            String a2 = u0.a((Object) campaignEx.getJumpResult());
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", campaignEx.getId());
            contentValues.put("unitid", str);
            contentValues.put("result", a2);
            contentValues.put("cti", Integer.valueOf(campaignEx.getClickInterval() * 1000));
            contentValues.put("package_name", campaignEx.getPackageName());
            g d = h.b().d(c.m().b());
            contentValues.put("ts", Long.valueOf(System.currentTimeMillis()));
            if (d != null && d.X() > 0) {
                contentValues.put("cpei", Integer.valueOf(d.X() * 1000));
            }
            if (d != null && d.Y() > 0) {
                contentValues.put("cpoci", Integer.valueOf(d.Y() * 1000));
            }
            if (!a(campaignEx.getId(), str)) {
                return getWritableDatabase().insert("campaignclick", (String) null, contentValues);
            } else if (getWritableDatabase() == null) {
                return -1;
            } else {
                return (long) getWritableDatabase().update("campaignclick", contentValues, "id = ? AND unitid = ? ", new String[]{campaignEx.getId(), str});
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b(a, e.getMessage());
            }
            return -1;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0025, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean a(java.lang.String r2, java.lang.String r3) {
        /*
            r1 = this;
            monitor-enter(r1)
            android.database.sqlite.SQLiteDatabase r0 = r1.getReadableDatabase()     // Catch:{ all -> 0x001d }
            java.lang.String[] r2 = new java.lang.String[]{r2, r3}     // Catch:{ all -> 0x001d }
            java.lang.String r3 = "SELECT id FROM campaignclick WHERE id= ? AND unitid= ?"
            android.database.Cursor r2 = r0.rawQuery(r3, r2)     // Catch:{ all -> 0x001d }
            if (r2 == 0) goto L_0x001f
            int r3 = r2.getCount()     // Catch:{ all -> 0x001d }
            if (r3 <= 0) goto L_0x001f
            r2.close()     // Catch:{ all -> 0x001d }
            monitor-exit(r1)
            r2 = 1
            return r2
        L_0x001d:
            r2 = move-exception
            goto L_0x0027
        L_0x001f:
            if (r2 == 0) goto L_0x0024
            r2.close()     // Catch:{ all -> 0x001d }
        L_0x0024:
            monitor-exit(r1)
            r2 = 0
            return r2
        L_0x0027:
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.d.a(java.lang.String, java.lang.String):boolean");
    }
}
