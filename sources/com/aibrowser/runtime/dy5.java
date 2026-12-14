package com.aibrowser.runtime;

import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dy5 {
    public static final c62 A;
    public static final c62 B;
    public static final c62 C;
    public static final c62 D;
    public static final c62 E;
    public static final c62 F;
    public static final c62 G;
    public static final c62 H;
    public static final c62 I;
    public static final c62 J;
    public static final c62 K;
    public static final c62 L;
    public static final c62 M;
    public static final c62 N;
    public static final c62 O;
    public static final c62 P;
    public static final d62 Q;
    public static final aq0 R;
    public static final aq0 S;
    public static final aq0 T;
    public static final aq0 U;
    public static final aq0 V;
    public static final c62 W;
    public static final c62 X;
    public static final c62 Y;
    public static final c62 Z;
    public static final c62 a0;
    public static final c62 b0;
    public static final c62 c0;
    public static final d62 d;
    public static final HashSet d0;
    public static final d62 e;
    public static final HashSet e0;
    public static final d62 f;
    public static final HashMap f0;
    public static final d62 g;
    public static final HashMap g0;
    public static final d62 h;
    public static final d62 i;
    public static final d62 j;
    public static final c62 k;
    public static final c62 l;
    public static final c62 m;
    public static final c62 n;
    public static final c62 o;
    public static final c62 p;
    public static final c62 q;
    public static final c62 r;
    public static final c62 s;
    public static final c62 t;
    public static final c62 u;
    public static final c62 v;
    public static final c62 w;
    public static final c62 x;
    public static final c62 y;
    public static final c62 z;
    public static final d62 a = d("Any").a;
    public static final d62 b = d("Nothing").a;
    public static final d62 c = d("Cloneable").a;

    static {
        d("Suppress");
        d = d("Unit").a;
        e = d("CharSequence").a;
        f = d("String").a;
        g = d("Array").a;
        h = d("Boolean").a;
        d("Char");
        d("Byte");
        d("Short");
        d("Int");
        d("Long");
        d("Float");
        d(sb4.h0);
        i = d("Number").a;
        j = d("Enum").a;
        d("Function");
        k = d("Throwable");
        l = d("Comparable");
        c62 c62Var = ey5.n;
        c62Var.a(cv3.e("IntRange"));
        c62Var.a(cv3.e("LongRange"));
        m = d("Deprecated");
        d("DeprecatedSinceKotlin");
        n = d("DeprecationLevel");
        o = d("ReplaceWith");
        p = d("ExtensionFunctionType");
        q = d("ContextFunctionTypeParams");
        c62 c62VarD = d("ParameterName");
        r = c62VarD;
        sc8.b(c62VarD);
        s = d("Annotation");
        c62 c62VarA = a("Target");
        t = c62VarA;
        sc8.b(c62VarA);
        u = a("AnnotationTarget");
        v = a("AnnotationRetention");
        c62 c62VarA2 = a("Retention");
        w = c62VarA2;
        sc8.b(c62VarA2);
        sc8.b(a("Repeatable"));
        x = a("MustBeDocumented");
        y = d("UnsafeVariance");
        d("PublishedApi");
        ey5.o.a(cv3.e("AccessibleLateinitPropertyLiteral"));
        c62 c62Var2 = new c62("kotlin.internal.PlatformDependent");
        z = c62Var2;
        sc8.b(c62Var2);
        d("IntroducedAt");
        A = b("Iterator");
        B = b("Iterable");
        C = b("Collection");
        D = b(wb4.n);
        E = b("ListIterator");
        F = b("Set");
        c62 c62VarB = b("Map");
        G = c62VarB;
        H = c62VarB.a(cv3.e("Entry"));
        I = b("MutableIterator");
        J = b("MutableIterable");
        K = b("MutableCollection");
        L = b("MutableList");
        M = b("MutableListIterator");
        N = b("MutableSet");
        c62 c62VarB2 = b("MutableMap");
        O = c62VarB2;
        P = c62VarB2.a(cv3.e("MutableEntry"));
        Q = e("KClass");
        e("KType");
        e("KCallable");
        e("KProperty0");
        e("KProperty1");
        e("KProperty2");
        e("KMutableProperty0");
        e("KMutableProperty1");
        e("KMutableProperty2");
        d62 d62VarE = e("KProperty");
        e("KMutableProperty");
        R = sc8.b(d62VarE.i());
        e("KDeclarationContainer");
        e("findAssociatedObject");
        c62 c62VarD2 = d("UByte");
        c62 c62VarD3 = d("UShort");
        c62 c62VarD4 = d("UInt");
        c62 c62VarD5 = d("ULong");
        S = sc8.b(c62VarD2);
        T = sc8.b(c62VarD3);
        U = sc8.b(c62VarD4);
        V = sc8.b(c62VarD5);
        W = d("UByteArray");
        X = d("UShortArray");
        Y = d("UIntArray");
        Z = d("ULongArray");
        c("AtomicInt");
        c("AtomicLong");
        c("AtomicBoolean");
        c("AtomicReference");
        a0 = c("AtomicIntArray");
        b0 = c("AtomicLongArray");
        c0 = c("AtomicArray");
        int length = mt4.values().length;
        HashSet hashSet = new HashSet(length < 3 ? 3 : (length / 3) + length + 1);
        for (mt4 mt4Var : mt4.values()) {
            hashSet.add(mt4Var.k);
        }
        d0 = hashSet;
        int length2 = mt4.values().length;
        HashSet hashSet2 = new HashSet(length2 < 3 ? 3 : (length2 / 3) + length2 + 1);
        for (mt4 mt4Var2 : mt4.values()) {
            hashSet2.add(mt4Var2.l);
        }
        e0 = hashSet2;
        int length3 = mt4.values().length;
        HashMap map = new HashMap(length3 < 3 ? 3 : (length3 / 3) + length3 + 1);
        for (mt4 mt4Var3 : mt4.values()) {
            String strB = mt4Var3.k.b();
            strB.getClass();
            map.put(d(strB).a, mt4Var3);
        }
        f0 = map;
        int length4 = mt4.values().length;
        HashMap map2 = new HashMap(length4 >= 3 ? (length4 / 3) + length4 + 1 : 3);
        for (mt4 mt4Var4 : mt4.values()) {
            String strB2 = mt4Var4.l.b();
            strB2.getClass();
            map2.put(d(strB2).a, mt4Var4);
        }
        g0 = map2;
    }

    public static c62 a(String str) {
        return ey5.l.a(cv3.e(str));
    }

    public static c62 b(String str) {
        return ey5.m.a(cv3.e(str));
    }

    public static c62 c(String str) {
        return ey5.p.a(cv3.e(str));
    }

    public static c62 d(String str) {
        return ey5.k.a(cv3.e(str));
    }

    public static final d62 e(String str) {
        return ey5.i.a(cv3.e(str)).a;
    }
}
