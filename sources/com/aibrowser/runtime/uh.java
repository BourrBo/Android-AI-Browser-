package com.aibrowser.runtime;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uh {
    public static final zn1 a = new zn1(new i5((byte) 8), (byte) 0);
    public static final zn1 b = new zn1(new i5((byte) 23), (byte) 0);

    /* JADX WARN: Code duplicated, block: B:102:0x0226  */
    /* JADX WARN: Code duplicated, block: B:103:0x022c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0251  */
    /* JADX WARN: Code duplicated, block: B:108:0x025b  */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x00af  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:54:0x010d  */
    /* JADX WARN: Code duplicated, block: B:55:0x010f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0117  */
    /* JADX WARN: Code duplicated, block: B:59:0x0119  */
    /* JADX WARN: Code duplicated, block: B:65:0x0135  */
    /* JADX WARN: Code duplicated, block: B:68:0x0153  */
    /* JADX WARN: Code duplicated, block: B:69:0x0155  */
    /* JADX WARN: Code duplicated, block: B:72:0x015c  */
    /* JADX WARN: Code duplicated, block: B:73:0x015e  */
    /* JADX WARN: Code duplicated, block: B:79:0x017a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0199  */
    /* JADX WARN: Code duplicated, block: B:83:0x019b  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:95:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:99:0x0202  */
    public static final void a(eq4 eq4Var, z72 z72Var, final fq4 fq4Var, final mv0 mv0Var, z92 z92Var, final int i, final int i2) {
        int i3;
        z72 z72Var2;
        fq4 fq4Var2;
        int i4;
        boolean z;
        final z72 z72Var3;
        s05 s05VarR;
        z72 z72Var4;
        View view;
        wc1 wc1Var;
        String str;
        p53 p53Var;
        x92 x92VarJ;
        ku3 ku3VarE;
        Object objK;
        Object obj;
        Object obj2;
        UUID uuid;
        boolean zBooleanValue;
        Object objK2;
        String str2;
        byte b2;
        cq4 cq4Var;
        int i5;
        byte b3;
        int i6;
        byte b4;
        boolean z2;
        Object objK3;
        cq4 cq4Var2;
        byte b5;
        byte b6;
        boolean z3;
        Object objK4;
        byte b7;
        int i7;
        Object obj3;
        boolean zH;
        Object obj4;
        boolean zH2;
        Object obj5;
        boolean zH3;
        Object obj6;
        int i8;
        int i9;
        final eq4 eq4Var2 = eq4Var;
        z92Var.X(-1772091631);
        if ((i & 6) == 0) {
            i3 = (z92Var.f(eq4Var2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                z72Var2 = z72Var;
                i3 |= z92Var.h(z72Var2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                fq4Var2 = fq4Var;
                if (z92Var.f(fq4Var2)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i3 |= i9;
            } else {
                fq4Var2 = fq4Var;
            }
            if ((i & 3072) == 0) {
                if (z92Var.h(mv0Var)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i3 |= i8;
            }
            i4 = i3;
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (z92Var.N(i4 & 1, z)) {
                if (i10 != 0) {
                    z72Var4 = null;
                } else {
                    z72Var4 = z72Var2;
                }
                view = (View) z92Var.j(ie.f);
                wc1Var = (wc1) z92Var.j(ay0.h);
                str = (String) z92Var.j(a);
                p53Var = (p53) z92Var.j(ay0.n);
                x92VarJ = y75.J(z92Var);
                ku3VarE = ip2.E(mv0Var, z92Var);
                Object[] objArr = new Object[0];
                objK = z92Var.K();
                obj = dx0.a;
                obj2 = objK;
                if (objK == obj) {
                    Object t6Var = new t6((byte) 3);
                    z92Var.g0(t6Var);
                    obj2 = t6Var;
                }
                uuid = (UUID) ip2.B(objArr, (z72) obj2, z92Var);
                zBooleanValue = ((Boolean) z92Var.j(b)).booleanValue();
                objK2 = z92Var.K();
                if (objK2 == obj) {
                    str2 = str;
                    b2 = 0;
                    cq4 cq4Var3 = new cq4(z72Var4, fq4Var2, str2, view, wc1Var, eq4Var2, uuid, zBooleanValue);
                    eq4Var2 = eq4Var2;
                    cq4Var3.n(x92VarJ, new mv0(-297523940, true, new oh(cq4Var3, ku3VarE, b2)));
                    z92Var.g0(cq4Var3);
                    objK2 = cq4Var3;
                } else {
                    str2 = str;
                    b2 = 0;
                }
                cq4Var = (cq4) objK2;
                boolean zH4 = z92Var.h(cq4Var);
                i5 = i4 & 112;
                if (i5 == 32) {
                    b3 = 1;
                } else {
                    b3 = b2;
                }
                int i11 = (zH4 ? 1 : 0) | b3;
                i6 = i4 & 896;
                if (i6 == 256) {
                    b4 = 1;
                } else {
                    b4 = b2;
                }
                z2 = (((i11 | b4) | (z92Var.f(str2) ? 1 : 0)) == true ? 1 : 0) | (z92Var.d(p53Var.ordinal()) ? 1 : 0);
                objK3 = z92Var.K();
                if (z2 == 0 || objK3 == obj) {
                    cq4Var2 = cq4Var;
                    Object kgVar = new kg(cq4Var2, z72Var4, fq4Var, str2, p53Var, (byte) 1);
                    z92Var.g0(kgVar);
                    objK3 = kgVar;
                } else {
                    cq4Var2 = cq4Var;
                }
                rl3.f(cq4Var2, (k82) objK3, z92Var);
                boolean zH5 = z92Var.h(cq4Var2);
                if (i5 == 32) {
                    b5 = 1;
                } else {
                    b5 = b2;
                }
                int i12 = (zH5 ? 1 : 0) | b5;
                if (i6 == 256) {
                    b6 = 1;
                } else {
                    b6 = b2;
                }
                z3 = (((i12 | b6) | (z92Var.f(str2) ? 1 : 0)) == true ? 1 : 0) | (z92Var.d(p53Var.ordinal()) ? 1 : 0);
                objK4 = z92Var.K();
                if (z3 == 0 || objK4 == obj) {
                    Object phVar = new ph((Object) cq4Var2, (Object) z72Var4, (Object) fq4Var, (Object) str2, (Object) p53Var, (byte) 0);
                    z92Var.g0(phVar);
                    objK4 = phVar;
                }
                rl3.n((z72) objK4, z92Var);
                boolean zH6 = z92Var.h(cq4Var2);
                if ((i4 & 14) == 4) {
                    b7 = 1;
                } else {
                    b7 = b2;
                }
                i7 = (zH6 ? 1 : 0) | b7;
                Object objK5 = z92Var.K();
                obj3 = objK5;
                if (i7 == 0 || objK5 == obj) {
                    Object vVar = new v(cq4Var2, eq4Var2, (byte) 7);
                    z92Var.g0(vVar);
                    obj3 = vVar;
                }
                rl3.f(eq4Var2, (k82) obj3, z92Var);
                zH = z92Var.h(cq4Var2);
                Object objK6 = z92Var.K();
                obj4 = objK6;
                if (zH || objK6 == obj) {
                    Object wVar = new w((byte) 9, (g11) null, (Object) cq4Var2);
                    z92Var.g0(wVar);
                    obj4 = wVar;
                }
                rl3.i((o82) obj4, z92Var, cq4Var2);
                zH2 = z92Var.h(cq4Var2);
                Object objK7 = z92Var.K();
                obj5 = objK7;
                if (zH2 || objK7 == obj) {
                    Object nhVar = new nh(cq4Var2, (byte) 1);
                    z92Var.g0(nhVar);
                    obj5 = nhVar;
                }
                lq3 lq3VarA0 = qp2.a0(iq3.k, (k82) obj5);
                zH3 = z92Var.h(cq4Var2) | z92Var.d(p53Var.ordinal());
                Object objK8 = z92Var.K();
                obj6 = objK8;
                if (zH3 || objK8 == obj) {
                    Object rhVar = new rh(cq4Var2, p53Var);
                    z92Var.g0(rhVar);
                    obj6 = rhVar;
                }
                am3 am3Var = (am3) obj6;
                int iHashCode = Long.hashCode(z92Var.T);
                zl4 zl4VarL = z92Var.l();
                lq3 lq3VarD0 = he.d0(z92Var, lq3VarA0);
                xw0.c.getClass();
                z92Var.Z();
                if (z92Var.S) {
                    z92Var.k(i63.c0);
                } else {
                    z92Var.j0();
                }
                qu2.M(wz7.p, z92Var, am3Var);
                qu2.M(wz7.o, z92Var, zl4VarL);
                qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
                qu2.F(z92Var);
                qu2.M(wz7.n, z92Var, lq3VarD0);
                z92Var.p(true);
                z72Var3 = z72Var4;
            } else {
                z92Var.Q();
                z72Var3 = z72Var2;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new o82() { // from class: com.aibrowser.runtime.qh
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj7, Object obj8) {
                        ((Integer) obj8).getClass();
                        uh.a(eq4Var2, z72Var3, fq4Var, mv0Var, (z92) obj7, hw2.z(i | 1), i2);
                        return nm6.a;
                    }
                };
            }
        }
        i3 |= 48;
        z72Var2 = z72Var;
        if ((i & 384) == 0) {
            fq4Var2 = fq4Var;
            if (z92Var.f(fq4Var2)) {
                i9 = 256;
            } else {
                i9 = 128;
            }
            i3 |= i9;
        } else {
            fq4Var2 = fq4Var;
        }
        if ((i & 3072) == 0) {
            if (z92Var.h(mv0Var)) {
                i8 = 2048;
            } else {
                i8 = 1024;
            }
            i3 |= i8;
        }
        i4 = i3;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (z92Var.N(i4 & 1, z)) {
            if (i10 != 0) {
                z72Var4 = null;
            } else {
                z72Var4 = z72Var2;
            }
            view = (View) z92Var.j(ie.f);
            wc1Var = (wc1) z92Var.j(ay0.h);
            str = (String) z92Var.j(a);
            p53Var = (p53) z92Var.j(ay0.n);
            x92VarJ = y75.J(z92Var);
            ku3VarE = ip2.E(mv0Var, z92Var);
            Object[] objArr2 = new Object[0];
            objK = z92Var.K();
            obj = dx0.a;
            obj2 = objK;
            if (objK == obj) {
                Object t6Var2 = new t6((byte) 3);
                z92Var.g0(t6Var2);
                obj2 = t6Var2;
            }
            uuid = (UUID) ip2.B(objArr2, (z72) obj2, z92Var);
            zBooleanValue = ((Boolean) z92Var.j(b)).booleanValue();
            objK2 = z92Var.K();
            if (objK2 == obj) {
                str2 = str;
                b2 = 0;
                cq4 cq4Var4 = new cq4(z72Var4, fq4Var2, str2, view, wc1Var, eq4Var2, uuid, zBooleanValue);
                eq4Var2 = eq4Var2;
                cq4Var4.n(x92VarJ, new mv0(-297523940, true, new oh(cq4Var4, ku3VarE, b2)));
                z92Var.g0(cq4Var4);
                objK2 = cq4Var4;
            } else {
                str2 = str;
                b2 = 0;
            }
            cq4Var = (cq4) objK2;
            boolean zH7 = z92Var.h(cq4Var);
            i5 = i4 & 112;
            if (i5 == 32) {
                b3 = 1;
            } else {
                b3 = b2;
            }
            int i13 = (zH7 ? 1 : 0) | b3;
            i6 = i4 & 896;
            if (i6 == 256) {
                b4 = 1;
            } else {
                b4 = b2;
            }
            z2 = (((i13 | b4) | (z92Var.f(str2) ? 1 : 0)) == true ? 1 : 0) | (z92Var.d(p53Var.ordinal()) ? 1 : 0);
            objK3 = z92Var.K();
            if (z2 == 0) {
                cq4Var2 = cq4Var;
                Object kgVar2 = new kg(cq4Var2, z72Var4, fq4Var, str2, p53Var, (byte) 1);
                z92Var.g0(kgVar2);
                objK3 = kgVar2;
            } else {
                cq4Var2 = cq4Var;
                Object kgVar3 = new kg(cq4Var2, z72Var4, fq4Var, str2, p53Var, (byte) 1);
                z92Var.g0(kgVar3);
                objK3 = kgVar3;
            }
            rl3.f(cq4Var2, (k82) objK3, z92Var);
            boolean zH8 = z92Var.h(cq4Var2);
            if (i5 == 32) {
                b5 = 1;
            } else {
                b5 = b2;
            }
            int i14 = (zH8 ? 1 : 0) | b5;
            if (i6 == 256) {
                b6 = 1;
            } else {
                b6 = b2;
            }
            z3 = (((i14 | b6) | (z92Var.f(str2) ? 1 : 0)) == true ? 1 : 0) | (z92Var.d(p53Var.ordinal()) ? 1 : 0);
            objK4 = z92Var.K();
            if (z3 == 0) {
                Object phVar2 = new ph((Object) cq4Var2, (Object) z72Var4, (Object) fq4Var, (Object) str2, (Object) p53Var, (byte) 0);
                z92Var.g0(phVar2);
                objK4 = phVar2;
            } else {
                Object phVar3 = new ph((Object) cq4Var2, (Object) z72Var4, (Object) fq4Var, (Object) str2, (Object) p53Var, (byte) 0);
                z92Var.g0(phVar3);
                objK4 = phVar3;
            }
            rl3.n((z72) objK4, z92Var);
            boolean zH9 = z92Var.h(cq4Var2);
            if ((i4 & 14) == 4) {
                b7 = 1;
            } else {
                b7 = b2;
            }
            i7 = (zH9 ? 1 : 0) | b7;
            Object objK9 = z92Var.K();
            obj3 = objK9;
            if (i7 == 0) {
                Object vVar2 = new v(cq4Var2, eq4Var2, (byte) 7);
                z92Var.g0(vVar2);
                obj3 = vVar2;
            } else {
                Object vVar3 = new v(cq4Var2, eq4Var2, (byte) 7);
                z92Var.g0(vVar3);
                obj3 = vVar3;
            }
            rl3.f(eq4Var2, (k82) obj3, z92Var);
            zH = z92Var.h(cq4Var2);
            Object objK10 = z92Var.K();
            obj4 = objK10;
            if (zH) {
                Object wVar2 = new w((byte) 9, (g11) null, (Object) cq4Var2);
                z92Var.g0(wVar2);
                obj4 = wVar2;
            } else {
                Object wVar3 = new w((byte) 9, (g11) null, (Object) cq4Var2);
                z92Var.g0(wVar3);
                obj4 = wVar3;
            }
            rl3.i((o82) obj4, z92Var, cq4Var2);
            zH2 = z92Var.h(cq4Var2);
            Object objK11 = z92Var.K();
            obj5 = objK11;
            if (zH2) {
                Object nhVar2 = new nh(cq4Var2, (byte) 1);
                z92Var.g0(nhVar2);
                obj5 = nhVar2;
            } else {
                Object nhVar3 = new nh(cq4Var2, (byte) 1);
                z92Var.g0(nhVar3);
                obj5 = nhVar3;
            }
            lq3 lq3VarA1 = qp2.a0(iq3.k, (k82) obj5);
            zH3 = z92Var.h(cq4Var2) | z92Var.d(p53Var.ordinal());
            Object objK12 = z92Var.K();
            obj6 = objK12;
            if (zH3) {
                Object rhVar2 = new rh(cq4Var2, p53Var);
                z92Var.g0(rhVar2);
                obj6 = rhVar2;
            } else {
                Object rhVar3 = new rh(cq4Var2, p53Var);
                z92Var.g0(rhVar3);
                obj6 = rhVar3;
            }
            am3 am3Var2 = (am3) obj6;
            int iHashCode2 = Long.hashCode(z92Var.T);
            zl4 zl4VarL2 = z92Var.l();
            lq3 lq3VarD1 = he.d0(z92Var, lq3VarA1);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, am3Var2);
            qu2.M(wz7.o, z92Var, zl4VarL2);
            qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode2));
            qu2.F(z92Var);
            qu2.M(wz7.n, z92Var, lq3VarD1);
            z92Var.p(true);
            z72Var3 = z72Var4;
        } else {
            z92Var.Q();
            z72Var3 = z72Var2;
        }
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.qh
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj7, Object obj8) {
                    ((Integer) obj8).getClass();
                    uh.a(eq4Var2, z72Var3, fq4Var, mv0Var, (z92) obj7, hw2.z(i | 1), i2);
                    return nm6.a;
                }
            };
        }
    }

    public static final boolean b(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
