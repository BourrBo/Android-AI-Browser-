package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aibrowser.runtime.a88;
import com.aibrowser.runtime.fo3;
import com.aibrowser.runtime.gn3;
import com.aibrowser.runtime.h4;
import com.aibrowser.runtime.i;
import com.aibrowser.runtime.jy4;
import com.aibrowser.runtime.l4;
import com.aibrowser.runtime.lw;
import com.aibrowser.runtime.p4;
import com.aibrowser.runtime.rs6;
import com.aibrowser.runtime.xr6;
import com.aibrowser.runtime.y3;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class ActionBarContextView extends ViewGroup {
    public final int A;
    public final int B;
    public boolean C;
    public final int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public final i k;
    public final Context l;
    public ActionMenuView m;
    public l4 n;
    public int o;
    public rs6 p;
    public boolean q;
    public boolean r;
    public CharSequence s;
    public CharSequence t;
    public View u;
    public View v;
    public View w;
    public LinearLayout x;
    public TextView y;
    public TextView z;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        int resourceId;
        super(context, attributeSet, R.attr.actionModeStyle);
        this.k = new i(this);
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.l = context;
        } else {
            this.l = new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, jy4.d, R.attr.actionModeStyle, 0);
        setBackground((!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(0) : a88.a(context, resourceId));
        this.A = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.B = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.o = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        this.D = typedArrayObtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
        this.H = getPaddingLeft();
        this.I = getPaddingTop();
        this.J = getPaddingRight();
        this.K = getPaddingBottom();
    }

    public static int f(View view, int i, int i2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, i - view.getMeasuredWidth());
    }

    public static int h(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = ((i3 - measuredHeight) / 2) + i2;
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    public final void c(p4 p4Var) {
        View view = this.u;
        byte b = 0;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.D, (ViewGroup) this, false);
            this.u = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.u);
        }
        View viewFindViewById = this.u.findViewById(R.id.action_mode_close_button);
        this.v = viewFindViewById;
        viewFindViewById.setOnClickListener(new y3(p4Var, b));
        gn3 gn3VarE = p4Var.e();
        l4 l4Var = this.n;
        if (l4Var != null) {
            l4Var.h();
            h4 h4Var = l4Var.D;
            if (h4Var != null && h4Var.b()) {
                h4Var.i.dismiss();
            }
        }
        l4 l4Var2 = new l4(getContext());
        this.n = l4Var2;
        l4Var2.v = true;
        l4Var2.w = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        gn3VarE.b(this.n, this.l);
        l4 l4Var3 = this.n;
        fo3 fo3Var = l4Var3.r;
        if (fo3Var == null) {
            fo3 fo3Var2 = (fo3) l4Var3.n.inflate(l4Var3.p, (ViewGroup) this, false);
            l4Var3.r = fo3Var2;
            fo3Var2.a(l4Var3.m);
            l4Var3.i();
        }
        fo3 fo3Var3 = l4Var3.r;
        if (fo3Var != fo3Var3) {
            ((ActionMenuView) fo3Var3).setPresenter(l4Var3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) fo3Var3;
        this.m = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.m, layoutParams);
    }

    public final void d() {
        if (this.x == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.x = linearLayout;
            this.y = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.z = (TextView) this.x.findViewById(R.id.action_bar_subtitle);
            int i = this.A;
            if (i != 0) {
                this.y.setTextAppearance(getContext(), i);
            }
            int i2 = this.B;
            if (i2 != 0) {
                this.z.setTextAppearance(getContext(), i2);
            }
        }
        this.y.setText(this.s);
        this.z.setText(this.t);
        boolean zIsEmpty = TextUtils.isEmpty(this.s);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.t);
        this.z.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.x.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.x.getParent() == null) {
            addView(this.x);
        }
    }

    public final void e() {
        removeAllViews();
        this.w = null;
        this.m = null;
        this.n = null;
        View view = this.v;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public final void g(Configuration configuration) {
        int i;
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, jy4.a, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        l4 l4Var = this.n;
        if (l4Var != null) {
            Configuration configuration2 = l4Var.l.getResources().getConfiguration();
            int i2 = configuration2.screenWidthDp;
            int i3 = configuration2.screenHeightDp;
            if (configuration2.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
                i = 5;
            } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
                i = 4;
            } else {
                i = i2 >= 360 ? 3 : 2;
            }
            l4Var.z = i;
            gn3 gn3Var = l4Var.m;
            if (gn3Var != null) {
                gn3Var.p(true);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.p != null ? this.k.b : getVisibility();
    }

    public int getContentHeight() {
        return this.o;
    }

    public CharSequence getSubtitle() {
        return this.t;
    }

    public CharSequence getTitle() {
        return this.s;
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i) {
        if (i != getVisibility()) {
            rs6 rs6Var = this.p;
            if (rs6Var != null) {
                rs6Var.b();
            }
            super.setVisibility(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final rs6 j(long j, int i) {
        rs6 rs6Var = this.p;
        if (rs6Var != null) {
            rs6Var.b();
        }
        i iVar = this.k;
        if (i != 0) {
            rs6 rs6VarA = xr6.a(this);
            rs6VarA.a(0.0f);
            rs6VarA.c(j);
            iVar.c.p = rs6VarA;
            iVar.b = i;
            rs6VarA.d(iVar);
            return rs6VarA;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        rs6 rs6VarA2 = xr6.a(this);
        rs6VarA2.a(1.0f);
        rs6VarA2.c(j);
        iVar.c.p = rs6VarA2;
        iVar.b = i;
        rs6VarA2.d(iVar);
        return rs6VarA2;
    }

    public final void k() {
        super.setPadding(this.E + this.H, this.F + this.I, this.G + this.J, this.K);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        g(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, jy4.d, R.attr.actionModeStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(3, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l4 l4Var = this.n;
        if (l4Var != null) {
            l4Var.h();
            h4 h4Var = this.n.D;
            if (h4Var == null || !h4Var.b()) {
                return;
            }
            h4Var.i.dismiss();
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.r = false;
        }
        if (!this.r) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.r = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.r = false;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2 = getLayoutDirection() == 1;
        int paddingRight = z2 ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.u;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.u.getLayoutParams();
            int i5 = z2 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i6 = z2 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i7 = z2 ? paddingRight - i5 : paddingRight + i5;
            int iH = h(this.u, i7, paddingTop, paddingTop2, z2) + i7;
            paddingRight = z2 ? iH - i6 : iH + i6;
        }
        LinearLayout linearLayout = this.x;
        if (linearLayout != null && this.w == null && linearLayout.getVisibility() != 8) {
            paddingRight += h(this.x, paddingRight, paddingTop, paddingTop2, z2);
        }
        View view2 = this.w;
        if (view2 != null) {
            h(view2, paddingRight, paddingTop, paddingTop2, z2);
        }
        int paddingLeft = z2 ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        ActionMenuView actionMenuView = this.m;
        if (actionMenuView != null) {
            h(actionMenuView, paddingLeft, paddingTop, paddingTop2, !z2);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            lw.r(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
            return;
        }
        if (View.MeasureSpec.getMode(i2) == 0) {
            lw.r(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i3 = this.o;
        int size2 = i3 > 0 ? i3 + this.F : View.MeasureSpec.getSize(i2);
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.u;
        if (view != null) {
            int iF = f(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.u.getLayoutParams();
            paddingLeft = iF - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.m;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = f(this.m, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.x;
        if (linearLayout != null && this.w == null) {
            if (this.C) {
                this.x.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.x.getMeasuredWidth();
                boolean z = measuredWidth <= paddingLeft;
                if (z) {
                    paddingLeft -= measuredWidth;
                }
                this.x.setVisibility(z ? 0 : 8);
            } else {
                paddingLeft = f(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.w;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i4 = layoutParams.width;
            int i5 = i4 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i4 >= 0) {
                paddingLeft = Math.min(i4, paddingLeft);
            }
            int i6 = layoutParams.height;
            int i7 = i6 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i6 >= 0) {
                iMin = Math.min(i6, iMin);
            }
            this.w.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i5), View.MeasureSpec.makeMeasureSpec(iMin, i7));
        }
        if (this.o > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            int measuredHeight = getChildAt(i9).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i8) {
                i8 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i8);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.q = false;
        }
        if (!this.q) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.q = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.q = false;
        return true;
    }

    public void setContentHeight(int i) {
        this.o = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.w;
        if (view2 != null) {
            removeView(view2);
        }
        this.w = view;
        if (view != null && (linearLayout = this.x) != null) {
            removeView(linearLayout);
            this.x = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.H = i;
        this.I = i2;
        this.J = i3;
        this.K = i4;
        k();
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i, int i2, int i3, int i4) {
        if (getLayoutDirection() != 1) {
            this.H = i;
            this.J = i3;
        } else {
            this.H = i3;
            this.J = i;
        }
        this.I = i2;
        this.K = i4;
        k();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.t = charSequence;
        d();
    }

    public void setTitle(CharSequence charSequence) {
        this.s = charSequence;
        d();
        xr6.f(this, charSequence);
    }

    public void setTitleOptional(boolean z) {
        if (z != this.C) {
            requestLayout();
        }
        this.C = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }
}
