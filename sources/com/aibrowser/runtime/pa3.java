package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pa3 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ nb3 l;

    public /* synthetic */ pa3(nb3 nb3Var, byte b) {
        this.k = b;
        this.l = nb3Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        int i;
        byte b = this.k;
        nb3 nb3Var = this.l;
        switch (b) {
            case 0:
                i = nb3Var.j().o;
                break;
            default:
                i = ((fb3) nb3Var.f.getValue()).k;
                break;
        }
        return Integer.valueOf(i);
    }
}
