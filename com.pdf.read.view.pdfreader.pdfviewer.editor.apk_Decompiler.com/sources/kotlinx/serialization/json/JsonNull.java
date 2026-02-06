package kotlinx.serialization.json;

import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import kotlinx.serialization.KSerializer;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO0.C8622OooO;
import org.jetbrains.annotations.NotNull;

@C8599DxDJysLV5r(with = C8622OooO.class)
public final class JsonNull extends BsUTWEAMAI {
    private static final /* synthetic */ C8218SJowARcXwM $cachedSerializer$delegate = HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.PUBLICATION, AnonymousClass1.INSTANCE);
    @NotNull
    public static final JsonNull INSTANCE = new Object();
    @NotNull
    private static final String content = "null";

    public final String HISPj7KHQ7() {
        return content;
    }

    @NotNull
    public final KSerializer serializer() {
        return (KSerializer) $cachedSerializer$delegate.getValue();
    }
}
