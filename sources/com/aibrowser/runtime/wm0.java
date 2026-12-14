package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wm0 {
    public static final b20 a;
    public static final b20 b;
    public static final b20 c;
    public static final b20 d;
    public static final b20 e;
    public static final b20 f;
    public static final b20 g;
    public static final b20 h;

    static {
        s5 s5Var = new s5((byte) 1);
        b20 b20VarA = u5.a("Validity", new hd1[]{s5Var, s5Var}, new o20((byte) 13), new o20((byte) 15));
        t5 t5Var = new t5(new o20((byte) 16), (byte) 2);
        b20 b20Var = u5.g;
        b20Var.getClass();
        b20 b20VarA2 = u5.a("AlgorithmIdentifier", new hd1[]{b20.f(b20Var, 0L, null, 63), t5Var}, new o20((byte) 17), new o20((byte) 18));
        b20 b20Var2 = u5.a;
        Boolean bool = Boolean.FALSE;
        b20 b20VarG = b20Var2.g(bool);
        b20 b20Var3 = u5.b;
        a = u5.a("BasicConstraints", new hd1[]{b20VarG, b20Var3.g(null)}, new o20((byte) 19), new o20((byte) 20));
        b20 b20VarH = b20.h(u5.j, 2L);
        b = b20VarH;
        b20 b20Var4 = u5.e;
        b20 b20VarH2 = b20.h(b20Var4, 7L);
        c = b20VarH2;
        s5 s5Var2 = u5.m;
        d = hd1.a(new t5(new hd1[]{b20VarH, b20VarH2, s5Var2}, (byte) 1));
        b20 b20VarA3 = u5.a("Extension", new hd1[]{b20.f(b20Var, 0L, null, 63), b20Var2.g(bool), new b20("EXPLICIT", b20Var4.b, b20Var4.c, new ba1(new t5(new o20((byte) 21), (byte) 2), bool, (byte) 2), false, null, false)}, new o20((byte) 22), new o20((byte) 23));
        g35 g35Var = f35.a;
        b20 b20VarA4 = hd1.a(new b20("SET OF", 0, 17L, new sj3(u5.a("AttributeTypeAndValue", new hd1[]{b20Var, new t5(new gh4[]{new gh4(g35Var.b(String.class), u5.h), new gh4(g35Var.b(Void.class), u5.i), new gh4(g35Var.b(bo.class), s5Var2)}, (byte) 0)}, new o20((byte) 24), new o20((byte) 25)), (byte) 16), false, null, false));
        e = b20VarA4;
        t5 t5Var2 = new t5(new hd1[]{b20VarA4}, (byte) 1);
        b20 b20Var5 = u5.d;
        b20 b20VarA5 = u5.a("SubjectPublicKeyInfo", new hd1[]{b20VarA2, b20Var5}, new o20((byte) 26), new o20((byte) 27));
        f = b20VarA5;
        b20 b20VarA6 = u5.a("TBSCertificate", new hd1[]{hd1.b(b20Var3, 0L).g(0L), u5.c, b20VarA2, t5Var2, b20VarA, t5Var2, b20VarA5, b20.h(b20Var5, 1L).g(null), b20.f(b20Var5, 2L, null, 121).g(null), hd1.b(hd1.a(b20VarA3), 3L).g(lq1.k)}, new o20((byte) 28), new o20((byte) 29));
        g = b20VarA6;
        h = u5.a("Certificate", new hd1[]{b20VarA6, b20VarA2, b20Var5}, new vm0((byte) 0), new vm0((byte) 1));
        u5.a("PrivateKeyInfo", new hd1[]{b20Var3, b20VarA2, b20Var4}, new vm0((byte) 2), new o20((byte) 14));
    }
}
