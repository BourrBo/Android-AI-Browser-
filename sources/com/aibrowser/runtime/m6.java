package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m6 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ lw3 l;

    public /* synthetic */ m6(lw3 lw3Var, byte b) {
        this.k = b;
        this.l = lw3Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        lw3 lw3Var = this.l;
        String str = (String) obj;
        switch (b) {
            case 0:
                str.getClass();
                lw3.a(lw3Var, new p24(str));
                break;
            case 1:
                str.getClass();
                lw3.a(lw3Var, new ig5(str));
                break;
            default:
                str.getClass();
                lw3.a(lw3Var, new ig5(str));
                break;
        }
        return nm6Var;
    }
}
