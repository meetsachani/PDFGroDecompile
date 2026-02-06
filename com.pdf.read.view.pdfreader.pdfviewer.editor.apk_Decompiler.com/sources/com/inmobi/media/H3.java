package com.inmobi.media;

import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;

public final class H3 extends FilterOutputStream {
    public final /* synthetic */ I3 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public H3(I3 i3, FileOutputStream fileOutputStream) {
        super(fileOutputStream);
        this.a = i3;
    }

    public final void close() {
        try {
            this.out.close();
        } catch (IOException unused) {
            this.a.c = true;
        }
    }

    public final void flush() {
        try {
            this.out.flush();
        } catch (IOException unused) {
            this.a.c = true;
        }
    }

    public final void write(int i) {
        try {
            this.out.write(i);
        } catch (IOException unused) {
            this.a.c = true;
        }
    }

    public final void write(byte[] bArr, int i, int i2) {
        try {
            this.out.write(bArr, i, i2);
        } catch (IOException unused) {
            this.a.c = true;
        }
    }
}
