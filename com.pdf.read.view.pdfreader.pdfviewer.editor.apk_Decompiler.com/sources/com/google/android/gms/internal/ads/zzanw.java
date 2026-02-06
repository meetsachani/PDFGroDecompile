package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;

final class zzanw extends zzadg {
    public zzanw(zzeu zzeu, long j, long j2) {
        super(new zzadb(), new zzanu(zzeu, (zzanv) null), j, 0, j + 1, 0, j2, 188, 1000);
    }

    public static /* bridge */ /* synthetic */ int zzh(byte[] bArr, int i) {
        return (bArr[i + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
    }
}
