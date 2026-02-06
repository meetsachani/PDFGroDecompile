package io.ktor.client.plugins;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O00o0.C7691OooOoO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class UserAgentKt$CurlUserAgent$1 extends Lambda implements Function1<C7691OooOoO, Unit> {
    public static final UserAgentKt$CurlUserAgent$1 INSTANCE = new UserAgentKt$CurlUserAgent$1();

    public UserAgentKt$CurlUserAgent$1() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C7691OooOoO) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull C7691OooOoO oooOoO) {
        C8255OooO0o0.OooOOO0(oooOoO, "$this$install");
        oooOoO.Wja3o2vx62("curl/7.61.0");
    }
}
