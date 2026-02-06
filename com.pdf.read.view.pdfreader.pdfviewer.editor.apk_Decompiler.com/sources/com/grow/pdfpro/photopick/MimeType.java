package com.grow.pdfpro.photopick;

import android.content.ContentResolver;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Locale;
import java.util.Set;
import kotlin.enums.HISPj7KHQ7;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0oOooO.C6426Wja3o2vx62;
import oOOO0O0O.o0oo00O.C6451eyd3OXAZgV;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0o0.C8242HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public enum MimeType {
    JPEG("image/jpeg", C8179OooO0oO.o00000O0(new String[]{"jpg", "jpeg"})),
    PNG("image/png", Wja3o2vx62.OoooO0O("png")),
    GIF("image/gif", Wja3o2vx62.OoooO0O("gif")),
    BMP("image/x-ms-bmp", Wja3o2vx62.OoooO0O("bmp")),
    WEBP("image/webp", Wja3o2vx62.OoooO0O("webp")),
    MPEG(MimeTypes.VIDEO_MPEG, C8179OooO0oO.o00000O0(new String[]{"mpeg", "mpg"})),
    MP4(MimeTypes.VIDEO_MP4, C8179OooO0oO.o00000O0(new String[]{"mp4", "m4v"})),
    QUICKTIME("video/quicktime", Wja3o2vx62.OoooO0O("mov")),
    THREEGPP(MimeTypes.VIDEO_H263, C8179OooO0oO.o00000O0(new String[]{"3gp", "3gpp"})),
    THREEGPP2("video/3gpp2", C8179OooO0oO.o00000O0(new String[]{"3g2", "3gpp2"})),
    MKV("video/x-matroska", Wja3o2vx62.OoooO0O("mkv")),
    WEBM(MimeTypes.VIDEO_WEBM, Wja3o2vx62.OoooO0O("webm")),
    TS("video/mp2ts", Wja3o2vx62.OoooO0O("ts")),
    AVI("video/avi", Wja3o2vx62.OoooO0O("avi"));
    
    @NotNull
    public static final C6426Wja3o2vx62 Companion = null;
    @NotNull
    private final Set<String> extensions;
    @NotNull
    private final String mimeTypeName;

    /* JADX WARNING: type inference failed for: r0v16, types: [java.lang.Object, oOOO0O0O.o0oOooO.Wja3o2vx62] */
    static {
        MimeType[] $values;
        $ENTRIES = HISPj7KHQ7.HISPj7KHQ7($values);
        Companion = new Object();
    }

    private MimeType(String str, Set<String> set) {
        this.mimeTypeName = str;
        this.extensions = set;
    }

    @NotNull
    public static C8242HISPj7KHQ7 getEntries() {
        return $ENTRIES;
    }

    public final boolean checkType(@NotNull ContentResolver contentResolver, @Nullable Uri uri) {
        C8255OooO0o0.OooOOO0(contentResolver, "resolver");
        if (uri == null) {
            return false;
        }
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(contentResolver.getType(uri));
        boolean z = false;
        String str = null;
        for (String next : this.extensions) {
            if (C8337OooOOo0.o00Oo0(next, extensionFromMimeType, true)) {
                return true;
            }
            if (!z) {
                String Wja3o2vx62 = C6451eyd3OXAZgV.Wja3o2vx62(contentResolver, uri);
                if (Wja3o2vx62 != null) {
                    Locale locale = Locale.US;
                    str = OooOOO0.OooO0o(locale, "US", Wja3o2vx62, locale, "toLowerCase(...)");
                } else {
                    str = null;
                }
                z = true;
            }
            if (str != null && str.length() != 0 && C8337OooOOo0.o00O0O(str, next, false)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public String toString() {
        return this.mimeTypeName;
    }
}
