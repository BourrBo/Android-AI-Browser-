package com.aibrowser.runtime;

import java.lang.reflect.Type;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n25 implements xq2 {
    @Override // com.aibrowser.runtime.xq2
    public q15 a(c62 c62Var) {
        Object next;
        c62Var.getClass();
        Iterator it = getAnnotations().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (qp2.o(p15.a(hw2.m(hw2.j(((q15) next).a))).a(), c62Var)) {
                return (q15) next;
            }
        }
        next = null;
        return (q15) next;
    }

    public abstract Type b();

    public final boolean equals(Object obj) {
        return (obj instanceof n25) && qp2.o(b(), ((n25) obj).b());
    }

    public final int hashCode() {
        return b().hashCode();
    }

    public final String toString() {
        return getClass().getName() + ": " + b();
    }
}
