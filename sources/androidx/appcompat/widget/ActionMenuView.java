package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import com.aibrowser.runtime.fn3;
import com.aibrowser.runtime.fo3;
import com.aibrowser.runtime.fr2;
import com.aibrowser.runtime.gn3;
import com.aibrowser.runtime.h4;
import com.aibrowser.runtime.k4;
import com.aibrowser.runtime.l4;
import com.aibrowser.runtime.m4;
import com.aibrowser.runtime.mn3;
import com.aibrowser.runtime.n4;
import com.aibrowser.runtime.o4;
import com.aibrowser.runtime.pe3;
import com.aibrowser.runtime.qe3;
import com.aibrowser.runtime.u95;
import com.aibrowser.runtime.zs8;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class ActionMenuView extends qe3 implements fn3, fo3 {
    public Context A;
    public int B;
    public boolean C;
    public l4 D;
    public fr2 E;
    public boolean F;
    public int G;
    public final int H;
    public final int I;
    public o4 J;
    public gn3 z;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.H = (int) (56.0f * f);
        this.I = (int) (f * 4.0f);
        this.A = context;
        this.B = 0;
    }

    public static n4 i() {
        n4 n4Var = new n4(-2, -2);
        n4Var.a = false;
        ((LinearLayout.LayoutParams) n4Var).gravity = 16;
        return n4Var;
    }

    public static n4 j(ViewGroup.LayoutParams layoutParams) {
        n4 n4Var;
        if (layoutParams == null) {
            return i();
        }
        if (layoutParams instanceof n4) {
            n4 n4Var2 = (n4) layoutParams;
            n4Var = new n4(n4Var2);
            n4Var.a = n4Var2.a;
        } else {
            n4Var = new n4(layoutParams);
        }
        if (((LinearLayout.LayoutParams) n4Var).gravity <= 0) {
            ((LinearLayout.LayoutParams) n4Var).gravity = 16;
        }
        return n4Var;
    }

    @Override // com.aibrowser.runtime.fo3
    public final void a(gn3 gn3Var) {
        this.z = gn3Var;
    }

    @Override // com.aibrowser.runtime.fn3
    public final boolean b(mn3 mn3Var) {
        return this.z.q(mn3Var, null, 0);
    }

    @Override // com.aibrowser.runtime.qe3, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof n4;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // com.aibrowser.runtime.qe3
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ pe3 generateDefaultLayoutParams() {
        return i();
    }

    @Override // com.aibrowser.runtime.qe3
    /* JADX INFO: renamed from: f */
    public final pe3 generateLayoutParams(AttributeSet attributeSet) {
        return new n4(getContext(), attributeSet);
    }

    @Override // com.aibrowser.runtime.qe3
    /* JADX INFO: renamed from: g */
    public final /* bridge */ /* synthetic */ pe3 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return j(layoutParams);
    }

    @Override // com.aibrowser.runtime.qe3, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return i();
    }

    @Override // com.aibrowser.runtime.qe3, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new n4(getContext(), attributeSet);
    }

    public Menu getMenu() {
        gn3 gn3Var = this.z;
        if (gn3Var != null) {
            return gn3Var;
        }
        Context context = getContext();
        gn3 gn3Var2 = new gn3(context);
        this.z = gn3Var2;
        gn3Var2.e = new u95(this, (byte) 4);
        l4 l4Var = new l4(context);
        this.D = l4Var;
        l4Var.v = true;
        l4Var.w = true;
        l4Var.o = new zs8((byte) 14);
        this.z.b(l4Var, this.A);
        l4 l4Var2 = this.D;
        l4Var2.r = this;
        gn3 gn3Var3 = l4Var2.m;
        this.z = gn3Var3;
        return gn3Var3;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        l4 l4Var = this.D;
        k4 k4Var = l4Var.s;
        if (k4Var != null) {
            return k4Var.getDrawable();
        }
        if (l4Var.u) {
            return l4Var.t;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.B;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public final boolean k(int i) {
        boolean zA = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof m4)) {
            zA = ((m4) childAt).a();
        }
        return (i <= 0 || !(childAt2 instanceof m4)) ? zA : ((m4) childAt2).b() | zA;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        l4 l4Var = this.D;
        if (l4Var != null) {
            l4Var.i();
            if (this.D.j()) {
                this.D.h();
                this.D.l();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l4 l4Var = this.D;
        if (l4Var != null) {
            l4Var.h();
            h4 h4Var = l4Var.D;
            if (h4Var == null || !h4Var.b()) {
                return;
            }
            h4Var.i.dismiss();
        }
    }

    @Override // com.aibrowser.runtime.qe3, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int paddingLeft;
        if (!this.F) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i5 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i6 = i3 - i;
        int paddingRight = (i6 - getPaddingRight()) - getPaddingLeft();
        boolean z2 = getLayoutDirection() == 1;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                n4 n4Var = (n4) childAt.getLayoutParams();
                if (n4Var.a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (k(i9)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z2) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) n4Var).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) n4Var).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i10 = i5 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i10, width, measuredHeight + i10);
                    paddingRight -= measuredWidth;
                    i7 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) n4Var).leftMargin) + ((LinearLayout.LayoutParams) n4Var).rightMargin;
                    k(i9);
                    i8++;
                }
            }
        }
        if (childCount == 1 && i7 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i11 = (i6 / 2) - (measuredWidth2 / 2);
            int i12 = i5 - (measuredHeight2 / 2);
            childAt2.layout(i11, i12, measuredWidth2 + i11, measuredHeight2 + i12);
            return;
        }
        int i13 = i8 - (i7 ^ 1);
        int iMax = Math.max(0, i13 > 0 ? paddingRight / i13 : 0);
        if (z2) {
            int width2 = getWidth() - getPaddingRight();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt3 = getChildAt(i14);
                n4 n4Var2 = (n4) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !n4Var2.a) {
                    int i15 = width2 - ((LinearLayout.LayoutParams) n4Var2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i16 = i5 - (measuredHeight3 / 2);
                    childAt3.layout(i15 - measuredWidth3, i16, i15, measuredHeight3 + i16);
                    width2 = i15 - ((measuredWidth3 + ((LinearLayout.LayoutParams) n4Var2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt4 = getChildAt(i17);
            n4 n4Var3 = (n4) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !n4Var3.a) {
                int i18 = paddingLeft2 + ((LinearLayout.LayoutParams) n4Var3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i19 = i5 - (measuredHeight4 / 2);
                childAt4.layout(i18, i19, i18 + measuredWidth4, measuredHeight4 + i19);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) n4Var3).rightMargin + iMax + i18;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v41 */
    @Override // com.aibrowser.runtime.qe3, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        ?? r11;
        int i5;
        int i6;
        gn3 gn3Var;
        boolean z = this.F;
        boolean z2 = View.MeasureSpec.getMode(i) == 1073741824;
        this.F = z2;
        if (z != z2) {
            this.G = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.F && (gn3Var = this.z) != null && size != this.G) {
            this.G = size;
            gn3Var.p(true);
        }
        int childCount = getChildCount();
        if (!this.F || childCount <= 0) {
            for (int i7 = 0; i7 < childCount; i7++) {
                n4 n4Var = (n4) getChildAt(i7).getLayoutParams();
                ((LinearLayout.LayoutParams) n4Var).rightMargin = 0;
                ((LinearLayout.LayoutParams) n4Var).leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(i2);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -2);
        int i8 = size2 - paddingRight;
        int i9 = this.H;
        int i10 = i8 / i9;
        int i11 = i8 % i9;
        if (i10 == 0) {
            setMeasuredDimension(i8, 0);
            return;
        }
        int i12 = (i11 / i10) + i9;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i13 = 0;
        int iMax2 = 0;
        int i14 = 0;
        boolean z3 = false;
        int i15 = 0;
        long j = 0;
        while (true) {
            i3 = this.I;
            if (i14 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i14);
            int i16 = size3;
            int i17 = paddingBottom;
            if (childAt.getVisibility() == 8) {
                i5 = i12;
            } else {
                boolean z4 = childAt instanceof ActionMenuItemView;
                i13++;
                if (z4) {
                    childAt.setPadding(i3, 0, i3, 0);
                }
                n4 n4Var2 = (n4) childAt.getLayoutParams();
                n4Var2.f = false;
                n4Var2.c = 0;
                n4Var2.b = 0;
                n4Var2.d = false;
                ((LinearLayout.LayoutParams) n4Var2).leftMargin = 0;
                ((LinearLayout.LayoutParams) n4Var2).rightMargin = 0;
                n4Var2.e = z4 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i18 = n4Var2.a ? 1 : i10;
                n4 n4Var3 = (n4) childAt.getLayoutParams();
                int i19 = i10;
                i5 = i12;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i17, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z4 ? (ActionMenuItemView) childAt : null;
                boolean z5 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                boolean z6 = z5;
                if (i18 <= 0 || (z5 && i18 < 2)) {
                    i6 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i5 * i18, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i6 = measuredWidth / i5;
                    if (measuredWidth % i5 != 0) {
                        i6++;
                    }
                    if (z6 && i6 < 2) {
                        i6 = 2;
                    }
                }
                n4Var3.d = !n4Var3.a && z6;
                n4Var3.b = i6;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6 * i5, 1073741824), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i6);
                if (n4Var2.d) {
                    i15++;
                }
                if (n4Var2.a) {
                    z3 = true;
                }
                i10 = i19 - i6;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (i6 == 1) {
                    j |= (long) (1 << i14);
                }
            }
            i14++;
            size3 = i16;
            paddingBottom = i17;
            i12 = i5;
        }
        int i20 = size3;
        int i21 = i10;
        int i22 = i12;
        boolean z7 = z3 && i13 == 2;
        int i23 = i21;
        boolean z8 = false;
        while (true) {
            if (i15 <= 0 || i23 <= 0) {
                i4 = iMax;
                break;
            }
            int i24 = Integer.MAX_VALUE;
            long j2 = 0;
            int i25 = 0;
            int i26 = 0;
            while (i26 < childCount2) {
                int i27 = iMax;
                n4 n4Var4 = (n4) getChildAt(i26).getLayoutParams();
                boolean z9 = z7;
                if (n4Var4.d) {
                    int i28 = n4Var4.b;
                    if (i28 < i24) {
                        j2 = 1 << i26;
                        i24 = i28;
                        i25 = 1;
                    } else if (i28 == i24) {
                        j2 |= 1 << i26;
                        i25++;
                    }
                }
                i26++;
                z7 = z9;
                iMax = i27;
            }
            i4 = iMax;
            boolean z10 = z7;
            j |= j2;
            if (i25 > i23) {
                break;
            }
            int i29 = i24 + 1;
            int i30 = 0;
            while (i30 < childCount2) {
                View childAt2 = getChildAt(i30);
                n4 n4Var5 = (n4) childAt2.getLayoutParams();
                boolean z11 = z3;
                long j3 = 1 << i30;
                if ((j2 & j3) != 0) {
                    if (z10 && n4Var5.e) {
                        r11 = 1;
                        r11 = 1;
                        if (i23 == 1) {
                            childAt2.setPadding(i3 + i22, 0, i3, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    n4Var5.b += r11;
                    n4Var5.f = r11;
                    i23--;
                } else if (n4Var5.b == i29) {
                    j |= j3;
                }
                i30++;
                z3 = z11;
            }
            z7 = z10;
            iMax = i4;
            z8 = true;
        }
        boolean z12 = !z3 && i13 == 1;
        if (i23 > 0 && j != 0 && (i23 < i13 - 1 || z12 || iMax2 > 1)) {
            float fBitCount = Long.bitCount(j);
            if (!z12) {
                if ((j & 1) != 0 && !((n4) getChildAt(0).getLayoutParams()).e) {
                    fBitCount -= 0.5f;
                }
                int i31 = childCount2 - 1;
                if ((j & ((long) (1 << i31))) != 0 && !((n4) getChildAt(i31).getLayoutParams()).e) {
                    fBitCount -= 0.5f;
                }
            }
            int i32 = fBitCount > 0.0f ? (int) ((i23 * i22) / fBitCount) : 0;
            boolean z13 = z8;
            for (int i33 = 0; i33 < childCount2; i33++) {
                if ((j & ((long) (1 << i33))) != 0) {
                    View childAt3 = getChildAt(i33);
                    n4 n4Var6 = (n4) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        n4Var6.c = i32;
                        n4Var6.f = true;
                        if (i33 == 0 && !n4Var6.e) {
                            ((LinearLayout.LayoutParams) n4Var6).leftMargin = (-i32) / 2;
                        }
                        z13 = true;
                    } else if (n4Var6.a) {
                        n4Var6.c = i32;
                        n4Var6.f = true;
                        ((LinearLayout.LayoutParams) n4Var6).rightMargin = (-i32) / 2;
                        z13 = true;
                    } else {
                        if (i33 != 0) {
                            ((LinearLayout.LayoutParams) n4Var6).leftMargin = i32 / 2;
                        }
                        if (i33 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) n4Var6).rightMargin = i32 / 2;
                        }
                    }
                }
            }
            z8 = z13;
        }
        if (z8) {
            for (int i34 = 0; i34 < childCount2; i34++) {
                View childAt4 = getChildAt(i34);
                n4 n4Var7 = (n4) childAt4.getLayoutParams();
                if (n4Var7.f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((n4Var7.b * i22) + n4Var7.c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i8, mode != 1073741824 ? i4 : i20);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.D.A = z;
    }

    public void setOnMenuItemClickListener(o4 o4Var) {
        this.J = o4Var;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        l4 l4Var = this.D;
        k4 k4Var = l4Var.s;
        if (k4Var != null) {
            k4Var.setImageDrawable(drawable);
        } else {
            l4Var.u = true;
            l4Var.t = drawable;
        }
    }

    public void setOverflowReserved(boolean z) {
        this.C = z;
    }

    public void setPopupTheme(int i) {
        if (this.B != i) {
            this.B = i;
            if (i == 0) {
                this.A = getContext();
            } else {
                this.A = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(l4 l4Var) {
        this.D = l4Var;
        l4Var.r = this;
        this.z = l4Var.m;
    }

    @Override // com.aibrowser.runtime.qe3, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return j(layoutParams);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }
}
