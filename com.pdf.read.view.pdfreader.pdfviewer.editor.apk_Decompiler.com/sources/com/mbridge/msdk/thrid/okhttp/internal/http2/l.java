package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.mbridge.msdk.thrid.okio.e;
import java.io.IOException;
import java.util.List;

public interface l {
    public static final l a = new a();

    public static class a implements l {
        public void a(int i, b bVar) {
        }

        public boolean a(int i, List<c> list) {
            return true;
        }

        public boolean a(int i, List<c> list, boolean z) {
            return true;
        }

        public boolean a(int i, e eVar, int i2, boolean z) throws IOException {
            eVar.skip((long) i2);
            return true;
        }
    }

    void a(int i, b bVar);

    boolean a(int i, e eVar, int i2, boolean z) throws IOException;

    boolean a(int i, List<c> list);

    boolean a(int i, List<c> list, boolean z);
}
