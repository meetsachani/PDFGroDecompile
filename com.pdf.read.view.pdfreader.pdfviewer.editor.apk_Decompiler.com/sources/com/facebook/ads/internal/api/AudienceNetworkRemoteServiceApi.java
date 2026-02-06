package com.facebook.ads.internal.api;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Message;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.proguard.annotations.DoNotStripAny;

@DoNotStripAny
@Keep
public interface AudienceNetworkRemoteServiceApi {

    @DoNotStripAny
    @Keep
    public interface MessageHandler {
        boolean handleMessage(Message message);
    }

    @DoNotStripAny
    @Keep
    public interface PackageVerifier {
        @Nullable
        String verifyPackage(Context context, Message message, @Nullable String str);
    }

    @Nullable
    IBinder onBind(Intent intent);

    void onCreate();

    void onDestroy();

    void setMessageHandler(MessageHandler messageHandler);

    void setPackageVerifier(PackageVerifier packageVerifier);
}
