package com.aibrowser.runtime;

import java.io.IOException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qh4 extends uk7 {
    public final Method e;
    public final int f;
    public final m11 g;

    public qh4(Method method, int i, m11 m11Var) {
        this.e = method;
        this.f = i;
        this.g = m11Var;
    }

    @Override // com.aibrowser.runtime.uk7
    public final void a(y45 y45Var, Object obj) {
        int i = this.f;
        Method method = this.e;
        if (obj == null) {
            throw mu7.k(method, i, "Body parameter value must not be null.", new Object[0]);
        }
        try {
            y45Var.k = (w45) this.g.e(obj);
        } catch (IOException e) {
            throw mu7.l(method, e, i, "Unable to convert " + obj + " to RequestBody", new Object[0]);
        }
    }
}
