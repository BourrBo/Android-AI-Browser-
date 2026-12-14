package com.aibrowser.runtime;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.google.ai.edge.litertlm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class p62 extends FrameLayout {
    public final ArrayList k;
    public final ArrayList l;
    public View.OnApplyWindowInsetsListener m;
    public boolean n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p62(Context context, AttributeSet attributeSet, a72 a72Var) {
        String str;
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.n = true;
        String classAttribute = attributeSet.getClassAttribute();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hy4.b, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(0) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        int id = getId();
        l62 l62VarC = a72Var.C(id);
        if (classAttribute != null && l62VarC == null) {
            if (id == -1) {
                if (string != null) {
                    str = " with tag " + ((Object) string);
                } else {
                    str = "";
                }
                lw.t("FragmentContainerView must have an android:id to add Fragment ", classAttribute, str);
                throw null;
            }
            u62 u62VarG = a72Var.G();
            context.getClassLoader();
            l62 l62VarY = l62.y(u62VarG.a.w.Z, classAttribute);
            l62VarY.getClass();
            l62VarY.H = id;
            l62VarY.I = id;
            l62VarY.J = string;
            l62VarY.D = a72Var;
            l62VarY.E = a72Var.w;
            l62VarY.L();
            e10 e10Var = new e10(a72Var);
            e10Var.r();
            e10Var.b(this, l62VarY, string);
            e10Var.h();
        }
        Iterator it = a72Var.c.q().iterator();
        while (it.hasNext()) {
            ((h72) it.next()).getClass();
            getId();
        }
    }

    public final void a(View view) {
        if (this.l.contains(view)) {
            this.k.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof l62 ? (l62) tag : null) != null) {
            super.addView(view, i, layoutParams);
        } else {
            lw.p("Views added to a FragmentContainerView must be associated with a Fragment. View ", view, " is not associated with a Fragment.");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        mw6 mw6VarC;
        windowInsets.getClass();
        mw6 mw6VarC2 = mw6.c(windowInsets, null);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.m;
        if (onApplyWindowInsetsListener != null) {
            mw6VarC = mw6.c(onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets), null);
        } else {
            WeakHashMap weakHashMap = xr6.a;
            WindowInsets windowInsetsB = mw6VarC2.b();
            if (windowInsetsB != null && !windowInsetsB.equals(windowInsetsB)) {
                mw6VarC2 = mw6.c(windowInsetsB, this);
            }
            mw6VarC = mw6VarC2;
        }
        if (!mw6VarC.a.s()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                xr6.b(getChildAt(i), mw6VarC);
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        if (this.n) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.getClass();
        view.getClass();
        if (this.n) {
            ArrayList arrayList = this.k;
            if (!arrayList.isEmpty() && arrayList.contains(view)) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        view.getClass();
        this.l.remove(view);
        if (this.k.remove(view)) {
            this.n = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends l62> F getFragment() {
        l62 l62Var;
        o62 o62Var;
        a72 a72VarK;
        View view = this;
        while (true) {
            if (view == null) {
                l62Var = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            l62Var = tag instanceof l62 ? (l62) tag : null;
            if (l62Var != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (l62Var == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    o62Var = null;
                    break;
                }
                if (context instanceof o62) {
                    o62Var = (o62) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (o62Var == null) {
                lw.t("View ", this, " is not within a subclass of FragmentActivity.");
                return null;
            }
            a72VarK = ((n62) o62Var.F.l).b0;
        } else {
            if (!l62Var.z()) {
                throw new IllegalStateException("The Fragment " + l62Var + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            }
            a72VarK = l62Var.k();
        }
        return (F) a72VarK.C(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        windowInsets.getClass();
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                childAt.getClass();
                a(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        view.getClass();
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        View childAt = getChildAt(i);
        childAt.getClass();
        a(childAt);
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        view.getClass();
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            childAt.getClass();
            a(childAt);
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            childAt.getClass();
            a(childAt);
        }
        super.removeViewsInLayout(i, i2);
    }

    public final void setDrawDisappearingViewsLast(boolean z) {
        this.n = z;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        this.m = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        view.getClass();
        if (view.getParent() == this) {
            this.l.add(view);
        }
        super.startViewTransition(view);
    }
}
