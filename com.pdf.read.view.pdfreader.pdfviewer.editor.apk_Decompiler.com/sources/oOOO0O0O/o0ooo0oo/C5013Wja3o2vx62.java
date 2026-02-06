package oOOO0O0O.o0OoO0OO;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import com.google.android.material.badge.BadgeState$State;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.io.IOException;
import java.util.Locale;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0OoO000.C5011HISPj7KHQ7;
import oOOO0O0O.o0OoOo00.C5117OooOOOo;
import oOOO0O0O.o0OoOoO0.C5133R7N8DF4OVS;
import oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: oOOO0O0O.o0OoO0OO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C5013Wja3o2vx62 {
    private static final String BADGE_RESOURCE_TAG = "badge";
    public final float BsUTWEAMAI;
    public final float DxDJysLV5r;
    public final float HISPj7KHQ7;
    public final int OyIbF7L6XB;
    public final float R7N8DF4OVS;
    public final int SJowARcXwM;
    public final float Wja3o2vx62;
    public final int cWbN6pumKk;
    private final BadgeState$State currentState = new BadgeState$State();
    public final float eyd3OXAZgV;
    private final BadgeState$State overridingState;

    public C5013Wja3o2vx62(Context context, int i, int i2) {
        AttributeSet attributeSet;
        int i3;
        int next;
        BadgeState$State badgeState$State = new BadgeState$State();
        int HISPj7KHQ72 = badgeState$State.badgeResId;
        if (HISPj7KHQ72 != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(HISPj7KHQ72);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                } else if (TextUtils.equals(xml.getName(), BADGE_RESOURCE_TAG)) {
                    AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                    i3 = asAttributeSet.getStyleAttribute();
                    attributeSet = asAttributeSet;
                } else {
                    throw new XmlPullParserException("Must have a <" + BADGE_RESOURCE_TAG + "> start tag");
                }
            } catch (IOException | XmlPullParserException e) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException(C0810OooO0o.OyIbF7L6XB(HISPj7KHQ72, new StringBuilder("Can't load badge resource ID #0x")));
                notFoundException.initCause(e);
                throw notFoundException;
            }
        } else {
            attributeSet = null;
            i3 = 0;
        }
        TypedArray R7N8DF4OVS2 = C5117OooOOOo.R7N8DF4OVS(context, attributeSet, C5011HISPj7KHQ7.HISPj7KHQ7, i, i3 == 0 ? i2 : i3, new int[0]);
        Resources resources = context.getResources();
        this.HISPj7KHQ7 = (float) R7N8DF4OVS2.getDimensionPixelSize(4, -1);
        this.cWbN6pumKk = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_horizontal_edge_offset);
        this.SJowARcXwM = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.Wja3o2vx62 = (float) R7N8DF4OVS2.getDimensionPixelSize(14, -1);
        this.eyd3OXAZgV = R7N8DF4OVS2.getDimension(12, resources.getDimension(R.dimen.m3_badge_size));
        this.BsUTWEAMAI = R7N8DF4OVS2.getDimension(17, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.DxDJysLV5r = R7N8DF4OVS2.getDimension(3, resources.getDimension(R.dimen.m3_badge_size));
        this.R7N8DF4OVS = R7N8DF4OVS2.getDimension(13, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.OyIbF7L6XB = R7N8DF4OVS2.getInt(24, 1);
        this.currentState.alpha = badgeState$State.alpha == -2 ? 255 : badgeState$State.alpha;
        if (badgeState$State.number != -2) {
            this.currentState.number = badgeState$State.number;
        } else if (R7N8DF4OVS2.hasValue(23)) {
            this.currentState.number = R7N8DF4OVS2.getInt(23, 0);
        } else {
            this.currentState.number = -1;
        }
        if (badgeState$State.text != null) {
            this.currentState.text = badgeState$State.text;
        } else if (R7N8DF4OVS2.hasValue(7)) {
            this.currentState.text = R7N8DF4OVS2.getString(7);
        }
        this.currentState.contentDescriptionForText = badgeState$State.contentDescriptionForText;
        this.currentState.contentDescriptionNumberless = badgeState$State.contentDescriptionNumberless == null ? context.getString(R.string.mtrl_badge_numberless_content_description) : badgeState$State.contentDescriptionNumberless;
        this.currentState.contentDescriptionQuantityStrings = badgeState$State.contentDescriptionQuantityStrings == 0 ? R.plurals.mtrl_badge_content_description : badgeState$State.contentDescriptionQuantityStrings;
        this.currentState.contentDescriptionExceedsMaxBadgeNumberRes = badgeState$State.contentDescriptionExceedsMaxBadgeNumberRes == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : badgeState$State.contentDescriptionExceedsMaxBadgeNumberRes;
        this.currentState.isVisible = Boolean.valueOf(badgeState$State.isVisible == null || badgeState$State.isVisible.booleanValue());
        this.currentState.maxCharacterCount = badgeState$State.maxCharacterCount == -2 ? R7N8DF4OVS2.getInt(21, -2) : badgeState$State.maxCharacterCount;
        this.currentState.maxNumber = badgeState$State.maxNumber == -2 ? R7N8DF4OVS2.getInt(22, -2) : badgeState$State.maxNumber;
        this.currentState.badgeShapeAppearanceResId = Integer.valueOf(badgeState$State.badgeShapeAppearanceResId == null ? R7N8DF4OVS2.getResourceId(5, 2132017737) : badgeState$State.badgeShapeAppearanceResId.intValue());
        this.currentState.badgeShapeAppearanceOverlayResId = Integer.valueOf(badgeState$State.badgeShapeAppearanceOverlayResId == null ? R7N8DF4OVS2.getResourceId(6, 0) : badgeState$State.badgeShapeAppearanceOverlayResId.intValue());
        this.currentState.badgeWithTextShapeAppearanceResId = Integer.valueOf(badgeState$State.badgeWithTextShapeAppearanceResId == null ? R7N8DF4OVS2.getResourceId(15, 2132017737) : badgeState$State.badgeWithTextShapeAppearanceResId.intValue());
        this.currentState.badgeWithTextShapeAppearanceOverlayResId = Integer.valueOf(badgeState$State.badgeWithTextShapeAppearanceOverlayResId == null ? R7N8DF4OVS2.getResourceId(16, 0) : badgeState$State.badgeWithTextShapeAppearanceOverlayResId.intValue());
        this.currentState.backgroundColor = Integer.valueOf(badgeState$State.backgroundColor == null ? C5137eyd3OXAZgV.HISPj7KHQ7(context, R7N8DF4OVS2, 1).getDefaultColor() : badgeState$State.backgroundColor.intValue());
        this.currentState.badgeTextAppearanceResId = Integer.valueOf(badgeState$State.badgeTextAppearanceResId == null ? R7N8DF4OVS2.getResourceId(8, 2132017889) : badgeState$State.badgeTextAppearanceResId.intValue());
        if (badgeState$State.badgeTextColor != null) {
            this.currentState.badgeTextColor = badgeState$State.badgeTextColor;
        } else if (R7N8DF4OVS2.hasValue(9)) {
            this.currentState.badgeTextColor = Integer.valueOf(C5137eyd3OXAZgV.HISPj7KHQ7(context, R7N8DF4OVS2, 9).getDefaultColor());
        } else {
            this.currentState.badgeTextColor = Integer.valueOf(new C5133R7N8DF4OVS(context, this.currentState.badgeTextAppearanceResId.intValue()).SJowARcXwM().getDefaultColor());
        }
        this.currentState.badgeGravity = Integer.valueOf(badgeState$State.badgeGravity == null ? R7N8DF4OVS2.getInt(2, 8388661) : badgeState$State.badgeGravity.intValue());
        this.currentState.badgeHorizontalPadding = Integer.valueOf(badgeState$State.badgeHorizontalPadding == null ? R7N8DF4OVS2.getDimensionPixelSize(11, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding)) : badgeState$State.badgeHorizontalPadding.intValue());
        this.currentState.badgeVerticalPadding = Integer.valueOf(badgeState$State.badgeVerticalPadding == null ? R7N8DF4OVS2.getDimensionPixelSize(10, resources.getDimensionPixelSize(R.dimen.m3_badge_with_text_vertical_padding)) : badgeState$State.badgeVerticalPadding.intValue());
        this.currentState.horizontalOffsetWithoutText = Integer.valueOf(badgeState$State.horizontalOffsetWithoutText == null ? R7N8DF4OVS2.getDimensionPixelOffset(18, 0) : badgeState$State.horizontalOffsetWithoutText.intValue());
        this.currentState.verticalOffsetWithoutText = Integer.valueOf(badgeState$State.verticalOffsetWithoutText == null ? R7N8DF4OVS2.getDimensionPixelOffset(25, 0) : badgeState$State.verticalOffsetWithoutText.intValue());
        this.currentState.horizontalOffsetWithText = Integer.valueOf(badgeState$State.horizontalOffsetWithText == null ? R7N8DF4OVS2.getDimensionPixelOffset(19, this.currentState.horizontalOffsetWithoutText.intValue()) : badgeState$State.horizontalOffsetWithText.intValue());
        this.currentState.verticalOffsetWithText = Integer.valueOf(badgeState$State.verticalOffsetWithText == null ? R7N8DF4OVS2.getDimensionPixelOffset(26, this.currentState.verticalOffsetWithoutText.intValue()) : badgeState$State.verticalOffsetWithText.intValue());
        this.currentState.largeFontVerticalOffsetAdjustment = Integer.valueOf(badgeState$State.largeFontVerticalOffsetAdjustment == null ? R7N8DF4OVS2.getDimensionPixelOffset(20, 0) : badgeState$State.largeFontVerticalOffsetAdjustment.intValue());
        this.currentState.additionalHorizontalOffset = Integer.valueOf(badgeState$State.additionalHorizontalOffset == null ? 0 : badgeState$State.additionalHorizontalOffset.intValue());
        this.currentState.additionalVerticalOffset = Integer.valueOf(badgeState$State.additionalVerticalOffset == null ? 0 : badgeState$State.additionalVerticalOffset.intValue());
        this.currentState.autoAdjustToWithinGrandparentBounds = Boolean.valueOf(badgeState$State.autoAdjustToWithinGrandparentBounds == null ? R7N8DF4OVS2.getBoolean(0, false) : badgeState$State.autoAdjustToWithinGrandparentBounds.booleanValue());
        R7N8DF4OVS2.recycle();
        if (badgeState$State.numberLocale == null) {
            this.currentState.numberLocale = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            this.currentState.numberLocale = badgeState$State.numberLocale;
        }
        this.overridingState = badgeState$State;
    }

    public final int BsUTWEAMAI() {
        return this.currentState.badgeGravity.intValue();
    }

    public final int DxDJysLV5r() {
        return this.currentState.backgroundColor.intValue();
    }

    public final int HISPj7KHQ7() {
        return this.currentState.additionalHorizontalOffset.intValue();
    }

    public final int OooO() {
        return this.currentState.horizontalOffsetWithoutText.intValue();
    }

    public final int OooO00o() {
        return this.currentState.badgeVerticalPadding.intValue();
    }

    public final int OooO0O0() {
        return this.currentState.badgeWithTextShapeAppearanceOverlayResId.intValue();
    }

    public final int OooO0OO() {
        return this.currentState.badgeWithTextShapeAppearanceResId.intValue();
    }

    public final int OooO0Oo() {
        return this.currentState.contentDescriptionExceedsMaxBadgeNumberRes;
    }

    public final CharSequence OooO0o() {
        return this.currentState.contentDescriptionNumberless;
    }

    public final CharSequence OooO0o0() {
        return this.currentState.contentDescriptionForText;
    }

    public final int OooO0oO() {
        return this.currentState.contentDescriptionQuantityStrings;
    }

    public final int OooO0oo() {
        return this.currentState.horizontalOffsetWithText.intValue();
    }

    public final int OooOO0() {
        return this.currentState.largeFontVerticalOffsetAdjustment.intValue();
    }

    public final int OooOO0O() {
        return this.currentState.maxCharacterCount;
    }

    public final int OooOO0o() {
        return this.currentState.maxNumber;
    }

    public final Locale OooOOO() {
        return this.currentState.numberLocale;
    }

    public final int OooOOO0() {
        return this.currentState.number;
    }

    public final String OooOOOO() {
        return this.currentState.text;
    }

    public final int OooOOOo() {
        return this.currentState.badgeTextAppearanceResId.intValue();
    }

    public final int OooOOo() {
        return this.currentState.verticalOffsetWithoutText.intValue();
    }

    public final int OooOOo0() {
        return this.currentState.verticalOffsetWithText.intValue();
    }

    public final boolean OooOOoo() {
        return this.currentState.number != -1;
    }

    public final boolean OooOo0() {
        return this.currentState.autoAdjustToWithinGrandparentBounds.booleanValue();
    }

    public final boolean OooOo00() {
        return this.currentState.text != null;
    }

    public final boolean OooOo0O() {
        return this.currentState.isVisible.booleanValue();
    }

    public final void OooOo0o(int i) {
        this.overridingState.alpha = i;
        this.currentState.alpha = i;
    }

    public final int OyIbF7L6XB() {
        return this.currentState.badgeTextColor.intValue();
    }

    public final int R7N8DF4OVS() {
        return this.currentState.badgeHorizontalPadding.intValue();
    }

    public final int SJowARcXwM() {
        return this.currentState.badgeShapeAppearanceResId.intValue();
    }

    public final int Wja3o2vx62() {
        return this.currentState.additionalVerticalOffset.intValue();
    }

    public final int cWbN6pumKk() {
        return this.currentState.badgeShapeAppearanceOverlayResId.intValue();
    }

    public final int eyd3OXAZgV() {
        return this.currentState.alpha;
    }
}
