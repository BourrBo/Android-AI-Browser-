package com.aibrowser.runtime;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class un6 implements tx4 {
    public final tx4 a;
    public final tx4 b;
    public final tx4 c;
    public final kd5 d;
    public final tx4 e;
    public final tx4 f;

    public un6(tx4 tx4Var, tx4 tx4Var2, tx4 tx4Var3, kd5 kd5Var, tx4 tx4Var4, tx4 tx4Var5) {
        this.a = tx4Var;
        this.b = tx4Var2;
        this.c = tx4Var3;
        this.d = kd5Var;
        this.e = tx4Var4;
        this.f = tx4Var5;
    }

    @Override // com.aibrowser.runtime.tx4
    public final Object get() {
        return new zz((Context) this.a.get(), (no3) this.b.get(), (za5) this.c.get(), (oz5) this.d.get(), (Executor) this.e.get(), (za5) this.f.get(), new nr5());
    }
}
