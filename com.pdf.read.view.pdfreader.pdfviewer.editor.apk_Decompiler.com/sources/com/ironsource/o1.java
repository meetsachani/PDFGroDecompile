package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.HashMap;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class o1 {
    @NotNull
    private final HashMap<String, q2> a = new HashMap<>();

    public enum a {
        DidntAttemptToLoad,
        FailedToLoad,
        LoadedSuccessfully,
        FailedToShow,
        ShowedSuccessfully,
        NotPartOfWaterfall
    }

    @NotNull
    public final q2 a(@NotNull String str, @NotNull List<? extends NetworkSettings> list, int i) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(list, "providers");
        q2 q2Var = this.a.get(str);
        if (q2Var != null) {
            return q2Var;
        }
        q2 q2Var2 = new q2(list, i);
        this.a.put(str, q2Var2);
        return q2Var2;
    }
}
