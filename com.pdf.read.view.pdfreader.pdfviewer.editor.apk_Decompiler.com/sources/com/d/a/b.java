package com.d.a;

import java.io.IOException;
import oOOO0O0O.o0O0o0.BsUTWEAMAI;

class b extends g {
    private final String d;

    public b(String str) {
        this.d = str;
    }

    public void a(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        bsUTWEAMAI.HISPj7KHQ7.write(this.d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return this.d.equals(((b) obj).d);
        }
        return false;
    }

    public int hashCode() {
        return this.d.hashCode();
    }

    public String toString() {
        return this.d;
    }

    public boolean a() {
        return this == g.c;
    }
}
