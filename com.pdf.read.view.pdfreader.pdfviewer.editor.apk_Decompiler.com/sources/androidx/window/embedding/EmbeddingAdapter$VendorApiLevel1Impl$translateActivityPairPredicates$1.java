package androidx.window.embedding;

import android.app.Activity;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class EmbeddingAdapter$VendorApiLevel1Impl$translateActivityPairPredicates$1 extends Lambda implements Function2<Activity, Activity, Boolean> {
    final /* synthetic */ Set<Object> $splitPairFilters;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EmbeddingAdapter$VendorApiLevel1Impl$translateActivityPairPredicates$1(Set<Object> set) {
        super(2);
        this.$splitPairFilters = set;
    }

    public final Boolean invoke(Activity activity, Activity activity2) {
        C8255OooO0o0.OooOOO0(activity, "first");
        C8255OooO0o0.OooOOO0(activity2, "second");
        Iterable iterable = this.$splitPairFilters;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it2 = iterable.iterator();
            if (it2.hasNext()) {
                C2371HISPj7KHQ7.OooOo00(it2.next());
                throw null;
            }
        }
        return false;
    }
}
