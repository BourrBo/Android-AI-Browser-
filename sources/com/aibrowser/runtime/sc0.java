package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sc0 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ j15 l;

    public /* synthetic */ sc0(j15 j15Var, byte b) {
        this.k = b;
        this.l = j15Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        j15 j15Var = this.l;
        ap4 ap4Var = (ap4) obj;
        float fFloatValue = ((Float) obj2).floatValue();
        switch (b) {
            case 0:
                ap4Var.getClass();
                j15Var.k += fFloatValue;
                break;
            default:
                ap4Var.a();
                j15Var.k = fFloatValue;
                break;
        }
        return nm6Var;
    }
}
