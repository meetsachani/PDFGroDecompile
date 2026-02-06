package com.facebook.internal;

import java.io.FileOutputStream;
import java.io.OutputStream;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class OooO00o extends OutputStream {
    @NotNull
    private final C3563OooO0Oo callback;
    @NotNull
    private final OutputStream innerStream;

    public OooO00o(FileOutputStream fileOutputStream, FileLruCache$openPutStream$renameToTargetCallback$1 fileLruCache$openPutStream$renameToTargetCallback$1) {
        this.innerStream = fileOutputStream;
        this.callback = fileLruCache$openPutStream$renameToTargetCallback$1;
    }

    public final void close() {
        try {
            this.innerStream.close();
        } finally {
            this.callback.onClose();
        }
    }

    public final void flush() {
        this.innerStream.flush();
    }

    public final void write(byte[] bArr, int i, int i2) {
        C8255OooO0o0.OooOOO0(bArr, "buffer");
        this.innerStream.write(bArr, i, i2);
    }

    public final void write(byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "buffer");
        this.innerStream.write(bArr);
    }

    public final void write(int i) {
        this.innerStream.write(i);
    }
}
