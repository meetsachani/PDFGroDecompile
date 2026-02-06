package com.ironsource;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface h1 {

    public static final class a implements h1 {
        @NotNull
        public static final C0128a c = new C0128a((C8263OyIbF7L6XB) null);
        @Nullable
        private final String a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f4803b;

        /* renamed from: com.ironsource.h1$a$a  reason: collision with other inner class name */
        public static final class C0128a {
            private C0128a() {
            }

            @NotNull
            public final a a(@Nullable String str) {
                return new a(str);
            }

            public /* synthetic */ C0128a(C8263OyIbF7L6XB oyIbF7L6XB) {
                this();
            }
        }

        public a() {
            this((String) null, 1, (C8263OyIbF7L6XB) null);
        }

        public static /* synthetic */ a a(a aVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.a;
            }
            return aVar.a(str);
        }

        @Nullable
        public final String b() {
            return this.a;
        }

        @Nullable
        public final String c() {
            return this.a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C8255OooO0o0.OooO0o(this.a, ((a) obj).a);
        }

        public int hashCode() {
            String str = this.a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return OooOOO0.OooO0OO(new StringBuilder("NotReady(reason="), this.a, ')');
        }

        public a(@Nullable String str) {
            this.a = str;
        }

        @NotNull
        public final a a(@Nullable String str) {
            return new a(str);
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
            this((i & 1) != 0 ? null : str);
        }

        public boolean a() {
            return this.f4803b;
        }
    }

    public static final class b implements h1 {
        @NotNull
        public static final b a = new b();

        /* renamed from: b  reason: collision with root package name */
        private static final boolean f4804b = true;

        private b() {
        }

        public boolean a() {
            return f4804b;
        }
    }

    boolean a();
}
