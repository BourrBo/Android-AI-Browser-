package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pi5 implements f12 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ bj5 l;

    public /* synthetic */ pi5(bj5 bj5Var, byte b) {
        this.k = b;
        this.l = bj5Var;
    }

    @Override // com.aibrowser.runtime.f12
    public final Object d(Object obj, g11 g11Var) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        bj5 bj5Var = this.l;
        switch (b) {
            case 0:
                bj5Var.j();
                break;
            default:
                ob5 ob5Var = (ob5) obj;
                lv3 lv3Var = (lv3) bj5Var.l.getValue();
                lv3 lv3Var2 = bj5Var.p;
                if (ob5Var != null && lv3Var2 != null) {
                    bj5Var.e(lv3.a(lv3Var2, null, null, null, null, null, ob5Var, null, null, 223));
                } else if (ob5Var != null && lv3Var != null && lv3Var.f != ob5Var) {
                    bj5Var.e(lv3.a(lv3Var, null, null, null, null, null, ob5Var, null, null, 223));
                }
                break;
        }
        return nm6Var;
    }
}
