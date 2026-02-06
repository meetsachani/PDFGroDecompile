package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.SJowARcXwM;
import androidx.compose.ui.semantics.BsUTWEAMAI;
import androidx.compose.ui.text.input.Wja3o2vx62;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000O.OooO0o;
import oOOO0O0O.o0000o0.C1294HISPj7KHQ7;
import oOOO0O0O.o0000o0.C1295OooO0Oo;
import oOOO0O0O.o0000o0.OooO0OO;
import oOOO0O0O.o0000o0.cWbN6pumKk;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o0000o0O.DxDJysLV5r;
import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.o0000o0O.OooOOO0;
import oOOO0O0O.o0000oo0.C1371OooO00o;
import oOOO0O0O.o0000oo0.C1377OooO0oO;
import oOOO0O0O.o0000oo0.C1384OooOOOO;
import oOOO0O0O.o0000oo0.C1385OooOOOo;
import oOOO0O0O.o00O0O.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

final class CoreTextFieldKt$CoreTextField$semanticsModifier$1 extends Lambda implements Function1<C1295OooO0Oo, Unit> {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ OooO0o $focusRequester;
    final /* synthetic */ C1371OooO00o $imeOptions;
    final /* synthetic */ boolean $isPassword;
    final /* synthetic */ SJowARcXwM $manager;
    final /* synthetic */ C1377OooO0oO $offsetMapping;
    final /* synthetic */ boolean $readOnly;
    final /* synthetic */ OooO0o $state;
    final /* synthetic */ C1385OooOOOo $transformedText;
    final /* synthetic */ Wja3o2vx62 $value;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoreTextFieldKt$CoreTextField$semanticsModifier$1(C1371OooO00o oooO00o, C1385OooOOOo oooOOOo, Wja3o2vx62 wja3o2vx62, boolean z, boolean z2, boolean z3, OooO0o oooO0o, C1377OooO0oO oooO0oO, SJowARcXwM sJowARcXwM, OooO0o oooO0o2) {
        super(1);
        this.$imeOptions = oooO00o;
        this.$transformedText = oooOOOo;
        this.$value = wja3o2vx62;
        this.$enabled = z;
        this.$isPassword = z2;
        this.$readOnly = z3;
        this.$state = oooO0o;
        this.$offsetMapping = oooO0oO;
        this.$manager = sJowARcXwM;
        this.$focusRequester = oooO0o2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1295OooO0Oo) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1295OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "$this$semantics");
        OooO0OO.OooO0o0(oooO0Oo, this.$imeOptions.DxDJysLV5r());
        OooO0OO.OooO0O0(oooO0Oo, this.$transformedText.Wja3o2vx62());
        OooO0OO.OooOO0o(oooO0Oo, this.$value.BsUTWEAMAI());
        if (!this.$enabled) {
            OooO0OO.Wja3o2vx62(oooO0Oo);
        }
        if (this.$isPassword) {
            ((cWbN6pumKk) oooO0Oo).OooO0Oo(BsUTWEAMAI.OooO0oo(), Unit.INSTANCE);
        }
        final OooO0o oooO0o = this.$state;
        OooO0OO.BsUTWEAMAI(oooO0Oo, new Function1<List<OooOO0O>, Boolean>() {
            public final Boolean invoke(List<OooOO0O> list) {
                boolean z;
                C8255OooO0o0.OooOOO0(list, "it");
                if (oooO0o.cWbN6pumKk() != null) {
                    OooO cWbN6pumKk = oooO0o.cWbN6pumKk();
                    C8255OooO0o0.OooOO0(cWbN6pumKk);
                    list.add(cWbN6pumKk.cWbN6pumKk());
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        final OooO0o oooO0o2 = this.$state;
        AnonymousClass2 r0 = new Function1<DxDJysLV5r, Boolean>() {
            public final Boolean invoke(DxDJysLV5r dxDJysLV5r) {
                C8255OooO0o0.OooOOO0(dxDJysLV5r, "it");
                Function1 OyIbF7L6XB = oooO0o2.OyIbF7L6XB();
                String BsUTWEAMAI = dxDJysLV5r.BsUTWEAMAI();
                int length = dxDJysLV5r.BsUTWEAMAI().length();
                OyIbF7L6XB.invoke(new Wja3o2vx62(BsUTWEAMAI, C8368OooOo0o.OooO0o0(length, length), 4));
                return Boolean.TRUE;
            }
        };
        androidx.compose.ui.semantics.cWbN6pumKk OooO0oO = androidx.compose.ui.semantics.Wja3o2vx62.OooO0oO();
        C1294HISPj7KHQ7 hISPj7KHQ7 = new C1294HISPj7KHQ7((String) null, r0);
        cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) oooO0Oo;
        cwbn6pumkk.OooO0Oo(OooO0oO, hISPj7KHQ7);
        final C1377OooO0oO oooO0oO = this.$offsetMapping;
        final boolean z = this.$enabled;
        final Wja3o2vx62 wja3o2vx62 = this.$value;
        final SJowARcXwM sJowARcXwM = this.$manager;
        final OooO0o oooO0o3 = this.$state;
        cwbn6pumkk.OooO0Oo(androidx.compose.ui.semantics.Wja3o2vx62.OooO0o(), new C1294HISPj7KHQ7((String) null, new Function3<Integer, Integer, Boolean, Boolean>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke(((Number) obj).intValue(), ((Number) obj2).intValue(), ((Boolean) obj3).booleanValue());
            }

            public final Boolean invoke(int i, int i2, boolean z) {
                if (!z) {
                    ((C1303OooOO0o) oooO0oO).getClass();
                }
                if (!z) {
                    ((C1303OooOO0o) oooO0oO).getClass();
                }
                boolean z2 = false;
                if (z) {
                    long BsUTWEAMAI = wja3o2vx62.BsUTWEAMAI();
                    int i3 = OooOOO0.HISPj7KHQ7;
                    if (!(i == ((int) (BsUTWEAMAI >> 32)) && i2 == ((int) (wja3o2vx62.BsUTWEAMAI() & 4294967295L)))) {
                        if ((i > i2 ? i2 : i) >= 0) {
                            if ((i < i2 ? i2 : i) <= wja3o2vx62.eyd3OXAZgV().length()) {
                                if (z || i == i2) {
                                    sJowARcXwM.OooO0o();
                                } else {
                                    sJowARcXwM.OooO0o0();
                                }
                                oooO0o3.OyIbF7L6XB().invoke(new Wja3o2vx62(wja3o2vx62.eyd3OXAZgV(), C8368OooOo0o.OooO0o0(i, i2), (OooOOO0) null));
                                z2 = true;
                            }
                        }
                        sJowARcXwM.OooO0o();
                    }
                }
                return Boolean.valueOf(z2);
            }
        }));
        final OooO0o oooO0o4 = this.$state;
        final OooO0o oooO0o5 = this.$focusRequester;
        final boolean z2 = this.$readOnly;
        OooO0OO.R7N8DF4OVS(oooO0Oo, new Function0<Boolean>() {
            public final Boolean invoke() {
                C1384OooOOOO BsUTWEAMAI;
                OooO0o oooO0o = oooO0o4;
                OooO0o oooO0o2 = oooO0o5;
                boolean z = !z2;
                if (!oooO0o.DxDJysLV5r()) {
                    oooO0o2.eyd3OXAZgV();
                } else if (z && (BsUTWEAMAI = oooO0o.BsUTWEAMAI()) != null) {
                    BsUTWEAMAI.Wja3o2vx62();
                }
                return Boolean.TRUE;
            }
        });
        final SJowARcXwM sJowARcXwM2 = this.$manager;
        cwbn6pumkk.OooO0Oo(androidx.compose.ui.semantics.Wja3o2vx62.OyIbF7L6XB(), new C1294HISPj7KHQ7((String) null, new Function0<Boolean>() {
            public final Boolean invoke() {
                sJowARcXwM2.OooO0o0();
                return Boolean.TRUE;
            }
        }));
        if (!OooOOO0.eyd3OXAZgV(this.$value.BsUTWEAMAI()) && !this.$isPassword) {
            final SJowARcXwM sJowARcXwM3 = this.$manager;
            cwbn6pumkk.OooO0Oo(androidx.compose.ui.semantics.Wja3o2vx62.Wja3o2vx62(), new C1294HISPj7KHQ7((String) null, new Function0<Boolean>() {
                public final Boolean invoke() {
                    sJowARcXwM3.OooO00o(true);
                    return Boolean.TRUE;
                }
            }));
            if (this.$enabled && !this.$readOnly) {
                final SJowARcXwM sJowARcXwM4 = this.$manager;
                cwbn6pumkk.OooO0Oo(androidx.compose.ui.semantics.Wja3o2vx62.DxDJysLV5r(), new C1294HISPj7KHQ7((String) null, new Function0<Boolean>() {
                    public final Boolean invoke() {
                        sJowARcXwM4.OooO0OO();
                        return Boolean.TRUE;
                    }
                }));
            }
        }
        if (this.$enabled && !this.$readOnly) {
            final SJowARcXwM sJowARcXwM5 = this.$manager;
            cwbn6pumkk.OooO0Oo(androidx.compose.ui.semantics.Wja3o2vx62.OooO00o(), new C1294HISPj7KHQ7((String) null, new Function0<Boolean>() {
                public final Boolean invoke() {
                    sJowARcXwM5.OooOo0O();
                    return Boolean.TRUE;
                }
            }));
        }
    }
}
