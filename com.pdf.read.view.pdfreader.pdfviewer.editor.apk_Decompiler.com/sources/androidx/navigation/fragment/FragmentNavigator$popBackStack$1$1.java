package androidx.navigation.fragment;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class FragmentNavigator$popBackStack$1$1 extends Lambda implements Function1<Pair<? extends String, ? extends Boolean>, String> {
    public static final FragmentNavigator$popBackStack$1$1 INSTANCE = new FragmentNavigator$popBackStack$1$1();

    public FragmentNavigator$popBackStack$1$1() {
        super(1);
    }

    public final String invoke(Pair<String, Boolean> pair) {
        C8255OooO0o0.OooOOO0(pair, "it");
        return pair.getFirst();
    }
}
