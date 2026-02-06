package com.ironsource;

import android.os.Bundle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oO0.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class rc {
    @NotNull
    public static final rc a = new rc();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final String f5096b = "ext_";

    private rc() {
    }

    @NotNull
    public final Map<String, String> a(@Nullable Bundle bundle) {
        Set<String> keySet = bundle != null ? bundle.keySet() : null;
        if (keySet == null) {
            return HISPj7KHQ7.BsUTWEAMAI();
        }
        int Wja3o2vx62 = C8190OooOoO0.Wja3o2vx62(C8181OooOO0o.o0ooOO0(keySet, 10));
        if (Wja3o2vx62 < 16) {
            Wja3o2vx62 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(Wja3o2vx62);
        for (String str : keySet) {
            String OooO0o = C0810OooO0o.OooO0o(f5096b, str);
            Object obj = bundle.get(str);
            Pair pair = new Pair(OooO0o, obj instanceof Iterable ? OooOO0.o0000O0O((Iterable) obj, ", ", (String) null, (String) null, (Function1) null, 62) : obj == null ? null : obj.toString());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }
}
