package oOOO0O0O.o0O000Oo;

import android.content.Context;
import com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo;
import com.box.androidsdk.content.models.BoxUser;
import com.box.androidsdk.content.requests.BoxResponse;
import oOOO0O0O.o0O000O.SJowARcXwM;

public final class DxDJysLV5r implements SJowARcXwM {
    public final /* synthetic */ BoxAuthentication$BoxAuthenticationInfo HISPj7KHQ7;
    public final /* synthetic */ Context Wja3o2vx62;

    public DxDJysLV5r(BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo, Context context) {
        this.HISPj7KHQ7 = boxAuthentication$BoxAuthenticationInfo;
        this.Wja3o2vx62 = context;
    }

    public final void HISPj7KHQ7(BoxResponse boxResponse) {
        boolean c = boxResponse.c();
        BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo = this.HISPj7KHQ7;
        if (c) {
            boxAuthentication$BoxAuthenticationInfo.a((BoxUser) boxResponse.a());
            SJowARcXwM.DxDJysLV5r().BsUTWEAMAI(boxAuthentication$BoxAuthenticationInfo, this.Wja3o2vx62);
            return;
        }
        SJowARcXwM.DxDJysLV5r().R7N8DF4OVS(boxAuthentication$BoxAuthenticationInfo, boxResponse.b());
    }
}
