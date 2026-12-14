package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hm7 {
    public static final void a(lq3 lq3Var, float f, long j, z92 z92Var, final int i, final int i2) {
        lq3 lq3Var2;
        int i3;
        final float f2;
        final long j2;
        final lq3 lq3Var3;
        lq3 lq3Var4;
        final float f3;
        final long jE;
        z92Var.X(75144485);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            lq3Var2 = lq3Var;
        } else if ((i & 6) == 0) {
            lq3Var2 = lq3Var;
            i3 = i | (z92Var.f(lq3Var2) ? 4 : 2);
        } else {
            lq3Var2 = lq3Var;
            i3 = i;
        }
        int i5 = i3 | 176;
        if (z92Var.N(i5 & 1, (i5 & 147) != 146)) {
            z92Var.S();
            if ((i & 1) == 0 || z92Var.x()) {
                lq3Var4 = i4 != 0 ? iq3.k : lq3Var2;
                f3 = oj1.a;
                jE = ws0.e(im7.a, z92Var);
            } else {
                z92Var.Q();
                jE = j;
                lq3Var4 = lq3Var2;
                f3 = f;
            }
            z92Var.q();
            lq3 lq3VarD = qt5.d(lq3Var4.y0(qt5.a), f3);
            boolean zE = z92Var.e(jE);
            Object objK = z92Var.K();
            if (zE || objK == dx0.a) {
                objK = new k82() { // from class: com.aibrowser.runtime.pj1
                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj) {
                        zm1 zm1Var = (zm1) obj;
                        float f4 = f3;
                        float fM0 = zm1Var.m0(f4);
                        float fM1 = zm1Var.m0(f4) / 2.0f;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fM1)) & 4294967295L);
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (zm1Var.h() >> 32));
                        float fM2 = zm1Var.m0(f4) / 2.0f;
                        zm1.m(zm1Var, jE, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(fM2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), fM0, 0, 496);
                        return nm6.a;
                    }
                };
                z92Var.g0(objK);
            }
            he.a(0, (k82) objK, z92Var, lq3VarD);
            lq3Var3 = lq3Var4;
            f2 = f3;
            j2 = jE;
        } else {
            z92Var.Q();
            f2 = f;
            j2 = j;
            lq3Var3 = lq3Var2;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.qj1
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    hm7.a(lq3Var3, f2, j2, (z92) obj, hw2.z(i | 1), i2);
                    return nm6.a;
                }
            };
        }
    }

    public static final List b(jv4 jv4Var, ri1 ri1Var) {
        jv4Var.getClass();
        ri1Var.getClass();
        List arrayList = jv4Var.w;
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        if (arrayList == null) {
            List<Integer> list = jv4Var.x;
            list.getClass();
            arrayList = new ArrayList(js0.p0(list, 10));
            for (Integer num : list) {
                num.getClass();
                arrayList.add(ri1Var.a(num.intValue()));
            }
        }
        return arrayList;
    }

    public static final List c(zv4 zv4Var, ri1 ri1Var) {
        zv4Var.getClass();
        ri1Var.getClass();
        List arrayList = zv4Var.v;
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        if (arrayList == null) {
            List<Integer> list = zv4Var.w;
            list.getClass();
            arrayList = new ArrayList(js0.p0(list, 10));
            for (Integer num : list) {
                num.getClass();
                arrayList.add(ri1Var.a(num.intValue()));
            }
        }
        return arrayList;
    }

    public static final List d(gw4 gw4Var, ri1 ri1Var) {
        gw4Var.getClass();
        ri1Var.getClass();
        List arrayList = gw4Var.v;
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        if (arrayList == null) {
            List<Integer> list = gw4Var.w;
            list.getClass();
            arrayList = new ArrayList(js0.p0(list, 10));
            for (Integer num : list) {
                num.getClass();
                arrayList.add(ri1Var.a(num.intValue()));
            }
        }
        return arrayList;
    }

    public static final rw4 e(tw4 tw4Var, ri1 ri1Var) {
        ri1Var.getClass();
        int i = tw4Var.m;
        if ((i & 16) == 16) {
            rw4 rw4Var = tw4Var.s;
            rw4Var.getClass();
            return rw4Var;
        }
        if ((i & 32) == 32) {
            return ri1Var.a(tw4Var.t);
        }
        lw.r("No expandedType in ProtoBuf.TypeAlias");
        return null;
    }

    public static final rw4 f(rw4 rw4Var, ri1 ri1Var) {
        rw4Var.getClass();
        ri1Var.getClass();
        int i = rw4Var.m;
        if ((i & 256) == 256) {
            return rw4Var.w;
        }
        if ((i & 512) == 512) {
            return ri1Var.a(rw4Var.x);
        }
        return null;
    }

    public static final rw4 g(zv4 zv4Var, ri1 ri1Var) {
        zv4Var.getClass();
        ri1Var.getClass();
        int i = zv4Var.m;
        if ((i & 32) == 32) {
            return zv4Var.t;
        }
        if ((i & 64) == 64) {
            return ri1Var.a(zv4Var.u);
        }
        return null;
    }

    public static final rw4 h(gw4 gw4Var, ri1 ri1Var) {
        gw4Var.getClass();
        ri1Var.getClass();
        int i = gw4Var.m;
        if ((i & 32) == 32) {
            return gw4Var.t;
        }
        if ((i & 64) == 64) {
            return ri1Var.a(gw4Var.u);
        }
        return null;
    }

    public static final rw4 i(zv4 zv4Var, ri1 ri1Var) {
        zv4Var.getClass();
        ri1Var.getClass();
        int i = zv4Var.m;
        if ((i & 8) == 8) {
            rw4 rw4Var = zv4Var.q;
            rw4Var.getClass();
            return rw4Var;
        }
        if ((i & 16) == 16) {
            return ri1Var.a(zv4Var.r);
        }
        lw.r("No returnType in ProtoBuf.Function");
        return null;
    }

    public static final rw4 j(gw4 gw4Var, ri1 ri1Var) {
        gw4Var.getClass();
        ri1Var.getClass();
        int i = gw4Var.m;
        if ((i & 8) == 8) {
            rw4 rw4Var = gw4Var.q;
            rw4Var.getClass();
            return rw4Var;
        }
        if ((i & 16) == 16) {
            return ri1Var.a(gw4Var.r);
        }
        lw.r("No returnType in ProtoBuf.Property");
        return null;
    }

    public static final List k(jv4 jv4Var, ri1 ri1Var) {
        jv4Var.getClass();
        ri1Var.getClass();
        List arrayList = jv4Var.r;
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        if (arrayList == null) {
            List<Integer> list = jv4Var.s;
            list.getClass();
            arrayList = new ArrayList(js0.p0(list, 10));
            for (Integer num : list) {
                num.getClass();
                arrayList.add(ri1Var.a(num.intValue()));
            }
        }
        return arrayList;
    }

    public static final rw4 l(zw4 zw4Var, ri1 ri1Var) {
        zw4Var.getClass();
        ri1Var.getClass();
        int i = zw4Var.m;
        if ((i & 4) == 4) {
            rw4 rw4Var = zw4Var.p;
            rw4Var.getClass();
            return rw4Var;
        }
        if ((i & 8) == 8) {
            return ri1Var.a(zw4Var.q);
        }
        lw.r("No type in ProtoBuf.ValueParameter");
        return null;
    }

    public static final rw4 m(tw4 tw4Var, ri1 ri1Var) {
        ri1Var.getClass();
        int i = tw4Var.m;
        if ((i & 4) == 4) {
            rw4 rw4Var = tw4Var.q;
            rw4Var.getClass();
            return rw4Var;
        }
        if ((i & 8) == 8) {
            return ri1Var.a(tw4Var.r);
        }
        lw.r("No underlyingType in ProtoBuf.TypeAlias");
        return null;
    }

    public static final List n(ww4 ww4Var, ri1 ri1Var) {
        ww4Var.getClass();
        ri1Var.getClass();
        List arrayList = ww4Var.r;
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        if (arrayList == null) {
            List<Integer> list = ww4Var.s;
            list.getClass();
            arrayList = new ArrayList(js0.p0(list, 10));
            for (Integer num : list) {
                num.getClass();
                arrayList.add(ri1Var.a(num.intValue()));
            }
        }
        return arrayList;
    }
}
