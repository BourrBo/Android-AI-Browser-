package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r60 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ xq5 l;

    public /* synthetic */ r60(xq5 xq5Var, byte b) {
        this.k = b;
        this.l = xq5Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        xq5 xq5Var = this.l;
        p65 p65Var = (p65) obj;
        switch (b) {
            case 0:
                ac acVar = xq5Var.c;
                float fG = acVar.i.g();
                float fC = acVar.d().c();
                float f = fG < fC ? fC - fG : 0.0f;
                p65Var.g(f > 0.0f ? (Float.intBitsToFloat((int) (p65Var.B & 4294967295L)) + f) / Float.intBitsToFloat((int) (p65Var.B & 4294967295L)) : 1.0f);
                p65Var.p(qu2.f(0.5f, 0.0f));
                break;
            default:
                ac acVar2 = xq5Var.c;
                float fG2 = acVar2.i.g();
                float fC2 = acVar2.d().c();
                float f2 = fG2 < fC2 ? fC2 - fG2 : 0.0f;
                p65Var.g(f2 > 0.0f ? 1.0f / ((Float.intBitsToFloat((int) (p65Var.B & 4294967295L)) + f2) / Float.intBitsToFloat((int) (4294967295L & p65Var.B))) : 1.0f);
                p65Var.p(qu2.f(0.5f, 0.0f));
                break;
        }
        return nm6Var;
    }
}
