package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ey1 implements ax1 {
    @Override // com.aibrowser.runtime.ax1
    public final int a() {
        return 3;
    }

    @Override // com.aibrowser.runtime.ax1
    public final int b(ak0 ak0Var, ak0 ak0Var2, uq3 uq3Var) {
        ak0Var.getClass();
        ak0Var2.getClass();
        if (!(ak0Var2 instanceof su4) || !(ak0Var instanceof su4)) {
            return 3;
        }
        su4 su4Var = (su4) ak0Var2;
        su4 su4Var2 = (su4) ak0Var;
        if (!qp2.o(su4Var.getName(), su4Var2.getName())) {
            return 3;
        }
        if (xl8.a(su4Var) && xl8.a(su4Var2)) {
            return 1;
        }
        return (xl8.a(su4Var) || xl8.a(su4Var2)) ? 2 : 3;
    }
}
