package io.ktor.client.call;

import com.google.firebase.messaging.Constants;
import com.ironsource.qt;
import io.ktor.client.statement.HISPj7KHQ7;
import kotlin.reflect.KClass;
import oOOO0O0O.oO0O0O.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0O;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class NoTransformationFoundException extends UnsupportedOperationException {
    @Nullable
    private final String message;

    public NoTransformationFoundException(@NotNull C9972eyd3OXAZgV eyd3oxazgv, @NotNull KClass<?> kClass, @NotNull KClass<?> kClass2) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, qt.n);
        C8255OooO0o0.OooOOO0(kClass, Constants.MessagePayloadKeys.FROM);
        C8255OooO0o0.OooOOO0(kClass2, "to");
        this.message = OooOO0O.Oooooo0("\n        Expected response body of the type '" + kClass2 + "' but was '" + kClass + "'\n        In response from `" + HISPj7KHQ7.DxDJysLV5r(eyd3oxazgv).getUrl() + "`\n        Response status `" + eyd3oxazgv.R7N8DF4OVS() + "`\n        Response header `ContentType: " + eyd3oxazgv.HISPj7KHQ7().eyd3OXAZgV(OooOO0.OyIbF7L6XB()) + "` \n        Request header `Accept: " + HISPj7KHQ7.DxDJysLV5r(eyd3oxazgv).HISPj7KHQ7().eyd3OXAZgV(OooOO0.HISPj7KHQ7()) + "`\n        \n        You can read how to resolve NoTransformationFoundException at FAQ: \n        https://ktor.io/docs/faq.html#no-transformation-found-exception\n    ");
    }

    @Nullable
    public String getMessage() {
        return this.message;
    }
}
