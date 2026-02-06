package com.bytedance.sdk.component.rJU.Is.Is.Is.Is;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.sdk.component.rJU.Is.Da;
import com.bytedance.sdk.component.rJU.Is.Eq.vDE;
import com.bytedance.sdk.component.rJU.Is.Is.Is.Eq;
import com.bytedance.sdk.component.rJU.Is.Is.eV;
import com.bytedance.sdk.component.rJU.Is.vDE.EM;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import org.json.JSONObject;

public class Is extends Eq {
    private com.bytedance.sdk.component.rJU.Is.EM.vDE.Is EM;
    private final Context Eq;
    protected List<String> Is = new ArrayList();

    public Is(Context context, com.bytedance.sdk.component.rJU.Is.EM.vDE.Is is) {
        super(context);
        this.Eq = context;
        this.EM = is;
        if (is == null) {
            this.EM = com.bytedance.sdk.component.rJU.Is.EM.vDE.Is.Eq();
        }
    }

    public byte EM() {
        return 0;
    }

    public byte Eq() {
        return 2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0031, code lost:
        if (r0 == null) goto L_0x0034;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0025, code lost:
        if (r0 != null) goto L_0x0027;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:?, code lost:
        r0.close();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int Is() {
        /*
            r10 = this;
            r0 = 0
            r1 = 0
            android.content.Context r2 = r10.eV()     // Catch:{ Exception -> 0x0031, all -> 0x0023 }
            java.lang.String r3 = r10.vDE()     // Catch:{ Exception -> 0x0031, all -> 0x0023 }
            java.lang.String r4 = "count(1)"
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch:{ Exception -> 0x0031, all -> 0x0023 }
            r8 = 0
            r9 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r0 = com.bytedance.sdk.component.rJU.Is.Is.Is.Eq.Is(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x0031, all -> 0x0023 }
            if (r0 == 0) goto L_0x0025
            r0.moveToFirst()     // Catch:{ Exception -> 0x0031, all -> 0x0023 }
            int r1 = r0.getInt(r1)     // Catch:{ Exception -> 0x0031, all -> 0x0023 }
            goto L_0x0025
        L_0x0023:
            r1 = move-exception
            goto L_0x002b
        L_0x0025:
            if (r0 == 0) goto L_0x0034
        L_0x0027:
            r0.close()     // Catch:{ Exception -> 0x0034 }
            goto L_0x0034
        L_0x002b:
            if (r0 == 0) goto L_0x0030
            r0.close()     // Catch:{ Exception -> 0x0030 }
        L_0x0030:
            throw r1
        L_0x0031:
            if (r0 == 0) goto L_0x0034
            goto L_0x0027
        L_0x0034:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Is.Is():int");
    }

    public String vDE() {
        eV EM2 = Da.bTR().EM();
        if (EM2 != null) {
            return EM2.vDE();
        }
        return null;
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

    public List<com.bytedance.sdk.component.rJU.Is.EM.Is> Is(int i, String str) {
        String[] strArr;
        String str2;
        byte b2;
        String str3;
        Cursor Is2;
        long Is3 = com.bytedance.sdk.component.rJU.Is.vDE.Is.Is(i, eV());
        vDE();
        if (Is3 <= 0) {
            Is3 = 1;
        } else if (Is3 > 100) {
            Is3 = 100;
        }
        String str4 = str + " DESC limit " + Is3;
        ArrayList arrayList = new ArrayList();
        this.Is.clear();
        long uQ = Da.bTR().uQ();
        if (uQ > 0) {
            strArr = new String[]{String.valueOf(System.currentTimeMillis() - uQ)};
            str2 = "gen_time>?";
        } else {
            str2 = null;
            strArr = null;
        }
        if (!com.bytedance.sdk.component.rJU.Is.Eq.Is.EM() || EM() != 3) {
            b2 = 3;
            str3 = "id";
            Is2 = Eq.Is(eV(), vDE(), new String[]{str3, "value", "encrypt"}, str2, strArr, (String) null, (String) null, str4);
        } else {
            b2 = 3;
            str3 = "id";
            Is2 = Eq.Is(eV(), vDE(), new String[]{"id", "value", "encrypt", "channel"}, str2, strArr, (String) null, (String) null, str4);
        }
        Cursor cursor = Is2;
        if (cursor != null) {
            try {
                com.bytedance.sdk.component.rJU.Is.eV YWK = Da.bTR().YWK();
                while (true) {
                    if (cursor.moveToNext()) {
                        try {
                            String string = cursor.getString(cursor.getColumnIndex(str3));
                            String string2 = cursor.getString(cursor.getColumnIndex("value"));
                            int i2 = cursor.getInt(cursor.getColumnIndex("encrypt"));
                            int i3 = (!com.bytedance.sdk.component.rJU.Is.Eq.Is.EM() || EM() != b2) ? 0 : cursor.getInt(cursor.getColumnIndex("channel"));
                            if (i2 == 1) {
                                try {
                                    string2 = YWK.Is(string2);
                                } catch (Throwable th) {
                                    th = th;
                                    th.getMessage();
                                }
                            }
                            if (TextUtils.isEmpty(string2)) {
                                this.Is.add(string);
                            } else if (arrayList.size() > 100) {
                                break;
                            } else {
                                JSONObject jSONObject = new JSONObject(string2);
                                com.bytedance.sdk.component.rJU.Is.EM.Is.Is is = new com.bytedance.sdk.component.rJU.Is.EM.Is.Is(string, jSONObject);
                                is.Is(EM());
                                is.vDE(Eq());
                                if (com.bytedance.sdk.component.rJU.Is.Eq.Is.EM() && EM() == b2) {
                                    is.Is(i3);
                                }
                                com.bytedance.sdk.component.rJU.Is.Eq.Is.Is(jSONObject, is);
                                arrayList.add(is);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            th.getMessage();
                        }
                    }
                }
            } finally {
                try {
                    cursor.close();
                    if (!this.Is.isEmpty()) {
                        Is(this.Is);
                        this.Is.clear();
                    }
                } catch (Exception unused) {
                }
            }
        }
        vDE();
        arrayList.size();
        return arrayList;
    }

    private void vDE(int i, long j) {
        if (j > 0 || i > 0) {
            Eq.Is(eV(), vDE(), "gen_time <? OR retry >?", new String[]{String.valueOf(System.currentTimeMillis() - j), String.valueOf(i)});
            vDE();
        }
    }

    public static String vDE(String str) {
        return OooOOO0.OooO00o("CREATE TABLE IF NOT EXISTS ", str, " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)");
    }

    public List<com.bytedance.sdk.component.rJU.Is.EM.Is> Is(String str) {
        com.bytedance.sdk.component.rJU.Is.EM.vDE.Is is = this.EM;
        if (is == null) {
            return new ArrayList();
        }
        return Is(is.vDE(), str);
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
        if (this.EM == null) {
            return false;
        }
        int Is2 = Is();
        int Is3 = this.EM.Is();
        vDE();
        if (!com.bytedance.sdk.component.rJU.Is.Eq.Is.Eq() || !(i == 1 || i == 2)) {
            if (Is2 >= Is3) {
                return true;
            }
            return false;
        } else if (Is2 > 0) {
            return true;
        } else {
            return false;
        }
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
