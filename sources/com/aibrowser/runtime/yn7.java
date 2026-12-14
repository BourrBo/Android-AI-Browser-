package com.aibrowser.runtime;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yn7 {
    public static final vs0 a;
    public static final float b;
    public static final vs0 c;
    public static final vs0 d;

    static {
        vs0 vs0Var = vs0.s;
        a = vs0Var;
        b = 0.38f;
        c = vs0Var;
        d = vs0.u;
    }

    public static vs0 a() {
        return a;
    }

    public static float b() {
        return b;
    }

    public static vs0 c() {
        return c;
    }

    public static vs0 d() {
        return d;
    }

    public static final void e(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void f() {
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
    }

    public static final void g(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static final void h(String str) {
        throw new NoSuchElementException(str);
    }
}
