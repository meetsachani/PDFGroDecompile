package com.bykv.vk.openvk.preload.geckox.f.a;

import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class c extends a {
    public c(File file) {
        super(file);
    }

    public final InputStream a(File file, String str) throws IOException {
        File file2 = new File(file, C2371HISPj7KHQ7.OooO0oO(new StringBuilder("res"), File.separator, str));
        if (file2.getCanonicalPath().startsWith(file.getCanonicalPath())) {
            GeckoLogger.d("gecko-debug-tag", "NormalFileLoader, file:", file2.getAbsolutePath());
            return new FileInputStream(file2.getCanonicalFile());
        }
        throw new IOException("file not found");
    }

    public final boolean b(File file, String str) throws IOException {
        return new File(file, C2371HISPj7KHQ7.OooO0oO(new StringBuilder("res"), File.separator, str)).exists();
    }
}
