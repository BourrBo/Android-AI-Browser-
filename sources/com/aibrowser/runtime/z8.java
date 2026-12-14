package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class z8 implements f12 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ e9 l;

    public /* synthetic */ z8(e9 e9Var, byte b) {
        this.k = b;
        this.l = e9Var;
    }

    @Override // com.aibrowser.runtime.f12
    public final Object d(Object obj, g11 g11Var) {
        Object value;
        Object value2;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        e9 e9Var = this.l;
        switch (b) {
            case 0:
                y9 y9Var = (y9) obj;
                xy5 xy5Var = e9Var.f;
                do {
                    value = xy5Var.getValue();
                } while (!xy5Var.h(value, y8.a((y8) value, null, null, null, null, y9Var, false, null, 223)));
                break;
            default:
                o9 o9Var = (o9) obj;
                xy5 xy5Var2 = e9Var.f;
                do {
                    value2 = xy5Var2.getValue();
                } while (!xy5Var2.h(value2, y8.a((y8) value2, null, null, o9Var, null, null, false, null, 251)));
                break;
        }
        return nm6Var;
    }
}
