package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jy0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater k;
    public static final /* synthetic */ long l;
    public static final /* synthetic */ long m;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = mx.a;
        l = unsafe.objectFieldOffset(jy0.class.getDeclaredField("_next$volatile"));
        k = AtomicReferenceFieldUpdater.newUpdater(jy0.class, Object.class, "_prev$volatile");
        m = unsafe.objectFieldOffset(jy0.class.getDeclaredField("_prev$volatile"));
    }

    public jy0(yj5 yj5Var) {
        this._prev$volatile = yj5Var;
    }

    public final void a() {
        mx.a.putObjectVolatile(this, m, (Object) null);
    }

    public final jy0 c() {
        Object objectVolatile = mx.a.getObjectVolatile(this, l);
        if (objectVolatile == qp2.a) {
            return null;
        }
        return (jy0) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        Unsafe unsafe;
        Object objectVolatile;
        jy0 jy0VarC;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = mx.a;
            long j = m;
            jy0 jy0Var = (jy0) unsafe2.getObjectVolatile(this, j);
            while (jy0Var != null && jy0Var.d()) {
                jy0Var = (jy0) mx.a.getObjectVolatile(jy0Var, j);
            }
            jy0 jy0VarC2 = c();
            jy0VarC2.getClass();
            while (jy0VarC2.d() && (jy0VarC = jy0VarC2.c()) != null) {
                jy0VarC2 = jy0VarC;
            }
            do {
                unsafe = mx.a;
                objectVolatile = unsafe.getObjectVolatile(jy0VarC2, j);
            } while (!l8.t(jy0VarC2, objectVolatile, ((jy0) objectVolatile) == null ? null : jy0Var));
            if (jy0Var != null) {
                unsafe.putObjectVolatile(jy0Var, l, jy0VarC2);
            }
            if (!jy0VarC2.d() || jy0VarC2.c() == null) {
                if (jy0Var == null || !jy0Var.d()) {
                    return;
                }
            }
        }
    }
}
