package com.mbridge.msdk.foundation.download.utils;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.thrid.okhttp.y;
import com.mbridge.msdk.thrid.okhttp.z;
import java.io.File;
import java.io.FileFilter;
import java.io.InputStream;
import java.util.Arrays;

public class Objects {
    public static void closeInputStream(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception e) {
                o0.a("closeStream", e.getLocalizedMessage());
            }
        }
    }

    public static void closeOutputStream(DownloadFileOutputStream downloadFileOutputStream) {
        if (downloadFileOutputStream != null) {
            try {
                downloadFileOutputStream.close();
            } catch (Exception e) {
                o0.a("closeStream", e.getLocalizedMessage());
            }
        }
    }

    public static void closeResponse(y yVar) {
        if (yVar != null) {
            try {
                if (yVar.d() != null) {
                    yVar.d().close();
                }
                yVar.close();
            } catch (Exception e) {
                o0.a("closeStream", e.getLocalizedMessage());
            }
        }
    }

    public static void closeResponseBody(z zVar) {
        if (zVar != null) {
            try {
                zVar.close();
            } catch (Exception e) {
                o0.a("closeStream", e.getLocalizedMessage());
            }
        }
    }

    private static boolean doubleCheckExists(File file, final String str, final String str2) {
        File[] fileArr;
        try {
            fileArr = file.getParentFile().listFiles(new FileFilter() {
                public boolean accept(File file) {
                    String absolutePath = file.getAbsolutePath();
                    return TextUtils.equals(absolutePath, str + str2);
                }
            });
        } catch (Exception e) {
            o0.a("doubleCheckExists", e.getLocalizedMessage());
            fileArr = null;
        }
        return fileArr != null && file.length() > 0;
    }

    public static boolean exists(File file, String str, String str2) {
        if (file == null || TextUtils.isEmpty(str)) {
            return false;
        }
        boolean exists = file.exists();
        return !exists ? doubleCheckExists(file, str, str2) : exists;
    }

    public static int hash(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static boolean isNotNull(Object obj) {
        return !isNull(obj);
    }

    public static boolean isNull(Object obj) {
        return obj == null;
    }
}
