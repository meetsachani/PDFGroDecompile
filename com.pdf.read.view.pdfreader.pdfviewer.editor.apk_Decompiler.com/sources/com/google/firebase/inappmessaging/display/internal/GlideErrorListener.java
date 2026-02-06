package com.google.firebase.inappmessaging.display.internal;

import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.google.firebase.inappmessaging.FirebaseInAppMessagingDisplayCallbacks;
import com.google.firebase.inappmessaging.model.InAppMessage;
import oOOO0O0O.o0O0O0oO.C3761BsUTWEAMAI;
import oOOO0O0O.o0O0O0oo.C3777cWbN6pumKk;

public class GlideErrorListener implements C3761BsUTWEAMAI {
    private final FirebaseInAppMessagingDisplayCallbacks displayCallbacks;
    private final InAppMessage inAppMessage;

    public GlideErrorListener(InAppMessage inAppMessage2, FirebaseInAppMessagingDisplayCallbacks firebaseInAppMessagingDisplayCallbacks) {
        this.inAppMessage = inAppMessage2;
        this.displayCallbacks = firebaseInAppMessagingDisplayCallbacks;
    }

    public boolean onLoadFailed(@Nullable GlideException glideException, Object obj, C3777cWbN6pumKk cwbn6pumkk, boolean z) {
        Logging.logd("Image Downloading  Error : " + glideException.getMessage() + ":" + glideException.getCause());
        if (this.inAppMessage == null || this.displayCallbacks == null) {
            return false;
        }
        if (glideException.getLocalizedMessage().contains("Failed to decode")) {
            this.displayCallbacks.displayErrorEncountered(FirebaseInAppMessagingDisplayCallbacks.InAppMessagingErrorReason.IMAGE_UNSUPPORTED_FORMAT);
            return false;
        }
        this.displayCallbacks.displayErrorEncountered(FirebaseInAppMessagingDisplayCallbacks.InAppMessagingErrorReason.UNSPECIFIED_RENDER_ERROR);
        return false;
    }

    public boolean onResourceReady(Drawable drawable, Object obj, C3777cWbN6pumKk cwbn6pumkk, DataSource dataSource, boolean z) {
        Logging.logd("Image Downloading  Success : " + drawable);
        return false;
    }
}
