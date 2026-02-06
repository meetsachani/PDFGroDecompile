package com.moloco.sdk.internal.ilrd.provider;

import android.os.Bundle;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.protobuf.C5705OooOooO;
import com.moloco.sdk.C4975OoooO;
import com.moloco.sdk.C4978OoooO0O;
import com.moloco.sdk.internal.ilrd.OyIbF7L6XB;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class HISPj7KHQ7 implements AppLovinCommunicatorSubscriber {
    public final /* synthetic */ Wja3o2vx62 o0000OO0;

    public HISPj7KHQ7(Wja3o2vx62 wja3o2vx62) {
        this.o0000OO0 = wja3o2vx62;
    }

    public final String getCommunicatorId() {
        return "Moloco";
    }

    public final void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        C8255OooO0o0.OooOOO0(appLovinCommunicatorMessage, "message");
        Wja3o2vx62 wja3o2vx62 = this.o0000OO0;
        if (C6887OooO0oo.Oooo0O0(wja3o2vx62.Wja3o2vx62) && "max_revenue_events".equals(appLovinCommunicatorMessage.getTopic())) {
            Bundle messageData = appLovinCommunicatorMessage.getMessageData();
            C8255OooO0o0.OooOO0o(messageData, "message.messageData");
            double d = messageData.getDouble("revenue");
            String string = messageData.getString("country_code");
            String string2 = messageData.getString("network_name");
            String string3 = messageData.getString("max_ad_unit_id");
            String string4 = messageData.getString("third_party_ad_placement_id");
            String string5 = messageData.getString(FirebaseAnalytics.Param.AD_FORMAT);
            String string6 = messageData.getString("user_segment");
            String string7 = messageData.getString("id");
            C4978OoooO0O OooO0O0 = C4975OoooO.OooO0O0();
            OooO0O0.R7N8DF4OVS(d);
            if (string != null) {
                OooO0O0.Wja3o2vx62(string);
            }
            if (string2 != null) {
                OooO0O0.BsUTWEAMAI(string2);
            }
            if (string3 != null) {
                OooO0O0.DxDJysLV5r(string3);
            }
            if (string4 != null) {
                OooO0O0.cWbN6pumKk(string4);
            }
            if (string5 != null) {
                OooO0O0.HISPj7KHQ7(string5);
            }
            if (string6 != null) {
                OooO0O0.SJowARcXwM(string6);
            }
            if (string7 != null) {
                OooO0O0.eyd3OXAZgV(string7);
            }
            C5705OooOooO build = OooO0O0.build();
            C8255OooO0o0.OooOO0o(build, "newBuilder()\n           …   }\n            .build()");
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(wja3o2vx62.Wja3o2vx62, (C9869SJowARcXwM) null, (CoroutineStart) null, new a$b$a(wja3o2vx62, new OyIbF7L6XB((C4975OoooO) build), (C9872eyd3OXAZgV<? super a$b$a>) null), 3);
        }
    }
}
