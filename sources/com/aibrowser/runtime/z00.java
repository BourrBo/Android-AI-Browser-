package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z00 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ z72 m;

    public /* synthetic */ z00(boolean z, z72 z72Var) {
        this.k = (byte) 1;
        this.l = z;
        this.m = z72Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        z72 z72Var = this.m;
        nm6 nm6Var = nm6.a;
        boolean z = this.l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                f98.b(z, z72Var, (z92) obj, hw2.z(1));
                break;
            case 1:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else if (!z) {
                    z92Var.W(1260124323);
                    z92Var.p(false);
                } else {
                    z92Var.W(1260015730);
                    y75.a(this.m, null, false, null, null, null, null, null, fl7.c, z92Var, 805306368, 510);
                    z92Var.p(false);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                bt7.b(z, z72Var, (z92) obj, hw2.z(1));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ z00(boolean z, z72 z72Var, int i, byte b) {
        this.k = b;
        this.l = z;
        this.m = z72Var;
    }
}
