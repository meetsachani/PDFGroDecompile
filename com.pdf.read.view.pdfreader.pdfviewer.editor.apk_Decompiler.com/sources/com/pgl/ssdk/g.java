package com.pgl.ssdk;

import com.pgl.ssdk.c;
import java.io.IOException;
import java.nio.ByteBuffer;

public class g {

    public static class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    public static ByteBuffer a(ByteBuffer byteBuffer) throws a {
        return h.b(byteBuffer);
    }

    public static byte[] b(ByteBuffer byteBuffer) throws a {
        return h.c(byteBuffer);
    }

    public static i a(q qVar, c.a aVar, int i) throws IOException, a {
        try {
            return h.a(qVar, (t) aVar, i);
        } catch (j e) {
            throw new a(e.getMessage());
        }
    }
}
