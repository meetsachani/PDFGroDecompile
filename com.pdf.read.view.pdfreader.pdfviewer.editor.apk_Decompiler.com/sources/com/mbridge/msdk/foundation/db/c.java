package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.cache.b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import java.util.List;
import org.json.JSONArray;

public class c extends a {
    private static volatile c a;

    private c(f fVar) {
        super(fVar);
    }

    public static c a(f fVar) {
        if (a == null) {
            synchronized (c.class) {
                try {
                    if (a == null) {
                        a = new c(fVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public void b(String str, String str2, String str3) {
        if (a(str, str3)) {
            try {
                getWritableDatabase().execSQL("UPDATE CacheCampaign SET show_count = show_count + 1, show_time = ? WHERE rid = ? AND unitid = ? AND state = ?", new Object[]{Long.valueOf(System.currentTimeMillis()), str, str3, "1"});
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public long a(String str, String str2, String str3, int i) {
        if (!a(str, str3)) {
            return -1;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("state", Integer.valueOf(i));
        return (long) getWritableDatabase().update("CacheCampaign", contentValues, "rid= ? AND unitid = ? AND state = 0", new String[]{str, str3});
    }

    public synchronized boolean a(String str, String str2) {
        Cursor rawQuery = getReadableDatabase().rawQuery("SELECT rid FROM CacheCampaign WHERE rid= ? AND unitid = ? ", new String[]{str, str2});
        if (rawQuery != null && rawQuery.getCount() > 0) {
            try {
                rawQuery.close();
            } catch (Exception unused) {
            }
        } else if (rawQuery != null) {
            try {
                rawQuery.close();
            } catch (Exception unused2) {
            }
        }
        return false;
        return true;
    }

    public synchronized void a(String str, int i) {
        if (i <= 0) {
            i = 1;
        }
        try {
            String str2 = "unitid = ? AND ( (ts + interval_ts) < " + System.currentTimeMillis() + " OR show_count >= ?)";
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase != null) {
                try {
                    writableDatabase.delete("CacheCampaign", str2, new String[]{str, String.valueOf(i)});
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                return;
            }
        } catch (Exception e2) {
            o0.b("CacheCampaignDao", e2.getLocalizedMessage());
        }
    }

    public synchronized void a(String str, String str2, String str3) {
        try {
            if (a(str2, str)) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                if (writableDatabase != null) {
                    try {
                        writableDatabase.delete("CacheCampaign", "unitid = ? AND rid = ? ", new String[]{str, str2});
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    return;
                }
            }
        } catch (Exception e2) {
            o0.b("CampaignDao", e2.getLocalizedMessage());
        }
    }

    public long a(List<CampaignEx> list, String str) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    if (!TextUtils.isEmpty(str)) {
                        CampaignEx campaignEx = list.get(0);
                        if (campaignEx == null) {
                            return 0;
                        }
                        if (getWritableDatabase() == null) {
                            return -1;
                        }
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("rid", campaignEx.getRequestId());
                        contentValues.put("lrid", campaignEx.getLocalRequestId());
                        contentValues.put("unitid", str);
                        JSONArray jSONArray = new JSONArray();
                        for (CampaignEx campaignToJsonObject : list) {
                            jSONArray.put(CampaignEx.campaignToJsonObject(campaignToJsonObject));
                        }
                        contentValues.put("campaigns", jSONArray.toString());
                        contentValues.put("ts", Long.valueOf(campaignEx.getTimestamp()));
                        long candidateCacheTime = campaignEx.getCandidateCacheTime();
                        if (candidateCacheTime == 0) {
                            candidateCacheTime = campaignEx.getPlctb();
                            if (candidateCacheTime == 0) {
                                g d = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
                                if (d == null) {
                                    d = h.b().a();
                                }
                                candidateCacheTime = d.a0();
                            }
                        }
                        try {
                            if (q0.a().a("c_e_t", false)) {
                                candidateCacheTime *= 24;
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        contentValues.put("interval_ts", Long.valueOf(candidateCacheTime * 1000));
                        contentValues.put("ecppv", campaignEx.getEcppv());
                        contentValues.put("show_count", Integer.valueOf(campaignEx.getShowCount()));
                        contentValues.put("state", 0);
                        if (!a(campaignEx.getRequestId(), str)) {
                            return getWritableDatabase().insert("CacheCampaign", (String) null, contentValues);
                        }
                        return (long) getWritableDatabase().update("CacheCampaign", contentValues, "rid= ? AND lrid= ? AND unitid = ? AND state = 1", new String[]{campaignEx.getRequestId(), campaignEx.getLocalRequestId(), str});
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return -1;
            }
        }
        return 0;
    }

    public List<b> a(String str, long j) {
        return a(str, 0, j);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00ee, code lost:
        if (r5 != null) goto L_0x00f8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<com.mbridge.msdk.foundation.cache.b> a(java.lang.String r5, int r6, long r7) {
        /*
            r4 = this;
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.String[] r5 = new java.lang.String[]{r5, r6, r7}
            java.lang.String r6 = "SELECT * FROM CacheCampaign WHERE unitid = ? AND state > ? and (show_time is null or show_time < ? )"
            r7 = 0
            android.database.sqlite.SQLiteDatabase r8 = r4.getReadableDatabase()     // Catch:{ all -> 0x00f1 }
            android.database.Cursor r5 = r8.rawQuery(r6, r5)     // Catch:{ all -> 0x00f1 }
            if (r5 == 0) goto L_0x00ee
            int r6 = r5.getCount()     // Catch:{ all -> 0x006a }
            if (r6 <= 0) goto L_0x00ee
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ all -> 0x006a }
            r6.<init>()     // Catch:{ all -> 0x006a }
        L_0x0024:
            boolean r8 = r5.moveToNext()     // Catch:{ all -> 0x006a }
            if (r8 == 0) goto L_0x00ea
            com.mbridge.msdk.foundation.cache.b r8 = new com.mbridge.msdk.foundation.cache.b     // Catch:{ all -> 0x006a }
            r8.<init>()     // Catch:{ all -> 0x006a }
            java.lang.String r0 = "campaigns"
            int r0 = r5.getColumnIndex(r0)     // Catch:{ all -> 0x006a }
            java.lang.String r0 = r5.getString(r0)     // Catch:{ all -> 0x006a }
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch:{ all -> 0x006a }
            r1.<init>(r0)     // Catch:{ all -> 0x006a }
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x006a }
            if (r0 == 0) goto L_0x0048
            r5.close()     // Catch:{ Exception -> 0x0047 }
        L_0x0047:
            return r7
        L_0x0048:
            int r0 = r1.length()     // Catch:{ all -> 0x006a }
            if (r0 <= 0) goto L_0x0070
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList     // Catch:{ all -> 0x006a }
            r0.<init>()     // Catch:{ all -> 0x006a }
            r2 = 0
        L_0x0054:
            int r3 = r1.length()     // Catch:{ all -> 0x006a }
            if (r2 >= r3) goto L_0x006d
            java.lang.Object r3 = r1.get(r2)     // Catch:{ all -> 0x006a }
            org.json.JSONObject r3 = (org.json.JSONObject) r3     // Catch:{ all -> 0x006a }
            com.mbridge.msdk.foundation.entity.CampaignEx r3 = com.mbridge.msdk.foundation.entity.CampaignEx.parseCampaignWithBackData(r3)     // Catch:{ all -> 0x006a }
            r0.add(r3)     // Catch:{ all -> 0x006a }
            int r2 = r2 + 1
            goto L_0x0054
        L_0x006a:
            r6 = move-exception
            goto L_0x00f3
        L_0x006d:
            r8.a((java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx>) r0)     // Catch:{ all -> 0x006a }
        L_0x0070:
            java.lang.String r0 = "lrid"
            int r0 = r5.getColumnIndex(r0)     // Catch:{ all -> 0x006a }
            java.lang.String r0 = r5.getString(r0)     // Catch:{ all -> 0x006a }
            r8.b((java.lang.String) r0)     // Catch:{ all -> 0x006a }
            java.lang.String r0 = "rid"
            int r0 = r5.getColumnIndex(r0)     // Catch:{ all -> 0x006a }
            java.lang.String r0 = r5.getString(r0)     // Catch:{ all -> 0x006a }
            r8.c((java.lang.String) r0)     // Catch:{ all -> 0x006a }
            java.lang.String r0 = "unitid"
            int r0 = r5.getColumnIndex(r0)     // Catch:{ all -> 0x006a }
            java.lang.String r0 = r5.getString(r0)     // Catch:{ all -> 0x006a }
            r8.d(r0)     // Catch:{ all -> 0x006a }
            java.lang.String r0 = "ecppv"
            int r0 = r5.getColumnIndex(r0)     // Catch:{ all -> 0x006a }
            java.lang.String r0 = r5.getString(r0)     // Catch:{ all -> 0x006a }
            r8.a((java.lang.String) r0)     // Catch:{ all -> 0x006a }
            java.lang.String r0 = "ts"
            int r0 = r5.getColumnIndex(r0)     // Catch:{ all -> 0x006a }
            long r0 = r5.getLong(r0)     // Catch:{ all -> 0x006a }
            r8.c((long) r0)     // Catch:{ all -> 0x006a }
            java.lang.String r0 = "state"
            int r0 = r5.getColumnIndex(r0)     // Catch:{ all -> 0x006a }
            int r0 = r5.getInt(r0)     // Catch:{ all -> 0x006a }
            r8.b((int) r0)     // Catch:{ all -> 0x006a }
            java.lang.String r0 = "show_count"
            int r0 = r5.getColumnIndex(r0)     // Catch:{ all -> 0x006a }
            int r0 = r5.getInt(r0)     // Catch:{ all -> 0x006a }
            r8.a((int) r0)     // Catch:{ all -> 0x006a }
            java.lang.String r0 = "show_time"
            int r0 = r5.getColumnIndex(r0)     // Catch:{ all -> 0x006a }
            long r0 = r5.getLong(r0)     // Catch:{ all -> 0x006a }
            r8.b((long) r0)     // Catch:{ all -> 0x006a }
            java.lang.String r0 = "interval_ts"
            int r0 = r5.getColumnIndex(r0)     // Catch:{ all -> 0x006a }
            long r0 = r5.getLong(r0)     // Catch:{ all -> 0x006a }
            r8.a((long) r0)     // Catch:{ all -> 0x006a }
            r6.add(r8)     // Catch:{ all -> 0x006a }
            goto L_0x0024
        L_0x00ea:
            r5.close()     // Catch:{ Exception -> 0x00ed }
        L_0x00ed:
            return r6
        L_0x00ee:
            if (r5 == 0) goto L_0x00fb
            goto L_0x00f8
        L_0x00f1:
            r6 = move-exception
            r5 = r7
        L_0x00f3:
            r6.printStackTrace()     // Catch:{ all -> 0x00fc }
            if (r5 == 0) goto L_0x00fb
        L_0x00f8:
            r5.close()     // Catch:{ Exception -> 0x00fb }
        L_0x00fb:
            return r7
        L_0x00fc:
            r6 = move-exception
            if (r5 == 0) goto L_0x0102
            r5.close()     // Catch:{ Exception -> 0x0102 }
        L_0x0102:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.c.a(java.lang.String, int, long):java.util.List");
    }
}
