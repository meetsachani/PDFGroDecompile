package oOOO0O0O.o0oOoo00;

import android.content.Context;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import oOOO0O0O.o0Oo0.C4552Ooooooo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public class OooOOO {
    /* access modifiers changed from: private */
    public HashSet<Integer> disabledTrackTypes = new HashSet<>();
    /* access modifiers changed from: private */
    public boolean forceHighestSupportedBitrate = false;
    /* access modifiers changed from: private */
    public boolean forceLowestBitrate = false;
    /* access modifiers changed from: private */
    public int ignoredTextSelectionFlags = 0;
    /* access modifiers changed from: private */
    public int maxAudioBitrate = Integer.MAX_VALUE;
    /* access modifiers changed from: private */
    public int maxAudioChannelCount = Integer.MAX_VALUE;
    /* access modifiers changed from: private */
    public int maxVideoBitrate = Integer.MAX_VALUE;
    /* access modifiers changed from: private */
    public int maxVideoFrameRate = Integer.MAX_VALUE;
    /* access modifiers changed from: private */
    public int maxVideoHeight = Integer.MAX_VALUE;
    /* access modifiers changed from: private */
    public int maxVideoWidth = Integer.MAX_VALUE;
    /* access modifiers changed from: private */
    public int minVideoBitrate;
    /* access modifiers changed from: private */
    public int minVideoFrameRate;
    /* access modifiers changed from: private */
    public int minVideoHeight;
    /* access modifiers changed from: private */
    public int minVideoWidth;
    /* access modifiers changed from: private */
    public HashMap<C4552Ooooooo, OooOOO0> overrides = new HashMap<>();
    /* access modifiers changed from: private */
    public ImmutableList<String> preferredAudioLanguages = ImmutableList.of();
    /* access modifiers changed from: private */
    public ImmutableList<String> preferredAudioMimeTypes = ImmutableList.of();
    /* access modifiers changed from: private */
    public int preferredAudioRoleFlags = 0;
    /* access modifiers changed from: private */
    public ImmutableList<String> preferredTextLanguages = ImmutableList.of();
    /* access modifiers changed from: private */
    public int preferredTextRoleFlags = 0;
    /* access modifiers changed from: private */
    public ImmutableList<String> preferredVideoMimeTypes = ImmutableList.of();
    /* access modifiers changed from: private */
    public int preferredVideoRoleFlags = 0;
    /* access modifiers changed from: private */
    public boolean selectUndeterminedTextLanguage = false;
    /* access modifiers changed from: private */
    public int viewportHeight = Integer.MAX_VALUE;
    /* access modifiers changed from: private */
    public boolean viewportOrientationMayChange = true;
    /* access modifiers changed from: private */
    public int viewportWidth = Integer.MAX_VALUE;

    public void OooOOo(int i) {
        Iterator<OooOOO0> it2 = this.overrides.values().iterator();
        while (it2.hasNext()) {
            if (it2.next().o0000OO0.o0000OOO == i) {
                it2.remove();
            }
        }
    }

    public final void OooOOoo(OooOOOO oooOOOO) {
        this.maxVideoWidth = oooOOOO.o0000OO0;
        this.maxVideoHeight = oooOOOO.o0000OO;
        this.maxVideoFrameRate = oooOOOO.o0000OOO;
        this.maxVideoBitrate = oooOOOO.o0000OOo;
        this.minVideoWidth = oooOOOO.o0000Oo0;
        this.minVideoHeight = oooOOOO.o0000Oo;
        this.minVideoFrameRate = oooOOOO.o0000OoO;
        this.minVideoBitrate = oooOOOO.o0000o0;
        this.viewportWidth = oooOOOO.o0000o0O;
        this.viewportHeight = oooOOOO.o0000o0o;
        this.viewportOrientationMayChange = oooOOOO.o0000o;
        this.preferredVideoMimeTypes = oooOOOO.o0000oO0;
        this.preferredVideoRoleFlags = oooOOOO.o0000oOO;
        this.preferredAudioLanguages = oooOOOO.o0000oOo;
        this.preferredAudioRoleFlags = oooOOOO.o0000oo0;
        this.maxAudioChannelCount = oooOOOO.o0000ooO;
        this.maxAudioBitrate = oooOOOO.o000;
        this.preferredAudioMimeTypes = oooOOOO.o000O000;
        this.preferredTextLanguages = oooOOOO.o000OoO;
        this.preferredTextRoleFlags = oooOOOO.o000O0o;
        this.ignoredTextSelectionFlags = oooOOOO.o000Ooo;
        this.selectUndeterminedTextLanguage = oooOOOO.o000O0O;
        this.forceLowestBitrate = oooOOOO.o000Oo0;
        this.forceHighestSupportedBitrate = oooOOOO.o000O00;
        this.disabledTrackTypes = new HashSet<>(oooOOOO.o000O0);
        this.overrides = new HashMap<>(oooOOOO.o000O00O);
    }

    public OooOOO OooOo(int i, int i2) {
        this.viewportWidth = i;
        this.viewportHeight = i2;
        this.viewportOrientationMayChange = true;
        return this;
    }

    public void OooOo0(OooOOO0 oooOOO0) {
        C4552Ooooooo ooooooo = oooOOO0.o0000OO0;
        OooOOo(ooooooo.o0000OOO);
        this.overrides.put(ooooooo, oooOOO0);
    }

    public void OooOo00() {
        this.ignoredTextSelectionFlags = -3;
    }

    public void OooOo0O(Context context) {
        CaptioningManager captioningManager;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        if (i < 19) {
            return;
        }
        if ((i >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
            this.preferredTextRoleFlags = 1088;
            Locale locale = captioningManager.getLocale();
            if (locale != null) {
                this.preferredTextLanguages = ImmutableList.of(i >= 21 ? locale.toLanguageTag() : locale.toString());
            }
        }
    }

    public void OooOo0o(int i) {
        this.disabledTrackTypes.remove(Integer.valueOf(i));
    }
}
