package oOOO0O0O.OooOO0O;

import android.content.ContentProvider;
import android.content.Context;
import android.content.res.XmlResourceParser;
import android.net.Uri;
import android.os.Environment;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

public abstract class eyd3OXAZgV extends ContentProvider {
    private static final String ATTR_NAME = "name";
    private static final String ATTR_PATH = "path";
    private static final String[] COLUMNS = {"_display_name", "_size"};
    private static final File DEVICE_ROOT = new File(RemoteSettings.FORWARD_SLASH_STRING);
    private static final String META_DATA_FILE_PROVIDER_PATHS = "android.supportv1.FILE_PROVIDER_PATHS";
    private static final String TAG_CACHE_PATH = "cache-path";
    private static final String TAG_EXTERNAL = "external-path";
    private static final String TAG_EXTERNAL_CACHE = "external-cache-path";
    private static final String TAG_EXTERNAL_FILES = "external-files-path";
    private static final String TAG_EXTERNAL_MEDIA = "external-media-path";
    private static final String TAG_FILES_PATH = "files-path";
    private static final String TAG_ROOT_PATH = "root-path";
    private static HashMap<String, Wja3o2vx62> sCache = new HashMap<>();

    public static Uri HISPj7KHQ7(Context context, String str, File file) {
        Wja3o2vx62 wja3o2vx62;
        synchronized (sCache) {
            try {
                wja3o2vx62 = sCache.get(str);
                if (wja3o2vx62 == null) {
                    wja3o2vx62 = Wja3o2vx62(context, str);
                    sCache.put(str, wja3o2vx62);
                }
            } catch (IOException e) {
                throw new IllegalArgumentException("Failed to parse android.supportv1.FILE_PROVIDER_PATHS meta-data", e);
            } catch (XmlPullParserException e2) {
                throw new IllegalArgumentException("Failed to parse android.supportv1.FILE_PROVIDER_PATHS meta-data", e2);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return wja3o2vx62.Wja3o2vx62(file);
    }

    public static Wja3o2vx62 Wja3o2vx62(Context context, String str) {
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(str);
        XmlResourceParser loadXmlMetaData = context.getPackageManager().resolveContentProvider(str, 128).loadXmlMetaData(context.getPackageManager(), META_DATA_FILE_PROVIDER_PATHS);
        if (loadXmlMetaData != null) {
            while (true) {
                int next = loadXmlMetaData.next();
                if (next == 1) {
                    return wja3o2vx62;
                }
                if (next == 2) {
                    String name = loadXmlMetaData.getName();
                    File file = null;
                    String attributeValue = loadXmlMetaData.getAttributeValue((String) null, "name");
                    String attributeValue2 = loadXmlMetaData.getAttributeValue((String) null, "path");
                    if (TAG_ROOT_PATH.equals(name)) {
                        file = DEVICE_ROOT;
                    } else if (TAG_FILES_PATH.equals(name)) {
                        file = context.getFilesDir();
                    } else if (TAG_CACHE_PATH.equals(name)) {
                        file = context.getCacheDir();
                    } else if (TAG_EXTERNAL.equals(name)) {
                        file = Environment.getExternalStorageDirectory();
                    } else if (TAG_EXTERNAL_FILES.equals(name)) {
                        File[] externalFilesDirs = context.getExternalFilesDirs((String) null);
                        if (externalFilesDirs.length > 0) {
                            file = externalFilesDirs[0];
                        }
                    } else if (TAG_EXTERNAL_CACHE.equals(name)) {
                        File[] externalCacheDirs = context.getExternalCacheDirs();
                        if (externalCacheDirs.length > 0) {
                            file = externalCacheDirs[0];
                        }
                    } else if (TAG_EXTERNAL_MEDIA.equals(name)) {
                        File[] externalMediaDirs = context.getExternalMediaDirs();
                        if (externalMediaDirs.length > 0) {
                            file = externalMediaDirs[0];
                        }
                    }
                    if (file != null) {
                        String[] strArr = {attributeValue2};
                        for (int i = 0; i < 1; i++) {
                            String str2 = strArr[i];
                            if (str2 != null) {
                                file = new File(file, str2);
                            }
                        }
                        wja3o2vx62.HISPj7KHQ7(file, attributeValue);
                    }
                }
            }
        } else {
            throw new IllegalArgumentException("Missing android.supportv1.FILE_PROVIDER_PATHS meta-data");
        }
    }
}
