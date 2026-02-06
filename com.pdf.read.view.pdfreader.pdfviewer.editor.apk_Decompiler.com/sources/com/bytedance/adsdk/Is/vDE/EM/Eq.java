package com.bytedance.adsdk.Is.vDE.EM;

import com.google.firebase.sessions.settings.RemoteSettings;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.slf4j.Marker;

public enum Eq implements eV {
    QUESTION("?", 0),
    COLON(":", 0),
    DOUBLE_AMP("&&", 1),
    DOUBLE_BAR("||", 1),
    EQ("==", 2),
    GT(">", 2),
    LT("<", 2),
    LT_EQ("<=", 2),
    GT_EQ(">=", 2),
    NOT_EQ("!=", 2),
    PLUS(Marker.ANY_NON_NULL_MARKER, 3),
    MINUS("-", 3),
    MULTI(Marker.ANY_MARKER, 4),
    DIVISION(RemoteSettings.FORWARD_SLASH_STRING, 4),
    MOD("%", 4);
    
    private static final Map<String, Eq> YWK = null;
    private static final Set<Eq> uQ = null;
    private final int Dv;
    private final String ID;

    static {
        int i;
        YWK = new HashMap(128);
        uQ = new HashSet();
        for (Eq eq : values()) {
            YWK.put(eq.Is(), eq);
            uQ.add(eq);
        }
    }

    private Eq(String str, int i) {
        this.ID = str;
        this.Dv = i;
    }

    public static Eq Is(String str) {
        return YWK.get(str);
    }

    public int vDE() {
        return this.Dv;
    }

    public static boolean Is(eV eVVar) {
        return eVVar instanceof Eq;
    }

    public String Is() {
        return this.ID;
    }
}
