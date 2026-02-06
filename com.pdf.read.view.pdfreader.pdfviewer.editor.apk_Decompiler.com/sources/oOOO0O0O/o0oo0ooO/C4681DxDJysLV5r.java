package oOOO0O0O.o0Oo0OoO;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* renamed from: oOOO0O0O.o0Oo0OoO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C4681DxDJysLV5r {
    private C4703eyd3OXAZgV candidateMatcher = new C4703eyd3OXAZgV();
    private boolean candidateMatcherActive;
    private C4703eyd3OXAZgV currentMatcher = new C4703eyd3OXAZgV();
    private int framesWithoutSyncCount;
    private long lastFramePresentationTimeNs = C.TIME_UNSET;
    private boolean switchToCandidateMatcherWhenSynced;

    public final boolean BsUTWEAMAI() {
        return this.currentMatcher.DxDJysLV5r();
    }

    public final long DxDJysLV5r() {
        return this.currentMatcher.DxDJysLV5r() ? this.currentMatcher.Wja3o2vx62() : C.TIME_UNSET;
    }

    public final long HISPj7KHQ7() {
        return this.currentMatcher.DxDJysLV5r() ? this.currentMatcher.HISPj7KHQ7() : C.TIME_UNSET;
    }

    public final void R7N8DF4OVS(long j) {
        this.currentMatcher.BsUTWEAMAI(j);
        int i = 0;
        if (this.currentMatcher.DxDJysLV5r() && !this.switchToCandidateMatcherWhenSynced) {
            this.candidateMatcherActive = false;
        } else if (this.lastFramePresentationTimeNs != C.TIME_UNSET) {
            if (!this.candidateMatcherActive || this.candidateMatcher.eyd3OXAZgV()) {
                this.candidateMatcher.R7N8DF4OVS();
                this.candidateMatcher.BsUTWEAMAI(this.lastFramePresentationTimeNs);
            }
            this.candidateMatcherActive = true;
            this.candidateMatcher.BsUTWEAMAI(j);
        }
        if (this.candidateMatcherActive && this.candidateMatcher.DxDJysLV5r()) {
            C4703eyd3OXAZgV eyd3oxazgv = this.currentMatcher;
            this.currentMatcher = this.candidateMatcher;
            this.candidateMatcher = eyd3oxazgv;
            this.candidateMatcherActive = false;
            this.switchToCandidateMatcherWhenSynced = false;
        }
        this.lastFramePresentationTimeNs = j;
        if (!this.currentMatcher.DxDJysLV5r()) {
            i = this.framesWithoutSyncCount + 1;
        }
        this.framesWithoutSyncCount = i;
    }

    public final float Wja3o2vx62() {
        if (this.currentMatcher.DxDJysLV5r()) {
            return (float) (1.0E9d / ((double) this.currentMatcher.HISPj7KHQ7()));
        }
        return -1.0f;
    }

    public final void cWbN6pumKk() {
        this.currentMatcher.R7N8DF4OVS();
        this.candidateMatcher.R7N8DF4OVS();
        this.candidateMatcherActive = false;
        this.lastFramePresentationTimeNs = C.TIME_UNSET;
        this.framesWithoutSyncCount = 0;
    }

    public final int eyd3OXAZgV() {
        return this.framesWithoutSyncCount;
    }
}
