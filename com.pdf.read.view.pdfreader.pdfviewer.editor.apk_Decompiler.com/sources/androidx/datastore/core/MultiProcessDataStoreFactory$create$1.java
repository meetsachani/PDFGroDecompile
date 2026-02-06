package androidx.datastore.core;

import java.io.File;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000o0OO.OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;

final class MultiProcessDataStoreFactory$create$1 extends Lambda implements Function1<File, OooO0o> {
    final /* synthetic */ C8365OooOo0 $scope;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MultiProcessDataStoreFactory$create$1(C8365OooOo0 oooOo0) {
        super(1);
        this.$scope = oooOo0;
    }

    public final OooO0o invoke(File file) {
        C8255OooO0o0.OooOOO0(file, "it");
        return new SJowARcXwM(this.$scope.getCoroutineContext(), file);
    }
}
