package androidx.compose.foundation;

import android.view.View;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.draw.HISPj7KHQ7;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.semantics.cWbN6pumKk;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$LongRef;
import kotlinx.coroutines.channels.BufferOverflow;
import oOOO0O0O.Ooooo0o.C0894OooOOOo;
import oOOO0O0O.Ooooo0o.C0895OooOOo;
import oOOO0O0O.Ooooo0o.C0896OooOOo0;
import oOOO0O0O.Ooooo0o.OooOO0;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o0000o0.C1295OooO0Oo;
import oOOO0O0O.o000Ooo.C1489R7N8DF4OVS;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8462OooOOo0;
import oOOO0O0O.oO0oOoo0.C8487OoooO;
import oOOO0O0O.oO0oOoo0.C8497Ooooo00;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

final class MagnifierKt$magnifier$4 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ Function1<C1491Wja3o2vx62, eyd3OXAZgV> $magnifierCenter;
    final /* synthetic */ Function1<C1489R7N8DF4OVS, Unit> $onSizeChanged;
    final /* synthetic */ C0896OooOOo0 $platformMagnifierFactory;
    final /* synthetic */ Function1<C1491Wja3o2vx62, eyd3OXAZgV> $sourceCenter;
    final /* synthetic */ OooOO0 $style;
    final /* synthetic */ float $zoom;

    @C8241eyd3OXAZgV(c = "androidx.compose.foundation.MagnifierKt$magnifier$4$1", f = "Magnifier.kt", l = {365}, m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.MagnifierKt$magnifier$4$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            AnonymousClass1 r1 = new AnonymousClass1(oooOOo0, oooOO02, view, wja3o2vx62, f, ooooO2, OyIbF7L6XB4, o00000o2, o00000o, oooo0oO3, oooo0oO4, oooo0oO5, eyd3oxazgv);
            r1.L$0 = obj;
            return r1;
        }

        public final Object invokeSuspend(Object obj) {
            C0894OooOOOo oooOOOo;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                C8365OooOo0 oooOo0 = (C8365OooOo0) this.L$0;
                C0894OooOOOo HISPj7KHQ7 = oooOOo0.HISPj7KHQ7(oooOO02, view, wja3o2vx62, f);
                final Ref$LongRef ref$LongRef = new Ref$LongRef();
                final C0895OooOOo oooOOo = (C0895OooOOo) HISPj7KHQ7;
                long DxDJysLV5r = oooOOo.DxDJysLV5r();
                C1491Wja3o2vx62 wja3o2vx62 = wja3o2vx62;
                Function1 r6 = MagnifierKt$magnifier$4.m74invoke$lambda6(OyIbF7L6XB4);
                if (r6 != null) {
                    r6.invoke(new C1489R7N8DF4OVS(wja3o2vx62.OooO0Oo(C9591OooOO0o.Oooo0oo(DxDJysLV5r))));
                }
                ref$LongRef.element = DxDJysLV5r;
                kotlinx.coroutines.flow.BsUTWEAMAI.OooO0o(new C8462OooOOo0(ooooO2, new Function2<Unit, C9872eyd3OXAZgV<? super Unit>, Object>((C9872eyd3OXAZgV<? super AnonymousClass1>) null) {
                    int label;

                    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
                        return 

                        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                        public MagnifierKt$magnifier$4(Function1<? super C1491Wja3o2vx62, eyd3OXAZgV> function1, Function1<? super C1491Wja3o2vx62, eyd3OXAZgV> function12, float f, Function1<? super C1489R7N8DF4OVS, Unit> function13, C0896OooOOo0 oooOOo0, OooOO0 oooOO0) {
                            super(3);
                            this.$sourceCenter = function1;
                            this.$magnifierCenter = function12;
                            this.$zoom = f;
                            this.$onSizeChanged = function13;
                            this.$platformMagnifierFactory = oooOOo0;
                            this.$style = oooOO0;
                        }

                        /* access modifiers changed from: private */
                        /* renamed from: invoke$lambda-1  reason: not valid java name */
                        public static final long m68invoke$lambda1(C3036Oooo0oO oooo0oO) {
                            return ((eyd3OXAZgV) oooo0oO.getValue()).OooO0OO();
                        }

                        /* access modifiers changed from: private */
                        /* renamed from: invoke$lambda-10  reason: not valid java name */
                        public static final boolean m69invoke$lambda10(o00000O o00000o) {
                            return ((Boolean) o00000o.getValue()).booleanValue();
                        }

                        /* access modifiers changed from: private */
                        /* renamed from: invoke$lambda-2  reason: not valid java name */
                        public static final void m70invoke$lambda2(C3036Oooo0oO oooo0oO, long j) {
                            oooo0oO.setValue(new eyd3OXAZgV(j));
                        }

                        /* access modifiers changed from: private */
                        /* renamed from: invoke$lambda-3  reason: not valid java name */
                        public static final Function1<C1491Wja3o2vx62, eyd3OXAZgV> m71invoke$lambda3(o00000O o00000o) {
                            return (Function1) o00000o.getValue();
                        }

                        /* access modifiers changed from: private */
                        /* renamed from: invoke$lambda-4  reason: not valid java name */
                        public static final Function1<C1491Wja3o2vx62, eyd3OXAZgV> m72invoke$lambda4(o00000O o00000o) {
                            return (Function1) o00000o.getValue();
                        }

                        /* access modifiers changed from: private */
                        /* renamed from: invoke$lambda-5  reason: not valid java name */
                        public static final float m73invoke$lambda5(o00000O o00000o) {
                            return ((Number) o00000o.getValue()).floatValue();
                        }

                        /* access modifiers changed from: private */
                        /* renamed from: invoke$lambda-6  reason: not valid java name */
                        public static final Function1<C1489R7N8DF4OVS, Unit> m74invoke$lambda6(o00000O o00000o) {
                            return (Function1) o00000o.getValue();
                        }

                        /* access modifiers changed from: private */
                        /* renamed from: invoke$lambda-8  reason: not valid java name */
                        public static final long m75invoke$lambda8(o00000O o00000o) {
                            return ((eyd3OXAZgV) o00000o.getValue()).OooO0OO();
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
                        }

                        public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
                            C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
                            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
                            dxDJysLV5r.o0ooOO0(-454877003);
                            final View view = (View) dxDJysLV5r.OooOOOO(AndroidCompositionLocals_androidKt.cWbN6pumKk());
                            final C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
                            dxDJysLV5r.o0ooOO0(-492369756);
                            Object OooooOo = dxDJysLV5r.OooooOo();
                            if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                                OooooOo = BsUTWEAMAI.cWbN6pumKk(new eyd3OXAZgV(eyd3OXAZgV.Unspecified), C3031Oooo00o.o0000Oo);
                                dxDJysLV5r.o000000(OooooOo);
                            }
                            dxDJysLV5r.OooOo(false);
                            C3036Oooo0oO oooo0oO = (C3036Oooo0oO) OooooOo;
                            C3036Oooo0oO OyIbF7L6XB = BsUTWEAMAI.OyIbF7L6XB(this.$sourceCenter, dxDJysLV5r);
                            C3036Oooo0oO OyIbF7L6XB2 = BsUTWEAMAI.OyIbF7L6XB(this.$magnifierCenter, dxDJysLV5r);
                            C3036Oooo0oO OyIbF7L6XB3 = BsUTWEAMAI.OyIbF7L6XB(Float.valueOf(this.$zoom), dxDJysLV5r);
                            final C3036Oooo0oO OyIbF7L6XB4 = BsUTWEAMAI.OyIbF7L6XB(this.$onSizeChanged, dxDJysLV5r);
                            dxDJysLV5r.o0ooOO0(-492369756);
                            Object OooooOo2 = dxDJysLV5r.OooooOo();
                            if (OooooOo2 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                                OooooOo2 = BsUTWEAMAI.BsUTWEAMAI(new MagnifierKt$magnifier$4$sourceCenterInRoot$2$1(wja3o2vx62, OyIbF7L6XB, oooo0oO));
                                dxDJysLV5r.o000000(OooooOo2);
                            }
                            dxDJysLV5r.OooOo(false);
                            final o00000O o00000o = (o00000O) OooooOo2;
                            dxDJysLV5r.o0ooOO0(-492369756);
                            Object OooooOo3 = dxDJysLV5r.OooooOo();
                            if (OooooOo3 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                                OooooOo3 = BsUTWEAMAI.BsUTWEAMAI(new MagnifierKt$magnifier$4$isMagnifierShown$2$1(o00000o));
                                dxDJysLV5r.o000000(OooooOo3);
                            }
                            dxDJysLV5r.OooOo(false);
                            final o00000O o00000o2 = (o00000O) OooooOo3;
                            dxDJysLV5r.o0ooOO0(-492369756);
                            Object OooooOo4 = dxDJysLV5r.OooooOo();
                            if (OooooOo4 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                                OooooOo4 = C8497Ooooo00.Wja3o2vx62(1, 0, BufferOverflow.DROP_OLDEST, 2);
                                dxDJysLV5r.o000000(OooooOo4);
                            }
                            dxDJysLV5r.OooOo(false);
                            final C8487OoooO ooooO = (C8487OoooO) OooooOo4;
                            Float valueOf = Float.valueOf(this.$platformMagnifierFactory.Wja3o2vx62() ? 0.0f : this.$zoom);
                            OooOO0 oooOO0 = this.$style;
                            Object[] objArr = {view, wja3o2vx62, valueOf, oooOO0, Boolean.valueOf(C8255OooO0o0.OooO0o(oooOO0, OooOO0.TextDefault))};
                            final C0896OooOOo0 oooOOo0 = this.$platformMagnifierFactory;
                            final OooOO0 oooOO02 = this.$style;
                            AnonymousClass1 r0 = r4;
                            final float f = this.$zoom;
                            Object[] objArr2 = objArr;
                            final C8487OoooO ooooO2 = ooooO;
                            C3036Oooo0oO oooo0oO2 = oooo0oO;
                            final C3036Oooo0oO oooo0oO3 = OyIbF7L6XB2;
                            final C3036Oooo0oO oooo0oO4 = oooo0oO2;
                            final C3036Oooo0oO oooo0oO5 = OyIbF7L6XB3;
                            AnonymousClass1 r4 = new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null);
                            C3017OooOo.R7N8DF4OVS(objArr2, r0, dxDJysLV5r);
                            final C3036Oooo0oO oooo0oO6 = oooo0oO2;
                            final o00000O o00000o3 = o00000o;
                            OooO0O0 Wja3o2vx62 = androidx.compose.ui.semantics.eyd3OXAZgV.Wja3o2vx62(HISPj7KHQ7.HISPj7KHQ7(oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOOo(oooO0O0, new Function1<C1174OooO0Oo, Unit>() {
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((C1174OooO0Oo) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(C1174OooO0Oo oooO0Oo) {
                                    C8255OooO0o0.OooOOO0(oooO0Oo, "it");
                                    MagnifierKt$magnifier$4.m70invoke$lambda2(oooo0oO6, oOOO0O0O.oOOO0OO0.Wja3o2vx62.Oooo0OO(oooO0Oo));
                                }
                            }), new Function1<C1286SJowARcXwM, Unit>() {
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((C1286SJowARcXwM) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(C1286SJowARcXwM sJowARcXwM) {
                                    C8255OooO0o0.OooOOO0(sJowARcXwM, "$this$drawBehind");
                                    ooooO.HISPj7KHQ7(Unit.INSTANCE);
                                }
                            }), false, new Function1<C1295OooO0Oo, Unit>() {
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((C1295OooO0Oo) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(C1295OooO0Oo oooO0Oo) {
                                    C8255OooO0o0.OooOOO0(oooO0Oo, "$this$semantics");
                                    cWbN6pumKk HISPj7KHQ7 = OooO00o.HISPj7KHQ7();
                                    final o00000O o00000o = o00000o3;
                                    ((oOOO0O0O.o0000o0.cWbN6pumKk) oooO0Oo).OooO0Oo(HISPj7KHQ7, new Function0<eyd3OXAZgV>() {
                                        public /* synthetic */ Object invoke() {
                                            return new eyd3OXAZgV(m76invokeF1C5BW0());
                                        }

                                        /* renamed from: invoke-F1C5BW0  reason: not valid java name */
                                        public final long m76invokeF1C5BW0() {
                                            return MagnifierKt$magnifier$4.m75invoke$lambda8(o00000o);
                                        }
                                    });
                                }
                            });
                            dxDJysLV5r.OooOo(false);
                            return Wja3o2vx62;
                        }
                    }
