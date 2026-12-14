package com.aibrowser.runtime;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xi6 {
    public final boolean a;
    public final boolean b;
    public final hk6 c;
    public final c48 d;
    public final f48 e;
    public int f;
    public ArrayDeque g;
    public ru5 h;

    public xi6(boolean z, boolean z2, boolean z3, hk6 hk6Var, c48 c48Var, f48 f48Var) {
        hk6Var.getClass();
        this.a = z;
        this.b = z2;
        this.c = hk6Var;
        this.d = c48Var;
        this.e = f48Var;
    }

    public final void a() {
        ArrayDeque arrayDeque = this.g;
        arrayDeque.getClass();
        arrayDeque.clear();
        ru5 ru5Var = this.h;
        ru5Var.getClass();
        ru5Var.clear();
    }

    public final void b() {
        if (this.g == null) {
            this.g = new ArrayDeque(4);
        }
        if (this.h == null) {
            this.h = new ru5();
        }
    }
}
