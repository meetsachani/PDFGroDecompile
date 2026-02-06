package com.ironsource;

import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public interface l9 {

    public static final class a implements l9 {
        private final boolean a;

        public a(boolean z) {
            this.a = z;
        }

        public void a() {
            th.a(hs.x, (Map<String, Object>) new oh().a(dc.y, Boolean.valueOf(this.a)).a());
        }
    }

    public static final class b implements l9 {
        private final boolean a;

        /* renamed from: b  reason: collision with root package name */
        private final long f4888b;
        @NotNull
        private final s9 c;

        public b(boolean z, long j, @NotNull s9 s9Var) {
            C8255OooO0o0.OooOOO0(s9Var, "currentTimeProvider");
            this.a = z;
            this.f4888b = j;
            this.c = s9Var;
        }

        public void a() {
            oh a2 = new oh().a(dc.y, Boolean.valueOf(this.a));
            if (this.f4888b > 0) {
                a2.a(dc.B, Long.valueOf(this.c.a() - this.f4888b));
            }
            th.a(hs.w, (Map<String, Object>) a2.a());
        }

        @NotNull
        public final s9 b() {
            return this.c;
        }
    }

    void a();
}
