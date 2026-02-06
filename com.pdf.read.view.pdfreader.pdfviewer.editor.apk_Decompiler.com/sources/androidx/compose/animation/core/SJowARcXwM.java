package androidx.compose.animation.core;

import kotlin.jvm.functions.Function1;
import oOOO0O0O.Ooooo00.C0867Oooo0O0;
import oOOO0O0O.Ooooo00.Oooo0;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o000Ooo.C1481BsUTWEAMAI;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class SJowARcXwM {
    private static final Oooo0 DpOffsetToVector = HISPj7KHQ7(VectorConvertersKt$DpOffsetToVector$1.INSTANCE, VectorConvertersKt$DpOffsetToVector$2.INSTANCE);
    private static final Oooo0 DpToVector = HISPj7KHQ7(VectorConvertersKt$DpToVector$1.INSTANCE, VectorConvertersKt$DpToVector$2.INSTANCE);
    private static final Oooo0 FloatToVector = HISPj7KHQ7(VectorConvertersKt$FloatToVector$1.INSTANCE, VectorConvertersKt$FloatToVector$2.INSTANCE);
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final Oooo0 IntOffsetToVector = HISPj7KHQ7(VectorConvertersKt$IntOffsetToVector$1.INSTANCE, VectorConvertersKt$IntOffsetToVector$2.INSTANCE);
    private static final Oooo0 IntSizeToVector = HISPj7KHQ7(VectorConvertersKt$IntSizeToVector$1.INSTANCE, VectorConvertersKt$IntSizeToVector$2.INSTANCE);
    private static final Oooo0 IntToVector = HISPj7KHQ7(VectorConvertersKt$IntToVector$1.INSTANCE, VectorConvertersKt$IntToVector$2.INSTANCE);
    private static final Oooo0 OffsetToVector = HISPj7KHQ7(VectorConvertersKt$OffsetToVector$1.INSTANCE, VectorConvertersKt$OffsetToVector$2.INSTANCE);
    private static final Oooo0 RectToVector = HISPj7KHQ7(VectorConvertersKt$RectToVector$1.INSTANCE, VectorConvertersKt$RectToVector$2.INSTANCE);
    private static final Oooo0 SizeToVector = HISPj7KHQ7(VectorConvertersKt$SizeToVector$1.INSTANCE, VectorConvertersKt$SizeToVector$2.INSTANCE);

    public static final Oooo0 BsUTWEAMAI() {
        return DpToVector;
    }

    public static final Oooo0 DxDJysLV5r() {
        return RectToVector;
    }

    public static final C0867Oooo0O0 HISPj7KHQ7(Function1 function1, Function1 function12) {
        C8255OooO0o0.OooOOO0(function1, "convertToVector");
        C8255OooO0o0.OooOOO0(function12, "convertFromVector");
        return new C0867Oooo0O0(function1, function12);
    }

    public static final Oooo0 OooO00o() {
        return IntSizeToVector;
    }

    public static final Oooo0 OyIbF7L6XB() {
        int i = C1492cWbN6pumKk.HISPj7KHQ7;
        return IntOffsetToVector;
    }

    public static final Oooo0 R7N8DF4OVS() {
        int i = C1481BsUTWEAMAI.HISPj7KHQ7;
        return DpOffsetToVector;
    }

    public static final Oooo0 SJowARcXwM() {
        int i = eyd3OXAZgV.HISPj7KHQ7;
        return OffsetToVector;
    }

    public static final Oooo0 Wja3o2vx62() {
        return FloatToVector;
    }

    public static final Oooo0 cWbN6pumKk() {
        int i = R7N8DF4OVS.HISPj7KHQ7;
        return SizeToVector;
    }

    public static final Oooo0 eyd3OXAZgV() {
        return IntToVector;
    }
}
