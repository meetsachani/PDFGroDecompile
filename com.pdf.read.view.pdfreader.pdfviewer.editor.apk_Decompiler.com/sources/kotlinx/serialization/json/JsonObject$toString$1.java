package kotlinx.serialization.json;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO0O.C8742OooOoo0;
import org.jetbrains.annotations.NotNull;

final class JsonObject$toString$1 extends Lambda implements Function1<Map.Entry<? extends String, ? extends Wja3o2vx62>, CharSequence> {
    public static final JsonObject$toString$1 INSTANCE = new JsonObject$toString$1();

    public JsonObject$toString$1() {
        super(1);
    }

    @NotNull
    public final CharSequence invoke(@NotNull Map.Entry<String, ? extends Wja3o2vx62> entry) {
        C8255OooO0o0.OooOOO0(entry, "<name for destructuring parameter 0>");
        StringBuilder sb = new StringBuilder();
        C8742OooOoo0.eyd3OXAZgV(sb, entry.getKey());
        sb.append(':');
        sb.append((Wja3o2vx62) entry.getValue());
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "toString(...)");
        return sb2;
    }
}
