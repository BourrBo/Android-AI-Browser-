package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ni implements k82 {
    public final /* synthetic */ byte k = 0;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ long m;
    public final /* synthetic */ Object n;

    public /* synthetic */ ni(long j, z72 z72Var, boolean z) {
        this.m = j;
        this.n = z72Var;
        this.l = z;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) throws Exception {
        byte b = this.k;
        Object obj2 = this.n;
        long j = this.m;
        boolean z = this.l;
        switch (b) {
            case 0:
                xi0 xi0Var = (xi0) obj;
                return xi0Var.b(new gi((z72) obj2, z, f78.e(xi0Var, Float.intBitsToFloat((int) (xi0Var.k.h() >> 32)) / 2.0f), new g50(j, 5)));
            default:
                String str = (String) obj2;
                va5 va5Var = (va5) obj;
                va5Var.getClass();
                ab5 ab5VarD0 = va5Var.d0("UPDATE search_connectors SET enabled = ?, updatedAt = ? WHERE id = ?");
                try {
                    ab5VarD0.c(z ? 1L : 0L, 1);
                    ab5VarD0.c(j, 2);
                    ab5VarD0.u(3, str);
                    ab5VarD0.Y();
                    return nm6.a;
                } finally {
                    ab5VarD0.close();
                }
        }
    }

    public /* synthetic */ ni(boolean z, long j, String str) {
        this.l = z;
        this.m = j;
        this.n = str;
    }
}
