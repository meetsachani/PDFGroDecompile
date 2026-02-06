package androidx.datastore.preferences.core;

import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oO0oO.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8787OooOo;

final class PreferenceDataStoreFactory$create$delegate$1 extends Lambda implements Function0<C8787OooOo> {
    final /* synthetic */ Function0<File> $produceFile;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PreferenceDataStoreFactory$create$delegate$1(Function0<? extends File> function0) {
        super(0);
        this.$produceFile = function0;
    }

    public final C8787OooOo invoke() {
        File invoke = this.$produceFile.invoke();
        if (OyIbF7L6XB.Oooo0(invoke).equals("preferences_pb")) {
            String str = C8787OooOo.o0000OO0;
            File absoluteFile = invoke.getAbsoluteFile();
            C8255OooO0o0.OooOO0o(absoluteFile, "file.absoluteFile");
            return C7678HISPj7KHQ7.DxDJysLV5r(absoluteFile);
        }
        throw new IllegalStateException(("File extension for file: " + invoke + " does not match required extension for Preferences file: preferences_pb").toString());
    }
}
