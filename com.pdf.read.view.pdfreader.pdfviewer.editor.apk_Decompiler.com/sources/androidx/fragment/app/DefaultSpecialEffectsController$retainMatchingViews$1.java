package androidx.fragment.app;

import android.view.View;
import java.util.Collection;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class DefaultSpecialEffectsController$retainMatchingViews$1 extends Lambda implements Function1<Map.Entry<String, View>, Boolean> {
    final /* synthetic */ Collection<String> $names;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DefaultSpecialEffectsController$retainMatchingViews$1(Collection<String> collection) {
        super(1);
        this.$names = collection;
    }

    public final Boolean invoke(Map.Entry<String, View> entry) {
        C8255OooO0o0.OooOOO0(entry, "entry");
        int i = C1550OoooOo0.HISPj7KHQ7;
        return Boolean.valueOf(OooOO0.o00000(this.$names, C1545OoooO00.R7N8DF4OVS(entry.getValue())));
    }
}
