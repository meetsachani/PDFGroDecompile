package com.dropbox.core.e.g;

import com.dropbox.core.f;
import oOOO0O0O.o0O0o0O.OooO0OO;
import oOOO0O0O.o0O0oO.C3893OooOoOO;

public class j extends f {
    public final C3893OooOoOO a;

    public j(String str, String str2, OooO0OO oooO0OO, C3893OooOoOO oooOoOO) {
        super(str2, oooO0OO, f.a(str, oooO0OO, oooOoOO));
        if (oooOoOO != null) {
            this.a = oooOoOO;
            return;
        }
        throw new NullPointerException("errorValue");
    }
}
