package com.bumptech.glide;

import androidx.annotation.NonNull;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class Registry$NoResultEncoderAvailableException extends Registry$MissingComponentException {
    public Registry$NoResultEncoderAvailableException(@NonNull Class<?> cls) {
        super(C0810OooO0o.OooO00o(cls, "Failed to find result encoder for resource class: ", ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary."));
    }
}
