package com.aibrowser.runtime;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class os2 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final aq0 e;
    public static final c62 f;
    public static final aq0 g;
    public static final HashMap h;
    public static final HashMap i;
    public static final HashMap j;
    public static final HashMap k;
    public static final HashMap l;
    public static final HashMap m;
    public static final LinkedHashSet n;
    public static final List o;

    static {
        StringBuilder sb = new StringBuilder();
        k92 k92Var = k92.d;
        sb.append(k92Var.a);
        sb.append('.');
        sb.append(k92Var.b);
        a = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        l92 l92Var = l92.d;
        sb2.append(l92Var.a);
        sb2.append('.');
        sb2.append(l92Var.b);
        b = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        n92 n92Var = n92.d;
        sb3.append(n92Var.a);
        sb3.append('.');
        sb3.append(n92Var.b);
        c = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        m92 m92Var = m92.d;
        sb4.append(m92Var.a);
        sb4.append('.');
        sb4.append(m92Var.b);
        d = sb4.toString();
        aq0 aq0VarB = sc8.b(new c62("kotlin.jvm.functions.FunctionN"));
        e = aq0VarB;
        f = aq0VarB.a();
        g = xx5.u;
        e(Class.class);
        h = new HashMap();
        i = new HashMap();
        j = new HashMap();
        k = new HashMap();
        l = new HashMap();
        m = new HashMap();
        n = new LinkedHashSet();
        aq0 aq0VarB2 = sc8.b(dy5.B);
        c62 c62Var = dy5.J;
        c62 c62Var2 = aq0VarB2.a;
        ns2 ns2Var = new ns2(e(Iterable.class), aq0VarB2, new aq0(c62Var2, uj8.a(c62Var, c62Var2), false));
        aq0 aq0VarB3 = sc8.b(dy5.A);
        c62 c62Var3 = dy5.I;
        c62 c62Var4 = aq0VarB3.a;
        ns2 ns2Var2 = new ns2(e(Iterator.class), aq0VarB3, new aq0(c62Var4, uj8.a(c62Var3, c62Var4), false));
        aq0 aq0VarB4 = sc8.b(dy5.C);
        c62 c62Var5 = dy5.K;
        c62 c62Var6 = aq0VarB4.a;
        ns2 ns2Var3 = new ns2(e(Collection.class), aq0VarB4, new aq0(c62Var6, uj8.a(c62Var5, c62Var6), false));
        aq0 aq0VarB5 = sc8.b(dy5.D);
        c62 c62Var7 = dy5.L;
        c62 c62Var8 = aq0VarB5.a;
        ns2 ns2Var4 = new ns2(e(List.class), aq0VarB5, new aq0(c62Var8, uj8.a(c62Var7, c62Var8), false));
        aq0 aq0VarB6 = sc8.b(dy5.F);
        c62 c62Var9 = dy5.N;
        c62 c62Var10 = aq0VarB6.a;
        ns2 ns2Var5 = new ns2(e(Set.class), aq0VarB6, new aq0(c62Var10, uj8.a(c62Var9, c62Var10), false));
        aq0 aq0VarB7 = sc8.b(dy5.E);
        c62 c62Var11 = dy5.M;
        c62 c62Var12 = aq0VarB7.a;
        ns2 ns2Var6 = new ns2(e(ListIterator.class), aq0VarB7, new aq0(c62Var12, uj8.a(c62Var11, c62Var12), false));
        c62 c62Var13 = dy5.G;
        aq0 aq0VarB8 = sc8.b(c62Var13);
        c62 c62Var14 = dy5.O;
        c62 c62Var15 = aq0VarB8.a;
        ns2 ns2Var7 = new ns2(e(Map.class), aq0VarB8, new aq0(c62Var15, uj8.a(c62Var14, c62Var15), false));
        aq0 aq0VarD = sc8.b(c62Var13).d(dy5.H.a.g());
        c62 c62Var16 = dy5.P;
        c62 c62Var17 = aq0VarD.a;
        List<ns2> listW = qp2.W(ns2Var, ns2Var2, ns2Var3, ns2Var4, ns2Var5, ns2Var6, ns2Var7, new ns2(e(Map.Entry.class), aq0VarD, new aq0(c62Var17, uj8.a(c62Var16, c62Var17), false)));
        o = listW;
        d(Object.class, dy5.a);
        d(String.class, dy5.f);
        d(CharSequence.class, dy5.e);
        c(Throwable.class, dy5.k);
        d(Cloneable.class, dy5.c);
        d(Number.class, dy5.i);
        c(Comparable.class, dy5.l);
        d(Enum.class, dy5.j);
        c(Annotation.class, dy5.s);
        for (ns2 ns2Var8 : listW) {
            aq0 aq0Var = ns2Var8.a;
            aq0 aq0Var2 = ns2Var8.b;
            aq0 aq0Var3 = ns2Var8.c;
            a(aq0Var, aq0Var2);
            b(aq0Var3.a(), aq0Var);
            l.put(aq0Var3, aq0Var2);
            m.put(aq0Var2, aq0Var3);
            c62 c62VarA = aq0Var2.a();
            c62 c62VarA2 = aq0Var3.a();
            j.put(aq0Var3.a().a, c62VarA);
            k.put(c62VarA.a, c62VarA2);
        }
        for (cx2 cx2Var : cx2.values()) {
            c62 c62Var18 = cx2Var.n;
            aq0 aq0Var4 = new aq0(c62Var18.b(), c62Var18.a.g());
            mt4 mt4VarC = cx2Var.c();
            mt4VarC.getClass();
            c62 c62VarA3 = ey5.k.a(mt4VarC.k);
            a(aq0Var4, new aq0(c62VarA3.b(), c62VarA3.a.g()));
        }
        for (aq0 aq0Var5 : au0.a) {
            c62 c62Var19 = new c62("kotlin.jvm.internal." + aq0Var5.f().b() + "CompanionObject");
            a(new aq0(c62Var19.b(), c62Var19.a.g()), aq0Var5.d(kx5.b));
        }
        for (int i2 = 0; i2 < 23; i2++) {
            c62 c62Var20 = new c62(ps4.h(i2, "kotlin.jvm.functions.Function"));
            a(new aq0(c62Var20.b(), c62Var20.a.g()), new aq0(ey5.k, cv3.e("Function" + i2)));
            b(new c62(b + i2), g);
        }
        for (int i3 = 0; i3 < 22; i3++) {
            b(new c62(d + i3), g);
        }
        b(new c62("kotlin.concurrent.atomics.AtomicInt"), e(AtomicInteger.class));
        b(new c62("kotlin.concurrent.atomics.AtomicLong"), e(AtomicLong.class));
        b(new c62("kotlin.concurrent.atomics.AtomicBoolean"), e(AtomicBoolean.class));
        b(new c62("kotlin.concurrent.atomics.AtomicReference"), e(AtomicReference.class));
        b(new c62("kotlin.concurrent.atomics.AtomicIntArray"), e(AtomicIntegerArray.class));
        b(new c62("kotlin.concurrent.atomics.AtomicLongArray"), e(AtomicLongArray.class));
        b(new c62("kotlin.concurrent.atomics.AtomicArray"), e(AtomicReferenceArray.class));
        b(dy5.b.i(), e(Void.class));
    }

    public static void a(aq0 aq0Var, aq0 aq0Var2) {
        h.put(aq0Var.a().a, aq0Var2);
        b(aq0Var2.a(), aq0Var);
    }

    public static void b(c62 c62Var, aq0 aq0Var) {
        n.add(c62Var);
        i.put(c62Var.a, aq0Var);
    }

    public static void c(Class cls, c62 c62Var) {
        aq0 aq0VarE = e(cls);
        c62Var.getClass();
        a(aq0VarE, new aq0(c62Var.b(), c62Var.a.g()));
    }

    public static void d(Class cls, d62 d62Var) {
        c(cls, d62Var.i());
    }

    public static aq0 e(Class cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass != null) {
            return e(declaringClass).d(cv3.e(cls.getSimpleName()));
        }
        String canonicalName = cls.getCanonicalName();
        canonicalName.getClass();
        c62 c62Var = new c62(canonicalName);
        return new aq0(c62Var.b(), c62Var.a.g());
    }

    public static boolean f(d62 d62Var, String str, boolean z) {
        String str2 = d62Var.a;
        if (q06.c0(str2, str, false)) {
            String strSubstring = str2.substring(str.length());
            if (!j06.C0(strSubstring, '0')) {
                Integer numD0 = q06.d0(strSubstring);
                int i2 = z ? 22 : 23;
                if (numD0 != null && numD0.intValue() >= i2) {
                    return true;
                }
            }
        }
        return false;
    }

    public static aq0 g(c62 c62Var) {
        c62Var.getClass();
        return (aq0) h.get(c62Var.a);
    }

    public static aq0 h(d62 d62Var) {
        d62Var.getClass();
        if (f(d62Var, a, false) || f(d62Var, c, true)) {
            return e;
        }
        return (f(d62Var, b, false) || f(d62Var, d, true)) ? g : (aq0) i.get(d62Var);
    }

    public static c62 i(d62 d62Var) {
        return (c62) k.get(d62Var);
    }
}
