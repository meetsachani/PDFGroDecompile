package io.ktor.client.plugins;

import io.ktor.http.R7N8DF4OVS;
import io.ktor.http.SJowARcXwM;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0O00o0.DxDJysLV5r;
import oOOO0O0O.oO0O00o0.eyd3OXAZgV;
import oOOO0O0O.oO0O0O.C7710OooOo0o;
import oOOO0O0O.oO0O0O.OooOo00;
import oOOO0O0O.oO0O0o0O.BsUTWEAMAI;
import oOOO0O0O.oO0O0o0O.C7721HISPj7KHQ7;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oOOOOo00.HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.DefaultRequest$Plugin$install$1", f = "DefaultRequest.kt", l = {}, m = "invokeSuspend")
final class DefaultRequest$Plugin$install$1 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, Object, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ DxDJysLV5r $plugin;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DefaultRequest$Plugin$install$1(DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV<? super DefaultRequest$Plugin$install$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$plugin = dxDJysLV5r;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7730eyd3OXAZgV eyd3oxazgv = (C7730eyd3OXAZgV) this.L$0;
            String r7n8df4ovs = ((io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r()).OyIbF7L6XB().toString();
            eyd3OXAZgV eyd3oxazgv2 = new eyd3OXAZgV();
            DxDJysLV5r dxDJysLV5r = this.$plugin;
            oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooO0o0(eyd3oxazgv2.HISPj7KHQ7(), ((io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r()).HISPj7KHQ7());
            dxDJysLV5r.block.invoke(eyd3oxazgv2);
            SJowARcXwM Wja3o2vx62 = eyd3oxazgv2.eyd3OXAZgV().Wja3o2vx62();
            R7N8DF4OVS OyIbF7L6XB = ((io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r()).OyIbF7L6XB();
            if (C8255OooO0o0.OooO0o(OyIbF7L6XB.OooO0O0(), C7710OooOo0o.HTTP)) {
                OyIbF7L6XB.OooOO0O(Wja3o2vx62.OooO0O0());
            }
            if (OyIbF7L6XB.SJowARcXwM().length() <= 0) {
                R7N8DF4OVS r7n8df4ovs2 = new R7N8DF4OVS();
                r7n8df4ovs2.OooOO0O(Wja3o2vx62.OooO0O0());
                r7n8df4ovs2.OooO(Wja3o2vx62.cWbN6pumKk());
                r7n8df4ovs2.OooOO0(Wja3o2vx62.OooO00o());
                io.ktor.http.Wja3o2vx62.OyIbF7L6XB(r7n8df4ovs2, Wja3o2vx62.DxDJysLV5r());
                r7n8df4ovs2.OooO0oo(Wja3o2vx62.R7N8DF4OVS());
                r7n8df4ovs2.OooO0o(Wja3o2vx62.eyd3OXAZgV());
                OooOo00 DxDJysLV5r = C8252OooO0OO.DxDJysLV5r();
                DxDJysLV5r.BsUTWEAMAI(C8253OooO0Oo.OooOoo(Wja3o2vx62.BsUTWEAMAI()));
                r7n8df4ovs2.OooO0o0(DxDJysLV5r);
                r7n8df4ovs2.OooO0Oo(Wja3o2vx62.Wja3o2vx62());
                r7n8df4ovs2.OooOO0o(Wja3o2vx62.OooO0Oo());
                r7n8df4ovs2.OooOO0O(OyIbF7L6XB.OooO0O0());
                if (OyIbF7L6XB.OooO00o() != 0) {
                    r7n8df4ovs2.OooOO0(OyIbF7L6XB.OooO00o());
                }
                List R7N8DF4OVS = r7n8df4ovs2.R7N8DF4OVS();
                List R7N8DF4OVS2 = OyIbF7L6XB.R7N8DF4OVS();
                if (!R7N8DF4OVS2.isEmpty()) {
                    if (!R7N8DF4OVS.isEmpty() && ((CharSequence) OooOO0.o00000oO(R7N8DF4OVS2)).length() != 0) {
                        ListBuilder listBuilder = new ListBuilder((R7N8DF4OVS2.size() + R7N8DF4OVS.size()) - 1);
                        int size = R7N8DF4OVS.size() - 1;
                        for (int i = 0; i < size; i++) {
                            listBuilder.add(R7N8DF4OVS.get(i));
                        }
                        listBuilder.addAll(R7N8DF4OVS2);
                        R7N8DF4OVS = listBuilder.build();
                    } else {
                        R7N8DF4OVS = R7N8DF4OVS2;
                    }
                }
                r7n8df4ovs2.OooO0oO(R7N8DF4OVS);
                if (OyIbF7L6XB.eyd3OXAZgV().length() > 0) {
                    r7n8df4ovs2.OooO0Oo(OyIbF7L6XB.eyd3OXAZgV());
                }
                OooOo00 DxDJysLV5r2 = C8252OooO0OO.DxDJysLV5r();
                oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooO0o0(DxDJysLV5r2, r7n8df4ovs2.DxDJysLV5r());
                r7n8df4ovs2.OooO0o0(OyIbF7L6XB.DxDJysLV5r());
                for (Map.Entry entry : DxDJysLV5r2.entries()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    if (!r7n8df4ovs2.DxDJysLV5r().contains(str)) {
                        r7n8df4ovs2.DxDJysLV5r().eyd3OXAZgV(list, str);
                    }
                }
                C8258OooOO0.OooOoo(OyIbF7L6XB, r7n8df4ovs2);
            }
            for (C7721HISPj7KHQ7 hISPj7KHQ7 : OooOO0.o0000oo0(((BsUTWEAMAI) eyd3oxazgv2.Wja3o2vx62()).eyd3OXAZgV().keySet())) {
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) ((io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r()).eyd3OXAZgV();
                bsUTWEAMAI.getClass();
                C8255OooO0o0.OooOOO0(hISPj7KHQ7, "key");
                if (!bsUTWEAMAI.eyd3OXAZgV().containsKey(hISPj7KHQ7)) {
                    ((BsUTWEAMAI) ((io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r()).eyd3OXAZgV()).BsUTWEAMAI(hISPj7KHQ7, ((BsUTWEAMAI) eyd3oxazgv2.Wja3o2vx62()).Wja3o2vx62(hISPj7KHQ7));
                }
            }
            ((io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r()).HISPj7KHQ7().clear();
            ((io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r()).HISPj7KHQ7().BsUTWEAMAI(eyd3oxazgv2.HISPj7KHQ7().OooO0o0());
            HISPj7KHQ7 HISPj7KHQ7 = Wja3o2vx62.LOGGER;
            StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Applied DefaultRequest to ", r7n8df4ovs, ". New url: ");
            OooOOO0.append(((io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r()).OyIbF7L6XB());
            HISPj7KHQ7.trace(OooOOO0.toString());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object invoke(@NotNull C7730eyd3OXAZgV eyd3oxazgv, @NotNull Object obj, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv2) {
        DefaultRequest$Plugin$install$1 defaultRequest$Plugin$install$1 = new DefaultRequest$Plugin$install$1(this.$plugin, eyd3oxazgv2);
        defaultRequest$Plugin$install$1.L$0 = eyd3oxazgv;
        return defaultRequest$Plugin$install$1.invokeSuspend(Unit.INSTANCE);
    }
}
