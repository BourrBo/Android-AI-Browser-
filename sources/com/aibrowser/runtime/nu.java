package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nu implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ int n;
    public final /* synthetic */ w82 o;

    public /* synthetic */ nu(boolean z, boolean z2, w82 w82Var, int i, byte b) {
        this.k = b;
        this.l = z;
        this.m = z2;
        this.o = w82Var;
        this.n = i;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        int i = this.n;
        w82 w82Var = this.o;
        boolean z = this.m;
        boolean z2 = this.l;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                g85.f(z2, z, (k82) w82Var, (z92) obj, hw2.z(i | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                uc0.F(z2, z, (z72) w82Var, (z92) obj, hw2.z(i | 1));
                break;
        }
        return nm6Var;
    }
}
