package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface tm<T> {

    public static final class a<T> implements tm<T> {
        @NotNull
        private final IronSourceError a;

        public a(@NotNull IronSourceError ironSourceError) {
            C8255OooO0o0.OooOOO0(ironSourceError, "error");
            this.a = ironSourceError;
        }

        @NotNull
        public final IronSourceError a() {
            return this.a;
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
        public final a<T> a(@NotNull IronSourceError ironSourceError) {
            C8255OooO0o0.OooOOO0(ironSourceError, "error");
            return new a<>(ironSourceError);
        }

        public static /* synthetic */ a a(a aVar, IronSourceError ironSourceError, int i, Object obj) {
            if ((i & 1) != 0) {
                ironSourceError = aVar.a;
            }
            return aVar.a(ironSourceError);
        }
    }

    public static final class b<T> implements tm<T> {
        private final T a;

        public b(T t) {
            this.a = t;
        }

        public static /* synthetic */ b a(b bVar, T t, int i, Object obj) {
            if ((i & 1) != 0) {
                t = bVar.a;
            }
            return bVar.a(t);
        }

        public final T b() {
            return this.a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C8255OooO0o0.OooO0o(this.a, ((b) obj).a);
        }

        public int hashCode() {
            T t = this.a;
            if (t == null) {
                return 0;
            }
            return t.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(value=" + this.a + ')';
        }

        @NotNull
        public final b<T> a(T t) {
            return new b<>(t);
        }

        public final T a() {
            return this.a;
        }
    }
}
