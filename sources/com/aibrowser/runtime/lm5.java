package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lm5 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ String l;

    public /* synthetic */ lm5(String str, byte b) {
        this.k = b;
        this.l = str;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        String str = this.l;
        um5 um5Var = (um5) obj;
        switch (b) {
            case 0:
                sm5.g(um5Var, str);
                break;
            default:
                yz2[] yz2VarArr = sm5.a;
                um5Var.a(rm5.O, str);
                break;
        }
        return nm6Var;
    }
}
