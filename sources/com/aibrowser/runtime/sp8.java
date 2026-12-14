package com.aibrowser.runtime;

import com.aibrowser.app.MainActivity;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class sp8 {
    public static final ed3 a(MainActivity mainActivity) {
        rd3 rd3Var = mainActivity.k;
        rd3Var.getClass();
        d45 d45Var = rd3Var.a;
        while (true) {
            ed3 ed3Var = (ed3) ((AtomicReference) d45Var.l).get();
            if (ed3Var != null) {
                return ed3Var;
            }
            y16 y16VarB = vp2.b();
            za1 za1Var = ui1.a;
            od2 od2Var = mk3.a;
            ed3 ed3Var2 = new ed3(rd3Var, t60.L(y16VarB, od2Var.p));
            AtomicReference atomicReference = (AtomicReference) d45Var.l;
            do {
                if (atomicReference.compareAndSet(null, ed3Var2)) {
                    qp2.U(ed3Var2, od2Var.p, null, new tu((byte) 9, null, ed3Var2), 2);
                    return ed3Var2;
                }
            } while (atomicReference.get() == null);
        }
    }
}
