package io.ktor.websocket.serialization;

import io.ktor.serialization.WebsocketDeserializeException;
import java.nio.charset.Charset;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.reflect.KType;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0OO0O.OooO0O0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOo00OOo.C9764HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.websocket.serialization.WebsocketChannelSerializationKt", f = "WebsocketChannelSerialization.kt", l = {95, 104}, m = "receiveDeserializedBase")
final class WebsocketChannelSerializationKt$receiveDeserializedBase$2 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public WebsocketChannelSerializationKt$receiveDeserializedBase$2(C9872eyd3OXAZgV<? super WebsocketChannelSerializationKt$receiveDeserializedBase$2> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        int i = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            throw null;
        } else if (i == 1) {
            Charset charset = (Charset) this.L$2;
            C2371HISPj7KHQ7.OooOo00(this.L$1);
            C9764HISPj7KHQ7 hISPj7KHQ7 = (C9764HISPj7KHQ7) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
            OooO0O0 oooO0O0 = (OooO0O0) obj;
            throw null;
        } else if (i == 2) {
            OooO0O0 oooO0O02 = (OooO0O0) this.L$1;
            C9764HISPj7KHQ7 hISPj7KHQ72 = (C9764HISPj7KHQ7) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
            if (hISPj7KHQ72.Wja3o2vx62().isInstance(obj)) {
                return obj;
            }
            if (obj == null) {
                KType HISPj7KHQ7 = hISPj7KHQ72.HISPj7KHQ7();
                if (HISPj7KHQ7 != null && HISPj7KHQ7.isMarkedNullable()) {
                    return null;
                }
                throw new WebsocketDeserializeException("Frame has null content", (Throwable) null, oooO0O02, 2, (C8263OyIbF7L6XB) null);
            }
            throw new WebsocketDeserializeException("Can't deserialize value: expected value of type " + hISPj7KHQ72.Wja3o2vx62().getSimpleName() + ", got " + C8256OooO0oO.Wja3o2vx62(obj.getClass()).getSimpleName(), (Throwable) null, oooO0O02, 2, (C8263OyIbF7L6XB) null);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
