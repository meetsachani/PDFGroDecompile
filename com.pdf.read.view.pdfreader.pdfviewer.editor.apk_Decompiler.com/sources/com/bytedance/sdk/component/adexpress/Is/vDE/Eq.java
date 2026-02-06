package com.bytedance.sdk.component.adexpress.Is.vDE;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.Is.Eq.Is;
import com.bytedance.sdk.component.bTR.vDE;
import com.bytedance.sdk.component.utils.eV;
import com.bytedance.sdk.component.utils.vW;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public abstract class Eq {
    public void Eq(List<Is.C0048Is> list) {
        if (list != null && !list.isEmpty()) {
            for (Is.C0048Is Is : list) {
                File file = new File(Is(), eV.Is(Is.Is()));
                File file2 = new File(file + ".tmp");
                if (file.exists()) {
                    try {
                        file.delete();
                    } catch (Throwable unused) {
                    }
                }
                if (file2.exists()) {
                    try {
                        file2.delete();
                    } catch (Throwable unused2) {
                    }
                }
            }
        }
    }

    public abstract File Is();

    public boolean Is(Map<String, Is> map) {
        if (map == null || map.size() == 0) {
            return false;
        }
        for (String str : map.keySet()) {
            Is is = map.get(str);
            if (is != null && !Is(is.rJU())) {
                return false;
            }
        }
        return true;
    }

    public List<Is.C0048Is> vDE(Is is, Is is2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (is2 == null || is2.rJU().isEmpty()) {
            arrayList2.addAll(is.rJU());
        } else if (is.rJU().isEmpty()) {
            arrayList.addAll(is2.rJU());
        } else {
            for (Is.C0048Is next : is.rJU()) {
                if (!(is2.rJU().contains(next) || next == null || next.Is() == null || next.vDE() == null)) {
                    arrayList2.add(next);
                }
            }
            for (Is.C0048Is next2 : is2.rJU()) {
                if (!is.rJU().contains(next2)) {
                    arrayList.add(next2);
                }
            }
        }
        if (!Is((List<Is.C0048Is>) arrayList2, (List<Is.C0048Is>) arrayList3)) {
            return null;
        }
        return arrayList;
    }

    /* JADX WARNING: Removed duplicated region for block: B:9:0x001a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean Is(java.util.List<com.bytedance.sdk.component.adexpress.Is.Eq.Is.C0048Is> r6) {
        /*
            r5 = this;
            r0 = 0
            if (r6 == 0) goto L_0x005b
            int r1 = r6.size()
            if (r1 <= 0) goto L_0x005b
            java.io.File r1 = r5.Is()
            if (r1 != 0) goto L_0x0010
            goto L_0x005b
        L_0x0010:
            java.util.Iterator r6 = r6.iterator()
        L_0x0014:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L_0x0059
            java.lang.Object r1 = r6.next()
            com.bytedance.sdk.component.adexpress.Is.Eq.Is$Is r1 = (com.bytedance.sdk.component.adexpress.Is.Eq.Is.C0048Is) r1
            java.lang.String r2 = r1.Is()
            java.lang.String r2 = com.bytedance.sdk.component.utils.eV.Is((java.lang.String) r2)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 == 0) goto L_0x002f
            return r0
        L_0x002f:
            java.io.File r3 = new java.io.File
            java.io.File r4 = r5.Is()
            r3.<init>(r4, r2)
            java.lang.String r2 = com.bytedance.sdk.component.utils.eV.Is((java.io.File) r3)
            boolean r4 = r3.exists()
            if (r4 == 0) goto L_0x0058
            boolean r3 = r3.isFile()
            if (r3 == 0) goto L_0x0058
            java.lang.String r3 = r1.vDE()
            if (r3 == 0) goto L_0x0058
            java.lang.String r1 = r1.vDE()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0014
        L_0x0058:
            return r0
        L_0x0059:
            r6 = 1
            return r6
        L_0x005b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.Is.vDE.Eq.Is(java.util.List):boolean");
    }

    public static boolean Eq(Is is, Is is2) {
        if (is != null) {
            try {
                if (!TextUtils.isEmpty(is.Eq())) {
                    if (is2 == null) {
                        return false;
                    }
                    String bTR = is.bTR();
                    String bTR2 = is2.bTR();
                    if ((!TextUtils.isEmpty(bTR2) && !bTR2.equals(bTR)) || Is(is.Eq(), is2.Eq())) {
                        return true;
                    }
                    Map<String, Is> Is = is.Is();
                    Map<String, Is> Is2 = is2.Is();
                    if (Is.isEmpty()) {
                        return !Is2.isEmpty();
                    }
                    if (Is2.isEmpty()) {
                        return false;
                    }
                    return Is(Is, Is2);
                }
            } catch (Throwable th) {
                th.getMessage();
                return false;
            }
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0020  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean Is(com.bytedance.sdk.component.adexpress.Is.Eq.Is.vDE r5) {
        /*
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L_0x0042
            java.io.File r1 = r4.Is()
            if (r1 != 0) goto L_0x000a
            goto L_0x0042
        L_0x000a:
            java.util.List r5 = r5.vDE()
            if (r5 == 0) goto L_0x0040
            int r1 = r5.size()
            if (r1 <= 0) goto L_0x0040
            java.util.Iterator r5 = r5.iterator()
        L_0x001a:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L_0x0040
            java.lang.Object r1 = r5.next()
            android.util.Pair r1 = (android.util.Pair) r1
            java.io.File r2 = new java.io.File
            java.io.File r3 = r4.Is()
            java.lang.Object r1 = r1.first
            java.lang.String r1 = (java.lang.String) r1
            r2.<init>(r3, r1)
            boolean r1 = r2.exists()
            if (r1 == 0) goto L_0x003f
            boolean r1 = r2.isFile()
            if (r1 != 0) goto L_0x001a
        L_0x003f:
            return r0
        L_0x0040:
            r5 = 1
            return r5
        L_0x0042:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.Is.vDE.Eq.Is(com.bytedance.sdk.component.adexpress.Is.Eq.Is$vDE):boolean");
    }

    public void vDE(List<Is.C0048Is> list) {
        if (list != null && !list.isEmpty()) {
            for (Is.C0048Is Is : list) {
                File file = new File(Is(), eV.Is(Is.Is()));
                File file2 = new File(file + ".tmp");
                if (file.exists()) {
                    try {
                        file.delete();
                    } catch (Throwable unused) {
                    }
                }
                if (file2.exists()) {
                    try {
                        file2.delete();
                    } catch (Throwable unused2) {
                    }
                }
            }
        }
    }

    public List<Is.C0048Is> Is(Is is, Is is2) {
        Map<String, Is> Is = is.Is();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (Is.size() == 0) {
            if (!(is2 == null || is2.Is().size() == 0)) {
                Map<String, Is> Is2 = is2.Is();
                for (String str : Is2.keySet()) {
                    Is is3 = Is2.get(str);
                    if (is3 != null) {
                        arrayList.addAll(is3.rJU());
                    }
                }
            }
        } else if (is2 != null && is2.Is().size() != 0) {
            Map<String, Is> Is3 = is2.Is();
            for (String next : Is.keySet()) {
                Is is4 = Is.get(next);
                Is is5 = Is3.get(next);
                if (is5 == null && is4 != null) {
                    arrayList2.addAll(is4.rJU());
                } else if (is4 == null && is5 != null) {
                    arrayList.addAll(is5.rJU());
                } else if (is4 != null) {
                    for (Is.C0048Is next2 : is4.rJU()) {
                        if (!(next2 == null || is5.rJU().contains(next2) || next2.vDE() == null || next2.Is() == null)) {
                            arrayList2.add(next2);
                        }
                    }
                    for (Is.C0048Is next3 : is5.rJU()) {
                        if (next3 != null && !is4.rJU().contains(next3)) {
                            arrayList.add(next3);
                        }
                    }
                }
            }
        } else if (Is.size() != 0) {
            for (String str2 : Is.keySet()) {
                Is is6 = Is.get(str2);
                if (is6 != null) {
                    arrayList2.addAll(is6.rJU());
                }
            }
        }
        if (!Is((List<Is.C0048Is>) arrayList2, (List<Is.C0048Is>) arrayList3)) {
            return null;
        }
        return arrayList;
    }

    public static void vDE(File file, Is is, String str) {
        if (is != null && file != null) {
            try {
                new File(file, str).delete();
            } catch (Throwable unused) {
            }
            if (is.rJU() != null) {
                for (Is.C0048Is Is : is.rJU()) {
                    try {
                        new File(file, eV.Is(Is.Is())).delete();
                    } catch (Throwable unused2) {
                    }
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x000a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean Is(java.util.List<com.bytedance.sdk.component.adexpress.Is.Eq.Is.C0048Is> r8, java.util.List<com.bytedance.sdk.component.adexpress.Is.Eq.Is.C0048Is> r9) {
        /*
            r7 = this;
            java.util.Iterator r8 = r8.iterator()
        L_0x0004:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L_0x0087
            java.lang.Object r0 = r8.next()
            com.bytedance.sdk.component.adexpress.Is.Eq.Is$Is r0 = (com.bytedance.sdk.component.adexpress.Is.Eq.Is.C0048Is) r0
            java.lang.String r1 = r0.Is()
            java.lang.String r2 = com.bytedance.sdk.component.utils.eV.Is((java.lang.String) r1)
            java.io.File r3 = new java.io.File
            java.io.File r4 = r7.Is()
            r3.<init>(r4, r2)
            java.io.File r4 = new java.io.File
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            java.lang.String r6 = ".tmp"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            boolean r5 = r3.exists()
            if (r5 == 0) goto L_0x0040
            r3.delete()     // Catch:{ all -> 0x0040 }
        L_0x0040:
            boolean r3 = r4.exists()
            if (r3 == 0) goto L_0x0049
            r4.delete()     // Catch:{ all -> 0x0049 }
        L_0x0049:
            com.bytedance.sdk.component.adexpress.Is.Is.Is r3 = com.bytedance.sdk.component.adexpress.Is.Is.Is.Is()
            com.bytedance.sdk.component.adexpress.Is.Is.Eq r3 = r3.Eq()
            com.bytedance.sdk.component.bTR.vDE.Is r3 = r3.rJU()
            r3.vDE(r1)
            java.io.File r1 = r7.Is()
            java.lang.String r1 = r1.getAbsolutePath()
            r3.Is(r1, r2)
            com.bytedance.sdk.component.bTR.vDE r1 = r3.Is()
            r9.add(r0)
            if (r1 == 0) goto L_0x0082
            boolean r0 = r1.rJU()
            if (r0 == 0) goto L_0x0082
            java.io.File r0 = r1.eV()
            if (r0 == 0) goto L_0x0082
            java.io.File r0 = r1.eV()
            boolean r0 = r0.exists()
            if (r0 != 0) goto L_0x0004
        L_0x0082:
            r7.Eq(r9)
            r8 = 0
            return r8
        L_0x0087:
            r8 = 1
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.Is.vDE.Eq.Is(java.util.List, java.util.List):boolean");
    }

    public boolean Is(String str) {
        File file = new File(Is().getAbsoluteFile(), C2371HISPj7KHQ7.OyIbF7L6XB(eV.Is(str), ".zip"));
        com.bytedance.sdk.component.bTR.vDE.Is rJU = com.bytedance.sdk.component.adexpress.Is.Is.Is.Is().Eq().rJU();
        rJU.vDE(str);
        rJU.Is(file.getParent(), file.getName());
        vDE Is = rJU.Is();
        if (Is.rJU() && Is.eV() != null && Is.eV().exists()) {
            File eV = Is.eV();
            try {
                vW.Is(eV.getAbsolutePath(), file.getParent());
                if (!eV.exists()) {
                    return true;
                }
                eV.delete();
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public void Is(int i) {
        if (com.bytedance.sdk.component.adexpress.Is.Is.Is.Is().EM() != null) {
            com.bytedance.sdk.component.adexpress.Is.Is.Is.Is().EM().Is(i);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0053 A[SYNTHETIC, Splitter:B:23:0x0053] */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void Is(java.io.File r2, com.bytedance.sdk.component.adexpress.Is.Eq.Is r3, java.lang.String r4) {
        /*
            if (r3 != 0) goto L_0x0003
            return
        L_0x0003:
            java.lang.String r3 = r3.nO()
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto L_0x000e
            return
        L_0x000e:
            java.io.File r0 = new java.io.File
            r0.<init>(r2, r4)
            java.io.File r2 = new java.io.File
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            java.lang.String r1 = ".tmp"
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            r2.<init>(r4)
            boolean r4 = r2.exists()
            if (r4 == 0) goto L_0x0032
            r2.delete()
        L_0x0032:
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch:{ all -> 0x0050 }
            r4.<init>(r2)     // Catch:{ all -> 0x0050 }
            java.lang.String r1 = "utf-8"
            byte[] r3 = r3.getBytes(r1)     // Catch:{ all -> 0x0051 }
            r4.write(r3)     // Catch:{ all -> 0x0051 }
            boolean r3 = r0.exists()     // Catch:{ all -> 0x0051 }
            if (r3 == 0) goto L_0x0049
            r0.delete()     // Catch:{ all -> 0x0051 }
        L_0x0049:
            r2.renameTo(r0)     // Catch:{ all -> 0x0051 }
            r4.close()     // Catch:{ IOException -> 0x004f }
        L_0x004f:
            return
        L_0x0050:
            r4 = 0
        L_0x0051:
            if (r4 == 0) goto L_0x0056
            r4.close()     // Catch:{ IOException -> 0x0056 }
        L_0x0056:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.Is.vDE.Eq.Is(java.io.File, com.bytedance.sdk.component.adexpress.Is.Eq.Is, java.lang.String):void");
    }

    private static boolean Is(Map<String, Is> map, Map<String, Is> map2) {
        if (map.size() != map2.size()) {
            return true;
        }
        for (String next : map2.keySet()) {
            Is is = map.get(next);
            if (is == null) {
                return true;
            }
            Is is2 = map2.get(next);
            if (is2 == null) {
                return false;
            }
            if (Is(is.Eq(), is2.Eq())) {
                return true;
            }
        }
        return false;
    }

    private static boolean Is(String str, String str2) {
        String[] split = str2.split("\\.");
        String[] split2 = str.split("\\.");
        int min = Math.min(split.length, split2.length);
        int i = 0;
        while (true) {
            if (i >= min) {
                break;
            }
            int length = split[i].length() - split2[i].length();
            if (length == 0) {
                int compareTo = split[i].compareTo(split2[i]);
                if (compareTo > 0) {
                    return true;
                }
                if (compareTo < 0) {
                    return false;
                }
                if (i != min - 1) {
                    i++;
                } else if (split.length > split2.length) {
                    return true;
                } else {
                    return false;
                }
            } else if (length > 0) {
                return true;
            }
        }
        return false;
    }

    @Deprecated
    public static boolean Is(Is is, String str) {
        if (is == null) {
            return true;
        }
        try {
            if (TextUtils.isEmpty(is.Eq())) {
                return true;
            }
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return Is(is.Eq(), str);
        } catch (Throwable unused) {
            return false;
        }
    }
}
