package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rj6 {
    public static final rj6 i = new rj6(new rj6(null, 2047), 2012);
    public final boolean a;
    public final boolean b;
    public final rj6 c;
    public final boolean d;
    public final rj6 e;
    public final rj6 f;
    public final boolean g;
    public final boolean h;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ rj6(rj6 rj6Var, int i2) {
        boolean z = (i2 & 1) != 0;
        boolean z2 = (i2 & 2) != 0;
        rj6 rj6Var2 = (i2 & 32) != 0 ? null : rj6Var;
        this(z, z2, rj6Var2, true, rj6Var2, rj6Var2, (i2 & 512) == 0, (i2 & 1024) == 0);
    }

    public rj6(boolean z, boolean z2, rj6 rj6Var, boolean z3, rj6 rj6Var2, rj6 rj6Var3, boolean z4, boolean z5) {
        this.a = z;
        this.b = z2;
        this.c = rj6Var;
        this.d = z3;
        this.e = rj6Var2;
        this.f = rj6Var3;
        this.g = z4;
        this.h = z5;
    }
}
