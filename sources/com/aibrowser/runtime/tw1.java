package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tw1 implements o82 {
    public final /* synthetic */ byte k = 1;
    public final /* synthetic */ Object l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ Object o;

    public /* synthetic */ tw1(r90 r90Var, boolean z, boolean z2, k82 k82Var, int i) {
        this.o = r90Var;
        this.m = z;
        this.n = z2;
        this.l = k82Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.l;
        Object obj4 = this.o;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                om7.a((r90) obj4, this.m, this.n, (k82) obj3, (z92) obj, hw2.z(1));
                break;
            case 1:
                k82 k82Var = (k82) obj3;
                ku3 ku3Var = (ku3) obj4;
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    boolean zF = z92Var.f(k82Var);
                    Object objK = z92Var.K();
                    if (zF || objK == dx0.a) {
                        objK = new uo5(k82Var, ku3Var, (byte) 0);
                        z92Var.g0(objK);
                    }
                    y75.a((z72) objK, null, this.m, null, null, null, null, null, ds3.e0(847667791, new cu((byte) 4, this.n), z92Var), z92Var, 805306368, 506);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                ds3.j(this.m, this.n, (z72) obj4, (mo5) obj3, (z92) obj, hw2.z(1));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ tw1(k82 k82Var, boolean z, ku3 ku3Var, boolean z2) {
        this.l = k82Var;
        this.m = z;
        this.o = ku3Var;
        this.n = z2;
    }

    public /* synthetic */ tw1(boolean z, boolean z2, z72 z72Var, mo5 mo5Var, int i) {
        this.m = z;
        this.n = z2;
        this.o = z72Var;
        this.l = mo5Var;
    }
}
