package androidx.navigation.fragment;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class FragmentNavigator$addPendingOps$1 extends Lambda implements Function1<Pair<? extends String, ? extends Boolean>, Boolean> {
    final /* synthetic */ String $id;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FragmentNavigator$addPendingOps$1(String str) {
        super(1);
        this.$id = str;
    }

    public final Boolean invoke(Pair<String, Boolean> pair) {
        C8255OooO0o0.OooOOO0(pair, "it");
        return Boolean.valueOf(C8255OooO0o0.OooO0o(pair.getFirst(), this.$id));
    }
}
