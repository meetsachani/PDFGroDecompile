package com.bytedance.sdk.component.vDE.Is;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public abstract class PLq implements Cloneable {
    public long EM;
    public TimeUnit Eq;
    public List<Da> Is;
    public TimeUnit bTR;
    public TimeUnit eV;
    public long rJU;
    public long vDE;

    public PLq(Is is) {
        this.vDE = is.vDE;
        this.EM = is.EM;
        this.rJU = is.rJU;
        List<Da> list = is.Is;
        this.Eq = is.Eq;
        this.eV = is.eV;
        this.bTR = is.bTR;
        this.Is = list;
    }

    public abstract EM Is();

    public abstract vDE Is(eAq eaq);

    public Is vDE() {
        return new Is(this);
    }

    public static final class Is {
        public long EM;
        public TimeUnit Eq;
        public final List<Da> Is = new ArrayList();
        public TimeUnit bTR;
        public TimeUnit eV;
        public long rJU;
        public long vDE = 10000;

        public Is() {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.Eq = timeUnit;
            this.EM = 10000;
            this.eV = timeUnit;
            this.rJU = 10000;
            this.bTR = timeUnit;
        }

        public Is Eq(long j, TimeUnit timeUnit) {
            this.rJU = j;
            this.bTR = timeUnit;
            return this;
        }

        public Is Is(long j, TimeUnit timeUnit) {
            this.vDE = j;
            this.Eq = timeUnit;
            return this;
        }

        public Is vDE(long j, TimeUnit timeUnit) {
            this.EM = j;
            this.eV = timeUnit;
            return this;
        }

        public Is Is(Da da) {
            this.Is.add(da);
            return this;
        }

        public PLq Is() {
            return com.bytedance.sdk.component.vDE.Is.Is.Is.Is(this);
        }

        public Is(String str) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.Eq = timeUnit;
            this.EM = 10000;
            this.eV = timeUnit;
            this.rJU = 10000;
            this.bTR = timeUnit;
        }

        public Is(PLq pLq) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.Eq = timeUnit;
            this.EM = 10000;
            this.eV = timeUnit;
            this.rJU = 10000;
            this.bTR = timeUnit;
            this.vDE = pLq.vDE;
            this.Eq = pLq.Eq;
            this.EM = pLq.EM;
            this.eV = pLq.eV;
            this.rJU = pLq.rJU;
            this.bTR = pLq.bTR;
        }
    }
}
