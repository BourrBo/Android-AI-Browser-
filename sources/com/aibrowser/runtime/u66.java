package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class u66 extends l66 {
    public final String b;
    public final int c;
    public final k82 d;

    public u66(Object obj, String str, int i, k82 k82Var) {
        super(obj);
        this.b = str;
        this.c = i;
        this.d = k82Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextContextMenuItem(key=");
        sb.append(this.a);
        sb.append(", label=\"");
        sb.append(this.b);
        sb.append("\", leadingIcon=");
        return gt2.k(sb, this.c, ")");
    }
}
