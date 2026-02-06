package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import org.json.JSONObject;

public class k extends a {
    private static String a = "ReplaceTempDao";

    /* renamed from: b  reason: collision with root package name */
    private static k f5538b;

    private k(f fVar) {
        super(fVar);
    }

    public static k a(f fVar) {
        if (f5538b == null) {
            synchronized (e.class) {
                try {
                    if (f5538b == null) {
                        f5538b = new k(fVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f5538b;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x004c, code lost:
        if (r4 == null) goto L_0x005b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0056, code lost:
        if (r4 != null) goto L_0x0058;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        r4.close();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.json.JSONObject b(java.lang.String r4) {
        /*
            r3 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            r1 = 0
            if (r0 == 0) goto L_0x0008
            return r1
        L_0x0008:
            java.lang.String[] r4 = new java.lang.String[]{r4}
            android.database.sqlite.SQLiteDatabase r0 = r3.getReadableDatabase()
            java.lang.String r2 = "SELECT * FROM c_replace_temp WHERE d_key = ? "
            android.database.Cursor r4 = r0.rawQuery(r2, r4)
            if (r4 == 0) goto L_0x003d
            int r0 = r4.getCount()     // Catch:{ all -> 0x003b }
            if (r0 <= 0) goto L_0x003d
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ all -> 0x003b }
            r0.<init>()     // Catch:{ all -> 0x003b }
            r1 = r0
        L_0x0024:
            boolean r0 = r4.moveToNext()     // Catch:{ all -> 0x003b }
            if (r0 == 0) goto L_0x0056
            java.lang.String r0 = "d_value"
            int r0 = r4.getColumnIndex(r0)     // Catch:{ all -> 0x003b }
            java.lang.String r0 = r4.getString(r0)     // Catch:{ all -> 0x003b }
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ all -> 0x003b }
            r2.<init>(r0)     // Catch:{ all -> 0x003b }
            r1 = r2
            goto L_0x0024
        L_0x003b:
            r0 = move-exception
            goto L_0x0043
        L_0x003d:
            if (r4 == 0) goto L_0x0056
            r4.close()     // Catch:{ Exception -> 0x0056 }
            goto L_0x0056
        L_0x0043:
            java.lang.String r2 = a     // Catch:{ all -> 0x004f }
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x004f }
            com.mbridge.msdk.foundation.tools.o0.b(r2, r0)     // Catch:{ all -> 0x004f }
            if (r4 == 0) goto L_0x005b
            goto L_0x0058
        L_0x004f:
            r0 = move-exception
            if (r4 == 0) goto L_0x0055
            r4.close()     // Catch:{ Exception -> 0x0055 }
        L_0x0055:
            throw r0
        L_0x0056:
            if (r4 == 0) goto L_0x005b
        L_0x0058:
            r4.close()     // Catch:{ Exception -> 0x005b }
        L_0x005b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.k.b(java.lang.String):org.json.JSONObject");
    }

    public void a(String str, JSONObject jSONObject) {
        try {
            if (getWritableDatabase() != null) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("d_key", str);
                contentValues.put("d_value", jSONObject.toString());
                contentValues.put("time", Long.valueOf(System.currentTimeMillis()));
                if (!a(str)) {
                    getWritableDatabase().insert("c_replace_temp", (String) null, contentValues);
                    return;
                }
                getWritableDatabase().update("c_replace_temp", contentValues, "d_key = ? ", new String[]{str});
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean a(String str) {
        Cursor rawQuery = getReadableDatabase().rawQuery("SELECT d_value FROM c_replace_temp WHERE d_key= ? ", new String[]{str});
        if (rawQuery != null && rawQuery.getCount() > 0) {
            try {
                rawQuery.close();
                return true;
            } catch (Exception unused) {
                return true;
            }
        } else if (rawQuery == null) {
            return false;
        } else {
            try {
                rawQuery.close();
                return false;
            } catch (Exception unused2) {
                return false;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0057, code lost:
        if (r0 == null) goto L_0x0067;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0062, code lost:
        if (r0 == null) goto L_0x0067;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        r0.close();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.json.JSONObject a() {
        /*
            r6 = this;
            r0 = 7
            r6.a((int) r0)
            android.database.sqlite.SQLiteDatabase r0 = r6.getReadableDatabase()
            java.lang.String r1 = "SELECT * FROM c_replace_temp"
            r2 = 0
            android.database.Cursor r0 = r0.rawQuery(r1, r2)
            if (r0 == 0) goto L_0x0045
            int r1 = r0.getCount()     // Catch:{ all -> 0x0043 }
            if (r1 <= 0) goto L_0x0045
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ all -> 0x0043 }
            r1.<init>()     // Catch:{ all -> 0x0043 }
        L_0x001c:
            boolean r2 = r0.moveToNext()     // Catch:{ all -> 0x003f }
            if (r2 == 0) goto L_0x0041
            java.lang.String r2 = "d_key"
            int r2 = r0.getColumnIndex(r2)     // Catch:{ all -> 0x003f }
            java.lang.String r2 = r0.getString(r2)     // Catch:{ all -> 0x003f }
            java.lang.String r3 = "d_value"
            int r3 = r0.getColumnIndex(r3)     // Catch:{ all -> 0x003f }
            java.lang.String r3 = r0.getString(r3)     // Catch:{ all -> 0x003f }
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ all -> 0x003f }
            r4.<init>(r3)     // Catch:{ all -> 0x003f }
            r1.put(r2, r4)     // Catch:{ all -> 0x003f }
            goto L_0x001c
        L_0x003f:
            r2 = move-exception
            goto L_0x004e
        L_0x0041:
            r2 = r1
            goto L_0x0061
        L_0x0043:
            r1 = move-exception
            goto L_0x004b
        L_0x0045:
            if (r0 == 0) goto L_0x0061
            r0.close()     // Catch:{ all -> 0x0043 }
            goto L_0x0061
        L_0x004b:
            r5 = r2
            r2 = r1
            r1 = r5
        L_0x004e:
            java.lang.String r3 = a     // Catch:{ all -> 0x005a }
            java.lang.String r2 = r2.getMessage()     // Catch:{ all -> 0x005a }
            com.mbridge.msdk.foundation.tools.o0.b(r3, r2)     // Catch:{ all -> 0x005a }
            if (r0 == 0) goto L_0x0067
            goto L_0x0064
        L_0x005a:
            r1 = move-exception
            if (r0 == 0) goto L_0x0060
            r0.close()     // Catch:{ Exception -> 0x0060 }
        L_0x0060:
            throw r1
        L_0x0061:
            r1 = r2
            if (r0 == 0) goto L_0x0067
        L_0x0064:
            r0.close()     // Catch:{ Exception -> 0x0067 }
        L_0x0067:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.k.a():org.json.JSONObject");
    }

    public void a(int i) {
        long currentTimeMillis = System.currentTimeMillis() - ((long) (i * 86400000));
        try {
            if (getWritableDatabase() != null) {
                getWritableDatabase().delete("c_replace_temp", "time<?", new String[]{String.valueOf(currentTimeMillis)});
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
