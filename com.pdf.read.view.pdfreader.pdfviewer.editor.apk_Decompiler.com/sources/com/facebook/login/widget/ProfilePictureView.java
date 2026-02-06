package com.facebook.login.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.LoggingBehavior;
import com.facebook.Profile;
import com.facebook.ProfileTracker;
import com.facebook.internal.ImageDownloader;
import com.facebook.internal.ImageRequest;
import com.facebook.internal.ImageResponse;
import com.facebook.internal.Logger;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.login.R;
import oOOO0O0O.o0OO.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ProfilePictureView extends FrameLayout {
    @NotNull
    private static final String BITMAP_HEIGHT_KEY = "ProfilePictureView_height";
    @NotNull
    private static final String BITMAP_KEY = "ProfilePictureView_bitmap";
    @NotNull
    private static final String BITMAP_WIDTH_KEY = "ProfilePictureView_width";
    public static final int CUSTOM = -1;
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final boolean IS_CROPPED_DEFAULT_VALUE = true;
    @NotNull
    private static final String IS_CROPPED_KEY = "ProfilePictureView_isCropped";
    public static final int LARGE = -4;
    private static final int MIN_SIZE = 1;
    public static final int NORMAL = -3;
    @NotNull
    private static final String PENDING_REFRESH_KEY = "ProfilePictureView_refresh";
    @NotNull
    private static final String PRESET_SIZE_KEY = "ProfilePictureView_presetSize";
    @NotNull
    private static final String PROFILE_ID_KEY = "ProfilePictureView_profileId";
    public static final int SMALL = -2;
    @NotNull
    private static final String SUPER_STATE_KEY = "ProfilePictureView_superState";
    /* access modifiers changed from: private */
    @NotNull
    public static final String TAG = "ProfilePictureView";
    @Nullable
    private Bitmap customizedDefaultProfilePicture;
    @NotNull
    private final ImageView image = new ImageView(getContext());
    @Nullable
    private Bitmap imageContents;
    private boolean isCropped = true;
    @Nullable
    private ImageRequest lastRequest;
    @Nullable
    private OnErrorListener onErrorListener;
    private int presetSize = -1;
    @Nullable
    private String profileId;
    @Nullable
    private ProfileTracker profileTracker;
    private int queryHeight;
    private int queryWidth;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        @NotNull
        public final String getTAG() {
            return ProfilePictureView.TAG;
        }
    }

    public interface OnErrorListener {
        void onError(@NotNull FacebookException facebookException);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ProfilePictureView(@NotNull Context context) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        eyd3OXAZgV();
    }

    public static void HISPj7KHQ7(ProfilePictureView profilePictureView, ImageResponse imageResponse) {
        C8255OooO0o0.OooOOO0(profilePictureView, "this$0");
        if (!CrashShieldHandler.isObjectCrashing(profilePictureView) && imageResponse != null) {
            try {
                if (C8255OooO0o0.OooO0o(imageResponse.getRequest(), profilePictureView.lastRequest)) {
                    profilePictureView.lastRequest = null;
                    Bitmap bitmap = imageResponse.getBitmap();
                    Exception error = imageResponse.getError();
                    if (error != null) {
                        OnErrorListener onErrorListener2 = profilePictureView.onErrorListener;
                        if (onErrorListener2 != null) {
                            onErrorListener2.onError(new FacebookException("Error in downloading profile picture for profileId: " + profilePictureView.profileId, (Throwable) error));
                            return;
                        }
                        Logger.Companion.log(LoggingBehavior.REQUESTS, 6, TAG, error.toString());
                    } else if (bitmap != null) {
                        profilePictureView.setImageBitmap(bitmap);
                        if (imageResponse.isCachedRedirect()) {
                            profilePictureView.R7N8DF4OVS(false);
                        }
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, profilePictureView);
            }
        }
    }

    private final void setImageBitmap(Bitmap bitmap) {
        if (!CrashShieldHandler.isObjectCrashing(this) && bitmap != null) {
            try {
                this.imageContents = bitmap;
                this.image.setImageBitmap(bitmap);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void BsUTWEAMAI(boolean z) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                boolean SJowARcXwM = SJowARcXwM();
                String str = this.profileId;
                if (str != null) {
                    if (str.length() != 0) {
                        if (this.queryWidth != 0 || this.queryHeight != 0) {
                            if (SJowARcXwM || z) {
                                R7N8DF4OVS(true);
                                return;
                            }
                            return;
                        }
                    }
                }
                cWbN6pumKk();
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void DxDJysLV5r(AttributeSet attributeSet) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.com_facebook_profile_picture_view);
                C8255OooO0o0.OooOO0o(obtainStyledAttributes, "context.obtainStyledAttr…ook_profile_picture_view)");
                setPresetSize(obtainStyledAttributes.getInt(R.styleable.com_facebook_profile_picture_view_com_facebook_preset_size, -1));
                setCropped(obtainStyledAttributes.getBoolean(R.styleable.com_facebook_profile_picture_view_com_facebook_is_cropped, true));
                obtainStyledAttributes.recycle();
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void R7N8DF4OVS(boolean z) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                AccessToken.Companion companion = AccessToken.Companion;
                String str = "";
                if (companion.isCurrentAccessTokenActive()) {
                    AccessToken currentAccessToken = companion.getCurrentAccessToken();
                    if (currentAccessToken != null) {
                        String token = currentAccessToken.getToken();
                        if (token != null) {
                            str = token;
                        }
                    }
                }
                Profile currentProfile = Profile.Companion.getCurrentProfile();
                Uri profilePictureUri = (currentProfile == null || !companion.isLoggedInWithInstagram()) ? ImageRequest.Companion.getProfilePictureUri(this.profileId, this.queryWidth, this.queryHeight, str) : currentProfile.getProfilePictureUri(this.queryWidth, this.queryHeight);
                Context context = getContext();
                C8255OooO0o0.OooOO0o(context, "context");
                ImageRequest build = new ImageRequest.Builder(context, profilePictureUri).setAllowCachedRedirects(z).setCallerTag(this).setCallback(new R7N8DF4OVS(this, 1)).build();
                ImageRequest imageRequest = this.lastRequest;
                if (imageRequest != null) {
                    ImageDownloader.cancelRequest(imageRequest);
                }
                this.lastRequest = build;
                ImageDownloader.downloadAsync(build);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final boolean SJowARcXwM() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return false;
        }
        try {
            int height = getHeight();
            int width = getWidth();
            boolean z = true;
            if (width >= 1) {
                if (height >= 1) {
                    int Wja3o2vx62 = Wja3o2vx62(false);
                    if (Wja3o2vx62 != 0) {
                        height = Wja3o2vx62;
                        width = height;
                    }
                    if (width <= height) {
                        height = this.isCropped ? width : 0;
                    } else {
                        width = this.isCropped ? height : 0;
                    }
                    if (width == this.queryWidth) {
                        if (height == this.queryHeight) {
                            z = false;
                        }
                    }
                    this.queryWidth = width;
                    this.queryHeight = height;
                    return z;
                }
            }
            return false;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return false;
        }
    }

    public final int Wja3o2vx62(boolean z) {
        int i;
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return 0;
        }
        try {
            int i2 = this.presetSize;
            if (i2 == -1 && !z) {
                return 0;
            }
            if (i2 == -4) {
                i = R.dimen.com_facebook_profilepictureview_preset_size_large;
            } else if (i2 == -3) {
                i = R.dimen.com_facebook_profilepictureview_preset_size_normal;
            } else if (i2 == -2) {
                i = R.dimen.com_facebook_profilepictureview_preset_size_small;
            } else if (i2 != -1) {
                return 0;
            } else {
                i = R.dimen.com_facebook_profilepictureview_preset_size_normal;
            }
            return getResources().getDimensionPixelSize(i);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return 0;
        }
    }

    public final void cWbN6pumKk() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                ImageRequest imageRequest = this.lastRequest;
                if (imageRequest != null) {
                    ImageDownloader.cancelRequest(imageRequest);
                }
                Bitmap bitmap = this.customizedDefaultProfilePicture;
                if (bitmap == null) {
                    setImageBitmap(BitmapFactory.decodeResource(getResources(), this.isCropped ? R.drawable.com_facebook_profile_picture_blank_square : R.drawable.com_facebook_profile_picture_blank_portrait));
                    return;
                }
                SJowARcXwM();
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, this.queryWidth, this.queryHeight, false);
                C8255OooO0o0.OooOO0o(createScaledBitmap, "createScaledBitmap(custo…idth, queryHeight, false)");
                setImageBitmap(createScaledBitmap);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void eyd3OXAZgV() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                removeAllViews();
                this.image.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.image.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                addView(this.image);
                this.profileTracker = new ProfilePictureView$initialize$1(this);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    @Nullable
    public final OnErrorListener getOnErrorListener() {
        return this.onErrorListener;
    }

    public final int getPresetSize() {
        return this.presetSize;
    }

    @Nullable
    public final String getProfileId() {
        return this.profileId;
    }

    public final boolean getShouldUpdateOnProfileChange() {
        ProfileTracker profileTracker2 = this.profileTracker;
        if (profileTracker2 != null) {
            return profileTracker2.isTracking();
        }
        return false;
    }

    public final boolean isCropped() {
        return this.isCropped;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.lastRequest = null;
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        BsUTWEAMAI(false);
    }

    public final void onMeasure(int i, int i2) {
        boolean z;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean z2 = true;
        if (View.MeasureSpec.getMode(i2) == 1073741824 || layoutParams.height != -2) {
            z = false;
        } else {
            size = Wja3o2vx62(true);
            i2 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
            z = true;
        }
        if (View.MeasureSpec.getMode(i) == 1073741824 || layoutParams.width != -2) {
            z2 = z;
        } else {
            size2 = Wja3o2vx62(true);
            i = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
        }
        if (z2) {
            setMeasuredDimension(size2, size);
            measureChildren(i, i2);
            return;
        }
        super.onMeasure(i, i2);
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        C8255OooO0o0.OooOOO0(parcelable, "state");
        if (!parcelable.getClass().equals(Bundle.class)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable(SUPER_STATE_KEY));
        setProfileId(bundle.getString(PROFILE_ID_KEY));
        setPresetSize(bundle.getInt(PRESET_SIZE_KEY));
        setCropped(bundle.getBoolean(IS_CROPPED_KEY));
        this.queryWidth = bundle.getInt(BITMAP_WIDTH_KEY);
        this.queryHeight = bundle.getInt(BITMAP_HEIGHT_KEY);
        BsUTWEAMAI(true);
    }

    public final Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable(SUPER_STATE_KEY, onSaveInstanceState);
        bundle.putString(PROFILE_ID_KEY, this.profileId);
        bundle.putInt(PRESET_SIZE_KEY, this.presetSize);
        bundle.putBoolean(IS_CROPPED_KEY, this.isCropped);
        bundle.putInt(BITMAP_WIDTH_KEY, this.queryWidth);
        bundle.putInt(BITMAP_HEIGHT_KEY, this.queryHeight);
        bundle.putBoolean(PENDING_REFRESH_KEY, this.lastRequest != null);
        return bundle;
    }

    public final void setCropped(boolean z) {
        this.isCropped = z;
        BsUTWEAMAI(false);
    }

    public final void setDefaultProfilePicture(@Nullable Bitmap bitmap) {
        this.customizedDefaultProfilePicture = bitmap;
    }

    public final void setOnErrorListener(@Nullable OnErrorListener onErrorListener2) {
        this.onErrorListener = onErrorListener2;
    }

    public final void setPresetSize(int i) {
        if (i == -4 || i == -3 || i == -2 || i == -1) {
            this.presetSize = i;
            requestLayout();
            return;
        }
        throw new IllegalArgumentException("Must use a predefined preset size");
    }

    public final void setProfileId(@Nullable String str) {
        String str2 = this.profileId;
        boolean z = true;
        if (str2 == null || str2.length() == 0 || !C8337OooOOo0.o00Oo0(this.profileId, str, true)) {
            cWbN6pumKk();
        } else {
            z = false;
        }
        this.profileId = str;
        BsUTWEAMAI(z);
    }

    public final void setShouldUpdateOnProfileChange(boolean z) {
        if (z) {
            ProfileTracker profileTracker2 = this.profileTracker;
            if (profileTracker2 != null) {
                profileTracker2.startTracking();
                return;
            }
            return;
        }
        ProfileTracker profileTracker3 = this.profileTracker;
        if (profileTracker3 != null) {
            profileTracker3.stopTracking();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ProfilePictureView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(attributeSet, "attrs");
        eyd3OXAZgV();
        DxDJysLV5r(attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ProfilePictureView(@NotNull Context context, @NotNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(attributeSet, "attrs");
        eyd3OXAZgV();
        DxDJysLV5r(attributeSet);
    }
}
