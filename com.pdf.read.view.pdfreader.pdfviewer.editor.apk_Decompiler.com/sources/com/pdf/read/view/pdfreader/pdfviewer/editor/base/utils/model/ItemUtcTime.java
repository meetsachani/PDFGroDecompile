package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class ItemUtcTime {
    @SerializedName("data")
    @NotNull
    private final Data data;
    @SerializedName("message")
    @NotNull
    private final String message;
    @SerializedName("status")
    private final boolean status;

    @Keep
    public static final class Data {
        @SerializedName("expiredWithInSec")
        @NotNull
        private final String expiredWithInSec;
        @SerializedName("time")
        @NotNull
        private final String time;

        public Data() {
            this((String) null, (String) null, 3, (C8263OyIbF7L6XB) null);
        }

        public static /* synthetic */ Data copy$default(Data data, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = data.time;
            }
            if ((i & 2) != 0) {
                str2 = data.expiredWithInSec;
            }
            return data.copy(str, str2);
        }

        @NotNull
        public final String component1() {
            return this.time;
        }

        @NotNull
        public final String component2() {
            return this.expiredWithInSec;
        }

        @NotNull
        public final Data copy(@NotNull String str, @NotNull String str2) {
            C8255OooO0o0.OooOOO0(str, "time");
            C8255OooO0o0.OooOOO0(str2, "expiredWithInSec");
            return new Data(str, str2);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return C8255OooO0o0.OooO0o(this.time, data.time) && C8255OooO0o0.OooO0o(this.expiredWithInSec, data.expiredWithInSec);
        }

        @NotNull
        public final String getExpiredWithInSec() {
            return this.expiredWithInSec;
        }

        @NotNull
        public final String getTime() {
            return this.time;
        }

        public int hashCode() {
            return this.expiredWithInSec.hashCode() + (this.time.hashCode() * 31);
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder("Data(time=");
            sb.append(this.time);
            sb.append(", expiredWithInSec=");
            return OooOOO0.OooO0OO(sb, this.expiredWithInSec, ')');
        }

        public Data(@NotNull String str, @NotNull String str2) {
            C8255OooO0o0.OooOOO0(str, "time");
            C8255OooO0o0.OooOOO0(str2, "expiredWithInSec");
            this.time = str;
            this.expiredWithInSec = str2;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Data(String str, String str2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "60" : str2);
        }
    }

    public ItemUtcTime() {
        this(false, (String) null, (Data) null, 7, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ ItemUtcTime copy$default(ItemUtcTime itemUtcTime, boolean z, String str, Data data2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = itemUtcTime.status;
        }
        if ((i & 2) != 0) {
            str = itemUtcTime.message;
        }
        if ((i & 4) != 0) {
            data2 = itemUtcTime.data;
        }
        return itemUtcTime.copy(z, str, data2);
    }

    public final boolean component1() {
        return this.status;
    }

    @NotNull
    public final String component2() {
        return this.message;
    }

    @NotNull
    public final Data component3() {
        return this.data;
    }

    @NotNull
    public final ItemUtcTime copy(boolean z, @NotNull String str, @NotNull Data data2) {
        C8255OooO0o0.OooOOO0(str, "message");
        C8255OooO0o0.OooOOO0(data2, "data");
        return new ItemUtcTime(z, str, data2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ItemUtcTime)) {
            return false;
        }
        ItemUtcTime itemUtcTime = (ItemUtcTime) obj;
        return this.status == itemUtcTime.status && C8255OooO0o0.OooO0o(this.message, itemUtcTime.message) && C8255OooO0o0.OooO0o(this.data, itemUtcTime.data);
    }

    @NotNull
    public final Data getData() {
        return this.data;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final boolean getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.data.hashCode() + OooOOO0.HISPj7KHQ7(Boolean.hashCode(this.status) * 31, 31, this.message);
    }

    @NotNull
    public String toString() {
        return "ItemUtcTime(status=" + this.status + ", message=" + this.message + ", data=" + this.data + ')';
    }

    public ItemUtcTime(boolean z, @NotNull String str, @NotNull Data data2) {
        C8255OooO0o0.OooOOO0(str, "message");
        C8255OooO0o0.OooOOO0(data2, "data");
        this.status = z;
        this.message = str;
        this.data = data2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ItemUtcTime(boolean z, String str, Data data2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? new Data((String) null, (String) null, 3, (C8263OyIbF7L6XB) null) : data2);
    }
}
