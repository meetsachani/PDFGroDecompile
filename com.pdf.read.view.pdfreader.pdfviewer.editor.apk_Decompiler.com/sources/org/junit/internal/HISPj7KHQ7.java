package org.junit.internal;

import java.lang.reflect.Method;

public abstract class HISPj7KHQ7 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final String[] REFLECTION_METHOD_NAME_PREFIXES = {"sun.reflect.", "java.lang.reflect.", "jdk.internal.reflect.", "org.junit.rules.RunRules.<init>(", "org.junit.rules.RunRules.applyAll(", "org.junit.runners.RuleContainer.apply(", "junit.framework.TestCase.runBare("};
    private static final String[] TEST_FRAMEWORK_METHOD_NAME_PREFIXES = {"org.junit.runner.", "org.junit.runners.", "org.junit.experimental.runners.", "org.junit.internal.", "junit.extensions", "junit.framework", "junit.runner", "junit.textui"};
    private static final String[] TEST_FRAMEWORK_TEST_METHOD_NAME_PREFIXES = {"org.junit.internal.StackTracesTest"};
    private static final Method getSuppressed;

    static {
        Method method = null;
        try {
            method = Throwable.class.getMethod("getSuppressed", (Class[]) null);
        } catch (Throwable unused) {
        }
        getSuppressed = method;
    }

    public static boolean DxDJysLV5r(String str, String[] strArr) {
        for (String startsWith : strArr) {
            if (str.startsWith(startsWith)) {
                return true;
            }
        }
        return false;
    }

    public static boolean HISPj7KHQ7(String str) {
        return DxDJysLV5r(str, TEST_FRAMEWORK_METHOD_NAME_PREFIXES) && !DxDJysLV5r(str, TEST_FRAMEWORK_TEST_METHOD_NAME_PREFIXES);
    }

    public static boolean Wja3o2vx62(String str) {
        return DxDJysLV5r(str, REFLECTION_METHOD_NAME_PREFIXES);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00dd, code lost:
        if (((java.lang.Throwable[]) r1.invoke(r6, (java.lang.Object[]) null)).length != 0) goto L_0x00df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0128, code lost:
        r1 = r2.readLine();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x012c, code lost:
        if (r1 == null) goto L_0x0136;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x012e, code lost:
        r6.add(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0136, code lost:
        r6 = r6;
     */
    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0111 A[Catch:{  }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0140 A[LOOP:5: B:45:0x013a->B:47:0x0140, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0132 A[EDGE_INSN: B:56:0x0132->B:42:0x0132 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String eyd3OXAZgV(java.lang.Throwable r6) {
        /*
            java.lang.StackTraceElement[] r0 = r6.getStackTrace()
            java.util.List r0 = java.util.Arrays.asList(r0)
            int r1 = r0.size()
            org.junit.internal.Throwables$State r2 = org.junit.internal.Throwables$State.PROCESSING_OTHER_CODE
            oOOO0O0O.oOOO0o0O.Wja3o2vx62 r3 = new oOOO0O0O.oOOO0o0O.Wja3o2vx62
            r3.<init>(r0)
            java.util.Iterator r3 = r3.iterator()
        L_0x0017:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0087
            java.lang.Object r4 = r3.next()
            java.lang.StackTraceElement r4 = (java.lang.StackTraceElement) r4
            org.junit.internal.Throwables$State r2 = r2.processStackTraceElement(r4)
            org.junit.internal.Throwables$State r4 = org.junit.internal.Throwables$State.DONE
            if (r2 != r4) goto L_0x0084
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r1 + 2
            r2.<init>(r3)
            java.lang.String r3 = ""
            r2.add(r3)
            r3 = 0
            java.util.List r1 = r0.subList(r3, r1)
            java.util.Iterator r1 = r1.iterator()
        L_0x0040:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x005e
            java.lang.Object r3 = r1.next()
            java.lang.StackTraceElement r3 = (java.lang.StackTraceElement) r3
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "\tat "
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.add(r3)
            goto L_0x0040
        L_0x005e:
            java.lang.Throwable r1 = r6.getCause()
            if (r1 == 0) goto L_0x008b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "\t... "
            r1.<init>(r3)
            int r0 = r0.size()
            int r3 = r2.size()
            int r0 = r0 - r3
            r1.append(r0)
            java.lang.String r0 = " trimmed"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r2.add(r0)
            goto L_0x008b
        L_0x0084:
            int r1 = r1 + -1
            goto L_0x0017
        L_0x0087:
            java.util.List r2 = java.util.Collections.emptyList()
        L_0x008b:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L_0x00a3
            java.io.StringWriter r0 = new java.io.StringWriter
            r0.<init>()
            java.io.PrintWriter r1 = new java.io.PrintWriter
            r1.<init>(r0)
            r6.printStackTrace(r1)
            java.lang.String r6 = r0.toString()
            return r6
        L_0x00a3:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = r6.toString()
            r0.<init>(r1)
            java.util.Iterator r1 = r2.iterator()
        L_0x00b0:
            boolean r2 = r1.hasNext()
            java.lang.String r3 = "%s%n"
            if (r2 == 0) goto L_0x00ca
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r2 = java.lang.String.format(r3, r2)
            r0.append(r2)
            goto L_0x00b0
        L_0x00ca:
            java.lang.Throwable r1 = r6.getCause()
            if (r1 != 0) goto L_0x00df
            java.lang.reflect.Method r1 = getSuppressed
            if (r1 != 0) goto L_0x00d5
            goto L_0x0132
        L_0x00d5:
            r2 = 0
            java.lang.Object r1 = r1.invoke(r6, r2)     // Catch:{ all -> 0x0132 }
            java.lang.Throwable[] r1 = (java.lang.Throwable[]) r1     // Catch:{ all -> 0x0132 }
            int r1 = r1.length     // Catch:{ all -> 0x0132 }
            if (r1 == 0) goto L_0x0132
        L_0x00df:
            java.io.StringWriter r1 = new java.io.StringWriter
            r1.<init>()
            java.io.PrintWriter r2 = new java.io.PrintWriter
            r2.<init>(r1)
            r6.printStackTrace(r2)
            java.lang.String r1 = r1.toString()
            java.io.BufferedReader r2 = new java.io.BufferedReader
            java.io.StringReader r4 = new java.io.StringReader
            java.lang.String r6 = r6.toString()
            int r6 = r6.length()
            java.lang.String r6 = r1.substring(r6)
            r4.<init>(r6)
            r2.<init>(r4)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L_0x010b:
            java.lang.String r1 = r2.readLine()     // Catch:{  }
            if (r1 == 0) goto L_0x0132
            java.lang.String r4 = "Caused by: "
            boolean r4 = r1.startsWith(r4)     // Catch:{  }
            if (r4 != 0) goto L_0x0125
            java.lang.String r4 = r1.trim()     // Catch:{  }
            java.lang.String r5 = "Suppressed: "
            boolean r4 = r4.startsWith(r5)     // Catch:{  }
            if (r4 == 0) goto L_0x010b
        L_0x0125:
            r6.add(r1)     // Catch:{  }
        L_0x0128:
            java.lang.String r1 = r2.readLine()     // Catch:{  }
            if (r1 == 0) goto L_0x0136
            r6.add(r1)     // Catch:{  }
            goto L_0x0128
        L_0x0132:
            java.util.List r6 = java.util.Collections.emptyList()
        L_0x0136:
            java.util.Iterator r6 = r6.iterator()
        L_0x013a:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L_0x0152
            java.lang.Object r1 = r6.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r1 = java.lang.String.format(r3, r1)
            r0.append(r1)
            goto L_0x013a
        L_0x0152:
            java.lang.String r6 = r0.toString()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.junit.internal.HISPj7KHQ7.eyd3OXAZgV(java.lang.Throwable):java.lang.String");
    }
}
