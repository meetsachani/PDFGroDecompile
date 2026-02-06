package com.apm.insight.e.a;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.apm.insight.d.a;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;

public final class b extends a<a> {
    public b() {
        super("duplicatelog");
    }

    public final /* synthetic */ ContentValues a(Object obj) {
        a aVar = (a) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("path", aVar.a);
        contentValues.put("insert_time", Long.valueOf(aVar.f3173b));
        return contentValues;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x002c A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a(android.database.sqlite.SQLiteDatabase r11, java.lang.String r12) {
        /*
            r10 = this;
            r0 = 0
            if (r11 == 0) goto L_0x002e
            boolean r1 = android.text.TextUtils.isEmpty(r12)
            if (r1 == 0) goto L_0x000a
            goto L_0x002e
        L_0x000a:
            java.lang.String r3 = r10.a     // Catch:{ all -> 0x0025 }
            java.lang.String r5 = "path=?"
            java.lang.String[] r6 = new java.lang.String[]{r12}     // Catch:{ all -> 0x0025 }
            r8 = 0
            r9 = 0
            r4 = 0
            r7 = 0
            r2 = r11
            android.database.Cursor r11 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0025 }
            int r12 = r11.getCount()     // Catch:{ all -> 0x0025 }
            r11.close()     // Catch:{ all -> 0x0023 }
            goto L_0x002a
        L_0x0023:
            r11 = move-exception
            goto L_0x0027
        L_0x0025:
            r11 = move-exception
            r12 = r0
        L_0x0027:
            com.apm.insight.a.b((java.lang.Throwable) r11)
        L_0x002a:
            if (r12 <= 0) goto L_0x002e
            r11 = 1
            return r11
        L_0x002e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.e.a.b.a(android.database.sqlite.SQLiteDatabase, java.lang.String):boolean");
    }

    public final void a(SQLiteDatabase sQLiteDatabase, a aVar) {
        if (aVar != null && !a(sQLiteDatabase, aVar.a)) {
            super.a(sQLiteDatabase, aVar);
            try {
                sQLiteDatabase.execSQL("delete from " + this.a + " where _id in (select _id from " + this.a + " order by insert_time desc limit 1000 offset 500)");
            } catch (Exception e) {
                com.apm.insight.a.b((Throwable) e);
            }
        }
    }

    public final HashMap<String, String> a() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("path", "TEXT");
        hashMap.put("insert_time", "INTEGER");
        hashMap.put(IronSourceConstants.EVENTS_EXT1, "TEXT");
        hashMap.put("ext2", "TEXT");
        return hashMap;
    }
}
