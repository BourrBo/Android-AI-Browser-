package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ie0 {
    public static final ie0 m = new ie0();
    public final nw1 a;
    public final pa2 b;
    public final pa2 c;
    public final pa2 d;
    public final pa2 e;
    public final pa2 f;
    public final pa2 g;
    public final pa2 h;
    public final pa2 i;
    public final pa2 j;
    public final pa2 k;
    public final pa2 l;

    public ie0() {
        nw1 nw1VarA = zh8.a(he0.r);
        pe0.a.getClass();
        pa2 pa2Var = pe0.c;
        pa2Var.getClass();
        pa2 pa2Var2 = pe0.b;
        pa2Var2.getClass();
        pa2 pa2Var3 = pe0.d;
        pa2Var3.getClass();
        pa2 pa2Var4 = pe0.e;
        pa2Var4.getClass();
        pa2 pa2Var5 = pe0.f;
        pa2Var5.getClass();
        pa2 pa2Var6 = pe0.g;
        pa2Var6.getClass();
        pa2 pa2Var7 = pe0.i;
        pa2Var7.getClass();
        pa2 pa2Var8 = pe0.h;
        pa2Var8.getClass();
        pa2 pa2Var9 = pe0.j;
        pa2Var9.getClass();
        pa2 pa2Var10 = pe0.k;
        pa2Var10.getClass();
        pa2 pa2Var11 = pe0.l;
        pa2Var11.getClass();
        this.a = nw1VarA;
        this.b = pa2Var;
        this.c = pa2Var2;
        this.d = pa2Var3;
        this.e = pa2Var4;
        this.f = pa2Var5;
        this.g = pa2Var6;
        this.h = pa2Var7;
        this.i = pa2Var8;
        this.j = pa2Var9;
        this.k = pa2Var10;
        this.l = pa2Var11;
    }

    public static String a(c62 c62Var) {
        String strB;
        c62Var.getClass();
        d62 d62Var = c62Var.a;
        StringBuilder sb = new StringBuilder(q06.Z(d62Var.a, '.', '/'));
        sb.append('/');
        if (d62Var.c()) {
            strB = "default-package";
        } else {
            strB = d62Var.g().b();
            strB.getClass();
        }
        sb.append(strB.concat(".kotlin_builtins"));
        return sb.toString();
    }
}
