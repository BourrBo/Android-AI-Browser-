package com.aibrowser.runtime;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rx1 extends z52 {
    public final k82 l;
    public boolean m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rx1(xs5 xs5Var, k82 k82Var) {
        super(xs5Var);
        xs5Var.getClass();
        this.l = k82Var;
    }

    @Override // com.aibrowser.runtime.z52, com.aibrowser.runtime.xs5
    public final void N(id0 id0Var, long j) throws EOFException {
        if (this.m) {
            id0Var.g0(j);
            return;
        }
        try {
            this.k.N(id0Var, j);
        } catch (IOException e) {
            this.m = true;
            this.l.A(e);
        }
    }

    @Override // com.aibrowser.runtime.z52, com.aibrowser.runtime.xs5, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            super.close();
        } catch (IOException e) {
            this.m = true;
            this.l.A(e);
        }
    }

    @Override // com.aibrowser.runtime.z52, com.aibrowser.runtime.xs5, java.io.Flushable
    public final void flush() {
        if (this.m) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.m = true;
            this.l.A(e);
        }
    }
}
