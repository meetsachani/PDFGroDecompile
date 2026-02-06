package com.bytedance.sdk.component.vDE.Is;

import com.ironsource.ko;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class eAq {
    public PLq Is;
    public com.bytedance.sdk.component.Eq.Is.Is vDE = new com.bytedance.sdk.component.Eq.Is.Is();

    public static class Is {
        String Da;
        String EM;
        bTR Eq;
        Is Is;
        int bTR;
        Object eV;
        vZ rJU;
        Map<String, List<String>> vDE;

        public Is() {
            this.vDE = new HashMap();
        }

        public Is Is(Is is) {
            this.Is = is;
            return this;
        }

        public Is vDE(String str) {
            return Is(bTR.Eq(str));
        }

        public Is Is(String str) {
            this.Da = str;
            return this;
        }

        public Is vDE(String str, String str2) {
            if (!this.vDE.containsKey(str)) {
                this.vDE.put(str, new ArrayList());
            }
            this.vDE.get(str).add(str2);
            return this;
        }

        public Is(eAq eaq) {
            this.Eq = eaq.vDE();
            this.EM = eaq.Eq();
            this.vDE = eaq.EM();
            this.eV = eaq.Is();
            this.rJU = eaq.Da();
            this.Is = eaq.eV();
            this.bTR = eaq.bTR();
            this.Da = eaq.rJU();
        }

        public Is Is(int i) {
            this.bTR = i;
            return this;
        }

        public Is Is(Object obj) {
            this.eV = obj;
            return this;
        }

        public Is Is(bTR btr) {
            this.Eq = btr;
            return this;
        }

        public eAq vDE() {
            return new eAq() {
                public vZ Da() {
                    return Is.this.rJU;
                }

                public Map EM() {
                    return Is.this.vDE;
                }

                public String Eq() {
                    return Is.this.EM;
                }

                public Object Is() {
                    return Is.this.eV;
                }

                public int bTR() {
                    return Is.this.bTR;
                }

                public Is eV() {
                    return Is.this.Is;
                }

                public String rJU() {
                    return Is.this.Da;
                }

                public String toString() {
                    return "";
                }

                public bTR vDE() {
                    return Is.this.Eq;
                }
            };
        }

        public Is Is(String str, String str2) {
            return vDE(str, str2);
        }

        public Is Is() {
            return Is(ko.a, (vZ) null);
        }

        private Is Is(String str, vZ vZVar) {
            this.EM = str;
            this.rJU = vZVar;
            return this;
        }

        public Is Is(vZ vZVar) {
            return Is(ko.f4878b, vZVar);
        }
    }

    public vZ Da() {
        return null;
    }

    public abstract Map<String, List<String>> EM();

    public abstract String Eq();

    public abstract Object Is();

    public void Is(PLq pLq) {
        this.Is = pLq;
    }

    public Is VH() {
        return new Is(this);
    }

    public abstract int bTR();

    public abstract Is eV();

    public abstract String rJU();

    public abstract bTR vDE();
}
