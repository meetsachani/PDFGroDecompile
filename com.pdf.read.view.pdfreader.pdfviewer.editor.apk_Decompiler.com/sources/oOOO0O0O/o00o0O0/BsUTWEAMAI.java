package oOOO0O0O.o00o0O0;

import android.app.Activity;
import android.content.Intent;
import androidx.window.extensions.core.util.function.Predicate;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.Collection;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class BsUTWEAMAI implements Predicate {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ C2782eyd3OXAZgV Wja3o2vx62;

    public /* synthetic */ BsUTWEAMAI(C2782eyd3OXAZgV eyd3oxazgv, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = eyd3oxazgv;
    }

    public final boolean test(Object obj) {
        switch (this.HISPj7KHQ7) {
            case 0:
                Activity activity = (Activity) obj;
                C2782eyd3OXAZgV eyd3oxazgv = this.Wja3o2vx62;
                C8255OooO0o0.OooOOO0(eyd3oxazgv, "$rule");
                Iterable<C2772HISPj7KHQ7> eyd3OXAZgV = eyd3oxazgv.eyd3OXAZgV();
                if ((eyd3OXAZgV instanceof Collection) && ((Collection) eyd3OXAZgV).isEmpty()) {
                    return false;
                }
                for (C2772HISPj7KHQ7 HISPj7KHQ72 : eyd3OXAZgV) {
                    C8255OooO0o0.OooOO0o(activity, "activity");
                    if (HISPj7KHQ72.HISPj7KHQ7(activity)) {
                        return true;
                    }
                }
                return false;
            default:
                Intent intent = (Intent) obj;
                C2782eyd3OXAZgV eyd3oxazgv2 = this.Wja3o2vx62;
                C8255OooO0o0.OooOOO0(eyd3oxazgv2, "$rule");
                Iterable<C2772HISPj7KHQ7> eyd3OXAZgV2 = eyd3oxazgv2.eyd3OXAZgV();
                if ((eyd3OXAZgV2 instanceof Collection) && ((Collection) eyd3OXAZgV2).isEmpty()) {
                    return false;
                }
                for (C2772HISPj7KHQ7 Wja3o2vx622 : eyd3OXAZgV2) {
                    C8255OooO0o0.OooOO0o(intent, SDKConstants.PARAM_INTENT);
                    if (Wja3o2vx622.Wja3o2vx62(intent)) {
                        return true;
                    }
                }
                return false;
        }
    }
}
