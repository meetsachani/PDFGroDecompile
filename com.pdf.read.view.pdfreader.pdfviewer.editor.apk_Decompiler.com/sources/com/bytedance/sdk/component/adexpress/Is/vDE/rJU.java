package com.bytedance.sdk.component.adexpress.Is.vDE;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import com.bytedance.sdk.component.adexpress.Is.Eq.Eq;
import com.bytedance.sdk.component.adexpress.Is.Eq.vDE;
import com.bytedance.sdk.component.adexpress.Is.Is.Is;
import com.facebook.internal.ServerProtocol;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class rJU {
    public static int Is = 20;
    private static volatile rJU vDE;
    private final Object EM = new Object();
    private Set<String> Eq = Collections.synchronizedSet(new HashSet());
    private LruCache<String, vDE> bTR = new LruCache<String, vDE>(Is) {
        /* renamed from: Is */
        public int sizeOf(String str, vDE vde) {
            return 1;
        }
    };
    private volatile ConcurrentHashMap<String, Eq> eV;
    private AtomicBoolean rJU = new AtomicBoolean(false);

    private rJU() {
    }

    private void EM(String str) {
        LruCache<String, vDE> lruCache;
        if (!TextUtils.isEmpty(str) && (lruCache = this.bTR) != null && lruCache.size() > 0) {
            synchronized (this.EM) {
                this.bTR.remove(str);
            }
        }
    }

    public static void Is(int i) {
        Is = i;
    }

    public void Eq(String str) {
        try {
            if (this.eV == null) {
                return;
            }
            if (!this.eV.isEmpty()) {
                Eq eq = this.eV.get(str);
                if (eq != null) {
                    if (!TextUtils.isEmpty(eq.Is()) && Is.Is().rJU() != null) {
                        Is.Is().rJU();
                    }
                    this.eV.remove(str);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public Set<String> vDE(String str) {
        if (!TextUtils.isEmpty(str) && Is.Is().vDE() != null) {
            HashSet hashSet = new HashSet();
            Cursor Is2 = Is.Is().vDE().Is("template_diff_new", (String[]) null, "rit=?", new String[]{str}, (String) null, (String) null, (String) null);
            if (Is2 != null) {
                try {
                    if (Is2.moveToFirst()) {
                        do {
                            hashSet.add(Is2.getString(Is2.getColumnIndex("id")));
                        } while (Is2.moveToNext());
                        Is2.close();
                        return hashSet;
                    }
                } catch (Exception e) {
                    Log.e("TmplDbHelper", "", e);
                } catch (Throwable th) {
                    Is2.close();
                    throw th;
                }
                Is2.close();
            }
        }
        return null;
    }

    public static rJU Is() {
        if (vDE == null) {
            synchronized (rJU.class) {
                try {
                    if (vDE == null) {
                        vDE = new rJU();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return vDE;
    }

    public static String Eq() {
        return "CREATE TABLE IF NOT EXISTS template_diff_new (_id INTEGER PRIMARY KEY AUTOINCREMENT,rit TEXT ,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , version TEXT , update_time TEXT)";
    }

    public vDE Is(String str) {
        vDE vde;
        vDE Is2;
        if (TextUtils.isEmpty(str) || Is.Is().vDE() == null) {
            return null;
        }
        synchronized (this.EM) {
            vde = this.bTR.get(String.valueOf(str));
        }
        if (vde != null) {
            return vde;
        }
        Cursor Is3 = Is.Is().vDE().Is("template_diff_new", (String[]) null, "id=?", new String[]{str}, (String) null, (String) null, (String) null);
        if (Is3 != null) {
            try {
                if (Is3.moveToFirst()) {
                    do {
                        String string = Is3.getString(Is3.getColumnIndex("rit"));
                        String string2 = Is3.getString(Is3.getColumnIndex("id"));
                        String string3 = Is3.getString(Is3.getColumnIndex("md5"));
                        String string4 = Is3.getString(Is3.getColumnIndex("url"));
                        String string5 = Is3.getString(Is3.getColumnIndex("data"));
                        String string6 = Is3.getString(Is3.getColumnIndex(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION));
                        Is2 = new vDE().Is(string).vDE(string2).Eq(string3).EM(string4).eV(string5).rJU(string6).Is(Long.valueOf(Is3.getLong(Is3.getColumnIndex("update_time"))));
                        synchronized (this.EM) {
                            this.bTR.put(string2, Is2);
                        }
                        this.Eq.add(string2);
                    } while (Is3.moveToNext());
                    Is3.close();
                    return Is2;
                }
            } catch (Throwable unused) {
            }
            Is3.close();
        }
        return null;
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<com.bytedance.sdk.component.adexpress.Is.Eq.vDE> vDE() {
        /*
            r12 = this;
            com.bytedance.sdk.component.adexpress.Is.Is.Is r0 = com.bytedance.sdk.component.adexpress.Is.Is.Is.Is()
            com.bytedance.sdk.component.adexpress.Is.Is.vDE r0 = r0.vDE()
            if (r0 != 0) goto L_0x000c
            r0 = 0
            return r0
        L_0x000c:
            java.util.concurrent.atomic.AtomicBoolean r0 = r12.rJU
            boolean r0 = r0.get()
            java.util.concurrent.atomic.AtomicBoolean r1 = r12.rJU
            r2 = 1
            r1.set(r2)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.bytedance.sdk.component.adexpress.Is.Is.Is r3 = com.bytedance.sdk.component.adexpress.Is.Is.Is.Is()
            com.bytedance.sdk.component.adexpress.Is.Is.vDE r4 = r3.vDE()
            java.lang.String r5 = "template_diff_new"
            r10 = 0
            r11 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r3 = r4.Is(r5, r6, r7, r8, r9, r10, r11)
            if (r3 == 0) goto L_0x00f1
        L_0x0033:
            boolean r4 = r3.moveToNext()     // Catch:{ all -> 0x00ee }
            if (r4 == 0) goto L_0x00ee
            java.lang.String r4 = "rit"
            int r4 = r3.getColumnIndex(r4)     // Catch:{ all -> 0x00ee }
            java.lang.String r4 = r3.getString(r4)     // Catch:{ all -> 0x00ee }
            java.lang.String r5 = "id"
            int r5 = r3.getColumnIndex(r5)     // Catch:{ all -> 0x00ee }
            java.lang.String r5 = r3.getString(r5)     // Catch:{ all -> 0x00ee }
            java.lang.String r6 = "md5"
            int r6 = r3.getColumnIndex(r6)     // Catch:{ all -> 0x00ee }
            java.lang.String r6 = r3.getString(r6)     // Catch:{ all -> 0x00ee }
            java.lang.String r7 = "url"
            int r7 = r3.getColumnIndex(r7)     // Catch:{ all -> 0x00ee }
            java.lang.String r7 = r3.getString(r7)     // Catch:{ all -> 0x00ee }
            java.lang.String r8 = "data"
            int r8 = r3.getColumnIndex(r8)     // Catch:{ all -> 0x00ee }
            java.lang.String r8 = r3.getString(r8)     // Catch:{ all -> 0x00ee }
            java.lang.String r9 = "version"
            int r9 = r3.getColumnIndex(r9)     // Catch:{ all -> 0x00ee }
            java.lang.String r9 = r3.getString(r9)     // Catch:{ all -> 0x00ee }
            java.lang.String r10 = "update_time"
            int r10 = r3.getColumnIndex(r10)     // Catch:{ all -> 0x00ee }
            long r10 = r3.getLong(r10)     // Catch:{ all -> 0x00ee }
            java.lang.Long r10 = java.lang.Long.valueOf(r10)     // Catch:{ all -> 0x00ee }
            com.bytedance.sdk.component.adexpress.Is.Eq.vDE r11 = new com.bytedance.sdk.component.adexpress.Is.Eq.vDE     // Catch:{ all -> 0x00ee }
            r11.<init>()     // Catch:{ all -> 0x00ee }
            com.bytedance.sdk.component.adexpress.Is.Eq.vDE r11 = r11.Is((java.lang.String) r4)     // Catch:{ all -> 0x00ee }
            com.bytedance.sdk.component.adexpress.Is.Eq.vDE r11 = r11.vDE(r5)     // Catch:{ all -> 0x00ee }
            com.bytedance.sdk.component.adexpress.Is.Eq.vDE r11 = r11.Eq(r6)     // Catch:{ all -> 0x00ee }
            com.bytedance.sdk.component.adexpress.Is.Eq.vDE r7 = r11.EM(r7)     // Catch:{ all -> 0x00ee }
            com.bytedance.sdk.component.adexpress.Is.Eq.vDE r7 = r7.eV(r8)     // Catch:{ all -> 0x00ee }
            com.bytedance.sdk.component.adexpress.Is.Eq.vDE r7 = r7.rJU(r9)     // Catch:{ all -> 0x00ee }
            com.bytedance.sdk.component.adexpress.Is.Eq.vDE r7 = r7.Is((java.lang.Long) r10)     // Catch:{ all -> 0x00ee }
            r1.add(r7)     // Catch:{ all -> 0x00ee }
            java.lang.Object r7 = r12.EM     // Catch:{ all -> 0x00ee }
            monitor-enter(r7)     // Catch:{ all -> 0x00ee }
            android.util.LruCache<java.lang.String, com.bytedance.sdk.component.adexpress.Is.Eq.vDE> r8 = r12.bTR     // Catch:{ all -> 0x00eb }
            int r9 = r1.size()     // Catch:{ all -> 0x00eb }
            int r9 = r9 - r2
            java.lang.Object r9 = r1.get(r9)     // Catch:{ all -> 0x00eb }
            r8.put(r5, r9)     // Catch:{ all -> 0x00eb }
            monitor-exit(r7)     // Catch:{ all -> 0x00eb }
            java.util.Set<java.lang.String> r7 = r12.Eq     // Catch:{ all -> 0x00ee }
            r7.add(r5)     // Catch:{ all -> 0x00ee }
            if (r0 != 0) goto L_0x0033
            com.bytedance.sdk.component.adexpress.Is.Is.Is r7 = com.bytedance.sdk.component.adexpress.Is.Is.Is.Is()     // Catch:{ all -> 0x00ee }
            com.bytedance.sdk.component.adexpress.Is.Is.eV r7 = r7.rJU()     // Catch:{ all -> 0x00ee }
            if (r7 == 0) goto L_0x0033
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.sdk.component.adexpress.Is.Eq.Eq> r7 = r12.eV     // Catch:{ all -> 0x00ee }
            if (r7 != 0) goto L_0x00d5
            java.util.concurrent.ConcurrentHashMap r7 = new java.util.concurrent.ConcurrentHashMap     // Catch:{ all -> 0x00ee }
            r7.<init>()     // Catch:{ all -> 0x00ee }
            r12.eV = r7     // Catch:{ all -> 0x00ee }
        L_0x00d5:
            if (r5 == 0) goto L_0x0033
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.sdk.component.adexpress.Is.Eq.Eq> r7 = r12.eV     // Catch:{ all -> 0x00ee }
            boolean r7 = r7.contains(r5)     // Catch:{ all -> 0x00ee }
            if (r7 != 0) goto L_0x0033
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.sdk.component.adexpress.Is.Eq.Eq> r7 = r12.eV     // Catch:{ all -> 0x00ee }
            com.bytedance.sdk.component.adexpress.Is.Eq.Eq r8 = new com.bytedance.sdk.component.adexpress.Is.Eq.Eq     // Catch:{ all -> 0x00ee }
            r8.<init>(r4, r5, r6)     // Catch:{ all -> 0x00ee }
            r7.put(r5, r8)     // Catch:{ all -> 0x00ee }
            goto L_0x0033
        L_0x00eb:
            r0 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x00ee }
            throw r0     // Catch:{ all -> 0x00ee }
        L_0x00ee:
            r3.close()
        L_0x00f1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.Is.vDE.rJU.vDE():java.util.List");
    }

    public void Is(vDE vde, boolean z) {
        if (vde != null && Is.Is().vDE() != null && !TextUtils.isEmpty(vde.vDE())) {
            Cursor Is2 = Is.Is().vDE().Is("template_diff_new", (String[]) null, "id=?", new String[]{vde.vDE()}, (String) null, (String) null, (String) null);
            boolean z2 = Is2 != null && Is2.getCount() > 0;
            String str = null;
            if (Is2 != null) {
                try {
                    if (Is2.moveToFirst()) {
                        str = Is2.getString(Is2.getColumnIndex("rit"));
                    }
                    Is2.close();
                } catch (Throwable unused) {
                }
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("rit", vde.Is());
            contentValues.put("id", vde.vDE());
            contentValues.put("md5", vde.Eq());
            contentValues.put("url", vde.EM());
            contentValues.put("data", vde.eV());
            contentValues.put(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, vde.rJU());
            contentValues.put("update_time", vde.bTR());
            if (z2) {
                Is.Is().vDE().Is("template_diff_new", contentValues, "id=?", new String[]{vde.vDE()});
            } else {
                Is.Is().vDE().Is("template_diff_new", contentValues);
            }
            synchronized (this.EM) {
                this.bTR.put(vde.vDE(), vde);
            }
            this.Eq.add(vde.vDE());
            if (!z) {
                try {
                    if (Is.Is().rJU() != null) {
                        if (this.eV == null) {
                            this.eV = new ConcurrentHashMap<>();
                        }
                        Eq eq = new Eq(vde.Is(), vde.vDE(), vde.Eq());
                        this.eV.put(vde.vDE(), eq);
                        if (str != null) {
                            Is.Is().rJU();
                            eq.vDE();
                        }
                        Is.Is().rJU();
                        vde.Is();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public void Is(Set<String> set) {
        if (set != null && !set.isEmpty() && Is.Is().vDE() != null) {
            String[] strArr = (String[]) set.toArray(new String[set.size()]);
            if (strArr.length > 0) {
                for (int i = 0; i < strArr.length; i++) {
                    EM(strArr[i]);
                    Is.Is().vDE().Is("template_diff_new", "id=?", new String[]{strArr[i]});
                    Eq(strArr[i]);
                }
            }
        }
    }
}
