package com.facebook.share.internal;

import android.os.Bundle;
import com.facebook.FacebookException;
import com.facebook.GraphRequest;
import java.util.Set;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0OO00Oo.R7N8DF4OVS;
import org.json.JSONObject;

public final class BsUTWEAMAI extends R7N8DF4OVS {
    public static final Set o0000OOo = new VideoUploader$StartUploadWorkItem$1();

    public final void BsUTWEAMAI(FacebookException facebookException) {
        VideoUploader.BsUTWEAMAI(facebookException, "Error starting video upload", new Object[0]);
        cWbN6pumKk(facebookException, (String) null);
    }

    public final Set DxDJysLV5r() {
        return o0000OOo;
    }

    public final void HISPj7KHQ7(int i) {
        oOOO0O0O.o0OO00Oo.BsUTWEAMAI bsUTWEAMAI = this.o0000OO0;
        VideoUploader.DxDJysLV5r(bsUTWEAMAI, new R7N8DF4OVS(bsUTWEAMAI, i));
    }

    public final void R7N8DF4OVS(JSONObject jSONObject) {
        String string = jSONObject.getString("upload_session_id");
        oOOO0O0O.o0OO00Oo.BsUTWEAMAI bsUTWEAMAI = this.o0000OO0;
        bsUTWEAMAI.OyIbF7L6XB = string;
        bsUTWEAMAI.OooO00o = jSONObject.getString("video_id");
        String string2 = jSONObject.getString("start_offset");
        String string3 = jSONObject.getString("end_offset");
        GraphRequest.OnProgressCallback onProgressCallback = bsUTWEAMAI.SJowARcXwM;
        if (onProgressCallback != null) {
            onProgressCallback.onProgress(Long.parseLong(string2), bsUTWEAMAI.OooO0OO);
        }
        int i = VideoUploader.HISPj7KHQ7;
        VideoUploader.DxDJysLV5r(bsUTWEAMAI, new R7N8DF4OVS(bsUTWEAMAI, string2, string3, 0));
    }

    public final Bundle eyd3OXAZgV() {
        Bundle DxDJysLV5r = C3038OoooO.DxDJysLV5r("upload_phase", "start");
        DxDJysLV5r.putLong("file_size", this.o0000OO0.OooO0OO);
        return DxDJysLV5r;
    }
}
