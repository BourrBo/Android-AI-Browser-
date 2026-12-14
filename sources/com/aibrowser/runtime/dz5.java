package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dz5 {
    public long a;
    public dz5 b;

    public dz5(long j) {
        this.a = j;
    }

    public abstract void a(dz5 dz5Var);

    public dz5 b() {
        return new od1(sv5.h().g());
    }

    public dz5 c(long j) {
        dz5 dz5VarB = b();
        dz5VarB.a = j;
        return dz5VarB;
    }
}
