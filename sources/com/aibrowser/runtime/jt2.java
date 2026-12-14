package com.aibrowser.runtime;

import java.util.ArrayList;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class jt2 implements yj2 {
    public static final /* synthetic */ long l;
    public static final /* synthetic */ long m;
    public static final /* synthetic */ long n;
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;
    public final sz3 k;

    static {
        Unsafe unsafe = mx.a;
        m = unsafe.objectFieldOffset(jt2.class.getDeclaredField("_isCompleting$volatile"));
        n = unsafe.objectFieldOffset(jt2.class.getDeclaredField("_rootCause$volatile"));
        l = unsafe.objectFieldOffset(jt2.class.getDeclaredField("_exceptionsHolder$volatile"));
    }

    public jt2(sz3 sz3Var, Throwable th) {
        this.k = sz3Var;
        this._rootCause$volatile = th;
    }

    public final void a(Throwable th) {
        Throwable thC = c();
        if (thC == null) {
            mx.a.putObjectVolatile(this, n, th);
            return;
        }
        if (th == thC) {
            return;
        }
        Unsafe unsafe = mx.a;
        long j = l;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        if (objectVolatile == null) {
            unsafe.putObjectVolatile(this, j, th);
            return;
        }
        if (!(objectVolatile instanceof Throwable)) {
            if (objectVolatile instanceof ArrayList) {
                ((ArrayList) objectVolatile).add(th);
                return;
            } else {
                lw.i("State is ", objectVolatile);
                return;
            }
        }
        if (th == objectVolatile) {
            return;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(objectVolatile);
        arrayList.add(th);
        unsafe.putObjectVolatile(this, j, arrayList);
    }

    @Override // com.aibrowser.runtime.yj2
    public final boolean b() {
        return c() == null;
    }

    public final Throwable c() {
        return (Throwable) mx.a.getObjectVolatile(this, n);
    }

    @Override // com.aibrowser.runtime.yj2
    public final sz3 d() {
        return this.k;
    }

    public final boolean e() {
        return c() != null;
    }

    public final boolean f() {
        return mx.a.getIntVolatile(this, m) == 1;
    }

    public final ArrayList g(Throwable th) {
        ArrayList arrayList;
        Unsafe unsafe = mx.a;
        long j = l;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        if (objectVolatile == null) {
            arrayList = new ArrayList(4);
        } else if (objectVolatile instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(objectVolatile);
            arrayList = arrayList2;
        } else {
            if (!(objectVolatile instanceof ArrayList)) {
                lw.i("State is ", objectVolatile);
                return null;
            }
            arrayList = (ArrayList) objectVolatile;
        }
        Throwable thC = c();
        if (thC != null) {
            arrayList.add(0, thC);
        }
        if (th != null && !th.equals(thC)) {
            arrayList.add(th);
        }
        unsafe.putObjectVolatile(this, j, t60.C);
        return arrayList;
    }

    public final String toString() {
        return "Finishing[cancelling=" + e() + ", completing=" + f() + ", rootCause=" + c() + ", exceptions=" + mx.a.getObjectVolatile(this, l) + ", list=" + this.k + ']';
    }
}
