package com.bykv.vk.openvk.preload.geckox.a.a;

import com.bykv.vk.openvk.preload.geckox.a.c;
import com.bykv.vk.openvk.preload.geckox.utils.b;
import java.io.File;
import java.util.List;

final class e extends b {
    public final void a(a aVar, File file, List<String> list) {
        super.a(aVar, file, list);
    }

    public final void a() {
        for (String file : this.e) {
            List<File> b2 = b.b(new File(this.d, file));
            if (b2 != null && b2.size() > this.c.a) {
                for (File next : b2.subList(0, b2.size() - this.c.a)) {
                    c.b(next.getAbsolutePath());
                    if (this.c.f4031b != null) {
                        next.getName();
                    }
                }
            }
        }
    }
}
