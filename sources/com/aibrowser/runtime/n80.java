package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n80 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ z01 l;
    public final /* synthetic */ String m;
    public final /* synthetic */ s80 n;

    public /* synthetic */ n80(z01 z01Var, String str, s80 s80Var, byte b) {
        this.k = b;
        this.l = z01Var;
        this.m = str;
        this.n = s80Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        s80 s80Var = this.n;
        String str = this.m;
        z01 z01Var = this.l;
        switch (b) {
            case 0:
                z01Var.g.invoke(str, s80Var.d);
                break;
            default:
                z01Var.g.invoke(str, s80Var.d);
                break;
        }
        return nm6Var;
    }
}
