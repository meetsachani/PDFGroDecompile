package oOOO0O0O.o0OOo0O;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.List;
import oOOO0O0O.o0Oo0OoO.C4701Wja3o2vx62;

/* renamed from: oOOO0O0O.o0OOo0O.OooOooo  reason: case insensitive filesystem */
public final class C4166OooOooo {
    /* access modifiers changed from: private */
    public int accessibilityChannel;
    /* access modifiers changed from: private */
    public int averageBitrate;
    /* access modifiers changed from: private */
    public int channelCount;
    /* access modifiers changed from: private */
    @Nullable
    public String codecs;
    /* access modifiers changed from: private */
    @Nullable
    public C4701Wja3o2vx62 colorInfo;
    /* access modifiers changed from: private */
    @Nullable
    public String containerMimeType;
    /* access modifiers changed from: private */
    public int cryptoType;
    /* access modifiers changed from: private */
    @Nullable
    public DrmInitData drmInitData;
    /* access modifiers changed from: private */
    public int encoderDelay;
    /* access modifiers changed from: private */
    public int encoderPadding;
    /* access modifiers changed from: private */
    public float frameRate;
    /* access modifiers changed from: private */
    public int height;
    /* access modifiers changed from: private */
    @Nullable
    public String id;
    /* access modifiers changed from: private */
    @Nullable
    public List<byte[]> initializationData;
    /* access modifiers changed from: private */
    @Nullable
    public String label;
    /* access modifiers changed from: private */
    @Nullable
    public String language;
    /* access modifiers changed from: private */
    public int maxInputSize;
    /* access modifiers changed from: private */
    @Nullable
    public Metadata metadata;
    /* access modifiers changed from: private */
    public int pcmEncoding;
    /* access modifiers changed from: private */
    public int peakBitrate;
    /* access modifiers changed from: private */
    public float pixelWidthHeightRatio;
    /* access modifiers changed from: private */
    @Nullable
    public byte[] projectionData;
    /* access modifiers changed from: private */
    public int roleFlags;
    /* access modifiers changed from: private */
    public int rotationDegrees;
    /* access modifiers changed from: private */
    @Nullable
    public String sampleMimeType;
    /* access modifiers changed from: private */
    public int sampleRate;
    /* access modifiers changed from: private */
    public int selectionFlags;
    /* access modifiers changed from: private */
    public int stereoMode;
    /* access modifiers changed from: private */
    public long subsampleOffsetUs;
    /* access modifiers changed from: private */
    public int width;

    public C4166OooOooo() {
        this.averageBitrate = -1;
        this.peakBitrate = -1;
        this.maxInputSize = -1;
        this.subsampleOffsetUs = Long.MAX_VALUE;
        this.width = -1;
        this.height = -1;
        this.frameRate = -1.0f;
        this.pixelWidthHeightRatio = 1.0f;
        this.stereoMode = -1;
        this.channelCount = -1;
        this.sampleRate = -1;
        this.pcmEncoding = -1;
        this.accessibilityChannel = -1;
        this.cryptoType = 0;
    }

    public final void OooOo(int i) {
        this.channelCount = i;
    }

    public final void OooOo0O(int i) {
        this.accessibilityChannel = i;
    }

    public final void OooOo0o(int i) {
        this.averageBitrate = i;
    }

    public final void OooOoO(C4701Wja3o2vx62 wja3o2vx62) {
        this.colorInfo = wja3o2vx62;
    }

    public final void OooOoO0(String str) {
        this.codecs = str;
    }

    public final void OooOoOO(String str) {
        this.containerMimeType = str;
    }

    public final void OooOoo(DrmInitData drmInitData2) {
        this.drmInitData = drmInitData2;
    }

    public final void OooOoo0(int i) {
        this.cryptoType = i;
    }

    public final void OooOooO(int i) {
        this.encoderDelay = i;
    }

    public final void OooOooo(int i) {
        this.encoderPadding = i;
    }

    public final void Oooo(int i) {
        this.peakBitrate = i;
    }

    public final void Oooo0(String str) {
        this.id = str;
    }

    public final void Oooo000(float f) {
        this.frameRate = f;
    }

    public final void Oooo00O(int i) {
        this.height = i;
    }

    public final void Oooo00o(int i) {
        this.id = Integer.toString(i);
    }

    public final void Oooo0O0(List list) {
        this.initializationData = list;
    }

    public final void Oooo0OO(String str) {
        this.label = str;
    }

    public final void Oooo0o(int i) {
        this.maxInputSize = i;
    }

    public final void Oooo0o0(String str) {
        this.language = str;
    }

    public final void Oooo0oO(Metadata metadata2) {
        this.metadata = metadata2;
    }

    public final void Oooo0oo(int i) {
        this.pcmEncoding = i;
    }

    public final void OoooO(int i) {
        this.rotationDegrees = i;
    }

    public final void OoooO0(byte[] bArr) {
        this.projectionData = bArr;
    }

    public final void OoooO00(float f) {
        this.pixelWidthHeightRatio = f;
    }

    public final void OoooO0O(int i) {
        this.roleFlags = i;
    }

    public final void OoooOO0(String str) {
        this.sampleMimeType = str;
    }

    public final void OoooOOO(int i) {
        this.selectionFlags = i;
    }

    public final void OoooOOo(int i) {
        this.stereoMode = i;
    }

    public final void OoooOo0(long j) {
        this.subsampleOffsetUs = j;
    }

    public final void OoooOoO(int i) {
        this.width = i;
    }

    public final void o000oOoO(int i) {
        this.sampleRate = i;
    }

    public C4166OooOooo(Oooo000 oooo000) {
        this.id = oooo000.o0000OO0;
        this.label = oooo000.o0000OO;
        this.language = oooo000.o0000OOO;
        this.selectionFlags = oooo000.o0000OOo;
        this.roleFlags = oooo000.o0000Oo0;
        this.averageBitrate = oooo000.o0000Oo;
        this.peakBitrate = oooo000.o0000OoO;
        this.codecs = oooo000.o0000o0O;
        this.metadata = oooo000.o0000o0o;
        this.containerMimeType = oooo000.o0000o;
        this.sampleMimeType = oooo000.o0000oO0;
        this.maxInputSize = oooo000.o0000oOO;
        this.initializationData = oooo000.o0000oOo;
        this.drmInitData = oooo000.o0000oo0;
        this.subsampleOffsetUs = oooo000.o0000ooO;
        this.width = oooo000.o000;
        this.height = oooo000.o000O000;
        this.frameRate = oooo000.o000OoO;
        this.rotationDegrees = oooo000.o000O0o;
        this.pixelWidthHeightRatio = oooo000.o000Ooo;
        this.projectionData = oooo000.o000O0O;
        this.stereoMode = oooo000.o000Oo0;
        this.colorInfo = oooo000.o000O00;
        this.channelCount = oooo000.o000O00O;
        this.sampleRate = oooo000.o000O0;
        this.pcmEncoding = oooo000.o000O0Oo;
        this.encoderDelay = oooo000.o000OO0O;
        this.encoderPadding = oooo000.o000O0O0;
        this.accessibilityChannel = oooo000.o000O0o0;
        this.cryptoType = oooo000.o000O0oO;
    }
}
