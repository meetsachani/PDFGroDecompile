package com.ironsource;

import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class j7 implements k7 {

    public static final class a extends j7 {
        @NotNull
        private final b a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull b bVar) {
            super((C8263OyIbF7L6XB) null);
            C8255OooO0o0.OooOOO0(bVar, "firstReason");
            this.a = bVar;
        }

        public static /* synthetic */ a a(a aVar, b bVar, int i, Object obj) {
            if ((i & 1) != 0) {
                bVar = aVar.a;
            }
            return aVar.a(bVar);
        }

        @NotNull
        public final b d() {
            return this.a;
        }

        @NotNull
        public final b e() {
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
            return "First(firstReason=" + this.a + ')';
        }

        @NotNull
        public final a a(@NotNull b bVar) {
            C8255OooO0o0.OooOOO0(bVar, "firstReason");
            return new a(bVar);
        }
    }

    public static abstract class b implements k7 {

        public static final class a extends b {
            @NotNull
            public static final a a = new a();

            private a() {
                super((C8263OyIbF7L6XB) null);
            }
        }

        /* renamed from: com.ironsource.j7$b$b  reason: collision with other inner class name */
        public static final class C0131b extends b {
            @NotNull
            public static final C0131b a = new C0131b();

            private C0131b() {
                super((C8263OyIbF7L6XB) null);
            }
        }

        public static final class c extends b {
            @NotNull
            public static final c a = new c();

            private c() {
                super((C8263OyIbF7L6XB) null);
            }
        }

        private b() {
        }

        @NotNull
        public String a() {
            if (this instanceof a) {
                return "PublisherLoadFail";
            }
            if (this instanceof C0131b) {
                return "PublisherLoadSuccess";
            }
            if (this instanceof c) {
                return "ResumeAutoRefresh";
            }
            throw new NoWhenBranchMatchedException();
        }

        public /* synthetic */ b(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public static final class c extends j7 {
        private final long a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final d f4851b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(long j, @NotNull d dVar) {
            super((C8263OyIbF7L6XB) null);
            C8255OooO0o0.OooOOO0(dVar, "recurringReason");
            this.a = j;
            this.f4851b = dVar;
        }

        @NotNull
        public final c a(long j, @NotNull d dVar) {
            C8255OooO0o0.OooOOO0(dVar, "recurringReason");
            return new c(j, dVar);
        }

        public final long d() {
            return this.a;
        }

        @NotNull
        public final d e() {
            return this.f4851b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.a == cVar.a && C8255OooO0o0.OooO0o(this.f4851b, cVar.f4851b);
        }

        @NotNull
        public final d f() {
            return this.f4851b;
        }

        public final long g() {
            return this.a;
        }

        public int hashCode() {
            return this.f4851b.hashCode() + (Long.hashCode(this.a) * 31);
        }

        @NotNull
        public String toString() {
            return "Recurring(reloadDuration=" + this.a + ", recurringReason=" + this.f4851b + ')';
        }

        public static /* synthetic */ c a(c cVar, long j, d dVar, int i, Object obj) {
            if ((i & 1) != 0) {
                j = cVar.a;
            }
            if ((i & 2) != 0) {
                dVar = cVar.f4851b;
            }
            return cVar.a(j, dVar);
        }
    }

    public static abstract class d implements k7 {

        public static final class a extends d {
            @NotNull
            public static final a a = new a();

            private a() {
                super((C8263OyIbF7L6XB) null);
            }
        }

        public static final class b extends d {
            @NotNull
            public static final b a = new b();

            private b() {
                super((C8263OyIbF7L6XB) null);
            }
        }

        public static final class c extends d {
            @NotNull
            public static final c a = new c();

            private c() {
                super((C8263OyIbF7L6XB) null);
            }
        }

        /* renamed from: com.ironsource.j7$d$d  reason: collision with other inner class name */
        public static final class C0132d extends d {
            @NotNull
            public static final C0132d a = new C0132d();

            private C0132d() {
                super((C8263OyIbF7L6XB) null);
            }
        }

        public static final class e extends d {
            @NotNull
            public static final e a = new e();

            private e() {
                super((C8263OyIbF7L6XB) null);
            }
        }

        public static final class f extends d {
            private final long a;

            public f(long j) {
                super((C8263OyIbF7L6XB) null);
                this.a = j;
            }

            @NotNull
            public final f a(long j) {
                return new f(j);
            }

            public final long c() {
                return this.a;
            }

            public final long d() {
                return this.a;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof f) && this.a == ((f) obj).a;
            }

            public int hashCode() {
                return Long.hashCode(this.a);
            }

            @NotNull
            public String toString() {
                return C0810OooO0o.OooO(new StringBuilder("ResumeVisibility(notVisibleDuration="), this.a, ')');
            }

            public static /* synthetic */ f a(f fVar, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = fVar.a;
                }
                return fVar.a(j);
            }
        }

        public static final class g extends d {
            @NotNull
            public static final g a = new g();

            private g() {
                super((C8263OyIbF7L6XB) null);
            }
        }

        public static final class h extends d {
            @NotNull
            public static final h a = new h();

            private h() {
                super((C8263OyIbF7L6XB) null);
            }
        }

        private d() {
        }

        @NotNull
        public String a() {
            if (this instanceof f) {
                return "ResumeVisibility";
            }
            if (this instanceof a) {
                return "PublisherLoadFail";
            }
            if (this instanceof b) {
                return "PublisherLoadSuccess";
            }
            if (this instanceof e) {
                return "ResumeAutoRefresh";
            }
            if (this instanceof c) {
                return "ReloadFailAfterTimer";
            }
            if (this instanceof C0132d) {
                return "ReloadSuccessAfterTimer";
            }
            if (this instanceof g) {
                return "TimerAfterReloadFail";
            }
            if (this instanceof h) {
                return "TimerAfterReloadSuccess";
            }
            throw new NoWhenBranchMatchedException();
        }

        public final long b() {
            if (this instanceof f) {
                return ((f) this).d();
            }
            return 0;
        }

        public /* synthetic */ d(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    private j7() {
    }

    @NotNull
    public String a() {
        if (this instanceof a) {
            return ((a) this).e().a();
        }
        if (this instanceof c) {
            return ((c) this).f().a();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final long b() {
        if (this instanceof a) {
            return 0;
        }
        if (this instanceof c) {
            return ((c) this).f().b();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final long c() {
        if (this instanceof a) {
            return 0;
        }
        if (this instanceof c) {
            return ((c) this).g();
        }
        throw new NoWhenBranchMatchedException();
    }

    public /* synthetic */ j7(C8263OyIbF7L6XB oyIbF7L6XB) {
        this();
    }
}
