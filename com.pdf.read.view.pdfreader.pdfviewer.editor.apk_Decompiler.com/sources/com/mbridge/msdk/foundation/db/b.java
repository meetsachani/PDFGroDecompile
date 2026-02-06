package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.o0;
import java.util.List;

public class b extends a {
    private static volatile b a;

    public b(f fVar) {
        super(fVar);
    }

    public static b a(Context context) {
        if (a == null) {
            synchronized (b.class) {
                try {
                    if (a == null) {
                        a = new b(g.a(context));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public int b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || getWritableDatabase() == null) {
            return 0;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("is_replace", 1);
            return getWritableDatabase().update("bid_replace_campaign", contentValues, "bid_unit_id = ? AND expect_bid_token = ?", new String[]{str2, str});
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public void a(String str, List<CampaignEx> list) {
        if (!TextUtils.isEmpty(str) && list != null && list.size() > 0) {
            try {
                String requestId = list.get(0).getRequestId();
                String encryptPrice = list.get(0).getEncryptPrice();
                String campaignUnitId = list.get(0).getCampaignUnitId();
                SQLiteDatabase writableDatabase = getWritableDatabase();
                if (writableDatabase != null) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("bid_unit_id", campaignUnitId);
                    contentValues.put("expect_bid_token", str);
                    contentValues.put("expect_encrypt_price", "");
                    contentValues.put("real_request_id", requestId);
                    contentValues.put("real_encrypt_price", encryptPrice);
                    contentValues.put("real_token_rule", 1);
                    contentValues.put("is_replace", 0);
                    writableDatabase.insert("bid_replace_campaign", (String) null, contentValues);
                    o0.b("HBOPTIMIZE", "插入数据到对应关系表 期望 bidToken 值" + str + "+ 用于替换期望Offer 的RequestId " + requestId);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x009f, code lost:
        if (r1 != null) goto L_0x00b0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00ae, code lost:
        if (r1 == null) goto L_0x00b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00b0, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00b3, code lost:
        return r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<com.mbridge.msdk.foundation.entity.d> a(java.lang.String r9, java.lang.String r10) {
        /*
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            boolean r1 = android.text.TextUtils.isEmpty(r9)
            if (r1 == 0) goto L_0x000c
            return r0
        L_0x000c:
            boolean r1 = android.text.TextUtils.isEmpty(r10)
            if (r1 == 0) goto L_0x0013
            return r0
        L_0x0013:
            r1 = 0
            java.lang.Object r2 = new java.lang.Object     // Catch:{ Exception -> 0x009d }
            r2.<init>()     // Catch:{ Exception -> 0x009d }
            monitor-enter(r2)     // Catch:{ Exception -> 0x009d }
            android.database.sqlite.SQLiteDatabase r3 = r8.getReadableDatabase()     // Catch:{ all -> 0x00a2 }
            java.lang.String r4 = "SELECT * FROM bid_replace_campaign WHERE bid_unit_id = ? AND real_request_id = ?"
            java.lang.String[] r9 = new java.lang.String[]{r9, r10}     // Catch:{ all -> 0x00a2 }
            android.database.Cursor r1 = r3.rawQuery(r4, r9)     // Catch:{ all -> 0x00a2 }
            monitor-exit(r2)     // Catch:{ all -> 0x00a2 }
            if (r1 == 0) goto L_0x009f
            int r9 = r1.getCount()     // Catch:{ Exception -> 0x009d }
            if (r9 <= 0) goto L_0x009f
        L_0x0031:
            boolean r9 = r1.moveToNext()     // Catch:{ Exception -> 0x009d }
            if (r9 == 0) goto L_0x009f
            com.mbridge.msdk.foundation.entity.d r9 = new com.mbridge.msdk.foundation.entity.d     // Catch:{ Exception -> 0x009d }
            r9.<init>()     // Catch:{ Exception -> 0x009d }
            java.lang.String r10 = "bid_unit_id"
            int r10 = r1.getColumnIndex(r10)     // Catch:{ Exception -> 0x009d }
            java.lang.String r10 = r1.getString(r10)     // Catch:{ Exception -> 0x009d }
            java.lang.String r2 = "expect_bid_token"
            int r2 = r1.getColumnIndex(r2)     // Catch:{ Exception -> 0x009d }
            java.lang.String r2 = r1.getString(r2)     // Catch:{ Exception -> 0x009d }
            java.lang.String r3 = "expect_encrypt_price"
            int r3 = r1.getColumnIndex(r3)     // Catch:{ Exception -> 0x009d }
            java.lang.String r3 = r1.getString(r3)     // Catch:{ Exception -> 0x009d }
            java.lang.String r4 = "real_request_id"
            int r4 = r1.getColumnIndex(r4)     // Catch:{ Exception -> 0x009d }
            java.lang.String r4 = r1.getString(r4)     // Catch:{ Exception -> 0x009d }
            java.lang.String r5 = "real_encrypt_price"
            int r5 = r1.getColumnIndex(r5)     // Catch:{ Exception -> 0x009d }
            java.lang.String r5 = r1.getString(r5)     // Catch:{ Exception -> 0x009d }
            java.lang.String r6 = "real_token_rule"
            int r6 = r1.getColumnIndex(r6)     // Catch:{ Exception -> 0x009d }
            int r6 = r1.getInt(r6)     // Catch:{ Exception -> 0x009d }
            java.lang.String r7 = "is_replace"
            int r7 = r1.getColumnIndex(r7)     // Catch:{ Exception -> 0x009d }
            int r7 = r1.getInt(r7)     // Catch:{ Exception -> 0x009d }
            r9.a((java.lang.String) r10)     // Catch:{ Exception -> 0x009d }
            r9.b((java.lang.String) r2)     // Catch:{ Exception -> 0x009d }
            r9.c(r3)     // Catch:{ Exception -> 0x009d }
            r9.e(r4)     // Catch:{ Exception -> 0x009d }
            r9.d(r5)     // Catch:{ Exception -> 0x009d }
            r9.b((int) r6)     // Catch:{ Exception -> 0x009d }
            r9.a((int) r7)     // Catch:{ Exception -> 0x009d }
            r0.add(r9)     // Catch:{ Exception -> 0x009d }
            goto L_0x0031
        L_0x009b:
            r9 = move-exception
            goto L_0x00b4
        L_0x009d:
            r9 = move-exception
            goto L_0x00a5
        L_0x009f:
            if (r1 == 0) goto L_0x00b3
            goto L_0x00b0
        L_0x00a2:
            r9 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x00a2 }
            throw r9     // Catch:{ Exception -> 0x009d }
        L_0x00a5:
            java.lang.String r10 = "BidReplaceCampaignDao"
            java.lang.String r9 = r9.getLocalizedMessage()     // Catch:{ all -> 0x009b }
            com.mbridge.msdk.foundation.tools.o0.b(r10, r9)     // Catch:{ all -> 0x009b }
            if (r1 == 0) goto L_0x00b3
        L_0x00b0:
            r1.close()
        L_0x00b3:
            return r0
        L_0x00b4:
            if (r1 == 0) goto L_0x00b9
            r1.close()
        L_0x00b9:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.b.a(java.lang.String, java.lang.String):java.util.List");
    }

    public int a() {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null) {
                return 0;
            }
            return writableDatabase.delete("bid_replace_campaign", "is_replace = 0", (String[]) null);
        } catch (Exception e) {
            o0.b("BidReplaceCampaignDao", e.getLocalizedMessage());
            return 0;
        }
    }

    public int a(String str) {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null) {
                return 0;
            }
            return writableDatabase.delete("bid_replace_campaign", "real_request_id = ? AND is_replace = 1", new String[]{str});
        } catch (Exception e) {
            o0.b("BidReplaceCampaignDao", e.getLocalizedMessage());
            return 0;
        }
    }

    public int a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || getWritableDatabase() == null) {
            return 0;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("expect_encrypt_price", str3);
            return getWritableDatabase().update("bid_replace_campaign", contentValues, "bid_unit_id = ? AND expect_bid_token = ?", new String[]{str2, str});
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}
