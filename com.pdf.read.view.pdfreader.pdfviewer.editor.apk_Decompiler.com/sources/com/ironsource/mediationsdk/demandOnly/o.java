package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.nn;
import com.ironsource.ob;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public interface o extends ob<String> {

    public static final class a implements o {
        @NotNull
        private final String a;

        public a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "rowAdm");
            this.a = str;
        }

        @NotNull
        /* renamed from: b */
        public String a() {
            return this.a;
        }

        public <T> T a(@NotNull nn<String, T> nnVar) {
            C8255OooO0o0.OooOOO0(nnVar, "mapper");
            return nnVar.a(this.a);
        }
    }

    <T> T a(@NotNull nn<String, T> nnVar);
}
