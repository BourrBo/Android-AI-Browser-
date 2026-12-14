package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dd6 {
    public final u21 a;
    public final Object[] b;
    public final xc6[] c;
    public int d;

    public dd6(int i, u21 u21Var) {
        this.a = u21Var;
        this.b = new Object[i];
        this.c = new xc6[i];
    }

    public final void a(xc6 xc6Var, Object obj) {
        int i = this.d;
        this.b[i] = obj;
        this.d = i + 1;
        this.c[i] = xc6Var;
    }

    public final void b(u21 u21Var) {
        xc6[] xc6VarArr = this.c;
        int length = xc6VarArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            xc6 xc6Var = xc6VarArr[length];
            xc6Var.getClass();
            xc6Var.P(this.b[length]);
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }
}
