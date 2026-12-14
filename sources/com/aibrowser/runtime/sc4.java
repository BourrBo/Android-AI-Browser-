package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class sc4 extends hd4 {
    public static final String n = "PrintField";
    private static final String o = "Role";
    private static final String p = "checked";
    private static final String q = "Desc";
    public static final String r = "rb";
    public static final String s = "cb";
    public static final String t = "pb";
    public static final String u = "tv";
    public static final String v = "on";
    public static final String w = "off";
    public static final String x = "neutral";

    public sc4() {
        n(n);
    }

    public String Q() {
        return C(q);
    }

    public String R() {
        return v(p, w);
    }

    public String T() {
        return u(o);
    }

    public void U(String str) {
        P(q, str);
    }

    public void V(String str) {
        M(p, str);
    }

    public void W(String str) {
        M(o, str);
    }

    @Override // com.aibrowser.runtime.n94
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        if (E(o)) {
            sb.append(", Role=");
            sb.append(T());
        }
        if (E(p)) {
            sb.append(", Checked=");
            sb.append(R());
        }
        if (E(q)) {
            sb.append(", Desc=");
            sb.append(Q());
        }
        return sb.toString();
    }

    public sc4(vh0 vh0Var) {
        super(vh0Var);
    }
}
