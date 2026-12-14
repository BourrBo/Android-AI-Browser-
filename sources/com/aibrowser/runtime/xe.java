package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xe implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ qh1 l;

    public /* synthetic */ xe(qh1 qh1Var, byte b) {
        this.k = b;
        this.l = qh1Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        qh1 qh1Var = this.l;
        switch (b) {
            case 0:
                qh1Var.show();
                return new ze(qh1Var, (byte) 0);
            default:
                if (qh1Var.p.a) {
                    qh1Var.o.a();
                }
                return nm6.a;
        }
    }
}
