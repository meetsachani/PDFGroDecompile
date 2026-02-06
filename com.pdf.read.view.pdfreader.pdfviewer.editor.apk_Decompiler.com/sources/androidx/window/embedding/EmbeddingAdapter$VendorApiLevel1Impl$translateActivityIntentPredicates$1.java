package androidx.window.embedding;

import android.app.Activity;
import android.content.Intent;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class EmbeddingAdapter$VendorApiLevel1Impl$translateActivityIntentPredicates$1 extends Lambda implements Function2<Activity, Intent, Boolean> {
    final /* synthetic */ Set<Object> $splitPairFilters;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EmbeddingAdapter$VendorApiLevel1Impl$translateActivityIntentPredicates$1(Set<Object> set) {
        super(2);
        this.$splitPairFilters = set;
    }

    public final Boolean invoke(Activity activity, Intent intent) {
        C8255OooO0o0.OooOOO0(activity, "first");
        C8255OooO0o0.OooOOO0(intent, "second");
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
