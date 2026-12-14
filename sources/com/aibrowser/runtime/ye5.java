package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ye5 extends r5 implements o82 {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ye5(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.r = b;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.r;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.k;
        switch (b) {
            case 0:
                af5 af5Var = (af5) obj3;
                qp2.U(af5Var.T.c(), null, null, new v1(af5Var, ((sq6) obj).a, null, (byte) 2), 3);
                break;
            default:
                af5 af5Var2 = (af5) obj3;
                qp2.U(af5Var2.T.c(), null, null, new v1(af5Var2, ((sq6) obj).a, null, (byte) 3), 3);
                break;
        }
        return nm6Var;
    }
}
