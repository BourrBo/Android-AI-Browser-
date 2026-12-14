package com.aibrowser.runtime;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s10 implements g11, f31, Serializable {
    private final g11<Object> completion;

    public s10(g11 g11Var) {
        this.completion = g11Var;
    }

    public g11<nm6> create(g11<?> g11Var) {
        g11Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public f31 getCallerFrame() {
        g11<Object> g11Var = this.completion;
        if (g11Var instanceof f31) {
            return (f31) g11Var;
        }
        return null;
    }

    public final g11<Object> getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        return ze8.a(this);
    }

    public Object invokeSuspend(Object obj) {
        et2.M(obj);
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // com.aibrowser.runtime.g11
    public final void resumeWith(Object obj) {
        ?? r2 = this;
        while (true) {
            s10 s10Var = (s10) r2;
            g11<Object> g11Var = s10Var.completion;
            g11Var.getClass();
            try {
                obj = s10Var.invokeSuspend(obj);
                if (obj == e31.k) {
                    return;
                }
            } catch (Throwable th) {
                obj = new a65(th);
            }
            s10Var.releaseIntercepted();
            if (!(g11Var instanceof s10)) {
                g11Var.resumeWith(obj);
                return;
            }
            r2 = g11Var;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public g11 create(Object obj, g11 g11Var) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
