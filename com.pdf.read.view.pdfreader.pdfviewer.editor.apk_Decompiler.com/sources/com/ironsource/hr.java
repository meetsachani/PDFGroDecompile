package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

abstract class hr {

    public static final class a extends hr {
        @NotNull
        private final IronSourceError a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull IronSourceError ironSourceError) {
            super((C8263OyIbF7L6XB) null);
            C8255OooO0o0.OooOOO0(ironSourceError, "error");
            this.a = ironSourceError;
        }

        public static /* synthetic */ a a(a aVar, IronSourceError ironSourceError, int i, Object obj) {
            if ((i & 1) != 0) {
                ironSourceError = aVar.a;
            }
            return aVar.a(ironSourceError);
        }

        @NotNull
        public final IronSourceError b() {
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
            return "Failure(error=" + this.a + ')';
        }

        @NotNull
        public final a a(@NotNull IronSourceError ironSourceError) {
            C8255OooO0o0.OooOOO0(ironSourceError, "error");
            return new a(ironSourceError);
        }

        @NotNull
        public final IronSourceError a() {
            return this.a;
        }
    }

    public static final class b extends hr {
        @NotNull
        private final r1 a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull r1 r1Var) {
            super((C8263OyIbF7L6XB) null);
            C8255OooO0o0.OooOOO0(r1Var, "adUnitCallback");
            this.a = r1Var;
        }

        public static /* synthetic */ b a(b bVar, r1 r1Var, int i, Object obj) {
            if ((i & 1) != 0) {
                r1Var = bVar.a;
            }
            return bVar.a(r1Var);
        }

        @NotNull
        public final r1 b() {
            return this.a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C8255OooO0o0.OooO0o(this.a, ((b) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(adUnitCallback=" + this.a + ')';
        }

        @NotNull
        public final b a(@NotNull r1 r1Var) {
            C8255OooO0o0.OooOOO0(r1Var, "adUnitCallback");
            return new b(r1Var);
        }

        @NotNull
        public final r1 a() {
            return this.a;
        }
    }

    private hr() {
    }

    public /* synthetic */ hr(C8263OyIbF7L6XB oyIbF7L6XB) {
        this();
    }
}
