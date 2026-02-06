package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.inmobi.media.g  reason: case insensitive filesystem */
public final class C5819g extends Lambda implements Function0 {
    public final /* synthetic */ C5834h a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5819g(C5834h hVar) {
        super(0);
        this.a = hVar;
    }

    public final Object invoke() {
        return new AdMetaInfo(this.a.o(), this.a.E());
    }
}
