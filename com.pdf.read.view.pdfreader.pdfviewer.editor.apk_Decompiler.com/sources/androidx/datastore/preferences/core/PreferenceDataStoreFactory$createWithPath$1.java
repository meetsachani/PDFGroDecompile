package androidx.datastore.preferences.core;

import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oooOO.C8787OooOo;

final class PreferenceDataStoreFactory$createWithPath$1 extends Lambda implements Function0<File> {
    final /* synthetic */ Function0<C8787OooOo> $produceFile;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PreferenceDataStoreFactory$createWithPath$1(Function0<C8787OooOo> function0) {
        super(0);
        this.$produceFile = function0;
    }

    public final File invoke() {
        return this.$produceFile.invoke().SJowARcXwM();
    }
}
