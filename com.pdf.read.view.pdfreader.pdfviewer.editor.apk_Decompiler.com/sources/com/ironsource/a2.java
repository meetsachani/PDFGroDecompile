package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class a2 extends gc {
    @NotNull
    private final m1 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final e1 f4606b;
    @Nullable
    private final String c;

    public a2(@NotNull m1 m1Var, @NotNull e1 e1Var, @Nullable String str) {
        C8255OooO0o0.OooOOO0(m1Var, "adTools");
        C8255OooO0o0.OooOOO0(e1Var, "adProperties");
        this.a = m1Var;
        this.f4606b = e1Var;
        this.c = str;
    }

    @NotNull
    public Map<String, Object> a(@Nullable z1 z1Var) {
        Map<String, Object> a2 = a(this.f4606b);
        a2.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
        a2.put("sessionDepth", Integer.valueOf(this.a.f()));
        String str = this.c;
        if (str != null) {
            a2.put(IronSourceConstants.EVENTS_MEDIATION_LOAD_STRATEGY, str);
        }
        return a2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a2(m1 m1Var, e1 e1Var, String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(m1Var, e1Var, (i & 4) != 0 ? null : str);
    }
}
