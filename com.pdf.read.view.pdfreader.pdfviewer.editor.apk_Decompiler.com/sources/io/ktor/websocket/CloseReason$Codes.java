package io.ktor.websocket;

import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.oO0OO0O.HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import org.jetbrains.annotations.NotNull;

public enum CloseReason$Codes {
    NORMAL(1000),
    GOING_AWAY(1001),
    PROTOCOL_ERROR(1002),
    CANNOT_ACCEPT(1003),
    CLOSED_ABNORMALLY(1006),
    NOT_CONSISTENT(1007),
    VIOLATED_POLICY(1008),
    TOO_BIG(1009),
    NO_EXTENSION(1010),
    INTERNAL_ERROR(1011),
    SERVICE_RESTART(1012),
    TRY_AGAIN_LATER(1013);
    
    @NotNull
    public static final HISPj7KHQ7 Companion = null;
    @NotNull
    public static final CloseReason$Codes UNEXPECTED_CONDITION = null;
    /* access modifiers changed from: private */
    @NotNull
    public static final Map<Short, CloseReason$Codes> byCodeMap = null;
    private final short code;

    /* JADX WARNING: type inference failed for: r0v13, types: [oOOO0O0O.oO0OO0O.HISPj7KHQ7, java.lang.Object] */
    static {
        int i;
        Companion = new Object();
        CloseReason$Codes[] values = values();
        int Wja3o2vx62 = C8190OooOoO0.Wja3o2vx62(values.length);
        if (Wja3o2vx62 < 16) {
            Wja3o2vx62 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(Wja3o2vx62);
        for (CloseReason$Codes closeReason$Codes : values) {
            linkedHashMap.put(Short.valueOf(closeReason$Codes.code), closeReason$Codes);
        }
        byCodeMap = linkedHashMap;
        UNEXPECTED_CONDITION = INTERNAL_ERROR;
    }

    private CloseReason$Codes(short s) {
        this.code = s;
    }

    public final short getCode() {
        return this.code;
    }
}
