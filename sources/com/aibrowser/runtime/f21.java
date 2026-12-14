package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f21 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ku3 l;

    public /* synthetic */ f21(ku3 ku3Var, byte b) {
        this.k = b;
        this.l = ku3Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        ku3 ku3Var = this.l;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) ku3Var.getValue();
                bool.booleanValue();
                return bool;
            case 1:
                return (y93) ((z72) ku3Var.getValue()).a();
            case 2:
                return new ya3((k82) ku3Var.getValue());
            case 3:
                o53 o53Var = (o53) ku3Var.getValue();
                if (o53Var != null) {
                    return o53Var;
                }
                ul2.d("Required value was null.");
                lw.m();
                return null;
            default:
                ku3Var.setValue(Boolean.FALSE);
                return nm6.a;
        }
    }
}
