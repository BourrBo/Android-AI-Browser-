package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class ia4 extends sb4 {
    public static final String W0 = "XML-1.00";
    public static final String X0 = "HTML-3.2";
    public static final String Y0 = "HTML-4.01";
    public static final String Z0 = "OEB-1.00";
    public static final String a1 = "RTF-1.05";
    public static final String b1 = "CSS-1.00";
    public static final String c1 = "CSS-2.00";

    public ia4(String str) {
        n(str);
    }

    public int H1() {
        return s("ColSpan", 1);
    }

    public String[] I1() {
        return p("Headers");
    }

    public String J1() {
        return v("ListNumbering", "None");
    }

    public int K1() {
        return s("RowSpan", 1);
    }

    public String L1() {
        return u("Scope");
    }

    public String M1() {
        return C("Summary");
    }

    public void N1(int i) {
        L("ColSpan", i);
    }

    public void O1(String[] strArr) {
        I("Headers", strArr);
    }

    public void P1(String str) {
        M("ListNumbering", str);
    }

    public void Q1(int i) {
        L("RowSpan", i);
    }

    public void R1(String str) {
        M("Scope", str);
    }

    public void S1(String str) {
        P("Summary", str);
    }

    @Override // com.aibrowser.runtime.sb4, com.aibrowser.runtime.n94
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        if (E("ListNumbering")) {
            sb.append(", ListNumbering=");
            sb.append(J1());
        }
        if (E("RowSpan")) {
            sb.append(", RowSpan=");
            sb.append(K1());
        }
        if (E("ColSpan")) {
            sb.append(", ColSpan=");
            sb.append(H1());
        }
        if (E("Headers")) {
            sb.append(", Headers=");
            sb.append(n94.e(I1()));
        }
        if (E("Scope")) {
            sb.append(", Scope=");
            sb.append(L1());
        }
        if (E("Summary")) {
            sb.append(", Summary=");
            sb.append(M1());
        }
        return sb.toString();
    }

    public ia4(vh0 vh0Var) {
        super(vh0Var);
    }
}
