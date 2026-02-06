package io.ktor.client.plugins.cookies;

import io.ktor.client.HISPj7KHQ7;
import java.util.List;
import kotlin.Wja3o2vx62;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0O00o0.C7679OooO0Oo;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.oOoo0.C9942eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.cookies.HttpCookiesKt", f = "HttpCookies.kt", l = {136}, m = "cookies")
final class HttpCookiesKt$cookies$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;

    public HttpCookiesKt$cookies$1(C9872eyd3OXAZgV<? super HttpCookiesKt$cookies$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        HttpCookiesKt$cookies$1 httpCookiesKt$cookies$1;
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        int i2 = C9942eyd3OXAZgV.HISPj7KHQ7;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            httpCookiesKt$cookies$1 = this;
        } else {
            httpCookiesKt$cookies$1 = new HttpCookiesKt$cookies$1(this);
        }
        Object obj2 = httpCookiesKt$cookies$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = httpCookiesKt$cookies$1.label;
        if (i3 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            C7679OooO0Oo.eyd3OXAZgV((HISPj7KHQ7) null, eyd3OXAZgV.o0000OO0);
            throw null;
        } else if (i3 == 1) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            List list = (List) obj2;
            return list == null ? EmptyList.INSTANCE : list;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
