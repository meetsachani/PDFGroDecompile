package com.tiktok.appevents;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

class TTCrashHandler$TTCrashReport implements Serializable {
    List<Monitor> reports = new ArrayList();

    public static class Monitor implements Serializable {
        public int attempt;
        public final String monitor;
        public long ts;

        public Monitor(String str, long j, int i) {
            this.monitor = str;
            this.ts = j;
            this.attempt = i;
        }
    }

    public void addReport(String str, long j, int i) {
        if (i < 2) {
            this.reports.add(new Monitor(str, j, i));
        }
    }
}
