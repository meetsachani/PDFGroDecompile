package io.ktor.client.plugins.cache;

import io.ktor.client.engine.eyd3OXAZgV;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O0O.DxDJysLV5r;
import oOOO0O0O.oO0O0O.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo0oooO.C9935R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;

final class HttpCacheKt$mergedHeadersLookup$1 extends Lambda implements Function1<String, String> {
    final /* synthetic */ Function1<String, List<String>> $allHeadersExtractor;
    final /* synthetic */ C9935R7N8DF4OVS $content;
    final /* synthetic */ Function1<String, String> $headerExtractor;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpCacheKt$mergedHeadersLookup$1(C9935R7N8DF4OVS r7n8df4ovs, Function1<? super String, String> function1, Function1<? super String, ? extends List<String>> function12) {
        super(1);
        this.$content = r7n8df4ovs;
        this.$headerExtractor = function1;
        this.$allHeadersExtractor = function12;
    }

    @NotNull
    public final String invoke(@NotNull String str) {
        String oooO0Oo;
        C8255OooO0o0.OooOOO0(str, "header");
        if (str.equals(OooOO0.cWbN6pumKk())) {
            Long HISPj7KHQ7 = this.$content.HISPj7KHQ7();
            if (HISPj7KHQ7 == null || (oooO0Oo = HISPj7KHQ7.toString()) == null) {
                return "";
            }
        } else if (str.equals(OooOO0.OyIbF7L6XB())) {
            DxDJysLV5r Wja3o2vx62 = this.$content.Wja3o2vx62();
            if (Wja3o2vx62 == null || (oooO0Oo = Wja3o2vx62.toString()) == null) {
                return "";
            }
        } else if (str.equals(OooOO0.OooOo00())) {
            String eyd3OXAZgV = this.$content.eyd3OXAZgV().eyd3OXAZgV(OooOO0.OooOo00());
            if (eyd3OXAZgV != null) {
                return eyd3OXAZgV;
            }
            String invoke = this.$headerExtractor.invoke(OooOO0.OooOo00());
            if (invoke == null) {
                return eyd3OXAZgV.Wja3o2vx62();
            }
            return invoke;
        } else {
            Iterable Wja3o2vx622 = this.$content.eyd3OXAZgV().Wja3o2vx62(str);
            if (Wja3o2vx622 == null && (Wja3o2vx622 = this.$allHeadersExtractor.invoke(str)) == null) {
                Wja3o2vx622 = EmptyList.INSTANCE;
            }
            return oOOO0O0O.oO0oO0.OooOO0.o0000O0O(Wja3o2vx622, ";", (String) null, (String) null, (Function1) null, 62);
        }
        return oooO0Oo;
    }
}
