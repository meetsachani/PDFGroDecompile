package com.ironsource;

import android.content.Context;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class lu implements i8 {
    @NotNull
    public static final a d = new a((C8263OyIbF7L6XB) null);
    public static final int e = -1;
    public static final long f = -1;
    @NotNull
    private final Context a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f4904b;
    @NotNull
    private final gi c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public lu(@NotNull Context context, @NotNull String str, @NotNull gi giVar) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "baseName");
        C8255OooO0o0.OooOOO0(giVar, "sdkSharedPref");
        this.a = context;
        this.f4904b = str;
        this.c = giVar;
    }

    private final Integer a(Integer num) {
        if (num != null && num.intValue() == -1) {
            return null;
        }
        return num;
    }

    @Nullable
    public Long b(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "identifier");
        return a(Long.valueOf(this.c.b(this.a, new mu(str, C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.f4904b, ".pacing_last_show_time")).a(), -1)));
    }

    @Nullable
    public Integer c(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "identifier");
        return a(Integer.valueOf(this.c.b(this.a, new mu(str, C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.f4904b, ".show_count_show_counter")).a(), -1)));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lu(Context context, String str, gi giVar, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(context, str, (i & 4) != 0 ? new lt() : giVar);
    }

    private final Long a(Long l) {
        if (l != null && l.longValue() == -1) {
            return null;
        }
        return l;
    }

    @Nullable
    public Long a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "identifier");
        return a(Long.valueOf(this.c.b(this.a, new mu(str, C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.f4904b, ".show_count_threshold")).a(), -1)));
    }

    public void b(@NotNull String str, long j) {
        C8255OooO0o0.OooOOO0(str, "identifier");
        this.c.a(this.a, new mu(str, C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.f4904b, ".pacing_last_show_time")).a(), j);
    }

    public void a(@NotNull String str, int i) {
        C8255OooO0o0.OooOOO0(str, "identifier");
        this.c.a(this.a, new mu(str, C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.f4904b, ".show_count_show_counter")).a(), i);
    }

    public void a(@NotNull String str, long j) {
        C8255OooO0o0.OooOOO0(str, "identifier");
        this.c.a(this.a, new mu(str, C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.f4904b, ".show_count_threshold")).a(), j);
    }
}
