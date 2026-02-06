package com.bykv.vk.openvk.preload.geckox.utils;

import java.io.File;
import java.io.FileFilter;

public final class g {
    public static Long a(File file) {
        File[] listFiles = file.listFiles(new FileFilter() {
            public final boolean accept(File file) {
                return file.isDirectory();
            }
        });
        Long l = null;
        if (!(listFiles == null || listFiles.length == 0)) {
            int length = listFiles.length;
            int i = 0;
            while (i < length) {
                try {
                    Long valueOf = Long.valueOf(listFiles[i].getName());
                    long longValue = valueOf.longValue();
                    if (l != null && longValue <= l.longValue()) {
                        i++;
                    } else {
                        l = valueOf;
                        i++;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return l;
    }
}
