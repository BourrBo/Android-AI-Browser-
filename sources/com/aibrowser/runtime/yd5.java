package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yd5 {
    public final nm5 a;
    public final int b;
    public final zn2 c;
    public final qz3 d;

    public yd5(nm5 nm5Var, int i, zn2 zn2Var, qz3 qz3Var) {
        this.a = nm5Var;
        this.b = i;
        this.c = zn2Var;
        this.d = qz3Var;
    }

    public final o53 a() {
        return this.d;
    }

    public final nm5 b() {
        return this.a;
    }

    public final zn2 c() {
        return this.c;
    }

    public final String toString() {
        return "ScrollCaptureCandidate(node=" + this.a + ", depth=" + this.b + ", viewportBoundsInWindow=" + this.c + ", coordinates=" + this.d + ")";
    }
}
