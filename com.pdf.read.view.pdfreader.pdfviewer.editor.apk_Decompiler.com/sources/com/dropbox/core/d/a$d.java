package com.dropbox.core.d;

import java.io.IOException;

public abstract class a$d extends IOException {
    public a$d(IOException iOException) {
        super(iOException);
    }

    /* renamed from: a */
    public IOException getCause() {
        return (IOException) super.getCause();
    }

    public String getMessage() {
        String message = super.getCause().getMessage();
        return message == null ? "" : message;
    }
}
