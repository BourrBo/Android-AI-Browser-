package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class pg3 extends gs6 {
    public static final ub1 c = new ub1((byte) 1);
    public final ax5 b = new ax5(0);

    @Override // com.aibrowser.runtime.gs6
    public final void d() {
        ax5 ax5Var = this.b;
        if (ax5Var.e() > 0) {
            ax5Var.f(0).getClass();
            zu3.c();
            return;
        }
        int i = ax5Var.n;
        Object[] objArr = ax5Var.m;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        ax5Var.n = 0;
        ax5Var.k = false;
    }
}
