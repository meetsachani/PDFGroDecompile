package oOOO0O0O.oO00oO0;

import com.vungle.ads.internal.model.AdAsset$FileType;
import com.vungle.ads.internal.model.AdAsset$Status;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO00oO0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7439HISPj7KHQ7 {
    @NotNull
    private final String adIdentifier;
    private long fileSize;
    @NotNull
    private final AdAsset$FileType fileType;
    private final boolean isRequired;
    @NotNull
    private final String localPath;
    @NotNull
    private final String serverPath;
    @NotNull
    private AdAsset$Status status = AdAsset$Status.NEW;

    public C7439HISPj7KHQ7(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull AdAsset$FileType adAsset$FileType, boolean z) {
        C8255OooO0o0.OooOOO0(str, "adIdentifier");
        C8255OooO0o0.OooOOO0(str2, "serverPath");
        C8255OooO0o0.OooOOO0(str3, "localPath");
        C8255OooO0o0.OooOOO0(adAsset$FileType, "fileType");
        this.adIdentifier = str;
        this.serverPath = str2;
        this.localPath = str3;
        this.fileType = adAsset$FileType;
        this.isRequired = z;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (C7439HISPj7KHQ7.class.equals(obj.getClass())) {
                C7439HISPj7KHQ7 hISPj7KHQ7 = (C7439HISPj7KHQ7) obj;
                if (this.status == hISPj7KHQ7.status && this.fileType == hISPj7KHQ7.fileType && this.fileSize == hISPj7KHQ7.fileSize && this.isRequired == hISPj7KHQ7.isRequired && C8255OooO0o0.OooO0o(this.adIdentifier, hISPj7KHQ7.adIdentifier) && C8255OooO0o0.OooO0o(this.serverPath, hISPj7KHQ7.serverPath)) {
                    return C8255OooO0o0.OooO0o(this.localPath, hISPj7KHQ7.localPath);
                }
                return false;
            }
        }
        return false;
    }

    @NotNull
    public final String getAdIdentifier() {
        return this.adIdentifier;
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    @NotNull
    public final AdAsset$FileType getFileType() {
        return this.fileType;
    }

    @NotNull
    public final String getLocalPath() {
        return this.localPath;
    }

    @NotNull
    public final String getServerPath() {
        return this.serverPath;
    }

    @NotNull
    public final AdAsset$Status getStatus() {
        return this.status;
    }

    public int hashCode() {
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(this.adIdentifier.hashCode() * 31, 31, this.serverPath), 31, this.localPath);
        int hashCode = this.fileType.hashCode();
        long j = this.fileSize;
        return Boolean.hashCode(this.isRequired) + ((((hashCode + ((this.status.hashCode() + HISPj7KHQ7) * 31)) * 31) + ((int) (j ^ (j >>> 32)))) * 31);
    }

    public final boolean isRequired() {
        return this.isRequired;
    }

    public final void setFileSize(long j) {
        this.fileSize = j;
    }

    public final void setStatus(@NotNull AdAsset$Status adAsset$Status) {
        C8255OooO0o0.OooOOO0(adAsset$Status, "<set-?>");
        this.status = adAsset$Status;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("AdAsset{, adIdentifier='");
        sb.append(this.adIdentifier);
        sb.append("', serverPath='");
        sb.append(this.serverPath);
        sb.append("', localPath='");
        sb.append(this.localPath);
        sb.append("', status=");
        sb.append(this.status);
        sb.append(", fileType=");
        sb.append(this.fileType);
        sb.append(", fileSize=");
        sb.append(this.fileSize);
        sb.append(", isRequired=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.isRequired, '}');
    }
}
