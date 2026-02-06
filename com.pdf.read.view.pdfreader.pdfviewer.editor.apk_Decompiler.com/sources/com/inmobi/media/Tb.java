package com.inmobi.media;

import com.inmobi.commons.utils.json.Constructor;
import java.util.LinkedHashMap;

public final class Tb implements Constructor {
    public final Object construct() {
        return new LinkedHashMap();
    }
}
