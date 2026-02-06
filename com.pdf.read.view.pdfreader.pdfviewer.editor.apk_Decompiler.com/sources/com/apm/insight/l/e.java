package com.apm.insight.l;

import java.io.OutputStream;
import java.io.PrintWriter;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.security.MessageDigest;

public final class e extends PrintWriter {
    private MessageDigest a;

    /* renamed from: b  reason: collision with root package name */
    private Charset f3213b = null;
    private a c;

    public static class a {
        public boolean a(String str) {
            return true;
        }
    }

    public e(OutputStream outputStream, MessageDigest messageDigest, a aVar) {
        super(outputStream);
        this.a = messageDigest;
        this.c = aVar;
        if (messageDigest != null) {
            this.f3213b = Charset.defaultCharset();
        }
    }

    public final void write(char[] cArr, int i, int i2) {
        super.write(cArr, i, i2);
        MessageDigest messageDigest = this.a;
        if (messageDigest != null) {
            messageDigest.update(this.f3213b.encode(CharBuffer.wrap(cArr)).array());
        }
    }

    public final void write(int i) {
        super.write(i);
        MessageDigest messageDigest = this.a;
        if (messageDigest != null) {
            messageDigest.update((byte) i);
        }
    }

    public final void write(String str, int i, int i2) {
        super.write(str, i, i2);
        if (this.a != null) {
            a aVar = this.c;
            if (aVar == null || aVar.a(str)) {
                this.a.update(this.f3213b.encode(CharBuffer.wrap(str, i, i2 + i)).array());
            }
        }
    }
}
