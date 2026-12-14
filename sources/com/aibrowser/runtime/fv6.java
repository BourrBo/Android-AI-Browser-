package com.aibrowser.runtime;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fv6 extends p4 implements en3 {
    public final Context n;
    public final gn3 o;
    public eh0 p;
    public WeakReference q;
    public final /* synthetic */ gv6 r;

    public fv6(gv6 gv6Var, Context context, eh0 eh0Var) {
        this.r = gv6Var;
        this.n = context;
        this.p = eh0Var;
        gn3 gn3Var = new gn3(context);
        gn3Var.l = true;
        this.o = gn3Var;
        gn3Var.e = this;
    }

    @Override // com.aibrowser.runtime.en3
    public final boolean F(gn3 gn3Var, MenuItem menuItem) {
        eh0 eh0Var = this.p;
        if (eh0Var != null) {
            return ((o) eh0Var.l).C(this, menuItem);
        }
        return false;
    }

    @Override // com.aibrowser.runtime.p4
    public final void b() {
        gv6 gv6Var = this.r;
        if (gv6Var.i != this) {
            return;
        }
        if (gv6Var.p) {
            gv6Var.j = this;
            gv6Var.k = this.p;
        } else {
            this.p.V(this);
        }
        this.p = null;
        gv6Var.a(false);
        ActionBarContextView actionBarContextView = gv6Var.f;
        if (actionBarContextView.u == null) {
            actionBarContextView.e();
        }
        gv6Var.c.setHideOnContentScrollEnabled(gv6Var.u);
        gv6Var.i = null;
    }

    @Override // com.aibrowser.runtime.p4
    public final View c() {
        WeakReference weakReference = this.q;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // com.aibrowser.runtime.p4
    public final gn3 e() {
        return this.o;
    }

    @Override // com.aibrowser.runtime.p4
    public final MenuInflater f() {
        return new d26(this.n);
    }

    @Override // com.aibrowser.runtime.p4
    public final CharSequence g() {
        return this.r.f.getSubtitle();
    }

    @Override // com.aibrowser.runtime.p4
    public final CharSequence h() {
        return this.r.f.getTitle();
    }

    @Override // com.aibrowser.runtime.en3
    public final void i(gn3 gn3Var) {
        if (this.p == null) {
            return;
        }
        j();
        l4 l4Var = this.r.f.n;
        if (l4Var != null) {
            l4Var.l();
        }
    }

    @Override // com.aibrowser.runtime.p4
    public final void j() {
        if (this.r.i != this) {
            return;
        }
        gn3 gn3Var = this.o;
        gn3Var.w();
        try {
            this.p.W(this, gn3Var);
        } finally {
            gn3Var.v();
        }
    }

    @Override // com.aibrowser.runtime.p4
    public final boolean k() {
        return this.r.f.C;
    }

    @Override // com.aibrowser.runtime.p4
    public final void m(View view) {
        this.r.f.setCustomView(view);
        this.q = new WeakReference(view);
    }

    @Override // com.aibrowser.runtime.p4
    public final void n(int i) {
        o(this.r.a.getResources().getString(i));
    }

    @Override // com.aibrowser.runtime.p4
    public final void o(CharSequence charSequence) {
        this.r.f.setSubtitle(charSequence);
    }

    @Override // com.aibrowser.runtime.p4
    public final void p(int i) {
        q(this.r.a.getResources().getString(i));
    }

    @Override // com.aibrowser.runtime.p4
    public final void q(CharSequence charSequence) {
        this.r.f.setTitle(charSequence);
    }

    @Override // com.aibrowser.runtime.p4
    public final void r(boolean z) {
        this.l = z;
        this.r.f.setTitleOptional(z);
    }
}
