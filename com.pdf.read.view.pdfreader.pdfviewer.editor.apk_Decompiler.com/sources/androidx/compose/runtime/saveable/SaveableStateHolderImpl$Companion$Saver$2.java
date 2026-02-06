package androidx.compose.runtime.saveable;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class SaveableStateHolderImpl$Companion$Saver$2 extends Lambda implements Function1<Map<Object, Map<String, ? extends List<? extends Object>>>, BsUTWEAMAI> {
    public static final SaveableStateHolderImpl$Companion$Saver$2 INSTANCE = new SaveableStateHolderImpl$Companion$Saver$2();

    public SaveableStateHolderImpl$Companion$Saver$2() {
        super(1);
    }

    public final BsUTWEAMAI invoke(Map<Object, Map<String, List<Object>>> map) {
        return new BsUTWEAMAI(map);
    }
}
