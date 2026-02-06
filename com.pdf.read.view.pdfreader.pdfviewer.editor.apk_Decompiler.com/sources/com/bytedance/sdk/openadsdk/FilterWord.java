package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class FilterWord {
    private List<FilterWord> EM;
    private boolean Eq;
    private String Is;
    private String vDE;

    public FilterWord(String str, String str2) {
        this.Is = str;
        this.vDE = str2;
    }

    public void addOption(FilterWord filterWord) {
        if (filterWord != null) {
            if (this.EM == null) {
                this.EM = new ArrayList();
            }
            this.EM.add(filterWord);
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof FilterWord)) {
            return false;
        }
        FilterWord filterWord = (FilterWord) obj;
        return filterWord.getId().equals(getId()) && filterWord.getName().equals(getName());
    }

    public String getId() {
        return this.Is;
    }

    public boolean getIsSelected() {
        return this.Eq;
    }

    public String getName() {
        return this.vDE;
    }

    public List<FilterWord> getOptions() {
        return this.EM;
    }

    public boolean hasSecondOptions() {
        List<FilterWord> list = this.EM;
        return list != null && !list.isEmpty();
    }

    public boolean isValid() {
        return !TextUtils.isEmpty(this.Is) && !TextUtils.isEmpty(this.vDE);
    }

    public void setId(String str) {
        this.Is = str;
    }

    public void setIsSelected(boolean z) {
        this.Eq = z;
    }

    public void setName(String str) {
        this.vDE = str;
    }

    public FilterWord() {
    }
}
