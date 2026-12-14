package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class tn {
    public static final cv3 a = cv3.e("message");
    public static final cv3 b = cv3.e("replaceWith");
    public static final cv3 c = cv3.e("level");
    public static final cv3 d = cv3.e("expression");
    public static final cv3 e = cv3.e("imports");

    public static final ae0 a(y23 y23Var, String str, String str2, String str3) {
        y23Var.getClass();
        ae0 ae0Var = new ae0(y23Var, dy5.o, il3.U(new gh4(d, new i06(str2)), new gh4(e, new hx(lq1.k, new sn(y23Var, (byte) 0)))));
        c62 c62Var = dy5.m;
        gh4 gh4Var = new gh4(a, new i06(str));
        gh4 gh4Var2 = new gh4(b, new un((Object) ae0Var));
        c62 c62Var2 = dy5.n;
        c62Var2.getClass();
        return new ae0(y23Var, c62Var, il3.U(gh4Var, gh4Var2, new gh4(c, new bu1(new aq0(c62Var2.b(), c62Var2.a.g()), cv3.e(str3)))));
    }
}
