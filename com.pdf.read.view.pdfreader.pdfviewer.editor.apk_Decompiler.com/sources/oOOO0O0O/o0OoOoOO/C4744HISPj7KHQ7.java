package oOOO0O0O.o0OoOoOO;

import com.box.androidsdk.content.models.BoxBookmark;
import com.box.androidsdk.content.models.BoxCollaboration;
import com.box.androidsdk.content.models.BoxCollection;
import com.box.androidsdk.content.models.BoxComment;
import com.box.androidsdk.content.models.BoxEnterprise;
import com.box.androidsdk.content.models.BoxEntity;
import com.box.androidsdk.content.models.BoxEvent;
import com.box.androidsdk.content.models.BoxFile;
import com.box.androidsdk.content.models.BoxFileVersion;
import com.box.androidsdk.content.models.BoxFolder;
import com.box.androidsdk.content.models.BoxGroup;
import com.box.androidsdk.content.models.BoxRealTimeServer;
import com.box.androidsdk.content.models.BoxUser;

/* renamed from: oOOO0O0O.o0OoOoOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4744HISPj7KHQ7 implements C4746Wja3o2vx62 {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C4744HISPj7KHQ7(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final BoxEntity a() {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new BoxEvent();
            case 1:
                return new BoxFile();
            case 2:
                return new BoxFolder();
            case 3:
                return new BoxBookmark();
            case 4:
                return new BoxCollection();
            case 5:
                return new BoxUser();
            case 6:
                return new BoxGroup();
            case 7:
                return new BoxRealTimeServer();
            case 8:
                return new BoxComment();
            case 9:
                return new BoxCollaboration();
            case 10:
                return new BoxEnterprise();
            default:
                return new BoxFileVersion();
        }
    }
}
