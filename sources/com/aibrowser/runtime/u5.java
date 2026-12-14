package com.aibrowser.runtime;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u5 {
    public static final b20 a;
    public static final b20 b;
    public static final b20 c;
    public static final b20 d;
    public static final b20 e;
    public static final b20 f;
    public static final b20 g;
    public static final b20 h;
    public static final b20 i;
    public static final b20 j;
    public static final b20 k;
    public static final b20 l;
    public static final s5 m;

    static {
        b20 b20Var = new b20("BOOLEAN", 0, 1L, new pc2((byte) 15), false, null, false);
        a = b20Var;
        b = new b20("INTEGER", 0, 2L, new zs8((byte) 15), false, null, false);
        b20 b20Var2 = new b20("INTEGER", 0, 2L, new sr8((byte) 15), false, null, false);
        c = b20Var2;
        b20 b20Var3 = new b20("BIT STRING", 0, 3L, new qe0((byte) 15), false, null, false);
        d = b20Var3;
        b20 b20Var4 = new b20("OCTET STRING", 0, 4L, new vj8((byte) 16), false, null, false);
        e = b20Var4;
        b20 b20Var5 = new b20("NULL", 0, 5L, new qe0((byte) 16), false, null, false);
        f = b20Var5;
        b20 b20Var6 = new b20("OBJECT IDENTIFIER", 0, 6L, new pc2((byte) 16), false, null, false);
        g = b20Var6;
        b20 b20Var7 = new b20("UTF8", 0, 12L, new zs8((byte) 16), false, null, false);
        h = b20Var7;
        b20 b20Var8 = new b20("PRINTABLE STRING", 0, 19L, new pm8((byte) 16), false, null, false);
        i = b20Var8;
        b20 b20Var9 = new b20("IA5 STRING", 0, 22L, new pm8((byte) 15), false, null, false);
        j = b20Var9;
        b20 b20Var10 = new b20("UTC TIME", 0, 23L, new sr8((byte) 16), false, null, false);
        k = b20Var10;
        b20 b20Var11 = new b20("GENERALIZED TIME", 0, 24L, new vj8((byte) 15), false, null, false);
        l = b20Var11;
        s5 s5Var = new s5((byte) 0);
        m = s5Var;
        g35 g35Var = f35.a;
        qp2.W(new gh4(g35Var.b(Boolean.TYPE), b20Var), new gh4(g35Var.b(BigInteger.class), b20Var2), new gh4(g35Var.b(t40.class), b20Var3), new gh4(g35Var.b(xf0.class), b20Var4), new gh4(g35Var.b(nm6.class), b20Var5), new gh4(g35Var.b(Void.class), b20Var6), new gh4(g35Var.b(Void.class), b20Var7), new gh4(g35Var.b(String.class), b20Var8), new gh4(g35Var.b(Void.class), b20Var9), new gh4(g35Var.b(Void.class), b20Var10), new gh4(g35Var.b(Long.TYPE), b20Var11), new gh4(g35Var.b(bo.class), s5Var));
    }

    public static b20 a(String str, hd1[] hd1VarArr, k82 k82Var, k82 k82Var2) {
        return new b20(str, 0, 16L, new oz5(hd1VarArr, k82Var2, k82Var, (byte) 1), false, null, false);
    }
}
