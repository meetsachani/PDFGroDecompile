package coil.fetch;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import okhttp3.Request;

@C8241eyd3OXAZgV(c = "coil.fetch.HttpUriFetcher", f = "HttpUriFetcher.kt", l = {223}, m = "executeNetworkRequest")
final class HttpUriFetcher$executeNetworkRequest$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpUriFetcher$executeNetworkRequest$1(HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super HttpUriFetcher$executeNetworkRequest$1> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = hISPj7KHQ7;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        HISPj7KHQ7 hISPj7KHQ7 = this.this$0;
        int i = HISPj7KHQ7.HISPj7KHQ7;
        return hISPj7KHQ7.Wja3o2vx62((Request) null, this);
    }
}
