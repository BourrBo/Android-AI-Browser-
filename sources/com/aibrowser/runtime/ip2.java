package com.aibrowser.runtime;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ip2 {
    public static final /* synthetic */ int a = 0;
    public static final /* synthetic */ int b = 0;
    public static final /* synthetic */ int c = 0;

    public static hi4 A(Object obj) {
        return new hi4(obj, hq3.q);
    }

    public static final Object B(Object[] objArr, z72 z72Var, z92 z92Var) {
        return C(Arrays.copyOf(objArr, objArr.length), pj6.G, z72Var, z92Var, 3456);
    }

    public static final Object C(Object[] objArr, nc5 nc5Var, z72 z72Var, z92 z92Var, int i) {
        Object[] objArr2;
        nc5 nc5Var2;
        final Object obj;
        Object objE;
        long j = z92Var.T;
        rl3.u(36);
        final String string = Long.toString(j, 36);
        string.getClass();
        nc5Var.getClass();
        final ub5 ub5Var = (ub5) z92Var.j(wb5.a);
        Object objK = z92Var.K();
        Object obj2 = dx0.a;
        if (objK == obj2) {
            Object objB = (ub5Var == null || (objE = ub5Var.e(string)) == null) ? null : nc5Var.b(objE);
            if (objB == null) {
                objB = z72Var.a();
            }
            objArr2 = objArr;
            nc5Var2 = nc5Var;
            Object qb5Var = new qb5(nc5Var2, ub5Var, string, objB, objArr2);
            z92Var.g0(qb5Var);
            objK = qb5Var;
        } else {
            objArr2 = objArr;
            nc5Var2 = nc5Var;
        }
        final qb5 qb5Var2 = (qb5) objK;
        Object objA = Arrays.equals(objArr2, qb5Var2.o) ? qb5Var2.n : null;
        if (objA == null) {
            objA = z72Var.a();
        }
        boolean zH = z92Var.h(qb5Var2) | ((((i & 112) ^ 48) > 32 && z92Var.h(nc5Var2)) || (i & 48) == 32) | z92Var.h(ub5Var) | z92Var.f(string) | z92Var.h(objA) | z92Var.h(objArr2);
        Object objK2 = z92Var.K();
        if (zH || objK2 == obj2) {
            final Object[] objArr3 = objArr2;
            obj = objA;
            final nc5 nc5Var3 = nc5Var2;
            Object obj3 = new z72() { // from class: com.aibrowser.runtime.x35
                @Override // com.aibrowser.runtime.z72
                public final Object a() {
                    boolean z;
                    qb5 qb5Var3 = qb5Var2;
                    ub5 ub5Var2 = qb5Var3.l;
                    ub5 ub5Var3 = ub5Var;
                    boolean z2 = true;
                    if (ub5Var2 != ub5Var3) {
                        qb5Var3.l = ub5Var3;
                        z = true;
                    } else {
                        z = false;
                    }
                    String str = qb5Var3.m;
                    String str2 = string;
                    if (qp2.o(str, str2)) {
                        z2 = z;
                    } else {
                        qb5Var3.m = str2;
                    }
                    qb5Var3.k = nc5Var3;
                    qb5Var3.n = obj;
                    qb5Var3.o = objArr3;
                    tb5 tb5Var = qb5Var3.p;
                    if (tb5Var != null && z2) {
                        ((kr) tb5Var).M();
                        qb5Var3.p = null;
                        qb5Var3.a();
                    }
                    return nm6.a;
                }
            };
            z92Var.g0(obj3);
            objK2 = obj3;
        } else {
            obj = objA;
        }
        rl3.n((z72) objK2, z92Var);
        return obj;
    }

    public static final Object D(Object[] objArr, nc5 nc5Var, z72 z72Var, z92 z92Var, int i) {
        return C(Arrays.copyOf(objArr, objArr.length), nc5Var, z72Var, z92Var, ((i << 3) & 7168) | 384);
    }

    public static final ku3 E(Object obj, z92 z92Var) {
        Object objK = z92Var.K();
        if (objK == dx0.a) {
            objK = A(obj);
            z92Var.g0(objK);
        }
        ku3 ku3Var = (ku3) objK;
        ku3Var.setValue(obj);
        return ku3Var;
    }

    public static final Object[] F(int i, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        ix.A0(objArr, objArr2, 0, i, 6);
        ix.y0(objArr, objArr2, i, i + 2, objArr.length);
        return objArr2;
    }

    public static final Object[] G(int i, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        ix.A0(objArr, objArr2, 0, i, 6);
        ix.y0(objArr, objArr2, i, i + 1, objArr.length);
        return objArr2;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:81:0x0104  */
    /* JADX WARN: Code duplicated, block: B:84:0x010e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0114  */
    /* JADX WARN: Code duplicated, block: B:90:0x0119  */
    public static final jc6 H(jc6 jc6Var, p53 p53Var) {
        long j;
        gb6 gb6Var;
        int i;
        int i2;
        vb6 vb6Var;
        ww5 ww5Var = jc6Var.a;
        db6 db6Var = xw5.d;
        db6 db6Var2 = ww5Var.a;
        if (db6Var2.equals(cb6.a)) {
            db6Var2 = xw5.d;
        }
        db6 db6Var3 = db6Var2;
        long j2 = ww5Var.b;
        rc6[] rc6VarArr = qc6.b;
        if ((j2 & 1095216660480L) == 0) {
            j2 = xw5.a;
        }
        long j3 = j2;
        k52 k52Var = ww5Var.c;
        if (k52Var == null) {
            k52Var = k52.m;
        }
        k52 k52Var2 = k52Var;
        i52 i52Var = ww5Var.d;
        i52 i52Var2 = new i52(i52Var != null ? i52Var.a : 0);
        j52 j52Var = ww5Var.e;
        j52 j52Var2 = new j52(j52Var != null ? j52Var.a : 65535);
        h42 h42Var = ww5Var.f;
        if (h42Var == null) {
            h42Var = h42.a;
        }
        h42 h42Var2 = h42Var;
        String str = ww5Var.g;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        long j4 = ww5Var.h;
        if ((j4 & 1095216660480L) == 0) {
            j4 = xw5.b;
        }
        long j5 = j4;
        w10 w10Var = ww5Var.i;
        float f = w10Var != null ? w10Var.a : 0.0f;
        w10 w10Var2 = new w10(Float.isNaN(f) ? 0.0f : f);
        eb6 eb6Var = ww5Var.j;
        if (eb6Var == null) {
            eb6Var = eb6.c;
        }
        eb6 eb6Var2 = eb6Var;
        qh3 qh3VarW = ww5Var.k;
        if (qh3VarW == null) {
            qh3 qh3Var = qh3.m;
            qh3VarW = vn4.a.w();
        }
        qh3 qh3Var2 = qh3VarW;
        long j6 = ww5Var.l;
        if (j6 == 16) {
            j6 = xw5.c;
        }
        long j7 = j6;
        d76 d76Var = ww5Var.m;
        if (d76Var == null) {
            d76Var = d76.b;
        }
        d76 d76Var2 = d76Var;
        yp5 yp5Var = ww5Var.n;
        if (yp5Var == null) {
            yp5Var = yp5.d;
        }
        yp5 yp5Var2 = yp5Var;
        io4 io4Var = ww5Var.o;
        an1 an1Var = ww5Var.p;
        if (an1Var == null) {
            an1Var = yy1.a;
        }
        ww5 ww5Var2 = new ww5(db6Var3, j3, k52Var2, i52Var2, j52Var2, h42Var2, str2, j5, w10Var2, eb6Var2, qh3Var2, j7, d76Var2, yp5Var2, io4Var, an1Var);
        mh4 mh4Var = jc6Var.b;
        int i3 = nh4.b;
        int i4 = mh4Var.a;
        int i5 = 5;
        if (i4 == 0) {
            i4 = 5;
        }
        int i6 = mh4Var.b;
        if (i6 != 3) {
            if (i6 == 0) {
                int iOrdinal = p53Var.ordinal();
                if (iOrdinal == 0) {
                    i6 = 1;
                } else {
                    if (iOrdinal != 1) {
                        lw.q();
                        return null;
                    }
                    i5 = 2;
                }
            }
            j = mh4Var.c;
            if ((j & 1095216660480L) == 0) {
                j = nh4.a;
            }
            gb6Var = mh4Var.d;
            if (gb6Var == null) {
                gb6Var = gb6.c;
            }
            xn4 xn4Var = mh4Var.e;
            le3 le3Var = mh4Var.f;
            i = mh4Var.g;
            if (i == 0) {
                i = ge3.b;
            }
            i2 = mh4Var.h;
            if (i2 == 0) {
                i2 = 1;
            }
            vb6Var = mh4Var.i;
            if (vb6Var == null) {
                vb6Var = vb6.c;
            }
            return new jc6(ww5Var2, new mh4(i4, i6, j, gb6Var, xn4Var, le3Var, i, i2, vb6Var), jc6Var.c);
        }
        int iOrdinal2 = p53Var.ordinal();
        if (iOrdinal2 == 0) {
            i5 = 4;
        } else if (iOrdinal2 != 1) {
            lw.q();
            return null;
        }
        i6 = i5;
        j = mh4Var.c;
        if ((j & 1095216660480L) == 0) {
            j = nh4.a;
        }
        gb6Var = mh4Var.d;
        if (gb6Var == null) {
            gb6Var = gb6.c;
        }
        xn4 xn4Var2 = mh4Var.e;
        le3 le3Var2 = mh4Var.f;
        i = mh4Var.g;
        if (i == 0) {
            i = ge3.b;
        }
        i2 = mh4Var.h;
        if (i2 == 0) {
            i2 = 1;
        }
        vb6Var = mh4Var.i;
        if (vb6Var == null) {
            vb6Var = vb6.c;
        }
        return new jc6(ww5Var2, new mh4(i4, i6, j, gb6Var, xn4Var2, le3Var2, i, i2, vb6Var), jc6Var.c);
    }

    public static final dk I(jk jkVar, int i) {
        Object next;
        Iterator<T> it = jkVar.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((i63) ((Map.Entry) next).getKey()).l != i);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (dk) entry.getValue();
        }
        return null;
    }

    public static final String J(int i) {
        if (i == 0) {
            return "android.widget.Button";
        }
        if (i == 1) {
            return "android.widget.CheckBox";
        }
        if (i == 3) {
            return "android.widget.RadioButton";
        }
        if (i == 5) {
            return "android.widget.ImageView";
        }
        if (i == 6) {
            return "android.widget.Spinner";
        }
        if (i == 7) {
            return "android.widget.NumberPicker";
        }
        return null;
    }

    public static void K(int i, int i2) {
        String strJ;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strJ = vd8.j("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    lw.n(ps4.h(i2, "negative size: "));
                    return;
                }
                strJ = vd8.j("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strJ);
        }
    }

    public static void L(int i, int i2) {
        if (i < 0 || i > i2) {
            lw.f(N(i, "index", i2));
        }
    }

    public static void M(int i, int i2, int i3) {
        String strN;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strN = N(i, "start index", i3);
            } else {
                strN = (i2 < 0 || i2 > i3) ? N(i2, "end index", i3) : vd8.j("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strN);
        }
    }

    public static String N(int i, String str, int i2) {
        if (i < 0) {
            return vd8.j("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return vd8.j("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        lw.n(ps4.h(i2, "negative size: "));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:228:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:231:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:233:0x0405  */
    /* JADX WARN: Code duplicated, block: B:236:0x0416  */
    /* JADX WARN: Code duplicated, block: B:237:0x041d  */
    /* JADX WARN: Code duplicated, block: B:239:0x0420  */
    /* JADX WARN: Code duplicated, block: B:241:0x0425  */
    /* JADX WARN: Code duplicated, block: B:245:0x042d A[PHI: r31
  0x042d: PHI (r31v7 com.aibrowser.runtime.od3) = (r31v5 com.aibrowser.runtime.od3), (r31v8 com.aibrowser.runtime.od3) binds: [B:247:0x0450, B:244:0x0429] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:246:0x0431  */
    /* JADX WARN: Code duplicated, block: B:248:0x0452  */
    /* JADX WARN: Code duplicated, block: B:251:0x0462  */
    /* JADX WARN: Code duplicated, block: B:255:0x046d  */
    /* JADX WARN: Code duplicated, block: B:259:0x0478 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:263:0x0493 A[LOOP:14: B:261:0x048d->B:263:0x0493, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:266:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:271:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:350:0x066e  */
    /* JADX WARN: Code duplicated, block: B:514:0x03d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:556:0x047a A[ADDED_TO_REGION, EDGE_INSN: B:556:0x047a->B:260:0x047a BREAK  A[LOOP:13: B:249:0x045a->B:268:0x04b7], REMOVE, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final lw3 lw3Var, final fw3 fw3Var, final lq3 lq3Var, final bb bbVar, final k82 k82Var, final k82 k82Var2, final k82 k82Var3, final k82 k82Var4, final o82 o82Var, final o82 o82Var2, z92 z92Var, final int i, final int i2) {
        z92 z92Var2;
        qx3 qx3Var;
        od3 od3Var;
        kw0 kw0Var;
        Object obj;
        mh1 mh1Var;
        mh1 mh1Var2;
        ot3 ot3Var;
        char c2;
        g11 g11Var;
        wj5 wj5Var;
        pg6 pg6Var;
        pv3 pv3Var;
        g11 g11Var2;
        g11 g11Var3;
        z92 z92Var3;
        kw0 kw0Var2;
        final boolean z;
        g11 g11Var4;
        boolean z2;
        int[] intArray;
        ArrayList parcelableArrayList;
        Bundle bundleB;
        Bundle bundle;
        aw3 aw3VarE;
        uw uwVar;
        bw3 bw3Var;
        fw3 fw3Var2;
        ArrayList arrayList;
        Iterator it;
        Bundle bundleA;
        int[] iArr;
        ArrayList arrayList2;
        String strK;
        bw3 bw3VarA;
        fw3 fw3Var3;
        Bundle bundle2;
        bw3 bw3VarA2;
        fw3 fw3Var4;
        boolean zO;
        z92Var.X(82273676);
        int i3 = (i & 6) == 0 ? (z92Var.h(lw3Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= z92Var.h(fw3Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= z92Var.f(lq3Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= z92Var.f(bbVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= z92Var.h(k82Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= z92Var.h(k82Var2) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= z92Var.h(k82Var3) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= z92Var.h(k82Var4) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= z92Var.h(o82Var) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= z92Var.h(o82Var2) ? 536870912 : 268435456;
        }
        int i4 = i3;
        int i5 = (i2 & 6) == 0 ? i2 | (z92Var.h(null) ? 4 : 2) : i2;
        if (z92Var.N(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 3) == 2) ? false : true)) {
            z92Var.S();
            if ((i & 1) != 0 && !z92Var.x()) {
                z92Var.Q();
            }
            z92Var.q();
            od3 od3Var2 = (od3) z92Var.j(ch3.a);
            ns6 ns6VarA = oh3.a(z92Var);
            if (ns6VarA == null) {
                lw.r("NavHost requires a ViewModelStoreOwner to be provided via LocalViewModelStoreOwner");
                return;
            }
            ms6 ms6VarF = ns6VarA.f();
            lw3Var.getClass();
            wv3 wv3Var = lw3Var.b;
            ms6VarF.getClass();
            wv3Var.getClass();
            qx3 qx3Var2 = wv3Var.s;
            if (wv3Var.o == null) {
                if (!wv3Var.f.isEmpty()) {
                    lw.r("ViewModelStore should be set before setGraph call");
                    return;
                }
                wv3Var.o = as8.a(ms6VarF);
            }
            fw3Var.getClass();
            wv3Var.getClass();
            LinkedHashMap linkedHashMap = wv3Var.t;
            iw3 iw3Var = fw3Var.p;
            uw<pv3> uwVar2 = wv3Var.f;
            if (!uwVar2.isEmpty() && wv3Var.g() == cd3.k) {
                lw.r("You cannot set a new graph on a NavController with entries on the back stack after the NavController has been destroyed. Please ensure that your NavHost has the same lifetime as your NavController.");
                return;
            }
            if (qp2.o(wv3Var.c, fw3Var)) {
                qx3Var = qx3Var2;
                od3Var = od3Var2;
                kw0Var = null;
                int iE = iw3Var.b.e();
                for (int i6 = 0; i6 < iE; i6++) {
                    bw3 bw3Var2 = (bw3) iw3Var.b.f(i6);
                    fw3 fw3Var5 = wv3Var.c;
                    fw3Var5.getClass();
                    int iC = fw3Var5.p.b.c(i6);
                    fw3 fw3Var6 = wv3Var.c;
                    fw3Var6.getClass();
                    ax5 ax5Var = fw3Var6.p.b;
                    if (ax5Var.k) {
                        qp2.M(ax5Var);
                    }
                    int iR = rl3.r(ax5Var.n, iC, ax5Var.l);
                    if (iR >= 0) {
                        Object[] objArr = ax5Var.m;
                        Object obj2 = objArr[iR];
                        objArr[iR] = bw3Var2;
                    }
                }
                for (pv3 pv3Var2 : uwVar2) {
                    int i7 = bw3.o;
                    u65 u65Var = new u65(hn5.Q(hw2.l(pv3Var2.l)));
                    bw3 bw3VarA3 = wv3Var.c;
                    bw3VarA3.getClass();
                    Iterator it2 = u65Var.iterator();
                    while (true) {
                        ListIterator listIterator = ((t65) it2).k;
                        if (listIterator.hasPrevious()) {
                            bw3 bw3Var3 = (bw3) listIterator.previous();
                            if (!qp2.o(bw3Var3, wv3Var.c) || !bw3VarA3.equals(fw3Var)) {
                                if (bw3VarA3 instanceof fw3) {
                                    bw3VarA3 = ((fw3) bw3VarA3).p.a(bw3Var3.l.a);
                                    bw3VarA3.getClass();
                                }
                            }
                        }
                    }
                    pv3Var2.l = bw3VarA3;
                }
            } else {
                fw3 fw3Var7 = wv3Var.c;
                if (fw3Var7 != null) {
                    Iterator it3 = new ArrayList(wv3Var.l.keySet()).iterator();
                    while (it3.hasNext()) {
                        Integer num = (Integer) it3.next();
                        num.getClass();
                        int iIntValue = num.intValue();
                        Iterator it4 = linkedHashMap.values().iterator();
                        while (it4.hasNext()) {
                            ((tv3) it4.next()).d = true;
                            it3 = it3;
                        }
                        Iterator it5 = it3;
                        boolean zO2 = wv3Var.o(iIntValue, null, ur8.a(new ov3((byte) 2)));
                        Iterator it6 = linkedHashMap.values().iterator();
                        while (it6.hasNext()) {
                            ((tv3) it6.next()).d = false;
                            it6 = it6;
                            zO2 = zO2;
                        }
                        if (zO2) {
                            wv3Var.k(iIntValue, true, false);
                        }
                        it3 = it5;
                    }
                    wv3Var.k(fw3Var7.l.a, true, false);
                }
                wv3Var.c = fw3Var;
                qx3 qx3Var3 = wv3Var.s;
                lw3 lw3Var2 = wv3Var.a;
                cw cwVar = lw3Var2.c;
                Bundle bundle3 = wv3Var.d;
                if (bundle3 != null && bundle3.containsKey("android-support-nav:controller:navigatorState:names")) {
                    ArrayList<String> stringArrayList = bundle3.getStringArrayList("android-support-nav:controller:navigatorState:names");
                    if (stringArrayList == null) {
                        gs7.c("android-support-nav:controller:navigatorState:names");
                        throw null;
                    }
                    Iterator<String> it7 = stringArrayList.iterator();
                    while (it7.hasNext()) {
                        Iterator<String> it8 = it7;
                        String next = it7.next();
                        qx3Var3.b(next);
                        if (bundle3.containsKey(next)) {
                            et2.y(next, bundle3);
                        }
                        it7 = it8;
                    }
                }
                Bundle[] bundleArr = wv3Var.e;
                if (bundleArr != null) {
                    int length = bundleArr.length;
                    int i8 = 0;
                    while (i8 < length) {
                        int i9 = i8;
                        Bundle bundle4 = bundleArr[i9];
                        bundle4.getClass();
                        int i10 = length;
                        bundle4.setClassLoader(sv3.class.getClassLoader());
                        String strA = et2.A("nav-entry-state:id", bundle4);
                        int iU = et2.u("nav-entry-state:destination-id", bundle4);
                        Bundle bundle5 = bundle4.getBundle("nav-entry-state:args");
                        if (bundle5 == null) {
                            gs7.c("nav-entry-state:args");
                            throw null;
                        }
                        Bundle bundle6 = bundle4.getBundle("nav-entry-state:saved-state");
                        if (bundle6 == null) {
                            gs7.c("nav-entry-state:saved-state");
                            throw null;
                        }
                        bw3 bw3VarC = wv3Var.c(iU, null);
                        if (bw3VarC == null) {
                            int i11 = bw3.o;
                            bv1.x("Restoring the Navigation back stack failed: destination ", hw2.k(cwVar, iU), " cannot be found from the current destination ", wv3Var.f());
                            return;
                        }
                        cd3 cd3VarG = wv3Var.g();
                        ln3 ln3Var = wv3Var.o;
                        cwVar.getClass();
                        cd3VarG.getClass();
                        Context context = cwVar.a;
                        bundle5.setClassLoader(context != null ? context.getClassLoader() : null);
                        pv3 pv3Var3 = new pv3(cwVar, bw3VarC, bundle5, cd3VarG, ln3Var, strA, bundle6);
                        px3 px3VarB = qx3Var3.b(bw3VarC.k);
                        Object tv3Var = linkedHashMap.get(px3VarB);
                        if (tv3Var == null) {
                            tv3Var = new tv3(lw3Var2, px3VarB);
                            linkedHashMap.put(px3VarB, tv3Var);
                        }
                        uwVar2.addLast(pv3Var3);
                        ((tv3) tv3Var).a(pv3Var3);
                        fw3 fw3Var8 = pv3Var3.l.m;
                        if (fw3Var8 != null) {
                            wv3Var.i(pv3Var3, wv3Var.e(fw3Var8.l.a));
                        }
                        i8 = i9 + 1;
                        length = i10;
                    }
                    wv3Var.b.a();
                    wv3Var.e = null;
                }
                Collection collectionValues = il3.Y(qx3Var3.a).values();
                ArrayList<px3> arrayList3 = new ArrayList();
                for (Object obj3 : collectionValues) {
                    if (!((px3) obj3).b) {
                        arrayList3.add(obj3);
                    }
                }
                for (px3 px3Var : arrayList3) {
                    Object tv3Var2 = linkedHashMap.get(px3Var);
                    if (tv3Var2 == null) {
                        px3Var.getClass();
                        tv3Var2 = new tv3(lw3Var2, px3Var);
                        linkedHashMap.put(px3Var, tv3Var2);
                    }
                    px3Var.getClass();
                    px3Var.a = (tv3) tv3Var2;
                    px3Var.b = true;
                }
                if (wv3Var.c == null || !uwVar2.isEmpty()) {
                    qx3Var = qx3Var2;
                    od3Var = od3Var2;
                    kw0Var = null;
                    wv3Var.b();
                } else {
                    Activity activity = lw3Var2.d;
                    if (lw3Var2.e || activity == null) {
                        qx3Var = qx3Var2;
                        od3Var = od3Var2;
                        fw3 fw3Var9 = wv3Var.c;
                        fw3Var9.getClass();
                        kw0Var = null;
                        wv3Var.j(fw3Var9, null, null);
                    } else {
                        Intent intent = activity.getIntent();
                        Context context2 = lw3Var2.a;
                        wv3 wv3Var2 = lw3Var2.b;
                        if (intent == null) {
                            qx3Var = qx3Var2;
                            od3Var = od3Var2;
                        } else {
                            Bundle extras = intent.getExtras();
                            if (extras == null || !extras.containsKey("android-support-nav:controller:deepLinkIds")) {
                                context2 = context2;
                            } else {
                                if (intent.hasExtra("android.intent.extra.REFERRER") || intent.hasExtra("android.intent.extra.REFERRER_NAME")) {
                                    context2 = context2;
                                    zO = false;
                                } else {
                                    String callingPackage = activity.getCallingPackage();
                                    if (callingPackage == null) {
                                        Uri referrer = activity.getReferrer();
                                        if (referrer != null) {
                                            callingPackage = referrer.getAuthority();
                                        } else {
                                            callingPackage = null;
                                        }
                                    }
                                    zO = qp2.o(callingPackage, context2.getPackageName());
                                }
                                z2 = zO;
                                if (z2) {
                                    try {
                                        intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
                                        z2 = z2;
                                    } catch (Exception e) {
                                        Log.e("NavController", "handleDeepLink() could not extract deepLink from " + intent, e);
                                        intArray = null;
                                    }
                                    if (z2) {
                                        parcelableArrayList = extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
                                    } else {
                                        parcelableArrayList = null;
                                    }
                                    bundleB = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
                                    if (z2) {
                                        bundle = extras.getBundle("android-support-nav:controller:deepLinkExtras");
                                    } else {
                                        bundle = null;
                                    }
                                    if (bundle != null) {
                                        bundleB.putAll(bundle);
                                    }
                                    if (intArray != null || intArray.length == 0) {
                                        fw3 fw3VarH = wv3Var2.h();
                                        od3Var = od3Var2;
                                        aw3VarE = fw3VarH.e(new kr(intent.getData(), intent.getAction(), intent.getType(), (byte) 12), fw3VarH);
                                        if (aw3VarE != null) {
                                            bw3 bw3Var4 = aw3VarE.k;
                                            uwVar = new uw();
                                            bw3Var = bw3Var4;
                                            while (true) {
                                                ew3 ew3Var = bw3Var.l;
                                                fw3Var2 = bw3Var.m;
                                                qx3Var = qx3Var2;
                                                if (fw3Var2 != null || fw3Var2.p.c != ew3Var.a) {
                                                    uwVar.addFirst(bw3Var);
                                                }
                                                if (!qp2.o(fw3Var2, null) || fw3Var2 == null) {
                                                    break;
                                                }
                                                bw3Var = fw3Var2;
                                                qx3Var2 = qx3Var;
                                            }
                                            List listJ1 = is0.j1(uwVar);
                                            arrayList = new ArrayList(js0.p0(listJ1, 10));
                                            it = listJ1.iterator();
                                            while (it.hasNext()) {
                                                arrayList.add(Integer.valueOf(((bw3) it.next()).l.a));
                                            }
                                            int[] iArrI1 = is0.i1(arrayList);
                                            bundleA = bw3Var4.a(aw3VarE.l);
                                            if (bundleA != null) {
                                                bundleB.putAll(bundleA);
                                            }
                                            iArr = iArrI1;
                                            arrayList2 = null;
                                        }
                                        if (iArr == null && iArr.length != 0) {
                                            wv3Var2.getClass();
                                            fw3 fw3Var10 = wv3Var2.c;
                                            int length2 = iArr.length;
                                            int i12 = 0;
                                            while (true) {
                                                if (i12 >= length2) {
                                                    strK = null;
                                                    break;
                                                }
                                                int i13 = iArr[i12];
                                                if (i12 == 0) {
                                                    fw3 fw3Var11 = wv3Var2.c;
                                                    fw3Var11.getClass();
                                                    bw3VarA2 = fw3Var11.l.a == i13 ? wv3Var2.c : null;
                                                } else {
                                                    fw3Var10.getClass();
                                                    bw3VarA2 = fw3Var10.p.a(i13);
                                                }
                                                if (bw3VarA2 == null) {
                                                    int i14 = bw3.o;
                                                    strK = hw2.k(wv3Var2.a.c, i13);
                                                    break;
                                                }
                                                if (i12 != iArr.length - 1 && (bw3VarA2 instanceof fw3)) {
                                                    while (true) {
                                                        fw3Var4 = (fw3) bw3VarA2;
                                                        fw3Var4.getClass();
                                                        iw3 iw3Var2 = fw3Var4.p;
                                                        if (!(iw3Var2.a(iw3Var2.c) instanceof fw3)) {
                                                            break;
                                                        } else {
                                                            bw3VarA2 = iw3Var2.a(iw3Var2.c);
                                                        }
                                                    }
                                                    fw3Var10 = fw3Var4;
                                                }
                                                i12++;
                                            }
                                            if (strK != null) {
                                                cq8.a("Could not find destination " + strK + " in the navigation graph, ignoring the deep link from " + intent);
                                            } else {
                                                bundleB.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
                                                int length3 = iArr.length;
                                                Bundle[] bundleArr2 = new Bundle[length3];
                                                for (int i15 = 0; i15 < length3; i15++) {
                                                    Bundle bundleB2 = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
                                                    bundleB2.putAll(bundleB);
                                                    if (arrayList2 != null && (bundle2 = (Bundle) arrayList2.get(i15)) != null) {
                                                        bundleB2.putAll(bundle2);
                                                    }
                                                    bundleArr2[i15] = bundleB2;
                                                }
                                                int flags = intent.getFlags();
                                                int i16 = flags & 268435456;
                                                if (i16 != 0 && (flags & 32768) == 0) {
                                                    intent.addFlags(32768);
                                                    q56 q56VarC = q56.c(context2);
                                                    q56VarC.a(intent);
                                                    q56VarC.e();
                                                    activity.finish();
                                                    activity.overridePendingTransition(0, 0);
                                                } else if (i16 != 0) {
                                                    if (!wv3Var2.f.isEmpty()) {
                                                        fw3 fw3Var12 = wv3Var2.c;
                                                        fw3Var12.getClass();
                                                        wv3Var2.k(fw3Var12.l.a, true, false);
                                                    }
                                                    int i17 = 0;
                                                    while (i17 < iArr.length) {
                                                        int i18 = iArr[i17];
                                                        int i19 = i17 + 1;
                                                        Bundle bundle7 = bundleArr2[i17];
                                                        bw3 bw3VarC2 = wv3Var2.c(i18, null);
                                                        if (bw3VarC2 == null) {
                                                            int i20 = bw3.o;
                                                            bv1.x("Deep Linking failed: destination ", hw2.k(cwVar, i18), " cannot be found from the current destination ", wv3Var2.f());
                                                            return;
                                                        } else {
                                                            wv3Var2.j(bw3VarC2, bundle7, ur8.a(new gl1(bw3VarC2, lw3Var2, (byte) 11)));
                                                            i17 = i19;
                                                        }
                                                    }
                                                    lw3Var2.e = true;
                                                } else {
                                                    fw3 fw3Var13 = wv3Var2.c;
                                                    int length4 = iArr.length;
                                                    for (int i21 = 0; i21 < length4; i21++) {
                                                        int i22 = iArr[i21];
                                                        Bundle bundle8 = bundleArr2[i21];
                                                        if (i21 == 0) {
                                                            bw3VarA = wv3Var2.c;
                                                        } else {
                                                            fw3Var13.getClass();
                                                            bw3VarA = fw3Var13.p.a(i22);
                                                        }
                                                        if (bw3VarA == null) {
                                                            int i23 = bw3.o;
                                                            throw new IllegalStateException("Deep Linking failed: destination " + hw2.k(cwVar, i22) + " cannot be found in graph " + fw3Var13);
                                                        }
                                                        if (i21 == iArr.length - 1) {
                                                            xw3 xw3Var = new xw3();
                                                            fw3 fw3Var14 = wv3Var2.c;
                                                            fw3Var14.getClass();
                                                            xw3.d(xw3Var, fw3Var14.l.a);
                                                            xw3Var.b();
                                                            xw3Var.c();
                                                            wv3Var2.j(bw3VarA, bundle8, xw3Var.a());
                                                        } else if (bw3VarA instanceof fw3) {
                                                            while (true) {
                                                                fw3Var3 = (fw3) bw3VarA;
                                                                fw3Var3.getClass();
                                                                iw3 iw3Var3 = fw3Var3.p;
                                                                if (!(iw3Var3.a(iw3Var3.c) instanceof fw3)) {
                                                                    break;
                                                                } else {
                                                                    bw3VarA = iw3Var3.a(iw3Var3.c);
                                                                }
                                                            }
                                                            fw3Var13 = fw3Var3;
                                                        }
                                                    }
                                                    lw3Var2.e = true;
                                                }
                                                kw0Var = null;
                                            }
                                        }
                                    } else {
                                        od3Var = od3Var2;
                                    }
                                    qx3Var = qx3Var2;
                                    iArr = intArray;
                                    arrayList2 = parcelableArrayList;
                                    if (iArr == null) {
                                    }
                                }
                                intArray = null;
                                if (z2) {
                                    parcelableArrayList = extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
                                } else {
                                    parcelableArrayList = null;
                                }
                                bundleB = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
                                if (z2) {
                                    bundle = extras.getBundle("android-support-nav:controller:deepLinkExtras");
                                } else {
                                    bundle = null;
                                }
                                if (bundle != null) {
                                    bundleB.putAll(bundle);
                                }
                                if (intArray != null) {
                                    fw3 fw3VarH2 = wv3Var2.h();
                                    od3Var = od3Var2;
                                    aw3VarE = fw3VarH2.e(new kr(intent.getData(), intent.getAction(), intent.getType(), (byte) 12), fw3VarH2);
                                    if (aw3VarE != null) {
                                        bw3 bw3Var5 = aw3VarE.k;
                                        uwVar = new uw();
                                        bw3Var = bw3Var5;
                                        while (true) {
                                            ew3 ew3Var2 = bw3Var.l;
                                            fw3Var2 = bw3Var.m;
                                            qx3Var = qx3Var2;
                                            if (fw3Var2 != null) {
                                                uwVar.addFirst(bw3Var);
                                            } else {
                                                uwVar.addFirst(bw3Var);
                                            }
                                            if (!qp2.o(fw3Var2, null)) {
                                                break;
                                            }
                                            bw3Var = fw3Var2;
                                            qx3Var2 = qx3Var;
                                        }
                                        List listJ2 = is0.j1(uwVar);
                                        arrayList = new ArrayList(js0.p0(listJ2, 10));
                                        it = listJ2.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(Integer.valueOf(((bw3) it.next()).l.a));
                                        }
                                        int[] iArrI2 = is0.i1(arrayList);
                                        bundleA = bw3Var5.a(aw3VarE.l);
                                        if (bundleA != null) {
                                            bundleB.putAll(bundleA);
                                        }
                                        iArr = iArrI2;
                                        arrayList2 = null;
                                    } else {
                                        qx3Var = qx3Var2;
                                        iArr = intArray;
                                        arrayList2 = parcelableArrayList;
                                    }
                                } else {
                                    fw3 fw3VarH3 = wv3Var2.h();
                                    od3Var = od3Var2;
                                    aw3VarE = fw3VarH3.e(new kr(intent.getData(), intent.getAction(), intent.getType(), (byte) 12), fw3VarH3);
                                    if (aw3VarE != null) {
                                        bw3 bw3Var6 = aw3VarE.k;
                                        uwVar = new uw();
                                        bw3Var = bw3Var6;
                                        while (true) {
                                            ew3 ew3Var3 = bw3Var.l;
                                            fw3Var2 = bw3Var.m;
                                            qx3Var = qx3Var2;
                                            if (fw3Var2 != null) {
                                                uwVar.addFirst(bw3Var);
                                            } else {
                                                uwVar.addFirst(bw3Var);
                                            }
                                            if (!qp2.o(fw3Var2, null)) {
                                                break;
                                                break;
                                            } else {
                                                bw3Var = fw3Var2;
                                                qx3Var2 = qx3Var;
                                            }
                                        }
                                        List listJ3 = is0.j1(uwVar);
                                        arrayList = new ArrayList(js0.p0(listJ3, 10));
                                        it = listJ3.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(Integer.valueOf(((bw3) it.next()).l.a));
                                        }
                                        int[] iArrI3 = is0.i1(arrayList);
                                        bundleA = bw3Var6.a(aw3VarE.l);
                                        if (bundleA != null) {
                                            bundleB.putAll(bundleA);
                                        }
                                        iArr = iArrI3;
                                        arrayList2 = null;
                                    } else {
                                        qx3Var = qx3Var2;
                                        iArr = intArray;
                                        arrayList2 = parcelableArrayList;
                                    }
                                }
                                if (iArr == null) {
                                }
                            }
                            if (z2) {
                                intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
                                z2 = z2;
                                if (z2) {
                                    parcelableArrayList = extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
                                } else {
                                    parcelableArrayList = null;
                                }
                                bundleB = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
                                if (z2) {
                                    bundle = extras.getBundle("android-support-nav:controller:deepLinkExtras");
                                } else {
                                    bundle = null;
                                }
                                if (bundle != null) {
                                    bundleB.putAll(bundle);
                                }
                                if (intArray != null) {
                                    fw3 fw3VarH4 = wv3Var2.h();
                                    od3Var = od3Var2;
                                    aw3VarE = fw3VarH4.e(new kr(intent.getData(), intent.getAction(), intent.getType(), (byte) 12), fw3VarH4);
                                    if (aw3VarE != null) {
                                        bw3 bw3Var7 = aw3VarE.k;
                                        uwVar = new uw();
                                        bw3Var = bw3Var7;
                                        while (true) {
                                            ew3 ew3Var4 = bw3Var.l;
                                            fw3Var2 = bw3Var.m;
                                            qx3Var = qx3Var2;
                                            if (fw3Var2 != null) {
                                                uwVar.addFirst(bw3Var);
                                            } else {
                                                uwVar.addFirst(bw3Var);
                                            }
                                            if (!qp2.o(fw3Var2, null)) {
                                                break;
                                                break;
                                            } else {
                                                bw3Var = fw3Var2;
                                                qx3Var2 = qx3Var;
                                            }
                                        }
                                        List listJ4 = is0.j1(uwVar);
                                        arrayList = new ArrayList(js0.p0(listJ4, 10));
                                        it = listJ4.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(Integer.valueOf(((bw3) it.next()).l.a));
                                        }
                                        int[] iArrI4 = is0.i1(arrayList);
                                        bundleA = bw3Var7.a(aw3VarE.l);
                                        if (bundleA != null) {
                                            bundleB.putAll(bundleA);
                                        }
                                        iArr = iArrI4;
                                        arrayList2 = null;
                                    } else {
                                        qx3Var = qx3Var2;
                                        iArr = intArray;
                                        arrayList2 = parcelableArrayList;
                                    }
                                } else {
                                    fw3 fw3VarH5 = wv3Var2.h();
                                    od3Var = od3Var2;
                                    aw3VarE = fw3VarH5.e(new kr(intent.getData(), intent.getAction(), intent.getType(), (byte) 12), fw3VarH5);
                                    if (aw3VarE != null) {
                                        bw3 bw3Var8 = aw3VarE.k;
                                        uwVar = new uw();
                                        bw3Var = bw3Var8;
                                        while (true) {
                                            ew3 ew3Var5 = bw3Var.l;
                                            fw3Var2 = bw3Var.m;
                                            qx3Var = qx3Var2;
                                            if (fw3Var2 != null) {
                                                uwVar.addFirst(bw3Var);
                                            } else {
                                                uwVar.addFirst(bw3Var);
                                            }
                                            if (!qp2.o(fw3Var2, null)) {
                                                break;
                                                break;
                                            } else {
                                                bw3Var = fw3Var2;
                                                qx3Var2 = qx3Var;
                                            }
                                        }
                                        List listJ5 = is0.j1(uwVar);
                                        arrayList = new ArrayList(js0.p0(listJ5, 10));
                                        it = listJ5.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(Integer.valueOf(((bw3) it.next()).l.a));
                                        }
                                        int[] iArrI5 = is0.i1(arrayList);
                                        bundleA = bw3Var8.a(aw3VarE.l);
                                        if (bundleA != null) {
                                            bundleB.putAll(bundleA);
                                        }
                                        iArr = iArrI5;
                                        arrayList2 = null;
                                    } else {
                                        qx3Var = qx3Var2;
                                        iArr = intArray;
                                        arrayList2 = parcelableArrayList;
                                    }
                                }
                                if (iArr == null) {
                                }
                            }
                            intArray = null;
                            if (z2) {
                                parcelableArrayList = extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
                            } else {
                                parcelableArrayList = null;
                            }
                            bundleB = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
                            if (z2) {
                                bundle = extras.getBundle("android-support-nav:controller:deepLinkExtras");
                            } else {
                                bundle = null;
                            }
                            if (bundle != null) {
                                bundleB.putAll(bundle);
                            }
                            if (intArray != null) {
                                fw3 fw3VarH6 = wv3Var2.h();
                                od3Var = od3Var2;
                                aw3VarE = fw3VarH6.e(new kr(intent.getData(), intent.getAction(), intent.getType(), (byte) 12), fw3VarH6);
                                if (aw3VarE != null) {
                                    bw3 bw3Var9 = aw3VarE.k;
                                    uwVar = new uw();
                                    bw3Var = bw3Var9;
                                    while (true) {
                                        ew3 ew3Var6 = bw3Var.l;
                                        fw3Var2 = bw3Var.m;
                                        qx3Var = qx3Var2;
                                        if (fw3Var2 != null) {
                                            uwVar.addFirst(bw3Var);
                                        } else {
                                            uwVar.addFirst(bw3Var);
                                        }
                                        if (!qp2.o(fw3Var2, null)) {
                                            break;
                                            break;
                                        } else {
                                            bw3Var = fw3Var2;
                                            qx3Var2 = qx3Var;
                                        }
                                    }
                                    List listJ6 = is0.j1(uwVar);
                                    arrayList = new ArrayList(js0.p0(listJ6, 10));
                                    it = listJ6.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(Integer.valueOf(((bw3) it.next()).l.a));
                                    }
                                    int[] iArrI6 = is0.i1(arrayList);
                                    bundleA = bw3Var9.a(aw3VarE.l);
                                    if (bundleA != null) {
                                        bundleB.putAll(bundleA);
                                    }
                                    iArr = iArrI6;
                                    arrayList2 = null;
                                } else {
                                    qx3Var = qx3Var2;
                                    iArr = intArray;
                                    arrayList2 = parcelableArrayList;
                                }
                            } else {
                                fw3 fw3VarH7 = wv3Var2.h();
                                od3Var = od3Var2;
                                aw3VarE = fw3VarH7.e(new kr(intent.getData(), intent.getAction(), intent.getType(), (byte) 12), fw3VarH7);
                                if (aw3VarE != null) {
                                    bw3 bw3Var10 = aw3VarE.k;
                                    uwVar = new uw();
                                    bw3Var = bw3Var10;
                                    while (true) {
                                        ew3 ew3Var7 = bw3Var.l;
                                        fw3Var2 = bw3Var.m;
                                        qx3Var = qx3Var2;
                                        if (fw3Var2 != null) {
                                            uwVar.addFirst(bw3Var);
                                        } else {
                                            uwVar.addFirst(bw3Var);
                                        }
                                        if (!qp2.o(fw3Var2, null)) {
                                            break;
                                            break;
                                        } else {
                                            bw3Var = fw3Var2;
                                            qx3Var2 = qx3Var;
                                        }
                                    }
                                    List listJ7 = is0.j1(uwVar);
                                    arrayList = new ArrayList(js0.p0(listJ7, 10));
                                    it = listJ7.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(Integer.valueOf(((bw3) it.next()).l.a));
                                    }
                                    int[] iArrI7 = is0.i1(arrayList);
                                    bundleA = bw3Var10.a(aw3VarE.l);
                                    if (bundleA != null) {
                                        bundleB.putAll(bundleA);
                                    }
                                    iArr = iArrI7;
                                    arrayList2 = null;
                                } else {
                                    qx3Var = qx3Var2;
                                    iArr = intArray;
                                    arrayList2 = parcelableArrayList;
                                }
                            }
                            if (iArr == null) {
                            }
                        }
                        fw3 fw3Var15 = wv3Var.c;
                        fw3Var15.getClass();
                        kw0Var = null;
                        wv3Var.j(fw3Var15, null, null);
                    }
                }
            }
            qx3 qx3Var4 = qx3Var;
            px3 px3VarB2 = qx3Var4.b("composable");
            final kw0 kw0Var3 = px3VarB2 instanceof kw0 ? (kw0) px3VarB2 : kw0Var;
            if (kw0Var3 == null) {
                s05 s05VarR = z92Var.r();
                if (s05VarR != null) {
                    final byte b2 = 0;
                    s05VarR.d = new o82() { // from class: com.aibrowser.runtime.qw3
                        @Override // com.aibrowser.runtime.o82
                        public final Object invoke(Object obj4, Object obj5) {
                            byte b3 = b2;
                            nm6 nm6Var = nm6.a;
                            int i24 = i2;
                            int i25 = i;
                            switch (b3) {
                                case 0:
                                    ((Integer) obj5).getClass();
                                    int iZ = hw2.z(i25 | 1);
                                    int iZ2 = hw2.z(i24);
                                    ip2.a(lw3Var, fw3Var, lq3Var, bbVar, k82Var, k82Var2, k82Var3, k82Var4, o82Var, o82Var2, (z92) obj4, iZ, iZ2);
                                    break;
                                case 1:
                                    ((Integer) obj5).getClass();
                                    int iZ3 = hw2.z(i25 | 1);
                                    int iZ4 = hw2.z(i24);
                                    ip2.a(lw3Var, fw3Var, lq3Var, bbVar, k82Var, k82Var2, k82Var3, k82Var4, o82Var, o82Var2, (z92) obj4, iZ3, iZ4);
                                    break;
                                default:
                                    ((Integer) obj5).getClass();
                                    int iZ5 = hw2.z(i25 | 1);
                                    int iZ6 = hw2.z(i24);
                                    ip2.a(lw3Var, fw3Var, lq3Var, bbVar, k82Var, k82Var2, k82Var3, k82Var4, o82Var, o82Var2, (z92) obj4, iZ5, iZ6);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    return;
                }
                return;
            }
            ku3 ku3VarK = fo2.k(kw0Var3.b().e, z92Var);
            mw3 mw3VarA = tr8.a(kw0Var3, ((List) ku3VarK.getValue()).size() > 1, z92Var);
            qx3 qx3Var5 = qx3Var4;
            final boolean zG = mw3VarA.g();
            float fH = mw3VarA.h();
            final int i24 = mw3VarA.i();
            od3 od3Var3 = od3Var;
            boolean zH = z92Var.h(lw3Var) | z92Var.h(od3Var3);
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (zH || objK == wz7Var) {
                objK = new gl1(lw3Var, od3Var3, (byte) 14);
                z92Var.g0(objK);
            }
            rl3.f(od3Var3, (k82) objK, z92Var);
            boolean zH2 = z92Var.h(mw3VarA) | z92Var.f(ku3VarK);
            Object objK2 = z92Var.K();
            if (zH2 || objK2 == wz7Var) {
                objK2 = new m73(mw3VarA, ku3VarK, (byte) 3);
                z92Var.g0(objK2);
            }
            rl3.n((z72) objK2, z92Var);
            final sb5 sb5VarF = hq2.F(z92Var);
            ku3 ku3VarK2 = fo2.k(wv3Var.i, z92Var);
            Object objK3 = z92Var.K();
            if (objK3 == wz7Var) {
                objK3 = zv5.b(new sw3(ku3VarK2, (byte) 0));
                z92Var.g0(objK3);
            }
            final uy5 uy5Var = (uy5) objK3;
            pv3 pv3Var4 = (pv3) is0.O0((List) uy5Var.getValue());
            Object objK4 = z92Var.K();
            if (objK4 == wz7Var) {
                int i25 = t14.a;
                objK4 = new ot3(6);
                z92Var.g0(objK4);
            }
            ot3 ot3Var2 = (ot3) objK4;
            if (pv3Var4 != null) {
                z92Var.W(-1407334051);
                boolean zG2 = ((i4 & 234881024) == 67108864) | z92Var.g(zG) | z92Var.d(i24) | z92Var.h(kw0Var3) | ((((i4 & 3670016) ^ 1572864) > 1048576 && z92Var.f(k82Var3)) || (i4 & 1572864) == 1048576) | ((i4 & 57344) == 16384);
                Object objK5 = z92Var.K();
                if (zG2 || objK5 == wz7Var) {
                    final byte b3 = 0;
                    ot3Var = ot3Var2;
                    c2 = 0;
                    g11Var = null;
                    k82 k82Var5 = new k82() { // from class: com.aibrowser.runtime.nw3
                        @Override // com.aibrowser.runtime.k82
                        public final Object A(Object obj4) {
                            byte b4 = b3;
                            k82 k82Var6 = k82Var;
                            k82 k82Var7 = k82Var3;
                            kw0 kw0Var4 = kw0Var3;
                            int i26 = i24;
                            o82 o82Var3 = o82Var;
                            boolean z3 = zG;
                            rl rlVar = (rl) obj4;
                            switch (b4) {
                                case 0:
                                    bw3 bw3Var11 = ((pv3) rlVar.c()).l;
                                    bw3Var11.getClass();
                                    jw0 jw0Var = (jw0) bw3Var11;
                                    if (z3) {
                                        int i27 = bw3.o;
                                        for (bw3 bw3Var12 : hw2.l(jw0Var)) {
                                        }
                                        return (pt1) o82Var3.invoke(rlVar, Integer.valueOf(i26));
                                    }
                                    if (((Boolean) kw0Var4.c.getValue()).booleanValue()) {
                                        int i28 = bw3.o;
                                        for (bw3 bw3Var13 : hw2.l(jw0Var)) {
                                        }
                                        return (pt1) k82Var7.A(rlVar);
                                    }
                                    int i29 = bw3.o;
                                    for (bw3 bw3Var14 : hw2.l(jw0Var)) {
                                    }
                                    return (pt1) k82Var6.A(rlVar);
                                default:
                                    bw3 bw3Var15 = ((pv3) rlVar.a()).l;
                                    bw3Var15.getClass();
                                    jw0 jw0Var2 = (jw0) bw3Var15;
                                    if (z3) {
                                        int i30 = bw3.o;
                                        for (bw3 bw3Var16 : hw2.l(jw0Var2)) {
                                        }
                                        return (gw1) o82Var3.invoke(rlVar, Integer.valueOf(i26));
                                    }
                                    if (((Boolean) kw0Var4.c.getValue()).booleanValue()) {
                                        int i31 = bw3.o;
                                        for (bw3 bw3Var17 : hw2.l(jw0Var2)) {
                                        }
                                        return (gw1) k82Var7.A(rlVar);
                                    }
                                    int i32 = bw3.o;
                                    for (bw3 bw3Var18 : hw2.l(jw0Var2)) {
                                    }
                                    return (gw1) k82Var6.A(rlVar);
                            }
                        }
                    };
                    z92Var.g0(k82Var5);
                    objK5 = k82Var5;
                } else {
                    ot3Var = ot3Var2;
                    c2 = 0;
                    g11Var = null;
                }
                k82 k82Var6 = (k82) objK5;
                boolean zG3 = z92Var.g(zG) | z92Var.d(i24) | ((
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x08d1: ARITH (r0v58 'zG3' boolean) = (wrap boolean:0x08c5: ARITH (wrap boolean:0x08ad: ARITH (wrap boolean:0x08a8: ARITH (wrap boolean:0x089e: ARITH (wrap boolean:0x0896: INVOKE (r50v0 'z92Var' com.aibrowser.runtime.z92), (r1v11 'zG' boolean) VIRTUAL call: com.aibrowser.runtime.z92.g(boolean):boolean A[MD:(boolean):boolean (m), WRAPPED] (LINE:311)) | (wrap boolean:0x089a: INVOKE (r50v0 'z92Var' com.aibrowser.runtime.z92), (r3v15 'i24' int) VIRTUAL call: com.aibrowser.runtime.z92.d(int):boolean A[MD:(int):boolean (m), WRAPPED]) A[DONT_WRAP, WRAPPED] (LINE:311)) | (wrap boolean:?: TERNARY null = ((wrap int:0x08a1: ARITH (r21v0 int) & (1879048192 int) A[WRAPPED]) == (r15v6 'c2' char)) ? true : false) A[DONT_WRAP, WRAPPED] (LINE:311)) | (wrap boolean:0x08a9: INVOKE (r50v0 'z92Var' com.aibrowser.runtime.z92), (r4v10 'kw0Var3' com.aibrowser.runtime.kw0) VIRTUAL call: com.aibrowser.runtime.z92.h(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED]) A[DONT_WRAP, WRAPPED]) | (wrap boolean:?: TERNARY null = ((((wrap int:0x08b2: ARITH (wrap int:0x08b0: ARITH (r21v0 int) & (29360128 int) A[WRAPPED]) ^ (12582912 int) A[WRAPPED]) > (8388608 int) && (wrap boolean:0x08b8: INVOKE (r50v0 'z92Var' com.aibrowser.runtime.z92), (r47v0 'k82Var4' com.aibrowser.runtime.k82) VIRTUAL call: com.aibrowser.runtime.z92.f(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED]) == true) || (wrap int:0x08be: ARITH (r21v0 int) & (12582912 int) A[WRAPPED]) == (8388608 int))) ? true : false) A[DONT_WRAP, WRAPPED]) | (wrap boolean:?: TERNARY null = ((wrap int:0x08c8: ARITH (r21v0 int) & (458752 int) A[WRAPPED]) == (131072 int)) ? true : false) A[DECLARE_VAR] in method: com.aibrowser.runtime.ip2.a(com.aibrowser.runtime.lw3, com.aibrowser.runtime.fw3, com.aibrowser.runtime.lq3, com.aibrowser.runtime.bb, com.aibrowser.runtime.k82, com.aibrowser.runtime.k82, com.aibrowser.runtime.k82, com.aibrowser.runtime.k82, com.aibrowser.runtime.o82, com.aibrowser.runtime.o82, com.aibrowser.runtime.z92, int, int):void, file: classes.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:285)
                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:151)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:174)
                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:636)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                    	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:311)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r21v0 int
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 2856
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.ip2.a(com.aibrowser.runtime.lw3, com.aibrowser.runtime.fw3, com.aibrowser.runtime.lq3, com.aibrowser.runtime.bb, com.aibrowser.runtime.k82, com.aibrowser.runtime.k82, com.aibrowser.runtime.k82, com.aibrowser.runtime.k82, com.aibrowser.runtime.o82, com.aibrowser.runtime.o82, com.aibrowser.runtime.z92, int, int):void");
            }

            public static final void b(final lw3 lw3Var, final Object obj, final lq3 lq3Var, bb bbVar, Map map, final k82 k82Var, final k82 k82Var2, final k82 k82Var3, final k82 k82Var4, o82 o82Var, o82 o82Var2, final k82 k82Var5, z92 z92Var, final int i) {
                final bb bbVar2;
                final Map map2;
                final o82 o82Var3;
                final o82 o82Var4;
                bb bbVar3;
                Map map3;
                o82 o82Var5;
                o82 o82Var6;
                z92Var.X(381757939);
                int i2 = i | (z92Var.h(lw3Var) ? 4 : 2) | (z92Var.f(lq3Var) ? 256 : 128) | 224256;
                int i3 = (z92Var.h(k82Var5) ? (char) 2048 : (char) 1024) | 438;
                if (z92Var.N(i2 & 1, ((306783379 & i2) == 306783378 && (i3 & 1171) == 1170) ? false : true)) {
                    z92Var.S();
                    if ((i & 1) == 0 || z92Var.x()) {
                        bbVar3 = lr0.l;
                        map3 = mq1.k;
                        o82Var5 = em7.a;
                        o82Var6 = em7.b;
                    } else {
                        z92Var.Q();
                        bbVar3 = bbVar;
                        map3 = map;
                        o82Var6 = o82Var2;
                        o82Var5 = o82Var;
                    }
                    z92Var.q();
                    boolean zF = z92Var.f(null) | z92Var.f(obj) | ((i3 & 7168) == 2048);
                    Object objK = z92Var.K();
                    if (zF || objK == dx0.a) {
                        gw3 gw3Var = new gw3(lw3Var.b.s, obj, map3);
                        k82Var5.A(gw3Var);
                        objK = gw3Var.c();
                        z92Var.g0(objK);
                    }
                    bb bbVar4 = bbVar3;
                    a(lw3Var, (fw3) objK, lq3Var, bbVar4, k82Var, k82Var2, k82Var3, k82Var4, o82Var5, o82Var6, z92Var, (i2 & 8078) | 920346624, 6);
                    bbVar2 = bbVar4;
                    o82Var3 = o82Var5;
                    o82Var4 = o82Var6;
                    map2 = map3;
                } else {
                    z92Var.Q();
                    bbVar2 = bbVar;
                    map2 = map;
                    o82Var3 = o82Var;
                    o82Var4 = o82Var2;
                }
                s05 s05VarR = z92Var.r();
                if (s05VarR != null) {
                    s05VarR.d = new o82(obj, lq3Var, bbVar2, map2, k82Var, k82Var2, k82Var3, k82Var4, o82Var3, o82Var4, k82Var5, i) { // from class: com.aibrowser.runtime.pw3
                        public final /* synthetic */ Object l;
                        public final /* synthetic */ lq3 m;
                        public final /* synthetic */ bb n;
                        public final /* synthetic */ Map o;
                        public final /* synthetic */ k82 p;
                        public final /* synthetic */ k82 q;
                        public final /* synthetic */ k82 r;
                        public final /* synthetic */ k82 s;
                        public final /* synthetic */ o82 t;
                        public final /* synthetic */ o82 u;
                        public final /* synthetic */ k82 v;

                        @Override // com.aibrowser.runtime.o82
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            int iZ = hw2.z(920125489);
                            ip2.b(this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, (z92) obj2, iZ);
                            return nm6.a;
                        }
                    };
                }
            }

            public static final void c(lq3 lq3Var, mv0 mv0Var, z92 z92Var, int i) {
                z92Var.X(-1854833411);
                int i2 = (z92Var.f(lq3Var) ? 4 : 2) | i;
                if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
                    Object objK = z92Var.K();
                    if (objK == dx0.a) {
                        objK = f70.e;
                        z92Var.g0(objK);
                    }
                    am3 am3Var = (am3) objK;
                    int iHashCode = Long.hashCode(z92Var.T);
                    zl4 zl4VarL = z92Var.l();
                    lq3 lq3VarD0 = he.d0(z92Var, lq3Var);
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
                    mv0Var.invoke(z92Var, 6);
                    z92Var.p(true);
                } else {
                    z92Var.Q();
                }
                s05 s05VarR = z92Var.r();
                if (s05VarR != null) {
                    s05VarR.d = new k70((byte) 12, i, lq3Var, mv0Var);
                }
            }

            public static final void d(y93 y93Var, Object obj, int i, Object obj2, z92 z92Var, int i2) {
                z92Var.X(1439843069);
                int i3 = (z92Var.f(y93Var) ? 4 : 2) | i2 | (z92Var.f(obj) ? 32 : 16) | (z92Var.d(i) ? 256 : 128) | (z92Var.f(obj2) ? 2048 : 1024);
                if (z92Var.N(i3 & 1, (i3 & 1171) != 1170)) {
                    ((rb5) obj).f(obj2, ds3.e0(980966366, new kv0(i, y93Var, obj2), z92Var), z92Var, 48);
                } else {
                    z92Var.Q();
                }
                s05 s05VarR = z92Var.r();
                if (s05VarR != null) {
                    s05VarR.d = new l70(y93Var, obj, i, obj2, i2);
                }
            }

            public static final int e(int i, nu3 nu3Var) {
                int i2 = nu3Var.m - 1;
                int i3 = 0;
                while (i3 < i2) {
                    int i4 = ((i2 - i3) / 2) + i3;
                    Object[] objArr = nu3Var.k;
                    int i5 = ((hp2) objArr[i4]).a;
                    if (i5 != i) {
                        if (i5 < i) {
                            i3 = i4 + 1;
                            if (i < ((hp2) objArr[i3]).a) {
                            }
                        } else {
                            i2 = i4 - 1;
                        }
                    }
                    return i4;
                }
                return i3;
            }

            public static void f(Handler handler) {
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper != handler.getLooper()) {
                    lw.r(ps4.m("Must be called on ", handler.getLooper().getThread().getName(), " thread, but got ", looperMyLooper != null ? looperMyLooper.getThread().getName() : "null current looper", "."));
                }
            }

            public static void g(String str) {
                if (TextUtils.isEmpty(str)) {
                    lw.n("Given String is empty or null");
                }
            }

            public static void h(String str, String str2) {
                if (TextUtils.isEmpty(str)) {
                    lw.n(str2);
                }
            }

            public static void i(Object obj) {
                if (obj != null) {
                    return;
                }
                zu3.f("null reference");
            }

            public static void j(String str, Object obj) {
                if (obj != null) {
                    return;
                }
                zu3.f(str);
            }

            public static final void k(int i) {
                if (i >= 1) {
                    return;
                }
                lw.e(ps4.h(i, "Expected positive parallelism level, but got "));
            }

            public static void l(String str, boolean z) {
                if (z) {
                    return;
                }
                lw.r(str);
            }

            public static final void m(zm1 zm1Var, long j, float f, float f2) {
                float f3 = f / 2.0f;
                float fIntBitsToFloat = (Float.intBitsToFloat((int) (zm1Var.h() >> 32)) - f3) - f2;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (zm1Var.h() & 4294967295L)) / 2.0f;
                zm1.g0(zm1Var, j, f3, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), 120);
            }

            public static final boolean n(long j, long j2) {
                return j == j2;
            }

            public static final ie5 o(int i, ArrayList arrayList) {
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    if (((ie5) arrayList.get(i2)).a() == i) {
                        return (ie5) arrayList.get(i2);
                    }
                }
                return null;
            }

            public static final String p(Object obj) {
                return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
            }

            public static final tj q(u21 u21Var) {
                tj tjVar = (tj) u21Var.b0(hq3.o);
                if (tjVar != null) {
                    return tjVar;
                }
                lw.r("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
                return null;
            }

            public static final ja5 r(vl3 vl3Var) {
                Object objJ = vl3Var.J();
                if (objJ instanceof ja5) {
                    return (ja5) objJ;
                }
                return null;
            }

            public static final String s(int i, z92 z92Var) {
                z92Var.j(ie.a);
                return ((Context) z92Var.j(ie.b)).getResources().getString(i);
            }

            public static final pb6 t(hm5 hm5Var) {
                k82 k82Var;
                ArrayList arrayList = new ArrayList();
                Object objG = hm5Var.k.g(gm5.a);
                if (objG == null) {
                    objG = null;
                }
                q2 q2Var = (q2) objG;
                if (q2Var == null || (k82Var = (k82) q2Var.b) == null || !((Boolean) k82Var.A(arrayList)).booleanValue()) {
                    return null;
                }
                return (pb6) arrayList.get(0);
            }

            public static final float u(ja5 ja5Var) {
                if (ja5Var != null) {
                    return ja5Var.a;
                }
                return 0.0f;
            }

            public static int v(int i) {
                if (i == 1) {
                    return 0;
                }
                if (i == 2) {
                    return 1;
                }
                if (i == 4) {
                    return 2;
                }
                if (i == 8) {
                    return 3;
                }
                if (i == 16) {
                    return 4;
                }
                if (i == 32) {
                    return 5;
                }
                if (i == 64) {
                    return 6;
                }
                if (i == 128) {
                    return 7;
                }
                if (i == 256) {
                    return 8;
                }
                if (i == 512) {
                    return 9;
                }
                lw.n(ps4.h(i, "type needs to be >= FIRST and <= LAST, type="));
                return 0;
            }

            public static final int w(int i, int i2) {
                return (i >> i2) & 31;
            }

            public static final Object[] x(Object[] objArr, int i, Object obj, Object obj2) {
                Object[] objArr2 = new Object[objArr.length + 2];
                ix.A0(objArr, objArr2, 0, i, 6);
                ix.y0(objArr, objArr2, i + 2, i, objArr.length);
                objArr2[i] = obj;
                objArr2[i + 1] = obj2;
                return objArr2;
            }

            public static final void y(z53 z53Var) {
                t60.Q(z53Var).F();
            }

            public static final long z(float f, long j) {
                return (Float.isNaN(f) || f >= 1.0f) ? j : ps0.b(ps0.c(j) * f, j);
            }
        }
