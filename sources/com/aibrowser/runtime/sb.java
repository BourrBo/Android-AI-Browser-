package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sb implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ac l;

    public /* synthetic */ sb(ac acVar, byte b) {
        this.k = b;
        this.l = acVar;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        ac acVar = this.l;
        switch (b) {
            case 0:
                Object value = acVar.k.getValue();
                if (value != null) {
                    return value;
                }
                float fG = acVar.i.g();
                boolean zIsNaN = Float.isNaN(fG);
                hi4 hi4Var = acVar.g;
                return !zIsNaN ? acVar.c(fG, 0.0f, hi4Var.getValue()) : hi4Var.getValue();
            case 1:
                Object value2 = acVar.k.getValue();
                if (value2 != null) {
                    return value2;
                }
                float fG2 = acVar.i.g();
                boolean zIsNaN2 = Float.isNaN(fG2);
                hi4 hi4Var2 = acVar.g;
                if (zIsNaN2) {
                    return hi4Var2.getValue();
                }
                Object value3 = hi4Var2.getValue();
                yk3 yk3VarD = acVar.d();
                float fD = yk3VarD.d(value3);
                if (fD != fG2 && !Float.isNaN(fD)) {
                    if (fD < fG2) {
                        Object objB = yk3VarD.b(fG2, true);
                        if (objB != null) {
                            return objB;
                        }
                    } else {
                        Object objB2 = yk3VarD.b(fG2, false);
                        if (objB2 != null) {
                            return objB2;
                        }
                    }
                }
                return value3;
            case 2:
                return acVar.d();
            default:
                return new gh4(acVar.d(), acVar.h.getValue());
        }
    }
}
