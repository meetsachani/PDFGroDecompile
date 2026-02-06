package androidx.collection;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOo0.C0783OooOOO;

final class ObjectList$toString$1 extends Lambda implements Function1<Object, CharSequence> {
    final /* synthetic */ C0783OooOOO this$0;

    public ObjectList$toString$1(C0783OooOOO oooOOO) {
        super(1);
    }

    public final CharSequence invoke(Object obj) {
        if (obj == null) {
            return "(this)";
        }
        return String.valueOf(obj);
    }
}
