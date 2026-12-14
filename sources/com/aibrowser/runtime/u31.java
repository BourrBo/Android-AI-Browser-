package com.aibrowser.runtime;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class u31 implements og6 {
    public final tg6 a;
    public final cj2 b;
    public final int c;

    public u31(tg6 tg6Var, cj2 cj2Var, int i) {
        this.a = tg6Var;
        this.b = cj2Var;
        this.c = i;
        if (i > 0) {
            return;
        }
        lw.n("durationMillis must be > 0.");
        throw null;
    }

    @Override // com.aibrowser.runtime.og6
    public final void a() {
        tg6 tg6Var = this.a;
        Drawable drawable = tg6Var.getDrawable();
        cj2 cj2Var = this.b;
        ni2 ni2VarJ = cj2Var.j();
        boolean z = cj2Var instanceof t16;
        r31 r31Var = new r31(drawable, ni2VarJ != null ? gl8.a(ni2VarJ, tg6Var.getView().getResources()) : null, cj2Var.k().p, this.c, (z && ((t16) cj2Var).g) ? false : true);
        if (z) {
            tg6Var.onSuccess(gl8.b(r31Var));
        } else if (cj2Var instanceof qu1) {
            tg6Var.onError(gl8.b(r31Var));
        } else {
            bv1.p();
        }
    }
}
