package com.aibrowser.runtime;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class sv2 {
    public static final c62 a;
    public static final cv3 b;
    public static final c62 c;
    public static final c62 d;
    public static final c62 e;
    public static final c62 f;
    public static final c62 g;
    public static final c62 h;
    public static final c62 i;
    public static final c62 j;
    public static final c62 k;
    public static final c62 l;
    public static final c62 m;
    public static final c62 n;
    public static final c62 o;
    public static final c62 p;
    public static final c62 q;
    public static final c62 r;

    static {
        c62 c62Var = new c62("kotlin.Metadata");
        a = c62Var;
        if (c62Var.a.a.replace('.', '/') == null) {
            iw2.a(7);
            throw null;
        }
        b = cv3.e("value");
        c = new c62(Target.class.getName());
        new c62(ElementType.class.getName());
        d = new c62(Retention.class.getName());
        new c62(RetentionPolicy.class.getName());
        e = new c62(Deprecated.class.getName());
        f = new c62(Documented.class.getName());
        g = new c62("java.lang.annotation.Repeatable");
        new c62("java.lang.annotation.Inherited");
        new c62(Override.class.getName());
        h = new c62("org.jetbrains.annotations.NotNull");
        i = new c62("org.jetbrains.annotations.Nullable");
        j = new c62("org.jetbrains.annotations.Mutable");
        k = new c62("org.jetbrains.annotations.ReadOnly");
        l = new c62("org.jetbrains.annotations.Unmodifiable");
        m = new c62("org.jetbrains.annotations.UnmodifiableView");
        n = new c62("kotlin.annotations.jvm.ReadOnly");
        o = new c62("kotlin.annotations.jvm.Mutable");
        p = new c62("com.aibrowser.runtime.by4");
        new c62("kotlin.jvm.internal");
        q = new c62("kotlin.jvm.internal.EnhancedNullability");
        r = new c62("kotlin.jvm.internal.EnhancedMutability");
    }
}
