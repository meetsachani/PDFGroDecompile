package com.bykv.vk.openvk.preload.geckox.utils;

import java.io.File;
import java.io.FileNotFoundException;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class BsPatch {
    static {
        System.loadLibrary("geckox_bspatch");
    }

    public static void a(File file, File file2, File file3, String str) throws Exception {
        if (!file.exists()) {
            throw new FileNotFoundException("full package not exist：" + file.getAbsolutePath());
        } else if (file2.exists()) {
            file3.mkdirs();
            File file4 = new File(file3, str);
            file4.delete();
            int patch = patch(file.getAbsolutePath(), file4.getAbsolutePath(), file2.getAbsolutePath());
            if (patch != 0) {
                StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(patch, "patch merged failed, code：", " full:");
                OooOO0.append(file.getAbsolutePath());
                OooOO0.append(" patch:");
                OooOO0.append(file2.getAbsolutePath());
                OooOO0.append(" dest:");
                OooOO0.append(file4.getAbsolutePath());
                throw new RuntimeException(OooOO0.toString());
            }
        } else {
            throw new FileNotFoundException("patch package not exist：" + file2.getAbsolutePath());
        }
    }

    private static native int patch(String str, String str2, String str3) throws Exception;
}
