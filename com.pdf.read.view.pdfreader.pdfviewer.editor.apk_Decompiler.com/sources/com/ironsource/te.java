package com.ironsource;

import android.os.Handler;
import android.os.Looper;
import com.ironsource.zu;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public final class te implements zu {
    @NotNull
    private final a a;

    public interface a {
        void a(@NotNull Runnable runnable, long j);
    }

    public static final class b extends ks {
        final /* synthetic */ zu.a a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Runnable f5249b;

        public b(zu.a aVar, Runnable runnable) {
            this.a = aVar;
            this.f5249b = runnable;
        }

        public void a() {
            if (!this.a.b()) {
                this.f5249b.run();
            }
        }
    }

    public te() {
        this((a) null, 1, (C8263OyIbF7L6XB) null);
    }

    private final ks a(zu.a aVar, Runnable runnable) {
        return new b(aVar, runnable);
    }

    public te(@NotNull a aVar) {
        C8255OooO0o0.OooOOO0(aVar, "handler");
        this.a = aVar;
    }

    @NotNull
    public zu.a a(@NotNull Runnable runnable, long j) {
        C8255OooO0o0.OooOOO0(runnable, "task");
        zu.a aVar = new zu.a();
        this.a.a(a(aVar, runnable), C8326HISPj7KHQ7.R7N8DF4OVS(j));
        return aVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ te(a aVar, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? ue.a(new Handler(Looper.getMainLooper())) : aVar);
    }
}
