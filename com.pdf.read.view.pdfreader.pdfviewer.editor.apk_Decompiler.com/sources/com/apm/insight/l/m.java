package com.apm.insight.l;

import android.text.TextUtils;
import com.apm.insight.l.e;
import com.apm.insight.nativecrash.NativeImpl;
import com.ironsource.d9;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONObject;

public final class m {
    private static final StackTraceElement a = new StackTraceElement("", "", "", 0);

    public static class a {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public int f3219b;

        public a(int i, int i2) {
            this.a = i;
            this.f3219b = i2;
        }

        public final JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("start", this.a);
                jSONObject.put(TtmlNode.END, this.f3219b);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    public static String a(StackTraceElement[] stackTraceElementArr) {
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement a2 : stackTraceElementArr) {
            a(a2, sb);
        }
        return sb.toString();
    }

    public static StackTraceElement[] b(Throwable th) {
        ArrayList arrayList = new ArrayList();
        try {
            a(th, (List<StackTraceElement>) arrayList);
        } catch (Throwable unused) {
        }
        return (StackTraceElement[]) arrayList.toArray(new StackTraceElement[arrayList.size()]);
    }

    private static boolean c(String str) {
        Set<String> a2 = g.a();
        if (a2.contains(str)) {
            return true;
        }
        for (String next : a2) {
            if (!TextUtils.isEmpty(str) && str.startsWith(next)) {
                return true;
            }
        }
        return false;
    }

    public static boolean d(Throwable th) {
        if (th == null) {
            return false;
        }
        int i = 0;
        while (th != null) {
            try {
                if ((th instanceof OutOfMemoryError) && (th.getMessage().contains("allocate") || th.getMessage().contains("thrown"))) {
                    return true;
                }
                if (i > 20) {
                    return false;
                }
                i++;
                th = th.getCause();
            } catch (Throwable unused) {
                return true;
            }
        }
        return false;
    }

    public static StringBuilder a(StackTraceElement stackTraceElement, StringBuilder sb) {
        String className = stackTraceElement.getClassName();
        sb.append("  at ");
        sb.append(className);
        sb.append(".");
        sb.append(stackTraceElement.getMethodName());
        sb.append("(");
        sb.append(stackTraceElement.getFileName());
        sb.append(":");
        sb.append(stackTraceElement.getLineNumber());
        sb.append(")\n");
        return sb;
    }

    public static JSONObject b(String str) {
        try {
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            JSONObject jSONObject = new JSONObject();
            if (allStackTraces == null) {
                return null;
            }
            jSONObject.put("thread_all_count", allStackTraces.size());
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry next : allStackTraces.entrySet()) {
                JSONObject jSONObject2 = new JSONObject();
                Thread thread = (Thread) next.getKey();
                String name = thread.getName();
                if (!c(name) && (str == null || (!str.equals(name) && !name.startsWith(str) && !name.endsWith(str)))) {
                    jSONObject2.put("thread_name", thread.getName() + "(" + thread.getId() + ")");
                    StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) next.getValue();
                    if (stackTraceElementArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                            jSONArray2.put(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + "(" + stackTraceElement.getLineNumber() + ")");
                        }
                        jSONObject2.put("thread_stack", jSONArray2);
                        if (jSONArray2.length() <= 0) {
                        }
                    }
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("thread_stacks", jSONArray);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean c(Throwable th) {
        if (th == null) {
            return false;
        }
        int i = 0;
        while (th != null) {
            if (th instanceof OutOfMemoryError) {
                return true;
            }
            if (i > 20) {
                return false;
            }
            i++;
            try {
                th = th.getCause();
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static String a(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        try {
            a(th, printWriter);
            String stringWriter2 = stringWriter.toString();
            printWriter.close();
            return stringWriter2;
        } catch (Throwable unused) {
            printWriter.close();
            return "";
        }
    }

    public static String a(Throwable th, PrintStream printStream, e.a aVar) {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance(SameMD5.TAG);
        } catch (Throwable unused) {
            messageDigest = null;
        }
        e eVar = new e(printStream, messageDigest, aVar);
        try {
            a(th, (PrintWriter) eVar);
        } catch (Throwable unused2) {
        }
        eVar.close();
        if (messageDigest == null) {
            return null;
        }
        byte[] digest = messageDigest.digest();
        if (digest == null || digest.length <= 0) {
            return "";
        }
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        char[] cArr2 = new char[(digest.length << 1)];
        int i = 0;
        for (byte b2 : digest) {
            int i2 = i + 1;
            cArr2[i] = cArr[(b2 >>> 4) & 15];
            i += 2;
            cArr2[i2] = cArr[b2 & 15];
        }
        return new String(cArr2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0064  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a(java.lang.String r8) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            r1 = 0
            if (r0 == 0) goto L_0x0008
            return r1
        L_0x0008:
            java.io.File r0 = new java.io.File
            r0.<init>(r8)
            boolean r8 = r0.exists()
            if (r8 != 0) goto L_0x0014
            return r1
        L_0x0014:
            java.util.LinkedList r8 = new java.util.LinkedList
            r8.<init>()
            java.util.LinkedList r2 = new java.util.LinkedList
            r2.<init>()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r4 = 10
            r5 = 0
            java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch:{ all -> 0x005b }
            java.io.FileReader r7 = new java.io.FileReader     // Catch:{ all -> 0x005b }
            r7.<init>(r0)     // Catch:{ all -> 0x005b }
            r6.<init>(r7)     // Catch:{ all -> 0x005b }
            r0 = r5
        L_0x0031:
            java.lang.String r1 = r6.readLine()     // Catch:{ all -> 0x005a }
            if (r1 == 0) goto L_0x0056
            r7 = 256(0x100, float:3.59E-43)
            if (r0 > r7) goto L_0x0045
            r8.add(r1)     // Catch:{ all -> 0x005a }
            r3.append(r1)     // Catch:{ all -> 0x005a }
            r3.append(r4)     // Catch:{ all -> 0x005a }
            goto L_0x0053
        L_0x0045:
            r2.add(r1)     // Catch:{ all -> 0x005a }
            int r1 = r2.size()     // Catch:{ all -> 0x005a }
            if (r1 <= r7) goto L_0x0053
            r2.poll()     // Catch:{ all -> 0x005a }
            int r5 = r5 + 1
        L_0x0053:
            int r0 = r0 + 1
            goto L_0x0031
        L_0x0056:
            com.apm.insight.a.a((java.io.Closeable) r6)
            goto L_0x005e
        L_0x005a:
            r1 = r6
        L_0x005b:
            com.apm.insight.a.a((java.io.Closeable) r1)
        L_0x005e:
            boolean r8 = r2.isEmpty()
            if (r8 != 0) goto L_0x008a
            if (r5 == 0) goto L_0x0073
            java.lang.String r8 = "\t... skip "
            r3.append(r8)
            r3.append(r5)
            java.lang.String r8 = " lines\n"
            r3.append(r8)
        L_0x0073:
            java.util.Iterator r8 = r2.iterator()
        L_0x0077:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L_0x008a
            java.lang.Object r0 = r8.next()
            java.lang.String r0 = (java.lang.String) r0
            r3.append(r0)
            r3.append(r4)
            goto L_0x0077
        L_0x008a:
            java.lang.String r8 = r3.toString()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.l.m.a(java.lang.String):java.lang.String");
    }

    private static void b(Throwable th, int i) {
        th.getClass();
        String localizedMessage = th.getLocalizedMessage();
        try {
            NativeImpl.a(i, th.getClass().getName());
            if (localizedMessage != null) {
                NativeImpl.a(i, ": ");
                NativeImpl.a(i, localizedMessage);
            }
            NativeImpl.a(i, "\n");
        } catch (Throwable unused) {
        }
    }

    private static void a(StackTraceElement stackTraceElement, int i) {
        try {
            NativeImpl.a(i, "\tat ");
            NativeImpl.a(i, stackTraceElement.getClassName());
            NativeImpl.a(i, ".");
            NativeImpl.a(i, stackTraceElement.getMethodName());
            if (stackTraceElement.isNativeMethod()) {
                NativeImpl.a(i, "(Native Method)");
            } else if (stackTraceElement.getFileName() != null) {
                if (stackTraceElement.getLineNumber() >= 0) {
                    NativeImpl.a(i, "(");
                    NativeImpl.a(i, stackTraceElement.getFileName());
                    NativeImpl.a(i, ":");
                    NativeImpl.a(i, String.valueOf(stackTraceElement.getLineNumber()));
                    NativeImpl.a(i, ")");
                } else {
                    NativeImpl.a(i, "(");
                    NativeImpl.a(i, stackTraceElement.getFileName());
                    NativeImpl.a(i, ")");
                }
            } else if (stackTraceElement.getLineNumber() >= 0) {
                NativeImpl.a(i, "(Unknown Source:");
                NativeImpl.a(i, String.valueOf(stackTraceElement.getLineNumber()));
                NativeImpl.a(i, ")");
            } else {
                NativeImpl.a(i, "(Unknown Source)");
            }
            NativeImpl.a(i, "\n");
        } catch (Throwable unused) {
        }
    }

    private static void a(Throwable th, List<StackTraceElement> list) {
        if (th != null) {
            Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
            newSetFromMap.add(th);
            list.add(a);
            StackTraceElement[] stackTrace = th.getStackTrace();
            boolean z = stackTrace.length > 384;
            int length = stackTrace.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                StackTraceElement stackTraceElement = stackTrace[i];
                if (z && i2 > 256) {
                    list.add(a);
                    break;
                }
                list.add(stackTraceElement);
                i2++;
                i++;
            }
            if (z) {
                for (int length2 = stackTrace.length - 128; length2 < stackTrace.length; length2++) {
                    list.add(stackTrace[length2]);
                }
            }
            for (Throwable a2 : th.getSuppressed()) {
                a(a2, list, "\t", newSetFromMap, 128);
            }
            Throwable cause = th.getCause();
            if (cause != null) {
                a(cause, list, "", newSetFromMap, 128);
            }
        }
    }

    private static void a(Throwable th, List<StackTraceElement> list, String str, Set<Throwable> set, int i) {
        while (!set.contains(th)) {
            set.add(th);
            StackTraceElement[] stackTrace = th.getStackTrace();
            int i2 = 0;
            boolean z = stackTrace.length > i;
            list.add(a);
            int length = stackTrace.length;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                StackTraceElement stackTraceElement = stackTrace[i3];
                if (z && i4 > i) {
                    list.add(a);
                    break;
                }
                list.add(stackTraceElement);
                i4++;
                i3++;
            }
            if (z) {
                for (int length2 = stackTrace.length - (i / 2); length2 < stackTrace.length; length2++) {
                    list.add(stackTrace[length2]);
                }
            }
            Throwable[] suppressed = th.getSuppressed();
            int length3 = suppressed.length;
            while (true) {
                int i5 = 10;
                if (i2 >= length3) {
                    break;
                }
                Throwable th2 = suppressed[i2];
                String OyIbF7L6XB = C2371HISPj7KHQ7.OyIbF7L6XB(str, "\t");
                int i6 = i / 2;
                if (i6 > 10) {
                    i5 = i6;
                }
                a(th2, list, OyIbF7L6XB, set, i5);
                i2++;
            }
            th = th.getCause();
            if (th != null) {
                i /= 2;
                if (i <= 10) {
                    i = 10;
                }
            } else {
                return;
            }
        }
        list.add(a);
    }

    private static void a(Throwable th, PrintWriter printWriter) {
        if (th != null) {
            Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
            newSetFromMap.add(th);
            printWriter.println(th);
            StackTraceElement[] stackTrace = th.getStackTrace();
            boolean z = stackTrace.length > 384;
            int length = stackTrace.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                StackTraceElement stackTraceElement = stackTrace[i];
                if (z && i2 > 256) {
                    StringBuilder sb = new StringBuilder("\t... skip ");
                    sb.append((stackTrace.length - i2) - 128);
                    sb.append(" lines");
                    printWriter.println(sb.toString());
                    break;
                }
                printWriter.println("\tat ".concat(String.valueOf(stackTraceElement)));
                i2++;
                i++;
            }
            if (z) {
                for (int length2 = stackTrace.length - 128; length2 < stackTrace.length; length2++) {
                    printWriter.println("\tat " + stackTrace[length2]);
                }
            }
            for (Throwable a2 : th.getSuppressed()) {
                a(a2, printWriter, "Suppressed: ", "\t", newSetFromMap, 128);
            }
            Throwable cause = th.getCause();
            if (cause != null) {
                a(cause, printWriter, "Caused by: ", "", newSetFromMap, 128);
            }
        }
    }

    private static void a(Throwable th, int i, String str, String str2) {
        while (true) {
            StackTraceElement[] stackTrace = th.getStackTrace();
            try {
                NativeImpl.a(i, str2);
                NativeImpl.a(i, str);
            } catch (Throwable unused) {
            }
            b(th, i);
            for (StackTraceElement a2 : stackTrace) {
                a(a2, i);
            }
            for (Throwable a3 : th.getSuppressed()) {
                a(a3, i, "Suppressed: ", C2371HISPj7KHQ7.OyIbF7L6XB(str2, "\t"));
            }
            th = th.getCause();
            if (th != null) {
                str = "Caused by: ";
            } else {
                return;
            }
        }
    }

    private static void a(Throwable th, PrintWriter printWriter, String str, String str2, Set<Throwable> set, int i) {
        while (!set.contains(th)) {
            set.add(th);
            StackTraceElement[] stackTrace = th.getStackTrace();
            boolean z = stackTrace.length > i;
            printWriter.println(str2 + str + th);
            int length = stackTrace.length;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                StackTraceElement stackTraceElement = stackTrace[i2];
                if (z && i3 > i) {
                    printWriter.println("\t... skip " + ((stackTrace.length - i3) - (i / 2)) + " lines");
                    break;
                }
                printWriter.println("\tat ".concat(String.valueOf(stackTraceElement)));
                i3++;
                i2++;
            }
            if (z) {
                for (int length2 = stackTrace.length - (i / 2); length2 < stackTrace.length; length2++) {
                    printWriter.println("\tat " + stackTrace[length2]);
                }
            }
            for (Throwable a2 : th.getSuppressed()) {
                int i4 = i / 2;
                a(a2, printWriter, "Suppressed: ", C2371HISPj7KHQ7.OyIbF7L6XB(str2, "\t"), set, i4 > 10 ? i4 : 10);
            }
            th = th.getCause();
            if (th != null) {
                i /= 2;
                if (i <= 10) {
                    i = 10;
                }
                str = "Caused by: ";
            } else {
                return;
            }
        }
        printWriter.println("\t[CIRCULAR REFERENCE:" + th + d9.i.e);
    }

    private static boolean a(String str, String[] strArr) {
        if (strArr != null && !TextUtils.isEmpty(str)) {
            for (String contains : strArr) {
                if (str.contains(contains)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static JSONArray a(StackTraceElement[] stackTraceElementArr, String[] strArr) {
        a aVar = new a(-1, -1);
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < stackTraceElementArr.length; i++) {
            if (aVar.a == -1) {
                if (a(stackTraceElementArr[i].getClassName(), strArr)) {
                    aVar.a = i;
                    aVar.f3219b = i;
                }
            } else if (!a(stackTraceElementArr[i].getClassName(), strArr)) {
                aVar.f3219b = i;
                jSONArray.put(aVar.a());
                aVar = new a(-1, -1);
            }
        }
        if (aVar.a != -1) {
            aVar.f3219b = stackTraceElementArr.length;
            jSONArray.put(aVar.a());
        }
        return jSONArray;
    }

    public static JSONArray a(String[] strArr, String[] strArr2) {
        a aVar = new a(-1, -1);
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < strArr.length; i++) {
            if (aVar.a == -1) {
                if (a(strArr[i], strArr2)) {
                    aVar.a = i;
                    aVar.f3219b = i;
                }
            } else if (!a(strArr[i], strArr2)) {
                aVar.f3219b = i;
                jSONArray.put(aVar.a());
                aVar = new a(-1, -1);
            }
        }
        if (aVar.a != -1) {
            aVar.f3219b = strArr.length;
            jSONArray.put(aVar.a());
        }
        return jSONArray;
    }

    public static void a(Throwable th, int i) {
        if (th != null && i > 0) {
            try {
                b(th, i);
                for (StackTraceElement a2 : th.getStackTrace()) {
                    a(a2, i);
                }
                for (Throwable a3 : th.getSuppressed()) {
                    a(a3, i, "Suppressed: ", "\t");
                }
                Throwable cause = th.getCause();
                if (cause != null) {
                    a(cause, i, "Caused by: ", "");
                }
            } catch (Throwable unused) {
            }
        }
    }
}
