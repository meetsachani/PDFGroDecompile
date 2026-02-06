package oOOO0O0O.oO0O00o0;

import io.ktor.client.plugins.cWbN6pumKk;
import io.ktor.client.request.Wja3o2vx62;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0O0o0O.BsUTWEAMAI;
import oOOO0O0O.oO0O0o0O.C7721HISPj7KHQ7;
import oOOO0O0O.oO0O0o0O.C7724Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOOOo00.HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0O00o0.OooOOo  reason: case insensitive filesystem */
public abstract class C7685OooOOo {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    @NotNull
    public static final HISPj7KHQ7 LOGGER = DxDJysLV5r.HISPj7KHQ7("io.ktor.client.plugins.HttpRequestRetry");
    /* access modifiers changed from: private */
    @NotNull
    public static final C7721HISPj7KHQ7 MaxRetriesPerRequestAttributeKey = new C7721HISPj7KHQ7("MaxRetriesPerRequestAttributeKey");
    /* access modifiers changed from: private */
    @NotNull
    public static final C7721HISPj7KHQ7 ModifyRequestPerRequestAttributeKey = new C7721HISPj7KHQ7("ModifyRequestPerRequestAttributeKey");
    /* access modifiers changed from: private */
    @NotNull
    public static final C7721HISPj7KHQ7 RetryDelayPerRequestAttributeKey = new C7721HISPj7KHQ7("RetryDelayPerRequestAttributeKey");
    /* access modifiers changed from: private */
    @NotNull
    public static final C7721HISPj7KHQ7 ShouldRetryOnExceptionPerRequestAttributeKey = new C7721HISPj7KHQ7("ShouldRetryOnExceptionPerRequestAttributeKey");
    /* access modifiers changed from: private */
    @NotNull
    public static final C7721HISPj7KHQ7 ShouldRetryPerRequestAttributeKey = new C7721HISPj7KHQ7("ShouldRetryPerRequestAttributeKey");

    public static final void cWbN6pumKk(Wja3o2vx62 wja3o2vx62, Function1 function1) {
        cWbN6pumKk cwbn6pumkk = new cWbN6pumKk();
        function1.invoke(cwbn6pumkk);
        C7724Wja3o2vx62 eyd3OXAZgV = wja3o2vx62.eyd3OXAZgV();
        C7721HISPj7KHQ7 hISPj7KHQ7 = ShouldRetryPerRequestAttributeKey;
        Function3 function3 = cwbn6pumkk.HISPj7KHQ7;
        if (function3 != null) {
            ((BsUTWEAMAI) eyd3OXAZgV).BsUTWEAMAI(hISPj7KHQ7, function3);
            C7724Wja3o2vx62 eyd3OXAZgV2 = wja3o2vx62.eyd3OXAZgV();
            C7721HISPj7KHQ7 hISPj7KHQ72 = ShouldRetryOnExceptionPerRequestAttributeKey;
            Function3 function32 = cwbn6pumkk.Wja3o2vx62;
            if (function32 != null) {
                ((BsUTWEAMAI) eyd3OXAZgV2).BsUTWEAMAI(hISPj7KHQ72, function32);
                C7724Wja3o2vx62 eyd3OXAZgV3 = wja3o2vx62.eyd3OXAZgV();
                C7721HISPj7KHQ7 hISPj7KHQ73 = RetryDelayPerRequestAttributeKey;
                Function2 function2 = cwbn6pumkk.eyd3OXAZgV;
                if (function2 != null) {
                    ((BsUTWEAMAI) eyd3OXAZgV3).BsUTWEAMAI(hISPj7KHQ73, function2);
                    ((BsUTWEAMAI) wja3o2vx62.eyd3OXAZgV()).BsUTWEAMAI(MaxRetriesPerRequestAttributeKey, Integer.valueOf(cwbn6pumkk.eyd3OXAZgV()));
                    ((BsUTWEAMAI) wja3o2vx62.eyd3OXAZgV()).BsUTWEAMAI(ModifyRequestPerRequestAttributeKey, cwbn6pumkk.DxDJysLV5r());
                    return;
                }
                C8255OooO0o0.Ooooo00("delayMillis");
                throw null;
            }
            C8255OooO0o0.Ooooo00("shouldRetryOnException");
            throw null;
        }
        C8255OooO0o0.Ooooo00("shouldRetry");
        throw null;
    }
}
