package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.Wja3o2vx62;
import androidx.compose.ui.platform.C0348OooO0Oo;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo0o.OooOO0;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.o000Ooo.C1489R7N8DF4OVS;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00Oo0.C2359OooO0oo;
import oOOO0O0O.o00Oo0.OooO00o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

final class SelectionManager_androidKt$selectionMagnifier$1 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ BsUTWEAMAI $manager;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SelectionManager_androidKt$selectionMagnifier$1(BsUTWEAMAI bsUTWEAMAI) {
        super(3);
        this.$manager = bsUTWEAMAI;
    }

    /* access modifiers changed from: private */
    /* renamed from: invoke$lambda-1  reason: not valid java name */
    public static final long m138invoke$lambda1(C3036Oooo0oO oooo0oO) {
        return ((C1488OyIbF7L6XB) oooo0oO.getValue()).DxDJysLV5r();
    }

    /* access modifiers changed from: private */
    /* renamed from: invoke$lambda-2  reason: not valid java name */
    public static final void m139invoke$lambda2(C3036Oooo0oO oooo0oO, long j) {
        oooo0oO.setValue(new C1488OyIbF7L6XB(j));
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        final C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) C2371HISPj7KHQ7.R7N8DF4OVS(dxDJysLV5r, -1914520728);
        dxDJysLV5r.o0ooOO0(-492369756);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = BsUTWEAMAI.cWbN6pumKk(new C1488OyIbF7L6XB(C1488OyIbF7L6XB.Zero), C3031Oooo00o.o0000Oo);
            dxDJysLV5r.o000000(OooooOo);
        }
        dxDJysLV5r.OooOo(false);
        final C3036Oooo0oO oooo0oO = (C3036Oooo0oO) OooooOo;
        final BsUTWEAMAI bsUTWEAMAI = this.$manager;
        AnonymousClass1 r2 = new Function0<eyd3OXAZgV>() {
            public /* synthetic */ Object invoke() {
                return new eyd3OXAZgV(m140invokeF1C5BW0());
            }

            /* renamed from: invoke-F1C5BW0  reason: not valid java name */
            public final long m140invokeF1C5BW0() {
                BsUTWEAMAI bsUTWEAMAI = bsUTWEAMAI;
                long r1 = SelectionManager_androidKt$selectionMagnifier$1.m138invoke$lambda1(oooo0oO);
                C8255OooO0o0.OooOOO0(bsUTWEAMAI, "manager");
                OooO00o OooO0oo = bsUTWEAMAI.OooO0oo();
                if (OooO0oo == null) {
                    return eyd3OXAZgV.Unspecified;
                }
                Handle OooO0O0 = bsUTWEAMAI.OooO0O0();
                int i = OooO0O0 == null ? -1 : C2359OooO0oo.HISPj7KHQ7[OooO0O0.ordinal()];
                if (i == -1) {
                    return eyd3OXAZgV.Unspecified;
                }
                if (i == 1) {
                    return SJowARcXwM.OooO0o0(bsUTWEAMAI, r1, OooO0oo.DxDJysLV5r(), true);
                }
                if (i == 2) {
                    return SJowARcXwM.OooO0o0(bsUTWEAMAI, r1, OooO0oo.Wja3o2vx62(), false);
                }
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                throw new IllegalStateException("SelectionContainer does not support cursor".toString());
            }
        };
        AnonymousClass2 r3 = new Function1<Function0<? extends eyd3OXAZgV>, OooO0O0>() {
            public final OooO0O0 invoke(final Function0<eyd3OXAZgV> function0) {
                C8255OooO0o0.OooOOO0(function0, TtmlNode.CENTER);
                OooOO0 HISPj7KHQ7 = OooOO0.TextDefault;
                AnonymousClass1 r1 = new Function1<C1491Wja3o2vx62, eyd3OXAZgV>() {
                    public /* synthetic */ Object invoke(Object obj) {
                        return new eyd3OXAZgV(m141invoketuRUvjQ((C1491Wja3o2vx62) obj));
                    }

                    /* renamed from: invoke-tuRUvjQ  reason: not valid java name */
                    public final long m141invoketuRUvjQ(C1491Wja3o2vx62 wja3o2vx62) {
                        C8255OooO0o0.OooOOO0(wja3o2vx62, "$this$magnifier");
                        return function0.invoke().OooO0OO();
                    }
                };
                final C1491Wja3o2vx62 wja3o2vx62 = wja3o2vx62;
                final C3036Oooo0oO oooo0oO = oooo0oO;
                return androidx.compose.foundation.OooO00o.Wja3o2vx62(r1, HISPj7KHQ7, new Function1<C1489R7N8DF4OVS, Unit>() {
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m142invokeEaSLcWc(((C1489R7N8DF4OVS) obj).cWbN6pumKk());
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke-EaSLcWc  reason: not valid java name */
                    public final void m142invokeEaSLcWc(long j) {
                        C3036Oooo0oO oooo0oO = oooo0oO;
                        C1491Wja3o2vx62 wja3o2vx62 = wja3o2vx62;
                        SelectionManager_androidKt$selectionMagnifier$1.m139invoke$lambda2(oooo0oO, C9591OooOO0o.eyd3OXAZgV(wja3o2vx62.OooOo00(C1489R7N8DF4OVS.DxDJysLV5r(j)), wja3o2vx62.OooOo00(C1489R7N8DF4OVS.eyd3OXAZgV(j))));
                    }
                });
            }
        };
        int i2 = DxDJysLV5r.HISPj7KHQ7;
        OooO0O0 Wja3o2vx62 = Wja3o2vx62.HISPj7KHQ7(oooO0O0, C0348OooO0Oo.HISPj7KHQ7(), new SelectionMagnifierKt$animatedSelectionMagnifier$1(r2, r3));
        dxDJysLV5r.OooOo(false);
        return Wja3o2vx62;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }
}
