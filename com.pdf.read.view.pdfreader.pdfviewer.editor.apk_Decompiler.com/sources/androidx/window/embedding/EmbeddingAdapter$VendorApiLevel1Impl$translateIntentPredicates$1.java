package androidx.window.embedding;

import android.content.Intent;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00o0O0.C2772HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class EmbeddingAdapter$VendorApiLevel1Impl$translateIntentPredicates$1 extends Lambda implements Function1<Intent, Boolean> {
    final /* synthetic */ Set<C2772HISPj7KHQ7> $activityFilters;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EmbeddingAdapter$VendorApiLevel1Impl$translateIntentPredicates$1(Set<C2772HISPj7KHQ7> set) {
        super(1);
        this.$activityFilters = set;
    }

    public final Boolean invoke(Intent intent) {
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        Iterable iterable = this.$activityFilters;
        boolean z = false;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it2 = iterable.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((C2772HISPj7KHQ7) it2.next()).Wja3o2vx62(intent)) {
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
