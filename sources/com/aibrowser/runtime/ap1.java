package com.aibrowser.runtime;

import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ap1 extends qp2 {
    public final /* synthetic */ bp1 i;

    public ap1(bp1 bp1Var) {
        this.i = bp1Var;
    }

    @Override // com.aibrowser.runtime.qp2
    public final void Z(Throwable th) {
        this.i.a.f(th);
    }

    @Override // com.aibrowser.runtime.qp2
    public final void c0(u51 u51Var) {
        bp1 bp1Var = this.i;
        bp1Var.c = u51Var;
        u51 u51Var2 = bp1Var.c;
        fp1 fp1Var = bp1Var.a;
        bp1Var.b = new kr(u51Var2, fp1Var.g, fp1Var.i, Build.VERSION.SDK_INT >= 34 ? mp1.a() : rl3.I());
        fp1 fp1Var2 = bp1Var.a;
        ArrayList arrayList = new ArrayList();
        fp1Var2.a.writeLock().lock();
        try {
            fp1Var2.c = (byte) 1;
            arrayList.addAll(fp1Var2.b);
            fp1Var2.b.clear();
            fp1Var2.a.writeLock().unlock();
            fp1Var2.d.post(new dp1(arrayList, fp1Var2.c, null));
        } catch (Throwable th) {
            fp1Var2.a.writeLock().unlock();
            throw th;
        }
    }
}
