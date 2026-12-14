package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gp8 {
    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0082  */
    /* JADX WARN: Code duplicated, block: B:38:0x009a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    /* JADX WARN: Code duplicated, block: B:42:0x00af  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:59:0x011b  */
    /* JADX WARN: Code duplicated, block: B:62:0x012d  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    public static final void a(final ad2 ad2Var, final lq3 lq3Var, d83 d83Var, se4 se4Var, final qw qwVar, final ow owVar, la1 la1Var, boolean z, mf mfVar, final k82 k82Var, z92 z92Var, final int i, final int i2) {
        se4 ue4Var;
        int i3;
        int i4;
        boolean z2;
        final d83 d83Var2;
        final la1 la1Var2;
        final boolean z3;
        final mf mfVar2;
        final se4 se4Var2;
        s05 s05VarR;
        int i5;
        boolean zD;
        Object objK;
        la1 la1VarO;
        mf mfVarB;
        se4 se4Var3;
        int i6;
        boolean z4;
        boolean z5;
        Object objK2;
        ow owVar2;
        z92Var.X(-2072102870);
        int i7 = (z92Var.f(ad2Var) ? 4 : 2) | i;
        int i8 = i7 | 128;
        int i9 = i2 & 8;
        if (i9 == 0) {
            if ((i & 3072) == 0) {
                ue4Var = se4Var;
                i8 |= z92Var.f(ue4Var) ? 2048 : 1024;
            }
            i3 = i8 | 373317632;
            if (z92Var.h(k82Var)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            if ((306783379 & i3) == 306783378 || (i4 & 3) != 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z92Var.N(i3 & 1, z2)) {
                z92Var.S();
                i5 = i & 1;
                wz7 wz7Var = dx0.a;
                if (i5 != 0 || z92Var.x()) {
                    u73 u73Var = f83.a;
                    Object[] objArr = new Object[0];
                    gm2 gm2Var = d83.w;
                    zD = z92Var.d(0) | z92Var.d(0);
                    objK = z92Var.K();
                    if (zD || objK == wz7Var) {
                        objK = new si2((byte) 7);
                        z92Var.g0(objK);
                    }
                    d83Var2 = (d83) ip2.D(objArr, gm2Var, (z72) objK, z92Var, 0);
                    if (i9 != 0) {
                        ue4Var = new ue4(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    la1VarO = fo2.o(z92Var);
                    mfVarB = b84.b(z92Var);
                    int i10 = i3 & (-1908409217);
                    se4Var3 = ue4Var;
                    i6 = i10;
                    z4 = true;
                } else {
                    z92Var.Q();
                    int i11 = i3 & (-1908409217);
                    la1VarO = la1Var;
                    mfVarB = mfVar;
                    se4Var3 = ue4Var;
                    i6 = i11;
                    d83Var2 = d83Var;
                    z4 = z;
                }
                z92Var.q();
                int i12 = (i6 & 14) | 48;
                z5 = (((i12 & 14) ^ 6) <= 4 && z92Var.f(ad2Var)) || (i12 & 6) == 4;
                objK2 = z92Var.K();
                if (!z5 || objK2 == wz7Var) {
                    owVar2 = owVar;
                    objK2 = new cd2(new wa0(ad2Var, owVar2, (byte) 27));
                    z92Var.g0(objK2);
                } else {
                    owVar2 = owVar;
                }
                mf mfVar3 = mfVarB;
                hp8.a(lq3Var, d83Var2, (cd2) objK2, se4Var3, la1VarO, z4, mfVar3, qwVar, owVar2, k82Var, z92Var, (i6 & 7168) | 818110470, 6 | ((i4 << 3) & 112));
                se4Var2 = se4Var3;
                mfVar2 = mfVar3;
                z3 = z4;
                la1Var2 = la1VarO;
            } else {
                z92Var.Q();
                d83Var2 = d83Var;
                la1Var2 = la1Var;
                z3 = z;
                mfVar2 = mfVar;
                se4Var2 = ue4Var;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new o82() { // from class: com.aibrowser.runtime.h73
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        gp8.a(ad2Var, lq3Var, d83Var2, se4Var2, qwVar, owVar, la1Var2, z3, mfVar2, k82Var, (z92) obj, hw2.z(i | 1), i2);
                        return nm6.a;
                    }
                };
            }
        }
        i8 = i7 | 3200;
        ue4Var = se4Var;
        i3 = i8 | 373317632;
        if (z92Var.h(k82Var)) {
            i4 = 4;
        } else {
            i4 = 2;
        }
        if ((306783379 & i3) == 306783378) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (z92Var.N(i3 & 1, z2)) {
            z92Var.S();
            i5 = i & 1;
            wz7 wz7Var2 = dx0.a;
            if (i5 != 0) {
                u73 u73Var2 = f83.a;
                Object[] objArr2 = new Object[0];
                gm2 gm2Var2 = d83.w;
                zD = z92Var.d(0) | z92Var.d(0);
                objK = z92Var.K();
                if (zD) {
                    objK = new si2((byte) 7);
                    z92Var.g0(objK);
                } else {
                    objK = new si2((byte) 7);
                    z92Var.g0(objK);
                }
                d83Var2 = (d83) ip2.D(objArr2, gm2Var2, (z72) objK, z92Var, 0);
                if (i9 != 0) {
                    ue4Var = new ue4(0.0f, 0.0f, 0.0f, 0.0f);
                }
                la1VarO = fo2.o(z92Var);
                mfVarB = b84.b(z92Var);
                int i13 = i3 & (-1908409217);
                se4Var3 = ue4Var;
                i6 = i13;
                z4 = true;
            } else {
                u73 u73Var3 = f83.a;
                Object[] objArr3 = new Object[0];
                gm2 gm2Var3 = d83.w;
                zD = z92Var.d(0) | z92Var.d(0);
                objK = z92Var.K();
                if (zD) {
                    objK = new si2((byte) 7);
                    z92Var.g0(objK);
                } else {
                    objK = new si2((byte) 7);
                    z92Var.g0(objK);
                }
                d83Var2 = (d83) ip2.D(objArr3, gm2Var3, (z72) objK, z92Var, 0);
                if (i9 != 0) {
                    ue4Var = new ue4(0.0f, 0.0f, 0.0f, 0.0f);
                }
                la1VarO = fo2.o(z92Var);
                mfVarB = b84.b(z92Var);
                int i14 = i3 & (-1908409217);
                se4Var3 = ue4Var;
                i6 = i14;
                z4 = true;
            }
            z92Var.q();
            int i15 = (i6 & 14) | 48;
            if (((i15 & 14) ^ 6) <= 4) {
            }
            objK2 = z92Var.K();
            if (z5) {
                owVar2 = owVar;
                objK2 = new cd2(new wa0(ad2Var, owVar2, (byte) 27));
                z92Var.g0(objK2);
            } else {
                owVar2 = owVar;
                objK2 = new cd2(new wa0(ad2Var, owVar2, (byte) 27));
                z92Var.g0(objK2);
            }
            mf mfVar4 = mfVarB;
            hp8.a(lq3Var, d83Var2, (cd2) objK2, se4Var3, la1VarO, z4, mfVar4, qwVar, owVar2, k82Var, z92Var, (i6 & 7168) | 818110470, 6 | ((i4 << 3) & 112));
            se4Var2 = se4Var3;
            mfVar2 = mfVar4;
            z3 = z4;
            la1Var2 = la1VarO;
        } else {
            z92Var.Q();
            d83Var2 = d83Var;
            la1Var2 = la1Var;
            z3 = z;
            mfVar2 = mfVar;
            se4Var2 = ue4Var;
        }
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.h73
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    gp8.a(ad2Var, lq3Var, d83Var2, se4Var2, qwVar, owVar, la1Var2, z3, mfVar2, k82Var, (z92) obj, hw2.z(i | 1), i2);
                    return nm6.a;
                }
            };
        }
    }

    public static final ArrayList b(int i, int i2, int i3) {
        int i4 = i - ((i2 - 1) * i3);
        int i5 = i4 / i2;
        int i6 = i4 % i2;
        ArrayList arrayList = new ArrayList(i2);
        int i7 = 0;
        while (i7 < i2) {
            arrayList.add(Integer.valueOf((i7 < i6 ? 1 : 0) + i5));
            i7++;
        }
        return arrayList;
    }
}
