package com.dropbox.core.e.g;

import com.dropbox.core.f;
import oOOO0O0O.o0O0o0O.OooO0OO;
import oOOO0O0O.o0O0oO.C3889OooOo0O;

public class e extends f {
    public final C3889OooOo0O a;

    public e(String str, String str2, OooO0OO oooO0OO, C3889OooOo0O oooOo0O) {
        super(str2, oooO0OO, f.a(str, oooO0OO, oooOo0O));
        if (oooOo0O != null) {
            this.a = oooOo0O;
            return;
        }
        throw new NullPointerException("errorValue");
    }
}
