package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o92 {
    public final c62 a;
    public final String b;
    public final int c;

    public o92(c62 c62Var, String str, int i) {
        c62Var.getClass();
        this.a = c62Var;
        this.b = str;
        this.c = i;
    }

    public final cv3 a(int i) {
        return cv3.e(this.b + i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('.');
        return l8.j(sb, this.b, 'N');
    }
}
