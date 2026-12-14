package com.aibrowser.runtime;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k05 implements st5 {
    public final View k;

    public k05(View view) {
        this.k = view;
    }

    public static wh1 b(int i, int i2, int i3) {
        if (i == -2) {
            return vh1.a;
        }
        int i4 = i - i3;
        if (i4 > 0) {
            uh1.a(i4);
            return new uh1(i4);
        }
        int i5 = i2 - i3;
        if (i5 <= 0) {
            return null;
        }
        uh1.a(i5);
        return new uh1(i5);
    }

    @Override // com.aibrowser.runtime.st5
    public final Object a(g11 g11Var) {
        jt5 jt5VarC = c();
        if (jt5VarC != null) {
            return jt5VarC;
        }
        jl0 jl0Var = new jl0(1, vp2.n(g11Var));
        jl0Var.t();
        ViewTreeObserver viewTreeObserver = this.k.getViewTreeObserver();
        vs6 vs6Var = new vs6(this, viewTreeObserver, jl0Var);
        viewTreeObserver.addOnPreDrawListener(vs6Var);
        jl0Var.v(new el1(this, viewTreeObserver, vs6Var, (byte) 2));
        return jl0Var.p();
    }

    public final jt5 c() {
        View view = this.k;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        wh1 wh1VarB = b(layoutParams != null ? layoutParams.width : -1, view.getWidth(), view.getPaddingRight() + view.getPaddingLeft());
        if (wh1VarB == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        wh1 wh1VarB2 = b(layoutParams2 != null ? layoutParams2.height : -1, view.getHeight(), view.getPaddingBottom() + view.getPaddingTop());
        if (wh1VarB2 == null) {
            return null;
        }
        return new jt5(wh1VarB, wh1VarB2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k05) && qp2.o(this.k, ((k05) obj).k);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.k.hashCode() * 31);
    }

    public final String toString() {
        return "RealViewSizeResolver(view=" + this.k + ", subtractPadding=true)";
    }
}
