package oOOO0O0O.o000OOo0;

import android.net.Uri;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public final class DxDJysLV5r implements eyd3OXAZgV {
    private final String mAuthority;
    private final HashMap<String, File> mRoots = new HashMap<>();

    public DxDJysLV5r(String str) {
        this.mAuthority = str;
    }

    public static boolean Wja3o2vx62(String str, String str2) {
        String access$000 = FileProvider.removeTrailingSlash(str);
        String access$0002 = FileProvider.removeTrailingSlash(str2);
        if (!access$000.equals(access$0002)) {
            StringBuilder sb = new StringBuilder();
            sb.append(access$0002);
            sb.append('/');
            return access$000.startsWith(sb.toString());
        }
    }

    public final Uri DxDJysLV5r(File file) {
        try {
            String canonicalPath = file.getCanonicalPath();
            Map.Entry entry = null;
            for (Map.Entry next : this.mRoots.entrySet()) {
                String path = ((File) next.getValue()).getPath();
                if (Wja3o2vx62(canonicalPath, path) && (entry == null || path.length() > ((File) entry.getValue()).getPath().length())) {
                    entry = next;
                }
            }
            if (entry != null) {
                String path2 = ((File) entry.getValue()).getPath();
                String substring = path2.endsWith(RemoteSettings.FORWARD_SLASH_STRING) ? canonicalPath.substring(path2.length()) : canonicalPath.substring(path2.length() + 1);
                return new Uri.Builder().scheme("content").authority(this.mAuthority).encodedPath(Uri.encode((String) entry.getKey()) + '/' + Uri.encode(substring, RemoteSettings.FORWARD_SLASH_STRING)).build();
            }
            throw new IllegalArgumentException(C0810OooO0o.OooO0o("Failed to find configured root that contains ", canonicalPath));
        } catch (IOException unused) {
            throw new IllegalArgumentException("Failed to resolve canonical path for " + file);
        }
    }

    public final void HISPj7KHQ7(File file, String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                this.mRoots.put(str, file.getCanonicalFile());
            } catch (IOException e) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file, e);
            }
        } else {
            throw new IllegalArgumentException("Name must not be empty");
        }
    }

    public final File eyd3OXAZgV(Uri uri) {
        String encodedPath = uri.getEncodedPath();
        int indexOf = encodedPath.indexOf(47, 1);
        String decode = Uri.decode(encodedPath.substring(1, indexOf));
        String decode2 = Uri.decode(encodedPath.substring(indexOf + 1));
        File file = this.mRoots.get(decode);
        if (file != null) {
            File file2 = new File(file, decode2);
            try {
                File canonicalFile = file2.getCanonicalFile();
                if (Wja3o2vx62(canonicalFile.getPath(), file.getPath())) {
                    return canonicalFile;
                }
                throw new SecurityException("Resolved path jumped beyond configured root");
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file2);
            }
        } else {
            throw new IllegalArgumentException("Unable to find configured root for " + uri);
        }
    }
}
