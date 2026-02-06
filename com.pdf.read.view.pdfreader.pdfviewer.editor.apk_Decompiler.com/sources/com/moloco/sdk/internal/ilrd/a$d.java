package com.moloco.sdk.internal.ilrd;

import com.moloco.sdk.internal.MolocoLogger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0ooO0.C8621HISPj7KHQ7;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import org.jetbrains.annotations.Nullable;

public final class a$d extends Lambda implements Function0<BsUTWEAMAI> {
    public final /* synthetic */ String a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a$d(String str) {
        super(0);
        this.a = str;
    }

    @Nullable
    /* renamed from: a */
    public final BsUTWEAMAI invoke() {
        String str = this.a;
        if (str == null) {
            return null;
        }
        try {
            C8621HISPj7KHQ7 hISPj7KHQ7 = C8639Wja3o2vx62.HISPj7KHQ7;
            return (BsUTWEAMAI) hISPj7KHQ7.HISPj7KHQ7(str, C8368OooOo0o.OoooOoo(hISPj7KHQ7.DxDJysLV5r(), C8256OooO0oO.OooO0Oo(BsUTWEAMAI.class)));
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "IlrdActiveSession", "Error deserializing session data", e, false, 8, (Object) null);
            return null;
        }
    }
}
