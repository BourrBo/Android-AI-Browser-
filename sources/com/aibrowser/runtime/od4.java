package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class od4 extends hd4 {
    public static final String n = "Table";
    protected static final String o = "RowSpan";
    protected static final String p = "ColSpan";
    protected static final String q = "Headers";
    protected static final String r = "Scope";
    protected static final String s = "Summary";
    public static final String t = "Both";
    public static final String u = "Column";
    public static final String v = "Row";

    public od4() {
        n("Table");
    }

    public int Q() {
        return s(p, 1);
    }

    public String[] R() {
        return p(q);
    }

    public int T() {
        return s(o, 1);
    }

    public String U() {
        return u(r);
    }

    public String V() {
        return C(s);
    }

    public void W(int i) {
        L(p, i);
    }

    public void Y(String[] strArr) {
        I(q, strArr);
    }

    public void Z(int i) {
        L(o, i);
    }

    public void a0(String str) {
        M(r, str);
    }

    public void d0(String str) {
        P(s, str);
    }

    @Override // com.aibrowser.runtime.n94
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        if (E(o)) {
            sb.append(", RowSpan=");
            sb.append(T());
        }
        if (E(p)) {
            sb.append(", ColSpan=");
            sb.append(Q());
        }
        if (E(q)) {
            sb.append(", Headers=");
            sb.append(n94.e(R()));
        }
        if (E(r)) {
            sb.append(", Scope=");
            sb.append(U());
        }
        if (E(s)) {
            sb.append(", Summary=");
            sb.append(V());
        }
        return sb.toString();
    }

    public od4(vh0 vh0Var) {
        super(vh0Var);
    }
}
