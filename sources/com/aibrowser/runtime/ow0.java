package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ow0 extends RuntimeException {
    public final tt3 k;
    public final tt3 l;
    public final dt3 m;
    public final int n;

    public ow0(tt3 tt3Var, tt3 tt3Var2, dt3 dt3Var, int i, Exception exc) {
        super(exc);
        this.k = tt3Var;
        this.l = tt3Var2;
        this.m = dt3Var;
        this.n = i;
    }

    @Override // java.lang.Throwable
    public final String getMessage() throws IOException {
        List listV;
        gn5 gn5VarP = vp2.p(new nw0(this, null));
        if (gn5VarP.hasNext()) {
            Object next = gn5VarP.next();
            if (gn5VarP.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (gn5VarP.hasNext()) {
                    arrayList.add(gn5VarP.next());
                }
                listV = arrayList;
            } else {
                listV = qp2.V(next);
            }
        } else {
            listV = lq1.k;
        }
        return k06.O("\n            |Failed to execute op number " + this.n + ":\n            |" + is0.L0(is0.f1(50, listV), "\n", null, null, null, 62) + "\n            ");
    }
}
