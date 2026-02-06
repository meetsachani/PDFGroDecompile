package com.facebook.share;

import com.facebook.share.ShareBuilder;

public interface ShareBuilder<M, B extends ShareBuilder<M, B>> {
    M build();
}
