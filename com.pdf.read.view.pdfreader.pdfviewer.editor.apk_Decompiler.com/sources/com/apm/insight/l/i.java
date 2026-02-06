package com.apm.insight.l;

import android.app.ActivityManager;

public final class i {
    private static a a = new b((byte) 0);

    public static class a {
        private a() {
        }

        public long a(ActivityManager.MemoryInfo memoryInfo) {
            return 0;
        }

        public /* synthetic */ a(byte b2) {
            this();
        }
    }

    public static class b extends a {
        private b() {
            super((byte) 0);
        }

        public final long a(ActivityManager.MemoryInfo memoryInfo) {
            return memoryInfo.totalMem;
        }

        public /* synthetic */ b(byte b2) {
            this();
        }
    }

    public static long a(ActivityManager.MemoryInfo memoryInfo) {
        return a.a(memoryInfo);
    }
}
