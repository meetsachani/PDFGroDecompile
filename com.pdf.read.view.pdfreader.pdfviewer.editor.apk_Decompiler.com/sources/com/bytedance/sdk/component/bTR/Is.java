package com.bytedance.sdk.component.bTR;

import android.os.Bundle;
import com.bytedance.sdk.component.bTR.Eq.Eq;
import com.bytedance.sdk.component.bTR.vDE.EM;
import com.bytedance.sdk.component.bTR.vDE.vDE;
import com.bytedance.sdk.component.vDE.Is.Da;
import com.bytedance.sdk.component.vDE.Is.Is.Is.eV;
import com.bytedance.sdk.component.vDE.Is.PLq;
import com.ironsource.e4;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class Is {
    private static eV Is;
    private PLq vDE;

    /* renamed from: com.bytedance.sdk.component.bTR.Is$Is  reason: collision with other inner class name */
    public static final class C0052Is {
        final List<Da> EM = new ArrayList();
        int Eq = 10000;
        int Is = 10000;
        /* access modifiers changed from: private */
        public Set<String> eV;
        /* access modifiers changed from: private */
        public Bundle rJU;
        int vDE = 10000;

        public C0052Is Eq(long j, TimeUnit timeUnit) {
            this.Eq = Is(e4.f, j, timeUnit);
            return this;
        }

        public C0052Is Is(boolean z) {
            return this;
        }

        public C0052Is vDE(long j, TimeUnit timeUnit) {
            this.vDE = Is(e4.f, j, timeUnit);
            return this;
        }

        public C0052Is Is(long j, TimeUnit timeUnit) {
            this.Is = Is(e4.f, j, timeUnit);
            return this;
        }

        public C0052Is Is(Da da) {
            this.EM.add(da);
            return this;
        }

        private static int Is(String str, long j, TimeUnit timeUnit) {
            int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
            if (i < 0) {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.OyIbF7L6XB(str, " < 0"));
            } else if (timeUnit != null) {
                long millis = timeUnit.toMillis(j);
                if (millis > 2147483647L) {
                    throw new IllegalArgumentException(C2371HISPj7KHQ7.OyIbF7L6XB(str, " too large."));
                } else if (millis != 0 || i <= 0) {
                    return (int) millis;
                } else {
                    throw new IllegalArgumentException(C2371HISPj7KHQ7.OyIbF7L6XB(str, " too small."));
                }
            } else {
                throw new NullPointerException("unit == null");
            }
        }

        public Is Is() {
            return new Is(this);
        }
    }

    public static void Is() {
        Eq.Is(Eq.Is.DEBUG);
    }

    public static boolean eV() {
        eV eVVar = Is;
        if (eVVar == null) {
            return false;
        }
        return eVVar.Is();
    }

    public com.bytedance.sdk.component.bTR.vDE.Is EM() {
        return new com.bytedance.sdk.component.bTR.vDE.Is(this.vDE);
    }

    public vDE Eq() {
        return new vDE(this.vDE);
    }

    public PLq rJU() {
        return this.vDE;
    }

    public EM vDE() {
        return new EM(this.vDE);
    }

    private Is(C0052Is is) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        PLq.Is vDE2 = new PLq.Is().Is((long) is.Is, timeUnit).Eq((long) is.Eq, timeUnit).vDE((long) is.vDE, timeUnit);
        List<Da> list = is.EM;
        if (list != null && list.size() > 0) {
            for (Da Is2 : is.EM) {
                vDE2.Is(Is2);
            }
        }
        if (is.rJU != null) {
            Bundle unused = is.rJU;
        }
        Set unused2 = is.eV;
        this.vDE = vDE2.Is();
    }

    public static void Is(eV eVVar) {
        Is = eVVar;
    }
}
