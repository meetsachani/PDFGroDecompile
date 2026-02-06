package io.ktor.websocket.serialization;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0OO0O.C7765OooOO0o;
import oOOO0O0O.oO0OO0O.OooO0O0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOooo.C8526OooO0oo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.websocket.serialization.WebsocketChannelSerializationKt", f = "WebsocketChannelSerialization.kt", l = {50, 55}, m = "sendSerializedBase")
final class WebsocketChannelSerializationKt$sendSerializedBase$2 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public WebsocketChannelSerializationKt$sendSerializedBase$2(C9872eyd3OXAZgV<? super WebsocketChannelSerializationKt$sendSerializedBase$2> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        WebsocketChannelSerializationKt$sendSerializedBase$2 websocketChannelSerializationKt$sendSerializedBase$2;
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            websocketChannelSerializationKt$sendSerializedBase$2 = this;
        } else {
            websocketChannelSerializationKt$sendSerializedBase$2 = new WebsocketChannelSerializationKt$sendSerializedBase$2(this);
        }
        Object obj2 = websocketChannelSerializationKt$sendSerializedBase$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = websocketChannelSerializationKt$sendSerializedBase$2.label;
        if (i2 != 0) {
            if (i2 == 1) {
                Wja3o2vx62.Wja3o2vx62(obj2);
                C8526OooO0oo OooOoOO = ((C7765OooOO0o) websocketChannelSerializationKt$sendSerializedBase$2.L$0).OooOoOO();
                websocketChannelSerializationKt$sendSerializedBase$2.L$0 = null;
                websocketChannelSerializationKt$sendSerializedBase$2.label = 2;
                if (OooOoOO.OooO0Oo((OooO0O0) obj2, websocketChannelSerializationKt$sendSerializedBase$2) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i2 == 2) {
                Wja3o2vx62.Wja3o2vx62(obj2);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
        Wja3o2vx62.Wja3o2vx62(obj2);
        websocketChannelSerializationKt$sendSerializedBase$2.L$0 = null;
        websocketChannelSerializationKt$sendSerializedBase$2.label = 1;
        throw null;
    }
}
