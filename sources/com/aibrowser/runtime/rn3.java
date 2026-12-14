package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rn3 implements k82 {
    public final /* synthetic */ byte k = 1;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    public /* synthetic */ rn3(kd2 kd2Var, l15 l15Var, l15 l15Var2, ra6 ra6Var, boolean z) {
        this.m = l15Var;
        this.n = ra6Var;
        this.l = z;
        this.o = kd2Var;
        this.p = l15Var2;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        float fFloatValue;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.p;
        Object obj3 = this.o;
        boolean z = this.l;
        Object obj4 = this.n;
        Object obj5 = this.m;
        switch (b) {
            case 0:
                hi4 hi4Var = ((lu3) obj5).c;
                ku3 ku3Var = (ku3) obj4;
                uy5 uy5Var = (uy5) obj3;
                uy5 uy5Var2 = (uy5) obj2;
                p65 p65Var = (p65) obj;
                float fFloatValue2 = 0.8f;
                float fFloatValue3 = 1.0f;
                if (z) {
                    fFloatValue = ((Boolean) hi4Var.getValue()).booleanValue() ? 1.0f : 0.8f;
                } else {
                    fFloatValue = ((Number) uy5Var.getValue()).floatValue();
                }
                p65Var.f(fFloatValue);
                if (!z) {
                    fFloatValue2 = ((Number) uy5Var.getValue()).floatValue();
                } else if (((Boolean) hi4Var.getValue()).booleanValue()) {
                    fFloatValue2 = 1.0f;
                }
                p65Var.g(fFloatValue2);
                if (!z) {
                    fFloatValue3 = ((Number) uy5Var2.getValue()).floatValue();
                } else if (!((Boolean) hi4Var.getValue()).booleanValue()) {
                    fFloatValue3 = 0.0f;
                }
                p65Var.c(fFloatValue3);
                p65Var.p(((wf6) ku3Var.getValue()).a);
                break;
            case 1:
                pv3 pv3Var = (pv3) obj;
                pv3Var.getClass();
                ((i15) obj5).k = true;
                ((i15) obj4).k = true;
                ((wv3) obj3).l(pv3Var, z, (uw) obj2);
                break;
            default:
                ra6 ra6Var = (ra6) obj4;
                long jA = ll5.a(ra6Var.p(z));
                ((l15) obj5).k = jA;
                ra6Var.C((kd2) obj3, jA);
                ((l15) obj2).k = 0L;
                ra6Var.w = -1;
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ rn3(i15 i15Var, i15 i15Var2, wv3 wv3Var, boolean z, uw uwVar) {
        this.m = i15Var;
        this.n = i15Var2;
        this.o = wv3Var;
        this.l = z;
        this.p = uwVar;
    }

    public /* synthetic */ rn3(boolean z, lu3 lu3Var, ku3 ku3Var, mg6 mg6Var, mg6 mg6Var2) {
        this.l = z;
        this.m = lu3Var;
        this.n = ku3Var;
        this.o = mg6Var;
        this.p = mg6Var2;
    }
}
