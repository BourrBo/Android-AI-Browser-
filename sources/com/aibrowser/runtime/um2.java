package com.aibrowser.runtime;

import android.os.Build;
import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class um2 extends vn0 implements Runnable, u34, View.OnAttachStateChangeListener {
    public final qw6 m;
    public boolean n;
    public boolean o;
    public mw6 p;

    public um2(qw6 qw6Var) {
        super(!qw6Var.t ? 1 : 0);
        this.m = qw6Var;
    }

    @Override // com.aibrowser.runtime.u34
    public final mw6 b(View view, mw6 mw6Var) {
        this.p = mw6Var;
        qw6 qw6Var = this.m;
        qp6 qp6Var = qw6Var.r;
        iw6 iw6Var = mw6Var.a;
        qp6Var.f(et2.N(iw6Var.i(8)));
        if (this.n) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.o) {
            qw6Var.s.f(et2.N(iw6Var.i(8)));
            qw6.b(qw6Var, mw6Var);
        }
        return qw6Var.t ? mw6.b : mw6Var;
    }

    @Override // com.aibrowser.runtime.vn0
    public final void e(sv6 sv6Var) {
        this.n = false;
        this.o = false;
        mw6 mw6Var = this.p;
        if (sv6Var.a.b() > 0 && mw6Var != null) {
            iw6 iw6Var = mw6Var.a;
            qw6 qw6Var = this.m;
            qw6Var.s.f(et2.N(iw6Var.i(8)));
            qw6Var.r.f(et2.N(iw6Var.i(8)));
            qw6.b(qw6Var, mw6Var);
        }
        this.p = null;
    }

    @Override // com.aibrowser.runtime.vn0
    public final void f(sv6 sv6Var) {
        this.n = true;
        this.o = true;
    }

    @Override // com.aibrowser.runtime.vn0
    public final mw6 g(mw6 mw6Var, List list) {
        qw6 qw6Var = this.m;
        qw6.b(qw6Var, mw6Var);
        return qw6Var.t ? mw6.b : mw6Var;
    }

    @Override // com.aibrowser.runtime.vn0
    public final d14 h(sv6 sv6Var, d14 d14Var) {
        this.n = false;
        return d14Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.n) {
            this.n = false;
            this.o = false;
            mw6 mw6Var = this.p;
            if (mw6Var != null) {
                qw6 qw6Var = this.m;
                qw6Var.s.f(et2.N(mw6Var.a.i(8)));
                qw6.b(qw6Var, mw6Var);
                this.p = null;
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
