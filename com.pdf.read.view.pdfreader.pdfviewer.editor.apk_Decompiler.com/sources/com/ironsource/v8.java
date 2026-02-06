package com.ironsource;

import com.unity3d.mediation.LevelPlay;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class v8 {
    @NotNull
    private final s a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final s f5287b;
    @NotNull
    private final t6 c;
    @NotNull
    private final un d;
    @NotNull
    private final y3 e;
    @NotNull
    private final Map<LevelPlay.AdFormat, s> f;

    public v8(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "configurations");
        s sVar = new s(a(jSONObject, "rewarded"));
        this.a = sVar;
        s sVar2 = new s(a(jSONObject, "interstitial"));
        this.f5287b = sVar2;
        this.c = new t6(a(jSONObject, "banner"));
        this.d = new un(a(jSONObject, "nativeAd"));
        JSONObject optJSONObject = jSONObject.optJSONObject("application");
        this.e = new y3(optJSONObject == null ? new JSONObject() : optJSONObject);
        this.f = HISPj7KHQ7.SJowARcXwM(new Pair(LevelPlay.AdFormat.INTERSTITIAL, sVar2), new Pair(LevelPlay.AdFormat.REWARDED, sVar));
    }

    @NotNull
    public final Map<LevelPlay.AdFormat, s> a() {
        return this.f;
    }

    @NotNull
    public final y3 b() {
        return this.e;
    }

    @NotNull
    public final t6 c() {
        return this.c;
    }

    @NotNull
    public final un d() {
        return this.d;
    }

    private final JSONObject a(JSONObject jSONObject, String str) {
        JSONObject optJSONObject = jSONObject.optJSONObject("adFormats");
        JSONObject optJSONObject2 = optJSONObject != null ? optJSONObject.optJSONObject(str) : null;
        return optJSONObject2 == null ? new JSONObject() : optJSONObject2;
    }
}
