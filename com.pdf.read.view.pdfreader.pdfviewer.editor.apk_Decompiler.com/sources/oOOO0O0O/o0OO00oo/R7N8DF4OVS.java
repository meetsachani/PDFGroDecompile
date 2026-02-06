package oOOO0O0O.o0OO00Oo;

import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.FacebookGraphResponseException;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.HttpMethod;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.share.internal.VideoUploader;
import java.util.Locale;
import java.util.Set;
import oOOO0O0O.OooOO0.C0404OooO0Oo;
import oOOO0O0O.OooOOoo.OooO00o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class R7N8DF4OVS implements Runnable {
    public final int o0000OO;
    public final BsUTWEAMAI o0000OO0;
    public GraphResponse o0000OOO;

    public R7N8DF4OVS(BsUTWEAMAI bsUTWEAMAI, int i) {
        this.o0000OO0 = bsUTWEAMAI;
        this.o0000OO = i;
    }

    public abstract void BsUTWEAMAI(FacebookException facebookException);

    public abstract Set DxDJysLV5r();

    public abstract void HISPj7KHQ7(int i);

    public abstract void R7N8DF4OVS(JSONObject jSONObject);

    public final void Wja3o2vx62(Bundle bundle) {
        BsUTWEAMAI bsUTWEAMAI = this.o0000OO0;
        AccessToken accessToken = bsUTWEAMAI.R7N8DF4OVS;
        Locale locale = Locale.ROOT;
        GraphResponse executeAndWait = new GraphRequest(accessToken, C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), bsUTWEAMAI.BsUTWEAMAI, "/videos"), bundle, HttpMethod.POST, (GraphRequest.Callback) null).executeAndWait();
        this.o0000OOO = executeAndWait;
        if (executeAndWait != null) {
            FacebookRequestError error = executeAndWait.getError();
            JSONObject jSONObject = this.o0000OOO.getJSONObject();
            if (error != null) {
                int subErrorCode = error.getSubErrorCode();
                int i = this.o0000OO;
                if (i >= 2 || !DxDJysLV5r().contains(Integer.valueOf(subErrorCode))) {
                    BsUTWEAMAI(new FacebookGraphResponseException(this.o0000OOO, "Video upload failed"));
                } else {
                    VideoUploader.Wja3o2vx62().postDelayed(new C0404OooO0Oo((Object) this, 28), (long) (((int) Math.pow(3.0d, (double) i)) * 5000));
                }
            } else if (jSONObject != null) {
                try {
                    R7N8DF4OVS(jSONObject);
                } catch (JSONException e) {
                    cWbN6pumKk(new FacebookException("Unexpected error in server response", (Throwable) e), (String) null);
                }
            } else {
                BsUTWEAMAI(new FacebookException("Unexpected error in server response"));
            }
        } else {
            BsUTWEAMAI(new FacebookException("Unexpected error in server response"));
        }
    }

    public final void cWbN6pumKk(FacebookException facebookException, String str) {
        VideoUploader.Wja3o2vx62().post(new OooO00o(this, facebookException, str, false, 3));
    }

    public abstract Bundle eyd3OXAZgV();

    public final void run() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                if (!this.o0000OO0.OooO0o0) {
                    Wja3o2vx62(eyd3OXAZgV());
                } else {
                    cWbN6pumKk((FacebookException) null, (String) null);
                }
            } catch (FacebookException e) {
                cWbN6pumKk(e, (String) null);
            } catch (Exception e2) {
                cWbN6pumKk(new FacebookException("Video upload failed", (Throwable) e2), (String) null);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }
}
