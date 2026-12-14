package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ma2 extends ja2 implements jo3 {
    public fy1 l = fy1.c;
    public boolean m;

    public final void g(na2 na2Var) {
        iu5 iu5Var;
        if (!this.m) {
            this.l = this.l.clone();
            this.m = true;
        }
        fy1 fy1Var = this.l;
        fy1 fy1Var2 = na2Var.k;
        fy1Var.getClass();
        int i = 0;
        while (true) {
            int size = fy1Var2.a.l.size();
            iu5Var = fy1Var2.a;
            if (i >= size) {
                break;
            }
            fy1Var.g((Map.Entry) iu5Var.l.get(i));
            i++;
        }
        Iterator it = iu5Var.c().iterator();
        while (it.hasNext()) {
            fy1Var.g((Map.Entry) it.next());
        }
    }
}
