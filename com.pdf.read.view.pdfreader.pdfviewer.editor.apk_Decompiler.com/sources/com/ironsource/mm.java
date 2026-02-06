package com.ironsource;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.EmptyList;
import kotlin.text.Regex;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class mm {
    @Nullable
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final int f5001b;

    public mm(@Nullable String str, int i) {
        this.a = str;
        this.f5001b = i;
    }

    private final String b() {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        C8255OooO0o0.OooOO0o(stackTrace, "stackTrace");
        return String.format("%s %s", Arrays.copyOf(new Object[]{a(stackTrace, 4), b(stackTrace, 4)}, 2));
    }

    public final int a() {
        return this.f5001b;
    }

    @NotNull
    public final String c() {
        String str = this.a;
        if (str == null || str.length() == 0) {
            return b();
        }
        return b() + " - " + this.a;
    }

    private final String a(StackTraceElement[] stackTraceElementArr, int i) {
        Collection collection;
        Collection collection2;
        if (stackTraceElementArr.length <= i) {
            return "";
        }
        String className = stackTraceElementArr[i].getClassName();
        C8255OooO0o0.OooOO0o(className, "stackTrace[depth]\n              .className");
        List<String> split = new Regex("\\.").split(className, 0);
        if (!split.isEmpty()) {
            ListIterator<String> listIterator = split.listIterator(split.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        collection = OooOO0.o0000o(split, listIterator.nextIndex() + 1);
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        collection = EmptyList.INSTANCE;
        String[] strArr = (String[]) collection.toArray(new String[0]);
        String str = strArr[strArr.length - 1];
        if (!oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(str, "$", false)) {
            return str;
        }
        List<String> split2 = new Regex("\\$").split(str, 0);
        if (!split2.isEmpty()) {
            ListIterator<String> listIterator2 = split2.listIterator(split2.size());
            while (true) {
                if (listIterator2.hasPrevious()) {
                    if (listIterator2.previous().length() != 0) {
                        collection2 = OooOO0.o0000o(split2, listIterator2.nextIndex() + 1);
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        collection2 = EmptyList.INSTANCE;
        return ((String[]) collection2.toArray(new String[0]))[0];
    }

    private final String b(StackTraceElement[] stackTraceElementArr, int i) {
        Collection collection;
        int i2;
        Collection collection2;
        Collection collection3;
        if (stackTraceElementArr.length <= i) {
            return "";
        }
        String className = stackTraceElementArr[i].getClassName();
        C8255OooO0o0.OooOO0o(className, "stackTrace[depth]\n              .className");
        List<String> split = new Regex("\\.").split(className, 0);
        if (!split.isEmpty()) {
            ListIterator<String> listIterator = split.listIterator(split.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        collection = OooOO0.o0000o(split, listIterator.nextIndex() + 1);
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        collection = EmptyList.INSTANCE;
        String[] strArr = (String[]) collection.toArray(new String[0]);
        String str = strArr[strArr.length - 1];
        if (oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(str, "$", false)) {
            List<String> split2 = new Regex("\\$").split(str, 0);
            if (!split2.isEmpty()) {
                ListIterator<String> listIterator2 = split2.listIterator(split2.size());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        if (listIterator2.previous().length() != 0) {
                            collection3 = OooOO0.o0000o(split2, listIterator2.nextIndex() + 1);
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            collection3 = EmptyList.INSTANCE;
            return ((String[]) collection3.toArray(new String[0]))[1] + '.' + stackTraceElementArr[i].getMethodName();
        }
        String methodName = stackTraceElementArr[i].getMethodName();
        C8255OooO0o0.OooOO0o(methodName, "stackTrace[depth].methodName");
        if (!oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(methodName, "$", false) || stackTraceElementArr.length <= (i2 = i + 1)) {
            String methodName2 = stackTraceElementArr[i].getMethodName();
            C8255OooO0o0.OooOO0o(methodName2, "stackTrace[depth].methodName");
            return methodName2;
        }
        String className2 = stackTraceElementArr[i2].getClassName();
        C8255OooO0o0.OooOO0o(className2, "stackTrace[depth + 1]\n                .className");
        List<String> split3 = new Regex("\\$").split(className2, 0);
        if (!split3.isEmpty()) {
            ListIterator<String> listIterator3 = split3.listIterator(split3.size());
            while (true) {
                if (listIterator3.hasPrevious()) {
                    if (listIterator3.previous().length() != 0) {
                        collection2 = OooOO0.o0000o(split3, listIterator3.nextIndex() + 1);
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        collection2 = EmptyList.INSTANCE;
        String[] strArr2 = (String[]) collection2.toArray(new String[0]);
        if (strArr2.length > 1) {
            return strArr2[1] + '.' + stackTraceElementArr[i2].getMethodName();
        }
        String methodName3 = stackTraceElementArr[i2].getMethodName();
        C8255OooO0o0.OooOO0o(methodName3, "{\n              stackTra….methodName\n            }");
        return methodName3;
    }
}
