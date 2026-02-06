package androidx.constraintlayout.core.state;

import java.util.HashMap;
import java.util.Map;

public enum State$Wrap {
    NONE,
    CHAIN,
    ALIGNED;
    
    public static Map<String, Integer> valueMap;
    public static Map<String, State$Wrap> wrapMap;

    static {
        State$Wrap state$Wrap;
        State$Wrap state$Wrap2;
        State$Wrap state$Wrap3;
        wrapMap = new HashMap();
        valueMap = new HashMap();
        wrapMap.put("none", state$Wrap);
        wrapMap.put("chain", state$Wrap2);
        wrapMap.put("aligned", state$Wrap3);
        valueMap.put("none", 0);
        valueMap.put("chain", 3);
        valueMap.put("aligned", 2);
    }

    public static State$Wrap getChainByString(String str) {
        if (wrapMap.containsKey(str)) {
            return wrapMap.get(str);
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
