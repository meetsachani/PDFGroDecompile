package com.iab.omid.library.mmadbridge.adsession.media;

import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;

public enum PlayerState {
    MINIMIZED("minimized"),
    COLLAPSED("collapsed"),
    NORMAL("normal"),
    EXPANDED("expanded"),
    FULLSCREEN(C7804OooO0Oo.TEMPLATE_TYPE_FULLSCREEN);
    
    private final String playerState;

    private PlayerState(String str) {
        this.playerState = str;
    }

    public String toString() {
        return this.playerState;
    }
}
