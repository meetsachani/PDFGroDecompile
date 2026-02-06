package oOOO0O0O.o00O000;

import android.content.Context;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import oOOO0O0O.o00O00O.C1919OooOo0o;

/* renamed from: oOOO0O0O.o00O000.OoooOo0  reason: case insensitive filesystem */
public class C1901OoooOo0 {
    /* access modifiers changed from: private */
    public C1900OoooOOo audioOffloadPreferences = C1900OoooOOo.DxDJysLV5r;
    /* access modifiers changed from: private */
    public HashSet<Integer> disabledTrackTypes = new HashSet<>();
    /* access modifiers changed from: private */
    public boolean forceHighestSupportedBitrate = false;
    /* access modifiers changed from: private */
    public boolean forceLowestBitrate = false;
    /* access modifiers changed from: private */
    public int ignoredTextSelectionFlags = 0;
    /* access modifiers changed from: private */
    public boolean isPrioritizeImageOverVideoEnabled = false;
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
    public HashMap<o000oOoO, Object> overrides = new HashMap<>();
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

    public C1901OoooOo0 OooOo0(int i, int i2) {
        this.viewportWidth = i;
        this.viewportHeight = i2;
        this.viewportOrientationMayChange = true;
        return this;
    }

    public void OooOo00(Context context) {
        CaptioningManager captioningManager;
        int i = C1919OooOo0o.HISPj7KHQ7;
        if ((i >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
            this.preferredTextRoleFlags = 1088;
            Locale locale = captioningManager.getLocale();
            if (locale != null) {
                this.preferredTextLanguages = ImmutableList.of(i >= 21 ? locale.toLanguageTag() : locale.toString());
            }
        }
    }
}
