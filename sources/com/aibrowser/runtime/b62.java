package com.aibrowser.runtime;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b62 extends be6 {
    public be6 e;

    public b62(be6 be6Var) {
        be6Var.getClass();
        this.e = be6Var;
    }

    @Override // com.aibrowser.runtime.be6
    public final be6 a() {
        return this.e.a();
    }

    @Override // com.aibrowser.runtime.be6
    public final be6 b() {
        return this.e.b();
    }

    @Override // com.aibrowser.runtime.be6
    public final long c() {
        return this.e.c();
    }

    @Override // com.aibrowser.runtime.be6
    public final be6 d(long j) {
        return this.e.d(j);
    }

    @Override // com.aibrowser.runtime.be6
    public final boolean e() {
        return this.e.e();
    }

    @Override // com.aibrowser.runtime.be6
    public final void f() throws InterruptedIOException {
        this.e.f();
    }

    @Override // com.aibrowser.runtime.be6
    public final be6 g(long j) {
        TimeUnit.MILLISECONDS.getClass();
        return this.e.g(j);
    }
}
