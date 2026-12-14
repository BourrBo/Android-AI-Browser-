package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sa3 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ va3 l;

    public /* synthetic */ sa3(va3 va3Var, byte b) {
        this.k = b;
        this.l = va3Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        va3 va3Var = this.l;
        switch (b) {
            case 0:
                y93 y93Var = (y93) va3Var.y.a();
                int iA = y93Var.a();
                int i = 0;
                while (i < iA) {
                    if (y93Var.b(i).equals(obj)) {
                        return Integer.valueOf(i);
                    }
                    i++;
                }
                i = -1;
                return Integer.valueOf(i);
            default:
                int iIntValue = ((Integer) obj).intValue();
                y93 y93Var2 = (y93) va3Var.y.a();
                if (iIntValue < 0 || iIntValue >= y93Var2.a()) {
                    ul2.a("Can't scroll to index " + iIntValue + ", it is out of bounds [0, " + y93Var2.a() + ")");
                }
                qp2.U(va3Var.S0(), null, null, new ua3(va3Var, iIntValue, null), 3);
                return Boolean.TRUE;
        }
    }
}
