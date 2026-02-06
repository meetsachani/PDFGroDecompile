package com.facebook.internal;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.facebook.FacebookSdk;
import java.util.Arrays;
import java.util.Locale;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ImageRequest {
    @NotNull
    private static final String ACCESS_TOKEN_PARAM = "access_token";
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String HEIGHT_PARAM = "height";
    @NotNull
    private static final String MIGRATION_PARAM = "migration_overrides";
    @NotNull
    private static final String MIGRATION_VALUE = "{october_2012:true}";
    @NotNull
    private static final String PATH = "%s/%s/picture";
    public static final int UNSPECIFIED_DIMENSION = 0;
    @NotNull
    private static final String WIDTH_PARAM = "width";
    private final boolean allowCachedRedirects;
    @Nullable
    private final Callback callback;
    @NotNull
    private final Object callerTag;
    @NotNull
    private final Context context;
    @NotNull
    private final Uri imageUri;

    public static final class Builder {
        private boolean allowCachedRedirects;
        @Nullable
        private Callback callback;
        @Nullable
        private Object callerTag;
        @NotNull
        private final Context context;
        @NotNull
        private final Uri imageUri;

        public Builder(@NotNull Context context2, @NotNull Uri uri) {
            C8255OooO0o0.OooOOO0(context2, "context");
            C8255OooO0o0.OooOOO0(uri, "imageUri");
            this.context = context2;
            this.imageUri = uri;
        }

        public static /* synthetic */ Builder copy$default(Builder builder, Context context2, Uri uri, int i, Object obj) {
            if ((i & 1) != 0) {
                context2 = builder.context;
            }
            if ((i & 2) != 0) {
                uri = builder.imageUri;
            }
            return builder.copy(context2, uri);
        }

        @NotNull
        public final ImageRequest build() {
            Context context2 = this.context;
            Uri uri = this.imageUri;
            Callback callback2 = this.callback;
            boolean z = this.allowCachedRedirects;
            Object obj = this.callerTag;
            if (obj == null) {
                obj = new Object();
            } else if (obj == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            return new ImageRequest(context2, uri, callback2, z, obj, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public final Builder copy(@NotNull Context context2, @NotNull Uri uri) {
            C8255OooO0o0.OooOOO0(context2, "context");
            C8255OooO0o0.OooOOO0(uri, "imageUri");
            return new Builder(context2, uri);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Builder)) {
                return false;
            }
            Builder builder = (Builder) obj;
            return C8255OooO0o0.OooO0o(this.context, builder.context) && C8255OooO0o0.OooO0o(this.imageUri, builder.imageUri);
        }

        public int hashCode() {
            return this.imageUri.hashCode() + (this.context.hashCode() * 31);
        }

        @NotNull
        public final Builder setAllowCachedRedirects(boolean z) {
            this.allowCachedRedirects = z;
            return this;
        }

        @NotNull
        public final Builder setCallback(@Nullable Callback callback2) {
            this.callback = callback2;
            return this;
        }

        @NotNull
        public final Builder setCallerTag(@Nullable Object obj) {
            this.callerTag = obj;
            return this;
        }

        @NotNull
        public String toString() {
            return "Builder(context=" + this.context + ", imageUri=" + this.imageUri + ')';
        }
    }

    public interface Callback {
        void onCompleted(@Nullable ImageResponse imageResponse);
    }

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        @NotNull
        public final Uri getProfilePictureUri(@Nullable String str, int i, int i2) {
            return getProfilePictureUri(str, i, i2, "");
        }

        @NotNull
        public final Uri getProfilePictureUri(@Nullable String str, int i, int i2, @Nullable String str2) {
            Validate.notNullOrEmpty(str, "userId");
            int max = Math.max(i, 0);
            int max2 = Math.max(i2, 0);
            if (max == 0 && max2 == 0) {
                throw new IllegalArgumentException("Either width or height must be greater than 0".toString());
            }
            Uri.Builder path = Uri.parse(ServerProtocol.getGraphUrlBase()).buildUpon().path(String.format(Locale.US, ImageRequest.PATH, Arrays.copyOf(new Object[]{FacebookSdk.getGraphApiVersion(), str}, 2)));
            if (max2 != 0) {
                path.appendQueryParameter("height", String.valueOf(max2));
            }
            if (max != 0) {
                path.appendQueryParameter("width", String.valueOf(max));
            }
            path.appendQueryParameter(ImageRequest.MIGRATION_PARAM, ImageRequest.MIGRATION_VALUE);
            if (!Utility.isNullOrEmpty(str2)) {
                path.appendQueryParameter("access_token", str2);
            } else if (Utility.isNullOrEmpty(FacebookSdk.getClientToken()) || Utility.isNullOrEmpty(FacebookSdk.getApplicationId())) {
                Log.d("ImageRequest", "Needs access token to fetch profile picture. Without an access token a default silhoutte picture is returned");
            } else {
                path.appendQueryParameter("access_token", FacebookSdk.getApplicationId() + '|' + FacebookSdk.getClientToken());
            }
            Uri build = path.build();
            C8255OooO0o0.OooOO0o(build, "builder.build()");
            return build;
        }
    }

    public ImageRequest(Context context2, Uri uri, Callback callback2, boolean z, Object obj, C8263OyIbF7L6XB oyIbF7L6XB) {
        this.context = context2;
        this.imageUri = uri;
        this.callback = callback2;
        this.allowCachedRedirects = z;
        this.callerTag = obj;
    }

    @NotNull
    public static final Uri getProfilePictureUri(@Nullable String str, int i, int i2) {
        return Companion.getProfilePictureUri(str, i, i2);
    }

    public final boolean getAllowCachedRedirects() {
        return this.allowCachedRedirects;
    }

    @Nullable
    public final Callback getCallback() {
        return this.callback;
    }

    @NotNull
    public final Object getCallerTag() {
        return this.callerTag;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final Uri getImageUri() {
        return this.imageUri;
    }

    public final boolean isCachedRedirectAllowed() {
        return this.allowCachedRedirects;
    }

    @NotNull
    public static final Uri getProfilePictureUri(@Nullable String str, int i, int i2, @Nullable String str2) {
        return Companion.getProfilePictureUri(str, i, i2, str2);
    }
}
