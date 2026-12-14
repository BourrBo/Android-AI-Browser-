package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ip6 {
    public static final hp6 a = new hp6(j34.a, 0, 0);

    public static final yf6 a(st6 st6Var, an anVar) {
        yf6 yf6VarA = st6Var.a(anVar);
        int length = anVar.l.length();
        an anVar2 = yf6VarA.a;
        k34 k34Var = yf6VarA.b;
        int length2 = anVar2.l.length();
        int iMin = Math.min(length, 100);
        for (int i = 0; i < iMin; i++) {
            b(k34Var.i(i), length2, i);
        }
        b(k34Var.i(length), length2, length);
        int iMin2 = Math.min(length2, 100);
        for (int i2 = 0; i2 < iMin2; i2++) {
            c(k34Var.e(i2), length, i2);
        }
        c(k34Var.e(length2), length, length2);
        return new yf6(anVar2, new hp6(k34Var, anVar.l.length(), anVar2.l.length()));
    }

    public static final void b(int i, int i2, int i3) {
        boolean z = false;
        if (i >= 0 && i <= i2) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbQ = ps4.q("OffsetMapping.originalToTransformed returned invalid mapping: ", i3, " -> ", i, " is not in range of transformed text [0, ");
        sbQ.append(i2);
        sbQ.append("]");
        ul2.c(sbQ.toString());
    }

    public static final void c(int i, int i2, int i3) {
        boolean z = false;
        if (i >= 0 && i <= i2) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbQ = ps4.q("OffsetMapping.transformedToOriginal returned invalid mapping: ", i3, " -> ", i, " is not in range of original text [0, ");
        sbQ.append(i2);
        sbQ.append("]");
        ul2.c(sbQ.toString());
    }
}
