package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pp3 extends z34 {
    public final d31 d;
    public final al e;
    public final p73 f;

    public pp3(d31 d31Var, al alVar, p73 p73Var) {
        super(true);
        this.d = d31Var;
        this.e = alVar;
        this.f = p73Var;
    }

    @Override // com.aibrowser.runtime.z34
    public final void a() {
        qp2.U(this.d, null, null, new sc((byte) 10, null, this), 3);
    }

    @Override // com.aibrowser.runtime.z34
    public final void b() throws IOException {
        this.f.a();
    }

    @Override // com.aibrowser.runtime.z34
    public final void c(t00 t00Var) {
        qp2.U(this.d, null, null, new op3(this, t00Var, null, (byte) 0), 3);
    }

    @Override // com.aibrowser.runtime.z34
    public final void d(t00 t00Var) {
        qp2.U(this.d, null, null, new op3(this, t00Var, null, (byte) 1), 3);
    }
}
