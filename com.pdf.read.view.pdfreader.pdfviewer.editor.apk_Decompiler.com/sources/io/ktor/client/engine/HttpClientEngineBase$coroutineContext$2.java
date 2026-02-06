package io.ktor.client.engine;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000oOo.C1340OooO0OO;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8362OooOOo0;
import oOOO0O0O.oO0oOoO0.C8366OooOo00;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoO0.C8397Ooooo00;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import org.jetbrains.annotations.NotNull;

final class HttpClientEngineBase$coroutineContext$2 extends Lambda implements Function0<C9869SJowARcXwM> {
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpClientEngineBase$coroutineContext$2(Wja3o2vx62 wja3o2vx62) {
        super(0);
        this.this$0 = wja3o2vx62;
    }

    @NotNull
    public final C9869SJowARcXwM invoke() {
        C9869SJowARcXwM plus = HISPj7KHQ7.OooOo0o(new C1340OooO0OO(C8362OooOOo0.o0000OO0, 1), new C8397Ooooo00((C8395OoooOoO) null)).plus(this.this$0.DxDJysLV5r());
        return plus.plus(new C8366OooOo00(this.this$0.engineName + "-context"));
    }
}
