package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.google.logging.type.LogSeverity;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public enum x {
    XmlParsing(100),
    Wrapper(LogSeverity.NOTICE_VALUE),
    WrapperTimeout(Sdk$SDKError.Reason.MRAID_ERROR_VALUE),
    WrapperLimit(Sdk$SDKError.Reason.INVALID_IFA_STATUS_VALUE),
    WrapperNoAds(303),
    Linear(400),
    LinearFileNotFound(401),
    LinearNotSupportedMedia(403),
    Companion(600),
    Undefined(DescriptorProtos$Edition.EDITION_LEGACY_VALUE);
    
    public final int a;

    /* access modifiers changed from: public */
    x(int i) {
        this.a = i;
    }

    public final int b() {
        return this.a;
    }
}
