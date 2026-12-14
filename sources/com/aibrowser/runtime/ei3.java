package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class ei3 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(ei3.class, Object.class, "_cur$volatile");
    public static final /* synthetic */ long b = mx.a.objectFieldOffset(ei3.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new gi3(8, false);

    public final boolean a(Runnable runnable) {
        ei3 ei3Var;
        while (true) {
            Unsafe unsafe = mx.a;
            long j = b;
            gi3 gi3Var = (gi3) unsafe.getObjectVolatile(this, j);
            int iA = gi3Var.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                gi3 gi3VarC = gi3Var.c();
                while (true) {
                    Unsafe unsafe2 = mx.a;
                    ei3Var = this;
                    if (unsafe2.compareAndSwapObject(ei3Var, b, gi3Var, gi3VarC) || unsafe2.getObjectVolatile(ei3Var, j) != gi3Var) {
                        break;
                    }
                    this = ei3Var;
                }
            } else {
                if (iA == 2) {
                    return false;
                }
                ei3Var = this;
            }
            this = ei3Var;
        }
    }

    public final int b() {
        gi3 gi3Var = (gi3) mx.a.getObjectVolatile(this, b);
        gi3Var.getClass();
        long longVolatile = mx.a.getLongVolatile(gi3Var, gi3.h);
        return 1073741823 & (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile)));
    }

    public final Object c() {
        ei3 ei3Var;
        while (true) {
            Unsafe unsafe = mx.a;
            long j = b;
            gi3 gi3Var = (gi3) unsafe.getObjectVolatile(this, j);
            Object objD = gi3Var.d();
            if (objD != gi3.f) {
                return objD;
            }
            gi3 gi3VarC = gi3Var.c();
            while (true) {
                ei3Var = this;
                if (mx.a.compareAndSwapObject(ei3Var, b, gi3Var, gi3VarC) || mx.a.getObjectVolatile(ei3Var, j) != gi3Var) {
                    break;
                }
                this = ei3Var;
            }
            this = ei3Var;
        }
    }
}
