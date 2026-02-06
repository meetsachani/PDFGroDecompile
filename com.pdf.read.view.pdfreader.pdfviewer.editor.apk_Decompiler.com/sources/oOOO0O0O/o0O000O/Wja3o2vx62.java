package oOOO0O0O.o0O000O;

import com.box.androidsdk.content.requests.BoxRequestsFile$DownloadFile;
import com.box.androidsdk.content.requests.BoxRequestsFile$UploadFile;
import com.box.androidsdk.content.requests.BoxRequestsFile$UploadNewVersion;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Date;
import java.util.Locale;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class Wja3o2vx62 extends HISPj7KHQ7 {
    public final BoxRequestsFile$UploadNewVersion BsUTWEAMAI(File file, String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            Locale locale = Locale.ENGLISH;
            String Wja3o2vx62 = Wja3o2vx62();
            BoxRequestsFile$UploadNewVersion boxRequestsFile$UploadNewVersion = new BoxRequestsFile$UploadNewVersion(fileInputStream, Wja3o2vx62 + "/files/" + str + "/content", this.HISPj7KHQ7);
            boxRequestsFile$UploadNewVersion.a(file.length());
            boxRequestsFile$UploadNewVersion.a(new Date(file.lastModified()));
            return boxRequestsFile$UploadNewVersion;
        } catch (FileNotFoundException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final String DxDJysLV5r(String str) {
        Locale locale = Locale.ENGLISH;
        return C0810OooO0o.OooO0oo(C2371HISPj7KHQ7.OyIbF7L6XB(HISPj7KHQ7(), "/files"), RemoteSettings.FORWARD_SLASH_STRING, str);
    }

    public final BoxRequestsFile$DownloadFile R7N8DF4OVS(File file, String str) {
        if (file.exists()) {
            return new BoxRequestsFile$DownloadFile(file, DxDJysLV5r(str).concat("/content"), this.HISPj7KHQ7);
        }
        throw new FileNotFoundException();
    }

    public final BoxRequestsFile$UploadFile eyd3OXAZgV(File file, String str) {
        Locale locale = Locale.ENGLISH;
        return new BoxRequestsFile$UploadFile(file, str, Wja3o2vx62().concat("/files/content"), this.HISPj7KHQ7);
    }
}
