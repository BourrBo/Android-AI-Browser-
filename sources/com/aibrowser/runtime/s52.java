package com.aibrowser.runtime;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s52 extends w45 {
    public static final im3 d;
    public final List b;
    public final List c;

    static {
        m35 m35Var = im3.d;
        d = oq8.a("application/x-www-form-urlencoded");
    }

    public s52(ArrayList arrayList, ArrayList arrayList2) {
        this.b = mz6.l(arrayList);
        this.c = mz6.l(arrayList2);
    }

    @Override // com.aibrowser.runtime.w45
    public final long a() {
        return e(null, true);
    }

    @Override // com.aibrowser.runtime.w45
    public final void d(nz4 nz4Var) throws EOFException {
        e(nz4Var, false);
    }

    public final long e(nz4 nz4Var, boolean z) throws EOFException {
        id0 id0Var;
        if (z) {
            id0Var = new id0();
        } else {
            nz4Var.getClass();
            id0Var = nz4Var.l;
        }
        List list = this.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                id0Var.l0(38);
            }
            id0Var.q0((String) list.get(i));
            id0Var.l0(61);
            id0Var.q0((String) this.c.get(i));
        }
        if (!z) {
            return 0L;
        }
        long j = id0Var.l;
        id0Var.a();
        return j;
    }
}
