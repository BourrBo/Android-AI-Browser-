package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.core.widget.NestedScrollView;
import com.aibrowser.runtime.a4;
import com.aibrowser.runtime.a88;
import com.aibrowser.runtime.b4;
import com.aibrowser.runtime.c4;
import com.aibrowser.runtime.co3;
import com.aibrowser.runtime.d4;
import com.aibrowser.runtime.fy3;
import com.aibrowser.runtime.gn3;
import com.aibrowser.runtime.gv6;
import com.aibrowser.runtime.gy3;
import com.aibrowser.runtime.iw6;
import com.aibrowser.runtime.l4;
import com.aibrowser.runtime.lw;
import com.aibrowser.runtime.mw6;
import com.aibrowser.runtime.oe6;
import com.aibrowser.runtime.pg0;
import com.aibrowser.runtime.qm2;
import com.aibrowser.runtime.rr6;
import com.aibrowser.runtime.ts6;
import com.aibrowser.runtime.tv6;
import com.aibrowser.runtime.uv6;
import com.aibrowser.runtime.v91;
import com.aibrowser.runtime.vv6;
import com.aibrowser.runtime.wv6;
import com.aibrowser.runtime.xr6;
import com.aibrowser.runtime.xv6;
import com.aibrowser.runtime.ye6;
import com.aibrowser.runtime.yv6;
import com.aibrowser.runtime.z3;
import com.aibrowser.runtime.zv6;
import com.google.ai.edge.litertlm.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class ActionBarOverlayLayout extends ViewGroup implements fy3, gy3 {
    public static final int[] P = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public static final mw6 Q;
    public static final Rect R;
    public final Rect A;
    public boolean B;
    public boolean C;
    public mw6 D;
    public mw6 E;
    public mw6 F;
    public mw6 G;
    public b4 H;
    public OverScroller I;
    public ViewPropertyAnimator J;
    public final z3 K;
    public final a4 L;
    public final a4 M;
    public final pg0 N;
    public final d4 O;
    public int k;
    public int l;
    public ContentFrameLayout m;
    public ActionBarContainer n;
    public v91 o;
    public Drawable p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public int u;
    public int v;
    public final Rect w;
    public final Rect x;
    public final Rect y;
    public final Rect z;

    static {
        zv6 uv6Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            uv6Var = new yv6();
        } else if (i >= 35) {
            uv6Var = new xv6();
        } else if (i >= 34) {
            uv6Var = new wv6();
        } else if (i >= 31) {
            uv6Var = new vv6();
        } else {
            uv6Var = i >= 30 ? new uv6() : new tv6();
        }
        uv6Var.h(qm2.b(0, 1, 0, 1));
        Q = uv6Var.b();
        R = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = 0;
        this.w = new Rect();
        this.x = new Rect();
        this.y = new Rect();
        this.z = new Rect();
        this.A = new Rect();
        this.B = true;
        this.C = false;
        mw6 mw6Var = mw6.b;
        this.D = mw6Var;
        this.E = mw6Var;
        this.F = mw6Var;
        this.G = mw6Var;
        this.K = new z3(this);
        this.L = new a4(this, (byte) 0);
        this.M = new a4(this, (byte) 1);
        c(context);
        this.N = new pg0((byte) 2);
        d4 d4Var = new d4(context);
        d4Var.setWillNotDraw(true);
        this.O = d4Var;
        addView(d4Var);
    }

    public static boolean k(View view, int i, int i2, int i3, int i4) {
        boolean z;
        c4 c4Var = (c4) view.getLayoutParams();
        if (((ViewGroup.MarginLayoutParams) c4Var).leftMargin != i) {
            ((ViewGroup.MarginLayoutParams) c4Var).leftMargin = i;
            z = true;
        } else {
            z = false;
        }
        if (((ViewGroup.MarginLayoutParams) c4Var).topMargin != i2) {
            ((ViewGroup.MarginLayoutParams) c4Var).topMargin = i2;
            z = true;
        }
        if (((ViewGroup.MarginLayoutParams) c4Var).rightMargin != i3) {
            ((ViewGroup.MarginLayoutParams) c4Var).rightMargin = i3;
            z = true;
        }
        if (((ViewGroup.MarginLayoutParams) c4Var).bottomMargin == i4) {
            return z;
        }
        ((ViewGroup.MarginLayoutParams) c4Var).bottomMargin = i4;
        return true;
    }

    @Override // com.aibrowser.runtime.fy3
    public final void a(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(nestedScrollView, i, i2, i3, i4);
        }
    }

    public final void b() {
        removeCallbacks(this.L);
        removeCallbacks(this.M);
        ViewPropertyAnimator viewPropertyAnimator = this.J;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(P);
        this.k = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.p = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.I = new OverScroller(context);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c4;
    }

    public final void d(int i) {
        j();
        if (i == 2) {
            ((ye6) this.o).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i == 5) {
            ((ye6) this.o).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.p != null) {
            if (this.n.getVisibility() == 0) {
                translationY = (int) (this.n.getTranslationY() + this.n.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.p.setBounds(0, translationY, getWidth(), this.p.getIntrinsicHeight() + translationY);
            this.p.draw(canvas);
        }
    }

    @Override // com.aibrowser.runtime.fy3
    public final boolean e(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // com.aibrowser.runtime.fy3
    public final void f(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // com.aibrowser.runtime.fy3
    public final void g(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new c4(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c4(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.n;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        pg0 pg0Var = this.N;
        return pg0Var.c | pg0Var.b;
    }

    public CharSequence getTitle() {
        j();
        return ((ye6) this.o).a.getTitle();
    }

    @Override // com.aibrowser.runtime.gy3
    public final void h(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        a(nestedScrollView, i, i2, i3, i4, i5);
    }

    public final void j() {
        v91 wrapper;
        if (this.m == null) {
            this.m = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.n = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof v91) {
                wrapper = (v91) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    lw.r("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                    return;
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.o = wrapper;
        }
    }

    public final void l(gn3 gn3Var, co3 co3Var) {
        j();
        ye6 ye6Var = (ye6) this.o;
        Toolbar toolbar = ye6Var.a;
        l4 l4Var = ye6Var.m;
        if (l4Var == null) {
            l4Var = new l4(toolbar.getContext());
            ye6Var.m = l4Var;
        }
        l4Var.o = co3Var;
        if (gn3Var == null && toolbar.k == null) {
            return;
        }
        toolbar.f();
        gn3 gn3Var2 = toolbar.k.z;
        if (gn3Var2 == gn3Var) {
            return;
        }
        if (gn3Var2 != null) {
            gn3Var2.r(toolbar.U);
            gn3Var2.r(toolbar.V);
        }
        if (toolbar.V == null) {
            toolbar.V = new oe6(toolbar);
        }
        l4Var.A = true;
        Context context = toolbar.t;
        if (gn3Var != null) {
            gn3Var.b(l4Var, context);
            gn3Var.b(toolbar.V, toolbar.t);
        } else {
            l4Var.k(context, null);
            toolbar.V.k(toolbar.t, null);
            l4Var.i();
            toolbar.V.i();
        }
        toolbar.k.setPopupTheme(toolbar.u);
        toolbar.k.setPresenter(l4Var);
        toolbar.U = l4Var;
        toolbar.t();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        boolean zK;
        j();
        int windowSystemUiVisibility = getWindowSystemUiVisibility();
        boolean z = true;
        boolean z2 = (windowSystemUiVisibility & 256) != 0;
        boolean z3 = (windowSystemUiVisibility & 1536) != 0;
        WeakHashMap weakHashMap = xr6.a;
        d4 d4Var = this.O;
        mw6 mw6Var = Q;
        Rect rect = this.A;
        rr6.b(d4Var, mw6Var, rect);
        boolean zEquals = rect.equals(R);
        this.B = !zEquals;
        boolean z4 = zEquals || (z2 && z3);
        this.C = z4;
        b4 b4Var = this.H;
        if (b4Var != null) {
            ((gv6) b4Var).o = (z2 || z4) ? false : true;
        }
        mw6 mw6VarC = mw6.c(windowInsets, this);
        iw6 iw6Var = mw6VarC.a;
        qm2 qm2VarN = iw6Var.n();
        int i = qm2VarN.a;
        int i2 = qm2VarN.a;
        int i3 = qm2VarN.b;
        int i4 = qm2VarN.c;
        this.z.set(i, i3, i4, qm2VarN.d);
        if (this.C) {
            qm2 qm2VarI = iw6Var.i(2);
            int i5 = qm2VarI.a;
            int i6 = qm2VarI.c;
            this.n.setPadding(i2 - i5, i3, i4 - i6, 0);
            zK = k(this.n, qm2VarI.a, 0, i6, 0);
        } else {
            this.n.setPadding(0, 0, 0, 0);
            zK = k(this.n, i2, i3, i4, 0);
        }
        Rect rect2 = this.w;
        rr6.b(this, mw6VarC, rect2);
        mw6 mw6VarR = iw6Var.r(rect2.left, rect2.top, rect2.right, rect2.bottom);
        this.D = mw6VarR;
        if (!this.E.equals(mw6VarR)) {
            this.E = this.D;
            zK = true;
        }
        Rect rect3 = this.x;
        if (rect3.equals(rect2)) {
            z = zK;
        } else {
            rect3.set(rect2);
        }
        if (z) {
            requestLayout();
        }
        return iw6Var.a().a.c().a.b().b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        c(getContext());
        WeakHashMap weakHashMap = xr6.a;
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                c4 c4Var = (c4) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) c4Var).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) c4Var).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        zv6 uv6Var;
        j();
        measureChildWithMargins(this.n, i, 0, i2, 0);
        c4 c4Var = (c4) this.n.getLayoutParams();
        int iMax = Math.max(0, this.n.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c4Var).leftMargin + ((ViewGroup.MarginLayoutParams) c4Var).rightMargin);
        int iMax2 = Math.max(0, this.n.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c4Var).topMargin + ((ViewGroup.MarginLayoutParams) c4Var).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.n.getMeasuredState());
        WeakHashMap weakHashMap = xr6.a;
        boolean z = (getWindowSystemUiVisibility() & 256) != 0;
        if (z) {
            measuredHeight = this.k;
            if (this.C) {
                measuredHeight += this.z.top;
            }
            if (this.r && this.n.getTabContainer() != null) {
                measuredHeight += this.k;
            }
        } else {
            measuredHeight = this.n.getVisibility() != 8 ? this.n.getMeasuredHeight() : 0;
        }
        Rect rect = this.w;
        Rect rect2 = this.y;
        rect2.set(rect);
        mw6 mw6Var = this.D;
        this.F = mw6Var;
        if (this.q || z || !this.B) {
            qm2 qm2VarB = this.C ? qm2.b(mw6Var.a.n().a, Math.max(this.F.a.n().b, measuredHeight), this.F.a.n().c, Math.max(this.F.a.n().d, 0)) : qm2.b(mw6Var.a.n().a, this.F.a.n().b + measuredHeight, this.F.a.n().c, this.F.a.n().d);
            mw6 mw6Var2 = this.F;
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 36) {
                uv6Var = new yv6(mw6Var2);
            } else if (i3 >= 35) {
                uv6Var = new xv6(mw6Var2);
            } else if (i3 >= 34) {
                uv6Var = new wv6(mw6Var2);
            } else if (i3 >= 31) {
                uv6Var = new vv6(mw6Var2);
            } else {
                uv6Var = i3 >= 30 ? new uv6(mw6Var2) : new tv6(mw6Var2);
            }
            uv6Var.h(qm2VarB);
            this.F = uv6Var.b();
        } else {
            boolean z2 = this.C;
            int i4 = rect2.top;
            if (z2) {
                rect2.top = Math.max(i4, measuredHeight);
                rect2.bottom = Math.max(rect2.bottom, 0);
            } else {
                rect2.top = i4 + measuredHeight;
                rect2.bottom = rect2.bottom;
            }
            this.F = this.F.a.r(0, measuredHeight, 0, 0);
        }
        k(this.m, rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (!this.G.equals(this.F)) {
            mw6 mw6Var3 = this.F;
            this.G = mw6Var3;
            xr6.b(this.m, mw6Var3);
        }
        measureChildWithMargins(this.m, i, 0, i2, 0);
        c4 c4Var2 = (c4) this.m.getLayoutParams();
        int iMax3 = Math.max(iMax, this.m.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c4Var2).leftMargin + ((ViewGroup.MarginLayoutParams) c4Var2).rightMargin);
        int iMax4 = Math.max(iMax2, this.m.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c4Var2).topMargin + ((ViewGroup.MarginLayoutParams) c4Var2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.m.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.s || !z) {
            return false;
        }
        this.I.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.I.getFinalY() > this.n.getHeight()) {
            b();
            this.M.run();
        } else {
            b();
            this.L.run();
        }
        this.t = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.u + i2;
        this.u = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        gv6 gv6Var;
        ts6 ts6Var;
        this.N.b = i;
        this.u = getActionBarHideOffset();
        b();
        b4 b4Var = this.H;
        if (b4Var == null || (ts6Var = (gv6Var = (gv6) b4Var).s) == null) {
            return;
        }
        ts6Var.a();
        gv6Var.s = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.n.getVisibility() != 0) {
            return false;
        }
        return this.s;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.s || this.t) {
            return;
        }
        if (this.u <= this.n.getHeight()) {
            b();
            postDelayed(this.L, 600L);
        } else {
            b();
            postDelayed(this.M, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        j();
        int i2 = this.v ^ i;
        this.v = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        b4 b4Var = this.H;
        if (b4Var != null) {
            gv6 gv6Var = (gv6) b4Var;
            gv6Var.o = (z2 || this.C) ? false : true;
            if (z || !z2) {
                if (gv6Var.p) {
                    gv6Var.p = false;
                    gv6Var.f(true);
                }
            } else if (!gv6Var.p) {
                gv6Var.p = true;
                gv6Var.f(true);
            }
        }
        if ((i2 & 256) == 0 || this.H == null) {
            return;
        }
        WeakHashMap weakHashMap = xr6.a;
        requestApplyInsets();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.l = i;
        b4 b4Var = this.H;
        if (b4Var != null) {
            ((gv6) b4Var).n = i;
        }
    }

    public void setActionBarHideOffset(int i) {
        b();
        this.n.setTranslationY(-Math.max(0, Math.min(i, this.n.getHeight())));
    }

    public void setActionBarVisibilityCallback(b4 b4Var) {
        this.H = b4Var;
        if (getWindowToken() != null) {
            ((gv6) this.H).n = this.l;
            int i = this.v;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                WeakHashMap weakHashMap = xr6.a;
                requestApplyInsets();
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.r = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.s) {
            this.s = z;
            if (z) {
                return;
            }
            b();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        j();
        ye6 ye6Var = (ye6) this.o;
        ye6Var.d = i != 0 ? a88.a(ye6Var.a.getContext(), i) : null;
        ye6Var.c();
    }

    public void setLogo(int i) {
        j();
        ye6 ye6Var = (ye6) this.o;
        ye6Var.e = i != 0 ? a88.a(ye6Var.a.getContext(), i) : null;
        ye6Var.c();
    }

    public void setOverlayMode(boolean z) {
        this.q = z;
    }

    public void setWindowCallback(Window.Callback callback) {
        j();
        ((ye6) this.o).k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        j();
        ye6 ye6Var = (ye6) this.o;
        if (ye6Var.g) {
            return;
        }
        Toolbar toolbar = ye6Var.a;
        ye6Var.h = charSequence;
        if ((ye6Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (ye6Var.g) {
                xr6.f(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new c4(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        j();
        ye6 ye6Var = (ye6) this.o;
        ye6Var.d = drawable;
        ye6Var.c();
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    @Override // com.aibrowser.runtime.fy3
    public final void i(int i, int i2, int[] iArr, int i3) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }
}
