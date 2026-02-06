package com.five_corp.ad;

import com.five_corp.ad.internal.exception.a;
import com.five_corp.ad.internal.n;

public enum CreativeType {
    NOT_LOADED(0),
    MOVIE(1),
    IMAGE(2);
    
    public final int value;

    /* access modifiers changed from: public */
    CreativeType(int i) {
        this.value = i;
    }

    public static CreativeType get(int i) throws a {
        for (CreativeType creativeType : values()) {
            if (creativeType.value == i) {
                return creativeType;
            }
        }
        throw new a(n.ENUM_UNKNOWN_CREATIVE_TYPE, i);
    }
}
