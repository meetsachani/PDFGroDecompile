package com.inmobi.media;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.inmobi.media.o  reason: case insensitive filesystem */
public final class C5939o extends Lambda implements Function0 {
    public final /* synthetic */ Context a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C5924n f4545b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5939o(Context context, C5924n nVar) {
        super(0);
        this.a = context;
        this.f4545b = nVar;
    }

    public final Object invoke() {
        this.a.unregisterReceiver(this.f4545b);
        return Unit.INSTANCE;
    }
}
