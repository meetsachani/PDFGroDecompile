package oOOO0O0O.o0O000O;

import com.box.androidsdk.content.requests.BoxRequestsFolder$GetFolderItems;
import com.google.firebase.sessions.settings.RemoteSettings;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class eyd3OXAZgV extends HISPj7KHQ7 {
    public final BoxRequestsFolder$GetFolderItems eyd3OXAZgV(String str) {
        String OyIbF7L6XB = C2371HISPj7KHQ7.OyIbF7L6XB(HISPj7KHQ7(), "/folders");
        return new BoxRequestsFolder$GetFolderItems(str, (OyIbF7L6XB + RemoteSettings.FORWARD_SLASH_STRING + str).concat("/items"), this.HISPj7KHQ7);
    }
}
