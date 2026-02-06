package oOOO0O0O.oO0ooO0O;

import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.Wja3o2vx62;
import kotlinx.serialization.json.internal.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0ooO0O.OooOO0O  reason: case insensitive filesystem */
public final class C8727OooOO0O extends HISPj7KHQ7 {
    @Nullable
    private Wja3o2vx62 content;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C8727OooOO0O(C8639Wja3o2vx62 wja3o2vx62, Function1 function1) {
        super(wja3o2vx62, function1);
        C8255OooO0o0.OooOOO0(wja3o2vx62, "json");
        C8255OooO0o0.OooOOO0(function1, "nodeConsumer");
        Oooo000("primitive");
    }

    public final Wja3o2vx62 Oooo00o() {
        Wja3o2vx62 wja3o2vx62 = this.content;
        if (wja3o2vx62 != null) {
            return wja3o2vx62;
        }
        throw new IllegalArgumentException("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?".toString());
    }

    public final void Oooo0O0(String str, Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "element");
        if (str != "primitive") {
            throw new IllegalArgumentException("This output can only consume primitives with 'primitive' tag".toString());
        } else if (this.content == null) {
            this.content = wja3o2vx62;
            Oooo0().invoke(wja3o2vx62);
        } else {
            throw new IllegalArgumentException("Primitive element was already recorded. Does call to .encodeXxx happen more than once?".toString());
        }
    }
}
