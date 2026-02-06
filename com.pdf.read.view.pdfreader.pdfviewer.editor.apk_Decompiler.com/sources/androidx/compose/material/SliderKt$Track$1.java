package androidx.compose.material;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o00000Oo.C1093OooOO0o;
import oOOO0O0O.o00000Oo.C1107OooOooo;
import oOOO0O0O.o00000Oo.C1116Oooo0oo;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o0000Ooo.C1288cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SliderKt$Track$1 extends Lambda implements Function1<C1286SJowARcXwM, Unit> {
    final /* synthetic */ o00000O $activeTickColor;
    final /* synthetic */ o00000O $activeTrackColor;
    final /* synthetic */ o00000O $inactiveTickColor;
    final /* synthetic */ o00000O $inactiveTrackColor;
    final /* synthetic */ float $positionFractionEnd;
    final /* synthetic */ float $positionFractionStart;
    final /* synthetic */ float $thumbPx;
    final /* synthetic */ List<Float> $tickFractions;
    final /* synthetic */ float $trackStrokeWidth;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SliderKt$Track$1(float f, o00000O o00000o, float f2, float f3, float f4, o00000O o00000o2, List<Float> list, o00000O o00000o3, o00000O o00000o4) {
        super(1);
        this.$thumbPx = f;
        this.$inactiveTrackColor = o00000o;
        this.$trackStrokeWidth = f2;
        this.$positionFractionEnd = f3;
        this.$positionFractionStart = f4;
        this.$activeTrackColor = o00000o2;
        this.$tickFractions = list;
        this.$inactiveTickColor = o00000o3;
        this.$activeTickColor = o00000o4;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1286SJowARcXwM) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1286SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "$this$Canvas");
        boolean z = sJowARcXwM.getLayoutDirection() == LayoutDirection.Rtl;
        long BsUTWEAMAI = Wja3o2vx62.BsUTWEAMAI(this.$thumbPx, eyd3OXAZgV.cWbN6pumKk(sJowARcXwM.OoooOOO()));
        long BsUTWEAMAI2 = Wja3o2vx62.BsUTWEAMAI(R7N8DF4OVS.cWbN6pumKk(sJowARcXwM.SJowARcXwM()) - this.$thumbPx, eyd3OXAZgV.cWbN6pumKk(sJowARcXwM.OoooOOO()));
        long j = z ? BsUTWEAMAI2 : BsUTWEAMAI;
        long j2 = z ? BsUTWEAMAI : BsUTWEAMAI2;
        C1286SJowARcXwM.OoooOo0(sJowARcXwM, ((OooOO0O) this.$inactiveTrackColor.getValue()).OooO0oo(), j, j2, this.$trackStrokeWidth, C1116Oooo0oo.Round, 480);
        C1286SJowARcXwM.OoooOo0(sJowARcXwM, ((OooOO0O) this.$activeTrackColor.getValue()).OooO0oo(), Wja3o2vx62.BsUTWEAMAI(((eyd3OXAZgV.R7N8DF4OVS(j2) - eyd3OXAZgV.R7N8DF4OVS(j)) * this.$positionFractionStart) + eyd3OXAZgV.R7N8DF4OVS(j), eyd3OXAZgV.cWbN6pumKk(sJowARcXwM.OoooOOO())), Wja3o2vx62.BsUTWEAMAI(((eyd3OXAZgV.R7N8DF4OVS(j2) - eyd3OXAZgV.R7N8DF4OVS(j)) * this.$positionFractionEnd) + eyd3OXAZgV.R7N8DF4OVS(j), eyd3OXAZgV.cWbN6pumKk(sJowARcXwM.OoooOOO())), this.$trackStrokeWidth, C1116Oooo0oo.Round, 480);
        float f = this.$positionFractionEnd;
        float f2 = this.$positionFractionStart;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object next : this.$tickFractions) {
            float floatValue = ((Number) next).floatValue();
            Boolean valueOf = Boolean.valueOf(floatValue > f || floatValue < f2);
            Object obj = linkedHashMap.get(valueOf);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(valueOf, obj);
            }
            ((List) obj).add(next);
        }
        o00000O o00000o = this.$inactiveTickColor;
        o00000O o00000o2 = this.$activeTickColor;
        float f3 = this.$trackStrokeWidth;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            boolean booleanValue = ((Boolean) entry.getKey()).booleanValue();
            Iterable<Number> iterable = (List) entry.getValue();
            ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
            for (Number floatValue2 : iterable) {
                float floatValue3 = floatValue2.floatValue();
                arrayList.add(new eyd3OXAZgV(Wja3o2vx62.BsUTWEAMAI(eyd3OXAZgV.R7N8DF4OVS(Wja3o2vx62.BsUTWEAMAI(C3595DxDJysLV5r.Oooo0(eyd3OXAZgV.R7N8DF4OVS(j), eyd3OXAZgV.R7N8DF4OVS(j2), floatValue3), C3595DxDJysLV5r.Oooo0(eyd3OXAZgV.cWbN6pumKk(j), eyd3OXAZgV.cWbN6pumKk(j2), floatValue3))), eyd3OXAZgV.cWbN6pumKk(sJowARcXwM.OoooOOO()))));
            }
            int Wja3o2vx62 = C1107OooOooo.Points;
            long OooO0oo = ((OooOO0O) (booleanValue ? o00000o : o00000o2).getValue()).OooO0oo();
            int Wja3o2vx622 = C1116Oooo0oo.Round;
            C1286SJowARcXwM.SJowARcXwM.getClass();
            sJowARcXwM.OooO(arrayList, Wja3o2vx62, OooO0oo, f3, Wja3o2vx622, 1.0f, (C1093OooOO0o) null, C1288cWbN6pumKk.HISPj7KHQ7());
        }
    }
}
