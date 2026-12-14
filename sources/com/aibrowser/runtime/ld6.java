package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ld6 extends ru1 {
    @Override // com.aibrowser.runtime.ru1, com.aibrowser.runtime.um3
    public final Set a() {
        throw new IllegalStateException();
    }

    @Override // com.aibrowser.runtime.ru1, com.aibrowser.runtime.um3
    public final pq0 b(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        ez3Var.getClass();
        throw new IllegalStateException(this.b + ", required name: " + cv3Var);
    }

    @Override // com.aibrowser.runtime.ru1, com.aibrowser.runtime.um3
    public final Collection c(hf1 hf1Var, k82 k82Var) {
        hf1Var.getClass();
        throw new IllegalStateException(this.b);
    }

    @Override // com.aibrowser.runtime.ru1, com.aibrowser.runtime.um3
    public final Set d() {
        throw new IllegalStateException();
    }

    @Override // com.aibrowser.runtime.ru1, com.aibrowser.runtime.um3
    public final /* bridge */ /* synthetic */ Collection e(cv3 cv3Var, ez3 ez3Var) {
        e(cv3Var, ez3Var);
        throw null;
    }

    @Override // com.aibrowser.runtime.ru1, com.aibrowser.runtime.um3
    public final Set f() {
        throw new IllegalStateException();
    }

    @Override // com.aibrowser.runtime.ru1, com.aibrowser.runtime.um3
    public final /* bridge */ /* synthetic */ Collection g(cv3 cv3Var, ez3 ez3Var) {
        g(cv3Var, ez3Var);
        throw null;
    }

    @Override // com.aibrowser.runtime.ru1
    /* JADX INFO: renamed from: h */
    public final Set g(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        throw new IllegalStateException(this.b + ", required name: " + cv3Var);
    }

    @Override // com.aibrowser.runtime.ru1
    /* JADX INFO: renamed from: i */
    public final Set e(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        throw new IllegalStateException(this.b + ", required name: " + cv3Var);
    }

    @Override // com.aibrowser.runtime.ru1
    public final String toString() {
        return l8.j(new StringBuilder("ThrowingScope{"), this.b, '}');
    }
}
