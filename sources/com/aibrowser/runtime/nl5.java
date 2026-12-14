package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nl5 {
    public final long a;
    public final long b;
    public final o53 c;
    public final boolean d;
    public final qk5 e;
    public final ml5 f;
    public final ix1 g;
    public final boolean h;
    public final jt3 i;
    public final ArrayList j;
    public int k;
    public int l;
    public int m;

    public nl5(long j, long j2, o53 o53Var, boolean z, qk5 qk5Var, ml5 ml5Var, ix1 ix1Var, boolean z2) {
        this.a = j;
        this.b = j2;
        this.c = o53Var;
        this.d = z;
        this.e = qk5Var;
        this.f = ml5Var;
        this.g = ix1Var;
        this.h = z2;
        int i = oi3.a;
        this.i = new jt3(6);
        this.j = new ArrayList();
        this.k = -1;
        this.l = -1;
        this.m = -1;
    }

    public final int a(int i, zh1 zh1Var, zh1 zh1Var2) {
        if (i == -1) {
            int iOrdinal = au7.d(zh1Var, zh1Var2).ordinal();
            if (iOrdinal == 0) {
                return this.m - 1;
            }
            if (iOrdinal == 1) {
                return this.m;
            }
            if (iOrdinal != 2) {
                bv1.p();
                return 0;
            }
        }
        return i;
    }
}
