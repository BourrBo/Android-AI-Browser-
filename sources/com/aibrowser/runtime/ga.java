package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ga implements f12 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ha l;

    public /* synthetic */ ga(ha haVar, byte b) {
        this.k = b;
        this.l = haVar;
    }

    @Override // com.aibrowser.runtime.f12
    public final Object d(Object obj, g11 g11Var) {
        Object value;
        Object value2;
        fa faVar;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        ha haVar = this.l;
        switch (b) {
            case 0:
                o9 o9Var = (o9) obj;
                xy5 xy5Var = haVar.c;
                do {
                    value = xy5Var.getValue();
                } while (!xy5Var.h(value, fa.a((fa) value, o9Var, null, false, null, 14)));
                break;
            default:
                ba baVar = (ba) obj;
                if (baVar instanceof z9) {
                    xy5 xy5Var2 = haVar.c;
                    do {
                        value2 = xy5Var2.getValue();
                        faVar = (fa) value2;
                    } while (!xy5Var2.h(value2, fa.a(faVar, null, ps4.k(faVar.b, ((z9) baVar).a), false, null, 13)));
                }
                break;
        }
        return nm6Var;
    }
}
