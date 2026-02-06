package com.inmobi.media;

import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.inmobi.media.gd  reason: case insensitive filesystem */
public final class C5833gd extends Lambda implements Function0 {
    public static final C5833gd a = new C5833gd();

    public C5833gd() {
        super(0);
    }

    public final Object invoke() {
        C5848hd hdVar = C5848hd.a;
        return Executors.newCachedThreadPool(new C5960p5("hd"));
    }
}
