package com.google.firebase.inappmessaging.display.internal;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DecodeFormat;
import com.google.firebase.inappmessaging.display.internal.injection.scopes.FirebaseAppScope;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0O000oo.C3599OooO0OO;
import oOOO0O0O.o0O000oo.C3601OooO0o0;
import oOOO0O0O.o0O00Ooo.C3670OooOOo;
import oOOO0O0O.o0O00Ooo.OooOo00;
import oOOO0O0O.o0O00o0o.OooOO0;
import oOOO0O0O.o0O0O0oo.C3778eyd3OXAZgV;
import oOOO0O0O.o0O0OO0O.R7N8DF4OVS;
import oOOO0O0O.o0oO0O0o.C4807OooO0o0;
import oOOO0O0O.o0ooO.Wja3o2vx62;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

@FirebaseAppScope
public class FiamImageLoader {
    private final C3601OooO0o0 requestManager;
    /* access modifiers changed from: private */
    public final Map<String, Set<C3778eyd3OXAZgV>> tags = new HashMap();

    public static abstract class Callback extends C3778eyd3OXAZgV {
        private ImageView imageView;

        private void setImage(Drawable drawable) {
            ImageView imageView2 = this.imageView;
            if (imageView2 != null) {
                imageView2.setImageDrawable(drawable);
            }
        }

        public abstract void onError(Exception exc);

        public void onLoadCleared(@Nullable Drawable drawable) {
            Logging.logd("Downloading Image Cleared");
            setImage(drawable);
            onSuccess();
        }

        public void onLoadFailed(@Nullable Drawable drawable) {
            Logging.logd("Downloading Image Failed");
            setImage(drawable);
            onError(new Exception("Image loading failed!"));
        }

        public abstract void onSuccess();

        public void setImageView(ImageView imageView2) {
            this.imageView = imageView2;
        }

        public void onResourceReady(@NonNull Drawable drawable, @Nullable Wja3o2vx62 wja3o2vx62) {
            Logging.logd("Downloading Image Success!!!");
            setImage(drawable);
            onSuccess();
        }
    }

    public class FiamImageRequestCreator {
        private final C3599OooO0OO requestBuilder;
        private String tag;
        private Callback target;

        public FiamImageRequestCreator(C3599OooO0OO oooO0OO) {
            this.requestBuilder = oooO0OO;
        }

        private void checkAndTag() {
            Set set;
            if (this.target != null && !TextUtils.isEmpty(this.tag)) {
                synchronized (FiamImageLoader.this.tags) {
                    try {
                        if (FiamImageLoader.this.tags.containsKey(this.tag)) {
                            set = (Set) FiamImageLoader.this.tags.get(this.tag);
                        } else {
                            set = new HashSet();
                            FiamImageLoader.this.tags.put(this.tag, set);
                        }
                        if (!set.contains(this.target)) {
                            set.add(this.target);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public FiamImageRequestCreator addErrorListener(GlideErrorListener glideErrorListener) {
            this.requestBuilder.OoooOO0(glideErrorListener);
            return this;
        }

        public void into(ImageView imageView, Callback callback) {
            Logging.logd("Downloading Image Callback : " + callback);
            callback.setImageView(imageView);
            C3599OooO0OO oooO0OO = this.requestBuilder;
            oooO0OO.Ooooo00(callback, oooO0OO, R7N8DF4OVS.Wja3o2vx62());
            this.target = callback;
            checkAndTag();
        }

        public FiamImageRequestCreator placeholder(int i) {
            this.requestBuilder.OooOooO(i);
            Logging.logd("Downloading Image Placeholder : " + i);
            return this;
        }

        public FiamImageRequestCreator tag(Class cls) {
            this.tag = cls.getSimpleName();
            checkAndTag();
            return this;
        }
    }

    public FiamImageLoader(C3601OooO0o0 oooO0o0) {
        this.requestManager = oooO0o0;
    }

    public void cancelTag(Class cls) {
        String simpleName = cls.getSimpleName();
        synchronized (simpleName) {
            try {
                if (this.tags.containsKey(simpleName)) {
                    for (C3778eyd3OXAZgV eyd3oxazgv : this.tags.get(simpleName)) {
                        if (eyd3oxazgv != null) {
                            this.requestManager.BsUTWEAMAI(eyd3oxazgv);
                        }
                    }
                }
            } finally {
            }
        }
    }

    public boolean containsTag(String str) {
        Map<String, Set<C3778eyd3OXAZgV>> map = this.tags;
        return map != null && map.containsKey(str) && this.tags.get(str) != null && this.tags.get(str).size() > 0;
    }

    public FiamImageRequestCreator load(@Nullable String str) {
        Logging.logd("Starting Downloading Image : " + str);
        OooOo00 oooOo00 = new OooOo00();
        oooOo00.HISPj7KHQ7();
        C3599OooO0OO OooooO0 = this.requestManager.Wja3o2vx62(Drawable.class).OooooO0(new C3670OooOOo(str, oooOo00.Wja3o2vx62()));
        DecodeFormat decodeFormat = DecodeFormat.PREFER_ARGB_8888;
        OooooO0.getClass();
        C8368OooOo0o.OooOOOo(decodeFormat);
        return new FiamImageRequestCreator((C3599OooO0OO) OooooO0.Oooo0o0(OooOO0.HISPj7KHQ7, decodeFormat).Oooo0o0(C4807OooO0o0.HISPj7KHQ7, decodeFormat));
    }
}
