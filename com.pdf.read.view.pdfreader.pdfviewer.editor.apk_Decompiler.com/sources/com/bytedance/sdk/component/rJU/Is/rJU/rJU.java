package com.bytedance.sdk.component.rJU.Is.rJU;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.sdk.component.rJU.Is.Is.Is.Eq;

public class rJU implements eV {
    private Context Is;

    public rJU(Context context) {
        this.Is = context;
    }

    public void Eq(EM em) {
        Eq.Is(this.Is, "trackurl", "id=?", new String[]{em.Is()});
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0099, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x009a, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x009d, code lost:
        throw r0;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:18:0x0095 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<com.bytedance.sdk.component.rJU.Is.rJU.EM> Is() {
        /*
            r12 = this;
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            android.content.Context r1 = r12.Is
            r7 = 0
            r8 = 0
            java.lang.String r2 = "trackurl"
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r1 = com.bytedance.sdk.component.rJU.Is.Is.Is.Eq.Is(r1, r2, r3, r4, r5, r6, r7, r8)
            if (r1 == 0) goto L_0x009e
        L_0x0015:
            boolean r2 = r1.moveToNext()     // Catch:{ all -> 0x0095 }
            if (r2 == 0) goto L_0x0091
            java.lang.String r2 = "id"
            int r2 = r1.getColumnIndex(r2)     // Catch:{ all -> 0x0095 }
            java.lang.String r4 = r1.getString(r2)     // Catch:{ all -> 0x0095 }
            java.lang.String r2 = "url"
            int r2 = r1.getColumnIndex(r2)     // Catch:{ all -> 0x0095 }
            java.lang.String r5 = r1.getString(r2)     // Catch:{ all -> 0x0095 }
            java.lang.String r2 = "replaceholder"
            int r2 = r1.getColumnIndex(r2)     // Catch:{ all -> 0x0095 }
            int r2 = r1.getInt(r2)     // Catch:{ all -> 0x0095 }
            if (r2 <= 0) goto L_0x003e
            r2 = 1
        L_0x003c:
            r6 = r2
            goto L_0x0040
        L_0x003e:
            r2 = 0
            goto L_0x003c
        L_0x0040:
            java.lang.String r2 = "retry"
            int r2 = r1.getColumnIndex(r2)     // Catch:{ all -> 0x0095 }
            int r2 = r1.getInt(r2)     // Catch:{ all -> 0x0095 }
            java.lang.String r3 = "url_type"
            int r3 = r1.getColumnIndex(r3)     // Catch:{ all -> 0x0095 }
            int r7 = r1.getInt(r3)     // Catch:{ all -> 0x0095 }
            java.lang.String r3 = "ad_id"
            int r3 = r1.getColumnIndex(r3)     // Catch:{ all -> 0x0095 }
            java.lang.String r8 = r1.getString(r3)     // Catch:{ all -> 0x0095 }
            java.lang.String r3 = "error_code"
            int r3 = r1.getColumnIndex(r3)     // Catch:{ all -> 0x0095 }
            java.lang.String r9 = r1.getString(r3)     // Catch:{ all -> 0x0095 }
            java.lang.String r3 = "error_msg"
            int r3 = r1.getColumnIndex(r3)     // Catch:{ all -> 0x0095 }
            java.lang.String r10 = r1.getString(r3)     // Catch:{ all -> 0x0095 }
            com.bytedance.sdk.component.rJU.Is.rJU.EM r11 = new com.bytedance.sdk.component.rJU.Is.rJU.EM     // Catch:{ all -> 0x0095 }
            r3 = r11
            r3.<init>(r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0095 }
            r11.Is((int) r2)     // Catch:{ all -> 0x0095 }
            boolean r2 = android.text.TextUtils.isEmpty(r9)     // Catch:{ all -> 0x0095 }
            if (r2 != 0) goto L_0x0084
            r11.Is((java.lang.String) r9)     // Catch:{ all -> 0x0095 }
        L_0x0084:
            boolean r2 = android.text.TextUtils.isEmpty(r10)     // Catch:{ all -> 0x0095 }
            if (r2 != 0) goto L_0x008d
            r11.vDE((java.lang.String) r10)     // Catch:{ all -> 0x0095 }
        L_0x008d:
            r0.add(r11)     // Catch:{ all -> 0x0095 }
            goto L_0x0015
        L_0x0091:
            r1.close()
            goto L_0x009e
        L_0x0095:
            r1.close()     // Catch:{ all -> 0x0099 }
            goto L_0x009e
        L_0x0099:
            r0 = move-exception
            r1.close()
            throw r0
        L_0x009e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.rJU.Is.rJU.rJU.Is():java.util.List");
    }

    public void vDE(EM em) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", em.Is());
        contentValues.put("url", em.vDE());
        contentValues.put("replaceholder", Integer.valueOf(em.Eq() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(em.EM()));
        contentValues.put("error_code", em.bTR());
        contentValues.put("error_msg", em.VH());
        contentValues.put("url_type", Integer.valueOf(em.eV()));
        contentValues.put("ad_id", em.rJU());
        Eq.Is(this.Is, "trackurl", contentValues, "id=?", new String[]{em.Is()});
    }

    public static String vDE() {
        return "CREATE TABLE IF NOT EXISTS trackurl (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,url TEXT ,replaceholder INTEGER default 0, retry INTEGER default 0)";
    }

    /* JADX INFO: finally extract failed */
    public EM Is(String str) {
        Cursor Is2 = Eq.Is(this.Is, "trackurl", (String[]) null, "id=?", new String[]{str}, (String) null, (String) null, (String) null);
        if (Is2 != null && Is2.moveToFirst()) {
            try {
                String string = Is2.getString(Is2.getColumnIndex("id"));
                String string2 = Is2.getString(Is2.getColumnIndex("url"));
                boolean z = Is2.getInt(Is2.getColumnIndex("replaceholder")) > 0;
                int i = Is2.getInt(Is2.getColumnIndex("retry"));
                int i2 = Is2.getInt(Is2.getColumnIndex("url_type"));
                String string3 = Is2.getString(Is2.getColumnIndex("ad_id"));
                String string4 = Is2.getString(Is2.getColumnIndex("error_code"));
                String string5 = Is2.getString(Is2.getColumnIndex("error_msg"));
                EM em = new EM(string, string2, z, i2, string3);
                em.Is(i);
                if (!TextUtils.isEmpty(string4)) {
                    em.Is(string4);
                }
                if (!TextUtils.isEmpty(string5)) {
                    em.vDE(string5);
                }
                Is2.close();
                return em;
            } catch (Throwable th) {
                Is2.close();
                throw th;
            }
        }
        if (Is2 != null) {
            Is2.close();
        }
        return null;
    }

    public void Is(EM em) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", em.Is());
        contentValues.put("url", em.vDE());
        contentValues.put("replaceholder", Integer.valueOf(em.Eq() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(em.EM()));
        contentValues.put("url_type", Integer.valueOf(em.eV()));
        contentValues.put("ad_id", em.rJU());
        contentValues.put("error_code", em.bTR());
        contentValues.put("error_msg", em.VH());
        Eq.Is(this.Is, "trackurl", contentValues);
    }
}
