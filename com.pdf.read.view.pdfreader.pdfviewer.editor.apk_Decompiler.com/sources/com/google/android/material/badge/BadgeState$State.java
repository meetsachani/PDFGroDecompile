package com.google.android.material.badge;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Locale;
import oOOO0O0O.o0OOoo0o.C4487HISPj7KHQ7;

public final class BadgeState$State implements Parcelable {
    private static final int BADGE_NUMBER_NONE = -1;
    public static final Parcelable.Creator<BadgeState$State> CREATOR = new C4487HISPj7KHQ7(29);
    private static final int NOT_SET = -2;
    /* access modifiers changed from: private */
    public Integer additionalHorizontalOffset;
    /* access modifiers changed from: private */
    public Integer additionalVerticalOffset;
    /* access modifiers changed from: private */
    public int alpha = 255;
    /* access modifiers changed from: private */
    public Boolean autoAdjustToWithinGrandparentBounds;
    /* access modifiers changed from: private */
    public Integer backgroundColor;
    /* access modifiers changed from: private */
    public Integer badgeGravity;
    /* access modifiers changed from: private */
    public Integer badgeHorizontalPadding;
    /* access modifiers changed from: private */
    public int badgeResId;
    /* access modifiers changed from: private */
    public Integer badgeShapeAppearanceOverlayResId;
    /* access modifiers changed from: private */
    public Integer badgeShapeAppearanceResId;
    /* access modifiers changed from: private */
    public Integer badgeTextAppearanceResId;
    /* access modifiers changed from: private */
    public Integer badgeTextColor;
    /* access modifiers changed from: private */
    public Integer badgeVerticalPadding;
    /* access modifiers changed from: private */
    public Integer badgeWithTextShapeAppearanceOverlayResId;
    /* access modifiers changed from: private */
    public Integer badgeWithTextShapeAppearanceResId;
    /* access modifiers changed from: private */
    public int contentDescriptionExceedsMaxBadgeNumberRes;
    /* access modifiers changed from: private */
    @Nullable
    public CharSequence contentDescriptionForText;
    /* access modifiers changed from: private */
    @Nullable
    public CharSequence contentDescriptionNumberless;
    /* access modifiers changed from: private */
    public int contentDescriptionQuantityStrings;
    /* access modifiers changed from: private */
    public Integer horizontalOffsetWithText;
    /* access modifiers changed from: private */
    public Integer horizontalOffsetWithoutText;
    /* access modifiers changed from: private */
    public Boolean isVisible = Boolean.TRUE;
    /* access modifiers changed from: private */
    public Integer largeFontVerticalOffsetAdjustment;
    /* access modifiers changed from: private */
    public int maxCharacterCount = -2;
    /* access modifiers changed from: private */
    public int maxNumber = -2;
    /* access modifiers changed from: private */
    public int number = -2;
    /* access modifiers changed from: private */
    public Locale numberLocale;
    /* access modifiers changed from: private */
    @Nullable
    public String text;
    /* access modifiers changed from: private */
    public Integer verticalOffsetWithText;
    /* access modifiers changed from: private */
    public Integer verticalOffsetWithoutText;

    public BadgeState$State() {
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.badgeResId);
        parcel.writeSerializable(this.backgroundColor);
        parcel.writeSerializable(this.badgeTextColor);
        parcel.writeSerializable(this.badgeTextAppearanceResId);
        parcel.writeSerializable(this.badgeShapeAppearanceResId);
        parcel.writeSerializable(this.badgeShapeAppearanceOverlayResId);
        parcel.writeSerializable(this.badgeWithTextShapeAppearanceResId);
        parcel.writeSerializable(this.badgeWithTextShapeAppearanceOverlayResId);
        parcel.writeInt(this.alpha);
        parcel.writeString(this.text);
        parcel.writeInt(this.number);
        parcel.writeInt(this.maxCharacterCount);
        parcel.writeInt(this.maxNumber);
        CharSequence charSequence = this.contentDescriptionForText;
        String str = null;
        parcel.writeString(charSequence != null ? charSequence.toString() : null);
        CharSequence charSequence2 = this.contentDescriptionNumberless;
        if (charSequence2 != null) {
            str = charSequence2.toString();
        }
        parcel.writeString(str);
        parcel.writeInt(this.contentDescriptionQuantityStrings);
        parcel.writeSerializable(this.badgeGravity);
        parcel.writeSerializable(this.badgeHorizontalPadding);
        parcel.writeSerializable(this.badgeVerticalPadding);
        parcel.writeSerializable(this.horizontalOffsetWithoutText);
        parcel.writeSerializable(this.verticalOffsetWithoutText);
        parcel.writeSerializable(this.horizontalOffsetWithText);
        parcel.writeSerializable(this.verticalOffsetWithText);
        parcel.writeSerializable(this.largeFontVerticalOffsetAdjustment);
        parcel.writeSerializable(this.additionalHorizontalOffset);
        parcel.writeSerializable(this.additionalVerticalOffset);
        parcel.writeSerializable(this.isVisible);
        parcel.writeSerializable(this.numberLocale);
        parcel.writeSerializable(this.autoAdjustToWithinGrandparentBounds);
    }

    public BadgeState$State(Parcel parcel) {
        this.badgeResId = parcel.readInt();
        this.backgroundColor = (Integer) parcel.readSerializable();
        this.badgeTextColor = (Integer) parcel.readSerializable();
        this.badgeTextAppearanceResId = (Integer) parcel.readSerializable();
        this.badgeShapeAppearanceResId = (Integer) parcel.readSerializable();
        this.badgeShapeAppearanceOverlayResId = (Integer) parcel.readSerializable();
        this.badgeWithTextShapeAppearanceResId = (Integer) parcel.readSerializable();
        this.badgeWithTextShapeAppearanceOverlayResId = (Integer) parcel.readSerializable();
        this.alpha = parcel.readInt();
        this.text = parcel.readString();
        this.number = parcel.readInt();
        this.maxCharacterCount = parcel.readInt();
        this.maxNumber = parcel.readInt();
        this.contentDescriptionForText = parcel.readString();
        this.contentDescriptionNumberless = parcel.readString();
        this.contentDescriptionQuantityStrings = parcel.readInt();
        this.badgeGravity = (Integer) parcel.readSerializable();
        this.badgeHorizontalPadding = (Integer) parcel.readSerializable();
        this.badgeVerticalPadding = (Integer) parcel.readSerializable();
        this.horizontalOffsetWithoutText = (Integer) parcel.readSerializable();
        this.verticalOffsetWithoutText = (Integer) parcel.readSerializable();
        this.horizontalOffsetWithText = (Integer) parcel.readSerializable();
        this.verticalOffsetWithText = (Integer) parcel.readSerializable();
        this.largeFontVerticalOffsetAdjustment = (Integer) parcel.readSerializable();
        this.additionalHorizontalOffset = (Integer) parcel.readSerializable();
        this.additionalVerticalOffset = (Integer) parcel.readSerializable();
        this.isVisible = (Boolean) parcel.readSerializable();
        this.numberLocale = (Locale) parcel.readSerializable();
        this.autoAdjustToWithinGrandparentBounds = (Boolean) parcel.readSerializable();
    }
}
