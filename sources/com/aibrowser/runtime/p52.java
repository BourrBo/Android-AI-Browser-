package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class p52 implements Comparable {
    public final int k;
    public final int l;
    public final String m;
    public final String n;

    public p52(int i, int i2, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.k = i;
        this.l = i2;
        this.m = str;
        this.n = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        p52 p52Var = (p52) obj;
        p52Var.getClass();
        int i = this.k - p52Var.k;
        return i == 0 ? this.l - p52Var.l : i;
    }
}
