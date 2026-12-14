package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qn4 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ku3 l;

    public /* synthetic */ qn4(ku3 ku3Var, byte b) {
        this.k = b;
        this.l = ku3Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        ku3 ku3Var = this.l;
        switch (b) {
            case 0:
                ku3Var.setValue((o53) obj);
                return nm6.a;
            default:
                Float f = (Float) obj;
                f.getClass();
                return Float.valueOf(((Number) ((k82) ku3Var.getValue()).A(f)).floatValue());
        }
    }
}
