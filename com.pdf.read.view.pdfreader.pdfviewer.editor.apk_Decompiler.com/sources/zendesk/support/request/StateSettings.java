package zendesk.support.request;

import java.io.Serializable;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oOOOOooO.C9521cWbN6pumKk;
import oOOO0O0O.oOOOOooO.C9538o0ooOO0;

class StateSettings implements Serializable {
    private final boolean attachmentsEnabled;
    private final boolean conversationsEnabled;
    private final boolean hasIdentityEmailAddress;
    private final boolean hasIdentityName;
    private final long maxAttachmentSize;
    private final boolean neverRequestEmail;
    private final String referrerUrl;
    private final boolean settingsLoaded;
    private final boolean showZendeskLogo;
    private final String systemMessage;

    public StateSettings() {
        this.settingsLoaded = false;
        this.conversationsEnabled = false;
        this.attachmentsEnabled = false;
        this.maxAttachmentSize = -1;
        this.neverRequestEmail = true;
        this.hasIdentityEmailAddress = false;
        this.hasIdentityName = false;
        this.showZendeskLogo = true;
        this.referrerUrl = "";
        this.systemMessage = "";
    }

    public static StateSettings fromSupportSettings(C9538o0ooOO0 o0oooo0, boolean z, boolean z2) {
        boolean cWbN6pumKk = o0oooo0.cWbN6pumKk();
        C9521cWbN6pumKk HISPj7KHQ7 = o0oooo0.HISPj7KHQ7();
        boolean z3 = HISPj7KHQ7 != null && HISPj7KHQ7.eyd3OXAZgV();
        C9521cWbN6pumKk HISPj7KHQ72 = o0oooo0.HISPj7KHQ7();
        return new StateSettings(cWbN6pumKk, z3, HISPj7KHQ72 != null ? HISPj7KHQ72.Wja3o2vx62() : 0, o0oooo0.OooO00o(), z, z2, o0oooo0.OooO0OO(), o0oooo0.DxDJysLV5r(), o0oooo0.BsUTWEAMAI());
    }

    public long getMaxAttachmentSize() {
        return this.maxAttachmentSize;
    }

    public String getReferrerUrl() {
        return this.referrerUrl;
    }

    public String getSystemMessage() {
        return this.systemMessage;
    }

    public boolean hasIdentityEmailAddress() {
        return this.hasIdentityEmailAddress;
    }

    public boolean hasIdentityName() {
        return this.hasIdentityName;
    }

    public boolean hasSettings() {
        return this.settingsLoaded;
    }

    public boolean isAttachmentsEnabled() {
        return this.attachmentsEnabled;
    }

    public boolean isConversationsEnabled() {
        return this.conversationsEnabled;
    }

    public boolean isNeverRequestEmailOn() {
        return this.neverRequestEmail;
    }

    public boolean isShowZendeskLogo() {
        return this.showZendeskLogo;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Settings{settingsLoaded=");
        sb.append(this.settingsLoaded);
        sb.append(", conversationsEnabled=");
        sb.append(this.conversationsEnabled);
        sb.append(", attachmentsEnabled=");
        sb.append(this.attachmentsEnabled);
        sb.append(", maxAttachmentSize=");
        sb.append(this.maxAttachmentSize);
        sb.append(", neverRequestEmail=");
        sb.append(this.neverRequestEmail);
        sb.append(", hasIdentityEmailAddress=");
        sb.append(this.hasIdentityEmailAddress);
        sb.append(", hasIdentityName=");
        sb.append(this.hasIdentityName);
        sb.append(", referrerUrl=");
        sb.append(this.referrerUrl);
        sb.append(", systemMessage=");
        return OooOOO0.OooO0OO(sb, this.systemMessage, '}');
    }

    public StateSettings(boolean z, boolean z2, long j, boolean z3, boolean z4, boolean z5, boolean z6, String str, String str2) {
        this.settingsLoaded = true;
        this.conversationsEnabled = z;
        this.attachmentsEnabled = z2;
        this.maxAttachmentSize = j;
        this.neverRequestEmail = z3;
        this.hasIdentityEmailAddress = z4;
        this.hasIdentityName = z5;
        this.showZendeskLogo = z6;
        this.referrerUrl = str;
        this.systemMessage = str2;
    }
}
