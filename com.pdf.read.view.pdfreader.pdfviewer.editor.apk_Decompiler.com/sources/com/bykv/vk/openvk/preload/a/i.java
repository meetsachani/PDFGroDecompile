package com.bykv.vk.openvk.preload.a;

import com.bykv.vk.openvk.preload.a.d.c;
import com.bykv.vk.openvk.preload.geckox.h.a;
import java.io.IOException;
import java.io.StringWriter;

public abstract class i {
    public Number a() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String b() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public boolean c() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            c cVar = new c(stringWriter);
            cVar.a(true);
            a.a(this, cVar);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
