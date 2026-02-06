package oOOO0O0O.o0Ooo0O;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import oOOO0O0O.o0oOOOoo.C5603BsUTWEAMAI;
import oOOO0O0O.o0oOOOoo.C5607OooO00o;
import oOOO0O0O.o0oOOOoo.C5612OooO0o0;

/* renamed from: oOOO0O0O.o0Ooo0O.OooO0o  reason: case insensitive filesystem */
public abstract class C5333OooO0o extends C5603BsUTWEAMAI implements C5607OooO00o {
    public final TaskCompletionSource o0000OO;
    public final C5612OooO0o0 o0000OO0;
    public final /* synthetic */ C5328OooO o0000OOO;

    public C5333OooO0o(C5328OooO oooO, C5612OooO0o0 oooO0o0, TaskCompletionSource taskCompletionSource) {
        this.o0000OOO = oooO;
        attachInterface(this, "com.google.android.play.core.appupdate.protocol.IAppUpdateServiceCallback");
        this.o0000OO0 = oooO0o0;
        this.o0000OO = taskCompletionSource;
    }

    public void R7N8DF4OVS(Bundle bundle) {
        this.o0000OOO.HISPj7KHQ7.OooOO0(this.o0000OO);
        this.o0000OO0.DxDJysLV5r("onRequestInfo", new Object[0]);
    }

    public void zzb(Bundle bundle) {
        this.o0000OOO.HISPj7KHQ7.OooOO0(this.o0000OO);
        this.o0000OO0.DxDJysLV5r("onCompleteUpdate", new Object[0]);
    }
}
