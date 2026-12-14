package com.aibrowser.runtime;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class tv2 {
    public static final c62 a;
    public static final c62 b;
    public static final c62 c;
    public static final c62 d;
    public static final c62 e;
    public static final c62 f;
    public static final c62 g;
    public static final c62 h;
    public static final c62 i;
    public static final Set j;
    public static final Set k;
    public static final Set l;
    public static final Set m;
    public static final Set n;
    public static final Set o;
    public static final c62 p;

    static {
        c62 c62Var = new c62("org.jspecify.nullness.Nullable");
        c62 c62Var2 = new c62("org.jspecify.nullness.NullMarked");
        a = c62Var2;
        c62 c62Var3 = new c62("org.jspecify.nullness.NullnessUnspecified");
        c62 c62Var4 = new c62("org.jspecify.annotations.NonNull");
        c62 c62Var5 = new c62("org.jspecify.annotations.Nullable");
        c62 c62Var6 = new c62("org.jspecify.annotations.NullMarked");
        b = c62Var6;
        c62 c62Var7 = new c62("org.jspecify.annotations.NullnessUnspecified");
        c62 c62Var8 = new c62("org.jspecify.annotations.NullUnmarked");
        c = c62Var8;
        d = new c62("javax.annotation.meta.TypeQualifier");
        e = new c62("javax.annotation.meta.TypeQualifierNickname");
        f = new c62("javax.annotation.meta.TypeQualifierDefault");
        c62 c62Var9 = new c62("javax.annotation.Nonnull");
        g = c62Var9;
        c62 c62Var10 = new c62("javax.annotation.Nullable");
        c62 c62Var11 = new c62("javax.annotation.CheckForNull");
        h = new c62("javax.annotation.ParametersAreNonnullByDefault");
        i = new c62("javax.annotation.ParametersAreNullableByDefault");
        j = ix.f1(new c62[]{c62Var9, c62Var11});
        c62 c62Var12 = sv2.h;
        c62Var12.getClass();
        Set setF1 = ix.f1(new c62[]{c62Var12, c62Var4, new c62("android.annotation.NonNull"), new c62("androidx.annotation.NonNull"), new c62("androidx.annotation.RecentlyNonNull"), new c62("android.support.annotation.NonNull"), new c62("com.android.annotations.NonNull"), new c62("org.checkerframework.checker.nullness.compatqual.NonNullDecl"), new c62("org.checkerframework.checker.nullness.qual.NonNull"), new c62("edu.umd.cs.findbugs.annotations.NonNull"), new c62("io.reactivex.annotations.NonNull"), new c62("io.reactivex.rxjava3.annotations.NonNull"), new c62("org.eclipse.jdt.annotation.NonNull"), new c62("lombok.NonNull"), new c62("jakarta.annotation.Nonnull")});
        k = setF1;
        c62 c62Var13 = sv2.i;
        c62Var13.getClass();
        Set setF2 = ix.f1(new c62[]{c62Var13, c62Var, c62Var5, c62Var10, c62Var11, new c62("android.annotation.Nullable"), new c62("androidx.annotation.Nullable"), new c62("androidx.annotation.RecentlyNullable"), new c62("android.support.annotation.Nullable"), new c62("com.android.annotations.Nullable"), new c62("org.checkerframework.checker.nullness.compatqual.NullableDecl"), new c62("org.checkerframework.checker.nullness.qual.Nullable"), new c62("edu.umd.cs.findbugs.annotations.Nullable"), new c62("edu.umd.cs.findbugs.annotations.PossiblyNull"), new c62("edu.umd.cs.findbugs.annotations.CheckForNull"), new c62("io.reactivex.annotations.Nullable"), new c62("io.reactivex.rxjava3.annotations.Nullable"), new c62("org.eclipse.jdt.annotation.Nullable"), new c62("jakarta.annotation.Nullable"), new c62("io.vertx.codegen.annotations.Nullable")});
        l = setF2;
        m = ix.f1(new c62[]{c62Var3, c62Var7});
        ko5.D(ko5.D(ko5.D(ko5.D(ko5.C(ko5.C(new LinkedHashSet(), setF1), setF2), c62Var9), c62Var2), c62Var6), c62Var8);
        n = ix.f1(new c62[]{sv2.k, sv2.n, sv2.l, sv2.m});
        o = ix.f1(new c62[]{sv2.j, sv2.o});
        il3.U(new gh4(sv2.c, dy5.t), new gh4(sv2.d, dy5.w), new gh4(sv2.e, dy5.m), new gh4(sv2.f, dy5.x));
        p = new c62("kotlin.annotations.jvm.UnderMigration");
    }
}
