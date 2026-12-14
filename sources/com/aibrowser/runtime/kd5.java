package com.aibrowser.runtime;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kd5 implements tx4 {
    public final /* synthetic */ byte a;
    public final tx4 b;
    public final tx4 c;
    public final tx4 d;

    public /* synthetic */ kd5(tx4 tx4Var, tx4 tx4Var2, tx4 tx4Var3, byte b) {
        this.a = b;
        this.b = tx4Var;
        this.c = tx4Var2;
        this.d = tx4Var3;
    }

    @Override // com.aibrowser.runtime.tx4
    public final Object get() {
        byte b = this.a;
        tx4 tx4Var = this.d;
        tx4 tx4Var2 = this.c;
        tx4 tx4Var3 = this.b;
        switch (b) {
            case 0:
                return new oz5((Context) tx4Var3.get(), (za5) tx4Var2.get(), (f00) ((rv1) tx4Var).get(), (byte) 15);
            default:
                return new bh6(new nr5(), new qd5((byte) 3), (ab1) ((bb1) tx4Var3).get(), (zz) ((un6) tx4Var2).get(), (o) ((xx6) tx4Var).get());
        }
    }
}
