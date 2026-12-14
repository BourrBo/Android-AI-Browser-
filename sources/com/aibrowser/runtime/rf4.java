package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rf4 implements f12 {
    public final /* synthetic */ f12 k;
    public final /* synthetic */ int l;

    public rf4(f12 f12Var, int i) {
        this.k = f12Var;
        this.l = i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.aibrowser.runtime.f12
    public final Object d(Object obj, g11 g11Var) {
        qf4 qf4Var;
        if (g11Var instanceof qf4) {
            qf4Var = (qf4) g11Var;
            int i = qf4Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                qf4Var.l = i - Integer.MIN_VALUE;
            } else {
                qf4Var = new qf4(this, g11Var);
            }
        } else {
            qf4Var = new qf4(this, g11Var);
        }
        Object obj2 = qf4Var.k;
        int i2 = qf4Var.l;
        if (i2 == 0) {
            et2.M(obj2);
            ta2 ta2Var = new ta2(this.l, (ft6) obj);
            qf4Var.l = 1;
            Object objD = this.k.d(ta2Var, qf4Var);
            e31 e31Var = e31.k;
            if (objD == e31Var) {
                return e31Var;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj2);
        }
        return nm6.a;
    }
}
