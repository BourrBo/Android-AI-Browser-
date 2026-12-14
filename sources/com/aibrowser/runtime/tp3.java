package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tp3 implements z72 {
    public final /* synthetic */ byte k = 0;
    public final /* synthetic */ xq5 l;
    public final /* synthetic */ z72 m;
    public final /* synthetic */ d31 n;

    public /* synthetic */ tp3(xq5 xq5Var, d31 d31Var, z72 z72Var) {
        this.l = xq5Var;
        this.n = d31Var;
        this.m = z72Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        d31 d31Var = this.n;
        z72 z72Var = this.m;
        xq5 xq5Var = this.l;
        switch (b) {
            case 0:
                if (((Boolean) xq5Var.c.d.A(yq5.k)).booleanValue()) {
                    qp2.U(d31Var, null, null, new wp3(xq5Var, null, (byte) 3), 3).j(new vp3(xq5Var, z72Var, (byte) 0));
                }
                break;
            default:
                int iOrdinal = ((yq5) xq5Var.c.g.getValue()).ordinal();
                if (iOrdinal == 1) {
                    z72Var.a();
                } else if (iOrdinal == 2) {
                    qp2.U(d31Var, null, null, new wp3(xq5Var, null, (byte) 4), 3);
                } else {
                    qp2.U(d31Var, null, null, new wp3(xq5Var, null, (byte) 5), 3);
                }
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ tp3(xq5 xq5Var, z72 z72Var, d31 d31Var) {
        this.l = xq5Var;
        this.m = z72Var;
        this.n = d31Var;
    }
}
