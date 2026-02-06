package com.facebook.messenger;

import android.net.Uri;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.facebook.share.internal.ShareConstants;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.HashSet;
import java.util.Set;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ShareToMessengerParams {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final Set<String> VALID_EXTERNAL_URI_SCHEMES;
    /* access modifiers changed from: private */
    @NotNull
    public static final Set<String> VALID_MIME_TYPES;
    /* access modifiers changed from: private */
    @NotNull
    public static final Set<String> VALID_URI_SCHEMES;
    @Nullable
    private final Uri externalUri;
    @Nullable
    private final String metaData;
    @NotNull
    private final String mimeType;
    @NotNull
    private final Uri uri;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        @NotNull
        public final Set<String> getVALID_EXTERNAL_URI_SCHEMES() {
            return ShareToMessengerParams.VALID_EXTERNAL_URI_SCHEMES;
        }

        @NotNull
        public final Set<String> getVALID_MIME_TYPES() {
            return ShareToMessengerParams.VALID_MIME_TYPES;
        }

        @NotNull
        public final Set<String> getVALID_URI_SCHEMES() {
            return ShareToMessengerParams.VALID_URI_SCHEMES;
        }

        @NotNull
        public final ShareToMessengerParamsBuilder newBuilder(@NotNull Uri uri, @NotNull String str) {
            C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
            C8255OooO0o0.OooOOO0(str, "mimeType");
            return new ShareToMessengerParamsBuilder(uri, str);
        }
    }

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("image/*");
        hashSet.add("image/jpeg");
        hashSet.add("image/png");
        hashSet.add("image/gif");
        hashSet.add("image/webp");
        hashSet.add("video/*");
        hashSet.add(MimeTypes.VIDEO_MP4);
        hashSet.add("audio/*");
        hashSet.add(MimeTypes.AUDIO_MPEG);
        VALID_MIME_TYPES = OooOO0.o000OoO(hashSet);
        HashSet hashSet2 = new HashSet();
        hashSet2.add("content");
        hashSet2.add("android.resource");
        hashSet2.add("file");
        VALID_URI_SCHEMES = OooOO0.o000OoO(hashSet2);
        HashSet hashSet3 = new HashSet();
        hashSet3.add("http");
        hashSet3.add(TournamentShareDialogURIBuilder.scheme);
        VALID_EXTERNAL_URI_SCHEMES = OooOO0.o000OoO(hashSet3);
    }

    public ShareToMessengerParams(@NotNull ShareToMessengerParamsBuilder shareToMessengerParamsBuilder) {
        C8255OooO0o0.OooOOO0(shareToMessengerParamsBuilder, "builder");
        Uri uri2 = shareToMessengerParamsBuilder.getUri();
        if (uri2 != null) {
            this.uri = uri2;
            String mimeType2 = shareToMessengerParamsBuilder.getMimeType();
            if (mimeType2 != null) {
                this.mimeType = mimeType2;
                this.metaData = shareToMessengerParamsBuilder.getMetaData();
                Uri externalUri2 = shareToMessengerParamsBuilder.getExternalUri();
                this.externalUri = externalUri2;
                if (!OooOO0.o00000(VALID_URI_SCHEMES, uri2.getScheme())) {
                    throw new IllegalArgumentException(("Unsupported URI scheme: " + uri2.getScheme()).toString());
                } else if (!VALID_MIME_TYPES.contains(mimeType2)) {
                    throw new IllegalArgumentException(C0810OooO0o.OooO0o("Unsupported mime-type: ", mimeType2).toString());
                } else if (externalUri2 != null && !OooOO0.o00000(VALID_EXTERNAL_URI_SCHEMES, externalUri2.getScheme())) {
                    throw new IllegalArgumentException(("Unsupported external uri scheme: " + externalUri2.getScheme()).toString());
                }
            } else {
                throw new IllegalStateException("Must provide mimeType".toString());
            }
        } else {
            throw new IllegalStateException("Must provide non-null uri".toString());
        }
    }

    @NotNull
    public static final ShareToMessengerParamsBuilder newBuilder(@NotNull Uri uri2, @NotNull String str) {
        return Companion.newBuilder(uri2, str);
    }

    @Nullable
    public final Uri getExternalUri() {
        return this.externalUri;
    }

    @Nullable
    public final String getMetaData() {
        return this.metaData;
    }

    @NotNull
    public final String getMimeType() {
        return this.mimeType;
    }

    @NotNull
    public final Uri getUri() {
        return this.uri;
    }
}
