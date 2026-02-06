package com.ironsource;

import com.facebook.login.LoginLogger;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface bf {

    public static final class a implements bf {
        @NotNull
        private final ye a;

        public a(@NotNull ye yeVar) {
            C8255OooO0o0.OooOOO0(yeVar, LoginLogger.EVENT_EXTRAS_FAILURE);
            this.a = yeVar;
        }

        public static /* synthetic */ a a(a aVar, ye yeVar, int i, Object obj) {
            if ((i & 1) != 0) {
                yeVar = aVar.a;
            }
            return aVar.a(yeVar);
        }

        @NotNull
        public final ye b() {
            return this.a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C8255OooO0o0.OooO0o(this.a, ((a) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Failure(failure=" + this.a + ')';
        }

        @NotNull
        public final a a(@NotNull ye yeVar) {
            C8255OooO0o0.OooOOO0(yeVar, LoginLogger.EVENT_EXTRAS_FAILURE);
            return new a(yeVar);
        }

        @NotNull
        public final ye a() {
            return this.a;
        }

        public void a(@NotNull cf cfVar) {
            C8255OooO0o0.OooOOO0(cfVar, "handler");
            cfVar.a(this.a);
        }
    }

    void a(@NotNull cf cfVar) {
        C8255OooO0o0.OooOOO0(cfVar, "handler");
    }
}
