package com.d.a;

import java.io.IOException;
import oOOO0O0O.o0O0o0.BsUTWEAMAI;

class f extends g {
    private final String d;

    public f(String str) {
        if (str != null) {
            this.d = str;
            return;
        }
        throw new NullPointerException("string is null");
    }

    public void a(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        bsUTWEAMAI.HISPj7KHQ7(this.d);
    }

    public boolean e() {
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return this.d.equals(((f) obj).d);
        }
        return false;
    }

    public String h() {
        return this.d;
    }

    public int hashCode() {
        return this.d.hashCode();
    }
}
