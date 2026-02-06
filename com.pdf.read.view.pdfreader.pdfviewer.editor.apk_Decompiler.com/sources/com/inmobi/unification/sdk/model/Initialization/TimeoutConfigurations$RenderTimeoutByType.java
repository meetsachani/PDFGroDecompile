package com.inmobi.unification.sdk.model.Initialization;

import androidx.annotation.Keep;
import com.inmobi.media.Dc;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

@Keep
public final class TimeoutConfigurations$RenderTimeoutByType {
    @NotNull
    public static final Dc Companion = new Dc();
    private int audio;
    private int banner;

    /* renamed from: int  reason: not valid java name */
    private int f31int;

    /* renamed from: native  reason: not valid java name */
    private int f32native;

    public /* synthetic */ TimeoutConfigurations$RenderTimeoutByType(C8263OyIbF7L6XB oyIbF7L6XB) {
        this();
    }

    public final int getAudio$media_release() {
        return this.audio;
    }

    public final int getBanner$media_release() {
        return this.banner;
    }

    public final int getInt$media_release() {
        return this.f31int;
    }

    public final int getNative$media_release() {
        return this.f32native;
    }

    public final int getTimeoutByType$media_release(@NotNull String str, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        C8255OooO0o0.OooOOO0(str, "adType");
        int hashCode = str.hashCode();
        if (hashCode != -1396342996) {
            if (hashCode != -1052618729) {
                if (hashCode != 104431) {
                    if (hashCode == 93166550 && str.equals(MimeTypes.BASE_TYPE_AUDIO) && (i5 = this.audio) > 0) {
                        return i5;
                    }
                } else if (str.equals("int") && (i4 = this.f31int) > 0) {
                    return i4;
                }
            } else if (str.equals("native") && (i3 = this.f32native) > 0) {
                return i3;
            }
        } else if (str.equals("banner") && (i2 = this.banner) > 0) {
            return i2;
        }
        return i;
    }

    public final void setAudio$media_release(int i) {
        this.audio = i;
    }

    public final void setBanner$media_release(int i) {
        this.banner = i;
    }

    public final void setInt$media_release(int i) {
        this.f31int = i;
    }

    public final void setNative$media_release(int i) {
        this.f32native = i;
    }

    public final void setTimeoutByType(@NotNull String str, int i) {
        C8255OooO0o0.OooOOO0(str, "adType");
        int hashCode = str.hashCode();
        if (hashCode != -1396342996) {
            if (hashCode != -1052618729) {
                if (hashCode != 104431) {
                    if (hashCode == 93166550 && str.equals(MimeTypes.BASE_TYPE_AUDIO)) {
                        this.audio = i;
                    }
                } else if (str.equals("int")) {
                    this.f31int = i;
                }
            } else if (str.equals("native")) {
                this.f32native = i;
            }
        } else if (str.equals("banner")) {
            this.banner = i;
        }
    }

    private TimeoutConfigurations$RenderTimeoutByType() {
    }
}
