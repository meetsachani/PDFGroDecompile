package com.dropbox.core;

import java.util.concurrent.TimeUnit;

public class u extends h {
    private final long a;

    public u(String str, String str2) {
        this(str, str2, 0, TimeUnit.MILLISECONDS);
    }

    public long a() {
        return this.a;
    }

    public u(String str, String str2, long j, TimeUnit timeUnit) {
        super(str, str2);
        this.a = timeUnit.toMillis(j);
    }
}
