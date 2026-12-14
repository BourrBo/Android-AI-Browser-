package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v78 {
    public static Thread a;

    public static jn a(wn wnVar, c62 c62Var) {
        Object next;
        c62Var.getClass();
        Iterator it = wnVar.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (qp2.o(((jn) next).e(), c62Var)) {
                return (jn) next;
            }
        }
        next = null;
        return (jn) next;
    }

    public static boolean b(wn wnVar, c62 c62Var) {
        c62Var.getClass();
        return wnVar.H(c62Var) != null;
    }
}
