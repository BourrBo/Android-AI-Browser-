package com.aibrowser.runtime;

import com.aibrowser.app.MainActivity;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class yw0 extends k0 {
    public final hi4 t;
    public boolean u;

    public yw0(MainActivity mainActivity) {
        super(mainActivity);
        this.t = ip2.A(null);
    }

    @Override // com.aibrowser.runtime.k0
    public final void a(int i, z92 z92Var) {
        z92Var.X(420213850);
        int i2 = (z92Var.h(this) ? 4 : 2) | i;
        if (z92Var.N(i2 & 1, (i2 & 3) != 2)) {
            o82 o82Var = (o82) this.t.getValue();
            if (o82Var == null) {
                z92Var.W(-1238823553);
            } else {
                z92Var.W(98585282);
                o82Var.invoke(z92Var, 0);
            }
            z92Var.p(false);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new i0(this, i, (byte) 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return yw0.class.getName();
    }

    @Override // com.aibrowser.runtime.k0
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.u;
    }

    public final void setContent(o82 o82Var) {
        this.u = true;
        this.t.setValue(o82Var);
        if (isAttachedToWindow() || getComposeViewContext$ui() != null) {
            e();
        }
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }
}
