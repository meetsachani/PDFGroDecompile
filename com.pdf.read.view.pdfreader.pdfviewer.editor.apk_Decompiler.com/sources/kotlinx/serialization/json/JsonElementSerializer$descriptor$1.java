package kotlinx.serialization.json;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0oo.C8605HISPj7KHQ7;
import oOOO0O0O.oO0ooO0.C8623OooO00o;
import org.jetbrains.annotations.NotNull;

final class JsonElementSerializer$descriptor$1 extends Lambda implements Function1<C8605HISPj7KHQ7, Unit> {
    public static final JsonElementSerializer$descriptor$1 INSTANCE = new JsonElementSerializer$descriptor$1();

    public JsonElementSerializer$descriptor$1() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C8605HISPj7KHQ7) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull C8605HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "$this$buildSerialDescriptor");
        C8605HISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ7, "JsonPrimitive", new C8623OooO00o(AnonymousClass1.INSTANCE));
        C8605HISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ7, "JsonNull", new C8623OooO00o(AnonymousClass2.INSTANCE));
        C8605HISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ7, "JsonLiteral", new C8623OooO00o(AnonymousClass3.INSTANCE));
        C8605HISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ7, "JsonObject", new C8623OooO00o(AnonymousClass4.INSTANCE));
        C8605HISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ7, "JsonArray", new C8623OooO00o(AnonymousClass5.INSTANCE));
    }
}
