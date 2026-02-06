package com.inmobi.media;

import java.io.Closeable;
import java.io.InputStream;

public final class K3 implements Closeable {
    public final InputStream[] a;

    public K3(InputStream[] inputStreamArr) {
        this.a = inputStreamArr;
    }

    public final void close() {
        for (InputStream a2 : this.a) {
            Wc.a((Closeable) a2);
        }
    }
}
