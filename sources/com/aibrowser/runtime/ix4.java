package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ix4 {
    public final ev3 a;
    public final ri1 b;
    public final qw5 c;

    public ix4(ev3 ev3Var, ri1 ri1Var, qw5 qw5Var) {
        this.a = ev3Var;
        this.b = ri1Var;
        this.c = qw5Var;
    }

    public abstract c62 a();

    public final String toString() {
        return getClass().getSimpleName() + ": " + a();
    }
}
