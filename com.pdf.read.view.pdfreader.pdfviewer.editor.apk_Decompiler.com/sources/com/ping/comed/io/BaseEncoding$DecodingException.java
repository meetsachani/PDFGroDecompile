package com.ping.comed.io;

import java.io.IOException;

public final class BaseEncoding$DecodingException extends IOException {
    public BaseEncoding$DecodingException(String str) {
        super(str);
    }

    public BaseEncoding$DecodingException(Throwable th) {
        initCause(th);
    }
}
