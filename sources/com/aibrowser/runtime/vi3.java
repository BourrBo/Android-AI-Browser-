package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vi3 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ i76 l;

    public /* synthetic */ vi3(i76 i76Var, byte b) {
        this.k = b;
        this.l = i76Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        i76 i76Var = this.l;
        switch (b) {
            case 0:
                i76Var.a(((c34) obj).a, lr0.J);
                break;
            case 1:
                ap4 ap4Var = (ap4) obj;
                i76Var.e(qu2.C(ap4Var, false));
                ap4Var.a();
                break;
            default:
                ap4 ap4Var2 = (ap4) obj;
                i76Var.e(qu2.C(ap4Var2, false));
                ap4Var2.a();
                break;
        }
        return nm6Var;
    }
}
