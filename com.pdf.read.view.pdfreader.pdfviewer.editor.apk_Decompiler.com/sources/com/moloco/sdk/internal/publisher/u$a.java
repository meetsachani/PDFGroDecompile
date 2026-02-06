package com.moloco.sdk.internal.publisher;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7;

public final /* synthetic */ class u$a extends FunctionReferenceImpl implements Function1<Long, C8326HISPj7KHQ7> {
    public u$a(Object obj) {
        super(1, obj, HISPj7KHQ7.class, "calculateTimeout", "calculateTimeout-5sfh64U(J)J", 0);
    }

    public final long a(long j) {
        return ((HISPj7KHQ7) this.receiver).HISPj7KHQ7(j);
    }

    public /* synthetic */ Object invoke(Object obj) {
        return new C8326HISPj7KHQ7(a(((Number) obj).longValue()));
    }
}
