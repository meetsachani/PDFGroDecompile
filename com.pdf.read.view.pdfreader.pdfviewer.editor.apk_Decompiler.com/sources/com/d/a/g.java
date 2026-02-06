package com.d.a;

import com.itextpdf.text.pdf.PdfBoolean;
import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import oOOO0O0O.o0O0o0.BsUTWEAMAI;

public abstract class g implements Serializable {
    public static final g a = new b("true");

    /* renamed from: b  reason: collision with root package name */
    public static final g f4056b = new b(PdfBoolean.FALSE);
    public static final g c = new b("null");

    public static g a(long j) {
        return new c(Long.toString(j, 10));
    }

    public static g b(Reader reader) throws IOException {
        return new HISPj7KHQ7(reader, 1024).HISPj7KHQ7();
    }

    public static g e(String str) {
        try {
            return new HISPj7KHQ7(new StringReader(str), Math.max(10, Math.min(1024, str.length()))).HISPj7KHQ7();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static g f(String str) {
        return str == null ? c : new f(str);
    }

    public abstract void a(BsUTWEAMAI bsUTWEAMAI) throws IOException;

    public a c() {
        throw new UnsupportedOperationException("Not an array: " + toString());
    }

    public double d() {
        throw new UnsupportedOperationException("Not a number: " + toString());
    }

    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public d g() {
        throw new UnsupportedOperationException("Not an object: " + toString());
    }

    public String h() {
        throw new UnsupportedOperationException("Not a string: " + toString());
    }

    public int hashCode() {
        return super.hashCode();
    }

    public String toString() {
        StringWriter stringWriter = new StringWriter();
        try {
            a(new BsUTWEAMAI(stringWriter));
            return stringWriter.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void a(Writer writer) throws IOException {
        a(new BsUTWEAMAI(writer));
    }

    public boolean f() {
        return false;
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return false;
    }

    public boolean e() {
        return false;
    }
}
