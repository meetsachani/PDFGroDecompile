package com.ironsource;

import com.unity3d.mediation.LevelPlay;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class w3 {
    @NotNull
    private final Map<LevelPlay.AdFormat, p> a;

    public w3(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "applicationAuctionSettings");
        LevelPlay.AdFormat[] values = LevelPlay.AdFormat.values();
        int Wja3o2vx62 = C8190OooOoO0.Wja3o2vx62(values.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(Wja3o2vx62 < 16 ? 16 : Wja3o2vx62);
        for (LevelPlay.AdFormat adFormat : values) {
            JSONObject optJSONObject = jSONObject.optJSONObject(av.a(adFormat));
            if (optJSONObject == null) {
                optJSONObject = new JSONObject();
            }
            linkedHashMap.put(adFormat, new p(optJSONObject));
        }
        this.a = linkedHashMap;
    }

    @NotNull
    public final Map<LevelPlay.AdFormat, p> a() {
        return this.a;
    }
}
