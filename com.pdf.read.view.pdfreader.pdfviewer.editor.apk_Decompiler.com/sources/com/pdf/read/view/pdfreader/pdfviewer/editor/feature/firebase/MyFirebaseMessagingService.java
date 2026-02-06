package com.pdf.read.view.pdfreader.pdfviewer.editor.feature.firebase;

import android.util.Log;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class MyFirebaseMessagingService extends FirebaseMessagingService {
    public final void onMessageReceived(RemoteMessage remoteMessage) {
        C8255OooO0o0.OooOOO0(remoteMessage, "remoteMessage");
        super.onMessageReceived(remoteMessage);
        try {
            if (Wja3o2vx62.checkSelfPermission(this, "android.permission.POST_NOTIFICATIONS") == 0) {
                HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new GeneratePictureStyleNotification$generateNotification$1(new HISPj7KHQ7(this, remoteMessage), (C9872eyd3OXAZgV<? super GeneratePictureStyleNotification$generateNotification$1>) null), 3);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void onNewToken(String str) {
        C8255OooO0o0.OooOOO0(str, "token");
        super.onNewToken(str);
        Log.d("FCM Token", "from Service => ".concat(str));
        PreferenceHolder.INSTANCE.setPreferenceFcmToken(this, str);
    }
}
