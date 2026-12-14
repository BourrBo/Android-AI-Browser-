package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rv5 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ k82 l;

    public /* synthetic */ rv5(k82 k82Var, byte b) {
        this.k = b;
        this.l = k82Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        k82 k82Var = this.l;
        switch (b) {
            case 0:
                jv5 jv5Var = (jv5) k82Var.A((pv5) obj);
                synchronized (sv5.c) {
                    sv5.d = sv5.d.f(jv5Var.g());
                }
                return jv5Var;
            default:
                Long l = (Long) obj;
                l.getClass();
                return k82Var.A(l);
        }
    }
}
