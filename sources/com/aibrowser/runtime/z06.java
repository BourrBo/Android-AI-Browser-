package com.aibrowser.runtime;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class z06 extends gn3 implements SubMenu {
    public final mn3 A;
    public final gn3 z;

    public z06(Context context, gn3 gn3Var, mn3 mn3Var) {
        super(context);
        this.z = gn3Var;
        this.A = mn3Var;
    }

    @Override // com.aibrowser.runtime.gn3
    public final boolean d(mn3 mn3Var) {
        return this.z.d(mn3Var);
    }

    @Override // com.aibrowser.runtime.gn3
    public final boolean e(gn3 gn3Var, MenuItem menuItem) {
        return super.e(gn3Var, menuItem) || this.z.e(gn3Var, menuItem);
    }

    @Override // com.aibrowser.runtime.gn3
    public final boolean f(mn3 mn3Var) {
        return this.z.f(mn3Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // com.aibrowser.runtime.gn3
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return ps4.h(i, "android:menu:actionviewstates:");
    }

    @Override // com.aibrowser.runtime.gn3
    public final gn3 k() {
        return this.z.k();
    }

    @Override // com.aibrowser.runtime.gn3
    public final boolean m() {
        return this.z.m();
    }

    @Override // com.aibrowser.runtime.gn3
    public final boolean n() {
        return this.z.n();
    }

    @Override // com.aibrowser.runtime.gn3
    public final boolean o() {
        return this.z.o();
    }

    @Override // com.aibrowser.runtime.gn3, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }

    @Override // com.aibrowser.runtime.gn3, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.z.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.A.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        u(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        u(i, null, 0, null, null);
        return this;
    }
}
