package com.aibrowser.runtime;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ca1 implements tj0 {
    public final Executor k;
    public final tj0 l;

    public ca1(Executor executor, tj0 tj0Var) {
        this.k = executor;
        this.l = tj0Var;
    }

    @Override // com.aibrowser.runtime.tj0
    public final boolean b() {
        return this.l.b();
    }

    @Override // com.aibrowser.runtime.tj0
    public final void cancel() {
        this.l.cancel();
    }

    @Override // com.aibrowser.runtime.tj0
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public final tj0 m0clone() {
        return new ca1(this.k, this.l.m0clone());
    }

    @Override // com.aibrowser.runtime.tj0
    public final void j(fk0 fk0Var) {
        this.l.j(new ba1(this, fk0Var));
    }

    @Override // com.aibrowser.runtime.tj0
    public final t45 m() {
        return this.l.m();
    }
}
