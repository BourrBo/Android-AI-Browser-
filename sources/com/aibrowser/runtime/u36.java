package com.aibrowser.runtime;

import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class u36 extends xm2 {
    public k82 B;
    public qw6 C;

    @Override // com.aibrowser.runtime.sm2, com.aibrowser.runtime.kq3
    public final void W0() {
        View viewA = hf8.a(this);
        WeakHashMap weakHashMap = qw6.w;
        qw6 qw6VarW = hq2.w(viewA);
        qw6VarW.a(viewA);
        jv6 jv6Var = (jv6) this.B.A(qw6VarW);
        if (!qp2.o(jv6Var, this.A)) {
            this.A = jv6Var;
            f1();
        }
        this.C = qw6VarW;
        super.W0();
    }

    @Override // com.aibrowser.runtime.sm2, com.aibrowser.runtime.kq3
    public final void X0() {
        View viewA = hf8.a(this);
        qw6 qw6Var = this.C;
        if (qw6Var != null) {
            int i = qw6Var.u - 1;
            qw6Var.u = i;
            if (i == 0) {
                WeakHashMap weakHashMap = xr6.a;
                rr6.c(viewA, null);
                sv6.a(viewA, null);
                viewA.removeOnAttachStateChangeListener(qw6Var.v);
            }
        }
        super.X0();
    }
}
