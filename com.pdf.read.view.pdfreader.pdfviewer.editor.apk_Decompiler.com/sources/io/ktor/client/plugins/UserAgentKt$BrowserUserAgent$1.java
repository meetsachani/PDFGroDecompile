package io.ktor.client.plugins;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O00o0.C7691OooOoO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class UserAgentKt$BrowserUserAgent$1 extends Lambda implements Function1<C7691OooOoO, Unit> {
    public static final UserAgentKt$BrowserUserAgent$1 INSTANCE = new UserAgentKt$BrowserUserAgent$1();

    public UserAgentKt$BrowserUserAgent$1() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C7691OooOoO) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull C7691OooOoO oooOoO) {
        C8255OooO0o0.OooOOO0(oooOoO, "$this$install");
        oooOoO.Wja3o2vx62("Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Ubuntu Chromium/70.0.3538.77 Chrome/70.0.3538.77 Safari/537.36");
    }
}
