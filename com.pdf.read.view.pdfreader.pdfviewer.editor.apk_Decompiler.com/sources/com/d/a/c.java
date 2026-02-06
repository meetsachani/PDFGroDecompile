package com.d.a;

import java.io.IOException;
import oOOO0O0O.o0O0o0.BsUTWEAMAI;

class c extends g {
    private final String d;

    public c(String str) {
        if (str != null) {
            this.d = str;
            return;
        }
        throw new NullPointerException("string is null");
    }

    public void a(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        bsUTWEAMAI.HISPj7KHQ7.write(this.d);
    }

    public double d() {
        return Double.parseDouble(this.d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return this.d.equals(((c) obj).d);
        }
        return false;
    }

    public int hashCode() {
        return this.d.hashCode();
    }

    public String toString() {
        return this.d;
    }
}
