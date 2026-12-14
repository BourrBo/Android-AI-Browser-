package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l80 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ z01 l;
    public final /* synthetic */ String m;

    public /* synthetic */ l80(z01 z01Var, String str, byte b) {
        this.k = b;
        this.l = z01Var;
        this.m = str;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        String str = this.m;
        z01 z01Var = this.l;
        switch (b) {
            case 0:
                z01Var.b.A(str);
                break;
            case 1:
                z01Var.f.A(str);
                break;
            case 2:
                z01Var.b.A(str);
                break;
            case 3:
                z01Var.c.A(str);
                break;
            case 4:
                z01Var.d.A(str);
                break;
            default:
                z01Var.f.A(str);
                break;
        }
        return nm6Var;
    }
}
