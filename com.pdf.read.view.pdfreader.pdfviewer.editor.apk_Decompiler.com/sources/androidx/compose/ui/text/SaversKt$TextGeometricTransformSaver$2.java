package androidx.compose.ui.text;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000O0o.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SaversKt$TextGeometricTransformSaver$2 extends Lambda implements Function1<Object, OooO0O0> {
    public static final SaversKt$TextGeometricTransformSaver$2 INSTANCE = new SaversKt$TextGeometricTransformSaver$2();

    public SaversKt$TextGeometricTransformSaver$2() {
        super(1);
    }

    public final OooO0O0 invoke(Object obj) {
        C8255OooO0o0.OooOOO0(obj, "it");
        List list = (List) obj;
        return new OooO0O0(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
    }
}
