package com.mbridge.msdk.tracker.network.toolbox;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

public final class g {
    private final int a;

    /* renamed from: b  reason: collision with root package name */
    private final List<com.mbridge.msdk.tracker.network.g> f6026b;
    private final int c;
    private final InputStream d;
    private final byte[] e;

    public g(int i, List<com.mbridge.msdk.tracker.network.g> list) {
        this(i, list, -1, (InputStream) null);
    }

    public final InputStream a() {
        InputStream inputStream = this.d;
        if (inputStream != null) {
            return inputStream;
        }
        if (this.e != null) {
            return new ByteArrayInputStream(this.e);
        }
        return null;
    }

    public final int b() {
        return this.c;
    }

    public final List<com.mbridge.msdk.tracker.network.g> c() {
        return Collections.unmodifiableList(this.f6026b);
    }

    public final int d() {
        return this.a;
    }

    public g(int i, List<com.mbridge.msdk.tracker.network.g> list, int i2, InputStream inputStream) {
        this.a = i;
        this.f6026b = list;
        this.c = i2;
        this.d = inputStream;
        this.e = null;
    }
}
