package com.facebook.share.widget;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.AccessToken;
import com.facebook.FacebookCallback;
import com.facebook.FacebookSdk;
import com.facebook.appevents.InternalAppEventsLogger;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.AppCall;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.DialogFeature;
import com.facebook.internal.DialogPresenter;
import com.facebook.internal.FacebookDialogBase;
import com.facebook.internal.FragmentWrapper;
import com.facebook.share.Sharer;
import com.facebook.share.internal.CameraEffectFeature;
import com.facebook.share.internal.ShareDialogFeature;
import com.facebook.share.internal.ShareInternalUtility;
import com.facebook.share.internal.ShareStoryFeature;
import com.facebook.share.model.ShareCameraEffectContent;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareStoryContent;
import com.facebook.share.model.ShareVideoContent;
import com.ironsource.d9;
import java.util.List;
import java.util.UUID;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public class ShareDialog extends FacebookDialogBase<ShareContent<?, ?>, Sharer.Result> implements Sharer {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final int DEFAULT_REQUEST_CODE = CallbackManagerImpl.RequestCodeOffset.Share.toRequestCode();
    @NotNull
    private static final String FEED_DIALOG = "feed";
    private static final String TAG = "ShareDialog";
    @NotNull
    private static final String WEB_OG_SHARE_DIALOG = "share_open_graph";
    @NotNull
    public static final String WEB_SHARE_DIALOG = "share";
    private boolean isAutomaticMode;
    @NotNull
    private final List<FacebookDialogBase<ShareContent<?, ?>, Sharer.Result>.ModeHandler> orderedModeHandlers;
    private boolean shouldFailOnDataError;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public static DialogFeature HISPj7KHQ7(Class cls) {
            if (ShareLinkContent.class.isAssignableFrom(cls)) {
                return ShareDialogFeature.SHARE_DIALOG;
            }
            if (SharePhotoContent.class.isAssignableFrom(cls)) {
                return ShareDialogFeature.PHOTOS;
            }
            if (ShareVideoContent.class.isAssignableFrom(cls)) {
                return ShareDialogFeature.VIDEO;
            }
            if (ShareMediaContent.class.isAssignableFrom(cls)) {
                return ShareDialogFeature.MULTIMEDIA;
            }
            if (ShareCameraEffectContent.class.isAssignableFrom(cls)) {
                return CameraEffectFeature.SHARE_CAMERA_EFFECT;
            }
            if (ShareStoryContent.class.isAssignableFrom(cls)) {
                return ShareStoryFeature.SHARE_STORY_ASSET;
            }
            return null;
        }

        public static final boolean access$canShowNative(Companion companion, Class cls) {
            companion.getClass();
            DialogFeature HISPj7KHQ7 = HISPj7KHQ7(cls);
            return HISPj7KHQ7 != null && DialogPresenter.canPresentNativeDialogWithFeature(HISPj7KHQ7);
        }

        public static final boolean access$canShowWebCheck(Companion companion, ShareContent shareContent) {
            companion.getClass();
            Class<?> cls = shareContent.getClass();
            return ShareLinkContent.class.isAssignableFrom(cls) || (SharePhotoContent.class.isAssignableFrom(cls) && AccessToken.Companion.isCurrentAccessTokenActive());
        }

        /* JADX WARNING: Code restructure failed: missing block: B:6:0x001e, code lost:
            r2 = HISPj7KHQ7(r2);
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean canShow(@org.jetbrains.annotations.NotNull java.lang.Class<? extends com.facebook.share.model.ShareContent<?, ?>> r2) {
            /*
                r1 = this;
                java.lang.String r0 = "contentType"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
                java.lang.Class<com.facebook.share.model.ShareLinkContent> r0 = com.facebook.share.model.ShareLinkContent.class
                boolean r0 = r0.isAssignableFrom(r2)
                if (r0 != 0) goto L_0x002d
                java.lang.Class<com.facebook.share.model.SharePhotoContent> r0 = com.facebook.share.model.SharePhotoContent.class
                boolean r0 = r0.isAssignableFrom(r2)
                if (r0 == 0) goto L_0x001e
                com.facebook.AccessToken$Companion r0 = com.facebook.AccessToken.Companion
                boolean r0 = r0.isCurrentAccessTokenActive()
                if (r0 == 0) goto L_0x001e
                goto L_0x002d
            L_0x001e:
                com.facebook.internal.DialogFeature r2 = HISPj7KHQ7(r2)
                if (r2 == 0) goto L_0x002b
                boolean r2 = com.facebook.internal.DialogPresenter.canPresentNativeDialogWithFeature(r2)
                if (r2 == 0) goto L_0x002b
                goto L_0x002d
            L_0x002b:
                r2 = 0
                goto L_0x002e
            L_0x002d:
                r2 = 1
            L_0x002e:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.share.widget.ShareDialog.Companion.canShow(java.lang.Class):boolean");
        }

        public void show(@NotNull Activity activity, @NotNull ShareContent<?, ?> shareContent) {
            C8255OooO0o0.OooOOO0(activity, "activity");
            C8255OooO0o0.OooOOO0(shareContent, "shareContent");
            new ShareDialog(activity).show(shareContent);
        }

        public void show(@NotNull Fragment fragment, @NotNull ShareContent<?, ?> shareContent) {
            C8255OooO0o0.OooOOO0(fragment, "fragment");
            C8255OooO0o0.OooOOO0(shareContent, "shareContent");
            new ShareDialog(new FragmentWrapper(fragment), 0, 2, (C8263OyIbF7L6XB) null).show(shareContent);
        }

        public void show(@NotNull android.app.Fragment fragment, @NotNull ShareContent<?, ?> shareContent) {
            C8255OooO0o0.OooOOO0(fragment, "fragment");
            C8255OooO0o0.OooOOO0(shareContent, "shareContent");
            new ShareDialog(new FragmentWrapper(fragment), 0, 2, (C8263OyIbF7L6XB) null).show(shareContent);
        }
    }

    public enum Mode {
        AUTOMATIC,
        NATIVE,
        WEB,
        FEED
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.facebook.share.widget.ShareDialog$Mode[] r0 = com.facebook.share.widget.ShareDialog.Mode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.facebook.share.widget.ShareDialog$Mode r1 = com.facebook.share.widget.ShareDialog.Mode.AUTOMATIC     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.facebook.share.widget.ShareDialog$Mode r1 = com.facebook.share.widget.ShareDialog.Mode.WEB     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.facebook.share.widget.ShareDialog$Mode r1 = com.facebook.share.widget.ShareDialog.Mode.NATIVE     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                $EnumSwitchMapping$0 = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.share.widget.ShareDialog.WhenMappings.<clinit>():void");
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShareDialog(@NotNull Activity activity) {
        this(activity, DEFAULT_REQUEST_CODE);
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public static final void access$logDialogShare(ShareDialog shareDialog, Context context, ShareContent shareContent, Mode mode) {
        if (shareDialog.isAutomaticMode) {
            mode = Mode.AUTOMATIC;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        String str = "unknown";
        String str2 = i != 1 ? i != 2 ? i != 3 ? str : "native" : AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_WEB : AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_AUTOMATIC;
        DialogFeature access$getFeature = Companion.getClass();
        if (access$getFeature == ShareDialogFeature.SHARE_DIALOG) {
            str = "status";
        } else if (access$getFeature == ShareDialogFeature.PHOTOS) {
            str = AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO;
        } else if (access$getFeature == ShareDialogFeature.VIDEO) {
            str = "video";
        }
        InternalAppEventsLogger createInstance = InternalAppEventsLogger.Companion.createInstance(context, FacebookSdk.getApplicationId());
        Bundle bundle = new Bundle();
        bundle.putString("fb_share_dialog_show", str2);
        bundle.putString(AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_TYPE, str);
        createInstance.logEventImplicitly("fb_share_dialog_show", bundle);
    }

    public static boolean canShow(@NotNull Class<? extends ShareContent<?, ?>> cls) {
        return Companion.canShow(cls);
    }

    public static void show(@NotNull Activity activity, @NotNull ShareContent<?, ?> shareContent) {
        Companion.show(activity, shareContent);
    }

    public List BsUTWEAMAI() {
        return this.orderedModeHandlers;
    }

    public void R7N8DF4OVS(CallbackManagerImpl callbackManagerImpl, FacebookCallback facebookCallback) {
        C8255OooO0o0.OooOOO0(callbackManagerImpl, "callbackManager");
        C8255OooO0o0.OooOOO0(facebookCallback, "callback");
        ShareInternalUtility.registerSharerCallback(getRequestCode(), callbackManagerImpl, facebookCallback);
    }

    public AppCall eyd3OXAZgV() {
        return new AppCall(getRequestCode(), (UUID) null, 2, (C8263OyIbF7L6XB) null);
    }

    public boolean getShouldFailOnDataError() {
        return this.shouldFailOnDataError;
    }

    public void setShouldFailOnDataError(boolean z) {
        this.shouldFailOnDataError = z;
    }

    public ShareDialog(int i) {
        super(i);
        this.isAutomaticMode = true;
        this.orderedModeHandlers = OooOO0O.ooOO(new R7N8DF4OVS(this), new BsUTWEAMAI(this), new SJowARcXwM(this), new DxDJysLV5r(this), new cWbN6pumKk(this));
        ShareInternalUtility.registerStaticShareCallback(i);
    }

    public static void show(@NotNull android.app.Fragment fragment, @NotNull ShareContent<?, ?> shareContent) {
        Companion.show(fragment, shareContent);
    }

    public boolean canShow(@NotNull ShareContent<?, ?> shareContent, @NotNull Mode mode) {
        C8255OooO0o0.OooOOO0(shareContent, "content");
        C8255OooO0o0.OooOOO0(mode, d9.a.t);
        Object obj = mode;
        if (mode == Mode.AUTOMATIC) {
            obj = FacebookDialogBase.BASE_AUTOMATIC_MODE;
        }
        return HISPj7KHQ7(shareContent, obj);
    }

    public static void show(@NotNull Fragment fragment, @NotNull ShareContent<?, ?> shareContent) {
        Companion.show(fragment, shareContent);
    }

    public void show(@NotNull ShareContent<?, ?> shareContent, @NotNull Mode mode) {
        C8255OooO0o0.OooOOO0(shareContent, "content");
        C8255OooO0o0.OooOOO0(mode, d9.a.t);
        boolean z = mode == Mode.AUTOMATIC;
        this.isAutomaticMode = z;
        Object obj = mode;
        if (z) {
            obj = FacebookDialogBase.BASE_AUTOMATIC_MODE;
        }
        showImpl(shareContent, obj);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ShareDialog(int i, int i2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i2 & 1) != 0 ? DEFAULT_REQUEST_CODE : i);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShareDialog(@NotNull Fragment fragment) {
        this(new FragmentWrapper(fragment), 0, 2, (C8263OyIbF7L6XB) null);
        C8255OooO0o0.OooOOO0(fragment, "fragment");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShareDialog(@NotNull android.app.Fragment fragment) {
        this(new FragmentWrapper(fragment), 0, 2, (C8263OyIbF7L6XB) null);
        C8255OooO0o0.OooOOO0(fragment, "fragment");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShareDialog(@NotNull Activity activity, int i) {
        super(activity, i);
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.isAutomaticMode = true;
        this.orderedModeHandlers = OooOO0O.ooOO(new R7N8DF4OVS(this), new BsUTWEAMAI(this), new SJowARcXwM(this), new DxDJysLV5r(this), new cWbN6pumKk(this));
        ShareInternalUtility.registerStaticShareCallback(i);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShareDialog(@NotNull Fragment fragment, int i) {
        this(new FragmentWrapper(fragment), i);
        C8255OooO0o0.OooOOO0(fragment, "fragment");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShareDialog(@NotNull android.app.Fragment fragment, int i) {
        this(new FragmentWrapper(fragment), i);
        C8255OooO0o0.OooOOO0(fragment, "fragment");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ShareDialog(FragmentWrapper fragmentWrapper, int i, int i2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(fragmentWrapper, (i2 & 2) != 0 ? DEFAULT_REQUEST_CODE : i);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShareDialog(@NotNull FragmentWrapper fragmentWrapper, int i) {
        super(fragmentWrapper, i);
        C8255OooO0o0.OooOOO0(fragmentWrapper, "fragmentWrapper");
        this.isAutomaticMode = true;
        this.orderedModeHandlers = OooOO0O.ooOO(new R7N8DF4OVS(this), new BsUTWEAMAI(this), new SJowARcXwM(this), new DxDJysLV5r(this), new cWbN6pumKk(this));
        ShareInternalUtility.registerStaticShareCallback(i);
    }
}
