package com.dropbox.core.e.g;

import com.dropbox.core.f;
import oOOO0O0O.o0O0o0O.OooO0OO;
import oOOO0O0O.o0O0oO.C3904Oooo0o0;

public class u extends f {
    public final C3904Oooo0o0 a;

    public u(String str, String str2, OooO0OO oooO0OO, C3904Oooo0o0 oooo0o0) {
        super(str2, oooO0OO, f.a(str, oooO0OO, oooo0o0));
        if (oooo0o0 != null) {
            this.a = oooo0o0;
            return;
        }
        throw new NullPointerException("errorValue");
    }
}
