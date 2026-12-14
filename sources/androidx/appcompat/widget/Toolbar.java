package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedDispatcher;
import com.aibrowser.runtime.a88;
import com.aibrowser.runtime.cq;
import com.aibrowser.runtime.cr;
import com.aibrowser.runtime.d26;
import com.aibrowser.runtime.dq;
import com.aibrowser.runtime.fr2;
import com.aibrowser.runtime.g3;
import com.aibrowser.runtime.gn3;
import com.aibrowser.runtime.jy4;
import com.aibrowser.runtime.kr;
import com.aibrowser.runtime.l4;
import com.aibrowser.runtime.ln3;
import com.aibrowser.runtime.lo;
import com.aibrowser.runtime.mc;
import com.aibrowser.runtime.mn3;
import com.aibrowser.runtime.na5;
import com.aibrowser.runtime.ne6;
import com.aibrowser.runtime.oe6;
import com.aibrowser.runtime.os5;
import com.aibrowser.runtime.pe6;
import com.aibrowser.runtime.qe6;
import com.aibrowser.runtime.re6;
import com.aibrowser.runtime.t62;
import com.aibrowser.runtime.ur6;
import com.aibrowser.runtime.v91;
import com.aibrowser.runtime.we6;
import com.aibrowser.runtime.xr6;
import com.aibrowser.runtime.y3;
import com.aibrowser.runtime.ye6;
import com.google.ai.edge.litertlm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class Toolbar extends ViewGroup {
    public int A;
    public int B;
    public int C;
    public na5 D;
    public int E;
    public int F;
    public final int G;
    public CharSequence H;
    public CharSequence I;
    public ColorStateList J;
    public ColorStateList K;
    public boolean L;
    public boolean M;
    public final ArrayList N;
    public final ArrayList O;
    public final int[] P;
    public final kr Q;
    public ArrayList R;
    public final ln3 S;
    public ye6 T;
    public l4 U;
    public oe6 V;
    public boolean W;
    public lo a0;
    public OnBackInvokedDispatcher b0;
    public boolean c0;
    public final mc d0;
    public ActionMenuView k;
    public cr l;
    public cr m;
    public cq n;
    public dq o;
    public final Drawable p;
    public final CharSequence q;
    public cq r;
    public View s;
    public Context t;
    public int u;
    public int v;
    public int w;
    public final int x;
    public final int y;
    public int z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.G = 8388627;
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new int[2];
        this.Q = new kr(new ne6(this, (byte) 1));
        this.R = new ArrayList();
        this.S = new ln3((Object) this, (byte) 15);
        this.d0 = new mc((Object) this, (byte) 11);
        Context context2 = getContext();
        int[] iArr = jy4.w;
        os5 os5VarJ = os5.j(context2, attributeSet, iArr, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) os5VarJ.b;
        WeakHashMap weakHashMap = xr6.a;
        ur6.b(this, context, iArr, attributeSet, typedArray, R.attr.toolbarStyle, 0);
        TypedArray typedArray2 = (TypedArray) os5VarJ.b;
        this.v = typedArray2.getResourceId(28, 0);
        this.w = typedArray2.getResourceId(19, 0);
        this.G = typedArray2.getInteger(0, 8388627);
        this.x = typedArray2.getInteger(2, 48);
        int dimensionPixelOffset = typedArray2.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray2.hasValue(27) ? typedArray2.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.C = dimensionPixelOffset;
        this.B = dimensionPixelOffset;
        this.A = dimensionPixelOffset;
        this.z = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray2.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.z = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray2.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.A = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray2.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.B = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray2.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.C = dimensionPixelOffset5;
        }
        this.y = typedArray2.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray2.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray2.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray2.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray2.getDimensionPixelSize(8, 0);
        d();
        na5 na5Var = this.D;
        na5Var.h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            na5Var.e = dimensionPixelSize;
            na5Var.a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            na5Var.f = dimensionPixelSize2;
            na5Var.b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            na5Var.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.E = typedArray2.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.F = typedArray2.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.p = os5VarJ.d(4);
        this.q = typedArray2.getText(3);
        CharSequence text = typedArray2.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray2.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.t = getContext();
        setPopupTheme(typedArray2.getResourceId(17, 0));
        Drawable drawableD = os5VarJ.d(16);
        if (drawableD != null) {
            setNavigationIcon(drawableD);
        }
        CharSequence text3 = typedArray2.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableD2 = os5VarJ.d(11);
        if (drawableD2 != null) {
            setLogo(drawableD2);
        }
        CharSequence text4 = typedArray2.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray2.hasValue(29)) {
            setTitleTextColor(os5VarJ.c(29));
        }
        if (typedArray2.hasValue(20)) {
            setSubtitleTextColor(os5VarJ.c(20));
        }
        if (typedArray2.hasValue(14)) {
            getMenuInflater().inflate(typedArray2.getResourceId(14, 0), getMenu());
        }
        os5VarJ.l();
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new d26(getContext());
    }

    public static pe6 h() {
        pe6 pe6Var = new pe6(-2, -2);
        pe6Var.b = (byte) 0;
        pe6Var.a = 8388627;
        return pe6Var;
    }

    public static pe6 i(ViewGroup.LayoutParams layoutParams) {
        boolean z = layoutParams instanceof pe6;
        if (z) {
            pe6 pe6Var = (pe6) layoutParams;
            pe6 pe6Var2 = new pe6(pe6Var);
            pe6Var2.b = (byte) 0;
            pe6Var2.b = pe6Var.b;
            return pe6Var2;
        }
        if (z) {
            pe6 pe6Var3 = new pe6((pe6) layoutParams);
            pe6Var3.b = (byte) 0;
            return pe6Var3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            pe6 pe6Var4 = new pe6(layoutParams);
            pe6Var4.b = (byte) 0;
            return pe6Var4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        pe6 pe6Var5 = new pe6(marginLayoutParams);
        pe6Var5.b = (byte) 0;
        ((ViewGroup.MarginLayoutParams) pe6Var5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) pe6Var5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) pe6Var5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) pe6Var5).bottomMargin = marginLayoutParams.bottomMargin;
        return pe6Var5;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i, ArrayList arrayList) {
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                pe6 pe6Var = (pe6) childAt.getLayoutParams();
                if (pe6Var.b == 0 && s(childAt)) {
                    int i3 = pe6Var.a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            View childAt2 = getChildAt(i4);
            pe6 pe6Var2 = (pe6) childAt2.getLayoutParams();
            if (pe6Var2.b == 0 && s(childAt2)) {
                int i5 = pe6Var2.a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i5, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z) {
        pe6 pe6VarI;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            pe6VarI = h();
        } else {
            pe6VarI = !checkLayoutParams(layoutParams) ? i(layoutParams) : (pe6) layoutParams;
        }
        pe6VarI.b = (byte) 1;
        if (!z || this.s == null) {
            addView(view, pe6VarI);
        } else {
            view.setLayoutParams(pe6VarI);
            this.O.add(view);
        }
    }

    public final void c() {
        if (this.r == null) {
            cq cqVar = new cq(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.r = cqVar;
            cqVar.setImageDrawable(this.p);
            this.r.setContentDescription(this.q);
            pe6 pe6VarH = h();
            pe6VarH.a = (this.x & 112) | 8388611;
            pe6VarH.b = (byte) 2;
            this.r.setLayoutParams(pe6VarH);
            this.r.setOnClickListener(new y3(this, (byte) 2));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof pe6);
    }

    public final void d() {
        if (this.D == null) {
            na5 na5Var = new na5();
            na5Var.a = 0;
            na5Var.b = 0;
            na5Var.c = Integer.MIN_VALUE;
            na5Var.d = Integer.MIN_VALUE;
            na5Var.e = 0;
            na5Var.f = 0;
            na5Var.g = false;
            na5Var.h = false;
            this.D = na5Var;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.k;
        if (actionMenuView.z == null) {
            gn3 gn3Var = (gn3) actionMenuView.getMenu();
            if (this.V == null) {
                this.V = new oe6(this);
            }
            this.k.setExpandedActionViewsExclusive(true);
            gn3Var.b(this.V, this.t);
            t();
        }
    }

    public final void f() {
        if (this.k == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.k = actionMenuView;
            actionMenuView.setPopupTheme(this.u);
            this.k.setOnMenuItemClickListener(this.S);
            ActionMenuView actionMenuView2 = this.k;
            fr2 fr2Var = new fr2((Object) this, (byte) 25);
            actionMenuView2.getClass();
            actionMenuView2.E = fr2Var;
            pe6 pe6VarH = h();
            pe6VarH.a = (this.x & 112) | 8388613;
            this.k.setLayoutParams(pe6VarH);
            b(this.k, false);
        }
    }

    public final void g() {
        if (this.n == null) {
            this.n = new cq(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            pe6 pe6VarH = h();
            pe6VarH.a = (this.x & 112) | 8388611;
            this.n.setLayoutParams(pe6VarH);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        pe6 pe6Var = new pe6(context, attributeSet);
        pe6Var.a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, jy4.b);
        pe6Var.a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        pe6Var.b = (byte) 0;
        return pe6Var;
    }

    public CharSequence getCollapseContentDescription() {
        cq cqVar = this.r;
        if (cqVar != null) {
            return cqVar.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        cq cqVar = this.r;
        if (cqVar != null) {
            return cqVar.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        na5 na5Var = this.D;
        if (na5Var != null) {
            return na5Var.g ? na5Var.a : na5Var.b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.F;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        na5 na5Var = this.D;
        if (na5Var != null) {
            return na5Var.a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        na5 na5Var = this.D;
        if (na5Var != null) {
            return na5Var.b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        na5 na5Var = this.D;
        if (na5Var != null) {
            return na5Var.g ? na5Var.b : na5Var.a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.E;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        gn3 gn3Var;
        ActionMenuView actionMenuView = this.k;
        return (actionMenuView == null || (gn3Var = actionMenuView.z) == null || !gn3Var.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.F, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.E, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        dq dqVar = this.o;
        if (dqVar != null) {
            return dqVar.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        dq dqVar = this.o;
        if (dqVar != null) {
            return dqVar.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.k.getMenu();
    }

    public View getNavButtonView() {
        return this.n;
    }

    public CharSequence getNavigationContentDescription() {
        cq cqVar = this.n;
        if (cqVar != null) {
            return cqVar.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        cq cqVar = this.n;
        if (cqVar != null) {
            return cqVar.getDrawable();
        }
        return null;
    }

    public l4 getOuterActionMenuPresenter() {
        return this.U;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.k.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.t;
    }

    public int getPopupTheme() {
        return this.u;
    }

    public CharSequence getSubtitle() {
        return this.I;
    }

    public final TextView getSubtitleTextView() {
        return this.m;
    }

    public CharSequence getTitle() {
        return this.H;
    }

    public int getTitleMarginBottom() {
        return this.C;
    }

    public int getTitleMarginEnd() {
        return this.A;
    }

    public int getTitleMarginStart() {
        return this.z;
    }

    public int getTitleMarginTop() {
        return this.B;
    }

    public final TextView getTitleTextView() {
        return this.l;
    }

    public v91 getWrapper() {
        Drawable drawable;
        ye6 ye6Var = this.T;
        if (ye6Var == null) {
            ye6Var = new ye6();
            ye6Var.n = 0;
            ye6Var.a = this;
            ye6Var.h = getTitle();
            ye6Var.i = getSubtitle();
            ye6Var.g = ye6Var.h != null;
            ye6Var.f = getNavigationIcon();
            os5 os5VarJ = os5.j(getContext(), null, jy4.a, R.attr.actionBarStyle);
            TypedArray typedArray = (TypedArray) os5VarJ.b;
            ye6Var.o = os5VarJ.d(15);
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                ye6Var.g = true;
                ye6Var.h = text;
                if ((ye6Var.b & 8) != 0) {
                    setTitle(text);
                    if (ye6Var.g) {
                        xr6.f(getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                ye6Var.i = text2;
                if ((ye6Var.b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable drawableD = os5VarJ.d(20);
            if (drawableD != null) {
                ye6Var.e = drawableD;
                ye6Var.c();
            }
            Drawable drawableD2 = os5VarJ.d(17);
            if (drawableD2 != null) {
                ye6Var.d = drawableD2;
                ye6Var.c();
            }
            if (ye6Var.f == null && (drawable = ye6Var.o) != null) {
                ye6Var.f = drawable;
                if ((ye6Var.b & 4) != 0) {
                    setNavigationIcon(drawable);
                } else {
                    setNavigationIcon((Drawable) null);
                }
            }
            ye6Var.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = ye6Var.c;
                if (view != null && (ye6Var.b & 16) != 0) {
                    removeView(view);
                }
                ye6Var.c = viewInflate;
                if (viewInflate != null && (ye6Var.b & 16) != 0) {
                    addView(viewInflate);
                }
                ye6Var.a(ye6Var.b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                d();
                this.D.a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.v = resourceId2;
                cr crVar = this.l;
                if (crVar != null) {
                    crVar.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.w = resourceId3;
                cr crVar2 = this.m;
                if (crVar2 != null) {
                    crVar2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            os5VarJ.l();
            if (R.string.abc_action_bar_up_description != ye6Var.n) {
                ye6Var.n = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i = ye6Var.n;
                    ye6Var.j = i != 0 ? getContext().getString(i) : null;
                    ye6Var.b();
                }
            }
            ye6Var.j = getNavigationContentDescription();
            setNavigationOnClickListener(new we6(ye6Var));
            this.T = ye6Var;
        }
        return ye6Var;
    }

    public final int j(View view, int i) {
        pe6 pe6Var = (pe6) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = pe6Var.a & 112;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.G & 112;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) pe6Var).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i4 = ((ViewGroup.MarginLayoutParams) pe6Var).topMargin;
        if (iMax < i4) {
            iMax = i4;
        } else {
            int i5 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i6 = ((ViewGroup.MarginLayoutParams) pe6Var).bottomMargin;
            if (i5 < i6) {
                iMax = Math.max(0, iMax - (i6 - i5));
            }
        }
        return paddingTop + iMax;
    }

    public final void m() {
        Iterator it = this.R.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator it2 = ((CopyOnWriteArrayList) this.Q.n).iterator();
        while (it2.hasNext()) {
            ((t62) it2.next()).a.l();
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.R = currentMenuItems2;
    }

    public final boolean n(View view) {
        return view.getParent() == this || this.O.contains(view);
    }

    public final int o(View view, int i, int i2, int[] iArr) {
        pe6 pe6Var = (pe6) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) pe6Var).leftMargin - iArr[0];
        int iMax = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iJ, iMax + measuredWidth, view.getMeasuredHeight() + iJ);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) pe6Var).rightMargin + iMax;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.d0);
        t();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.M = false;
        }
        if (!this.M) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.M = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.M = false;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x024b  */
    /* JADX WARN: Code duplicated, block: B:102:0x024e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0270  */
    /* JADX WARN: Code duplicated, block: B:105:0x0273  */
    /* JADX WARN: Code duplicated, block: B:108:0x0285 A[LOOP:0: B:107:0x0283->B:108:0x0285, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x029d A[LOOP:1: B:110:0x029b->B:111:0x029d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x02bd A[LOOP:2: B:113:0x02bb->B:114:0x02bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x0303 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0305  */
    /* JADX WARN: Code duplicated, block: B:120:0x0309  */
    /* JADX WARN: Code duplicated, block: B:123:0x0310 A[LOOP:3: B:122:0x030e->B:123:0x0310, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:48:0x0115  */
    /* JADX WARN: Code duplicated, block: B:51:0x011b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x011d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0120  */
    /* JADX WARN: Code duplicated, block: B:55:0x0124  */
    /* JADX WARN: Code duplicated, block: B:56:0x0127  */
    /* JADX WARN: Code duplicated, block: B:59:0x0139  */
    /* JADX WARN: Code duplicated, block: B:61:0x0141 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:68:0x015a  */
    /* JADX WARN: Code duplicated, block: B:70:0x015e  */
    /* JADX WARN: Code duplicated, block: B:72:0x016f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0171  */
    /* JADX WARN: Code duplicated, block: B:75:0x017d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0189  */
    /* JADX WARN: Code duplicated, block: B:78:0x0193  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:88:0x01df  */
    /* JADX WARN: Code duplicated, block: B:89:0x0203  */
    /* JADX WARN: Code duplicated, block: B:91:0x0206  */
    /* JADX WARN: Code duplicated, block: B:93:0x020e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0210  */
    /* JADX WARN: Code duplicated, block: B:96:0x0214  */
    /* JADX WARN: Code duplicated, block: B:99:0x0228  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iO;
        int iP;
        int iMax;
        int iMin;
        boolean zS;
        boolean zS2;
        int measuredHeight;
        cr crVar;
        cr crVar2;
        pe6 pe6Var;
        pe6 pe6Var2;
        int i5;
        boolean z2;
        int i6;
        int i7;
        int paddingTop;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iMax2;
        int i14;
        int i15;
        int i16;
        int i17;
        ArrayList arrayList;
        int size;
        int iO2;
        int i18;
        int size2;
        int i19;
        int i20;
        int size3;
        int i21;
        int i22;
        int measuredWidth;
        int i23;
        int i24;
        int i25;
        int size4;
        dq dqVar;
        View view;
        ActionMenuView actionMenuView;
        cq cqVar;
        boolean z3 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i26 = width - paddingRight;
        int[] iArr = this.P;
        iArr[1] = 0;
        iArr[0] = 0;
        WeakHashMap weakHashMap = xr6.a;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i4 - i2) : 0;
        if (s(this.n)) {
            cq cqVar2 = this.n;
            if (z3) {
                iP = p(cqVar2, i26, iMin2, iArr);
                iO = paddingLeft;
            } else {
                iO = o(cqVar2, paddingLeft, iMin2, iArr);
            }
            if (s(this.r)) {
                cqVar = this.r;
                if (z3) {
                    iP = p(cqVar, iP, iMin2, iArr);
                } else {
                    iO = o(cqVar, iO, iMin2, iArr);
                }
            }
            if (s(this.k)) {
                actionMenuView = this.k;
                if (z3) {
                    iO = o(actionMenuView, iO, iMin2, iArr);
                } else {
                    iP = p(actionMenuView, iP, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iO);
            iArr[1] = Math.max(0, currentContentInsetRight - (i26 - iP));
            iMax = Math.max(iO, currentContentInsetLeft);
            iMin = Math.min(iP, i26 - currentContentInsetRight);
            if (s(this.s)) {
                view = this.s;
                if (z3) {
                    iMin = p(view, iMin, iMin2, iArr);
                } else {
                    iMax = o(view, iMax, iMin2, iArr);
                }
            }
            if (s(this.o)) {
                dqVar = this.o;
                if (z3) {
                    iMin = p(dqVar, iMin, iMin2, iArr);
                } else {
                    iMax = o(dqVar, iMax, iMin2, iArr);
                }
            }
            zS = s(this.l);
            zS2 = s(this.m);
            if (zS) {
                pe6 pe6Var3 = (pe6) this.l.getLayoutParams();
                measuredHeight = this.l.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) pe6Var3).topMargin + ((ViewGroup.MarginLayoutParams) pe6Var3).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (zS2) {
                pe6 pe6Var4 = (pe6) this.m.getLayoutParams();
                measuredHeight = this.m.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) pe6Var4).topMargin + ((ViewGroup.MarginLayoutParams) pe6Var4).bottomMargin + measuredHeight;
            }
            if (zS || zS2) {
                if (zS) {
                    crVar = this.l;
                } else {
                    crVar = this.m;
                }
                if (zS2) {
                    crVar2 = this.m;
                } else {
                    crVar2 = this.l;
                }
                pe6Var = (pe6) crVar.getLayoutParams();
                pe6Var2 = (pe6) crVar2.getLayoutParams();
                i5 = measuredHeight;
                z2 = (!zS && this.l.getMeasuredWidth() > 0) || (zS2 && this.m.getMeasuredWidth() > 0);
                i6 = this.G & 112;
                i7 = iMax;
                if (i6 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) pe6Var).topMargin + this.B;
                } else if (i6 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                    i14 = ((ViewGroup.MarginLayoutParams) pe6Var).topMargin + this.B;
                    if (iMax2 < i14) {
                        iMax2 = i14;
                    } else {
                        i15 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                        i16 = ((ViewGroup.MarginLayoutParams) pe6Var).bottomMargin;
                        i17 = this.C;
                        if (i15 < i16 + i17) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) pe6Var2).bottomMargin + i17) - i15));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) pe6Var2).bottomMargin) - this.C) - i5;
                }
                if (z3) {
                    if (z2) {
                        i11 = this.z;
                    } else {
                        i11 = 0;
                    }
                    int i27 = i11 - iArr[1];
                    iMin -= Math.max(0, i27);
                    iArr[1] = Math.max(0, -i27);
                    if (zS) {
                        pe6 pe6Var5 = (pe6) this.l.getLayoutParams();
                        int measuredWidth2 = iMin - this.l.getMeasuredWidth();
                        int measuredHeight2 = this.l.getMeasuredHeight() + paddingTop;
                        this.l.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i12 = measuredWidth2 - this.A;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) pe6Var5).bottomMargin;
                    } else {
                        i12 = iMin;
                    }
                    if (zS2) {
                        int i28 = paddingTop + ((ViewGroup.MarginLayoutParams) ((pe6) this.m.getLayoutParams())).topMargin;
                        this.m.layout(iMin - this.m.getMeasuredWidth(), i28, iMin, this.m.getMeasuredHeight() + i28);
                        i13 = iMin - this.A;
                    } else {
                        i13 = iMin;
                    }
                    if (z2) {
                        iMin = Math.min(i12, i13);
                    }
                    iMax = i7;
                } else {
                    if (z2) {
                        i8 = this.z;
                    } else {
                        i8 = 0;
                    }
                    int i29 = i8 - iArr[0];
                    iMax = Math.max(0, i29) + i7;
                    iArr[0] = Math.max(0, -i29);
                    if (zS) {
                        pe6 pe6Var6 = (pe6) this.l.getLayoutParams();
                        int measuredWidth3 = this.l.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.l.getMeasuredHeight() + paddingTop;
                        this.l.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                        i9 = measuredWidth3 + this.A;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) pe6Var6).bottomMargin;
                    } else {
                        i9 = iMax;
                    }
                    if (zS2) {
                        int i30 = paddingTop + ((ViewGroup.MarginLayoutParams) ((pe6) this.m.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.m.getMeasuredWidth() + iMax;
                        this.m.layout(iMax, i30, measuredWidth4, this.m.getMeasuredHeight() + i30);
                        i10 = measuredWidth4 + this.A;
                    } else {
                        i10 = iMax;
                    }
                    if (z2) {
                        iMax = Math.max(i9, i10);
                    }
                }
            }
            arrayList = this.N;
            a(3, arrayList);
            size = arrayList.size();
            iO2 = iMax;
            for (i18 = 0; i18 < size; i18++) {
                iO2 = o((View) arrayList.get(i18), iO2, iMin2, iArr);
            }
            a(5, arrayList);
            size2 = arrayList.size();
            for (i19 = 0; i19 < size2; i19++) {
                iMin = p((View) arrayList.get(i19), iMin, iMin2, iArr);
            }
            a(1, arrayList);
            int i31 = iArr[0];
            i20 = iArr[1];
            size3 = arrayList.size();
            i21 = i31;
            i22 = 0;
            measuredWidth = 0;
            while (i22 < size3) {
                View view2 = (View) arrayList.get(i22);
                pe6 pe6Var7 = (pe6) view2.getLayoutParams();
                int i32 = i20;
                int i33 = ((ViewGroup.MarginLayoutParams) pe6Var7).leftMargin - i21;
                int i34 = ((ViewGroup.MarginLayoutParams) pe6Var7).rightMargin - i32;
                int iMax3 = Math.max(0, i33);
                int iMax4 = Math.max(0, i34);
                int iMax5 = Math.max(0, -i33);
                int iMax6 = Math.max(0, -i34);
                measuredWidth += view2.getMeasuredWidth() + iMax3 + iMax4;
                i22++;
                i21 = iMax5;
                i20 = iMax6;
            }
            i24 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i25 = measuredWidth + i24;
            if (i24 >= iO2) {
                if (i25 > iMin) {
                    iO2 = i24 - (i25 - iMin);
                } else {
                    iO2 = i24;
                }
            }
            size4 = arrayList.size();
            for (i23 = 0; i23 < size4; i23++) {
                iO2 = o((View) arrayList.get(i23), iO2, iMin2, iArr);
            }
            arrayList.clear();
        }
        iO = paddingLeft;
        iP = i26;
        if (s(this.r)) {
            cqVar = this.r;
            if (z3) {
                iP = p(cqVar, iP, iMin2, iArr);
            } else {
                iO = o(cqVar, iO, iMin2, iArr);
            }
        }
        if (s(this.k)) {
            actionMenuView = this.k;
            if (z3) {
                iO = o(actionMenuView, iO, iMin2, iArr);
            } else {
                iP = p(actionMenuView, iP, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iO);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i26 - iP));
        iMax = Math.max(iO, currentContentInsetLeft2);
        iMin = Math.min(iP, i26 - currentContentInsetRight2);
        if (s(this.s)) {
            view = this.s;
            if (z3) {
                iMin = p(view, iMin, iMin2, iArr);
            } else {
                iMax = o(view, iMax, iMin2, iArr);
            }
        }
        if (s(this.o)) {
            dqVar = this.o;
            if (z3) {
                iMin = p(dqVar, iMin, iMin2, iArr);
            } else {
                iMax = o(dqVar, iMax, iMin2, iArr);
            }
        }
        zS = s(this.l);
        zS2 = s(this.m);
        if (zS) {
            pe6 pe6Var8 = (pe6) this.l.getLayoutParams();
            measuredHeight = this.l.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) pe6Var8).topMargin + ((ViewGroup.MarginLayoutParams) pe6Var8).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (zS2) {
            pe6 pe6Var9 = (pe6) this.m.getLayoutParams();
            measuredHeight = this.m.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) pe6Var9).topMargin + ((ViewGroup.MarginLayoutParams) pe6Var9).bottomMargin + measuredHeight;
        }
        if (zS) {
            if (zS) {
                crVar = this.l;
            } else {
                crVar = this.m;
            }
            if (zS2) {
                crVar2 = this.m;
            } else {
                crVar2 = this.l;
            }
            pe6Var = (pe6) crVar.getLayoutParams();
            pe6Var2 = (pe6) crVar2.getLayoutParams();
            i5 = measuredHeight;
            if (zS) {
            }
            i6 = this.G & 112;
            i7 = iMax;
            if (i6 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) pe6Var).topMargin + this.B;
            } else if (i6 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                i14 = ((ViewGroup.MarginLayoutParams) pe6Var).topMargin + this.B;
                if (iMax2 < i14) {
                    iMax2 = i14;
                } else {
                    i15 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                    i16 = ((ViewGroup.MarginLayoutParams) pe6Var).bottomMargin;
                    i17 = this.C;
                    if (i15 < i16 + i17) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) pe6Var2).bottomMargin + i17) - i15));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) pe6Var2).bottomMargin) - this.C) - i5;
            }
            if (z3) {
                if (z2) {
                    i11 = this.z;
                } else {
                    i11 = 0;
                }
                int i210 = i11 - iArr[1];
                iMin -= Math.max(0, i210);
                iArr[1] = Math.max(0, -i210);
                if (zS) {
                    pe6 pe6Var10 = (pe6) this.l.getLayoutParams();
                    int measuredWidth5 = iMin - this.l.getMeasuredWidth();
                    int measuredHeight4 = this.l.getMeasuredHeight() + paddingTop;
                    this.l.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i12 = measuredWidth5 - this.A;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) pe6Var10).bottomMargin;
                } else {
                    i12 = iMin;
                }
                if (zS2) {
                    int i211 = paddingTop + ((ViewGroup.MarginLayoutParams) ((pe6) this.m.getLayoutParams())).topMargin;
                    this.m.layout(iMin - this.m.getMeasuredWidth(), i211, iMin, this.m.getMeasuredHeight() + i211);
                    i13 = iMin - this.A;
                } else {
                    i13 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i12, i13);
                }
                iMax = i7;
            } else {
                if (z2) {
                    i8 = this.z;
                } else {
                    i8 = 0;
                }
                int i212 = i8 - iArr[0];
                iMax = Math.max(0, i212) + i7;
                iArr[0] = Math.max(0, -i212);
                if (zS) {
                    pe6 pe6Var11 = (pe6) this.l.getLayoutParams();
                    int measuredWidth6 = this.l.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.l.getMeasuredHeight() + paddingTop;
                    this.l.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                    i9 = measuredWidth6 + this.A;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) pe6Var11).bottomMargin;
                } else {
                    i9 = iMax;
                }
                if (zS2) {
                    int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((pe6) this.m.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.m.getMeasuredWidth() + iMax;
                    this.m.layout(iMax, i35, measuredWidth7, this.m.getMeasuredHeight() + i35);
                    i10 = measuredWidth7 + this.A;
                } else {
                    i10 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i9, i10);
                }
            }
        } else {
            if (zS) {
                crVar = this.l;
            } else {
                crVar = this.m;
            }
            if (zS2) {
                crVar2 = this.m;
            } else {
                crVar2 = this.l;
            }
            pe6Var = (pe6) crVar.getLayoutParams();
            pe6Var2 = (pe6) crVar2.getLayoutParams();
            i5 = measuredHeight;
            if (zS) {
            }
            i6 = this.G & 112;
            i7 = iMax;
            if (i6 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) pe6Var).topMargin + this.B;
            } else if (i6 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                i14 = ((ViewGroup.MarginLayoutParams) pe6Var).topMargin + this.B;
                if (iMax2 < i14) {
                    iMax2 = i14;
                } else {
                    i15 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                    i16 = ((ViewGroup.MarginLayoutParams) pe6Var).bottomMargin;
                    i17 = this.C;
                    if (i15 < i16 + i17) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) pe6Var2).bottomMargin + i17) - i15));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) pe6Var2).bottomMargin) - this.C) - i5;
            }
            if (z3) {
                if (z2) {
                    i11 = this.z;
                } else {
                    i11 = 0;
                }
                int i213 = i11 - iArr[1];
                iMin -= Math.max(0, i213);
                iArr[1] = Math.max(0, -i213);
                if (zS) {
                    pe6 pe6Var12 = (pe6) this.l.getLayoutParams();
                    int measuredWidth8 = iMin - this.l.getMeasuredWidth();
                    int measuredHeight6 = this.l.getMeasuredHeight() + paddingTop;
                    this.l.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i12 = measuredWidth8 - this.A;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) pe6Var12).bottomMargin;
                } else {
                    i12 = iMin;
                }
                if (zS2) {
                    int i214 = paddingTop + ((ViewGroup.MarginLayoutParams) ((pe6) this.m.getLayoutParams())).topMargin;
                    this.m.layout(iMin - this.m.getMeasuredWidth(), i214, iMin, this.m.getMeasuredHeight() + i214);
                    i13 = iMin - this.A;
                } else {
                    i13 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i12, i13);
                }
                iMax = i7;
            } else {
                if (z2) {
                    i8 = this.z;
                } else {
                    i8 = 0;
                }
                int i215 = i8 - iArr[0];
                iMax = Math.max(0, i215) + i7;
                iArr[0] = Math.max(0, -i215);
                if (zS) {
                    pe6 pe6Var13 = (pe6) this.l.getLayoutParams();
                    int measuredWidth9 = this.l.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.l.getMeasuredHeight() + paddingTop;
                    this.l.layout(iMax, paddingTop, measuredWidth9, measuredHeight7);
                    i9 = measuredWidth9 + this.A;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) pe6Var13).bottomMargin;
                } else {
                    i9 = iMax;
                }
                if (zS2) {
                    int i36 = paddingTop + ((ViewGroup.MarginLayoutParams) ((pe6) this.m.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.m.getMeasuredWidth() + iMax;
                    this.m.layout(iMax, i36, measuredWidth10, this.m.getMeasuredHeight() + i36);
                    i10 = measuredWidth10 + this.A;
                } else {
                    i10 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i9, i10);
                }
            }
        }
        arrayList = this.N;
        a(3, arrayList);
        size = arrayList.size();
        iO2 = iMax;
        while (i18 < size) {
            iO2 = o((View) arrayList.get(i18), iO2, iMin2, iArr);
        }
        a(5, arrayList);
        size2 = arrayList.size();
        while (i19 < size2) {
            iMin = p((View) arrayList.get(i19), iMin, iMin2, iArr);
        }
        a(1, arrayList);
        int i37 = iArr[0];
        i20 = iArr[1];
        size3 = arrayList.size();
        i21 = i37;
        i22 = 0;
        measuredWidth = 0;
        while (i22 < size3) {
            View view3 = (View) arrayList.get(i22);
            pe6 pe6Var14 = (pe6) view3.getLayoutParams();
            int i38 = i20;
            int i39 = ((ViewGroup.MarginLayoutParams) pe6Var14).leftMargin - i21;
            int i310 = ((ViewGroup.MarginLayoutParams) pe6Var14).rightMargin - i38;
            int iMax7 = Math.max(0, i39);
            int iMax8 = Math.max(0, i310);
            int iMax9 = Math.max(0, -i39);
            int iMax10 = Math.max(0, -i310);
            measuredWidth += view3.getMeasuredWidth() + iMax7 + iMax8;
            i22++;
            i21 = iMax9;
            i20 = iMax10;
        }
        i24 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i25 = measuredWidth + i24;
        if (i24 >= iO2) {
            if (i25 > iMin) {
                iO2 = i24 - (i25 - iMin);
            } else {
                iO2 = i24;
            }
        }
        size4 = arrayList.size();
        while (i23 < size4) {
            iO2 = o((View) arrayList.get(i23), iO2, iMin2, iArr);
        }
        arrayList.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        char c;
        Object[] objArr;
        int iK;
        int iMax;
        int iCombineMeasuredStates;
        int iK2;
        int iL;
        int iCombineMeasuredStates2;
        int iMax2;
        int i3 = 0;
        if (getLayoutDirection() == 1) {
            objArr = true;
            c = 0;
        } else {
            c = 1;
            objArr = false;
        }
        if (s(this.n)) {
            r(this.n, i, 0, i2, this.y);
            iK = k(this.n) + this.n.getMeasuredWidth();
            iMax = Math.max(0, l(this.n) + this.n.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.n.getMeasuredState());
        } else {
            iK = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (s(this.r)) {
            r(this.r, i, 0, i2, this.y);
            iK = k(this.r) + this.r.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.r) + this.r.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.r.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iK);
        int iMax4 = Math.max(0, currentContentInsetStart - iK);
        Object[] objArr2 = objArr;
        int[] iArr = this.P;
        iArr[objArr2 == true ? 1 : 0] = iMax4;
        if (s(this.k)) {
            r(this.k, i, iMax3, i2, this.y);
            iK2 = k(this.k) + this.k.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.k) + this.k.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.k.getMeasuredState());
        } else {
            iK2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iK2);
        iArr[c] = Math.max(0, currentContentInsetEnd - iK2);
        if (s(this.s)) {
            iMax5 += q(this.s, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.s) + this.s.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.s.getMeasuredState());
        }
        if (s(this.o)) {
            iMax5 += q(this.o, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.o) + this.o.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.o.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (((pe6) childAt.getLayoutParams()).b == 0 && s(childAt)) {
                iMax5 += q(childAt, i, iMax5, i2, 0, iArr);
                int iMax6 = Math.max(iMax, l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax6;
            } else {
                iMax5 = iMax5;
            }
        }
        int i5 = iMax5;
        int i6 = this.B + this.C;
        int i7 = this.z + this.A;
        if (s(this.l)) {
            q(this.l, i, i5 + i7, i2, i6, iArr);
            int iK3 = k(this.l) + this.l.getMeasuredWidth();
            iL = l(this.l) + this.l.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.l.getMeasuredState());
            iMax2 = iK3;
        } else {
            iL = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (s(this.m)) {
            iMax2 = Math.max(iMax2, q(this.m, i, i5 + i7, i2, iL + i6, iArr));
            iL += l(this.m) + this.m.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.m.getMeasuredState());
        }
        if (s(this.l) || s(this.m)) {
            iL += i6;
        }
        int iMax7 = Math.max(iMax, iL);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i5 + iMax2;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax7;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16);
        if (!this.W) {
            i3 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt(i8);
            if (s(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i3 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i3);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof re6)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        re6 re6Var = (re6) parcelable;
        super.onRestoreInstanceState(re6Var.k);
        ActionMenuView actionMenuView = this.k;
        gn3 gn3Var = actionMenuView != null ? actionMenuView.z : null;
        int i = re6Var.m;
        if (i != 0 && this.V != null && gn3Var != null && (menuItemFindItem = gn3Var.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (re6Var.n) {
            mc mcVar = this.d0;
            removeCallbacks(mcVar);
            post(mcVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        d();
        na5 na5Var = this.D;
        boolean z = i == 1;
        if (z == na5Var.g) {
            return;
        }
        na5Var.g = z;
        if (!na5Var.h) {
            na5Var.a = na5Var.e;
            na5Var.b = na5Var.f;
            return;
        }
        if (z) {
            int i2 = na5Var.d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = na5Var.e;
            }
            na5Var.a = i2;
            int i3 = na5Var.c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = na5Var.f;
            }
            na5Var.b = i3;
            return;
        }
        int i4 = na5Var.c;
        if (i4 == Integer.MIN_VALUE) {
            i4 = na5Var.e;
        }
        na5Var.a = i4;
        int i5 = na5Var.d;
        if (i5 == Integer.MIN_VALUE) {
            i5 = na5Var.f;
        }
        na5Var.b = i5;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        l4 l4Var;
        mn3 mn3Var;
        re6 re6Var = new re6(super.onSaveInstanceState());
        oe6 oe6Var = this.V;
        if (oe6Var != null && (mn3Var = oe6Var.l) != null) {
            re6Var.m = mn3Var.a;
        }
        ActionMenuView actionMenuView = this.k;
        re6Var.n = (actionMenuView == null || (l4Var = actionMenuView.D) == null || !l4Var.j()) ? false : true;
        return re6Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.L = false;
        }
        if (!this.L) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.L = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.L = false;
        return true;
    }

    public final int p(View view, int i, int i2, int[] iArr) {
        pe6 pe6Var = (pe6) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) pe6Var).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iJ, iMax, view.getMeasuredHeight() + iJ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) pe6Var).leftMargin);
    }

    public final int q(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void r(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean s(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.c0 != z) {
            this.c0 = z;
            t();
        }
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        cq cqVar = this.r;
        if (cqVar != null) {
            cqVar.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.r.setImageDrawable(drawable);
        } else {
            cq cqVar = this.r;
            if (cqVar != null) {
                cqVar.setImageDrawable(this.p);
            }
        }
    }

    public void setCollapsible(boolean z) {
        this.W = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.F) {
            this.F = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.E) {
            this.E = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(Drawable drawable) {
        dq dqVar = this.o;
        if (drawable != null) {
            if (dqVar == null) {
                dqVar = new dq(getContext(), null, 0);
                this.o = dqVar;
            }
            if (!n(dqVar)) {
                b(this.o, true);
            }
        } else if (dqVar != null && n(dqVar)) {
            removeView(this.o);
            this.O.remove(this.o);
        }
        dq dqVar2 = this.o;
        if (dqVar2 != null) {
            dqVar2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.o == null) {
            this.o = new dq(getContext(), null, 0);
        }
        dq dqVar = this.o;
        if (dqVar != null) {
            dqVar.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        cq cqVar = this.n;
        if (cqVar != null) {
            cqVar.setContentDescription(charSequence);
            this.n.setTooltipText(charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!n(this.n)) {
                b(this.n, true);
            }
        } else {
            cq cqVar = this.n;
            if (cqVar != null && n(cqVar)) {
                removeView(this.n);
                this.O.remove(this.n);
            }
        }
        cq cqVar2 = this.n;
        if (cqVar2 != null) {
            cqVar2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.n.setOnClickListener(onClickListener);
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.k.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.u != i) {
            this.u = i;
            if (i == 0) {
                this.t = getContext();
            } else {
                this.t = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        cr crVar = this.m;
        if (!zIsEmpty) {
            if (crVar == null) {
                Context context = getContext();
                cr crVar2 = new cr(context, null);
                this.m = crVar2;
                crVar2.setSingleLine();
                this.m.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.w;
                if (i != 0) {
                    this.m.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.K;
                if (colorStateList != null) {
                    this.m.setTextColor(colorStateList);
                }
            }
            if (!n(this.m)) {
                b(this.m, true);
            }
        } else if (crVar != null && n(crVar)) {
            removeView(this.m);
            this.O.remove(this.m);
        }
        cr crVar3 = this.m;
        if (crVar3 != null) {
            crVar3.setText(charSequence);
        }
        this.I = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.K = colorStateList;
        cr crVar = this.m;
        if (crVar != null) {
            crVar.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        cr crVar = this.l;
        if (!zIsEmpty) {
            if (crVar == null) {
                Context context = getContext();
                cr crVar2 = new cr(context, null);
                this.l = crVar2;
                crVar2.setSingleLine();
                this.l.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.v;
                if (i != 0) {
                    this.l.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.J;
                if (colorStateList != null) {
                    this.l.setTextColor(colorStateList);
                }
            }
            if (!n(this.l)) {
                b(this.l, true);
            }
        } else if (crVar != null && n(crVar)) {
            removeView(this.l);
            this.O.remove(this.l);
        }
        cr crVar3 = this.l;
        if (crVar3 != null) {
            crVar3.setText(charSequence);
        }
        this.H = charSequence;
    }

    public void setTitleMarginBottom(int i) {
        this.C = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.A = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.z = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.B = i;
        requestLayout();
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.J = colorStateList;
        cr crVar = this.l;
        if (crVar != null) {
            crVar.setTextColor(colorStateList);
        }
    }

    public final void t() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = g3.a(this);
            oe6 oe6Var = this.V;
            byte b = 0;
            boolean z = (oe6Var == null || oe6Var.l == null || onBackInvokedDispatcherA == null || !isAttachedToWindow() || !this.c0) ? false : true;
            if (!z || this.b0 != null) {
                if (z || (onBackInvokedDispatcher = this.b0) == null) {
                    return;
                }
                g3.n(onBackInvokedDispatcher, this.a0);
                this.b0 = null;
                return;
            }
            lo loVar = this.a0;
            if (loVar == null) {
                lo loVar2 = new lo(new ne6(this, b), (byte) 2);
                this.a0 = loVar2;
                loVar = loVar2;
            }
            g3.m(onBackInvokedDispatcherA, loVar);
            this.b0 = onBackInvokedDispatcherA;
        }
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(a88.a(getContext(), i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setOnMenuItemClickListener(qe6 qe6Var) {
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(a88.a(getContext(), i));
    }

    public void setLogo(int i) {
        setLogo(a88.a(getContext(), i));
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public Toolbar(Context context) {
        this(context, null);
    }
}
