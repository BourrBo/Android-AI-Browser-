package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zi8 implements ux4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ os5 b;

    public /* synthetic */ zi8(os5 os5Var, byte b) {
        this.a = b;
        this.b = os5Var;
    }

    @Override // com.aibrowser.runtime.ux4
    public final Object get() {
        byte b = this.a;
        os5 os5Var = this.b;
        switch (b) {
            case 0:
                return os5Var.g(new cr1("json"), pc2.y);
            case 1:
                return os5Var.g(new cr1("proto"), qe0.w);
            case 2:
                return os5Var.g(new cr1("json"), sr8.x);
            case 3:
                return os5Var.g(new cr1("proto"), pm8.z);
            case 4:
                return os5Var.g(new cr1("json"), new pb5((byte) 8));
            default:
                return os5Var.g(new cr1("proto"), new nb5((byte) 8));
        }
    }
}
