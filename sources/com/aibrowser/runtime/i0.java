package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i0 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ i0(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    /* JADX WARN: Code duplicated, block: B:205:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x010d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x010f A[LOOP:2: B:41:0x00d9->B:54:0x010f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:76:0x0166  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) throws ni1 {
        ub5 ub5Var;
        char c;
        char c2;
        Object objT0;
        char c3 = 7;
        il0 il0VarY = null;
        dn5Var = null;
        dn5Var = null;
        dn5Var = null;
        dn5 dn5Var = null;
        switch (this.k) {
            case 0:
                k0 k0Var = (k0) this.l;
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k0Var.a(0, z92Var);
                } else {
                    z92Var.Q();
                }
                return nm6.a;
            case 1:
                ((Integer) obj2).getClass();
                g70.a((lq3) this.l, (z92) obj, hw2.z(1));
                return nm6.a;
            case 2:
                ((Integer) obj2).getClass();
                ((yw0) this.l).a(hw2.z(1), (z92) obj);
                return nm6.a;
            case 3:
                z92 z92Var2 = (z92) this.l;
                lq3 lq3Var = (lq3) obj;
                lq3 lq3VarC0 = (jq3) obj2;
                if (lq3VarC0 instanceof cx0) {
                    p82 p82Var = ((cx0) lq3VarC0).Y;
                    pj6.S(3, p82Var);
                    lq3VarC0 = he.c0(z92Var2, (lq3) p82Var.f(iq3.k, z92Var2, 0));
                }
                return lq3Var.y0(lq3VarC0);
            case 4:
                v35 v35Var = (v35) this.l;
                ((Integer) obj).getClass();
                if (obj2 instanceof mw0) {
                    mw0 mw0Var = (mw0) obj2;
                    eu3 eu3Var = v35Var.h;
                    if (eu3Var == null) {
                        eu3 eu3Var2 = hd5.a;
                        eu3Var = new eu3();
                        v35Var.h = eu3Var;
                    }
                    eu3Var.k(mw0Var);
                    v35Var.f.b(mw0Var);
                }
                if (obj2 instanceof ea2) {
                    v35Var.e((ea2) obj2);
                }
                if (obj2 instanceof s05) {
                    ((s05) obj2).c();
                }
                return nm6.a;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).getClass();
                qp2.k((mh1) this.l, (z92) obj, hw2.z(1));
                return nm6.a;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                ((gl2) this.l).a(hw2.z(1), (z92) obj);
                return nm6.a;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                ao2.b((mv0) this.l, (z92) obj, hw2.z(7));
                return nm6.a;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                qb5 qb5Var = (qb5) obj;
                List list = (List) ((o82) this.l).invoke(qb5Var, obj2);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    Object obj3 = list.get(i);
                    if (obj3 != null && (ub5Var = qb5Var.l) != null && !ub5Var.c(obj3)) {
                        lw.g("item at index ", i, " can't be saved: ", obj3);
                        return null;
                    }
                }
                if (list.isEmpty()) {
                    return null;
                }
                return new ArrayList(list);
            case lo8.a /* 9 */:
                y05 y05Var = (y05) this.l;
                Set set = (Set) obj;
                synchronized (y05Var.c) {
                    try {
                        if (((v05) y05Var.u.getValue()).compareTo(v05.o) >= 0) {
                            eu3 eu3Var3 = y05Var.h;
                            if (set instanceof id5) {
                                eu3 eu3Var4 = ((id5) set).k;
                                Object[] objArr = eu3Var4.b;
                                long[] jArr = eu3Var4.a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i2 = 0;
                                    while (true) {
                                        long j = jArr[i2];
                                        if ((((~j) << c3) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                                            int i4 = 0;
                                            while (i4 < i3) {
                                                if ((j & 255) < 128) {
                                                    Object obj4 = objArr[(i2 << 3) + i4];
                                                    c2 = c3;
                                                    if (!(obj4 instanceof cz5) || ((cz5) obj4).d(1)) {
                                                        eu3Var3.a(obj4);
                                                    }
                                                } else {
                                                    c2 = c3;
                                                }
                                                j >>= 8;
                                                i4++;
                                                c3 = c2;
                                            }
                                            c = c3;
                                            if (i3 == 8) {
                                            }
                                        } else {
                                            c = c3;
                                        }
                                        if (i2 != length) {
                                            i2++;
                                            c3 = c;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj5 : set) {
                                    if (!(obj5 instanceof cz5) || ((cz5) obj5).d(1)) {
                                        eu3Var3.a(obj5);
                                    }
                                }
                            }
                            il0VarY = y05Var.y();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if (il0VarY != null) {
                    ((jl0) il0VarY).resumeWith(nm6.a);
                }
                return nm6.a;
            case lo8.b /* 10 */:
                bb5 bb5Var = (bb5) this.l;
                int iIntValue2 = ((Integer) obj).intValue();
                s21 s21Var = (s21) obj2;
                t21 key = s21Var.getKey();
                s21 s21VarB0 = bb5Var.l.b0(key);
                if (key == lr0.G) {
                    bt2 bt2Var = (bt2) s21VarB0;
                    bt2 parent = (bt2) s21Var;
                    while (true) {
                        if (parent == null) {
                            parent = null;
                        } else if (parent != bt2Var && (parent instanceof pd5)) {
                            uo0 uo0Var = (uo0) mx.a.getObjectVolatile((pd5) parent, kt2.l);
                            parent = uo0Var != null ? uo0Var.getParent() : null;
                        }
                    }
                    if (parent != bt2Var) {
                        lw.l("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of ", parent, ", expected child of ", bt2Var, ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'");
                        return null;
                    }
                    if (bt2Var != null) {
                        iIntValue2++;
                    }
                } else if (s21Var != s21VarB0) {
                    iIntValue2 = Integer.MIN_VALUE;
                } else {
                    iIntValue2++;
                }
                return Integer.valueOf(iIntValue2);
            case 11:
                av5 av5Var = (av5) this.l;
                z92 z92Var3 = (z92) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (z92Var3.N(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    et2.g(av5Var, null, null, z92Var3, 0);
                } else {
                    z92Var3.Q();
                }
                return nm6.a;
            case lo8.c /* 12 */:
                rs5 rs5Var = (rs5) this.l;
                Set set2 = (Set) obj;
                synchronized (rs5Var.a) {
                    try {
                        eu3 eu3Var5 = rs5Var.d;
                        if (eu3Var5 != null) {
                            Object[] objArr2 = eu3Var5.b;
                            long[] jArr2 = eu3Var5.a;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i5 = 0;
                                while (true) {
                                    long j2 = jArr2[i5];
                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i6 = 8 - ((~(i5 - length2)) >>> 31);
                                        int i7 = 0;
                                        while (true) {
                                            if (i7 < i6) {
                                                if ((j2 & 255) >= 128 || !set2.contains(objArr2[(i5 << 3) + i7])) {
                                                    j2 >>= 8;
                                                    i7++;
                                                } else {
                                                    dn5Var = rs5Var.f;
                                                }
                                            } else if (i6 == 8) {
                                                if (i5 != length2) {
                                                    i5++;
                                                }
                                            }
                                        }
                                    } else if (i5 != length2) {
                                        i5++;
                                    }
                                }
                            }
                        } else if (is0.y0(set2, rs5Var.b)) {
                            dn5Var = rs5Var.f;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (dn5Var != null) {
                    dn5Var.l(nm6.a);
                }
                return nm6.a;
            case 13:
                ew5 ew5Var = (ew5) this.l;
                Set set3 = (Set) obj;
                AtomicReference atomicReference = ew5Var.b;
                while (true) {
                    Object obj6 = atomicReference.get();
                    if (obj6 == null) {
                        objT0 = set3;
                    } else if (obj6 instanceof Set) {
                        objT0 = qp2.W(obj6, set3);
                    } else {
                        if (!(obj6 instanceof List)) {
                            ix0.b("Unexpected notification");
                            lw.m();
                            return null;
                        }
                        objT0 = is0.T0((Collection) obj6, qp2.V(set3));
                    }
                    do {
                        if (atomicReference.compareAndSet(obj6, objT0)) {
                            if (ew5Var.c()) {
                                ew5Var.a.A(new ne5(ew5Var, (byte) 4));
                            }
                            return nm6.a;
                        }
                    } while (atomicReference.get() == obj6);
                }
                break;
            case 14:
                return new vn2(((long) ((w30) this.l).a(0, (int) (((eo2) obj).a & 4294967295L))) & 4294967295L);
            default:
                return new vn2(((x30) this.l).a(0L, ((eo2) obj).a, (p53) obj2));
        }
    }

    public /* synthetic */ i0(Object obj, int i, byte b) {
        this.k = b;
        this.l = obj;
    }
}
