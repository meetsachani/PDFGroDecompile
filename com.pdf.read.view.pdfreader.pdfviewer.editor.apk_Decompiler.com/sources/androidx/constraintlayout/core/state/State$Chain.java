package androidx.constraintlayout.core.state;

import java.util.HashMap;
import java.util.Map;

public enum State$Chain {
    SPREAD,
    SPREAD_INSIDE,
    PACKED;
    
    public static Map<String, State$Chain> chainMap;
    public static Map<String, Integer> valueMap;

    static {
        State$Chain state$Chain;
        State$Chain state$Chain2;
        State$Chain state$Chain3;
        chainMap = new HashMap();
        valueMap = new HashMap();
        chainMap.put("packed", state$Chain3);
        chainMap.put("spread_inside", state$Chain2);
        chainMap.put("spread", state$Chain);
        valueMap.put("packed", 2);
        valueMap.put("spread_inside", 1);
        valueMap.put("spread", 0);
    }

    public static State$Chain getChainByString(String str) {
        if (chainMap.containsKey(str)) {
            return chainMap.get(str);
        }
        return null;
    }

    public static int getValueByString(String str) {
        if (valueMap.containsKey(str)) {
            return valueMap.get(str).intValue();
        }
        return -1;
    }
}
