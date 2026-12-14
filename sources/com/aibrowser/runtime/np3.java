package com.aibrowser.runtime;

import android.content.Context;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class np3 extends k0 implements oh1 {
    public final Window t;
    public final hi4 u;
    public boolean v;

    public np3(Context context, Window window) {
        super(context);
        this.t = window;
        this.u = ip2.A(wv0.a);
    }

    @Override // com.aibrowser.runtime.k0
    public final void a(int i, z92 z92Var) {
        z92Var.X(576708319);
        int i2 = (z92Var.h(this) ? 4 : 2) | i;
        if (z92Var.N(i2 & 1, (i2 & 3) != 2)) {
            ((o82) this.u.getValue()).invoke(z92Var, 0);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new ik3(this, i, (byte) 24);
        }
    }

    @Override // com.aibrowser.runtime.k0
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.v;
    }

    @Override // com.aibrowser.runtime.oh1
    public final Window getWindow() {
        return this.t;
    }
}
