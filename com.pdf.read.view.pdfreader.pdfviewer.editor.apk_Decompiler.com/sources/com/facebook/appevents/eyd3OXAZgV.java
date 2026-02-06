package com.facebook.appevents;

import com.facebook.appevents.AccessTokenAppIdPair;
import com.facebook.appevents.AppEvent;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class eyd3OXAZgV extends ObjectInputStream {
    @NotNull
    private static final String ACCESS_TOKEN_APP_ID_PAIR_SERIALIZATION_PROXY_V1_CLASS_NAME = "com.facebook.appevents.AppEventsLogger$AccessTokenAppIdPair$SerializationProxyV1";
    @NotNull
    private static final String APP_EVENT_SERIALIZATION_PROXY_V1_CLASS_NAME = "com.facebook.appevents.AppEventsLogger$AppEvent$SerializationProxyV2";

    static {
        new AppEventDiskStore$MovedClassObjectInputStream$Companion((C8263OyIbF7L6XB) null);
    }

    public final ObjectStreamClass readClassDescriptor() {
        ObjectStreamClass readClassDescriptor = super.readClassDescriptor();
        if (C8255OooO0o0.OooO0o(readClassDescriptor.getName(), ACCESS_TOKEN_APP_ID_PAIR_SERIALIZATION_PROXY_V1_CLASS_NAME)) {
            readClassDescriptor = ObjectStreamClass.lookup(AccessTokenAppIdPair.SerializationProxyV1.class);
        } else if (C8255OooO0o0.OooO0o(readClassDescriptor.getName(), APP_EVENT_SERIALIZATION_PROXY_V1_CLASS_NAME)) {
            readClassDescriptor = ObjectStreamClass.lookup(AppEvent.SerializationProxyV2.class);
        }
        C8255OooO0o0.OooOO0o(readClassDescriptor, "resultClassDescriptor");
        return readClassDescriptor;
    }
}
