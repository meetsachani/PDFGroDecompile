package com.bytedance.sdk.openadsdk.core.nO.Is;

import android.content.ContentValues;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.multipro.Is.Is;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Eq {
    public static int Is = 20;
    private static volatile Eq vDE;
    private final LruCache<String, Is> EM = new LruCache<String, Is>(Is) {
        /* renamed from: Is */
        public int sizeOf(String str, Is is) {
            return 1;
        }
    };
    private final Object Eq = new Object();

    private Eq() {
    }

    public static String EM() {
        return "ALTER TABLE ugen_template ADD COLUMN rit TEXT ";
    }

    public static String Eq() {
        return "CREATE TABLE IF NOT EXISTS ugen_template (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , rit TEXT , update_time TEXT)";
    }

    public static Eq Is() {
        if (vDE == null) {
            synchronized (Eq.class) {
                try {
                    if (vDE == null) {
                        vDE = new Eq();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return vDE;
    }

    public List<Is> vDE() {
        ArrayList arrayList = new ArrayList();
        com.bytedance.sdk.openadsdk.multipro.aidl.Eq eq = new com.bytedance.sdk.openadsdk.multipro.aidl.Eq(Is.Is(uQ.Is(), "ugen_template", (String[]) null, (String) null, (String[]) null, (String) null, (String) null, (String) null));
        try {
            if (eq.moveToFirst()) {
                do {
                    int columnIndex = eq.getColumnIndex("id");
                    int columnIndex2 = eq.getColumnIndex("md5");
                    int columnIndex3 = eq.getColumnIndex("url");
                    int columnIndex4 = eq.getColumnIndex("data");
                    int columnIndex5 = eq.getColumnIndex("update_time");
                    if (!(columnIndex == -1 || columnIndex2 == -1 || columnIndex3 == -1 || columnIndex5 == -1 || columnIndex4 == -1)) {
                        int columnIndex6 = eq.getColumnIndex("rit");
                        String string = columnIndex6 != -1 ? eq.getString(columnIndex6) : null;
                        String string2 = eq.getString(columnIndex);
                        String string3 = eq.getString(columnIndex2);
                        String string4 = eq.getString(columnIndex3);
                        Is Is2 = new Is().Is(string2).vDE(string3).Eq(string4).EM(eq.getString(columnIndex4)).eV(string).Is(Long.valueOf(eq.getLong(columnIndex5)));
                        arrayList.add(Is2);
                        synchronized (this.Eq) {
                            this.EM.put(string2, Is2);
                        }
                    }
                } while (eq.moveToNext());
            }
        } catch (Throwable th) {
            eq.close();
            throw th;
        }
        eq.close();
        return arrayList;
    }

    public Is Is(String str, String str2) {
        Is is;
        Is Is2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.Eq) {
            is = this.EM.get(str);
        }
        if (is == null) {
            com.bytedance.sdk.openadsdk.multipro.aidl.Eq eq = new com.bytedance.sdk.openadsdk.multipro.aidl.Eq(Is.Is(uQ.Is(), "ugen_template", (String[]) null, "id=? AND md5=?", new String[]{str, str2}, (String) null, (String) null, (String) null));
            try {
                if (eq.moveToFirst()) {
                    do {
                        int columnIndex = eq.getColumnIndex("id");
                        int columnIndex2 = eq.getColumnIndex("md5");
                        int columnIndex3 = eq.getColumnIndex("url");
                        int columnIndex4 = eq.getColumnIndex("data");
                        int columnIndex5 = eq.getColumnIndex("update_time");
                        if (!(columnIndex == -1 || columnIndex2 == -1 || columnIndex3 == -1 || columnIndex5 == -1)) {
                            if (columnIndex4 != -1) {
                                int columnIndex6 = eq.getColumnIndex("rit");
                                String string = eq.getString(columnIndex);
                                String string2 = eq.getString(columnIndex2);
                                String string3 = eq.getString(columnIndex3);
                                String string4 = eq.getString(columnIndex4);
                                if (TextUtils.isEmpty(string4)) {
                                    eq.close();
                                    return null;
                                }
                                Is2 = new Is().Is(string).vDE(string2).EM(string4).Eq(string3).eV(columnIndex6 != -1 ? eq.getString(columnIndex6) : null).Is(Long.valueOf(eq.getLong(columnIndex5)));
                                synchronized (this.Eq) {
                                    this.EM.put(string, Is2);
                                }
                            }
                        }
                        eq.close();
                        return null;
                    } while (eq.moveToNext());
                    eq.close();
                    return Is2;
                }
            } catch (Throwable th) {
                eq.close();
                throw th;
            }
            eq.close();
            return null;
        } else if (TextUtils.equals(str2, is.vDE())) {
            return is;
        } else {
            vDE(str2);
            return null;
        }
    }

    private void vDE(String str) {
        if (!TextUtils.isEmpty(str) && this.EM.size() > 0) {
            synchronized (this.Eq) {
                this.EM.remove(str);
            }
        }
    }

    public void Is(Is is) {
        if (is != null && !TextUtils.isEmpty(is.Is())) {
            com.bytedance.sdk.openadsdk.multipro.aidl.Eq eq = new com.bytedance.sdk.openadsdk.multipro.aidl.Eq(Is.Is(uQ.Is(), "ugen_template", (String[]) null, "id=?", new String[]{is.Is()}, (String) null, (String) null, (String) null));
            boolean z = eq.getCount() > 0;
            try {
                eq.close();
                ContentValues contentValues = new ContentValues();
                contentValues.put("id", is.Is());
                contentValues.put("md5", is.vDE());
                contentValues.put("url", is.Eq());
                contentValues.put("data", is.eV());
                contentValues.put("rit", is.rJU());
                contentValues.put("update_time", is.EM());
                if (z) {
                    Is.Is(uQ.Is(), "ugen_template", contentValues, "id=?", new String[]{is.Is()});
                } else {
                    Is.Is(uQ.Is(), "ugen_template", contentValues);
                }
                synchronized (this.Eq) {
                    this.EM.put(is.Is(), is);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:19|20|47|48|49) */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0051, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:?, code lost:
        com.bytedance.sdk.component.utils.ySz.Is("UGTmplDbHelper", "getUgenTemplateFormRit error", r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00ca, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00cb, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00ce, code lost:
        throw r11;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.Set<com.bytedance.sdk.openadsdk.core.nO.Is.Is> Is(java.lang.String r11) {
        /*
            r10 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            if (r0 == 0) goto L_0x0008
            r11 = 0
            return r11
        L_0x0008:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            com.bytedance.sdk.openadsdk.multipro.aidl.Eq r1 = new com.bytedance.sdk.openadsdk.multipro.aidl.Eq
            android.content.Context r2 = com.bytedance.sdk.openadsdk.core.uQ.Is()
            java.lang.String r3 = "ugen_template"
            java.lang.String r5 = "rit=?"
            java.lang.String[] r6 = new java.lang.String[]{r11}
            r8 = 0
            r9 = 0
            r4 = 0
            r7 = 0
            java.util.Map r2 = com.bytedance.sdk.openadsdk.multipro.Is.Is.Is(r2, r3, r4, r5, r6, r7, r8, r9)
            r1.<init>(r2)
            boolean r2 = r1.moveToFirst()     // Catch:{ all -> 0x0051 }
            if (r2 == 0) goto L_0x00bd
        L_0x002c:
            java.lang.String r2 = "id"
            int r2 = r1.getColumnIndex(r2)     // Catch:{ all -> 0x0051 }
            r3 = -1
            if (r2 == r3) goto L_0x00b7
            java.lang.String r2 = r1.getString(r2)     // Catch:{ all -> 0x0051 }
            boolean r4 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x0051 }
            if (r4 != 0) goto L_0x00b7
            java.lang.Object r4 = r10.Eq     // Catch:{ all -> 0x0051 }
            monitor-enter(r4)     // Catch:{ all -> 0x0051 }
            android.util.LruCache<java.lang.String, com.bytedance.sdk.openadsdk.core.nO.Is.Is> r5 = r10.EM     // Catch:{ all -> 0x00b4 }
            java.lang.Object r5 = r5.get(r2)     // Catch:{ all -> 0x00b4 }
            com.bytedance.sdk.openadsdk.core.nO.Is.Is r5 = (com.bytedance.sdk.openadsdk.core.nO.Is.Is) r5     // Catch:{ all -> 0x00b4 }
            monitor-exit(r4)     // Catch:{ all -> 0x00b4 }
            if (r5 == 0) goto L_0x0053
            r0.add(r5)     // Catch:{ all -> 0x0051 }
            goto L_0x00b7
        L_0x0051:
            r11 = move-exception
            goto L_0x00c1
        L_0x0053:
            com.bytedance.sdk.openadsdk.core.nO.Is.Is r4 = new com.bytedance.sdk.openadsdk.core.nO.Is.Is     // Catch:{ all -> 0x0051 }
            r4.<init>()     // Catch:{ all -> 0x0051 }
            java.lang.String r5 = "data"
            int r5 = r1.getColumnIndex(r5)     // Catch:{ all -> 0x0051 }
            if (r5 == r3) goto L_0x00b7
            java.lang.String r5 = r1.getString(r5)     // Catch:{ all -> 0x0051 }
            boolean r6 = android.text.TextUtils.isEmpty(r5)     // Catch:{ all -> 0x0051 }
            if (r6 != 0) goto L_0x00b7
            r4.EM(r5)     // Catch:{ all -> 0x0051 }
            r4.Is((java.lang.String) r2)     // Catch:{ all -> 0x0051 }
            r4.eV(r11)     // Catch:{ all -> 0x0051 }
            java.lang.String r5 = "md5"
            int r5 = r1.getColumnIndex(r5)     // Catch:{ all -> 0x0051 }
            java.lang.String r6 = "url"
            int r6 = r1.getColumnIndex(r6)     // Catch:{ all -> 0x0051 }
            java.lang.String r7 = "update_time"
            int r7 = r1.getColumnIndex(r7)     // Catch:{ all -> 0x0051 }
            if (r5 == r3) goto L_0x008e
            java.lang.String r5 = r1.getString(r5)     // Catch:{ all -> 0x0051 }
            r4.vDE(r5)     // Catch:{ all -> 0x0051 }
        L_0x008e:
            if (r6 == r3) goto L_0x0097
            java.lang.String r5 = r1.getString(r6)     // Catch:{ all -> 0x0051 }
            r4.Eq(r5)     // Catch:{ all -> 0x0051 }
        L_0x0097:
            if (r7 == r3) goto L_0x00a4
            long r5 = r1.getLong(r7)     // Catch:{ all -> 0x0051 }
            java.lang.Long r3 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x0051 }
            r4.Is((java.lang.Long) r3)     // Catch:{ all -> 0x0051 }
        L_0x00a4:
            r0.add(r4)     // Catch:{ all -> 0x0051 }
            java.lang.Object r3 = r10.Eq     // Catch:{ all -> 0x0051 }
            monitor-enter(r3)     // Catch:{ all -> 0x0051 }
            android.util.LruCache<java.lang.String, com.bytedance.sdk.openadsdk.core.nO.Is.Is> r5 = r10.EM     // Catch:{ all -> 0x00b1 }
            r5.put(r2, r4)     // Catch:{ all -> 0x00b1 }
            monitor-exit(r3)     // Catch:{ all -> 0x00b1 }
            goto L_0x00b7
        L_0x00b1:
            r11 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x0051 }
            throw r11     // Catch:{ all -> 0x0051 }
        L_0x00b4:
            r11 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x0051 }
            throw r11     // Catch:{ all -> 0x0051 }
        L_0x00b7:
            boolean r2 = r1.moveToNext()     // Catch:{ all -> 0x0051 }
            if (r2 != 0) goto L_0x002c
        L_0x00bd:
            r1.close()
            goto L_0x00c9
        L_0x00c1:
            java.lang.String r2 = "UGTmplDbHelper"
            java.lang.String r3 = "getUgenTemplateFormRit error"
            com.bytedance.sdk.component.utils.ySz.Is(r2, r3, r11)     // Catch:{ all -> 0x00ca }
            goto L_0x00bd
        L_0x00c9:
            return r0
        L_0x00ca:
            r11 = move-exception
            r1.close()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.nO.Is.Eq.Is(java.lang.String):java.util.Set");
    }

    public void Is(Set<String> set) {
        if (set != null && !set.isEmpty()) {
            String[] strArr = (String[]) set.toArray(new String[set.size()]);
            if (strArr.length > 0) {
                for (String str : strArr) {
                    vDE(str);
                    Is.Is(uQ.Is(), "ugen_template", "id=?", new String[]{str});
                }
            }
        }
    }
}
