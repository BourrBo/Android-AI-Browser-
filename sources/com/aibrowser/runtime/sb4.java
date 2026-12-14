package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class sb4 extends hd4 {
    private static final String A = "TextIndent";
    public static final String A0 = "Auto";
    private static final String B = "TextAlign";
    public static final String B0 = "None";
    private static final String C = "BBox";
    public static final String C0 = "Underline";
    private static final String D = "Width";
    public static final String D0 = "Overline";
    private static final String E = "Height";
    public static final String E0 = "LineThrough";
    private static final String F = "BlockAlign";
    public static final String F0 = "Start";
    private static final String G = "InlineAlign";
    public static final String G0 = "Center";
    private static final String H = "TBorderStyle";
    public static final String H0 = "End";
    private static final String I = "TPadding";
    public static final String I0 = "Justify";
    private static final String J = "BaselineShift";
    public static final String J0 = "Distribute";
    private static final String K = "LineHeight";
    public static final String K0 = "Before";
    private static final String L = "TextDecorationColor";
    public static final String L0 = "After";
    private static final String M = "TextDecorationThickness";
    public static final String M0 = "Warichu";
    private static final String N = "TextDecorationType";
    public static final String N0 = "Inline";
    private static final String O = "RubyAlign";
    public static final String O0 = "Auto";
    private static final String P = "RubyPosition";
    public static final String P0 = "-180";
    private static final String Q = "GlyphOrientationVertical";
    public static final String Q0 = "-90";
    private static final String R = "ColumnCount";
    public static final String R0 = "0";
    private static final String S = "ColumnGap";
    public static final String S0 = "90";
    private static final String T = "ColumnWidths";
    public static final String T0 = "180";
    public static final String U = "Block";
    public static final String U0 = "270";
    public static final String V = "Inline";
    public static final String V0 = "360";
    public static final String W = "Before";
    public static final String X = "Start";
    public static final String Y = "End";
    public static final String Z = "LrTb";
    public static final String a0 = "RlTb";
    public static final String b0 = "TbRl";
    public static final String c0 = "None";
    public static final String d0 = "Hidden";
    public static final String e0 = "Dotted";
    public static final String f0 = "Dashed";
    public static final String g0 = "Solid";
    public static final String h0 = "Double";
    public static final String i0 = "Groove";
    public static final String j0 = "Ridge";
    public static final String k0 = "Inset";
    public static final String l0 = "Outset";
    public static final String m0 = "Start";
    public static final String n = "Layout";
    public static final String n0 = "Center";
    private static final String o = "Placement";
    public static final String o0 = "End";
    private static final String p = "WritingMode";
    public static final String p0 = "Justify";
    private static final String q = "BackgroundColor";
    public static final String q0 = "Auto";
    private static final String r = "BorderColor";
    public static final String r0 = "Auto";
    private static final String s = "BorderStyle";
    public static final String s0 = "Before";
    private static final String t = "BorderThickness";
    public static final String t0 = "Middle";
    private static final String u = "Padding";
    public static final String u0 = "After";
    private static final String v = "Color";
    public static final String v0 = "Justify";
    private static final String w = "SpaceBefore";
    public static final String w0 = "Start";
    private static final String x = "SpaceAfter";
    public static final String x0 = "Center";
    private static final String y = "StartIndent";
    public static final String y0 = "End";
    private static final String z = "EndIndent";
    public static final String z0 = "Normal";

    public sb4() {
        n(n);
    }

    public void A0(kb4 kb4Var) {
        J(r, kb4Var);
    }

    public void A1(String str) {
        M(N, str);
    }

    public void B0(String str) {
        M(s, str);
    }

    public void B1(float f) {
        N(A, f);
    }

    public void C0(float f) {
        N(t, f);
    }

    public void C1(int i) {
        O(A, i);
    }

    public void D0(int i) {
        O(t, i);
    }

    public void D1(float f) {
        N(D, f);
    }

    public void E0(float f) {
        N(T, f);
    }

    public void E1(int i) {
        O(D, i);
    }

    public void F0(int i) {
        O(T, i);
    }

    public void F1() {
        M(D, "Auto");
    }

    public void G0(float f) {
        N(u, f);
    }

    public void G1(String str) {
        M(p, str);
    }

    public void H0(int i) {
        O(u, i);
    }

    public void I0(String str) {
        M(H, str);
    }

    public void J0(float f) {
        N(I, f);
    }

    public void K0(int i) {
        O(I, i);
    }

    public void L0(vc4 vc4Var) {
        th0 th0VarN0 = G().n0(C);
        vh0 vh0VarG = G();
        vh0VarG.getClass();
        vh0VarG.A0(ci0.f0(C), vc4Var);
        l(th0VarN0, vc4Var == null ? null : vc4Var.k);
    }

    public void M0(kb4 kb4Var) {
        J(q, kb4Var);
    }

    public void N0(float f) {
        N(J, f);
    }

    public void O0(int i) {
        O(J, i);
    }

    public void P0(String str) {
        M(F, str);
    }

    public vc4 Q() {
        rh0 rh0Var = (rh0) G().n0(C);
        if (rh0Var != null) {
            return new vc4(rh0Var);
        }
        return null;
    }

    public void Q0(cb4 cb4Var) {
        K(r, cb4Var);
    }

    public kb4 R() {
        return q(q);
    }

    public void R0(String[] strArr) {
        F(s, strArr);
    }

    public void S0(float[] fArr) {
        H(t, fArr);
    }

    public float T() {
        return z(J, 0.0f);
    }

    public void T0(kb4 kb4Var) {
        J(v, kb4Var);
    }

    public String U() {
        return v(F, "Before");
    }

    public void U0(int i) {
        L(R, i);
    }

    public Object V() {
        return r(r);
    }

    public void V0(float f) {
        N(S, f);
    }

    public Object W() {
        return x(s, "None");
    }

    public void W0(int i) {
        O(S, i);
    }

    public void X0(float[] fArr) {
        H(S, fArr);
    }

    public Object Y() {
        return A(t, -1.0f);
    }

    public void Y0(float[] fArr) {
        H(T, fArr);
    }

    public kb4 Z() {
        return q(v);
    }

    public void Z0(float f) {
        N(z, f);
    }

    public int a0() {
        return s(R, 1);
    }

    public void a1(int i) {
        O(z, i);
    }

    public void b1(String str) {
        M(Q, str);
    }

    public void c1(float f) {
        N(E, f);
    }

    public Object d0() {
        return A(S, -1.0f);
    }

    public void d1(int i) {
        O(E, i);
    }

    public Object e0() {
        return A(T, -1.0f);
    }

    public void e1() {
        M(E, "Auto");
    }

    public float f0() {
        return z(z, 0.0f);
    }

    public void f1(String str) {
        M(G, str);
    }

    public String g0() {
        return v(Q, "Auto");
    }

    public void g1(float f) {
        N(K, f);
    }

    public Object h0() {
        return B(E, "Auto");
    }

    public void h1(int i) {
        O(K, i);
    }

    public String i0() {
        return v(G, "Start");
    }

    public void i1() {
        M(K, "Auto");
    }

    public Object j0() {
        return B(K, z0);
    }

    public void j1() {
        M(K, z0);
    }

    public Object k0() {
        return A(u, 0.0f);
    }

    public void k1(float[] fArr) {
        H(u, fArr);
    }

    public String l0() {
        return v(o, "Inline");
    }

    public void l1(String str) {
        M(o, str);
    }

    public String m0() {
        return v(O, J0);
    }

    public void m1(String str) {
        M(O, str);
    }

    public String n0() {
        return v(P, "Before");
    }

    public void n1(String str) {
        M(P, str);
    }

    public float o0() {
        return z(x, 0.0f);
    }

    public void o1(float f) {
        N(x, f);
    }

    public float p0() {
        return z(w, 0.0f);
    }

    public void p1(int i) {
        O(x, i);
    }

    public float q0() {
        return z(y, 0.0f);
    }

    public void q1(float f) {
        N(w, f);
    }

    public Object r0() {
        return x(H, "None");
    }

    public void r1(int i) {
        O(w, i);
    }

    public Object s0() {
        return A(I, 0.0f);
    }

    public void s1(float f) {
        N(y, f);
    }

    public String t0() {
        return v(B, "Start");
    }

    public void t1(int i) {
        O(y, i);
    }

    @Override // com.aibrowser.runtime.n94
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        if (E(o)) {
            sb.append(", Placement=");
            sb.append(l0());
        }
        if (E(p)) {
            sb.append(", WritingMode=");
            sb.append(z0());
        }
        if (E(q)) {
            sb.append(", BackgroundColor=");
            sb.append(R());
        }
        if (E(r)) {
            sb.append(", BorderColor=");
            sb.append(V());
        }
        if (E(s)) {
            Object objW = W();
            sb.append(", BorderStyle=");
            if (objW instanceof String[]) {
                sb.append(n94.e((String[]) objW));
            } else {
                sb.append(objW);
            }
        }
        if (E(t)) {
            Object objY = Y();
            sb.append(", BorderThickness=");
            if (objY instanceof float[]) {
                sb.append(n94.d((float[]) objY));
            } else {
                sb.append(objY);
            }
        }
        if (E(u)) {
            Object objK0 = k0();
            sb.append(", Padding=");
            if (objK0 instanceof float[]) {
                sb.append(n94.d((float[]) objK0));
            } else {
                sb.append(objK0);
            }
        }
        if (E(v)) {
            sb.append(", Color=");
            sb.append(Z());
        }
        if (E(w)) {
            sb.append(", SpaceBefore=");
            sb.append(p0());
        }
        if (E(x)) {
            sb.append(", SpaceAfter=");
            sb.append(o0());
        }
        if (E(y)) {
            sb.append(", StartIndent=");
            sb.append(q0());
        }
        if (E(z)) {
            sb.append(", EndIndent=");
            sb.append(f0());
        }
        if (E(A)) {
            sb.append(", TextIndent=");
            sb.append(x0());
        }
        if (E(B)) {
            sb.append(", TextAlign=");
            sb.append(t0());
        }
        if (E(C)) {
            sb.append(", BBox=");
            sb.append(Q());
        }
        if (E(D)) {
            sb.append(", Width=");
            sb.append(y0());
        }
        if (E(E)) {
            sb.append(", Height=");
            sb.append(h0());
        }
        if (E(F)) {
            sb.append(", BlockAlign=");
            sb.append(U());
        }
        if (E(G)) {
            sb.append(", InlineAlign=");
            sb.append(i0());
        }
        if (E(H)) {
            Object objR0 = r0();
            sb.append(", TBorderStyle=");
            if (objR0 instanceof String[]) {
                sb.append(n94.e((String[]) objR0));
            } else {
                sb.append(objR0);
            }
        }
        if (E(I)) {
            Object objS0 = s0();
            sb.append(", TPadding=");
            if (objS0 instanceof float[]) {
                sb.append(n94.d((float[]) objS0));
            } else {
                sb.append(objS0);
            }
        }
        if (E(J)) {
            sb.append(", BaselineShift=");
            sb.append(T());
        }
        if (E(K)) {
            sb.append(", LineHeight=");
            sb.append(j0());
        }
        if (E(L)) {
            sb.append(", TextDecorationColor=");
            sb.append(u0());
        }
        if (E(M)) {
            sb.append(", TextDecorationThickness=");
            sb.append(v0());
        }
        if (E(N)) {
            sb.append(", TextDecorationType=");
            sb.append(w0());
        }
        if (E(O)) {
            sb.append(", RubyAlign=");
            sb.append(m0());
        }
        if (E(P)) {
            sb.append(", RubyPosition=");
            sb.append(n0());
        }
        if (E(Q)) {
            sb.append(", GlyphOrientationVertical=");
            sb.append(g0());
        }
        if (E(R)) {
            sb.append(", ColumnCount=");
            sb.append(a0());
        }
        if (E(S)) {
            Object objD0 = d0();
            sb.append(", ColumnGap=");
            if (objD0 instanceof float[]) {
                sb.append(n94.d((float[]) objD0));
            } else {
                sb.append(objD0);
            }
        }
        if (E(T)) {
            Object objE0 = e0();
            sb.append(", ColumnWidths=");
            if (objE0 instanceof float[]) {
                sb.append(n94.d((float[]) objE0));
            } else {
                sb.append(objE0);
            }
        }
        return sb.toString();
    }

    public kb4 u0() {
        return q(L);
    }

    public void u1(String[] strArr) {
        F(H, strArr);
    }

    public float v0() {
        return y(M);
    }

    public void v1(float[] fArr) {
        H(I, fArr);
    }

    public String w0() {
        return v(N, "None");
    }

    public void w1(String str) {
        M(B, str);
    }

    public float x0() {
        return z(A, 0.0f);
    }

    public void x1(kb4 kb4Var) {
        J(L, kb4Var);
    }

    public Object y0() {
        return B(D, "Auto");
    }

    public void y1(float f) {
        N(M, f);
    }

    public String z0() {
        return v(p, Z);
    }

    public void z1(int i) {
        O(M, i);
    }

    public sb4(vh0 vh0Var) {
        super(vh0Var);
    }
}
