package com.aibrowser.runtime;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bb1 implements tx4 {
    public final tx4 a;
    public final tx4 b;
    public final kd5 c;
    public final tx4 d;
    public final tx4 e;

    public bb1(tx4 tx4Var, tx4 tx4Var2, kd5 kd5Var, tx4 tx4Var3, tx4 tx4Var4) {
        this.a = tx4Var;
        this.b = tx4Var2;
        this.c = kd5Var;
        this.d = tx4Var3;
        this.e = tx4Var4;
    }

    @Override // com.aibrowser.runtime.tx4
    public final Object get() {
        return new ab1((Executor) this.a.get(), (no3) this.b.get(), (oz5) this.c.get(), (za5) this.d.get(), (za5) this.e.get());
    }
}
