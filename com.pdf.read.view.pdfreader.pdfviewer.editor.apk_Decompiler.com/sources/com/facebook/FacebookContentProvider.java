package com.facebook;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.util.Pair;
import com.facebook.internal.NativeAppCallAttachmentStore;
import com.facebook.share.internal.ShareConstants;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.ironsource.d9;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.UUID;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FacebookContentProvider extends ContentProvider {
    @NotNull
    private static final String ATTACHMENT_URL_BASE = "content://com.facebook.app.FacebookContentProvider";
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String INVALID_FILE_NAME = "..";
    private static final String TAG = FacebookContentProvider.class.getName();

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        @NotNull
        public final String getAttachmentUrl(@Nullable String str, @NotNull UUID uuid, @Nullable String str2) {
            C8255OooO0o0.OooOOO0(uuid, "callId");
            return String.format("%s%s/%s/%s", Arrays.copyOf(new Object[]{FacebookContentProvider.ATTACHMENT_URL_BASE, str, uuid.toString(), str2}, 4));
        }
    }

    @NotNull
    public static final String getAttachmentUrl(@Nullable String str, @NotNull UUID uuid, @Nullable String str2) {
        return Companion.getAttachmentUrl(str, uuid, str2);
    }

    public int delete(@NotNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
        return 0;
    }

    @Nullable
    public String getType(@NotNull Uri uri) {
        C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
        return null;
    }

    @Nullable
    public Uri insert(@NotNull Uri uri, @Nullable ContentValues contentValues) {
        C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
        return null;
    }

    public boolean onCreate() {
        return true;
    }

    @Nullable
    public ParcelFileDescriptor openFile(@NotNull Uri uri, @NotNull String str) throws FileNotFoundException {
        Pair pair;
        C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
        C8255OooO0o0.OooOOO0(str, d9.a.t);
        try {
            String path = uri.getPath();
            if (path != null) {
                String substring = path.substring(1);
                C8255OooO0o0.OooOO0o(substring, "this as java.lang.String).substring(startIndex)");
                String[] strArr = (String[]) OooOO0.o0000OO(substring, new String[]{RemoteSettings.FORWARD_SLASH_STRING}, 0, 6).toArray(new String[0]);
                String str2 = strArr[0];
                String str3 = strArr[1];
                if (INVALID_FILE_NAME.contentEquals(str2) || INVALID_FILE_NAME.contentEquals(str3)) {
                    throw new Exception();
                }
                pair = new Pair(UUID.fromString(str2), str3);
                if (pair != null) {
                    try {
                        File openAttachment = NativeAppCallAttachmentStore.openAttachment((UUID) pair.first, (String) pair.second);
                        if (openAttachment != null) {
                            return ParcelFileDescriptor.open(openAttachment, 268435456);
                        }
                        throw new FileNotFoundException();
                    } catch (FileNotFoundException e) {
                        String str4 = TAG;
                        Log.e(str4, "Got unexpected exception:" + e);
                        throw e;
                    }
                } else {
                    throw new FileNotFoundException();
                }
            } else {
                throw new IllegalStateException("Required value was null.".toString());
            }
        } catch (Exception unused) {
            pair = null;
        }
    }

    @Nullable
    public Cursor query(@NotNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
        return null;
    }

    public int update(@NotNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
        return 0;
    }
}
