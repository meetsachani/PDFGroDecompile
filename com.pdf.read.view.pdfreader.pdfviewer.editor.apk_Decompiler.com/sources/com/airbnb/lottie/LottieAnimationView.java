package com.airbnb.lottie;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.appevents.DxDJysLV5r;
import com.facebook.internal.OooOO0;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.OooO.C0385OooOo0O;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00o0oOO.C2937SJowARcXwM;
import oOOO0O0O.o00oOoo0.C3173BsUTWEAMAI;
import oOOO0O0O.o00oOoo0.C3175HISPj7KHQ7;
import oOOO0O0O.o00oOoo0.C3177OooO00o;
import oOOO0O0O.o00oOoo0.C3178OooO0O0;
import oOOO0O0O.o00oOoo0.C3188OooOOO;
import oOOO0O0O.o00oOoo0.C3191OooOOOo;
import oOOO0O0O.o00oOoo0.C3193OooOOo0;
import oOOO0O0O.o00oOoo0.C3194OooOOoo;
import oOOO0O0O.o00oOoo0.C3195OooOo0;
import oOOO0O0O.o00oOoo0.C3196OooOo00;
import oOOO0O0O.o00oOoo0.C3198OooOo0o;
import oOOO0O0O.o00oOoo0.C3200R7N8DF4OVS;
import oOOO0O0O.o00oOoo0.C3201SJowARcXwM;
import oOOO0O0O.o00oOoo0.C3202Wja3o2vx62;
import oOOO0O0O.o00oOoo0.C3203cWbN6pumKk;
import oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV;
import oOOO0O0O.o00oo0O.C3254BsUTWEAMAI;
import oOOO0O0O.o00oo0O0.C3263HISPj7KHQ7;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;

public class LottieAnimationView extends AppCompatImageView {
    /* access modifiers changed from: private */
    public static final C3188OooOOO DEFAULT_FAILURE_LISTENER = new Object();
    private static final String TAG = "LottieAnimationView";
    public static final /* synthetic */ int o0000OO0 = 0;
    private String animationName;
    private int animationResId;
    private boolean autoPlay;
    private boolean cacheComposition;
    private C3194OooOOoo compositionTask;
    /* access modifiers changed from: private */
    public C3188OooOOO failureListener;
    /* access modifiers changed from: private */
    public int fallbackResource = 0;
    private boolean ignoreUnschedule;
    private final C3188OooOOO loadedListener = new C3200R7N8DF4OVS(this);
    private final Wja3o2vx62 lottieDrawable;
    private final Set<Object> lottieOnCompositionLoadedListeners;
    private final Set<UserActionTaken> userActionsTaken;
    private final C3188OooOOO wrappedFailureListener = new C3173BsUTWEAMAI(this);

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();
        public int o0000OO;
        public String o0000OO0;
        public float o0000OOO;
        public boolean o0000OOo;
        public int o0000Oo;
        public String o0000Oo0;
        public int o0000OoO;

        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.o0000OO0);
            parcel.writeFloat(this.o0000OOO);
            parcel.writeInt(this.o0000OOo ? 1 : 0);
            parcel.writeString(this.o0000Oo0);
            parcel.writeInt(this.o0000Oo);
            parcel.writeInt(this.o0000OoO);
        }
    }

    public enum UserActionTaken {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    /* JADX WARNING: type inference failed for: r2v12, types: [android.graphics.PorterDuffColorFilter, oOOO0O0O.o00oOoo0.OooOo0O] */
    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        String string;
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62();
        this.lottieDrawable = wja3o2vx62;
        this.ignoreUnschedule = false;
        this.autoPlay = false;
        this.cacheComposition = true;
        HashSet hashSet = new HashSet();
        this.userActionsTaken = hashSet;
        this.lottieOnCompositionLoadedListeners = new HashSet();
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C3195OooOo0.HISPj7KHQ7, R.attr.lottieAnimationViewStyle, 0);
        this.cacheComposition = obtainStyledAttributes.getBoolean(4, true);
        boolean hasValue = obtainStyledAttributes.hasValue(16);
        boolean hasValue2 = obtainStyledAttributes.hasValue(11);
        boolean hasValue3 = obtainStyledAttributes.hasValue(21);
        if (!hasValue || !hasValue2) {
            if (hasValue) {
                int resourceId = obtainStyledAttributes.getResourceId(16, 0);
                if (resourceId != 0) {
                    setAnimation(resourceId);
                }
            } else if (hasValue2) {
                String string2 = obtainStyledAttributes.getString(11);
                if (string2 != null) {
                    setAnimation(string2);
                }
            } else if (hasValue3 && (string = obtainStyledAttributes.getString(21)) != null) {
                setAnimationFromUrl(string);
            }
            setFallbackResource(obtainStyledAttributes.getResourceId(10, 0));
            if (obtainStyledAttributes.getBoolean(3, false)) {
                this.autoPlay = true;
            }
            if (obtainStyledAttributes.getBoolean(14, false)) {
                wja3o2vx62.OooooO0(-1);
            }
            if (obtainStyledAttributes.hasValue(19)) {
                setRepeatMode(obtainStyledAttributes.getInt(19, 1));
            }
            if (obtainStyledAttributes.hasValue(18)) {
                setRepeatCount(obtainStyledAttributes.getInt(18, -1));
            }
            if (obtainStyledAttributes.hasValue(20)) {
                setSpeed(obtainStyledAttributes.getFloat(20, 1.0f));
            }
            if (obtainStyledAttributes.hasValue(6)) {
                setClipToCompositionBounds(obtainStyledAttributes.getBoolean(6, true));
            }
            if (obtainStyledAttributes.hasValue(5)) {
                setClipTextToBoundingBox(obtainStyledAttributes.getBoolean(5, false));
            }
            if (obtainStyledAttributes.hasValue(8)) {
                setDefaultFontFileExtension(obtainStyledAttributes.getString(8));
            }
            setImageAssetsFolder(obtainStyledAttributes.getString(13));
            boolean hasValue4 = obtainStyledAttributes.hasValue(15);
            float f = obtainStyledAttributes.getFloat(15, 0.0f);
            if (hasValue4) {
                hashSet.add(UserActionTaken.SET_PROGRESS);
            }
            wja3o2vx62.Ooooo00(f);
            wja3o2vx62.OooO0OO(LottieFeatureFlag.MergePathsApi19, obtainStyledAttributes.getBoolean(9, false));
            setApplyingOpacityToLayersEnabled(obtainStyledAttributes.getBoolean(0, false));
            setApplyingShadowToLayersEnabled(obtainStyledAttributes.getBoolean(1, true));
            if (obtainStyledAttributes.hasValue(7)) {
                wja3o2vx62.DxDJysLV5r(new C3254BsUTWEAMAI("**"), C3191OooOOOo.OooOo0o, new C3314eyd3OXAZgV(new PorterDuffColorFilter(Wja3o2vx62.getColorStateList(getContext(), obtainStyledAttributes.getResourceId(7, -1)).getDefaultColor(), PorterDuff.Mode.SRC_ATOP)));
            }
            if (obtainStyledAttributes.hasValue(17)) {
                RenderMode renderMode = RenderMode.AUTOMATIC;
                int i = obtainStyledAttributes.getInt(17, renderMode.ordinal());
                setRenderMode(RenderMode.values()[i >= RenderMode.values().length ? renderMode.ordinal() : i]);
            }
            if (obtainStyledAttributes.hasValue(2)) {
                AsyncUpdates asyncUpdates = AsyncUpdates.AUTOMATIC;
                int i2 = obtainStyledAttributes.getInt(2, asyncUpdates.ordinal());
                setAsyncUpdates(AsyncUpdates.values()[i2 >= RenderMode.values().length ? asyncUpdates.ordinal() : i2]);
            }
            setIgnoreDisabledSystemAnimations(obtainStyledAttributes.getBoolean(12, false));
            if (obtainStyledAttributes.hasValue(22)) {
                setUseCompositionFrameRate(obtainStyledAttributes.getBoolean(22, false));
            }
            obtainStyledAttributes.recycle();
            return;
        }
        throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
    }

    public static C3193OooOOo0 DxDJysLV5r(LottieAnimationView lottieAnimationView, int i) {
        if (!lottieAnimationView.cacheComposition) {
            return C3178OooO0O0.SJowARcXwM(lottieAnimationView.getContext(), i, (String) null);
        }
        Context context = lottieAnimationView.getContext();
        return C3178OooO0O0.SJowARcXwM(context, i, C3178OooO0O0.OooO0Oo(i, context));
    }

    public static C3193OooOOo0 eyd3OXAZgV(LottieAnimationView lottieAnimationView, String str) {
        if (!lottieAnimationView.cacheComposition) {
            return C3178OooO0O0.DxDJysLV5r(lottieAnimationView.getContext(), str, (String) null);
        }
        Context context = lottieAnimationView.getContext();
        int i = C3178OooO0O0.HISPj7KHQ7;
        return C3178OooO0O0.DxDJysLV5r(context, str, "asset_" + str);
    }

    private void setCompositionTask(C3194OooOOoo oooOOoo) {
        C3193OooOOo0 eyd3OXAZgV = oooOOoo.eyd3OXAZgV();
        Wja3o2vx62 wja3o2vx62 = this.lottieDrawable;
        if (eyd3OXAZgV == null || wja3o2vx62 != getDrawable() || wja3o2vx62.OooO0oo() != eyd3OXAZgV.Wja3o2vx62()) {
            this.userActionsTaken.add(UserActionTaken.SET_ANIMATION);
            this.lottieDrawable.SJowARcXwM();
            OooO00o();
            oooOOoo.Wja3o2vx62(this.loadedListener);
            oooOOoo.HISPj7KHQ7(this.wrappedFailureListener);
            this.compositionTask = oooOOoo;
        }
    }

    public final void OooO00o() {
        C3194OooOOoo oooOOoo = this.compositionTask;
        if (oooOOoo != null) {
            oooOOoo.R7N8DF4OVS(this.loadedListener);
            this.compositionTask.BsUTWEAMAI(this.wrappedFailureListener);
        }
    }

    public final void OooO0O0() {
        this.userActionsTaken.add(UserActionTaken.PLAY_OPTION);
        this.lottieDrawable.OooOooO();
    }

    public final void OyIbF7L6XB() {
        this.autoPlay = false;
        this.userActionsTaken.add(UserActionTaken.PLAY_OPTION);
        this.lottieDrawable.cWbN6pumKk();
    }

    public final void SJowARcXwM(C0385OooOo0O oooOo0O) {
        this.lottieDrawable.eyd3OXAZgV(oooOo0O);
    }

    public AsyncUpdates getAsyncUpdates() {
        return this.lottieDrawable.OooO0Oo();
    }

    public boolean getAsyncUpdatesEnabled() {
        return this.lottieDrawable.OooO0Oo() == AsyncUpdates.ENABLED;
    }

    public boolean getClipTextToBoundingBox() {
        return this.lottieDrawable.OooO0o();
    }

    public boolean getClipToCompositionBounds() {
        return this.lottieDrawable.OooO0oO();
    }

    public C3203cWbN6pumKk getComposition() {
        Drawable drawable = getDrawable();
        Wja3o2vx62 wja3o2vx62 = this.lottieDrawable;
        if (drawable == wja3o2vx62) {
            return wja3o2vx62.OooO0oo();
        }
        return null;
    }

    public long getDuration() {
        C3203cWbN6pumKk composition = getComposition();
        if (composition != null) {
            return (long) composition.DxDJysLV5r();
        }
        return 0;
    }

    public int getFrame() {
        return this.lottieDrawable.OooOO0O();
    }

    public String getImageAssetsFolder() {
        return this.lottieDrawable.OooOO0o();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.lottieDrawable.OooOOO();
    }

    public float getMaxFrame() {
        return this.lottieDrawable.OooOOOO();
    }

    public float getMinFrame() {
        return this.lottieDrawable.OooOOOo();
    }

    public C3196OooOo00 getPerformanceTracker() {
        return this.lottieDrawable.OooOOo0();
    }

    public float getProgress() {
        return this.lottieDrawable.OooOOo();
    }

    public RenderMode getRenderMode() {
        return this.lottieDrawable.OooOOoo();
    }

    public int getRepeatCount() {
        return this.lottieDrawable.OooOo00();
    }

    public int getRepeatMode() {
        return this.lottieDrawable.OooOo0();
    }

    public float getSpeed() {
        return this.lottieDrawable.OooOo0O();
    }

    public final void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof Wja3o2vx62) && ((Wja3o2vx62) drawable).OooOOoo() == RenderMode.SOFTWARE) {
            this.lottieDrawable.invalidateSelf();
        }
    }

    public final void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        Wja3o2vx62 wja3o2vx62 = this.lottieDrawable;
        if (drawable2 == wja3o2vx62) {
            super.invalidateDrawable(wja3o2vx62);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode() && this.autoPlay) {
            this.lottieDrawable.OooOooO();
        }
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.animationName = savedState.o0000OO0;
        Set<UserActionTaken> set = this.userActionsTaken;
        UserActionTaken userActionTaken = UserActionTaken.SET_ANIMATION;
        if (!set.contains(userActionTaken) && !TextUtils.isEmpty(this.animationName)) {
            setAnimation(this.animationName);
        }
        this.animationResId = savedState.o0000OO;
        if (!this.userActionsTaken.contains(userActionTaken) && (i = this.animationResId) != 0) {
            setAnimation(i);
        }
        if (!this.userActionsTaken.contains(UserActionTaken.SET_PROGRESS)) {
            this.lottieDrawable.Ooooo00(savedState.o0000OOO);
        }
        if (!this.userActionsTaken.contains(UserActionTaken.PLAY_OPTION) && savedState.o0000OOo) {
            OooO0O0();
        }
        if (!this.userActionsTaken.contains(UserActionTaken.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.o0000Oo0);
        }
        if (!this.userActionsTaken.contains(UserActionTaken.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.o0000Oo);
        }
        if (!this.userActionsTaken.contains(UserActionTaken.SET_REPEAT_COUNT)) {
            setRepeatCount(savedState.o0000OoO);
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, com.airbnb.lottie.LottieAnimationView$SavedState] */
    public final Parcelable onSaveInstanceState() {
        ? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.o0000OO0 = this.animationName;
        baseSavedState.o0000OO = this.animationResId;
        baseSavedState.o0000OOO = this.lottieDrawable.OooOOo();
        baseSavedState.o0000OOo = this.lottieDrawable.OooOoO0();
        baseSavedState.o0000Oo0 = this.lottieDrawable.OooOO0o();
        baseSavedState.o0000Oo = this.lottieDrawable.OooOo0();
        baseSavedState.o0000OoO = this.lottieDrawable.OooOo00();
        return baseSavedState;
    }

    public void setAnimation(int i) {
        C3194OooOOoo oooOOoo;
        C3194OooOOoo eyd3OXAZgV;
        this.animationResId = i;
        this.animationName = null;
        if (isInEditMode()) {
            oooOOoo = new C3194OooOOoo(new C2937SJowARcXwM(this, i, 1), true);
        } else {
            if (this.cacheComposition) {
                Context context = getContext();
                String OooO0Oo = C3178OooO0O0.OooO0Oo(i, context);
                eyd3OXAZgV = C3178OooO0O0.eyd3OXAZgV(OooO0Oo, new C3177OooO00o(new WeakReference(context), context.getApplicationContext(), i, OooO0Oo), (DxDJysLV5r) null);
            } else {
                Context context2 = getContext();
                int i2 = C3178OooO0O0.HISPj7KHQ7;
                eyd3OXAZgV = C3178OooO0O0.eyd3OXAZgV((String) null, new C3177OooO00o(new WeakReference(context2), context2.getApplicationContext(), i, (String) null), (DxDJysLV5r) null);
            }
            oooOOoo = eyd3OXAZgV;
        }
        setCompositionTask(oooOOoo);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes());
        setCompositionTask(C3178OooO0O0.eyd3OXAZgV((String) null, new OooOO0(byteArrayInputStream), new DxDJysLV5r(byteArrayInputStream, 27)));
    }

    public void setAnimationFromUrl(String str) {
        C3194OooOOoo oooOOoo;
        if (this.cacheComposition) {
            Context context = getContext();
            int i = C3178OooO0O0.HISPj7KHQ7;
            String OooO0o = C0810OooO0o.OooO0o("url_", str);
            oooOOoo = C3178OooO0O0.eyd3OXAZgV(OooO0o, new C3201SJowARcXwM(context, str, OooO0o, 0), (DxDJysLV5r) null);
        } else {
            oooOOoo = C3178OooO0O0.eyd3OXAZgV((String) null, new C3201SJowARcXwM(getContext(), str, (String) null, 0), (DxDJysLV5r) null);
        }
        setCompositionTask(oooOOoo);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.lottieDrawable.Oooo00O(z);
    }

    public void setApplyingShadowToLayersEnabled(boolean z) {
        this.lottieDrawable.Oooo00o(z);
    }

    public void setAsyncUpdates(AsyncUpdates asyncUpdates) {
        this.lottieDrawable.Oooo0(asyncUpdates);
    }

    public void setCacheComposition(boolean z) {
        this.cacheComposition = z;
    }

    public void setClipTextToBoundingBox(boolean z) {
        this.lottieDrawable.Oooo0O0(z);
    }

    public void setClipToCompositionBounds(boolean z) {
        this.lottieDrawable.Oooo0OO(z);
    }

    public void setComposition(C3203cWbN6pumKk cwbn6pumkk) {
        int i = C3204eyd3OXAZgV.HISPj7KHQ7;
        this.lottieDrawable.setCallback(this);
        this.ignoreUnschedule = true;
        boolean Oooo0o0 = this.lottieDrawable.Oooo0o0(cwbn6pumkk);
        if (this.autoPlay) {
            this.lottieDrawable.OooOooO();
        }
        this.ignoreUnschedule = false;
        Drawable drawable = getDrawable();
        Wja3o2vx62 wja3o2vx62 = this.lottieDrawable;
        if (drawable != wja3o2vx62 || Oooo0o0) {
            if (!Oooo0o0) {
                boolean OooOo = wja3o2vx62.OooOo();
                setImageDrawable((Drawable) null);
                setImageDrawable(this.lottieDrawable);
                if (OooOo) {
                    this.lottieDrawable.Oooo000();
                }
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<Object> it2 = this.lottieOnCompositionLoadedListeners.iterator();
            if (it2.hasNext()) {
                C2371HISPj7KHQ7.OooOo00(it2.next());
                throw null;
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        Wja3o2vx62 wja3o2vx62 = this.lottieDrawable;
        wja3o2vx62.o0000OO0 = str;
        C3263HISPj7KHQ7 OooOO0 = wja3o2vx62.OooOO0();
        if (OooOO0 != null) {
            OooOO0.Wja3o2vx62(str);
        }
    }

    public void setFailureListener(C3188OooOOO oooOOO) {
        this.failureListener = oooOOO;
    }

    public void setFallbackResource(int i) {
        this.fallbackResource = i;
    }

    public void setFontAssetDelegate(C3175HISPj7KHQ7 hISPj7KHQ7) {
        this.lottieDrawable.getClass();
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.lottieDrawable.Oooo0o(map);
    }

    public void setFrame(int i) {
        this.lottieDrawable.Oooo0oO(i);
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.lottieDrawable.Oooo0oo(z);
    }

    public void setImageAssetDelegate(C3202Wja3o2vx62 wja3o2vx62) {
        this.lottieDrawable.getClass();
    }

    public void setImageAssetsFolder(String str) {
        this.lottieDrawable.Oooo(str);
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.animationResId = 0;
        this.animationName = null;
        OooO00o();
        super.setImageBitmap(bitmap);
    }

    public void setImageDrawable(Drawable drawable) {
        this.animationResId = 0;
        this.animationName = null;
        OooO00o();
        super.setImageDrawable(drawable);
    }

    public void setImageResource(int i) {
        this.animationResId = 0;
        this.animationName = null;
        OooO00o();
        super.setImageResource(i);
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.lottieDrawable.OoooO00(z);
    }

    public void setMaxFrame(int i) {
        this.lottieDrawable.OoooO0(i);
    }

    public void setMaxProgress(float f) {
        this.lottieDrawable.OoooO(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.lottieDrawable.o000oOoO(str);
    }

    public void setMinFrame(int i) {
        this.lottieDrawable.OoooOOO(i);
    }

    public void setMinProgress(float f) {
        this.lottieDrawable.OoooOo0(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        this.lottieDrawable.OoooOoO(z);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.lottieDrawable.OoooOoo(z);
    }

    public void setProgress(float f) {
        this.userActionsTaken.add(UserActionTaken.SET_PROGRESS);
        this.lottieDrawable.Ooooo00(f);
    }

    public void setRenderMode(RenderMode renderMode) {
        this.lottieDrawable.Ooooo0o(renderMode);
    }

    public void setRepeatCount(int i) {
        this.userActionsTaken.add(UserActionTaken.SET_REPEAT_COUNT);
        this.lottieDrawable.OooooO0(i);
    }

    public void setRepeatMode(int i) {
        this.userActionsTaken.add(UserActionTaken.SET_REPEAT_MODE);
        this.lottieDrawable.OooooOO(i);
    }

    public void setSafeMode(boolean z) {
        this.lottieDrawable.OooooOo(z);
    }

    public void setSpeed(float f) {
        this.lottieDrawable.Oooooo0(f);
    }

    public void setTextDelegate(C3198OooOo0o oooOo0o) {
        this.lottieDrawable.getClass();
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.lottieDrawable.Oooooo(z);
    }

    public final void unscheduleDrawable(Drawable drawable) {
        Wja3o2vx62 wja3o2vx62;
        if (!this.ignoreUnschedule && drawable == (wja3o2vx62 = this.lottieDrawable) && wja3o2vx62.OooOo()) {
            this.autoPlay = false;
            this.lottieDrawable.OooOoo();
        } else if (!this.ignoreUnschedule && (drawable instanceof Wja3o2vx62)) {
            Wja3o2vx62 wja3o2vx622 = (Wja3o2vx62) drawable;
            if (wja3o2vx622.OooOo()) {
                wja3o2vx622.OooOoo();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void setMaxFrame(String str) {
        this.lottieDrawable.OoooO0O(str);
    }

    public void setMinFrame(String str) {
        this.lottieDrawable.OoooOOo(str);
    }

    public void setAnimation(String str) {
        C3194OooOOoo oooOOoo;
        C3194OooOOoo eyd3OXAZgV;
        this.animationName = str;
        this.animationResId = 0;
        if (isInEditMode()) {
            oooOOoo = new C3194OooOOoo(new OooOO0(1, this, str), true);
        } else {
            if (this.cacheComposition) {
                Context context = getContext();
                int i = C3178OooO0O0.HISPj7KHQ7;
                String OooO0o = C0810OooO0o.OooO0o("asset_", str);
                eyd3OXAZgV = C3178OooO0O0.eyd3OXAZgV(OooO0o, new C3201SJowARcXwM(context.getApplicationContext(), str, OooO0o, 1), (DxDJysLV5r) null);
            } else {
                Context context2 = getContext();
                int i2 = C3178OooO0O0.HISPj7KHQ7;
                eyd3OXAZgV = C3178OooO0O0.eyd3OXAZgV((String) null, new C3201SJowARcXwM(context2.getApplicationContext(), str, (String) null, 1), (DxDJysLV5r) null);
            }
            oooOOoo = eyd3OXAZgV;
        }
        setCompositionTask(oooOOoo);
    }
}
