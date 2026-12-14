package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ew5 {
    public final k82 a;
    public boolean c;
    public c44 h;
    public dw5 i;
    public final AtomicReference b = new AtomicReference(null);
    public final i0 d = new i0(this, 13);
    public final b6 e = new b6(this, 27);
    public final nu3 f = new nu3(0, new dw5[16]);
    public final Object g = new Object();
    public long j = -1;

    public ew5(k82 k82Var) {
        this.a = k82Var;
    }

    public final void a() {
        synchronized (this.g) {
            nu3 nu3Var = this.f;
            Object[] objArr = nu3Var.k;
            int i = nu3Var.m;
            for (int i2 = 0; i2 < i; i2++) {
                dw5 dw5Var = (dw5) objArr[i2];
                dw5Var.e.a();
                dw5Var.f.a();
                dw5Var.l.a();
                dw5Var.m.clear();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0074 A[Catch: all -> 0x008e, LOOP:1: B:14:0x002d->B:26:0x0074, LOOP_END, TryCatch #0 {all -> 0x008e, blocks: (B:4:0x0007, B:8:0x0011, B:27:0x0078, B:29:0x0080, B:34:0x0090, B:31:0x0085, B:11:0x0021, B:14:0x002d, B:16:0x0041, B:18:0x004f, B:20:0x0059, B:22:0x0069, B:26:0x0074, B:35:0x0094), top: B:40:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0078 A[EDGE_INSN: B:47:0x0078->B:27:0x0078 BREAK  A[LOOP:1: B:14:0x002d->B:26:0x0074], SYNTHETIC] */
    public final void b(Object obj) {
        int i;
        synchronized (this.g) {
            try {
                nu3 nu3Var = this.f;
                int i2 = nu3Var.m;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    Object[] objArr = nu3Var.k;
                    if (i3 < i2) {
                        dw5 dw5Var = (dw5) objArr[i3];
                        pt3 pt3Var = (pt3) dw5Var.f.l(obj);
                        if (pt3Var == null) {
                            i = i3;
                        } else {
                            Object[] objArr2 = pt3Var.b;
                            int[] iArr = pt3Var.c;
                            long[] jArr = pt3Var.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i5 = 0;
                                while (true) {
                                    long j = jArr[i5];
                                    i = i3;
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i6 = 8 - ((~(i5 - length)) >>> 31);
                                        for (int i7 = 0; i7 < i6; i7++) {
                                            if ((j & 255) < 128) {
                                                int i8 = (i5 << 3) + i7;
                                                Object obj2 = objArr2[i8];
                                                int i9 = iArr[i8];
                                                dw5Var.c(obj, obj2);
                                            }
                                            j >>= 8;
                                        }
                                        if (i6 != 8) {
                                            break;
                                        }
                                        if (i5 != length) {
                                            break;
                                        }
                                        i5++;
                                        i3 = i;
                                    } else if (i5 != length) {
                                        break;
                                        break;
                                    } else {
                                        i5++;
                                        i3 = i;
                                    }
                                }
                            } else {
                                i = i3;
                            }
                        }
                        if (!dw5Var.f.j()) {
                            i4++;
                        } else if (i4 > 0) {
                            Object[] objArr3 = nu3Var.k;
                            objArr3[i - i4] = objArr3[i];
                        }
                        i3 = i + 1;
                    } else {
                        int i10 = i2 - i4;
                        Arrays.fill(objArr, i10, i2, (Object) null);
                        nu3Var.m = i10;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z;
        Set set;
        Set set2;
        synchronized (this.g) {
            z = this.c;
        }
        if (z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            AtomicReference atomicReference = this.b;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                Object obj2 = null;
                Object objSubList = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        ix0.b("Unexpected notification");
                        lw.m();
                        return false;
                    }
                    List list = (List) obj;
                    Set set3 = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                    set2 = set3;
                    obj2 = objSubList;
                }
                do {
                    if (atomicReference.compareAndSet(obj, obj2)) {
                        set = set2;
                        break;
                    }
                } while (atomicReference.get() == obj);
            }
            if (set == null) {
                return z2;
            }
            synchronized (this.g) {
                nu3 nu3Var = this.f;
                Object[] objArr = nu3Var.k;
                int i = nu3Var.m;
                for (int i2 = 0; i2 < i; i2++) {
                    z2 = ((dw5) objArr[i2]).a(set) || z2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:142:0x0222 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x01df  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d(Object obj, k82 k82Var, z72 z72Var) {
        nu3 nu3Var;
        Object obj2;
        dw5 dw5Var;
        boolean z;
        dw5 dw5Var2;
        long j;
        long j2;
        dw5 dw5Var3;
        jv5 xg6Var;
        long j3;
        pt3 pt3Var;
        int i;
        long j4;
        pt3 pt3Var2;
        long jO = hq2.o();
        synchronized (this.g) {
            nu3Var = this.f;
            Object[] objArr = nu3Var.k;
            int i2 = nu3Var.m;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    obj2 = null;
                    break;
                }
                obj2 = objArr[i3];
                if (((dw5) obj2).a == k82Var) {
                    break;
                } else {
                    i3++;
                }
            }
            dw5Var = (dw5) obj2;
            z = true;
            if (dw5Var == null) {
                k82Var.getClass();
                pj6.S(1, k82Var);
                dw5Var = new dw5(k82Var);
                nu3Var.b(dw5Var);
            }
            dw5Var2 = this.i;
            j = this.j;
        }
        Object obj3 = nu3Var;
        if (j != -1 && j != jO) {
            obj3 = nu3Var;
            String name = Thread.currentThread().getName();
            StringBuilder sb = new StringBuilder("Detected multithreaded access to SnapshotStateObserver: previousThreadId=");
            sb.append(j);
            sb.append("), currentThread={id=");
            sb.append(jO);
            sb.append(", name=");
            sb.append(name);
            sb.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            ur4.a(sb.toString());
            obj3 = sb;
        }
        try {
            obj3 = nu3Var;
            synchronized (this.g) {
                try {
                    this.i = dw5Var;
                    this.j = jO;
                } catch (Throwable th) {
                    th = th;
                    j2 = obj3;
                }
            }
            b6 b6Var = this.e;
            Object obj4 = dw5Var.b;
            pt3 pt3Var3 = dw5Var.c;
            int i4 = dw5Var.d;
            dw5Var.b = obj;
            dw5Var.c = (pt3) dw5Var.f.g(obj);
            if (dw5Var.d == -1) {
                dw5Var.d = Long.hashCode(sv5.h().g());
            }
            y92 y92Var = dw5Var.i;
            nu3 nu3VarA = zv5.a();
            try {
                nu3VarA.b(y92Var);
                if (b6Var == null) {
                    z72Var.a();
                    dw5Var3 = dw5Var;
                } else {
                    jv5 jv5Var = (jv5) sv5.b.u();
                    if (jv5Var instanceof xg6) {
                        dw5Var3 = dw5Var;
                        if (((xg6) jv5Var).t == hq2.o()) {
                            k82 k82Var2 = ((xg6) jv5Var).r;
                            k82 k82Var3 = ((xg6) jv5Var).s;
                            try {
                                ((xg6) jv5Var).r = sv5.i(b6Var, k82Var2, true);
                                ((xg6) jv5Var).s = k82Var3;
                                z72Var.a();
                                ((xg6) jv5Var).r = k82Var2;
                                ((xg6) jv5Var).s = k82Var3;
                            } catch (Throwable th2) {
                                ((xg6) jv5Var).r = k82Var2;
                                ((xg6) jv5Var).s = k82Var3;
                                throw th2;
                            }
                        }
                    } else {
                        dw5Var3 = dw5Var;
                    }
                    if (jv5Var == null || (jv5Var instanceof iu3)) {
                        xg6Var = new xg6(jv5Var instanceof iu3 ? (iu3) jv5Var : null, b6Var, null, true, false);
                    } else {
                        xg6Var = jv5Var.u(b6Var);
                    }
                    try {
                        jv5 jv5VarJ = xg6Var.j();
                        try {
                            z72Var.a();
                            jv5.q(jv5VarJ);
                            xg6Var.c();
                        } catch (Throwable th3) {
                            try {
                                jv5.q(jv5VarJ);
                                throw th3;
                            } catch (Throwable th4) {
                                th = th4;
                                try {
                                    xg6Var.c();
                                    throw th;
                                } catch (Throwable th5) {
                                    th = th5;
                                    nu3VarA.k(nu3VarA.m - 1);
                                    throw th;
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
                nu3VarA.k(nu3VarA.m - 1);
                dw5 dw5Var4 = dw5Var3;
                Object obj5 = dw5Var4.b;
                obj5.getClass();
                int i5 = dw5Var4.d;
                pt3 pt3Var4 = dw5Var4.c;
                if (pt3Var4 != null) {
                    try {
                        long[] jArr = pt3Var4.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i6 = 0;
                            while (true) {
                                long j5 = jArr[i6];
                                boolean z2 = z;
                                pt3 pt3Var5 = pt3Var4;
                                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                                    int i8 = 0;
                                    while (i8 < i7) {
                                        if ((j5 & 255) < 128) {
                                            i = i8;
                                            int i9 = (i6 << 3) + i;
                                            j4 = j5;
                                            pt3Var2 = pt3Var5;
                                            Object obj6 = pt3Var2.b[i9];
                                            j3 = j;
                                            try {
                                                boolean z3 = pt3Var2.c[i9] != i5 ? z2 : false;
                                                if (z3) {
                                                    dw5Var4.c(obj5, obj6);
                                                }
                                                if (z3) {
                                                    pt3Var2.f(i9);
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                j2 = j3;
                                                synchronized (this.g) {
                                                    this.i = dw5Var2;
                                                    this.j = j2;
                                                    throw th;
                                                }
                                            }
                                        } else {
                                            i = i8;
                                            j4 = j5;
                                            pt3Var2 = pt3Var5;
                                            j3 = j;
                                        }
                                        i8 = i + 1;
                                        long j6 = j3;
                                        pt3Var5 = pt3Var2;
                                        j5 = j4 >> 8;
                                        j = j6;
                                    }
                                    pt3Var = pt3Var5;
                                    j3 = j;
                                    if (i7 != 8) {
                                        break;
                                    }
                                } else {
                                    pt3Var = pt3Var5;
                                    j3 = j;
                                }
                                if (i6 == length) {
                                    break;
                                }
                                i6++;
                                pt3Var4 = pt3Var;
                                z = z2;
                                j = j3;
                            }
                        } else {
                            j3 = j;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        j3 = j;
                        j2 = j3;
                        synchronized (this.g) {
                            this.i = dw5Var2;
                            this.j = j2;
                        }
                        throw th;
                    }
                } else {
                    j3 = j;
                }
                dw5Var4.b = obj4;
                dw5Var4.c = pt3Var3;
                dw5Var4.d = i4;
                synchronized (this.g) {
                    this.i = dw5Var2;
                    this.j = j3;
                }
            } catch (Throwable th9) {
                th = th9;
                nu3VarA.k(nu3VarA.m - 1);
                throw th;
            }
        } catch (Throwable th10) {
            th = th10;
            j2 = j;
        }
    }

    public final void e() {
        i0 i0Var = this.d;
        sv5.b(sv5.a);
        synchronized (sv5.c) {
            sv5.h = is0.U0(sv5.h, i0Var);
        }
        this.h = new c44(i0Var);
    }
}
