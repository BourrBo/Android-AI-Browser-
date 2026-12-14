package com.aibrowser.runtime;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class xy5 extends y1 implements e12, r92, vy5, hu3 {
    public static final /* synthetic */ long p = mx.a.objectFieldOffset(xy5.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public int o;

    public xy5(Object obj) {
        this._state$volatile = obj;
    }

    @Override // com.aibrowser.runtime.hu3
    public final boolean B(Object obj) {
        i(obj);
        return true;
    }

    @Override // com.aibrowser.runtime.r92
    public final e12 U(u21 u21Var, int i, kd0 kd0Var) {
        return (((i < 0 || i >= 2) && i != -2) || kd0Var != kd0.l) ? y75.x(this, u21Var, i, kd0Var) : this;
    }

    @Override // com.aibrowser.runtime.y1
    public final z1 b() {
        return new yy5();
    }

    @Override // com.aibrowser.runtime.y1
    public final z1[] c() {
        return new yy5[2];
    }

    @Override // com.aibrowser.runtime.f12
    public final Object d(Object obj, g11 g11Var) {
        i(obj);
        return nm6.a;
    }

    @Override // com.aibrowser.runtime.iq5
    public final List e() {
        return qp2.V(getValue());
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00ee A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:14:0x0032, B:33:0x0082, B:35:0x008c, B:38:0x0093, B:39:0x0097, B:41:0x009a, B:51:0x00bb, B:54:0x00cb, B:55:0x00e7, B:61:0x00f7, B:58:0x00ee, B:60:0x00f4, B:43:0x00a0, B:47:0x00a7, B:21:0x0047, B:24:0x0050, B:32:0x0073, B:27:0x005e, B:29:0x0062), top: B:68:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:? A[LOOP:0: B:55:0x00e7->B:73:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00ca -> B:33:0x0082). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.e12
    public final java.lang.Object f0(com.aibrowser.runtime.f12 r14, com.aibrowser.runtime.g11 r15) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.xy5.f0(com.aibrowser.runtime.f12, com.aibrowser.runtime.g11):java.lang.Object");
    }

    @Override // com.aibrowser.runtime.vy5
    public final Object getValue() {
        nv5 nv5Var = b91.e;
        Object objectVolatile = mx.a.getObjectVolatile(this, p);
        if (objectVolatile == nv5Var) {
            return null;
        }
        return objectVolatile;
    }

    public final boolean h(Object obj, Object obj2) {
        nv5 nv5Var = b91.e;
        if (obj == null) {
            obj = nv5Var;
        }
        if (obj2 == null) {
            obj2 = nv5Var;
        }
        return j(obj, obj2);
    }

    public final void i(Object obj) {
        if (obj == null) {
            obj = b91.e;
        }
        j(null, obj);
    }

    public final boolean j(Object obj, Object obj2) {
        int i;
        z1[] z1VarArr;
        nv5 nv5Var;
        synchronized (this) {
            Unsafe unsafe = mx.a;
            long j = p;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !qp2.o(objectVolatile, obj)) {
                return false;
            }
            if (qp2.o(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.o;
            if ((i2 & 1) != 0) {
                this.o = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.o = i3;
            z1[] z1VarArr2 = this.k;
            while (true) {
                yy5[] yy5VarArr = (yy5[]) z1VarArr2;
                if (yy5VarArr != null) {
                    for (yy5 yy5Var : yy5VarArr) {
                        if (yy5Var != null) {
                            AtomicReference atomicReference = yy5Var.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 == null || obj3 == (nv5Var = rl3.O)) {
                                    break;
                                }
                                nv5 nv5Var2 = rl3.N;
                                if (obj3 != nv5Var2) {
                                    do {
                                        if (atomicReference.compareAndSet(obj3, nv5Var2)) {
                                            ((jl0) obj3).resumeWith(nm6.a);
                                            break;
                                        }
                                    } while (atomicReference.get() == obj3);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(obj3, nv5Var)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == obj3);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.o;
                    if (i == i3) {
                        this.o = i3 + 1;
                        return true;
                    }
                    z1VarArr = this.k;
                }
                z1VarArr2 = z1VarArr;
                i3 = i;
            }
        }
    }

    @Override // com.aibrowser.runtime.hu3
    public final void x() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }
}
