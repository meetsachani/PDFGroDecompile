package oOOO0O0O.OooOO0;

import java.io.FileDescriptor;
import java.io.PrintWriter;
import oOOO0O0O.OooOo0.C0435BsUTWEAMAI;
import oOOO0O0O.R7N8DF4OVS.OooO00o;
import oOOO0O0O.R7N8DF4OVS.Wja3o2vx62;

/* renamed from: oOOO0O0O.OooOO0.OooOoOO  reason: case insensitive filesystem */
public final class C0418OooOoOO {
    private final Wja3o2vx62 mLifecycleOwner;
    private final C0416OooOoO mLoaderViewModel;

    public C0418OooOoOO(Wja3o2vx62 wja3o2vx62, OooO00o oooO00o) {
        this.mLifecycleOwner = wja3o2vx62;
        this.mLoaderViewModel = C0416OooOoO.Wja3o2vx62(oooO00o);
    }

    public final void HISPj7KHQ7(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.mLoaderViewModel.HISPj7KHQ7(str, printWriter);
    }

    public final void Wja3o2vx62() {
        this.mLoaderViewModel.eyd3OXAZgV();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        C0435BsUTWEAMAI.eyd3OXAZgV(this.mLifecycleOwner, sb);
        sb.append("}}");
        return sb.toString();
    }
}
