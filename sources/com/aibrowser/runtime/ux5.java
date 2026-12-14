package com.aibrowser.runtime;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ux5 extends p4 implements en3 {
    public Context n;
    public ActionBarContextView o;
    public eh0 p;
    public WeakReference q;
    public boolean r;
    public gn3 s;

    @Override // com.aibrowser.runtime.en3
    public final boolean F(gn3 gn3Var, MenuItem menuItem) {
        return ((o) this.p.l).C(this, menuItem);
    }

    @Override // com.aibrowser.runtime.p4
    public final void b() {
        if (this.r) {
            return;
        }
        this.r = true;
        this.p.V(this);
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
        return this.s;
    }

    @Override // com.aibrowser.runtime.p4
    public final MenuInflater f() {
        return new d26(this.o.getContext());
    }

    @Override // com.aibrowser.runtime.p4
    public final CharSequence g() {
        return this.o.getSubtitle();
    }

    @Override // com.aibrowser.runtime.p4
    public final CharSequence h() {
        return this.o.getTitle();
    }

    @Override // com.aibrowser.runtime.en3
    public final void i(gn3 gn3Var) {
        j();
        l4 l4Var = this.o.n;
        if (l4Var != null) {
            l4Var.l();
        }
    }

    @Override // com.aibrowser.runtime.p4
    public final void j() {
        this.p.W(this, this.s);
    }

    @Override // com.aibrowser.runtime.p4
    public final boolean k() {
        return this.o.C;
    }

    @Override // com.aibrowser.runtime.p4
    public final void m(View view) {
        this.o.setCustomView(view);
        this.q = view != null ? new WeakReference(view) : null;
    }

    @Override // com.aibrowser.runtime.p4
    public final void n(int i) {
        o(this.n.getString(i));
    }

    @Override // com.aibrowser.runtime.p4
    public final void o(CharSequence charSequence) {
        this.o.setSubtitle(charSequence);
    }

    @Override // com.aibrowser.runtime.p4
    public final void p(int i) {
        q(this.n.getString(i));
    }

    @Override // com.aibrowser.runtime.p4
    public final void q(CharSequence charSequence) {
        this.o.setTitle(charSequence);
    }

    @Override // com.aibrowser.runtime.p4
    public final void r(boolean z) {
        this.l = z;
        this.o.setTitleOptional(z);
    }
}
