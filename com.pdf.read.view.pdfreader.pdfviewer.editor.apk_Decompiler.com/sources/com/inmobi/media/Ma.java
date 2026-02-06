package com.inmobi.media;

import com.inmobi.ads.rendering.InMobiAdActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class Ma extends Lambda implements Function0 {
    public static final Ma a = new Ma();

    public Ma() {
        super(0);
    }

    public final Object invoke() {
        Ya ya = InMobiAdActivity.l;
        if (ya != null) {
            ya.m();
        }
        return Unit.INSTANCE;
    }
}
