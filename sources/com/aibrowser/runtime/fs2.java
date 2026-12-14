package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fs2 {
    public static final c62 a;
    public static final c62[] b;
    public static final d14 c;
    public static final gs2 d;

    static {
        c62 c62Var = new c62("org.jspecify.nullness");
        c62 c62Var2 = new c62("org.jspecify.annotations");
        a = c62Var2;
        c62 c62Var3 = new c62("io.reactivex.rxjava3.annotations");
        c62 c62Var4 = new c62("org.checkerframework.checker.nullness.compatqual");
        String str = c62Var3.a.a;
        b = new c62[]{new c62(str + ".Nullable"), new c62(str + ".NonNull")};
        c62 c62Var5 = new c62("org.jetbrains.annotations");
        gs2 gs2Var = gs2.d;
        gh4 gh4Var = new gh4(c62Var5, gs2Var);
        gh4 gh4Var2 = new gh4(new c62("kotlin.annotations.jvm"), gs2Var);
        gh4 gh4Var3 = new gh4(new c62("androidx.annotation"), gs2Var);
        gh4 gh4Var4 = new gh4(new c62("android.support.annotation"), gs2Var);
        gh4 gh4Var5 = new gh4(new c62("android.annotation"), gs2Var);
        gh4 gh4Var6 = new gh4(new c62("com.android.annotations"), gs2Var);
        gh4 gh4Var7 = new gh4(new c62("org.eclipse.jdt.annotation"), gs2Var);
        gh4 gh4Var8 = new gh4(new c62("org.checkerframework.checker.nullness.qual"), gs2Var);
        gh4 gh4Var9 = new gh4(c62Var4, gs2Var);
        gh4 gh4Var10 = new gh4(new c62("javax.annotation"), gs2Var);
        gh4 gh4Var11 = new gh4(new c62("edu.umd.cs.findbugs.annotations"), gs2Var);
        gh4 gh4Var12 = new gh4(new c62("io.reactivex.annotations"), gs2Var);
        c62 c62Var6 = new c62("androidx.annotation.RecentlyNullable");
        s45 s45Var = s45.WARN;
        gh4 gh4Var13 = new gh4(c62Var6, new gs2(s45Var, 4));
        gh4 gh4Var14 = new gh4(new c62("androidx.annotation.RecentlyNonNull"), new gs2(s45Var, 4));
        gh4 gh4Var15 = new gh4(new c62("lombok"), gs2Var);
        y43 y43Var = new y43(2, 1, 0);
        s45 s45Var2 = s45.STRICT;
        c = new d14(il3.U(gh4Var, gh4Var2, gh4Var3, gh4Var4, gh4Var5, gh4Var6, gh4Var7, gh4Var8, gh4Var9, gh4Var10, gh4Var11, gh4Var12, gh4Var13, gh4Var14, gh4Var15, new gh4(c62Var, new gs2(s45Var, y43Var, s45Var2)), new gh4(c62Var2, new gs2(s45Var, new y43(2, 1, 0), s45Var2)), new gh4(c62Var3, new gs2(s45Var, new y43(1, 8, 0), s45Var2)), new gh4(new c62("jakarta.annotation"), new gs2(s45Var, new y43(2, 4, 0), s45Var2)), new gh4(sv2.l, new gs2(s45Var, new y43(2, 5, 0), s45Var2)), new gh4(sv2.m, new gs2(s45Var, new y43(2, 5, 0), s45Var2)), new gh4(new c62("io.vertx.codegen.annotations"), new gs2(s45Var, new y43(2, 5, 0), s45Var2))));
        d = new gs2(s45Var, 4);
    }
}
