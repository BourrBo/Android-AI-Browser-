package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rj8 {
    public static final void a(df3 df3Var, u52 u52Var) {
        if (u52Var instanceof c20) {
            df3Var.add(((c20) u52Var).a);
            return;
        }
        if (u52Var instanceof dy0) {
            Iterator it = ((dy0) u52Var).a.iterator();
            while (it.hasNext()) {
                a(df3Var, (xz3) it.next());
            }
            return;
        }
        if (u52Var instanceof pz0) {
            return;
        }
        if (u52Var instanceof rr5) {
            a(df3Var, ((rr5) u52Var).a);
            return;
        }
        if (!(u52Var instanceof ib)) {
            if (u52Var instanceof u64) {
                a(df3Var, ((u64) u52Var).b);
                return;
            } else {
                bv1.p();
                return;
            }
        }
        ib ibVar = (ib) u52Var;
        a(df3Var, ibVar.a);
        Iterator it2 = ibVar.b.iterator();
        while (it2.hasNext()) {
            a(df3Var, (u52) it2.next());
        }
    }
}
