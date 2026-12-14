package com.aibrowser.runtime;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class up1 {
    public byte a = 1;
    public final to3 b;
    public to3 c;
    public to3 d;
    public int e;
    public int f;

    public up1(to3 to3Var) {
        this.b = to3Var;
        this.c = to3Var;
    }

    public final void a() {
        this.a = (byte) 1;
        this.c = this.b;
        this.f = 0;
    }

    public final boolean b() {
        ro3 ro3VarB = this.c.b.b();
        int iA = ro3VarB.a(6);
        return !(iA == 0 || ((ByteBuffer) ro3VarB.n).get(iA + ro3VarB.k) == 0) || this.e == 65039;
    }
}
