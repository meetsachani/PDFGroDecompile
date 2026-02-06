package com.bytedance.sdk.component.Da;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.utils.sWS;
import com.ironsource.d9;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class EM {
    private static int EM = 0;
    private static AtomicInteger Eq = new AtomicInteger(0);
    public static final String[] Is = {"com.bytedance.sdk", "com.bykv.vk", "com.ss", "tt_pangle"};
    private static int eV = 0;
    public static final String[] vDE = {"tt_pangle", "bd_tracker"};

    public static class Is {
        public String EM;
        public String Eq;
        public int Is;
        public String vDE;

        public Is(String str, int i, String str2, String str3) {
            this.Eq = str;
            this.Is = i;
            this.EM = str2;
            this.vDE = str3;
        }

        public void Is(int i) {
            this.Is = i;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ThreadModel{times=");
            sb.append(this.Is);
            sb.append(", name='");
            sb.append(this.vDE);
            sb.append("', lastStackStack='");
            return C2371HISPj7KHQ7.OooO0oO(sb, this.Eq, "'}");
        }

        public int Is() {
            return this.Is;
        }
    }

    public static void Is() {
        try {
            vDE();
        } catch (Throwable unused) {
        }
    }

    private static void vDE() {
        int i;
        String str;
        Eq VH = rJU.VH();
        if (VH != null) {
            int i2 = 1;
            int addAndGet = Eq.addAndGet(1);
            int i3 = rJU.Eq;
            if (i3 >= 0 && addAndGet % i3 == 0 && Looper.getMainLooper() != Looper.myLooper()) {
                Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
                HashMap hashMap = new HashMap();
                if (allStackTraces != null) {
                    boolean Is2 = sWS.Is();
                    int size = allStackTraces.size();
                    if (size > eV) {
                        eV = size;
                    }
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = allStackTraces.entrySet().iterator();
                    int i4 = 0;
                    int i5 = 0;
                    while (it2.hasNext()) {
                        Map.Entry next = it2.next();
                        i5 += i2;
                        Thread thread = (Thread) next.getKey();
                        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) next.getValue();
                        StringBuilder sb = new StringBuilder("\n");
                        if (Is2) {
                            sb.append("Thread Name is : " + thread.getName());
                            sb.append("\n");
                        }
                        int length = stackTraceElementArr.length;
                        String str2 = null;
                        int i6 = 0;
                        while (i6 < length) {
                            String stackTraceElement = stackTraceElementArr[i6].toString();
                            Iterator<Map.Entry<Thread, StackTraceElement[]>> it3 = it2;
                            if (Is2) {
                                sb.append(stackTraceElement + "\n");
                            }
                            if (TextUtils.isEmpty(str2)) {
                                if (!Is(stackTraceElement, Is)) {
                                    str = stackTraceElement;
                                    if (!Is(thread.getName(), vDE)) {
                                    }
                                } else {
                                    str = stackTraceElement;
                                }
                                i4++;
                                str2 = str;
                            }
                            i6++;
                            it2 = it3;
                        }
                        Iterator<Map.Entry<Thread, StackTraceElement[]>> it4 = it2;
                        if (Is2) {
                            if (!TextUtils.isEmpty(str2)) {
                                StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str2, d9.i.c);
                                OooOO0o.append(thread.getName());
                                String sb2 = OooOO0o.toString();
                                Is is = (Is) hashMap.get(sb2);
                                if (is != null) {
                                    i = 1;
                                    is.Is(is.Is() + 1);
                                } else {
                                    i = 1;
                                    is = new Is(sb2, 1, sb.toString(), thread.getName());
                                }
                                hashMap.put(sb2, is);
                            } else {
                                i = 1;
                            }
                            if (!TextUtils.isEmpty(sb.toString())) {
                                Log.e("PoolTaskStatistics", "Thread index = " + i5 + "   &&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                                Log.w("PoolTaskStatistics", sb.toString());
                            }
                        } else {
                            i = 1;
                        }
                        i2 = i;
                        it2 = it4;
                    }
                    if (i4 > EM) {
                        EM = i4;
                    }
                    if (Is2) {
                        StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i4, "SDK current threads=", ", SDK Max threads=");
                        OooOOO0.OooOOOo(OooOO0, EM, ", Application threads = ", size, ", Application max threads = ");
                        OooOO0.append(eV);
                        Log.e("PoolTaskStatistics", OooOO0.toString());
                        for (Map.Entry value : hashMap.entrySet()) {
                            Log.i("PoolTaskStatistics", ((Is) value.getValue()).toString());
                        }
                    }
                    VH.Is(new com.bytedance.sdk.component.Da.vDE.Is(i4, EM, size, eV));
                }
            }
        }
    }

    private static boolean Is(String str, String[] strArr) {
        if (!TextUtils.isEmpty(str) && strArr != null) {
            for (String contains : strArr) {
                if (str.contains(contains)) {
                    return true;
                }
            }
        }
        return false;
    }
}
