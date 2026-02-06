package androidx.navigation;

import android.os.Bundle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class NavController$executeRestoreState$3 extends Lambda implements Function1<eyd3OXAZgV, Unit> {
    final /* synthetic */ Bundle $args;
    final /* synthetic */ List<eyd3OXAZgV> $entries;
    final /* synthetic */ Ref$IntRef $lastNavigatedIndex;
    final /* synthetic */ Ref$BooleanRef $navigated;
    final /* synthetic */ BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NavController$executeRestoreState$3(Ref$BooleanRef ref$BooleanRef, List<eyd3OXAZgV> list, Ref$IntRef ref$IntRef, BsUTWEAMAI bsUTWEAMAI, Bundle bundle) {
        super(1);
        this.$navigated = ref$BooleanRef;
        this.$entries = list;
        this.$lastNavigatedIndex = ref$IntRef;
        this.this$0 = bsUTWEAMAI;
        this.$args = bundle;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((eyd3OXAZgV) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(eyd3OXAZgV eyd3oxazgv) {
        List<eyd3OXAZgV> list;
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "entry");
        this.$navigated.element = true;
        int indexOf = this.$entries.indexOf(eyd3oxazgv);
        if (indexOf != -1) {
            int i = indexOf + 1;
            list = this.$entries.subList(this.$lastNavigatedIndex.element, i);
            this.$lastNavigatedIndex.element = i;
        } else {
            list = EmptyList.INSTANCE;
        }
        this.this$0.OooO0o0(eyd3oxazgv.DxDJysLV5r(), this.$args, eyd3oxazgv, list);
    }
}
