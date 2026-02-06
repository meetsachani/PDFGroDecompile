package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.inmobi.media.d  reason: case insensitive filesystem */
public final class C5774d extends Lambda implements Function0 {
    public final /* synthetic */ Lambda a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C5940o0 f4477b;
    public final /* synthetic */ X9 c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5774d(Function0 function0, C5940o0 o0Var, X9 x9) {
        super(0);
        this.a = (Lambda) function0;
        this.f4477b = o0Var;
        this.c = x9;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public final Object invoke() {
        try {
            if (((Boolean) this.a.invoke()).booleanValue()) {
                this.c.a(this.f4477b.a());
            } else {
                this.c.onError(new Exception("Capture Aborted: Should Capture not satisfied"));
            }
        } catch (Exception e) {
            this.c.onError(e);
        }
        return Unit.INSTANCE;
    }
}
