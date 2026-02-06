package com.bytedance.sdk.component.vDE.Is;

import java.util.ArrayList;
import java.util.List;

public final class eV extends vZ {
    List<String> Is;
    List<String> vDE;

    public eV(List<String> list, List<String> list2) {
        this.Is = list;
        this.vDE = list2;
    }

    public static final class Is {
        private final List<String> Is = new ArrayList();
        private final List<String> vDE = new ArrayList();

        public Is Is(String str, String str2) {
            this.Is.add(str);
            this.vDE.add(str2);
            return this;
        }

        public eV Is() {
            return new eV(this.Is, this.vDE);
        }
    }
}
