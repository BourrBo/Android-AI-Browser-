package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nt7 {
    public static final ou5 a = new ou5((byte) 1);
    public static final ku5 b = new ku5();

    public static final qk5 a(ml5 ml5Var, w60 w60Var) {
        boolean z = ml5Var.j() == q31.k;
        return new qk5(c(ml5Var.l(), z, true, ml5Var.m(), w60Var), c(ml5Var.i(), z, false, ml5Var.h(), w60Var), z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final pk5 b(final ml5 ml5Var, final jk5 jk5Var, pk5 pk5Var) {
        final int i = ml5Var.a() ? jk5Var.c : jk5Var.d;
        int iM = ml5Var.a() ? ml5Var.m() : ml5Var.h();
        int i2 = jk5Var.b;
        pb6 pb6Var = jk5Var.f;
        int i3 = jk5Var.e;
        if (iM != i2) {
            return jk5Var.a(i);
        }
        sk5 sk5Var = new sk5(jk5Var, i, (byte) 0);
        fc3 fc3Var = fc3.l;
        final b73 b73VarT = hw2.t(fc3Var, sk5Var);
        final int i4 = ml5Var.a() ? jk5Var.d : jk5Var.c;
        b73 b73VarT2 = hw2.t(fc3Var, new z72() { // from class: com.aibrowser.runtime.tk5
            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                int iIntValue = ((Number) b73VarT.getValue()).intValue();
                ml5 ml5Var2 = ml5Var;
                boolean zA = ml5Var2.a();
                boolean z = ml5Var2.j() == q31.k;
                jk5 jk5Var2 = jk5Var;
                pb6 pb6Var2 = jk5Var2.f;
                int i5 = i;
                long jK = pb6Var2.k(i5);
                pb6 pb6Var3 = jk5Var2.f;
                hs3 hs3Var = pb6Var3.b;
                int i6 = zb6.c;
                int iH = (int) (jK >> 32);
                int i7 = hs3Var.f;
                if (hs3Var.d(iH) != iIntValue) {
                    iH = iIntValue >= i7 ? pb6Var3.h(i7 - 1) : pb6Var3.h(iIntValue);
                }
                int iC = (int) (jK & 4294967295L);
                if (hs3Var.d(iC) != iIntValue) {
                    iC = iIntValue >= i7 ? hs3Var.c(i7 - 1, false) : hs3Var.c(iIntValue, false);
                }
                int i8 = i4;
                if (iH == i8) {
                    return jk5Var2.a(iC);
                }
                if (iC == i8) {
                    return jk5Var2.a(iH);
                }
                if (!(zA ^ z) ? i5 >= iH : i5 > iC) {
                    iH = iC;
                }
                return jk5Var2.a(iH);
            }
        });
        if (jk5Var.a != pk5Var.c) {
            return (pk5) b73VarT2.getValue();
        }
        if (i == i3) {
            return pk5Var;
        }
        if (((Number) b73VarT.getValue()).intValue() != pb6Var.b.d(i3)) {
            return (pk5) b73VarT2.getValue();
        }
        int i5 = pk5Var.b;
        long jK = pb6Var.k(i5);
        boolean zA = ml5Var.a();
        if (i3 != -1) {
            if (i != i3) {
                if (((zA ? 1 : 0) ^ (jk5Var.b() == q31.k ? (byte) 1 : (byte) 0)) == 0) {
                }
            }
            return jk5Var.a(i);
        }
        int i6 = zb6.c;
        return (i5 == ((int) (jK >> 32)) || i5 == ((int) (jK & 4294967295L))) ? (pk5) b73VarT2.getValue() : jk5Var.a(i);
    }

    public static final pk5 c(jk5 jk5Var, boolean z, boolean z2, int i, w60 w60Var) {
        long j;
        int i2 = z2 ? jk5Var.c : jk5Var.d;
        if (i != jk5Var.b) {
            return jk5Var.a(i2);
        }
        long jX = w60Var.x(jk5Var, i2);
        if (z ^ z2) {
            int i3 = zb6.c;
            j = jX >> 32;
        } else {
            int i4 = zb6.c;
            j = 4294967295L & jX;
        }
        return jk5Var.a((int) j);
    }

    public static final pk5 d(pk5 pk5Var, jk5 jk5Var, int i) {
        return new pk5(jk5Var.f.a(i), i, pk5Var.c);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0004  */
    public static final qk5 e(qk5 qk5Var, ml5 ml5Var) {
        boolean z;
        boolean z2 = false;
        byte b2 = 1;
        if (qk5Var == null) {
            z = true;
        } else {
            pk5 pk5Var = qk5Var.a;
            long j = pk5Var.c;
            pk5 pk5Var2 = qk5Var.b;
            if (j != pk5Var2.c) {
                boolean z3 = qk5Var.c;
                if ((z3 ? pk5Var : pk5Var2).b == 0) {
                    if (z3) {
                        pk5Var = pk5Var2;
                    }
                    if (ml5Var.g().f.a.a.l.length() == pk5Var.b) {
                        i15 i15Var = new i15();
                        i15Var.k = true;
                        ml5Var.n(new pg2(i15Var, b2));
                        z = i15Var.k;
                    }
                }
            } else if (pk5Var.b == pk5Var2.b) {
                z = true;
            }
            z = false;
        }
        if (!z) {
            return qk5Var;
        }
        String str = ml5Var.b().f.a.a.l;
        if (ml5Var.c() > 1 || ml5Var.e() == null || str.length() == 0) {
            return qk5Var;
        }
        jk5 jk5VarB = ml5Var.b();
        String str2 = jk5VarB.f.a.a.l;
        int i = jk5VarB.c;
        int length = str2.length();
        if (i == 0) {
            int iA = l48.a(0, str2);
            return ml5Var.a() ? qk5.a(qk5Var, d(qk5Var.a, jk5VarB, iA), null, true, 2) : qk5.a(qk5Var, null, d(qk5Var.b, jk5VarB, iA), false, 1);
        }
        if (i == length) {
            int iB = l48.b(length, str2);
            return ml5Var.a() ? qk5.a(qk5Var, d(qk5Var.a, jk5VarB, iB), null, false, 2) : qk5.a(qk5Var, null, d(qk5Var.b, jk5VarB, iB), true, 1);
        }
        qk5 qk5VarE = ml5Var.e();
        if (qk5VarE != null && qk5VarE.c) {
            z2 = true;
        }
        int iB2 = ml5Var.a() ^ z2 ? l48.b(i, str2) : l48.a(i, str2);
        return ml5Var.a() ? qk5.a(qk5Var, d(qk5Var.a, jk5VarB, iB2), null, z2, 2) : qk5.a(qk5Var, null, d(qk5Var.b, jk5VarB, iB2), z2, 1);
    }
}
