package com.box.androidsdk.content.views;

import android.content.Context;
import com.box.androidsdk.content.models.BoxSession;
import java.io.File;
import oOOO0O0O.o0O000O.OyIbF7L6XB;
import oOOO0O0O.o0ooOoOO.C4873HISPj7KHQ7;

public class OfflineAvatarController extends DefaultAvatarController {
    final Context mContext;

    public OfflineAvatarController(Context context) {
        super((BoxSession) null);
        this.mContext = context.getApplicationContext();
    }

    public OyIbF7L6XB a(String str, C4873HISPj7KHQ7 hISPj7KHQ7) {
        return null;
    }

    public File b(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.mContext.getFilesDir().getAbsolutePath());
        String str2 = File.separator;
        sb.append(str2);
        sb.append(str);
        sb.append(str2);
        sb.append("avatar");
        File file = new File(sb.toString());
        a(file, 30);
        return file;
    }
}
