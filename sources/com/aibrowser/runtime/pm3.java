package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pm3 {
    public final xf1 a;
    public final eh0 b;

    public pm3(xf1 xf1Var) {
        this.a = xf1Var;
        wf1 wf1Var = xf1Var.a;
        this.b = new eh0(wf1Var.b, wf1Var.l);
    }

    public final ix4 a(f91 f91Var) {
        if (f91Var instanceof ie4) {
            c62 c62Var = ((je4) ((ie4) f91Var)).o;
            xf1 xf1Var = this.a;
            return new hx4(c62Var, xf1Var.b, xf1Var.d, xf1Var.g);
        }
        if (f91Var instanceof hg1) {
            return ((hg1) f91Var).E;
        }
        return null;
    }

    public final ArrayList b(List list, List list2, d1 d1Var, int i) {
        pm3 pm3Var = this;
        xf1 xf1Var = pm3Var.a;
        f91 f91Var = xf1Var.c;
        f91Var.getClass();
        ak0 ak0Var = (ak0) f91Var;
        f91 f91VarQ = ak0Var.q();
        f91VarQ.getClass();
        ix4 ix4VarA = pm3Var.a(f91VarQ);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                qp2.l0();
                throw null;
            }
            rw4 rw4Var = (rw4) obj;
            zw4 zw4Var = (zw4) is0.G0(i2, list2);
            e73 e73VarB = lf8.b(ak0Var, xf1Var.h.m(rw4Var), null, (ix4VarA == null || !d02.c.d((zw4Var == null || (zw4Var.m & 1) != 1) ? 0 : zw4Var.n).booleanValue()) ? pm8.m : new zz3(xf1Var.a.a, new om3(pm3Var, ix4VarA, d1Var, i, i2, zw4Var, (byte) 1)), i2);
            if (e73VarB != null) {
                arrayList.add(e73VarB);
            }
            pm3Var = this;
            i2 = i3;
        }
        return arrayList;
    }

    public final wn c(d1 d1Var, int i, int i2) {
        return !d02.c.d(i).booleanValue() ? pm8.m : new zz3(this.a.a.a, new mm3((byte) 0, i2, this, d1Var));
    }

    public final wn d(gw4 gw4Var, boolean z) {
        return !d02.c.d(gw4Var.n).booleanValue() ? pm8.m : new zz3(this.a.a.a, new nm3(this, z, gw4Var));
    }

    public final ag1 e(mv4 mv4Var, boolean z) {
        uf1 uf1Var;
        xf1 xf1Var = this.a;
        f91 f91Var = xf1Var.c;
        f91Var.getClass();
        uq3 uq3Var = (uq3) f91Var;
        ag1 ag1Var = new ag1(uq3Var, null, c(mv4Var, mv4Var.n, 1), z, 1, mv4Var, xf1Var.b, xf1Var.d, xf1Var.e, xf1Var.g, null);
        pm3 pm3Var = xf1Var.a(ag1Var, lq1.k, xf1Var.b, xf1Var.d, xf1Var.e, xf1Var.f).i;
        List list = mv4Var.o;
        list.getClass();
        List listH = pm3Var.h(list, mv4Var, 1);
        fx4 fx4Var = (fx4) d02.d.d(mv4Var.n);
        switch (fx4Var == null ? -1 : kx4.b[fx4Var.ordinal()]) {
            case 1:
                uf1Var = vf1.d;
                uf1Var.getClass();
                break;
            case 2:
                uf1Var = vf1.a;
                uf1Var.getClass();
                break;
            case 3:
                uf1Var = vf1.b;
                uf1Var.getClass();
                break;
            case 4:
                uf1Var = vf1.c;
                uf1Var.getClass();
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                uf1Var = vf1.e;
                uf1Var.getClass();
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                uf1Var = vf1.f;
                uf1Var.getClass();
                break;
            default:
                uf1Var = vf1.a;
                uf1Var.getClass();
                break;
        }
        ag1Var.G0(listH, uf1Var);
        ag1Var.B0(uq3Var.Z());
        ag1Var.B = uq3Var.C();
        ag1Var.F = !d02.o.d(mv4Var.n).booleanValue();
        return ag1Var;
    }

    public final ug1 f(zv4 zv4Var) {
        int i;
        s43 s43VarM;
        xf1 xf1Var = this.a;
        ev3 ev3Var = xf1Var.b;
        ri1 ri1Var = xf1Var.d;
        if ((zv4Var.m & 1) == 1) {
            i = zv4Var.n;
        } else {
            int i2 = zv4Var.o;
            i = ((i2 >> 8) << 6) + (i2 & 63);
        }
        int i3 = i;
        wn wnVarC = c(zv4Var, i3, 1);
        int i4 = zv4Var.m;
        wn yf1Var = ((i4 & 32) == 32 || (i4 & 64) == 64) ? new yf1(xf1Var.a.a, new mm3((byte) 1, 1, this, zv4Var)) : pm8.m;
        ug1 ug1Var = new ug1(xf1Var.c, null, wnVarC, or8.b(ev3Var, zv4Var.p), gm7.b((aw4) d02.q.d(i3)), zv4Var, xf1Var.b, ri1Var, tf1.g(xf1Var.c).a(or8.b(ev3Var, zv4Var.p)).equals(v26.a) ? cr6.b : xf1Var.e, xf1Var.g, null);
        List list = zv4Var.s;
        list.getClass();
        xf1 xf1VarA = xf1Var.a(ug1Var, list, xf1Var.b, xf1Var.d, xf1Var.e, xf1Var.f);
        pm3 pm3Var = xf1VarA.i;
        zz zzVar = xf1VarA.h;
        rw4 rw4VarG = hm7.g(zv4Var, ri1Var);
        e73 e73VarH = (rw4VarG == null || (s43VarM = zzVar.m(rw4VarG)) == null) ? null : lf8.h(ug1Var, s43VarM, yf1Var);
        f91 f91Var = xf1Var.c;
        uq3 uq3Var = f91Var instanceof uq3 ? (uq3) f91Var : null;
        e73 e73VarP0 = uq3Var != null ? uq3Var.p0() : null;
        List listC = hm7.c(zv4Var, ri1Var);
        List list2 = zv4Var.y;
        list2.getClass();
        ArrayList arrayListB = pm3Var.b(listC, list2, zv4Var, 1);
        List listC2 = zzVar.c();
        List list3 = zv4Var.z;
        list3.getClass();
        ug1Var.G0(e73VarH, e73VarP0, arrayListB, listC2, pm3Var.h(list3, zv4Var, 1), zzVar.m(hm7.i(zv4Var, ri1Var)), pc2.j((bw4) d02.e.d(i3)), gm7.a((fx4) d02.d.d(i3)), mq1.k);
        ug1Var.w = d02.r.d(i3).booleanValue();
        ug1Var.x = d02.s.d(i3).booleanValue();
        ug1Var.y = d02.v.d(i3).booleanValue();
        ug1Var.z = d02.t.d(i3).booleanValue();
        ug1Var.A = d02.u.d(i3).booleanValue();
        ug1Var.E = d02.w.d(i3).booleanValue();
        ug1Var.B = d02.x.d(i3).booleanValue();
        ug1Var.F = !d02.y.d(i3).booleanValue();
        xf1Var.a.m.getClass();
        return ug1Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x014a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.aibrowser.runtime.uq3] */
    public final tg1 g(gw4 gw4Var, boolean z) {
        int i;
        wn wnVarC;
        boolean z2;
        pm3 pm3Var;
        wn yf1Var;
        b02 b02Var;
        vu4 vu4VarC;
        vu4 vu4Var;
        zh3 zh3Var;
        zu4 zu4VarD;
        boolean z3;
        ?? r0;
        Object objF0;
        uq3 uq3Var;
        s43 s43VarM;
        vn vnVar = pm8.m;
        xf1 xf1Var = this.a;
        ev3 ev3Var = xf1Var.b;
        ri1 ri1Var = xf1Var.d;
        if ((gw4Var.m & 1) == 1) {
            i = gw4Var.n;
        } else {
            int i2 = gw4Var.o;
            i = ((i2 >> 8) << 6) + (i2 & 63);
        }
        if (z) {
            List<gv4> list = gw4Var.E;
            list.getClass();
            ArrayList arrayList = new ArrayList(js0.p0(list, 10));
            for (gv4 gv4Var : list) {
                gv4Var.getClass();
                arrayList.add(this.b.z(gv4Var, ev3Var));
            }
            wnVarC = arrayList.isEmpty() ? vnVar : new yn(arrayList, (byte) 0);
        } else {
            wnVarC = null;
        }
        f91 f91Var = xf1Var.c;
        if (wnVarC == null) {
            wnVarC = c(gw4Var, i, 2);
        }
        b02 b02Var2 = d02.e;
        fq3 fq3VarJ = pc2.j((bw4) b02Var2.d(i));
        b02 b02Var3 = d02.d;
        int i3 = i;
        tg1 tg1Var = new tg1(f91Var, null, wnVarC, fq3VarJ, gm7.a((fx4) b02Var3.d(i)), d02.A.d(i).booleanValue(), or8.b(ev3Var, gw4Var.p), gm7.b((aw4) d02.q.d(i)), d02.E.d(i).booleanValue(), d02.D.d(i).booleanValue(), d02.G.d(i).booleanValue(), d02.H.d(i).booleanValue(), d02.I.d(i).booleanValue(), gw4Var, xf1Var.b, ri1Var, xf1Var.e, xf1Var.g);
        List list2 = gw4Var.s;
        list2.getClass();
        xf1 xf1VarA = xf1Var.a(tg1Var, list2, xf1Var.b, xf1Var.d, xf1Var.e, xf1Var.f);
        zz zzVar = xf1VarA.h;
        boolean zBooleanValue = d02.B.d(i3).booleanValue();
        if (zBooleanValue) {
            int i4 = gw4Var.m;
            if ((i4 & 32) == 32 || (i4 & 64) == 64) {
                z2 = true;
                pm3Var = this;
                yf1Var = new yf1(xf1Var.a.a, new mm3((byte) 1, 3, pm3Var, gw4Var));
            } else {
                z2 = true;
                pm3Var = this;
                yf1Var = vnVar;
            }
        } else {
            z2 = true;
            pm3Var = this;
            yf1Var = vnVar;
        }
        s43 s43VarM2 = zzVar.m(hm7.j(gw4Var, ri1Var));
        List listC = zzVar.c();
        f91 f91Var2 = xf1Var.c;
        uq3 uq3Var2 = f91Var2 instanceof uq3 ? (uq3) f91Var2 : null;
        e73 e73VarP0 = uq3Var2 != null ? uq3Var2.p0() : null;
        rw4 rw4VarH = hm7.h(gw4Var, ri1Var);
        e73 e73VarH = (rw4VarH == null || (s43VarM = zzVar.m(rw4VarH)) == null) ? null : lf8.h(tg1Var, s43VarM, yf1Var);
        pm3 pm3Var2 = xf1VarA.i;
        List listD = hm7.d(gw4Var, ri1Var);
        List list3 = gw4Var.y;
        list3.getClass();
        ArrayList arrayListB = pm3Var2.b(listD, list3, gw4Var, 3);
        boolean z4 = z2;
        tg1Var.A0(s43VarM2, listC, e73VarP0, e73VarH, arrayListB);
        int iB = d02.b(d02.c.d(i3).booleanValue(), (fx4) b02Var3.d(i3), (bw4) b02Var2.d(i3));
        pw5 pw5Var = qw5.h;
        if (zBooleanValue) {
            int i5 = (gw4Var.m & 256) == 256 ? gw4Var.A : iB;
            boolean zBooleanValue2 = d02.N.d(i5).booleanValue();
            boolean zBooleanValue3 = d02.O.d(i5).booleanValue();
            boolean zBooleanValue4 = d02.P.d(i5).booleanValue();
            wn wnVarC2 = pm3Var.c(gw4Var, i5, 3);
            if (zBooleanValue2) {
                b02Var = b02Var2;
                vu4VarC = new vu4(tg1Var, wnVarC2, pc2.j((bw4) b02Var2.d(i5)), gm7.a((fx4) b02Var3.d(i5)), (zBooleanValue2 ? 1 : 0) ^ (z4 ? 1 : 0), zBooleanValue3, zBooleanValue4, tg1Var.h(), null, pw5Var);
            } else {
                b02Var = b02Var2;
                vu4VarC = lf8.c(tg1Var, wnVarC2);
            }
            vu4VarC.v0(tg1Var.k());
        } else {
            b02Var = b02Var2;
            pm3Var = pm3Var;
            vu4VarC = null;
        }
        if (d02.C.d(i3).booleanValue()) {
            if ((gw4Var.m & 512) == 512) {
                iB = gw4Var.B;
            }
            boolean zBooleanValue5 = d02.N.d(iB).booleanValue();
            boolean zBooleanValue6 = d02.O.d(iB).booleanValue();
            boolean zBooleanValue7 = d02.P.d(iB).booleanValue();
            wn wnVarC3 = pm3Var.c(gw4Var, iB, 4);
            if (zBooleanValue5) {
                vu4Var = vu4VarC;
                zu4 zu4Var = new zu4(tg1Var, wnVarC3, pc2.j((bw4) b02Var.d(iB)), gm7.a((fx4) b02Var3.d(iB)), !zBooleanValue5, zBooleanValue6, zBooleanValue7, tg1Var.h(), null, pw5Var);
                up6 up6Var = (up6) is0.Z0(xf1VarA.a(zu4Var, lq1.k, xf1VarA.b, xf1VarA.d, xf1VarA.e, xf1VarA.f).i.h(qp2.V(gw4Var.z), gw4Var, 4));
                if (up6Var == null) {
                    zu4.B(6);
                    throw null;
                }
                zu4Var.w = up6Var;
                zu4VarD = zu4Var;
                zh3Var = null;
            } else {
                vu4Var = vu4VarC;
                zh3Var = null;
                zu4VarD = lf8.d(tg1Var, wnVarC3);
            }
        } else {
            vu4Var = vu4VarC;
            zh3Var = null;
            zu4VarD = null;
        }
        if (d02.F.d(i3).booleanValue()) {
            z3 = false;
            tg1Var.y0(zh3Var, new lm3(pm3Var, gw4Var, tg1Var, false ? 1 : 0));
        } else {
            z3 = false;
        }
        f91 f91Var3 = xf1Var.c;
        if (f91Var3 instanceof uq3) {
            uq3Var = (uq3) f91Var3;
        } else {
            r0 = zh3Var;
        }
        if (r0 != 0) {
            r0 = uq3Var;
            objF0 = r0.f0();
        } else {
            r0 = uq3Var;
            objF0 = zh3Var;
        }
        if (objF0 == cq0.o) {
            tg1Var.y0(zh3Var, new lm3(pm3Var, gw4Var, tg1Var, z4 ? (byte) 1 : (byte) 0));
        }
        tg1Var.x0(vu4Var, zu4VarD, new by1(pm3Var.d(gw4Var, z3)), new by1(pm3Var.d(gw4Var, z4)));
        return tg1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [com.aibrowser.runtime.s43] */
    /* JADX WARN: Type inference failed for: r21v2 */
    public final List h(List list, d1 d1Var, int i) {
        int i2;
        rw4 rw4Var;
        wn zz3Var;
        pm3 pm3Var = this;
        xf1 xf1Var = pm3Var.a;
        ri1 ri1Var = xf1Var.d;
        zz zzVar = xf1Var.h;
        f91 f91Var = xf1Var.c;
        f91Var.getClass();
        ak0 ak0Var = (ak0) f91Var;
        f91 f91VarQ = ak0Var.q();
        f91VarQ.getClass();
        ix4 ix4VarA = pm3Var.a(f91VarQ);
        ArrayList arrayList = new ArrayList(js0.p0(list, 10));
        int i3 = 0;
        for (Object obj : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                qp2.l0();
                throw null;
            }
            zw4 zw4Var = (zw4) obj;
            int i5 = (zw4Var.m & 1) == 1 ? zw4Var.n : 0;
            if (ix4VarA == null || !d02.c.d(i5).booleanValue()) {
                i2 = i3;
                rw4Var = null;
                zz3Var = pm8.m;
            } else {
                i2 = i3;
                rw4Var = null;
                zz3Var = new zz3(xf1Var.a.a, new om3(pm3Var, ix4VarA, d1Var, i, i2, zw4Var, (byte) 0));
            }
            cv3 cv3VarB = or8.b(xf1Var.b, zw4Var.o);
            s43 s43VarM = zzVar.m(hm7.l(zw4Var, ri1Var));
            boolean zBooleanValue = d02.K.d(i5).booleanValue();
            boolean zBooleanValue2 = d02.L.d(i5).booleanValue();
            boolean zBooleanValue3 = d02.M.d(i5).booleanValue();
            int i6 = zw4Var.m;
            rw4 rw4VarA = (i6 & 16) == 16 ? zw4Var.r : (i6 & 32) == 32 ? ri1Var.a(zw4Var.s) : rw4Var;
            ?? M = rw4VarA != null ? zzVar.m(rw4VarA) : rw4Var;
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new up6(ak0Var, null, i2, zz3Var, cv3VarB, s43VarM, zBooleanValue, zBooleanValue2, zBooleanValue3, M, qw5.h));
            arrayList = arrayList2;
            i3 = i4;
            pm3Var = this;
        }
        return is0.j1(arrayList);
    }
}
