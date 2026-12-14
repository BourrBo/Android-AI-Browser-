package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jc0 implements o82 {
    public final /* synthetic */ byte k = 0;
    public final /* synthetic */ w80 l;

    public /* synthetic */ jc0(w80 w80Var) {
        this.l = w80Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        w80 w80Var = this.l;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    lq3 lq3VarX = ds3.X(iq3.k, 12.0f, 16.0f);
                    boolean zF = z92Var.f(w80Var);
                    Object objK = z92Var.K();
                    if (zF || objK == dx0.a) {
                        objK = new f0(w80Var, (byte) 16);
                        z92Var.g0(objK);
                    }
                    qu2.b(lq3VarX, null, null, null, null, null, false, null, (k82) objK, z92Var, 6, 510);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                uc0.c(w80Var, (z92) obj, hw2.z(1));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ jc0(w80 w80Var, int i) {
        this.l = w80Var;
    }
}
