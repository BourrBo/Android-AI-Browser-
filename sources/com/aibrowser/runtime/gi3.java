package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gi3 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(gi3.class, Object.class, "_next$volatile");
    public static final nv5 f;
    public static final /* synthetic */ long g;
    public static final /* synthetic */ long h;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;
    public final int a;
    public final boolean b;
    public final int c;
    public final /* synthetic */ AtomicReferenceArray d;

    static {
        Unsafe unsafe = mx.a;
        g = unsafe.objectFieldOffset(gi3.class.getDeclaredField("_next$volatile"));
        h = unsafe.objectFieldOffset(gi3.class.getDeclaredField("_state$volatile"));
        f = new nv5((Object) "REMOVE_FROZEN", (byte) 6);
    }

    public gi3(int i, boolean z) {
        this.a = i;
        this.b = z;
        int i2 = i - 1;
        this.c = i2;
        this.d = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            lw.r("Check failed.");
            throw null;
        }
        if ((i & i2) == 0) {
            return;
        }
        lw.r("Check failed.");
        throw null;
    }

    public final int a(Object obj) {
        gi3 gi3Var = this;
        while (true) {
            Unsafe unsafe = mx.a;
            long j = h;
            long longVolatile = unsafe.getLongVolatile(gi3Var, j);
            if ((3458764513820540928L & longVolatile) != 0) {
                return (2305843009213693952L & longVolatile) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & longVolatile);
            int i2 = (int) ((1152921503533105152L & longVolatile) >> 30);
            int i3 = gi3Var.c;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            boolean z = gi3Var.b;
            AtomicReferenceArray atomicReferenceArray = gi3Var.d;
            if (z || atomicReferenceArray.get(i2 & i3) == null) {
                if (unsafe.compareAndSwapLong(gi3Var, h, longVolatile, ((-1152921503533105153L) & longVolatile) | (((long) ((i2 + 1) & 1073741823)) << 30))) {
                    atomicReferenceArray.set(i2 & i3, obj);
                    gi3 gi3VarC = this;
                    while ((mx.a.getLongVolatile(gi3VarC, j) & 1152921504606846976L) != 0) {
                        gi3VarC = gi3VarC.c();
                        AtomicReferenceArray atomicReferenceArray2 = gi3VarC.d;
                        int i4 = gi3VarC.c & i2;
                        Object obj2 = atomicReferenceArray2.get(i4);
                        if ((obj2 instanceof fi3) && ((fi3) obj2).a == i2) {
                            atomicReferenceArray2.set(i4, obj);
                        } else {
                            gi3VarC = null;
                        }
                        if (gi3VarC == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
                gi3Var = this;
            } else {
                int i5 = gi3Var.a;
                if (i5 < 1024 || ((i2 - i) & 1073741823) > (i5 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final boolean b() {
        while (true) {
            long longVolatile = mx.a.getLongVolatile(this, h);
            if ((longVolatile & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & longVolatile) != 0) {
                return false;
            }
            gi3 gi3Var = this;
            if (mx.a.compareAndSwapLong(gi3Var, h, longVolatile, longVolatile | 2305843009213693952L)) {
                return true;
            }
            this = gi3Var;
        }
    }

    public final gi3 c() {
        long longVolatile;
        gi3 gi3Var;
        while (true) {
            Unsafe unsafe = mx.a;
            long j = h;
            longVolatile = unsafe.getLongVolatile(this, j);
            if ((longVolatile & 1152921504606846976L) != 0) {
                gi3Var = this;
                break;
            }
            long j2 = 1152921504606846976L | longVolatile;
            gi3Var = this;
            if (unsafe.compareAndSwapLong(gi3Var, j, longVolatile, j2)) {
                longVolatile = j2;
                break;
            }
            this = gi3Var;
        }
        while (true) {
            gi3 gi3Var2 = (gi3) mx.a.getObjectVolatile(gi3Var, g);
            if (gi3Var2 != null) {
                return gi3Var2;
            }
            gi3 gi3Var3 = new gi3(gi3Var.a * 2, gi3Var.b);
            int i = (int) (1073741823 & longVolatile);
            int i2 = (int) ((1152921503533105152L & longVolatile) >> 30);
            while (true) {
                int i3 = gi3Var.c;
                int i4 = i & i3;
                if (i4 != (i3 & i2)) {
                    Object fi3Var = gi3Var.d.get(i4);
                    if (fi3Var == null) {
                        fi3Var = new fi3(i);
                    }
                    gi3Var3.d.set(gi3Var3.c & i, fi3Var);
                    i++;
                }
            }
            mx.a.putLongVolatile(gi3Var3, h, longVolatile & (-1152921504606846977L));
            gt2.q(gi3Var, gi3Var3);
        }
    }

    public final Object d() {
        gi3 gi3VarC = this;
        while (true) {
            Unsafe unsafe = mx.a;
            long j = h;
            long longVolatile = unsafe.getLongVolatile(gi3VarC, j);
            if ((longVolatile & 1152921504606846976L) != 0) {
                return f;
            }
            int i = (int) (longVolatile & 1073741823);
            int i2 = gi3VarC.c;
            int i3 = ((int) ((1152921503533105152L & longVolatile) >> 30)) & i2;
            int i4 = i2 & i;
            if (i3 != i4) {
                AtomicReferenceArray atomicReferenceArray = gi3VarC.d;
                Object obj = atomicReferenceArray.get(i4);
                boolean z = gi3VarC.b;
                if (obj == null) {
                    if (z) {
                    }
                } else if (!(obj instanceof fi3)) {
                    long j2 = (i + 1) & 1073741823;
                    if (unsafe.compareAndSwapLong(gi3VarC, j, longVolatile, (longVolatile & (-1073741824)) | j2)) {
                        atomicReferenceArray.set(i4, null);
                        return obj;
                    }
                    gi3VarC = this;
                    if (z) {
                        while (true) {
                            Unsafe unsafe2 = mx.a;
                            long j3 = h;
                            long longVolatile2 = unsafe2.getLongVolatile(gi3VarC, j3);
                            int i5 = (int) (longVolatile2 & 1073741823);
                            if ((longVolatile2 & 1152921504606846976L) != 0) {
                                gi3VarC = gi3VarC.c();
                            } else {
                                if (unsafe2.compareAndSwapLong(gi3VarC, j3, longVolatile2, (longVolatile2 & (-1073741824)) | j2)) {
                                    gi3VarC.d.set(gi3VarC.c & i5, null);
                                    gi3VarC = null;
                                } else {
                                    continue;
                                }
                            }
                            if (gi3VarC == null) {
                                return obj;
                            }
                        }
                    }
                }
            }
            return null;
        }
    }
}
