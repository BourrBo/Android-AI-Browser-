package com.aibrowser.runtime;

import android.content.Context;
import android.os.IBinder;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.google.ai.edge.litertlm.R;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k0 extends ViewGroup {
    public WeakReference k;
    public IBinder l;
    public fy6 m;
    public ox0 n;
    public bx0 o;
    public z72 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public k0(Context context) {
        super(context, null, 0);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        vf vfVar = new vf(this, (byte) 1);
        addOnAttachStateChangeListener(vfVar);
        zu3 zu3Var = new zu3();
        fo2.v(this).a.add(zu3Var);
        this.p = new q00(this, vfVar, zu3Var, (byte) 3);
    }

    private final void setParentContext(ox0 ox0Var) {
        if (this.n != ox0Var) {
            this.n = ox0Var;
            if (ox0Var != null) {
                this.k = null;
            }
            fy6 fy6Var = this.m;
            if (fy6Var != null) {
                fy6Var.a();
                this.m = null;
                if (isAttachedToWindow()) {
                    g();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.l != iBinder) {
            this.l = iBinder;
            this.k = null;
        }
    }

    public abstract void a(int i, z92 z92Var);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        d();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        d();
        return super.addViewInLayout(view, i, layoutParams);
    }

    public final void c() {
        if (isAttachedToWindow()) {
            setPreviousAttachedWindowToken(getWindowToken());
            if (this.o == null) {
                sd sdVar = null;
                if (getChildCount() != 0) {
                    View childAt = getChildAt(0);
                    if (childAt instanceof sd) {
                        sdVar = (sd) childAt;
                    }
                }
                if (sdVar != null) {
                    sdVar.setComposeViewContext(l(pj6.a0(this), sdVar.getComposeViewContext()));
                }
            }
            if (getShouldCreateCompositionOnAttachedToWindow()) {
                g();
            }
        }
    }

    public final void d() {
        if (this.r) {
            return;
        }
        lw.w(ps4.l("Cannot add views to ", getClass().getSimpleName(), "; only Compose content is supported"));
    }

    public final void e() {
        bx0 bx0Var;
        if (this.n != null || isAttachedToWindow() || ((bx0Var = this.o) != null && bx0Var.a.isAttachedToWindow())) {
            g();
        } else {
            lw.r("createComposition requires a previous call to createComposition(ComposeViewContext), a parent reference, or the View to be attached to a window. Attach the View or call setParentCompositionReference.");
        }
    }

    public final void f() {
        View childAt = getChildAt(0);
        sd sdVar = childAt instanceof sd ? (sd) childAt : null;
        if (sdVar != null && sdVar.N0) {
            sdVar.getComposeViewContext().b();
            sdVar.N0 = false;
        }
        fy6 fy6Var = this.m;
        if (fy6Var != null) {
            fy6Var.a();
        }
        this.m = null;
        requestLayout();
    }

    public final void g() {
        if (this.m == null) {
            byte b = 0;
            try {
                this.r = true;
                Trace.beginSection("Compose:initializeView");
                try {
                    bx0 bx0VarJ = this.o;
                    if (bx0VarJ == null) {
                        bx0VarJ = j();
                    }
                    this.m = jy6.a(this, bx0VarJ, new mv0(1003123809, true, new i0(this, b)));
                    Trace.endSection();
                    this.r = false;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } catch (Throwable th2) {
                this.r = false;
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: getAutoClearFocusBehavior-4UtRPd4, reason: not valid java name */
    public final int m3getAutoClearFocusBehavior4UtRPd4() {
        Object tag = getTag(R.id.auto_clear_focus_behavior_tag);
        oz ozVar = tag instanceof oz ? (oz) tag : null;
        if (ozVar != null) {
            return ozVar.b();
        }
        return 1;
    }

    public final bx0 getComposeViewContext$ui() {
        return this.o;
    }

    public final boolean getHasComposition() {
        return this.m != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.q;
    }

    public void h(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    public void i(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.s || super.isTransitionGroup();
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0007  */
    public final bx0 j() {
        bx0 composeViewContext;
        ns6 ns6Var;
        ns6 ns6Var2 = null;
        if (getChildCount() == 0) {
            composeViewContext = null;
        } else {
            View childAt = getChildAt(0);
            sd sdVar = childAt instanceof sd ? (sd) childAt : null;
            if (sdVar != null) {
                composeViewContext = sdVar.getComposeViewContext();
            } else {
                composeViewContext = null;
            }
        }
        View viewA0 = pj6.a0(this);
        bx0 bx0VarD0 = pj6.d0(viewA0);
        if (bx0VarD0 != null) {
            return l(viewA0, bx0VarD0);
        }
        ox0 ox0VarK = k();
        od3 od3VarQ = qu2.q(viewA0);
        if (od3VarQ == null) {
            od3VarQ = composeViewContext != null ? composeViewContext.d() : null;
            if (od3VarQ == null) {
                lw.r("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
                return null;
            }
        }
        od3 od3Var = od3VarQ;
        jc5 jc5VarI = hw2.i(viewA0);
        if (jc5VarI == null) {
            if (composeViewContext != null) {
                composeViewContext.g();
                jc5VarI = composeViewContext.e;
                jc5VarI.getClass();
            } else {
                jc5VarI = null;
            }
            if (jc5VarI == null) {
                lw.r("Composed into the View which doesn't propagate ViewTreeSavedStateRegistryOwner!");
                return null;
            }
        }
        jc5 jc5Var = jc5VarI;
        ns6 ns6VarS = ao2.s(viewA0);
        if (ns6VarS == null) {
            if (composeViewContext != null) {
                composeViewContext.g();
                ns6Var2 = composeViewContext.f;
            }
            ns6Var = ns6Var2;
        } else {
            ns6Var = ns6VarS;
        }
        bx0 bx0Var = new bx0(pj6.d0(pj6.a0(viewA0)), viewA0, ox0VarK, od3Var, jc5Var, ns6Var);
        viewA0.setTag(R.id.androidx_compose_ui_view_compose_view_context, new WeakReference(bx0Var));
        return bx0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.aibrowser.runtime.ox0] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.aibrowser.runtime.ox0] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.aibrowser.runtime.ox0] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.aibrowser.runtime.y05] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v19 */
    public final ox0 k() {
        ox0 ox0Var;
        ?? A = this.n;
        if (A == 0) {
            A = hx6.a(this);
            if (A == 0) {
                Object parent = getParent();
                while (true) {
                    if (A != 0 || !(parent instanceof View)) {
                        A = A;
                        break;
                    }
                    A = A;
                    View view = (View) parent;
                    ox0 ox0VarA = hx6.a(view);
                    parent = et2.x(view);
                    A = ox0VarA;
                }
            }
            v05 v05Var = v05.l;
            if (A != 0) {
                ?? r3 = (!(A instanceof y05) || ((v05) ((y05) A).u.getValue()).compareTo(v05Var) > 0) ? A : 0;
                if (r3 != 0) {
                    this.k = new WeakReference(r3);
                }
            } else {
                A = 0;
            }
            if (A == 0) {
                WeakReference weakReference = this.k;
                if (weakReference == null || (ox0Var = (ox0) weakReference.get()) == null || ((ox0Var instanceof y05) && ((v05) ((y05) ox0Var).u.getValue()).compareTo(v05Var) <= 0)) {
                    A = ox0Var;
                    A = ox0Var;
                    A = 0;
                }
                if (A == 0) {
                    A = hx6.b(this);
                    ?? r2 = ((v05) A.u.getValue()).compareTo(v05Var) > 0 ? A : 0;
                    if (r2 != 0) {
                        this.k = new WeakReference(r2);
                    }
                }
            }
        }
        return A;
    }

    public final bx0 l(View view, bx0 bx0Var) {
        ox0 ox0VarK = k();
        od3 od3VarQ = qu2.q(view);
        ns6 ns6VarS = ao2.s(view);
        jc5 jc5VarI = hw2.i(view);
        if (ox0VarK == bx0Var.c() && od3VarQ == bx0Var.d()) {
            bx0Var.g();
            if (ns6VarS == bx0Var.f) {
                bx0Var.g();
                jc5 jc5Var = bx0Var.e;
                jc5Var.getClass();
                if (jc5VarI == jc5Var) {
                    return bx0Var;
                }
            }
        }
        if (ox0VarK.j() != bx0Var.c().j()) {
            f();
        }
        if (od3VarQ == null) {
            od3VarQ = bx0Var.d();
        }
        od3 od3Var = od3VarQ;
        if (jc5VarI == null) {
            bx0Var.g();
            jc5VarI = bx0Var.e;
            jc5VarI.getClass();
        }
        bx0 bx0Var2 = new bx0(bx0Var, view, ox0VarK, od3Var, jc5VarI, ns6VarS);
        view.setTag(R.id.androidx_compose_ui_view_compose_view_context, new WeakReference(bx0Var2));
        return bx0Var2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        du3 du3Var = hx6.a;
        Object objX = et2.x(this);
        View view = this;
        while (objX instanceof View) {
            View view2 = (View) objX;
            if (view2.getId() == 16908290) {
                break;
            }
            view = view2;
            objX = view2.getParent();
        }
        if (view.getParent() == null) {
            getHandler().postAtFrontOfQueue(new j0(this, (byte) 0));
        } else {
            c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        h(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        g();
        i(i, i2);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i);
        }
    }

    /* JADX INFO: renamed from: setAutoClearFocusBehavior-17tfJxM, reason: not valid java name */
    public final void m4setAutoClearFocusBehavior17tfJxM(int i) {
        setTag(R.id.auto_clear_focus_behavior_tag, oz.a(i));
    }

    public final void setComposeViewContext$ui(bx0 bx0Var) {
        if (this.o != bx0Var) {
            if (bx0Var == null) {
                f();
            } else if (getChildCount() != 0) {
                View childAt = getChildAt(0);
                sd sdVar = childAt instanceof sd ? (sd) childAt : null;
                if (sdVar != null) {
                    if (sdVar.getCoroutineContext() != bx0Var.c().j()) {
                        f();
                    }
                    sdVar.setComposeViewContext(bx0Var);
                }
            }
            this.o = bx0Var;
        }
    }

    public final void setParentCompositionContext(ox0 ox0Var) {
        setParentContext(ox0Var);
    }

    public final void setShowLayoutBounds(boolean z) {
        this.q = z;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((sd) ((q84) childAt)).setShowLayoutBounds(z);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.s = true;
    }

    public final void setViewCompositionStrategy(zr6 zr6Var) {
        z72 z72Var = this.p;
        if (z72Var != null) {
            z72Var.a();
        }
        this.p = zr6Var.c(this);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        d();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        d();
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        d();
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        d();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        d();
        super.addView(view, i, layoutParams);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }
}
