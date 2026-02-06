package com.vungle.ads.internal.model;

import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.oO00oO0.o0ooOOo;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public enum ConfigPayload$IABSettings$TcfStatus {
    ALLOW_ID(0),
    DISABLE_ID(1),
    LEGACY(2);
    
    @NotNull
    public static final o0ooOOo Companion = null;
    /* access modifiers changed from: private */
    @NotNull
    public static final Map<Integer, ConfigPayload$IABSettings$TcfStatus> rawValueMap = null;
    private final int rawValue;

    static {
        int i;
        Companion = new o0ooOOo((C8263OyIbF7L6XB) null);
        ConfigPayload$IABSettings$TcfStatus[] values = values();
        int Wja3o2vx62 = C8190OooOoO0.Wja3o2vx62(values.length);
        if (Wja3o2vx62 < 16) {
            Wja3o2vx62 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(Wja3o2vx62);
        for (ConfigPayload$IABSettings$TcfStatus configPayload$IABSettings$TcfStatus : values) {
            linkedHashMap.put(Integer.valueOf(configPayload$IABSettings$TcfStatus.rawValue), configPayload$IABSettings$TcfStatus);
        }
        rawValueMap = linkedHashMap;
    }

    private ConfigPayload$IABSettings$TcfStatus(int i) {
        this.rawValue = i;
    }

    public final int getRawValue() {
        return this.rawValue;
    }
}
