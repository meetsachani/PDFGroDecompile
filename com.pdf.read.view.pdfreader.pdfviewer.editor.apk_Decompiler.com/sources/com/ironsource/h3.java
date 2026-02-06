package com.ironsource;

import com.ironsource.k3;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public interface h3 {

    public static final class a {
        @NotNull
        public static final C0129a a = new C0129a((C8263OyIbF7L6XB) null);

        /* renamed from: com.ironsource.h3$a$a  reason: collision with other inner class name */
        public static final class C0129a {
            private C0129a() {
            }

            @NotNull
            public final h3 a() {
                return new b(406, new ArrayList());
            }

            @NotNull
            public final h3 b(@NotNull l3... l3VarArr) {
                C8255OooO0o0.OooOOO0(l3VarArr, "entity");
                return new b(404, OooOO0O.o00o0O(Arrays.copyOf(l3VarArr, l3VarArr.length)));
            }

            @NotNull
            public final h3 c(@NotNull l3... l3VarArr) {
                C8255OooO0o0.OooOOO0(l3VarArr, "entity");
                return new b(409, OooOO0O.o00o0O(Arrays.copyOf(l3VarArr, l3VarArr.length)));
            }

            @NotNull
            public final h3 d(@NotNull l3... l3VarArr) {
                C8255OooO0o0.OooOOO0(l3VarArr, "entity");
                return new b(401, OooOO0O.o00o0O(Arrays.copyOf(l3VarArr, l3VarArr.length)));
            }

            @NotNull
            public final h3 e(@NotNull l3... l3VarArr) {
                C8255OooO0o0.OooOOO0(l3VarArr, "entity");
                return new b(408, OooOO0O.o00o0O(Arrays.copyOf(l3VarArr, l3VarArr.length)));
            }

            @NotNull
            public final h3 f(@NotNull l3... l3VarArr) {
                C8255OooO0o0.OooOOO0(l3VarArr, "entity");
                return new b(405, OooOO0O.o00o0O(Arrays.copyOf(l3VarArr, l3VarArr.length)));
            }

            public /* synthetic */ C0129a(C8263OyIbF7L6XB oyIbF7L6XB) {
                this();
            }

            @NotNull
            public final h3 a(@NotNull k3.j jVar, @NotNull k3.k kVar) {
                C8255OooO0o0.OooOOO0(jVar, IronSourceConstants.EVENTS_ERROR_CODE);
                C8255OooO0o0.OooOOO0(kVar, "errorReason");
                return new b(403, OooOO0O.o00o0O(jVar, kVar));
            }

            @NotNull
            public final h3 a(boolean z) {
                return z ? new b(410, new ArrayList()) : new b(411, new ArrayList());
            }

            @NotNull
            public final h3 a(@NotNull l3... l3VarArr) {
                C8255OooO0o0.OooOOO0(l3VarArr, "entity");
                return new b(407, OooOO0O.o00o0O(Arrays.copyOf(l3VarArr, l3VarArr.length)));
            }
        }

        public static final class b {
            @NotNull
            public static final b a = new b();

            /* renamed from: b  reason: collision with root package name */
            public static final int f4805b = 401;
            public static final int c = 403;
            public static final int d = 404;
            public static final int e = 405;
            public static final int f = 406;
            public static final int g = 407;
            public static final int h = 408;
            public static final int i = 409;
            public static final int j = 410;
            public static final int k = 411;

            private b() {
            }
        }

        @NotNull
        public static final h3 a() {
            return a.a();
        }

        @NotNull
        public static final h3 b(@NotNull l3... l3VarArr) {
            return a.b(l3VarArr);
        }

        @NotNull
        public static final h3 c(@NotNull l3... l3VarArr) {
            return a.c(l3VarArr);
        }

        @NotNull
        public static final h3 d(@NotNull l3... l3VarArr) {
            return a.d(l3VarArr);
        }

        @NotNull
        public static final h3 e(@NotNull l3... l3VarArr) {
            return a.e(l3VarArr);
        }

        @NotNull
        public static final h3 f(@NotNull l3... l3VarArr) {
            return a.f(l3VarArr);
        }

        @NotNull
        public static final h3 a(@NotNull k3.j jVar, @NotNull k3.k kVar) {
            return a.a(jVar, kVar);
        }

        @NotNull
        public static final h3 a(boolean z) {
            return a.a(z);
        }

        @NotNull
        public static final h3 a(@NotNull l3... l3VarArr) {
            return a.a(l3VarArr);
        }
    }

    public static final class b implements h3 {
        private final int a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final List<l3> f4806b;

        public b(int i, @NotNull List<l3> list) {
            C8255OooO0o0.OooOOO0(list, "arrayList");
            this.a = i;
            this.f4806b = list;
        }

        public void a(@NotNull o3 o3Var) {
            C8255OooO0o0.OooOOO0(o3Var, "analytics");
            o3Var.a(this.a, this.f4806b);
        }
    }

    public static final class c {
        @NotNull
        public static final a a = new a((C8263OyIbF7L6XB) null);

        public static final class a {
            private a() {
            }

            @NotNull
            public final h3 a() {
                return new b(201, new ArrayList());
            }

            @NotNull
            public final h3 b() {
                return new b(206, new ArrayList());
            }

            public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
                this();
            }

            @NotNull
            public final h3 a(@NotNull k3.j jVar, @NotNull k3.k kVar, @NotNull k3.f fVar) {
                C8255OooO0o0.OooOOO0(jVar, IronSourceConstants.EVENTS_ERROR_CODE);
                C8255OooO0o0.OooOOO0(kVar, "errorReason");
                C8255OooO0o0.OooOOO0(fVar, IronSourceConstants.EVENTS_DURATION);
                return new b(203, OooOO0O.o00o0O(jVar, kVar, fVar));
            }

            @NotNull
            public final h3 a(@NotNull k3.l lVar) {
                C8255OooO0o0.OooOOO0(lVar, IronSourceConstants.EVENTS_EXT1);
                return new b(207, OooOO0O.o00o0O(lVar));
            }

            @NotNull
            public final h3 a(@NotNull l3 l3Var) {
                C8255OooO0o0.OooOOO0(l3Var, IronSourceConstants.EVENTS_DURATION);
                return new b(202, OooOO0O.o00o0O(l3Var));
            }

            @NotNull
            public final h3 a(@NotNull l3... l3VarArr) {
                C8255OooO0o0.OooOOO0(l3VarArr, "entity");
                return new b(204, OooOO0O.o00o0O(Arrays.copyOf(l3VarArr, l3VarArr.length)));
            }
        }

        public static final class b {
            @NotNull
            public static final b a = new b();

            /* renamed from: b  reason: collision with root package name */
            public static final int f4807b = 201;
            public static final int c = 202;
            public static final int d = 203;
            public static final int e = 204;
            public static final int f = 205;
            public static final int g = 206;
            public static final int h = 207;

            private b() {
            }
        }

        @NotNull
        public static final h3 a() {
            return a.a();
        }

        @NotNull
        public static final h3 b() {
            return a.b();
        }

        @NotNull
        public static final h3 a(@NotNull k3.j jVar, @NotNull k3.k kVar, @NotNull k3.f fVar) {
            return a.a(jVar, kVar, fVar);
        }

        @NotNull
        public static final h3 a(@NotNull k3.l lVar) {
            return a.a(lVar);
        }

        @NotNull
        public static final h3 a(@NotNull l3 l3Var) {
            return a.a(l3Var);
        }

        @NotNull
        public static final h3 a(@NotNull l3... l3VarArr) {
            return a.a(l3VarArr);
        }
    }

    public static final class d {
        @NotNull
        public static final a a = new a((C8263OyIbF7L6XB) null);

        public static final class a {
            private a() {
            }

            @NotNull
            public final h3 a() {
                return new b(101, new ArrayList());
            }

            @NotNull
            public final h3 b() {
                return new b(112, new ArrayList());
            }

            @NotNull
            public final b c() {
                return new b(105, new ArrayList());
            }

            public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
                this();
            }

            @NotNull
            public final h3 a(@NotNull k3.f fVar) {
                C8255OooO0o0.OooOOO0(fVar, IronSourceConstants.EVENTS_DURATION);
                return new b(103, OooOO0O.o00o0O(fVar));
            }

            @NotNull
            public final h3 b(@NotNull l3... l3VarArr) {
                C8255OooO0o0.OooOOO0(l3VarArr, "entity");
                return new b(110, OooOO0O.o00o0O(Arrays.copyOf(l3VarArr, l3VarArr.length)));
            }

            @NotNull
            public final h3 a(@NotNull k3.j jVar, @NotNull k3.k kVar) {
                C8255OooO0o0.OooOOO0(jVar, IronSourceConstants.EVENTS_ERROR_CODE);
                C8255OooO0o0.OooOOO0(kVar, "errorReason");
                return new b(109, OooOO0O.o00o0O(jVar, kVar));
            }

            @NotNull
            public final h3 a(@NotNull k3.j jVar, @NotNull k3.k kVar, @NotNull k3.f fVar, @NotNull k3.l lVar) {
                C8255OooO0o0.OooOOO0(jVar, IronSourceConstants.EVENTS_ERROR_CODE);
                C8255OooO0o0.OooOOO0(kVar, "errorReason");
                C8255OooO0o0.OooOOO0(fVar, IronSourceConstants.EVENTS_DURATION);
                C8255OooO0o0.OooOOO0(lVar, "loaderState");
                return new b(104, OooOO0O.o00o0O(jVar, kVar, fVar, lVar));
            }

            @NotNull
            public final h3 a(@NotNull l3 l3Var) {
                C8255OooO0o0.OooOOO0(l3Var, IronSourceConstants.EVENTS_EXT1);
                return new b(111, OooOO0O.o00o0O(l3Var));
            }

            @NotNull
            public final h3 a(@NotNull l3... l3VarArr) {
                C8255OooO0o0.OooOOO0(l3VarArr, "entity");
                return new b(102, OooOO0O.o00o0O(Arrays.copyOf(l3VarArr, l3VarArr.length)));
            }
        }

        public static final class b {
            @NotNull
            public static final b a = new b();

            /* renamed from: b  reason: collision with root package name */
            public static final int f4808b = 101;
            public static final int c = 102;
            public static final int d = 103;
            public static final int e = 104;
            public static final int f = 105;
            public static final int g = 109;
            public static final int h = 110;
            public static final int i = 111;
            public static final int j = 112;

            private b() {
            }
        }

        @NotNull
        public static final h3 a() {
            return a.a();
        }

        @NotNull
        public static final h3 b() {
            return a.b();
        }

        @NotNull
        public static final b c() {
            return a.c();
        }

        @NotNull
        public static final h3 a(@NotNull k3.f fVar) {
            return a.a(fVar);
        }

        @NotNull
        public static final h3 b(@NotNull l3... l3VarArr) {
            return a.b(l3VarArr);
        }

        @NotNull
        public static final h3 a(@NotNull k3.j jVar, @NotNull k3.k kVar) {
            return a.a(jVar, kVar);
        }

        @NotNull
        public static final h3 a(@NotNull k3.j jVar, @NotNull k3.k kVar, @NotNull k3.f fVar, @NotNull k3.l lVar) {
            return a.a(jVar, kVar, fVar, lVar);
        }

        @NotNull
        public static final h3 a(@NotNull l3 l3Var) {
            return a.a(l3Var);
        }

        @NotNull
        public static final h3 a(@NotNull l3... l3VarArr) {
            return a.a(l3VarArr);
        }
    }

    void a(@NotNull o3 o3Var);
}
