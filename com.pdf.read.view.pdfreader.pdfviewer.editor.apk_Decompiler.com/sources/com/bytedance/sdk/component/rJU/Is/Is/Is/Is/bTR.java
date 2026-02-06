package com.bytedance.sdk.component.rJU.Is.Is.Is.Is;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.rJU.Is.Da;
import com.bytedance.sdk.component.rJU.Is.EM.vDE.Is;
import com.bytedance.sdk.component.rJU.Is.Eq.vDE;
import com.bytedance.sdk.component.rJU.Is.Is.Is.Eq;
import com.bytedance.sdk.component.rJU.Is.vDE.EM;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;

public class bTR extends Eq {
    private Is Eq;
    protected List<String> Is = new ArrayList();

    public bTR(Context context, Is is) {
        super(context);
        this.Eq = is;
        if (is == null) {
            this.Eq = Is.Eq();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0028, code lost:
        if (r1 != null) goto L_0x0023;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0021, code lost:
        if (r1 != null) goto L_0x0023;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:?, code lost:
        r1.close();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int EM() {
        /*
            r9 = this;
            r0 = 0
            android.content.Context r1 = r9.eV()     // Catch:{ all -> 0x0027 }
            java.lang.String r2 = r9.vDE()     // Catch:{ all -> 0x0027 }
            java.lang.String r3 = "count(1)"
            java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch:{ all -> 0x0027 }
            r7 = 0
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r1 = com.bytedance.sdk.component.rJU.Is.Is.Is.Eq.Is(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0027 }
            if (r1 == 0) goto L_0x0021
            r1.moveToFirst()     // Catch:{ all -> 0x0028 }
            int r0 = r1.getInt(r0)     // Catch:{ all -> 0x0028 }
        L_0x0021:
            if (r1 == 0) goto L_0x002b
        L_0x0023:
            r1.close()     // Catch:{ Exception -> 0x002b }
            goto L_0x002b
        L_0x0027:
            r1 = 0
        L_0x0028:
            if (r1 == 0) goto L_0x002b
            goto L_0x0023
        L_0x002b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.rJU.Is.Is.Is.Is.bTR.EM():int");
    }

    public byte Eq() {
        return 2;
    }

    public byte Is() {
        return 1;
    }

    public long rJU() {
        return (long) com.bytedance.sdk.component.rJU.Is.bTR.Is.vDE();
    }

    public String vDE() {
        return Da.bTR().EM().EM();
    }

    public static String Eq(String str) {
        return OooOOO0.OooO00o("CREATE TABLE IF NOT EXISTS ", str, " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)");
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:8:0x0052 */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0052 A[LOOP:0: B:8:0x0052->B:35:0x0052, LOOP_START, SYNTHETIC, Splitter:B:8:0x0052] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<com.bytedance.sdk.component.rJU.Is.EM.Is> Is(int r11, java.lang.String r12) {
        /*
            r10 = this;
            android.content.Context r0 = r10.eV()
            long r0 = com.bytedance.sdk.component.rJU.Is.vDE.Is.Is(r11, r0)
            r2 = 0
            int r11 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r11 <= 0) goto L_0x0016
            r2 = 100
            int r11 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r11 <= 0) goto L_0x0018
            r0 = r2
            goto L_0x0018
        L_0x0016:
            r0 = 1
        L_0x0018:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r12)
            java.lang.String r12 = " DESC limit "
            r11.append(r12)
            r11.append(r0)
            java.lang.String r9 = r11.toString()
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.List<java.lang.String> r12 = r10.Is
            r12.clear()
            android.content.Context r2 = r10.eV()
            java.lang.String r3 = r10.vDE()
            java.lang.String r12 = "id"
            java.lang.String r0 = "value"
            java.lang.String r1 = "encrypt"
            java.lang.String[] r4 = new java.lang.String[]{r12, r0, r1}
            r7 = 0
            r8 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r2 = com.bytedance.sdk.component.rJU.Is.Is.Is.Eq.Is(r2, r3, r4, r5, r6, r7, r8, r9)
            if (r2 == 0) goto L_0x00dd
        L_0x0052:
            boolean r3 = r2.moveToNext()     // Catch:{ all -> 0x00c6 }
            if (r3 == 0) goto L_0x00b0
            int r3 = r2.getColumnIndex(r12)     // Catch:{ all -> 0x0052 }
            java.lang.String r3 = r2.getString(r3)     // Catch:{ all -> 0x0052 }
            int r4 = r2.getColumnIndex(r0)     // Catch:{ all -> 0x0052 }
            java.lang.String r4 = r2.getString(r4)     // Catch:{ all -> 0x0052 }
            int r5 = r2.getColumnIndex(r1)     // Catch:{ all -> 0x0052 }
            int r5 = r2.getInt(r5)     // Catch:{ all -> 0x0052 }
            r6 = 1
            if (r5 != r6) goto L_0x007f
            com.bytedance.sdk.component.rJU.Is.Da r5 = com.bytedance.sdk.component.rJU.Is.Da.bTR()     // Catch:{ all -> 0x0052 }
            com.bytedance.sdk.component.rJU.Is.eV r5 = r5.YWK()     // Catch:{ all -> 0x0052 }
            java.lang.String r4 = r5.Is((java.lang.String) r4)     // Catch:{ all -> 0x0052 }
        L_0x007f:
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch:{ all -> 0x0052 }
            if (r5 == 0) goto L_0x008b
            java.util.List<java.lang.String> r4 = r10.Is     // Catch:{ all -> 0x0052 }
            r4.add(r3)     // Catch:{ all -> 0x0052 }
            goto L_0x0052
        L_0x008b:
            int r5 = r11.size()     // Catch:{ all -> 0x0052 }
            r6 = 100
            if (r5 <= r6) goto L_0x0094
            goto L_0x00b0
        L_0x0094:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ all -> 0x0052 }
            r5.<init>(r4)     // Catch:{ all -> 0x0052 }
            com.bytedance.sdk.component.rJU.Is.EM.Is.Is r4 = new com.bytedance.sdk.component.rJU.Is.EM.Is.Is     // Catch:{ all -> 0x0052 }
            r4.<init>((java.lang.String) r3, (org.json.JSONObject) r5)     // Catch:{ all -> 0x0052 }
            byte r3 = r10.Eq()     // Catch:{ all -> 0x0052 }
            r4.vDE((byte) r3)     // Catch:{ all -> 0x0052 }
            byte r3 = r10.Is()     // Catch:{ all -> 0x0052 }
            r4.Is((byte) r3)     // Catch:{ all -> 0x0052 }
            r11.add(r4)     // Catch:{ all -> 0x0052 }
            goto L_0x0052
        L_0x00b0:
            r2.close()     // Catch:{ Exception -> 0x00dd }
            java.util.List<java.lang.String> r12 = r10.Is     // Catch:{ Exception -> 0x00dd }
            boolean r12 = r12.isEmpty()     // Catch:{ Exception -> 0x00dd }
            if (r12 != 0) goto L_0x00dd
            java.util.List<java.lang.String> r12 = r10.Is     // Catch:{ Exception -> 0x00dd }
            r10.Is((java.util.List<java.lang.String>) r12)     // Catch:{ Exception -> 0x00dd }
            java.util.List<java.lang.String> r12 = r10.Is     // Catch:{ Exception -> 0x00dd }
            r12.clear()     // Catch:{ Exception -> 0x00dd }
            goto L_0x00dd
        L_0x00c6:
            r11 = move-exception
            r2.close()     // Catch:{ Exception -> 0x00dc }
            java.util.List<java.lang.String> r12 = r10.Is     // Catch:{ Exception -> 0x00dc }
            boolean r12 = r12.isEmpty()     // Catch:{ Exception -> 0x00dc }
            if (r12 != 0) goto L_0x00dc
            java.util.List<java.lang.String> r12 = r10.Is     // Catch:{ Exception -> 0x00dc }
            r10.Is((java.util.List<java.lang.String>) r12)     // Catch:{ Exception -> 0x00dc }
            java.util.List<java.lang.String> r12 = r10.Is     // Catch:{ Exception -> 0x00dc }
            r12.clear()     // Catch:{ Exception -> 0x00dc }
        L_0x00dc:
            throw r11
        L_0x00dd:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.rJU.Is.Is.Is.Is.bTR.Is(int, java.lang.String):java.util.List");
    }

    public List<com.bytedance.sdk.component.rJU.Is.EM.Is> vDE(String str) {
        Is is = this.Eq;
        if (is == null) {
            return new ArrayList();
        }
        return Is(is.vDE(), str);
    }

    public void vDE(List<com.bytedance.sdk.component.rJU.Is.EM.Is> list) {
        if (list != null && list.size() != 0) {
            LinkedList linkedList = new LinkedList();
            for (com.bytedance.sdk.component.rJU.Is.EM.Is next : list) {
                linkedList.add(next.Eq());
                com.bytedance.sdk.component.rJU.Is.Eq.Is.nO(next);
            }
            vDE();
            linkedList.size();
            Eq.Is(eV(), "DELETE FROM " + vDE() + " WHERE " + Is("id", linkedList, 1000, true));
            Eq(linkedList);
        }
    }

    private void vDE(int i, long j) {
        Eq.Is(eV(), vDE(), "gen_time <? AND retry >?", new String[]{String.valueOf(System.currentTimeMillis() - j), String.valueOf(i)});
    }

    public void Is(List<String> list) {
        vDE();
        list.size();
        Eq.Is(eV(), "DELETE FROM " + vDE() + " WHERE " + Is("id", list, 1000, true));
        vDE.Is(EM.EM.UJ(), list.size());
        Eq(list);
    }

    public void Is(int i, long j) {
        vDE(i, j);
    }

    public boolean Is(int i) {
        if (this.Eq != null && EM() >= this.Eq.Is()) {
            return true;
        }
        return false;
    }

    private static String Is(String str, List<?> list, int i, boolean z) {
        int i2;
        String str2 = z ? " IN " : " NOT IN ";
        String str3 = z ? " OR " : " AND ";
        int min = Math.min(i, 1000);
        int size = list.size();
        if (size % min == 0) {
            i2 = size / min;
        } else {
            i2 = (size / min) + 1;
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * min;
            String Is2 = Is(TextUtils.join("','", list.subList(i4, Math.min(i4 + min, size))), "");
            if (i3 != 0) {
                sb.append(str3);
            }
            C0810OooO0o.OooOo00(sb, str, str2, "('", Is2);
            sb.append("')");
        }
        return Is(sb.toString(), C0810OooO0o.OooO0oo(str, str2, "('')"));
    }

    private static String Is(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }
}
