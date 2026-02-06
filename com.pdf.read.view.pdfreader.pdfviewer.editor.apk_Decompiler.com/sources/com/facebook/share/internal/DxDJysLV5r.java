package com.facebook.share.internal;

import android.os.Bundle;
import com.facebook.FacebookException;
import com.facebook.internal.Utility;
import java.util.Set;
import oOOO0O0O.o0OO00Oo.BsUTWEAMAI;
import oOOO0O0O.o0OO00Oo.R7N8DF4OVS;
import org.json.JSONObject;

public final class DxDJysLV5r extends R7N8DF4OVS {
    public static final Set o0000OOo = new VideoUploader$FinishUploadWorkItem$1();

    public final void BsUTWEAMAI(FacebookException facebookException) {
        VideoUploader.BsUTWEAMAI(facebookException, "Video '%s' failed to finish uploading", this.o0000OO0.OooO00o);
        cWbN6pumKk(facebookException, (String) null);
    }

    public final Set DxDJysLV5r() {
        return o0000OOo;
    }

    public final void HISPj7KHQ7(int i) {
        BsUTWEAMAI bsUTWEAMAI = this.o0000OO0;
        VideoUploader.DxDJysLV5r(bsUTWEAMAI, new R7N8DF4OVS(bsUTWEAMAI, i));
    }

    public final void R7N8DF4OVS(JSONObject jSONObject) {
        if (jSONObject.getBoolean("success")) {
            cWbN6pumKk((FacebookException) null, this.o0000OO0.OooO00o);
        } else {
            BsUTWEAMAI(new FacebookException("Unexpected error in server response"));
        }
    }

    public final Bundle eyd3OXAZgV() {
        Bundle bundle = new Bundle();
        BsUTWEAMAI bsUTWEAMAI = this.o0000OO0;
        Bundle bundle2 = bsUTWEAMAI.OooO0oO;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        bundle.putString("upload_phase", "finish");
        bundle.putString("upload_session_id", bsUTWEAMAI.OyIbF7L6XB);
        Utility.putNonEmptyString(bundle, "title", bsUTWEAMAI.Wja3o2vx62);
        Utility.putNonEmptyString(bundle, "description", bsUTWEAMAI.eyd3OXAZgV);
        Utility.putNonEmptyString(bundle, "ref", bsUTWEAMAI.DxDJysLV5r);
        return bundle;
    }
}
