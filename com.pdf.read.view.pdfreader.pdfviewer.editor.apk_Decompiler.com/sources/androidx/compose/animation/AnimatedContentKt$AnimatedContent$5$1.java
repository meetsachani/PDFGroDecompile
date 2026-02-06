package androidx.compose.animation;

import androidx.compose.animation.core.cWbN6pumKk;
import androidx.compose.runtime.snapshots.DxDJysLV5r;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.OooO00o;
import kotlin.Unit;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0802BsUTWEAMAI;
import oOOO0O0O.OoooOoo.C0803DxDJysLV5r;
import oOOO0O0O.OoooOoo.C0807OooO0O0;
import oOOO0O0O.OoooOoo.C0825OyIbF7L6XB;
import oOOO0O0O.OoooOoo.C0826R7N8DF4OVS;
import oOOO0O0O.OoooOoo.C0830eyd3OXAZgV;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3018OooOo0;
import oOOO0O0O.o00oO0o.C3019OooOo00;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AnimatedContentKt$AnimatedContent$5$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function4<C0802BsUTWEAMAI, Object, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ DxDJysLV5r $currentlyVisible;
    final /* synthetic */ C0803DxDJysLV5r $rootScope;
    final /* synthetic */ Object $stateForContent;
    final /* synthetic */ cWbN6pumKk $this_AnimatedContent;
    final /* synthetic */ Function1<C0803DxDJysLV5r, R7N8DF4OVS> $transitionSpec;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AnimatedContentKt$AnimatedContent$5$1(cWbN6pumKk cwbn6pumkk, Object obj, int i, Function1<? super C0803DxDJysLV5r, R7N8DF4OVS> function1, C0803DxDJysLV5r dxDJysLV5r, Function4<? super C0802BsUTWEAMAI, Object, ? super C3061cWbN6pumKk, ? super Integer, Unit> function4, DxDJysLV5r dxDJysLV5r2) {
        super(2);
        this.$this_AnimatedContent = cwbn6pumkk;
        this.$stateForContent = obj;
        this.$$dirty = i;
        this.$transitionSpec = function1;
        this.$rootScope = dxDJysLV5r;
        this.$content = function4;
        this.$currentlyVisible = dxDJysLV5r2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        if ((i & 11) == 2) {
            androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        Function1<C0803DxDJysLV5r, R7N8DF4OVS> function1 = this.$transitionSpec;
        C0803DxDJysLV5r dxDJysLV5r2 = this.$rootScope;
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r3 = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r3.o0ooOO0(-492369756);
        Object OooooOo = dxDJysLV5r3.OooooOo();
        if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = function1.invoke(dxDJysLV5r2);
            dxDJysLV5r3.o000000(OooooOo);
        }
        dxDJysLV5r3.OooOo(false);
        final R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) OooooOo;
        Boolean valueOf = Boolean.valueOf(C8255OooO0o0.OooO0o(this.$this_AnimatedContent.OooO0O0().HISPj7KHQ7(), this.$stateForContent));
        Function1<C0803DxDJysLV5r, R7N8DF4OVS> function12 = this.$transitionSpec;
        C0803DxDJysLV5r dxDJysLV5r4 = this.$rootScope;
        dxDJysLV5r3.o0ooOO0(1157296644);
        boolean OooO0oO = dxDJysLV5r3.OooO0oO(valueOf);
        Object OooooOo2 = dxDJysLV5r3.OooooOo();
        if (OooO0oO || OooooOo2 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo2 = function12.invoke(dxDJysLV5r4).HISPj7KHQ7();
            dxDJysLV5r3.o000000(OooooOo2);
        }
        dxDJysLV5r3.OooOo(false);
        C0807OooO0O0 oooO0O0 = (C0807OooO0O0) OooooOo2;
        Object obj = this.$stateForContent;
        cWbN6pumKk cwbn6pumkk2 = this.$this_AnimatedContent;
        dxDJysLV5r3.o0ooOO0(-492369756);
        Object OooooOo3 = dxDJysLV5r3.OooooOo();
        if (OooooOo3 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo3 = new C0830eyd3OXAZgV(C8255OooO0o0.OooO0o(obj, cwbn6pumkk2.OooO0OO()));
            dxDJysLV5r3.o000000(OooooOo3);
        }
        dxDJysLV5r3.OooOo(false);
        C0830eyd3OXAZgV eyd3oxazgv = (C0830eyd3OXAZgV) OooooOo3;
        C0825OyIbF7L6XB eyd3OXAZgV = r7n8df4ovs.eyd3OXAZgV();
        OooO0O0 Oooo0o0 = C6887OooO0oo.Oooo0o0(OyIbF7L6XB.o0000OO0, new Function3<C1179OooOOOo, C1178OooOO0o, C1483HISPj7KHQ7, OooOOO>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m0invoke3p2s80s((C1179OooOOOo) obj, (C1178OooOO0o) obj2, ((C1483HISPj7KHQ7) obj3).OooO0Oo());
            }

            /* renamed from: invoke-3p2s80s  reason: not valid java name */
            public final OooOOO m0invoke3p2s80s(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
                C8255OooO0o0.OooOOO0(oooOOOo, "$this$layout");
                C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
                final C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(j);
                int OooOoOO = cWbN6pumKk.OooOoOO();
                int OooO0oO = cWbN6pumKk.OooO0oO();
                final R7N8DF4OVS r7n8df4ovs = r7n8df4ovs;
                return oooOOOo.OooOooo(OooOoOO, OooO0oO, HISPj7KHQ7.BsUTWEAMAI(), new Function1<C1187OooOoO0, Unit>() {
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((C1187OooOoO0) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(C1187OooOoO0 oooOoO0) {
                        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
                        C1187OooOoO0.R7N8DF4OVS(cWbN6pumKk, 0, 0, r7n8df4ovs.DxDJysLV5r());
                    }
                });
            }
        });
        eyd3oxazgv.SJowARcXwM(C8255OooO0o0.OooO0o(this.$stateForContent, this.$this_AnimatedContent.OooO0OO()));
        OooO0O0 OoooO0O = Oooo0o0.OoooO0O(eyd3oxazgv);
        cWbN6pumKk cwbn6pumkk3 = this.$this_AnimatedContent;
        final Object obj2 = this.$stateForContent;
        AnonymousClass3 r4 = new Function1<Object, Boolean>() {
            public final Boolean invoke(Object obj) {
                return Boolean.valueOf(C8255OooO0o0.OooO0o(obj, obj2));
            }
        };
        final C0803DxDJysLV5r dxDJysLV5r5 = this.$rootScope;
        final Object obj3 = this.$stateForContent;
        final Function4<C0802BsUTWEAMAI, Object, C3061cWbN6pumKk, Integer, Unit> function4 = this.$content;
        final int i2 = this.$$dirty;
        final DxDJysLV5r dxDJysLV5r6 = this.$currentlyVisible;
        HISPj7KHQ7.eyd3OXAZgV(cwbn6pumkk3, r4, OoooO0O, eyd3OXAZgV, oooO0O0, oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(dxDJysLV5r3, -1816907410, new Function3<C0802BsUTWEAMAI, C3061cWbN6pumKk, Integer, Unit>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((C0802BsUTWEAMAI) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(C0802BsUTWEAMAI bsUTWEAMAI, C3061cWbN6pumKk cwbn6pumkk, int i) {
                C8255OooO0o0.OooOOO0(bsUTWEAMAI, "$this$AnimatedVisibility");
                if ((i & 14) == 0) {
                    i |= ((androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk).OooO0oO(bsUTWEAMAI) ? 4 : 2;
                }
                if ((i & 91) == 18) {
                    androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
                    if (dxDJysLV5r.OoooO0()) {
                        dxDJysLV5r.o0OoOo0();
                        return;
                    }
                }
                final DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r6;
                final Object obj = obj3;
                final C0803DxDJysLV5r dxDJysLV5r3 = dxDJysLV5r5;
                C3017OooOo.Wja3o2vx62(bsUTWEAMAI, new Function1<C3018OooOo0, C3019OooOo00>() {
                    public final C3019OooOo00 invoke(C3018OooOo0 oooOo0) {
                        C8255OooO0o0.OooOOO0(oooOo0, "$this$DisposableEffect");
                        return new OooO00o(dxDJysLV5r2, 1, obj, dxDJysLV5r3);
                    }
                }, cwbn6pumkk);
                dxDJysLV5r5.SJowARcXwM().put(obj3, ((C0826R7N8DF4OVS) bsUTWEAMAI).HISPj7KHQ7());
                function4.invoke(bsUTWEAMAI, obj3, cwbn6pumkk, Integer.valueOf((i & 14) | ((i2 >> 9) & 896)));
            }
        }), dxDJysLV5r3, (this.$$dirty & 14) | 196608, 0);
    }
}
