package com.ironsource;

import android.view.View;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class ax extends iq {
    @NotNull
    public static final a f = new a((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String g = "ViewVisibilityTrigger";
    @NotNull
    private final b d;
    @NotNull
    private final cx e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public static final class b implements tp {
        final /* synthetic */ ax a;

        public b(ax axVar) {
            this.a = axVar;
        }

        public void a(boolean z) {
            this.a.a(!z);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ax(@NotNull View view) {
        super(false, 1, (C8263OyIbF7L6XB) null);
        C8255OooO0o0.OooOOO0(view, "view");
        b bVar = new b(this);
        this.d = bVar;
        cx cxVar = new cx(bVar);
        this.e = cxVar;
        cxVar.a(view);
        a(!cxVar.c());
    }

    @NotNull
    public String b() {
        return g;
    }

    public final void e() {
        this.e.b();
    }
}
