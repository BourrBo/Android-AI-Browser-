package com.aibrowser.runtime;

import android.os.Build;
import android.os.Bundle;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import com.google.ai.edge.litertlm.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qu2 {
    public static final /* synthetic */ int a = 0;

    public static Object A(nd1 nd1Var, z72 z72Var) {
        jv5 xg6Var;
        jv5 jv5Var = (jv5) sv5.b.u();
        if (jv5Var instanceof xg6) {
            xg6 xg6Var2 = (xg6) jv5Var;
            if (xg6Var2.t == hq2.o()) {
                k82 k82Var = xg6Var2.r;
                k82 k82Var2 = xg6Var2.s;
                try {
                    ((xg6) jv5Var).r = sv5.i(nd1Var, k82Var, true);
                    ((xg6) jv5Var).s = k82Var2;
                    return z72Var.a();
                } finally {
                    xg6Var2.r = k82Var;
                    xg6Var2.s = k82Var2;
                }
            }
        }
        if (jv5Var == null || (jv5Var instanceof iu3)) {
            xg6Var = new xg6(jv5Var instanceof iu3 ? (iu3) jv5Var : null, nd1Var, null, true, false);
        } else {
            xg6Var = jv5Var.u(nd1Var);
        }
        try {
            jv5 jv5VarJ = xg6Var.j();
            try {
                Object objA = z72Var.a();
                jv5.q(jv5VarJ);
                xg6Var.c();
                return objA;
            } catch (Throwable th) {
                jv5.q(jv5VarJ);
                throw th;
            }
        } catch (Throwable th2) {
            xg6Var.c();
            throw th2;
        }
    }

    public static final zz2 B(gy2 gy2Var, ArrayList arrayList, z72 z72Var) {
        zz2 vwVar;
        g35 g35Var = f35.a;
        if (gy2Var.equals(g35Var.b(Collection.class)) || gy2Var.equals(g35Var.b(List.class)) || gy2Var.equals(g35Var.b(List.class)) || gy2Var.equals(g35Var.b(ArrayList.class))) {
            vwVar = new vw((zz2) arrayList.get(0), (byte) 0);
        } else if (gy2Var.equals(g35Var.b(HashSet.class))) {
            vwVar = new vw((zz2) arrayList.get(0), (byte) 1);
        } else if (gy2Var.equals(g35Var.b(Set.class)) || gy2Var.equals(g35Var.b(Set.class)) || gy2Var.equals(g35Var.b(LinkedHashSet.class))) {
            vwVar = new vw((zz2) arrayList.get(0), (byte) 2);
        } else if (gy2Var.equals(g35Var.b(HashMap.class))) {
            vwVar = new ae2((zz2) arrayList.get(0), (zz2) arrayList.get(1), (byte) 0);
        } else if (gy2Var.equals(g35Var.b(Map.class)) || gy2Var.equals(g35Var.b(Map.class)) || gy2Var.equals(g35Var.b(LinkedHashMap.class))) {
            vwVar = new ae2((zz2) arrayList.get(0), (zz2) arrayList.get(1), (byte) 1);
        } else if (gy2Var.equals(g35Var.b(Map.Entry.class))) {
            vwVar = pa8.b((zz2) arrayList.get(0), (zz2) arrayList.get(1));
        } else if (gy2Var.equals(g35Var.b(gh4.class))) {
            vwVar = pa8.c((zz2) arrayList.get(0), (zz2) arrayList.get(1));
        } else if (gy2Var.equals(g35Var.b(zh6.class))) {
            vwVar = pa8.d((zz2) arrayList.get(0), (zz2) arrayList.get(1), (zz2) arrayList.get(2));
        } else if (hw2.m(gy2Var).isArray()) {
            Object objA = z72Var.a();
            objA.getClass();
            vwVar = pa8.a((gy2) objA, (zz2) arrayList.get(0));
        } else {
            vwVar = null;
        }
        if (vwVar != null) {
            return vwVar;
        }
        zz2[] zz2VarArr = (zz2[]) arrayList.toArray(new zz2[0]);
        return et2.q(gy2Var, (zz2[]) Arrays.copyOf(zz2VarArr, zz2VarArr.length));
    }

    public static final long C(ap4 ap4Var, boolean z) {
        long jE = c34.e(ap4Var.c, ap4Var.g);
        if (z || !ap4Var.c()) {
            return jE;
        }
        return 0L;
    }

    public static es4 D(String str) {
        tc3 tc3Var = new tc3((byte) 21);
        za1 za1Var = ui1.a;
        qa1 qa1Var = qa1.m;
        y16 y16VarB = vp2.b();
        qa1Var.getClass();
        return new es4(str, tc3Var, qp2.j(t60.L(qa1Var, y16VarB)));
    }

    public static final void E(Bundle bundle, String str, List list) {
        bundle.putStringArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
    }

    public static final void F(z92 z92Var) {
        z92Var.b(new qc5((byte) 22), nm6.a);
    }

    public static void G(jv5 jv5Var, jv5 jv5Var2, k82 k82Var) {
        if (jv5Var != jv5Var2) {
            jv5Var2.getClass();
            jv5.q(jv5Var);
            jv5Var2.c();
        } else if (jv5Var instanceof xg6) {
            ((xg6) jv5Var).r = k82Var;
        } else if (jv5Var instanceof yg6) {
            ((yg6) jv5Var).h = k82Var;
        } else {
            lw.i("Non-transparent snapshot was reused: ", jv5Var);
        }
    }

    public static final zz2 H(gy2 gy2Var) {
        gy2Var.getClass();
        zz2 zz2VarK = K(gy2Var);
        if (zz2VarK != null) {
            return zz2VarK;
        }
        he.k0(gy2Var);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007b  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    public static final zz2 I(lr0 lr0Var, a03 a03Var, boolean z) {
        zz2 zz2VarA;
        zz2 zz2VarB;
        gy2 gy2VarA0 = he.a0(a03Var);
        boolean z2 = a03Var.z();
        List<f03> listI = a03Var.I();
        ArrayList arrayList = new ArrayList(js0.p0(listI, 10));
        for (f03 f03Var : listI) {
            f03Var.getClass();
            a03 a03VarA = f03Var.a();
            if (a03VarA == null) {
                zu3.o("Star projections in type arguments are not allowed, but had ", f03Var.a());
                return null;
            }
            arrayList.add(a03VarA);
        }
        if (arrayList.isEmpty()) {
            hw2.m(gy2VarA0).isInterface();
            zz2VarA = yn5.a(gy2VarA0, z2);
        } else {
            Object objB = yn5.b(gy2VarA0, arrayList, z2);
            if (objB instanceof a65) {
                objB = null;
            }
            zz2VarA = (zz2) objB;
        }
        if (zz2VarA != null) {
            return zz2VarA;
        }
        if (arrayList.isEmpty()) {
            zz2VarB = K(gy2VarA0);
            if (zz2VarB == null) {
                if (hw2.m(gy2VarA0).isInterface()) {
                    zz2VarB = new np4(gy2VarA0);
                } else {
                    zz2VarB = null;
                }
            }
            if (zz2VarB != null) {
                if (z2) {
                    return pa8.e(zz2VarB);
                }
                return zz2VarB;
            }
        } else {
            ArrayList arrayListL = L(lr0Var, arrayList, z);
            if (arrayListL != null) {
                zz2VarB = B(gy2VarA0, arrayListL, new p73(arrayList, (byte) 17));
                if (zz2VarB == null) {
                    if (hw2.m(gy2VarA0).isInterface()) {
                        zz2VarB = new np4(gy2VarA0);
                    } else {
                        zz2VarB = null;
                    }
                }
                if (zz2VarB != null) {
                    if (z2) {
                        return pa8.e(zz2VarB);
                    }
                    return zz2VarB;
                }
            }
        }
        return null;
    }

    public static final zz2 J(lr0 lr0Var, a03 a03Var) {
        lr0Var.getClass();
        a03Var.getClass();
        return I(lr0Var, a03Var, false);
    }

    public static final zz2 K(gy2 gy2Var) {
        gy2Var.getClass();
        zz2 zz2VarQ = et2.q(gy2Var, new zz2[0]);
        return zz2VarQ == null ? nt4.b(gy2Var) : zz2VarQ;
    }

    public static final ArrayList L(lr0 lr0Var, List list, boolean z) {
        lr0Var.getClass();
        if (!z) {
            ArrayList arrayList = new ArrayList(js0.p0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zz2 zz2VarJ = J(lr0Var, (a03) it.next());
                if (zz2VarJ == null) {
                    return null;
                }
                arrayList.add(zz2VarJ);
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(js0.p0(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            a03 a03Var = (a03) it2.next();
            a03Var.getClass();
            zz2 zz2VarI = I(lr0Var, a03Var, true);
            if (zz2VarI == null) {
                he.k0(he.a0(a03Var));
                throw null;
            }
            arrayList2.add(zz2VarI);
        }
        return arrayList2;
    }

    public static final void M(o82 o82Var, z92 z92Var, Object obj) {
        if (z92Var.S || !qp2.o(z92Var.K(), obj)) {
            z92Var.g0(obj);
            z92Var.b(o82Var, obj);
        }
    }

    public static final my6 N(nt2 nt2Var, nn5 nn5Var) {
        nn5Var.getClass();
        et2 et2VarH = nn5Var.h();
        if (et2VarH instanceof mp4) {
            return my6.POLY_OBJ;
        }
        if (qp2.o(et2VarH, s06.c)) {
            return my6.LIST;
        }
        if (!qp2.o(et2VarH, s06.d)) {
            return my6.OBJ;
        }
        nn5 nn5VarJ = j(nt2Var.b, nn5Var.i(0));
        et2 et2VarH2 = nn5VarJ.h();
        if ((et2VarH2 instanceof it4) || qp2.o(et2VarH2, sn5.b)) {
            return my6.MAP;
        }
        throw qm8.b(nn5VarJ);
    }

    public static pu2 a(k82 k82Var) {
        mt2 mt2Var = nt2.d;
        mt2Var.getClass();
        tt2 tt2Var = new tt2();
        vt2 vt2Var = mt2Var.a;
        tt2Var.a = vt2Var.a;
        boolean z = vt2Var.c;
        tt2Var.b = vt2Var.b;
        String str = vt2Var.d;
        String str2 = vt2Var.e;
        zp0 zp0Var = vt2Var.g;
        boolean z2 = vt2Var.f;
        lr0 lr0Var = mt2Var.b;
        boolean z3 = vt2Var.h;
        k82Var.A(tt2Var);
        if (!str.equals("    ")) {
            lw.n("Indent should not be specified when default printing mode is used");
            return null;
        }
        vt2 vt2Var2 = new vt2(tt2Var.a, tt2Var.b, z, str, str2, z2, zp0Var, z3);
        lr0Var.getClass();
        return new pu2(vt2Var2, lr0Var);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0040  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0099  */
    /* JADX WARN: Code duplicated, block: B:57:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:88:0x0108  */
    /* JADX WARN: Code duplicated, block: B:90:0x010e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0158  */
    /* JADX WARN: Code duplicated, block: B:96:0x016c  */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    public static final void b(lq3 lq3Var, nb3 nb3Var, se4 se4Var, qw qwVar, ab abVar, la1 la1Var, boolean z, mf mfVar, k82 k82Var, z92 z92Var, int i, int i2) {
        lq3 lq3Var2;
        int i3;
        nb3 nb3VarA;
        int i4;
        int i5;
        se4 ue4Var;
        int i6;
        int i7;
        qw qwVar2;
        int i8;
        ab abVar2;
        int i9;
        int i10;
        boolean z2;
        mf mfVar2;
        lq3 lq3Var3;
        nb3 nb3Var2;
        se4 se4Var2;
        qw qwVar3;
        ab abVar3;
        la1 la1Var2;
        boolean z3;
        s05 s05VarR;
        lq3 lq3Var4;
        qw qwVar4;
        ab abVar4;
        int i11;
        la1 la1VarO;
        se4 se4Var3;
        mf mfVarB;
        boolean z4;
        int i12;
        z92Var.X(53695811);
        int i13 = i2 & 1;
        if (i13 != 0) {
            i3 = i | 6;
            lq3Var2 = lq3Var;
        } else if ((i & 6) == 0) {
            lq3Var2 = lq3Var;
            i3 = (z92Var.f(lq3Var2) ? 4 : 2) | i;
        } else {
            lq3Var2 = lq3Var;
            i3 = i;
        }
        if ((i2 & 2) == 0) {
            nb3VarA = nb3Var;
            int i14 = z92Var.f(nb3VarA) ? 32 : 16;
            i4 = i3 | i14;
            i5 = i2 & 4;
            if (i5 != 0) {
                if ((i & 384) == 0) {
                    ue4Var = se4Var;
                    if (z92Var.f(ue4Var)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                i7 = i4 | 3072;
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        qwVar2 = qwVar;
                        int i15 = z92Var.f(qwVar2) ? 16384 : 8192;
                        i7 |= i15;
                    } else {
                        qwVar2 = qwVar;
                    }
                    i7 |= i15;
                } else {
                    qwVar2 = qwVar;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        abVar2 = abVar;
                        if (z92Var.f(abVar2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i7 |= i9;
                    }
                    i10 = i7 | 46661632;
                    if ((805306368 & i) == 0) {
                        if (z92Var.h(k82Var)) {
                            i12 = 536870912;
                        } else {
                            i12 = 268435456;
                        }
                        i10 |= i12;
                    }
                    if ((306783379 & i10) != 306783378) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z92Var.N(i10 & 1, z2)) {
                        z92Var.S();
                        if ((i & 1) != 0 || z92Var.x()) {
                            if (i13 != 0) {
                                lq3Var4 = iq3.k;
                            } else {
                                lq3Var4 = lq3Var2;
                            }
                            if ((i2 & 2) != 0) {
                                i10 &= -113;
                                nb3VarA = pb3.a(z92Var);
                            }
                            if (i5 != 0) {
                                ue4Var = new ue4(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if ((i2 & 16) != 0) {
                                i10 &= -57345;
                                qwVar2 = ds3.c;
                            }
                            if (i8 != 0) {
                                abVar2 = lr0.x;
                            }
                            qwVar4 = qwVar2;
                            abVar4 = abVar2;
                            i11 = i10 & (-238551041);
                            la1VarO = fo2.o(z92Var);
                            se4Var3 = ue4Var;
                            mfVarB = b84.b(z92Var);
                            z4 = true;
                        } else {
                            z92Var.Q();
                            if ((i2 & 2) != 0) {
                                i10 &= -113;
                            }
                            if ((i2 & 16) != 0) {
                                i10 &= -57345;
                            }
                            int i16 = i10 & (-238551041);
                            la1VarO = la1Var;
                            z4 = z;
                            qwVar4 = qwVar2;
                            abVar4 = abVar2;
                            i11 = i16;
                            lq3Var4 = lq3Var2;
                            se4Var3 = ue4Var;
                            mfVarB = mfVar;
                        }
                        z92Var.q();
                        lq3 lq3Var5 = lq3Var4;
                        nb3 nb3Var3 = nb3VarA;
                        la1 la1Var3 = la1VarO;
                        hw2.a(lq3Var5, nb3Var3, se4Var3, true, la1Var3, z4, mfVarB, abVar4, qwVar4, null, null, k82Var, z92Var, ((i11 << 12) & 1879048192) | (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | 1575936, ((i11 >> 12) & 14) | ((i11 >> 18) & 7168), 6400);
                        mf mfVar3 = mfVarB;
                        la1Var2 = la1Var3;
                        qwVar3 = qwVar4;
                        mfVar2 = mfVar3;
                        ab abVar5 = abVar4;
                        z3 = z4;
                        abVar3 = abVar5;
                        se4Var2 = se4Var3;
                        nb3Var2 = nb3Var3;
                        lq3Var3 = lq3Var5;
                    } else {
                        z92Var.Q();
                        mfVar2 = mfVar;
                        lq3Var3 = lq3Var2;
                        nb3Var2 = nb3VarA;
                        se4Var2 = ue4Var;
                        qwVar3 = qwVar2;
                        abVar3 = abVar2;
                        la1Var2 = la1Var;
                        z3 = z;
                    }
                    s05VarR = z92Var.r();
                    if (s05VarR != null) {
                        s05VarR.d = new ff0(lq3Var3, nb3Var2, se4Var2, qwVar3, abVar3, la1Var2, z3, mfVar2, k82Var, i, i2);
                    }
                }
                i7 |= 196608;
                abVar2 = abVar;
                i10 = i7 | 46661632;
                if ((805306368 & i) == 0) {
                    if (z92Var.h(k82Var)) {
                        i12 = 536870912;
                    } else {
                        i12 = 268435456;
                    }
                    i10 |= i12;
                }
                if ((306783379 & i10) != 306783378) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z92Var.N(i10 & 1, z2)) {
                    z92Var.S();
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            lq3Var4 = iq3.k;
                        } else {
                            lq3Var4 = lq3Var2;
                        }
                        if ((i2 & 2) != 0) {
                            i10 &= -113;
                            nb3VarA = pb3.a(z92Var);
                        }
                        if (i5 != 0) {
                            ue4Var = new ue4(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i10 &= -57345;
                            qwVar2 = ds3.c;
                        }
                        if (i8 != 0) {
                            abVar2 = lr0.x;
                        }
                        qwVar4 = qwVar2;
                        abVar4 = abVar2;
                        i11 = i10 & (-238551041);
                        la1VarO = fo2.o(z92Var);
                        se4Var3 = ue4Var;
                        mfVarB = b84.b(z92Var);
                        z4 = true;
                    } else {
                        if (i13 != 0) {
                            lq3Var4 = iq3.k;
                        } else {
                            lq3Var4 = lq3Var2;
                        }
                        if ((i2 & 2) != 0) {
                            i10 &= -113;
                            nb3VarA = pb3.a(z92Var);
                        }
                        if (i5 != 0) {
                            ue4Var = new ue4(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i10 &= -57345;
                            qwVar2 = ds3.c;
                        }
                        if (i8 != 0) {
                            abVar2 = lr0.x;
                        }
                        qwVar4 = qwVar2;
                        abVar4 = abVar2;
                        i11 = i10 & (-238551041);
                        la1VarO = fo2.o(z92Var);
                        se4Var3 = ue4Var;
                        mfVarB = b84.b(z92Var);
                        z4 = true;
                    }
                    z92Var.q();
                    lq3 lq3Var6 = lq3Var4;
                    nb3 nb3Var4 = nb3VarA;
                    la1 la1Var4 = la1VarO;
                    hw2.a(lq3Var6, nb3Var4, se4Var3, true, la1Var4, z4, mfVarB, abVar4, qwVar4, null, null, k82Var, z92Var, ((i11 << 12) & 1879048192) | (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | 1575936, ((i11 >> 12) & 14) | ((i11 >> 18) & 7168), 6400);
                    mf mfVar4 = mfVarB;
                    la1Var2 = la1Var4;
                    qwVar3 = qwVar4;
                    mfVar2 = mfVar4;
                    ab abVar6 = abVar4;
                    z3 = z4;
                    abVar3 = abVar6;
                    se4Var2 = se4Var3;
                    nb3Var2 = nb3Var4;
                    lq3Var3 = lq3Var6;
                } else {
                    z92Var.Q();
                    mfVar2 = mfVar;
                    lq3Var3 = lq3Var2;
                    nb3Var2 = nb3VarA;
                    se4Var2 = ue4Var;
                    qwVar3 = qwVar2;
                    abVar3 = abVar2;
                    la1Var2 = la1Var;
                    z3 = z;
                }
                s05VarR = z92Var.r();
                if (s05VarR != null) {
                    s05VarR.d = new ff0(lq3Var3, nb3Var2, se4Var2, qwVar3, abVar3, la1Var2, z3, mfVar2, k82Var, i, i2);
                }
            }
            i4 |= 384;
            ue4Var = se4Var;
            i7 = i4 | 3072;
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    qwVar2 = qwVar;
                    if (z92Var.f(qwVar2)) {
                    }
                    i7 |= i15;
                } else {
                    qwVar2 = qwVar;
                }
                i7 |= i15;
            } else {
                qwVar2 = qwVar;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    abVar2 = abVar;
                    if (z92Var.f(abVar2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i7 |= i9;
                }
                i10 = i7 | 46661632;
                if ((805306368 & i) == 0) {
                    if (z92Var.h(k82Var)) {
                        i12 = 536870912;
                    } else {
                        i12 = 268435456;
                    }
                    i10 |= i12;
                }
                if ((306783379 & i10) != 306783378) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z92Var.N(i10 & 1, z2)) {
                    z92Var.S();
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            lq3Var4 = iq3.k;
                        } else {
                            lq3Var4 = lq3Var2;
                        }
                        if ((i2 & 2) != 0) {
                            i10 &= -113;
                            nb3VarA = pb3.a(z92Var);
                        }
                        if (i5 != 0) {
                            ue4Var = new ue4(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i10 &= -57345;
                            qwVar2 = ds3.c;
                        }
                        if (i8 != 0) {
                            abVar2 = lr0.x;
                        }
                        qwVar4 = qwVar2;
                        abVar4 = abVar2;
                        i11 = i10 & (-238551041);
                        la1VarO = fo2.o(z92Var);
                        se4Var3 = ue4Var;
                        mfVarB = b84.b(z92Var);
                        z4 = true;
                    } else {
                        if (i13 != 0) {
                            lq3Var4 = iq3.k;
                        } else {
                            lq3Var4 = lq3Var2;
                        }
                        if ((i2 & 2) != 0) {
                            i10 &= -113;
                            nb3VarA = pb3.a(z92Var);
                        }
                        if (i5 != 0) {
                            ue4Var = new ue4(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i10 &= -57345;
                            qwVar2 = ds3.c;
                        }
                        if (i8 != 0) {
                            abVar2 = lr0.x;
                        }
                        qwVar4 = qwVar2;
                        abVar4 = abVar2;
                        i11 = i10 & (-238551041);
                        la1VarO = fo2.o(z92Var);
                        se4Var3 = ue4Var;
                        mfVarB = b84.b(z92Var);
                        z4 = true;
                    }
                    z92Var.q();
                    lq3 lq3Var7 = lq3Var4;
                    nb3 nb3Var5 = nb3VarA;
                    la1 la1Var5 = la1VarO;
                    hw2.a(lq3Var7, nb3Var5, se4Var3, true, la1Var5, z4, mfVarB, abVar4, qwVar4, null, null, k82Var, z92Var, ((i11 << 12) & 1879048192) | (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | 1575936, ((i11 >> 12) & 14) | ((i11 >> 18) & 7168), 6400);
                    mf mfVar5 = mfVarB;
                    la1Var2 = la1Var5;
                    qwVar3 = qwVar4;
                    mfVar2 = mfVar5;
                    ab abVar7 = abVar4;
                    z3 = z4;
                    abVar3 = abVar7;
                    se4Var2 = se4Var3;
                    nb3Var2 = nb3Var5;
                    lq3Var3 = lq3Var7;
                } else {
                    z92Var.Q();
                    mfVar2 = mfVar;
                    lq3Var3 = lq3Var2;
                    nb3Var2 = nb3VarA;
                    se4Var2 = ue4Var;
                    qwVar3 = qwVar2;
                    abVar3 = abVar2;
                    la1Var2 = la1Var;
                    z3 = z;
                }
                s05VarR = z92Var.r();
                if (s05VarR != null) {
                    s05VarR.d = new ff0(lq3Var3, nb3Var2, se4Var2, qwVar3, abVar3, la1Var2, z3, mfVar2, k82Var, i, i2);
                }
            }
            i7 |= 196608;
            abVar2 = abVar;
            i10 = i7 | 46661632;
            if ((805306368 & i) == 0) {
                if (z92Var.h(k82Var)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i10 |= i12;
            }
            if ((306783379 & i10) != 306783378) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z92Var.N(i10 & 1, z2)) {
                z92Var.S();
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        lq3Var4 = iq3.k;
                    } else {
                        lq3Var4 = lq3Var2;
                    }
                    if ((i2 & 2) != 0) {
                        i10 &= -113;
                        nb3VarA = pb3.a(z92Var);
                    }
                    if (i5 != 0) {
                        ue4Var = new ue4(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if ((i2 & 16) != 0) {
                        i10 &= -57345;
                        qwVar2 = ds3.c;
                    }
                    if (i8 != 0) {
                        abVar2 = lr0.x;
                    }
                    qwVar4 = qwVar2;
                    abVar4 = abVar2;
                    i11 = i10 & (-238551041);
                    la1VarO = fo2.o(z92Var);
                    se4Var3 = ue4Var;
                    mfVarB = b84.b(z92Var);
                    z4 = true;
                } else {
                    if (i13 != 0) {
                        lq3Var4 = iq3.k;
                    } else {
                        lq3Var4 = lq3Var2;
                    }
                    if ((i2 & 2) != 0) {
                        i10 &= -113;
                        nb3VarA = pb3.a(z92Var);
                    }
                    if (i5 != 0) {
                        ue4Var = new ue4(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if ((i2 & 16) != 0) {
                        i10 &= -57345;
                        qwVar2 = ds3.c;
                    }
                    if (i8 != 0) {
                        abVar2 = lr0.x;
                    }
                    qwVar4 = qwVar2;
                    abVar4 = abVar2;
                    i11 = i10 & (-238551041);
                    la1VarO = fo2.o(z92Var);
                    se4Var3 = ue4Var;
                    mfVarB = b84.b(z92Var);
                    z4 = true;
                }
                z92Var.q();
                lq3 lq3Var8 = lq3Var4;
                nb3 nb3Var6 = nb3VarA;
                la1 la1Var6 = la1VarO;
                hw2.a(lq3Var8, nb3Var6, se4Var3, true, la1Var6, z4, mfVarB, abVar4, qwVar4, null, null, k82Var, z92Var, ((i11 << 12) & 1879048192) | (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | 1575936, ((i11 >> 12) & 14) | ((i11 >> 18) & 7168), 6400);
                mf mfVar6 = mfVarB;
                la1Var2 = la1Var6;
                qwVar3 = qwVar4;
                mfVar2 = mfVar6;
                ab abVar8 = abVar4;
                z3 = z4;
                abVar3 = abVar8;
                se4Var2 = se4Var3;
                nb3Var2 = nb3Var6;
                lq3Var3 = lq3Var8;
            } else {
                z92Var.Q();
                mfVar2 = mfVar;
                lq3Var3 = lq3Var2;
                nb3Var2 = nb3VarA;
                se4Var2 = ue4Var;
                qwVar3 = qwVar2;
                abVar3 = abVar2;
                la1Var2 = la1Var;
                z3 = z;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new ff0(lq3Var3, nb3Var2, se4Var2, qwVar3, abVar3, la1Var2, z3, mfVar2, k82Var, i, i2);
            }
        }
        nb3VarA = nb3Var;
        i4 = i3 | i14;
        i5 = i2 & 4;
        if (i5 != 0) {
            if ((i & 384) == 0) {
                ue4Var = se4Var;
                if (z92Var.f(ue4Var)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i4 | 3072;
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    qwVar2 = qwVar;
                    if (z92Var.f(qwVar2)) {
                    }
                    i7 |= i15;
                } else {
                    qwVar2 = qwVar;
                }
                i7 |= i15;
            } else {
                qwVar2 = qwVar;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    abVar2 = abVar;
                    if (z92Var.f(abVar2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i7 |= i9;
                }
                i10 = i7 | 46661632;
                if ((805306368 & i) == 0) {
                    if (z92Var.h(k82Var)) {
                        i12 = 536870912;
                    } else {
                        i12 = 268435456;
                    }
                    i10 |= i12;
                }
                if ((306783379 & i10) != 306783378) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z92Var.N(i10 & 1, z2)) {
                    z92Var.S();
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            lq3Var4 = iq3.k;
                        } else {
                            lq3Var4 = lq3Var2;
                        }
                        if ((i2 & 2) != 0) {
                            i10 &= -113;
                            nb3VarA = pb3.a(z92Var);
                        }
                        if (i5 != 0) {
                            ue4Var = new ue4(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i10 &= -57345;
                            qwVar2 = ds3.c;
                        }
                        if (i8 != 0) {
                            abVar2 = lr0.x;
                        }
                        qwVar4 = qwVar2;
                        abVar4 = abVar2;
                        i11 = i10 & (-238551041);
                        la1VarO = fo2.o(z92Var);
                        se4Var3 = ue4Var;
                        mfVarB = b84.b(z92Var);
                        z4 = true;
                    } else {
                        if (i13 != 0) {
                            lq3Var4 = iq3.k;
                        } else {
                            lq3Var4 = lq3Var2;
                        }
                        if ((i2 & 2) != 0) {
                            i10 &= -113;
                            nb3VarA = pb3.a(z92Var);
                        }
                        if (i5 != 0) {
                            ue4Var = new ue4(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i10 &= -57345;
                            qwVar2 = ds3.c;
                        }
                        if (i8 != 0) {
                            abVar2 = lr0.x;
                        }
                        qwVar4 = qwVar2;
                        abVar4 = abVar2;
                        i11 = i10 & (-238551041);
                        la1VarO = fo2.o(z92Var);
                        se4Var3 = ue4Var;
                        mfVarB = b84.b(z92Var);
                        z4 = true;
                    }
                    z92Var.q();
                    lq3 lq3Var9 = lq3Var4;
                    nb3 nb3Var7 = nb3VarA;
                    la1 la1Var7 = la1VarO;
                    hw2.a(lq3Var9, nb3Var7, se4Var3, true, la1Var7, z4, mfVarB, abVar4, qwVar4, null, null, k82Var, z92Var, ((i11 << 12) & 1879048192) | (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | 1575936, ((i11 >> 12) & 14) | ((i11 >> 18) & 7168), 6400);
                    mf mfVar7 = mfVarB;
                    la1Var2 = la1Var7;
                    qwVar3 = qwVar4;
                    mfVar2 = mfVar7;
                    ab abVar9 = abVar4;
                    z3 = z4;
                    abVar3 = abVar9;
                    se4Var2 = se4Var3;
                    nb3Var2 = nb3Var7;
                    lq3Var3 = lq3Var9;
                } else {
                    z92Var.Q();
                    mfVar2 = mfVar;
                    lq3Var3 = lq3Var2;
                    nb3Var2 = nb3VarA;
                    se4Var2 = ue4Var;
                    qwVar3 = qwVar2;
                    abVar3 = abVar2;
                    la1Var2 = la1Var;
                    z3 = z;
                }
                s05VarR = z92Var.r();
                if (s05VarR != null) {
                    s05VarR.d = new ff0(lq3Var3, nb3Var2, se4Var2, qwVar3, abVar3, la1Var2, z3, mfVar2, k82Var, i, i2);
                }
            }
            i7 |= 196608;
            abVar2 = abVar;
            i10 = i7 | 46661632;
            if ((805306368 & i) == 0) {
                if (z92Var.h(k82Var)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i10 |= i12;
            }
            if ((306783379 & i10) != 306783378) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z92Var.N(i10 & 1, z2)) {
                z92Var.S();
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        lq3Var4 = iq3.k;
                    } else {
                        lq3Var4 = lq3Var2;
                    }
                    if ((i2 & 2) != 0) {
                        i10 &= -113;
                        nb3VarA = pb3.a(z92Var);
                    }
                    if (i5 != 0) {
                        ue4Var = new ue4(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if ((i2 & 16) != 0) {
                        i10 &= -57345;
                        qwVar2 = ds3.c;
                    }
                    if (i8 != 0) {
                        abVar2 = lr0.x;
                    }
                    qwVar4 = qwVar2;
                    abVar4 = abVar2;
                    i11 = i10 & (-238551041);
                    la1VarO = fo2.o(z92Var);
                    se4Var3 = ue4Var;
                    mfVarB = b84.b(z92Var);
                    z4 = true;
                } else {
                    if (i13 != 0) {
                        lq3Var4 = iq3.k;
                    } else {
                        lq3Var4 = lq3Var2;
                    }
                    if ((i2 & 2) != 0) {
                        i10 &= -113;
                        nb3VarA = pb3.a(z92Var);
                    }
                    if (i5 != 0) {
                        ue4Var = new ue4(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if ((i2 & 16) != 0) {
                        i10 &= -57345;
                        qwVar2 = ds3.c;
                    }
                    if (i8 != 0) {
                        abVar2 = lr0.x;
                    }
                    qwVar4 = qwVar2;
                    abVar4 = abVar2;
                    i11 = i10 & (-238551041);
                    la1VarO = fo2.o(z92Var);
                    se4Var3 = ue4Var;
                    mfVarB = b84.b(z92Var);
                    z4 = true;
                }
                z92Var.q();
                lq3 lq3Var10 = lq3Var4;
                nb3 nb3Var8 = nb3VarA;
                la1 la1Var8 = la1VarO;
                hw2.a(lq3Var10, nb3Var8, se4Var3, true, la1Var8, z4, mfVarB, abVar4, qwVar4, null, null, k82Var, z92Var, ((i11 << 12) & 1879048192) | (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | 1575936, ((i11 >> 12) & 14) | ((i11 >> 18) & 7168), 6400);
                mf mfVar8 = mfVarB;
                la1Var2 = la1Var8;
                qwVar3 = qwVar4;
                mfVar2 = mfVar8;
                ab abVar10 = abVar4;
                z3 = z4;
                abVar3 = abVar10;
                se4Var2 = se4Var3;
                nb3Var2 = nb3Var8;
                lq3Var3 = lq3Var10;
            } else {
                z92Var.Q();
                mfVar2 = mfVar;
                lq3Var3 = lq3Var2;
                nb3Var2 = nb3VarA;
                se4Var2 = ue4Var;
                qwVar3 = qwVar2;
                abVar3 = abVar2;
                la1Var2 = la1Var;
                z3 = z;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new ff0(lq3Var3, nb3Var2, se4Var2, qwVar3, abVar3, la1Var2, z3, mfVar2, k82Var, i, i2);
            }
        }
        i4 |= 384;
        ue4Var = se4Var;
        i7 = i4 | 3072;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                qwVar2 = qwVar;
                if (z92Var.f(qwVar2)) {
                }
                i7 |= i15;
            } else {
                qwVar2 = qwVar;
            }
            i7 |= i15;
        } else {
            qwVar2 = qwVar;
        }
        i8 = i2 & 32;
        if (i8 != 0) {
            if ((196608 & i) == 0) {
                abVar2 = abVar;
                if (z92Var.f(abVar2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i7 |= i9;
            }
            i10 = i7 | 46661632;
            if ((805306368 & i) == 0) {
                if (z92Var.h(k82Var)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i10 |= i12;
            }
            if ((306783379 & i10) != 306783378) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z92Var.N(i10 & 1, z2)) {
                z92Var.S();
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        lq3Var4 = iq3.k;
                    } else {
                        lq3Var4 = lq3Var2;
                    }
                    if ((i2 & 2) != 0) {
                        i10 &= -113;
                        nb3VarA = pb3.a(z92Var);
                    }
                    if (i5 != 0) {
                        ue4Var = new ue4(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if ((i2 & 16) != 0) {
                        i10 &= -57345;
                        qwVar2 = ds3.c;
                    }
                    if (i8 != 0) {
                        abVar2 = lr0.x;
                    }
                    qwVar4 = qwVar2;
                    abVar4 = abVar2;
                    i11 = i10 & (-238551041);
                    la1VarO = fo2.o(z92Var);
                    se4Var3 = ue4Var;
                    mfVarB = b84.b(z92Var);
                    z4 = true;
                } else {
                    if (i13 != 0) {
                        lq3Var4 = iq3.k;
                    } else {
                        lq3Var4 = lq3Var2;
                    }
                    if ((i2 & 2) != 0) {
                        i10 &= -113;
                        nb3VarA = pb3.a(z92Var);
                    }
                    if (i5 != 0) {
                        ue4Var = new ue4(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if ((i2 & 16) != 0) {
                        i10 &= -57345;
                        qwVar2 = ds3.c;
                    }
                    if (i8 != 0) {
                        abVar2 = lr0.x;
                    }
                    qwVar4 = qwVar2;
                    abVar4 = abVar2;
                    i11 = i10 & (-238551041);
                    la1VarO = fo2.o(z92Var);
                    se4Var3 = ue4Var;
                    mfVarB = b84.b(z92Var);
                    z4 = true;
                }
                z92Var.q();
                lq3 lq3Var11 = lq3Var4;
                nb3 nb3Var9 = nb3VarA;
                la1 la1Var9 = la1VarO;
                hw2.a(lq3Var11, nb3Var9, se4Var3, true, la1Var9, z4, mfVarB, abVar4, qwVar4, null, null, k82Var, z92Var, ((i11 << 12) & 1879048192) | (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | 1575936, ((i11 >> 12) & 14) | ((i11 >> 18) & 7168), 6400);
                mf mfVar9 = mfVarB;
                la1Var2 = la1Var9;
                qwVar3 = qwVar4;
                mfVar2 = mfVar9;
                ab abVar11 = abVar4;
                z3 = z4;
                abVar3 = abVar11;
                se4Var2 = se4Var3;
                nb3Var2 = nb3Var9;
                lq3Var3 = lq3Var11;
            } else {
                z92Var.Q();
                mfVar2 = mfVar;
                lq3Var3 = lq3Var2;
                nb3Var2 = nb3VarA;
                se4Var2 = ue4Var;
                qwVar3 = qwVar2;
                abVar3 = abVar2;
                la1Var2 = la1Var;
                z3 = z;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new ff0(lq3Var3, nb3Var2, se4Var2, qwVar3, abVar3, la1Var2, z3, mfVar2, k82Var, i, i2);
            }
        }
        i7 |= 196608;
        abVar2 = abVar;
        i10 = i7 | 46661632;
        if ((805306368 & i) == 0) {
            if (z92Var.h(k82Var)) {
                i12 = 536870912;
            } else {
                i12 = 268435456;
            }
            i10 |= i12;
        }
        if ((306783379 & i10) != 306783378) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z92Var.N(i10 & 1, z2)) {
            z92Var.S();
            if ((i & 1) != 0) {
                if (i13 != 0) {
                    lq3Var4 = iq3.k;
                } else {
                    lq3Var4 = lq3Var2;
                }
                if ((i2 & 2) != 0) {
                    i10 &= -113;
                    nb3VarA = pb3.a(z92Var);
                }
                if (i5 != 0) {
                    ue4Var = new ue4(0.0f, 0.0f, 0.0f, 0.0f);
                }
                if ((i2 & 16) != 0) {
                    i10 &= -57345;
                    qwVar2 = ds3.c;
                }
                if (i8 != 0) {
                    abVar2 = lr0.x;
                }
                qwVar4 = qwVar2;
                abVar4 = abVar2;
                i11 = i10 & (-238551041);
                la1VarO = fo2.o(z92Var);
                se4Var3 = ue4Var;
                mfVarB = b84.b(z92Var);
                z4 = true;
            } else {
                if (i13 != 0) {
                    lq3Var4 = iq3.k;
                } else {
                    lq3Var4 = lq3Var2;
                }
                if ((i2 & 2) != 0) {
                    i10 &= -113;
                    nb3VarA = pb3.a(z92Var);
                }
                if (i5 != 0) {
                    ue4Var = new ue4(0.0f, 0.0f, 0.0f, 0.0f);
                }
                if ((i2 & 16) != 0) {
                    i10 &= -57345;
                    qwVar2 = ds3.c;
                }
                if (i8 != 0) {
                    abVar2 = lr0.x;
                }
                qwVar4 = qwVar2;
                abVar4 = abVar2;
                i11 = i10 & (-238551041);
                la1VarO = fo2.o(z92Var);
                se4Var3 = ue4Var;
                mfVarB = b84.b(z92Var);
                z4 = true;
            }
            z92Var.q();
            lq3 lq3Var12 = lq3Var4;
            nb3 nb3Var10 = nb3VarA;
            la1 la1Var10 = la1VarO;
            hw2.a(lq3Var12, nb3Var10, se4Var3, true, la1Var10, z4, mfVarB, abVar4, qwVar4, null, null, k82Var, z92Var, ((i11 << 12) & 1879048192) | (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | 1575936, ((i11 >> 12) & 14) | ((i11 >> 18) & 7168), 6400);
            mf mfVar10 = mfVarB;
            la1Var2 = la1Var10;
            qwVar3 = qwVar4;
            mfVar2 = mfVar10;
            ab abVar12 = abVar4;
            z3 = z4;
            abVar3 = abVar12;
            se4Var2 = se4Var3;
            nb3Var2 = nb3Var10;
            lq3Var3 = lq3Var12;
        } else {
            z92Var.Q();
            mfVar2 = mfVar;
            lq3Var3 = lq3Var2;
            nb3Var2 = nb3VarA;
            se4Var2 = ue4Var;
            qwVar3 = qwVar2;
            abVar3 = abVar2;
            la1Var2 = la1Var;
            z3 = z;
        }
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new ff0(lq3Var3, nb3Var2, se4Var2, qwVar3, abVar3, la1Var2, z3, mfVar2, k82Var, i, i2);
        }
    }

    public static final void c(final lq3 lq3Var, nb3 nb3Var, se4 se4Var, ow owVar, w30 w30Var, la1 la1Var, boolean z, mf mfVar, final k82 k82Var, z92 z92Var, final int i, final int i2) {
        ow owVar2;
        final se4 se4Var2;
        final w30 w30Var2;
        final la1 la1Var2;
        final boolean z2;
        final mf mfVar2;
        final ow owVar3;
        final nb3 nb3Var2;
        w30 w30Var3;
        nb3 nb3Var3;
        int i3;
        la1 la1VarO;
        mf mfVarB;
        ow owVar4;
        se4 se4Var3;
        z92Var.X(-1884325601);
        int i4 = i | 3472;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                owVar2 = owVar;
                int i5 = z92Var.f(owVar2) ? 16384 : 8192;
                i4 |= i5;
            } else {
                owVar2 = owVar;
            }
            i4 |= i5;
        } else {
            owVar2 = owVar;
        }
        int i6 = i4 | 46858240 | (z92Var.h(k82Var) ? 536870912 : 268435456);
        boolean z3 = true;
        if (z92Var.N(i6 & 1, (306783379 & i6) != 306783378)) {
            z92Var.S();
            if ((i & 1) == 0 || z92Var.x()) {
                nb3 nb3VarA = pb3.a(z92Var);
                int i7 = i6 & (-113);
                ue4 ue4Var = new ue4(0.0f, 0.0f, 0.0f, 0.0f);
                if ((i2 & 16) != 0) {
                    owVar2 = ds3.a;
                    i7 = i6 & (-57457);
                }
                w30Var3 = lr0.u;
                nb3Var3 = nb3VarA;
                i3 = (-238551041) & i7;
                la1VarO = fo2.o(z92Var);
                mfVarB = b84.b(z92Var);
                owVar4 = owVar2;
                se4Var3 = ue4Var;
            } else {
                z92Var.Q();
                int i8 = i6 & (-113);
                if ((i2 & 16) != 0) {
                    i8 = i6 & (-57457);
                }
                w30Var3 = w30Var;
                la1VarO = la1Var;
                z3 = z;
                mfVarB = mfVar;
                i3 = i8 & (-238551041);
                owVar4 = owVar2;
                nb3Var3 = nb3Var;
                se4Var3 = se4Var;
            }
            z92Var.q();
            hw2.a(lq3Var, nb3Var3, se4Var3, false, la1VarO, z3, mfVarB, null, null, w30Var3, owVar4, k82Var, z92Var, 1600902, ((i3 >> 6) & 896) | 48 | ((i3 >> 18) & 7168), 1792);
            se4Var2 = se4Var3;
            z2 = z3;
            mfVar2 = mfVarB;
            w30Var2 = w30Var3;
            nb3Var2 = nb3Var3;
            la1Var2 = la1VarO;
            owVar3 = owVar4;
        } else {
            z92Var.Q();
            se4Var2 = se4Var;
            w30Var2 = w30Var;
            la1Var2 = la1Var;
            z2 = z;
            mfVar2 = mfVar;
            owVar3 = owVar2;
            nb3Var2 = nb3Var;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.f73
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    qu2.c(lq3Var, nb3Var2, se4Var2, owVar3, w30Var2, la1Var2, z2, mfVar2, k82Var, (z92) obj, hw2.z(i | 1), i2);
                    return nm6.a;
                }
            };
        }
    }

    public static final void d(pv3 pv3Var, rb5 rb5Var, mv0 mv0Var, z92 z92Var, int i) {
        z92Var.X(233973821);
        int i2 = (z92Var.h(pv3Var) ? 4 : 2) | i | (z92Var.h(rb5Var) ? 32 : 16);
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            b91.g(new rx4[]{oh3.a.a(pv3Var), ch3.a.a(pv3Var), gh3.a.a(pv3Var)}, ds3.e0(1808964477, new rv3(rb5Var, pv3Var, mv0Var), z92Var), z92Var, 56);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new rv3(pv3Var, rb5Var, mv0Var, i);
        }
    }

    public static final void e(rb5 rb5Var, mv0 mv0Var, z92 z92Var, int i) {
        z92Var.X(832919318);
        int i2 = (z92Var.h(rb5Var) ? 4 : 2) | i;
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            Object objK = z92Var.K();
            if (objK == dx0.a) {
                objK = new tc3((byte) 3);
                z92Var.g0(objK);
            }
            k82 k82Var = (k82) objK;
            ns6 ns6VarA = oh3.a(z92Var);
            if (ns6VarA == null) {
                lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            g35 g35Var = f35.a;
            gy2 gy2VarB = g35Var.b(d10.class);
            ml2 ml2Var = new ml2((byte) 0);
            ml2Var.a(g35Var.b(d10.class), k82Var);
            d10 d10Var = (d10) vp2.B(gy2VarB, ns6VarA, ml2Var.b(), hq2.y(ns6VarA), z92Var);
            d10Var.c = new yt6(rb5Var);
            rb5Var.f(d10Var.b, mv0Var, z92Var, ((i2 << 6) & 896) | 48);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new k70((byte) 8, i, rb5Var, mv0Var);
        }
    }

    public static final long f(float f, float f2) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i = wf6.c;
        return jFloatToRawIntBits;
    }

    public static void g(eu5 eu5Var, List list, tx0 tx0Var) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int iC = eu5Var.c((t92) list.get(i));
            int iM = eu5Var.M(eu5Var.b, eu5Var.q(iC));
            Object obj = iM < eu5Var.f(eu5Var.b, eu5Var.q(iC + 1)) ? eu5Var.c[eu5Var.g(iM)] : dx0.a;
            s05 s05Var = obj instanceof s05 ? (s05) obj : null;
            if (s05Var != null) {
                s05Var.a = tx0Var;
            }
        }
    }

    public static final List h(wz7 wz7Var, int i, int i2, ArrayList arrayList, dt3 dt3Var, int i3, int i4, int i5, boolean z, k82 k82Var) {
        int i6;
        dt3 dt3Var2;
        int i7;
        Object obj;
        int i8;
        if (wz7Var == null || arrayList.isEmpty() || (i6 = dt3Var.b) == 0) {
            return lq1.k;
        }
        int i9 = -1;
        int i10 = 0;
        if (i2 - i < 0 || i6 == 0) {
            dt3Var2 = sn2.a;
        } else {
            yn2 yn2VarR = et2.R(0, i6);
            int i11 = yn2VarR.k;
            int i12 = yn2VarR.l;
            int iC = -1;
            if (i11 <= i12) {
                while (dt3Var.c(i11) <= i) {
                    iC = dt3Var.c(i11);
                    if (i11 == i12) {
                        break;
                    }
                    i11++;
                }
            }
            if (iC == -1) {
                dt3Var2 = sn2.a;
            } else {
                dt3 dt3Var3 = sn2.a;
                dt3Var2 = new dt3(1);
                dt3Var2.a(iC);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i13 = 0;
        while (i13 < size) {
            Object obj2 = arrayList.get(i13);
            int index = ((da3) obj2).getIndex();
            int[] iArr = dt3Var.a;
            int i14 = dt3Var.b;
            for (int i15 = i10; i15 < i14; i15++) {
                if (iArr[i15] == index) {
                    arrayList3.add(obj2);
                    break;
                }
            }
            i13++;
            i10 = 0;
        }
        int[] iArr2 = dt3Var2.a;
        int i16 = dt3Var2.b;
        int i17 = 0;
        while (i17 < i16) {
            int i18 = iArr2[i17];
            Iterator it = arrayList.iterator();
            int i19 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i19 = i9;
                    break;
                }
                if (((da3) it.next()).getIndex() == i18) {
                    break;
                }
                i19++;
            }
            da3 da3Var = i19 == i9 ? (da3) k82Var.A(Integer.valueOf(i18)) : (da3) arrayList.remove(i19);
            int iG = t60.G(da3Var, z);
            if (i19 == i9) {
                i17 = i17;
                i7 = Integer.MIN_VALUE;
            } else {
                long jG = da3Var.g(0);
                i7 = (int) (z ? jG & 4294967295L : jG >> 32);
            }
            int size2 = arrayList3.size();
            int i20 = 0;
            while (true) {
                if (i20 >= size2) {
                    obj = null;
                    break;
                }
                obj = arrayList3.get(i20);
                if (((da3) obj).getIndex() != i18) {
                    break;
                }
                i20++;
            }
            da3 da3Var2 = (da3) obj;
            if (da3Var2 != null) {
                long jG2 = da3Var2.g(0);
                i8 = (int) (z ? jG2 & 4294967295L : jG2 >> 32);
            } else {
                i8 = Integer.MIN_VALUE;
            }
            int iMax = i7 == Integer.MIN_VALUE ? -i3 : Math.max(-i3, i7);
            if (i8 != Integer.MIN_VALUE) {
                iMax = Math.min(iMax, i8 - iG);
            }
            da3Var.j();
            da3Var.f(iMax, i4, i5);
            arrayList2.add(da3Var);
            i17++;
            i9 = -1;
        }
        return arrayList2;
    }

    public static float i(float[] fArr) {
        if (fArr.length < 6) {
            return 0.0f;
        }
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = (((((f3 * f6) + ((f2 * f5) + (f * f4))) - (f4 * f5)) - (f2 * f3)) - (f * f6)) * 0.5f;
        return f7 < 0.0f ? -f7 : f7;
    }

    public static final nn5 j(lr0 lr0Var, nn5 nn5Var) {
        nn5Var.getClass();
        lr0Var.getClass();
        if (!qp2.o(nn5Var.h(), rn5.b)) {
            return nn5Var.j() ? j(lr0Var, nn5Var.i(0)) : nn5Var;
        }
        qd8.b(lr0Var, nn5Var);
        return nn5Var;
    }

    public static final boolean k(ap4 ap4Var) {
        return (ap4Var.c() || ap4Var.h || !ap4Var.d) ? false : true;
    }

    public static final boolean l(ap4 ap4Var) {
        return !ap4Var.h && ap4Var.d;
    }

    public static final boolean m(ap4 ap4Var) {
        return (ap4Var.c() || !ap4Var.h || ap4Var.d) ? false : true;
    }

    public static final boolean n(ap4 ap4Var) {
        return ap4Var.h && !ap4Var.d;
    }

    public static StaticLayout o(CharSequence charSequence, TextPaint textPaint, int i, int i2, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i3, TextUtils.TruncateAt truncateAt, int i4, int i5, boolean z, int i6, int i7, int i8, int i9) {
        if (i2 < 0) {
            sl2.a("invalid start value");
        }
        int length = charSequence.length();
        if (i2 < 0 || i2 > length) {
            sl2.a("invalid end value");
        }
        if (i3 < 0) {
            sl2.a("invalid maxLines value");
        }
        if (i < 0) {
            sl2.a("invalid width value");
        }
        if (i4 < 0) {
            sl2.a("invalid ellipsizedWidth value");
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, i2, textPaint, i);
        builderObtain.setTextDirection(textDirectionHeuristic);
        builderObtain.setAlignment(alignment);
        builderObtain.setMaxLines(i3);
        builderObtain.setEllipsize(truncateAt);
        builderObtain.setEllipsizedWidth(i4);
        builderObtain.setLineSpacing(0.0f, 1.0f);
        builderObtain.setIncludePad(z);
        builderObtain.setBreakStrategy(i6);
        builderObtain.setHyphenationFrequency(i9);
        builderObtain.setIndents(null, null);
        builderObtain.setJustificationMode(i5);
        builderObtain.setUseLineSpacingFromFallbacks(true);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            ue0.d(builderObtain, i7, i8);
        }
        if (i10 >= 35) {
            builderObtain.setUseBoundsForWidth(false);
        }
        return builderObtain.build();
    }

    public static final float p(float f) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((((long) Float.floatToRawIntBits(f)) & 8589934591L) / 3)) + 709952852);
        float f2 = fIntBitsToFloat - ((fIntBitsToFloat - (f / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f2 - ((f2 - (f / (f2 * f2))) * 0.33333334f);
    }

    public static final od3 q(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_lifecycle_owner);
            od3 od3Var = tag instanceof od3 ? (od3) tag : null;
            if (od3Var != null) {
                return od3Var;
            }
            Object objX = et2.x(view);
            view = objX instanceof View ? (View) objX : null;
        }
        return null;
    }

    public static jv5 s() {
        return (jv5) sv5.b.u();
    }

    public static final c15 t(tm4 tm4Var, int i, yf6 yf6Var, pb6 pb6Var, boolean z, int i2) {
        c15 c15VarC = pb6Var != null ? pb6Var.c(yf6Var.b.i(i)) : c15.e;
        int iB0 = tm4Var.B0(2.0f);
        float f = c15VarC.a;
        return c15.b(c15VarC, z ? (i2 - f) - iB0 : f, z ? i2 - f : iB0 + f, 0.0f, 10);
    }

    public static String u(Class cls) {
        LinkedHashMap linkedHashMap = qx3.b;
        String strValue = (String) linkedHashMap.get(cls);
        if (strValue == null) {
            ox3 ox3Var = (ox3) cls.getAnnotation(ox3.class);
            strValue = ox3Var != null ? ox3Var.value() : null;
            if (strValue == null || strValue.length() <= 0) {
                lw.e("No @Navigator.Name annotation found for ".concat(cls.getSimpleName()));
                return null;
            }
            linkedHashMap.put(cls, strValue);
        }
        strValue.getClass();
        return strValue;
    }

    public static final Object v(hm5 hm5Var, tm5 tm5Var) {
        Object objG = hm5Var.k.g(tm5Var);
        if (objG == null) {
            return null;
        }
        return objG;
    }

    public static final boolean w(ap4 ap4Var, long j, long j2) {
        int i = ap4Var.i == 1 ? 1 : 0;
        long j3 = ap4Var.c;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j3 & 4294967295L));
        float f = i;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j2 >> 32)) * f;
        float f2 = ((int) (j >> 32)) + fIntBitsToFloat3;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j2 & 4294967295L)) * f;
        return (fIntBitsToFloat > f2) | (fIntBitsToFloat < (-fIntBitsToFloat3)) | (fIntBitsToFloat2 < (-fIntBitsToFloat4)) | (fIntBitsToFloat2 > ((int) (j & 4294967295L)) + fIntBitsToFloat4);
    }

    public static final float x(float f, float f2, float f3) {
        return (f3 * f2) + ((1.0f - f3) * f);
    }

    public static final int y(float f, int i, int i2) {
        return i + ((int) Math.round(((double) (i2 - i)) * ((double) f)));
    }

    public static jv5 z(jv5 jv5Var) {
        if (jv5Var instanceof xg6) {
            xg6 xg6Var = (xg6) jv5Var;
            if (xg6Var.t == hq2.o()) {
                xg6Var.r = null;
                return jv5Var;
            }
        }
        if (jv5Var instanceof yg6) {
            yg6 yg6Var = (yg6) jv5Var;
            if (yg6Var.i == hq2.o()) {
                yg6Var.h = null;
                return jv5Var;
            }
        }
        jv5 jv5VarE = sv5.e(jv5Var, null, false);
        jv5VarE.j();
        return jv5VarE;
    }

    public abstract c15 r();
}
