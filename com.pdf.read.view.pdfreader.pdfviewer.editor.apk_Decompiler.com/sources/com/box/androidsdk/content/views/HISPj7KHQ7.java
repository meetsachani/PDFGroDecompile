package com.box.androidsdk.content.views;

import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.requests.BoxResponse;
import java.io.File;
import java.lang.ref.WeakReference;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000O.SJowARcXwM;

public final class HISPj7KHQ7 implements SJowARcXwM {
    public final /* synthetic */ DefaultAvatarController DxDJysLV5r;
    public final /* synthetic */ WeakReference HISPj7KHQ7;
    public final /* synthetic */ String Wja3o2vx62;
    public final /* synthetic */ File eyd3OXAZgV;

    public HISPj7KHQ7(DefaultAvatarController defaultAvatarController, WeakReference weakReference, String str, File file) {
        this.DxDJysLV5r = defaultAvatarController;
        this.HISPj7KHQ7 = weakReference;
        this.Wja3o2vx62 = str;
        this.eyd3OXAZgV = file;
    }

    public final void HISPj7KHQ7(BoxResponse boxResponse) {
        if (boxResponse.c()) {
            C2371HISPj7KHQ7.OooOo00(this.HISPj7KHQ7.get());
            return;
        }
        if ((boxResponse.b() instanceof BoxException) && ((BoxException) boxResponse.b()).a() == 404) {
            DefaultAvatarController defaultAvatarController = this.DxDJysLV5r;
            defaultAvatarController.mUnavailableAvatars.add(defaultAvatarController.a(this.Wja3o2vx62).getAbsolutePath());
        }
        File file = this.eyd3OXAZgV;
        if (file != null) {
            file.delete();
        }
    }
}
