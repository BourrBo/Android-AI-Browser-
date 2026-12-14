package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rm7 {
    public static final vs0 a = vs0.y;
    public static final vs0 b;
    public static final vs0 c;
    public static final float d;
    public static final vs0 e;

    static {
        vs0 vs0Var = vs0.r;
        b = vs0Var;
        c = vs0Var;
        d = 1.0f;
        e = vs0.q;
    }

    public static vs0 a() {
        return a;
    }

    public static final int b(int i) {
        return d02.b(d02.c.d(i).booleanValue(), (fx4) d02.d.d(i), (bw4) d02.e.d(i));
    }

    public static vs0 c() {
        return b;
    }

    public static vs0 d() {
        return c;
    }

    public static float e() {
        return d;
    }

    public static vs0 f() {
        return e;
    }

    public static final rr g(int i, zy4 zy4Var) {
        br6 br6Var;
        fd1 fd1Var;
        rr rrVar;
        v23 v23Var;
        u23 u23Var;
        rr rrVar2 = new rr((byte) 5, false);
        ev3 ev3Var = zy4Var.a;
        cr6 cr6Var = zy4Var.c;
        ev3Var.getClass();
        cr6Var.getClass();
        dx4 dx4Var = (dx4) is0.G0(i, cr6Var.a);
        br6 br6Var2 = br6.d;
        if (dx4Var == null) {
            rrVar = null;
        } else {
            Integer numValueOf = (dx4Var.l & 1) == 1 ? Integer.valueOf(dx4Var.m) : null;
            Integer numValueOf2 = (dx4Var.l & 2) == 2 ? Integer.valueOf(dx4Var.n) : null;
            if (numValueOf2 != null) {
                br6Var = new br6(numValueOf2.intValue() & 255, (numValueOf2.intValue() >> 8) & 255, (numValueOf2.intValue() >> 16) & 255);
            } else {
                br6Var = numValueOf != null ? new br6(numValueOf.intValue() & 7, (numValueOf.intValue() >> 3) & 15, (numValueOf.intValue() >> 7) & 127) : br6Var2;
            }
            bx4 bx4Var = dx4Var.o;
            bx4Var.getClass();
            int iOrdinal = bx4Var.ordinal();
            if (iOrdinal == 0) {
                fd1Var = fd1.k;
            } else if (iOrdinal == 1) {
                fd1Var = fd1.l;
            } else {
                if (iOrdinal != 2) {
                    bv1.p();
                    return null;
                }
                fd1Var = fd1.m;
            }
            fd1 fd1Var2 = fd1Var;
            Integer numValueOf3 = (dx4Var.l & 8) == 8 ? Integer.valueOf(dx4Var.p) : null;
            String string = (dx4Var.l & 16) == 16 ? ev3Var.getString(dx4Var.q) : null;
            cx4 cx4Var = dx4Var.r;
            cx4Var.getClass();
            rrVar = new rr(br6Var, cx4Var, fd1Var2, numValueOf3, string);
        }
        if (rrVar == null && !zy4Var.d) {
            throw new h81("No VersionRequirement with the given id in the table", null);
        }
        cx4 cx4Var2 = rrVar != null ? (cx4) rrVar.m : null;
        int i2 = cx4Var2 == null ? -1 : jz4.a[cx4Var2.ordinal()];
        if (i2 == -1) {
            v23Var = v23.n;
        } else if (i2 == 1) {
            v23Var = v23.k;
        } else if (i2 == 2) {
            v23Var = v23.l;
        } else {
            if (i2 != 3) {
                bv1.p();
                return null;
            }
            v23Var = v23.m;
        }
        fd1 fd1Var3 = rrVar != null ? (fd1) rrVar.n : null;
        int i3 = fd1Var3 == null ? -1 : jz4.b[fd1Var3.ordinal()];
        if (i3 == -1) {
            u23Var = u23.m;
        } else if (i3 == 1) {
            u23Var = u23.k;
        } else if (i3 != 2) {
            if (i3 != 3) {
                bv1.p();
                return null;
            }
            u23Var = u23.m;
        } else {
            u23Var = u23.l;
        }
        rrVar2.l = v23Var;
        rrVar2.m = u23Var;
        rrVar2.n = rrVar != null ? (Integer) rrVar.o : null;
        rrVar2.o = rrVar != null ? (String) rrVar.p : null;
        if (rrVar != null) {
            br6Var2 = (br6) rrVar.l;
        }
        rrVar2.p = new t23(br6Var2.a, br6Var2.b, br6Var2.c);
        return rrVar2;
    }

    /* JADX WARN: Code duplicated, block: B:97:0x02c1  */
    public static z13 h(jv4 jv4Var, ev3 ev3Var, boolean z, int i) {
        boolean z2 = false;
        boolean z3 = (i & 2) != 0 ? false : z;
        jv4Var.getClass();
        ev3Var.getClass();
        z13 z13Var = new z13();
        xw4 xw4Var = jv4Var.K;
        xw4Var.getClass();
        ri1 ri1Var = new ri1(xw4Var);
        cr6 cr6Var = cr6.b;
        ex4 ex4Var = jv4Var.M;
        ex4Var.getClass();
        zy4 zy4Var = new zy4(ev3Var, ri1Var, cb8.b(ex4Var), z3, lq1.k, 16);
        List list = jv4Var.q;
        list.getClass();
        zy4 zy4VarB = zy4Var.b(list);
        ev3 ev3Var2 = zy4VarB.a;
        List list2 = zy4VarB.h;
        ri1 ri1Var2 = zy4VarB.b;
        z13Var.a = jv4Var.n;
        z13Var.b = om7.d(ev3Var2, jv4Var.o);
        List<ww4> list3 = jv4Var.q;
        list3.getClass();
        for (ww4 ww4Var : list3) {
            ww4Var.getClass();
            z13Var.c.add(n(ww4Var, zy4VarB));
        }
        Iterator it = hm7.k(jv4Var, ri1Var2).iterator();
        while (it.hasNext()) {
            z13Var.d.add(m((rw4) it.next(), zy4VarB));
        }
        List list4 = jv4Var.z;
        list4.getClass();
        Iterator it2 = list4.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            mv4 mv4Var = (mv4) it2.next();
            mv4Var.getClass();
            d23 d23Var = new d23(mv4Var.n);
            List<zw4> list5 = mv4Var.o;
            list5.getClass();
            for (zw4 zw4Var : list5) {
                zw4Var.getClass();
                d23Var.b.add(o(zw4Var, zy4VarB));
            }
            List<Integer> list6 = mv4Var.p;
            list6.getClass();
            for (Integer num : list6) {
                num.getClass();
                d23Var.c.add(g(num.intValue(), zy4VarB));
            }
            List<kv4> list7 = mv4Var.q;
            list7.getClass();
            for (kv4 kv4Var : list7) {
                d23Var.d.put(ev3Var2.getString(kv4Var.m), kv4Var.n.m());
            }
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                ((vw2) ((qo3) it3.next())).getClass();
                jw2 jw2VarB = an8.b(d23Var);
                List<gv4> list8 = mv4Var.r;
                list8.getClass();
                for (gv4 gv4Var : list8) {
                    gv4Var.getClass();
                    d23Var.e.add(om7.e(gv4Var, ev3Var2));
                }
                nw1 nw1Var = ux2.a;
                uw2 uw2VarA = ux2.a(mv4Var, ev3Var2, ri1Var2);
                jw2VarB.a = uw2VarA != null ? new xw2(uw2VarA.b, uw2VarA.c) : null;
            }
            z13Var.h.add(d23Var);
        }
        List list9 = jv4Var.A;
        list9.getClass();
        List list10 = jv4Var.B;
        list10.getClass();
        List list11 = jv4Var.C;
        list11.getClass();
        p(z13Var, list9, list10, list11, zy4VarB);
        if ((jv4Var.m & 4) == 4) {
            ev3Var2.getString(jv4Var.p);
        }
        List<Integer> list12 = jv4Var.u;
        list12.getClass();
        for (Integer num2 : list12) {
            num2.getClass();
            z13Var.i.add(ev3Var2.getString(num2.intValue()));
        }
        for (uv4 uv4Var : jv4Var.D) {
            if ((uv4Var.m & 1) != 1) {
                throw new h81("No name for EnumEntry", null);
            }
            z13Var.j.add(ev3Var2.getString(uv4Var.n));
            i92 i92Var = new i92(ev3Var2.getString(uv4Var.n));
            Iterator it4 = list2.iterator();
            while (it4.hasNext()) {
                ((vw2) ((qo3) it4.next())).getClass();
                for (gv4 gv4Var2 : uv4Var.o) {
                    gv4Var2.getClass();
                    i92Var.c.add(om7.e(gv4Var2, ev3Var2));
                }
            }
            z13Var.k.add(i92Var);
        }
        List<Integer> list13 = jv4Var.E;
        list13.getClass();
        for (Integer num3 : list13) {
            num3.getClass();
            z13Var.l.add(om7.d(ev3Var2, num3.intValue()));
        }
        if ((jv4Var.m & 8) == 8) {
            z13Var.m = ev3Var2.getString(jv4Var.G);
        }
        int i2 = jv4Var.m;
        rw4 rw4VarA = (i2 & 16) == 16 ? jv4Var.H : (i2 & 32) == 32 ? ri1Var2.a(jv4Var.I) : null;
        if (rw4VarA == null) {
            if ((jv4Var.m & 8) == 8) {
                List list14 = jv4Var.B;
                list14.getClass();
                Iterator it5 = list14.iterator();
                Object obj = null;
                while (true) {
                    if (!it5.hasNext()) {
                        if (!z2) {
                            break;
                        }
                        break;
                    }
                    Object next = it5.next();
                    gw4 gw4Var = (gw4) next;
                    gw4Var.getClass();
                    if (hm7.h(gw4Var, ri1Var2) == null && ev3Var2.getString(gw4Var.p).equals(ev3Var2.getString(jv4Var.G))) {
                        if (!z2) {
                            z2 = true;
                            obj = next;
                        }
                    }
                    obj = null;
                    break;
                }
                gw4 gw4Var2 = (gw4) obj;
                if (gw4Var2 != null) {
                    rw4VarA = hm7.j(gw4Var2, ri1Var2);
                } else {
                    rw4VarA = null;
                }
            } else {
                rw4VarA = null;
            }
        }
        z13Var.n = rw4VarA != null ? m(rw4VarA, zy4VarB) : null;
        Iterator it6 = hm7.b(jv4Var, ri1Var2).iterator();
        while (it6.hasNext()) {
            z13Var.p.add(m((rw4) it6.next(), zy4VarB));
        }
        List<Integer> list15 = jv4Var.L;
        list15.getClass();
        for (Integer num4 : list15) {
            num4.getClass();
            z13Var.q.add(g(num4.intValue(), zy4VarB));
        }
        List<kv4> list16 = jv4Var.N;
        list16.getClass();
        for (kv4 kv4Var2 : list16) {
            z13Var.r.put(ev3Var2.getString(kv4Var2.m), kv4Var2.n.m());
        }
        Iterator it7 = list2.iterator();
        while (it7.hasNext()) {
            ((vw2) ((qo3) it7.next())).getClass();
            gw2 gw2VarA = an8.a(z13Var);
            List<gv4> list17 = jv4Var.J;
            list17.getClass();
            for (gv4 gv4Var3 : list17) {
                gv4Var3.getClass();
                z13Var.o.add(om7.e(gv4Var3, ev3Var2));
            }
            pa2 pa2Var = tx2.i;
            pa2Var.getClass();
            Integer num5 = (Integer) fm7.a(jv4Var, pa2Var);
            if (num5 != null) {
                ev3Var2.getString(num5.intValue());
            }
            for (gw4 gw4Var3 : (List) jv4Var.k(tx2.h)) {
                ArrayList arrayList = gw2VarA.a;
                gw4Var3.getClass();
                arrayList.add(l(gw4Var3, zy4VarB));
            }
            pa2 pa2Var2 = tx2.g;
            pa2Var2.getClass();
            Integer num6 = (Integer) fm7.a(jv4Var, pa2Var2);
            gw2VarA.b = num6 != null ? ev3Var2.getString(num6.intValue()) : "main";
            pa2 pa2Var3 = tx2.j;
            pa2Var3.getClass();
        }
        return z13Var;
    }

    public static final r52 i(xv4 xv4Var, zy4 zy4Var) {
        r52 r52Var = new r52((byte) 1);
        int i = xv4Var.m;
        rw4 rw4VarA = null;
        if ((xv4Var.l & 4) == 4) {
            wv4 wv4Var = xv4Var.o;
            if (wv4Var == null) {
                lw.n("Required value was null.");
                return null;
            }
            int iOrdinal = wv4Var.ordinal();
            if (iOrdinal != 0 && iOrdinal != 1 && iOrdinal != 2) {
                bv1.p();
                return null;
            }
        }
        ri1 ri1Var = zy4Var.b;
        ri1Var.getClass();
        int i2 = xv4Var.l;
        if ((i2 & 8) == 8) {
            rw4VarA = xv4Var.p;
        } else if ((i2 & 16) == 16) {
            rw4VarA = ri1Var.a(xv4Var.q);
        }
        if (rw4VarA != null) {
            m(rw4VarA, zy4Var);
        }
        List<xv4> list = xv4Var.r;
        list.getClass();
        for (xv4 xv4Var2 : list) {
            xv4Var2.getClass();
            r52Var.a.add(i(xv4Var2, zy4Var));
        }
        List<xv4> list2 = xv4Var.s;
        list2.getClass();
        for (xv4 xv4Var3 : list2) {
            xv4Var3.getClass();
            r52Var.b.add(i(xv4Var3, zy4Var));
        }
        return r52Var;
    }

    public static final j23 j(zv4 zv4Var, zy4 zy4Var) {
        ArrayList arrayList;
        f23 f23Var;
        j23 j23Var = new j23(zv4Var.n, zy4Var.a.getString(zv4Var.p));
        List list = zv4Var.s;
        list.getClass();
        zy4 zy4VarB = zy4Var.b(list);
        ev3 ev3Var = zy4VarB.a;
        ri1 ri1Var = zy4VarB.b;
        List<ww4> list2 = zv4Var.s;
        list2.getClass();
        for (ww4 ww4Var : list2) {
            ww4Var.getClass();
            j23Var.c.add(n(ww4Var, zy4VarB));
        }
        rw4 rw4VarG = hm7.g(zv4Var, ri1Var);
        j23Var.d = rw4VarG != null ? m(rw4VarG, zy4VarB) : null;
        List list3 = zv4Var.y;
        list3.getClass();
        Iterator it = list3.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = j23Var.g;
            if (!zHasNext) {
                break;
            }
            zw4 zw4Var = (zw4) it.next();
            zw4Var.getClass();
            arrayList.add(o(zw4Var, zy4VarB));
        }
        if (zv4Var.y.isEmpty()) {
            List list4 = zv4Var.v;
            list4.getClass();
            if (!list4.isEmpty()) {
                Iterator it2 = hm7.c(zv4Var, ri1Var).iterator();
                while (it2.hasNext()) {
                    n23 n23VarM = m((rw4) it2.next(), zy4VarB);
                    r23 r23Var = new r23(0, "_");
                    r23Var.c = n23VarM;
                    arrayList.add(r23Var);
                }
            }
        }
        List<zw4> list5 = zv4Var.z;
        list5.getClass();
        for (zw4 zw4Var2 : list5) {
            zw4Var2.getClass();
            j23Var.f.add(o(zw4Var2, zy4VarB));
        }
        j23Var.h = m(hm7.i(zv4Var, ri1Var), zy4VarB);
        if ((zv4Var.m & 256) == 256) {
            ov4 ov4Var = zv4Var.C;
            ov4Var.getClass();
            ArrayList arrayList2 = new ArrayList(1);
            for (sv4 sv4Var : ov4Var.l) {
                if ((sv4Var.l & 1) == 1) {
                    qv4 qv4Var = sv4Var.m;
                    if (qv4Var == null) {
                        lw.n("Required value was null.");
                        return null;
                    }
                    int iOrdinal = qv4Var.ordinal();
                    if (iOrdinal == 0) {
                        f23Var = f23.k;
                    } else if (iOrdinal == 1) {
                        f23Var = f23.l;
                    } else if (iOrdinal == 2) {
                        f23Var = f23.m;
                    } else {
                        if (iOrdinal != 3) {
                            bv1.p();
                            return null;
                        }
                        f23Var = f23.n;
                    }
                    if ((sv4Var.l & 4) == 4) {
                        rv4 rv4Var = sv4Var.p;
                        if (rv4Var == null) {
                            lw.n("Required value was null.");
                            return null;
                        }
                        int iOrdinal2 = rv4Var.ordinal();
                        if (iOrdinal2 != 0 && iOrdinal2 != 1 && iOrdinal2 != 2) {
                            bv1.p();
                            return null;
                        }
                    }
                    zv zvVar = new zv(f23Var);
                    List<xv4> list6 = sv4Var.n;
                    list6.getClass();
                    for (xv4 xv4Var : list6) {
                        xv4Var.getClass();
                        zvVar.a.add(i(xv4Var, zy4VarB));
                    }
                    if ((sv4Var.l & 2) == 2) {
                        xv4 xv4Var2 = sv4Var.o;
                        xv4Var2.getClass();
                        i(xv4Var2, zy4VarB);
                    }
                    arrayList2.add(zvVar);
                }
            }
        }
        List<Integer> list7 = zv4Var.B;
        list7.getClass();
        for (Integer num : list7) {
            num.getClass();
            j23Var.i.add(g(num.intValue(), zy4VarB));
        }
        List<kv4> list8 = zv4Var.D;
        list8.getClass();
        for (kv4 kv4Var : list8) {
            j23Var.j.put(ev3Var.getString(kv4Var.m), kv4Var.n.m());
        }
        Iterator it3 = zy4VarB.h.iterator();
        while (it3.hasNext()) {
            ((vw2) ((qo3) it3.next())).getClass();
            nw2 nw2VarC = an8.c(j23Var);
            List<gv4> list9 = zv4Var.E;
            list9.getClass();
            for (gv4 gv4Var : list9) {
                gv4Var.getClass();
                j23Var.k.add(om7.e(gv4Var, ev3Var));
            }
            List<gv4> list10 = zv4Var.F;
            list10.getClass();
            for (gv4 gv4Var2 : list10) {
                gv4Var2.getClass();
                j23Var.e.add(om7.e(gv4Var2, ev3Var));
            }
            nw1 nw1Var = ux2.a;
            uw2 uw2VarC = ux2.c(zv4Var, ev3Var, ri1Var);
            nw2VarC.a = uw2VarC != null ? new xw2(uw2VarC.b, uw2VarC.c) : null;
            pa2 pa2Var = tx2.c;
            pa2Var.getClass();
            Integer num2 = (Integer) fm7.a(zv4Var, pa2Var);
            if (num2 != null) {
                ev3Var.getString(num2.intValue());
            }
        }
        return j23Var;
    }

    public static k23 k(dw4 dw4Var, ev3 ev3Var, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        boolean z2 = z;
        dw4Var.getClass();
        ev3Var.getClass();
        k23 k23Var = new k23();
        xw4 xw4Var = dw4Var.q;
        xw4Var.getClass();
        ri1 ri1Var = new ri1(xw4Var);
        cr6 cr6Var = cr6.b;
        ex4 ex4Var = dw4Var.r;
        ex4Var.getClass();
        zy4 zy4Var = new zy4(ev3Var, ri1Var, cb8.b(ex4Var), z2, lq1.k, 16);
        List list = dw4Var.n;
        list.getClass();
        List list2 = dw4Var.o;
        list2.getClass();
        List list3 = dw4Var.p;
        list3.getClass();
        p(k23Var, list, list2, list3, zy4Var);
        Iterator it = zy4Var.h.iterator();
        while (it.hasNext()) {
            ((vw2) ((qo3) it.next())).getClass();
            h23 h23Var = zw2.b;
            h23Var.getClass();
            zw2 zw2Var = (zw2) xh8.a(k23Var.d, h23Var);
            for (gw4 gw4Var : (List) dw4Var.k(tx2.l)) {
                ArrayList arrayList = zw2Var.a;
                gw4Var.getClass();
                arrayList.add(l(gw4Var, zy4Var));
            }
            pa2 pa2Var = tx2.k;
            pa2Var.getClass();
            Integer num = (Integer) fm7.a(dw4Var, pa2Var);
            if (num != null) {
                zy4Var.a.getString(num.intValue());
            }
        }
        return k23Var;
    }

    public static final l23 l(gw4 gw4Var, zy4 zy4Var) {
        ArrayList arrayList;
        gw4Var.getClass();
        l23 l23Var = new l23(gw4Var.n, (gw4Var.m & 256) == 256 ? gw4Var.A : b(gw4Var.n), (gw4Var.m & 512) == 512 ? gw4Var.B : b(gw4Var.n), zy4Var.a.getString(gw4Var.p));
        List list = gw4Var.s;
        list.getClass();
        zy4 zy4VarB = zy4Var.b(list);
        ev3 ev3Var = zy4VarB.a;
        ri1 ri1Var = zy4VarB.b;
        List<ww4> list2 = gw4Var.s;
        list2.getClass();
        for (ww4 ww4Var : list2) {
            ww4Var.getClass();
            l23Var.e.add(n(ww4Var, zy4VarB));
        }
        rw4 rw4VarH = hm7.h(gw4Var, ri1Var);
        l23Var.f = rw4VarH != null ? m(rw4VarH, zy4VarB) : null;
        List list3 = gw4Var.y;
        list3.getClass();
        Iterator it = list3.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = l23Var.h;
            if (!zHasNext) {
                break;
            }
            zw4 zw4Var = (zw4) it.next();
            zw4Var.getClass();
            arrayList.add(o(zw4Var, zy4VarB));
        }
        if (gw4Var.y.isEmpty()) {
            List list4 = gw4Var.v;
            list4.getClass();
            if (!list4.isEmpty()) {
                Iterator it2 = hm7.d(gw4Var, ri1Var).iterator();
                while (it2.hasNext()) {
                    n23 n23VarM = m((rw4) it2.next(), zy4VarB);
                    r23 r23Var = new r23(0, "_");
                    r23Var.c = n23VarM;
                    arrayList.add(r23Var);
                }
            }
        }
        if ((gw4Var.m & 128) == 128) {
            zw4 zw4Var2 = gw4Var.z;
            zw4Var2.getClass();
            l23Var.i = o(zw4Var2, zy4VarB);
        }
        l23Var.j = m(hm7.j(gw4Var, ri1Var), zy4VarB);
        List<Integer> list5 = gw4Var.C;
        list5.getClass();
        for (Integer num : list5) {
            num.getClass();
            l23Var.k.add(g(num.intValue(), zy4VarB));
        }
        List<kv4> list6 = gw4Var.D;
        list6.getClass();
        for (kv4 kv4Var : list6) {
            l23Var.l.put(ev3Var.getString(kv4Var.m), kv4Var.n.m());
        }
        Iterator it3 = zy4VarB.h.iterator();
        while (it3.hasNext()) {
            ((vw2) ((qo3) it3.next())).getClass();
            dx2 dx2VarD = an8.d(l23Var);
            List<gv4> list7 = gw4Var.E;
            list7.getClass();
            for (gv4 gv4Var : list7) {
                gv4Var.getClass();
                l23Var.m.add(om7.e(gv4Var, ev3Var));
            }
            List<gv4> list8 = gw4Var.F;
            list8.getClass();
            ArrayList arrayList2 = l23Var.c.b;
            for (gv4 gv4Var2 : list8) {
                gv4Var2.getClass();
                arrayList2.add(om7.e(gv4Var2, ev3Var));
            }
            m23 m23Var = l23Var.d;
            if (m23Var != null) {
                List<gv4> list9 = gw4Var.G;
                list9.getClass();
                ArrayList arrayList3 = m23Var.b;
                for (gv4 gv4Var3 : list9) {
                    gv4Var3.getClass();
                    arrayList3.add(om7.e(gv4Var3, ev3Var));
                }
            }
            List<gv4> list10 = gw4Var.H;
            list10.getClass();
            for (gv4 gv4Var4 : list10) {
                gv4Var4.getClass();
                l23Var.g.add(om7.e(gv4Var4, ev3Var));
            }
            List<gv4> list11 = gw4Var.I;
            list11.getClass();
            for (gv4 gv4Var5 : list11) {
                gv4Var5.getClass();
                l23Var.n.add(om7.e(gv4Var5, ev3Var));
            }
            List<gv4> list12 = gw4Var.J;
            list12.getClass();
            for (gv4 gv4Var6 : list12) {
                gv4Var6.getClass();
                l23Var.o.add(om7.e(gv4Var6, ev3Var));
            }
            nw1 nw1Var = ux2.a;
            tw2 tw2VarB = ux2.b(gw4Var, ev3Var, ri1Var, true);
            pa2 pa2Var = tx2.d;
            pa2Var.getClass();
            nx2 nx2Var = (nx2) fm7.a(gw4Var, pa2Var);
            lx2 lx2Var = (nx2Var == null || !nx2Var.i()) ? null : nx2Var.o;
            lx2 lx2Var2 = (nx2Var == null || (nx2Var.l & 8) != 8) ? null : nx2Var.p;
            Object objK = gw4Var.k(tx2.e);
            objK.getClass();
            dx2VarD.a = ((Number) objK).intValue();
            dx2VarD.b = tw2VarB != null ? new kw2(tw2VarB.b, tw2VarB.c) : null;
            dx2VarD.c = lx2Var != null ? new xw2(ev3Var.getString(lx2Var.m), ev3Var.getString(lx2Var.n)) : null;
            dx2VarD.d = lx2Var2 != null ? new xw2(ev3Var.getString(lx2Var2.m), ev3Var.getString(lx2Var2.n)) : null;
            lx2 lx2Var3 = (nx2Var == null || (nx2Var.l & 2) != 2) ? null : nx2Var.n;
            dx2VarD.e = lx2Var3 != null ? new xw2(ev3Var.getString(lx2Var3.m), ev3Var.getString(lx2Var3.n)) : null;
            lx2 lx2Var4 = (nx2Var == null || (nx2Var.l & 16) != 16) ? null : nx2Var.q;
            dx2VarD.f = lx2Var4 != null ? new xw2(ev3Var.getString(lx2Var4.m), ev3Var.getString(lx2Var4.n)) : null;
        }
        return l23Var;
    }

    public static final n23 m(rw4 rw4Var, zy4 zy4Var) {
        po8 c23Var;
        s23 s23Var;
        ri1 ri1Var = zy4Var.b;
        ev3 ev3Var = zy4Var.a;
        n23 n23Var = new n23((rw4Var.o ? 1 : 0) + (rw4Var.A << 1));
        i23 i23Var = null;
        if (rw4Var.p()) {
            c23Var = new a23(om7.d(ev3Var, rw4Var.s));
        } else {
            int i = rw4Var.m;
            if ((i & 128) == 128) {
                c23Var = new b23(om7.d(ev3Var, rw4Var.v));
            } else if ((i & 32) == 32) {
                c23Var = new c23(rw4Var.t);
            } else {
                if ((i & 64) != 64) {
                    throw new h81("No classifier (class, type alias or type parameter) recorded for Type", null);
                }
                Integer numA = zy4Var.a(rw4Var.u);
                if (numA == null) {
                    throw new h81("No type parameter id for ".concat(ev3Var.getString(rw4Var.u)), null);
                }
                c23Var = new c23(numA.intValue());
            }
        }
        n23Var.b = c23Var;
        for (pw4 pw4Var : rw4Var.n) {
            ow4 ow4Var = pw4Var.m;
            if (ow4Var == null) {
                lw.n("Required value was null.");
                return null;
            }
            int iOrdinal = ow4Var.ordinal();
            if (iOrdinal == 0) {
                s23Var = s23.l;
            } else if (iOrdinal == 1) {
                s23Var = s23.m;
            } else if (iOrdinal == 2) {
                s23Var = s23.k;
            } else {
                if (iOrdinal != 3) {
                    bv1.p();
                    return null;
                }
                s23Var = null;
            }
            ArrayList arrayList = n23Var.c;
            if (s23Var != null) {
                ri1Var.getClass();
                int i2 = pw4Var.l;
                rw4 rw4VarA = (i2 & 2) == 2 ? pw4Var.n : (i2 & 4) == 4 ? ri1Var.a(pw4Var.o) : null;
                if (rw4VarA == null) {
                    throw new h81("No type argument for non-STAR projection in Type", null);
                }
                arrayList.add(new q23(s23Var, m(rw4VarA, zy4Var)));
            } else {
                arrayList.add(q23.c);
            }
        }
        ri1Var.getClass();
        int i3 = rw4Var.m;
        rw4 rw4VarA2 = (i3 & 1024) == 1024 ? rw4Var.y : (i3 & 2048) == 2048 ? ri1Var.a(rw4Var.z) : null;
        n23Var.d = rw4VarA2 != null ? m(rw4VarA2, zy4Var) : null;
        rw4 rw4VarF = hm7.f(rw4Var, ri1Var);
        n23Var.e = rw4VarF != null ? m(rw4VarF, zy4Var) : null;
        int i4 = rw4Var.m;
        rw4 rw4VarA3 = (i4 & 4) == 4 ? rw4Var.q : (i4 & 8) == 8 ? ri1Var.a(rw4Var.r) : null;
        if (rw4VarA3 != null) {
            n23 n23VarM = m(rw4VarA3, zy4Var);
            String string = (rw4Var.m & 2) == 2 ? ev3Var.getString(rw4Var.p) : null;
            i23 i23Var2 = new i23();
            i23Var2.a = n23VarM;
            i23Var2.b = string;
            i23Var = i23Var2;
        }
        n23Var.f = i23Var;
        Iterator it = zy4Var.h.iterator();
        while (it.hasNext()) {
            ((vw2) ((qo3) it.next())).getClass();
            h23 h23Var = ay2.c;
            h23Var.getClass();
            ay2 ay2Var = (ay2) xh8.a(n23Var.g, h23Var);
            Object objK = rw4Var.k(tx2.f);
            objK.getClass();
            ay2Var.a = ((Boolean) objK).booleanValue();
            for (gv4 gv4Var : rw4Var.B) {
                ArrayList arrayList2 = ay2Var.b;
                gv4Var.getClass();
                arrayList2.add(om7.e(gv4Var, ev3Var));
            }
        }
        return n23Var;
    }

    public static final p23 n(ww4 ww4Var, zy4 zy4Var) {
        s23 s23Var;
        ev3 ev3Var = zy4Var.a;
        vw4 vw4Var = ww4Var.q;
        if (vw4Var == null) {
            lw.n("Required value was null.");
            return null;
        }
        int iOrdinal = vw4Var.ordinal();
        if (iOrdinal == 0) {
            s23Var = s23.l;
        } else if (iOrdinal == 1) {
            s23Var = s23.m;
        } else {
            if (iOrdinal != 2) {
                bv1.p();
                return null;
            }
            s23Var = s23.k;
        }
        boolean z = ww4Var.p;
        p23 p23Var = new p23(z ? 1 : 0, ev3Var.getString(ww4Var.o), ww4Var.n, s23Var);
        Iterator it = hm7.n(ww4Var, zy4Var.b).iterator();
        while (it.hasNext()) {
            p23Var.e.add(m((rw4) it.next(), zy4Var));
        }
        Iterator it2 = zy4Var.h.iterator();
        while (it2.hasNext()) {
            ((vw2) ((qo3) it2.next())).getClass();
            h23 h23Var = by2.b;
            h23Var.getClass();
            by2 by2Var = (by2) xh8.a(p23Var.f, h23Var);
            for (gv4 gv4Var : ww4Var.u) {
                ArrayList arrayList = by2Var.a;
                gv4Var.getClass();
                arrayList.add(om7.e(gv4Var, ev3Var));
            }
        }
        return p23Var;
    }

    public static final r23 o(zw4 zw4Var, zy4 zy4Var) {
        int i = zw4Var.n;
        int i2 = zw4Var.o;
        ev3 ev3Var = zy4Var.a;
        r23 r23Var = new r23(i, ev3Var.getString(i2));
        ri1 ri1Var = zy4Var.b;
        r23Var.c = m(hm7.l(zw4Var, ri1Var), zy4Var);
        int i3 = zw4Var.m;
        rw4 rw4VarA = (i3 & 16) == 16 ? zw4Var.r : (i3 & 32) == 32 ? ri1Var.a(zw4Var.s) : null;
        r23Var.d = rw4VarA != null ? m(rw4VarA, zy4Var) : null;
        if ((zw4Var.m & 64) == 64) {
            dv4 dv4Var = zw4Var.u;
            dv4Var.getClass();
            om7.f(dv4Var, ev3Var);
        }
        Iterator it = zy4Var.h.iterator();
        while (it.hasNext()) {
            ((vw2) ((qo3) it.next())).getClass();
            List<gv4> list = zw4Var.t;
            list.getClass();
            for (gv4 gv4Var : list) {
                gv4Var.getClass();
                r23Var.e.add(om7.e(gv4Var, ev3Var));
            }
        }
        return r23Var;
    }

    public static final void p(e23 e23Var, List list, List list2, List list3, zy4 zy4Var) {
        ArrayList arrayListB = e23Var.b();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListB.add(j((zv4) it.next(), zy4Var));
        }
        ArrayList arrayListA = e23Var.a();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayListA.add(l((gw4) it2.next(), zy4Var));
        }
        ArrayList arrayListC = e23Var.c();
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            tw4 tw4Var = (tw4) it3.next();
            o23 o23Var = new o23(tw4Var.n, zy4Var.a.getString(tw4Var.o));
            List list4 = tw4Var.p;
            list4.getClass();
            zy4 zy4VarB = zy4Var.b(list4);
            ev3 ev3Var = zy4VarB.a;
            ri1 ri1Var = zy4VarB.b;
            List<ww4> list5 = tw4Var.p;
            list5.getClass();
            for (ww4 ww4Var : list5) {
                ww4Var.getClass();
                o23Var.b.add(n(ww4Var, zy4VarB));
            }
            m(hm7.m(tw4Var, ri1Var), zy4VarB);
            m(hm7.e(tw4Var, ri1Var), zy4VarB);
            List<gv4> list6 = tw4Var.u;
            list6.getClass();
            for (gv4 gv4Var : list6) {
                gv4Var.getClass();
                o23Var.c.add(om7.e(gv4Var, ev3Var));
            }
            List<Integer> list7 = tw4Var.v;
            list7.getClass();
            for (Integer num : list7) {
                num.getClass();
                o23Var.d.add(g(num.intValue(), zy4VarB));
            }
            List<kv4> list8 = tw4Var.w;
            list8.getClass();
            for (kv4 kv4Var : list8) {
                o23Var.e.put(ev3Var.getString(kv4Var.m), kv4Var.n.m());
            }
            Iterator it4 = zy4VarB.h.iterator();
            while (it4.hasNext()) {
                ((qo3) it4.next()).getClass();
            }
            arrayListC.add(o23Var);
        }
    }
}
