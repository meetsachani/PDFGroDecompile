package androidx.compose.material;

import com.google.firebase.messaging.Constants;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00Ooo.C2612o00Ooo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class SwipeToDismissKt$SwipeToDismiss$2$thresholds$1$1 extends Lambda implements Function2<DismissValue, DismissValue, C2612o00Ooo> {
    final /* synthetic */ Function1<DismissDirection, C2612o00Ooo> $dismissThresholds;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SwipeToDismissKt$SwipeToDismiss$2$thresholds$1$1(Function1<? super DismissDirection, ? extends C2612o00Ooo> function1) {
        super(2);
        this.$dismissThresholds = function1;
    }

    public final C2612o00Ooo invoke(DismissValue dismissValue, DismissValue dismissValue2) {
        C8255OooO0o0.OooOOO0(dismissValue, Constants.MessagePayloadKeys.FROM);
        C8255OooO0o0.OooOOO0(dismissValue2, "to");
        Function1<DismissDirection, C2612o00Ooo> function1 = this.$dismissThresholds;
        DismissDirection dismissDirection = null;
        if (!(dismissValue == dismissValue2 && dismissValue == DismissValue.Default)) {
            if (dismissValue == dismissValue2 && dismissValue == DismissValue.DismissedToEnd) {
                dismissDirection = DismissDirection.StartToEnd;
            } else if (dismissValue == dismissValue2 && dismissValue == DismissValue.DismissedToStart) {
                dismissDirection = DismissDirection.EndToStart;
            } else {
                DismissValue dismissValue3 = DismissValue.Default;
                if (dismissValue == dismissValue3 && dismissValue2 == DismissValue.DismissedToEnd) {
                    dismissDirection = DismissDirection.StartToEnd;
                } else if (dismissValue == dismissValue3 && dismissValue2 == DismissValue.DismissedToStart) {
                    dismissDirection = DismissDirection.EndToStart;
                } else if (dismissValue == DismissValue.DismissedToEnd && dismissValue2 == dismissValue3) {
                    dismissDirection = DismissDirection.StartToEnd;
                } else if (dismissValue == DismissValue.DismissedToStart && dismissValue2 == dismissValue3) {
                    dismissDirection = DismissDirection.EndToStart;
                }
            }
        }
        C8255OooO0o0.OooOO0(dismissDirection);
        return function1.invoke(dismissDirection);
    }
}
