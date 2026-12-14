package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class wb4 extends hd4 {
    public static final String n = "List";
    protected static final String o = "ListNumbering";
    public static final String p = "Circle";
    public static final String q = "Decimal";
    public static final String r = "Disc";
    public static final String s = "LowerAlpha";
    public static final String t = "LowerRoman";
    public static final String u = "None";
    public static final String v = "Square";
    public static final String w = "UpperAlpha";
    public static final String x = "UpperRoman";

    public wb4() {
        n(n);
    }

    public String Q() {
        return v(o, "None");
    }

    public void R(String str) {
        M(o, str);
    }

    @Override // com.aibrowser.runtime.n94
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        if (E(o)) {
            sb.append(", ListNumbering=");
            sb.append(Q());
        }
        return sb.toString();
    }

    public wb4(vh0 vh0Var) {
        super(vh0Var);
    }
}
