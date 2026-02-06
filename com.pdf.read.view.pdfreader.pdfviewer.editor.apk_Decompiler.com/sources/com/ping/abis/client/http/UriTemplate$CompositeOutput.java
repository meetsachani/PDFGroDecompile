package com.ping.abis.client.http;

import com.google.firebase.sessions.settings.RemoteSettings;
import com.ironsource.d9;
import oOOO0O0O.ooOOoOoO.C9993HISPj7KHQ7;

enum UriTemplate$CompositeOutput {
    PLUS('+', "", ",", false, true),
    HASH('#', "#", ",", false, true),
    DOT('.', ".", ".", false, false),
    FORWARD_SLASH('/', RemoteSettings.FORWARD_SLASH_STRING, RemoteSettings.FORWARD_SLASH_STRING, false, false),
    SEMI_COLON(';', ";", ";", true, false),
    QUERY('?', "?", d9.i.c, true, false),
    AMP('&', d9.i.c, d9.i.c, true, false),
    SIMPLE((String) null, "", ",", false, false);
    
    private final String explodeJoiner;
    private final String outputPrefix;
    private final Character propertyPrefix;
    private final boolean requiresVarAssignment;
    private final boolean reservedExpansion;

    private UriTemplate$CompositeOutput(Character ch, String str, String str2, boolean z, boolean z2) {
        this.propertyPrefix = ch;
        str.getClass();
        this.outputPrefix = str;
        str2.getClass();
        this.explodeJoiner = str2;
        this.requiresVarAssignment = z;
        this.reservedExpansion = z2;
        if (ch != null) {
            HISPj7KHQ7.HISPj7KHQ7.put(ch, this);
        }
    }

    public String getEncodedValue(String str) {
        return this.reservedExpansion ? C9993HISPj7KHQ7.Wja3o2vx62(str) : C9993HISPj7KHQ7.HISPj7KHQ7(str);
    }

    public String getExplodeJoiner() {
        return this.explodeJoiner;
    }

    public String getOutputPrefix() {
        return this.outputPrefix;
    }

    public boolean getReservedExpansion() {
        return this.reservedExpansion;
    }

    public int getVarNameStartIndex() {
        return this.propertyPrefix == null ? 0 : 1;
    }

    public boolean requiresVarAssignment() {
        return this.requiresVarAssignment;
    }
}
