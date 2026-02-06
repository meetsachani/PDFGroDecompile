package oOOO0O0O.o0Ooo0O;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.install.InstallException;
import oOOO0O0O.o0oOOOoo.C5612OooO0o0;

/* renamed from: oOOO0O0O.o0Ooo0O.OooO0oo  reason: case insensitive filesystem */
public final class C5336OooO0oo extends C5333OooO0o {
    public final /* synthetic */ C5328OooO o0000OOo;
    private final String zze;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5336OooO0oo(C5328OooO oooO, TaskCompletionSource taskCompletionSource, String str) {
        super(oooO, new C5612OooO0o0("OnRequestInstallCallback"), taskCompletionSource);
        this.o0000OOo = oooO;
        this.zze = str;
    }

    public final void R7N8DF4OVS(Bundle bundle) {
        super.R7N8DF4OVS(bundle);
        int i = bundle.getInt("error.code", -2);
        TaskCompletionSource taskCompletionSource = this.o0000OO;
        if (i != 0) {
            taskCompletionSource.trySetException(new InstallException(bundle.getInt("error.code", -2)));
        } else {
            taskCompletionSource.trySetResult(C5328OooO.DxDJysLV5r(this.o0000OOo, bundle, this.zze));
        }
    }
}
