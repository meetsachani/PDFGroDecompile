package com.bytedance.sdk.openadsdk.vDE;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class vDE extends Is {
    private volatile boolean EM;
    private int Eq = 3;
    private int vDE = 15;

    public vDE(int i, int i2) {
        if (i > 0) {
            this.vDE = i;
            this.Eq = i2;
            return;
        }
        throw new IllegalArgumentException("Max count must be positive number!");
    }

    private void EM(List<File> list) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    long vDE2 = vDE(list);
                    int size = list.size();
                    boolean Is = Is(vDE2, size);
                    if (!Is) {
                        TreeMap treeMap = new TreeMap();
                        for (File next : list) {
                            treeMap.put(Long.valueOf(next.lastModified()), next);
                        }
                        for (Map.Entry entry : treeMap.entrySet()) {
                            if (entry != null && !Is) {
                                ((Long) entry.getKey()).getClass();
                                File file = (File) entry.getValue();
                                long length = file.length();
                                if (file.delete()) {
                                    size--;
                                    vDE2 -= length;
                                }
                                if (Is(file, vDE2, size)) {
                                    return;
                                }
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void Eq(List<File> list) {
        long vDE2 = vDE(list);
        int size = list.size();
        if (!Is(vDE2, size)) {
            for (File next : list) {
                long length = next.length();
                if (next.delete()) {
                    size--;
                    vDE2 -= length;
                }
                if (Is(next, vDE2, size)) {
                    return;
                }
            }
        }
    }

    public boolean Is(long j, int i) {
        return i <= this.vDE;
    }

    public boolean Is(File file, long j, int i) {
        return i <= this.Eq;
    }

    public void Is(List<File> list) {
        if (this.EM) {
            EM(list);
            this.EM = false;
            return;
        }
        Eq(list);
    }

    public vDE(int i, int i2, boolean z) {
        if (i > 0) {
            this.vDE = i;
            this.Eq = i2;
            this.EM = z;
            return;
        }
        throw new IllegalArgumentException("Max count must be positive number!");
    }
}
