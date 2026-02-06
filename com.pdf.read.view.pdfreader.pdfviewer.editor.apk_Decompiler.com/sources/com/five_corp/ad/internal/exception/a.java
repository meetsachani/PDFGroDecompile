package com.five_corp.ad.internal.exception;

import com.five_corp.ad.internal.n;

public final class a extends b {
    public a(n nVar, int i) {
        super(nVar, String.format("DetailedErrorCode name %s: DetailedErrorCode enum value: %d, unknown enum value %d", new Object[]{nVar.name(), Integer.valueOf(nVar.a), Integer.valueOf(i)}));
    }
}
