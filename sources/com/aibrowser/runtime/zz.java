package com.aibrowser.runtime;

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zz implements k33 {
    public final /* synthetic */ byte k;
    public Object l;
    public Object m;
    public Object n;
    public Object o;
    public Object p;
    public Object q;
    public Object r;

    /* JADX WARN: Multi-variable type inference failed */
    public zz(xf1 xf1Var, zz zzVar, List list, String str, String str2) {
        Map linkedHashMap;
        this.k = (byte) 2;
        list.getClass();
        this.l = xf1Var;
        this.m = zzVar;
        this.q = str;
        this.n = str2;
        ci3 ci3Var = xf1Var.a.a;
        int i = 0;
        this.o = ci3Var.c(new cj6(this, 0 == true ? 1 : 0));
        this.p = ci3Var.c(new cj6(this, (byte) 1));
        if (list.isEmpty()) {
            linkedHashMap = mq1.k;
        } else {
            linkedHashMap = new LinkedHashMap();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ww4 ww4Var = (ww4) it.next();
                linkedHashMap.put(Integer.valueOf(ww4Var.n), new wg1((xf1) this.l, ww4Var, i));
                i++;
            }
        }
        this.r = linkedHashMap;
    }

    public static zr5 a(zr5 zr5Var, s43 s43Var) {
        y23 y23VarE = u98.e(zr5Var);
        wn annotations = zr5Var.getAnnotations();
        s43 s43VarF = xj8.f(zr5Var);
        List listD = xj8.d(zr5Var);
        List listB0 = is0.B0(1, xj8.g(zr5Var));
        ArrayList arrayList = new ArrayList(js0.p0(listB0, 10));
        Iterator it = listB0.iterator();
        while (it.hasNext()) {
            arrayList.add(((zj6) it.next()).b());
        }
        return xj8.b(y23VarE, annotations, s43VarF, listD, arrayList, s43Var, true).s0(zr5Var.p0());
    }

    public static final ArrayList i(rw4 rw4Var, zz zzVar) {
        List list = rw4Var.n;
        list.getClass();
        rw4 rw4VarF = hm7.f(rw4Var, ((xf1) zzVar.l).d);
        Iterable iterableI = rw4VarF != null ? i(rw4VarF, zzVar) : null;
        if (iterableI == null) {
            iterableI = lq1.k;
        }
        return is0.T0(list, iterableI);
    }

    public static ui6 j(List list, wn wnVar) {
        ui6 ui6VarB0;
        ArrayList arrayList = new ArrayList(js0.p0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((sb1) it.next()).getClass();
            if (wnVar.isEmpty()) {
                ui6.l.getClass();
                ui6VarB0 = ui6.m;
            } else {
                d14 d14Var = ui6.l;
                List listV = qp2.V(new zn(wnVar));
                d14Var.getClass();
                ui6VarB0 = d14.B0(listV);
            }
            arrayList.add(ui6VarB0);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ns0.s0(arrayList2, (Iterable) it2.next());
        }
        ui6.l.getClass();
        return d14.B0(arrayList2);
    }

    public static final uq3 o(zz zzVar, rw4 rw4Var, int i) {
        xf1 xf1Var = (xf1) zzVar.l;
        aq0 aq0VarA = or8.a(xf1Var.b, i);
        eg6 eg6Var = new eg6(hn5.L(rw4Var, new cj6(zzVar, (byte) 2)), dj6.l);
        ArrayList arrayList = new ArrayList();
        Iterator it = eg6Var.iterator();
        while (true) {
            dg6 dg6Var = (dg6) it;
            if (!dg6Var.hasNext()) {
                break;
            }
            arrayList.add(dg6Var.next());
        }
        Iterator it2 = hn5.L(aq0VarA, ej6.r).iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            it2.next();
            i2++;
            if (i2 < 0) {
                qp2.k0();
                throw null;
            }
        }
        while (arrayList.size() < i2) {
            arrayList.add(0);
        }
        return xf1Var.a.l.w(aq0VarA, arrayList);
    }

    @Override // com.aibrowser.runtime.k33
    public void b() {
        lc lcVar = (lc) this.n;
        aq0 aq0Var = (aq0) this.p;
        HashMap map = (HashMap) this.m;
        boolean z = false;
        if (aq0Var.equals(jx5.b)) {
            Object obj = map.get(cv3.e("value"));
            sy2 sy2Var = obj instanceof sy2 ? (sy2) obj : null;
            if (sy2Var != null) {
                Object obj2 = sy2Var.a;
                qy2 qy2Var = obj2 instanceof qy2 ? (qy2) obj2 : null;
                if (qy2Var != null) {
                    z = lcVar.z(qy2Var.a.a);
                }
            }
        }
        if (z || lcVar.z(aq0Var)) {
            return;
        }
        ((List) this.q).add(new kn(((uq3) this.o).Z(), map, (qw5) this.r));
    }

    public List c() {
        return is0.j1(((Map) this.r).values());
    }

    public tj6 d(int i) {
        tj6 tj6Var = (tj6) ((Map) this.r).get(Integer.valueOf(i));
        if (tj6Var != null) {
            return tj6Var;
        }
        zz zzVar = (zz) this.m;
        if (zzVar != null) {
            return zzVar.d(i);
        }
        return null;
    }

    public void e(h00 h00Var, int i) {
        Iterable iterable;
        sz szVar;
        String str;
        sm0 sm0VarH;
        String str2;
        Integer numValueOf;
        zz zzVar;
        zg6 zg6VarA = ((no3) this.m).a(h00Var.a);
        za5 za5Var = (za5) this.q;
        int i2 = 0;
        Iterable iterable2 = (Iterable) za5Var.j(new d14((byte) 27, this, h00Var, false));
        if (iterable2.iterator().hasNext()) {
            if (zg6VarA == null) {
                dq8.a("Uploader", "Unknown backend for %s, deleting event batch for it...", h00Var);
                szVar = new sz(-1L, 3);
                iterable = iterable2;
            } else {
                ArrayList<xz> arrayList = new ArrayList();
                Iterator it = iterable2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((e00) it.next()).c);
                }
                byte[] bArr = h00Var.b;
                tm0 tm0Var = (tm0) zg6VarA;
                HashMap map = new HashMap();
                for (xz xzVar : arrayList) {
                    String str3 = xzVar.a;
                    if (map.containsKey(str3)) {
                        ((List) map.get(str3)).add(xzVar);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(xzVar);
                        map.put(str3, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    xz xzVar2 = (xz) ((List) entry.getValue()).get(i2);
                    cy4 cy4Var = cy4.k;
                    long jA = tm0Var.f.a();
                    long jA2 = tm0Var.e.a();
                    uz uzVar = new uz(new rz(Integer.valueOf(xzVar2.b("sdk-version")), xzVar2.a("model"), xzVar2.a("hardware"), xzVar2.a("device"), xzVar2.a("product"), xzVar2.a("os-uild"), xzVar2.a("manufacturer"), xzVar2.a("fingerprint"), xzVar2.a("locale"), xzVar2.a("country"), xzVar2.a("mcc_mnc"), xzVar2.a("application_build")));
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused) {
                        str2 = (String) entry.getKey();
                        numValueOf = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (xz xzVar3 : (List) entry.getValue()) {
                        yq1 yq1Var = xzVar3.c;
                        cr1 cr1Var = yq1Var.a;
                        byte[] bArr2 = yq1Var.b;
                        Iterable iterable3 = iterable2;
                        if (cr1Var.equals(new cr1("proto"))) {
                            zzVar = new zz((byte) 0);
                            zzVar.p = bArr2;
                        } else {
                            if (cr1Var.equals(new cr1("json"))) {
                                String str4 = new String(bArr2, Charset.forName("UTF-8"));
                                zz zzVar2 = new zz((byte) 0);
                                zzVar2.q = str4;
                                zzVar = zzVar2;
                            } else {
                                Log.w("TransportRuntime.CctTransportBackend", "Received event of unsupported encoding " + cr1Var + ". Skipping...");
                            }
                            iterable2 = iterable3;
                        }
                        ArrayList arrayList5 = arrayList3;
                        zzVar.l = Long.valueOf(xzVar3.d);
                        zzVar.m = Long.valueOf(xzVar3.e);
                        String str5 = (String) xzVar3.f.get("tz-offset");
                        zzVar.n = Long.valueOf(str5 == null ? 0L : Long.valueOf(str5).longValue());
                        zzVar.r = new d00((iy3) iy3.k.get(xzVar3.b("net-type")), (hy3) hy3.k.get(xzVar3.b("mobile-subtype")));
                        Integer num = xzVar3.b;
                        if (num != null) {
                            zzVar.o = num;
                        }
                        String strConcat = ((Long) zzVar.l) == null ? " eventTimeMs" : "";
                        if (((Long) zzVar.m) == null) {
                            strConcat = strConcat.concat(" eventUptimeMs");
                        }
                        if (((Long) zzVar.n) == null) {
                            strConcat = strConcat.concat(" timezoneOffsetSeconds");
                        }
                        if (!strConcat.isEmpty()) {
                            lw.r("Missing required properties:".concat(strConcat));
                            return;
                        } else {
                            arrayList4.add(new a00(((Long) zzVar.l).longValue(), (Integer) zzVar.o, ((Long) zzVar.m).longValue(), (byte[]) zzVar.p, (String) zzVar.q, ((Long) zzVar.n).longValue(), (d00) zzVar.r));
                            arrayList3 = arrayList5;
                            iterable2 = iterable3;
                        }
                    }
                    arrayList3.add(new b00(jA, jA2, uzVar, numValueOf, str2, arrayList4));
                    i2 = 0;
                    iterable2 = iterable2;
                }
                iterable = iterable2;
                tz tzVar = new tz(arrayList3);
                URL urlB = tm0Var.d;
                if (bArr != null) {
                    try {
                        cg0 cg0VarA = cg0.a(bArr);
                        str = cg0VarA.b;
                        if (str == null) {
                            str = null;
                        }
                        urlB = tm0.b(cg0VarA.a);
                    } catch (IllegalArgumentException unused2) {
                        szVar = new sz(-1L, 3);
                    }
                } else {
                    str = null;
                }
                try {
                    oz5 oz5Var = new oz5(urlB, tzVar, str, (byte) 8);
                    sj3 sj3Var = new sj3(tm0Var, (byte) 10);
                    int i3 = 5;
                    do {
                        sm0VarH = sj3Var.h(oz5Var);
                        URL url = (URL) sm0VarH.c;
                        if (url != null) {
                            dq8.a("CctTransportBackend", "Following redirect to: %s", url);
                            oz5Var = new oz5(url, (tz) oz5Var.m, (String) oz5Var.n, (byte) 8);
                        } else {
                            oz5Var = null;
                        }
                        if (oz5Var == null) {
                            break;
                        } else {
                            i3--;
                        }
                    } while (i3 >= 1);
                    int i4 = sm0VarH.b;
                    if (i4 == 200) {
                        szVar = new sz(sm0VarH.a, 1);
                    } else if (i4 >= 500 || i4 == 404) {
                        szVar = new sz(-1L, 2);
                    } else {
                        try {
                            szVar = new sz(-1L, 3);
                        } catch (IOException e) {
                            e = e;
                            Log.e("TransportRuntime.CctTransportBackend", "Could not make request to the backend", e);
                            szVar = new sz(-1L, 2);
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                }
            }
            za5Var.j(new h93(this, szVar, iterable, h00Var, i));
        }
    }

    @Override // com.aibrowser.runtime.k33
    public k33 f(aq0 aq0Var, cv3 cv3Var) {
        ArrayList arrayList = new ArrayList();
        return new rr(((lc) this.l).A(aq0Var, qw5.h, arrayList), this, cv3Var, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0291  */
    /* JADX WARN: Code duplicated, block: B:103:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:105:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:106:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:107:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:110:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:112:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:117:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:122:0x0304  */
    /* JADX WARN: Code duplicated, block: B:129:0x0321  */
    /* JADX WARN: Code duplicated, block: B:130:0x0326  */
    /* JADX WARN: Code duplicated, block: B:133:0x0332  */
    /* JADX WARN: Code duplicated, block: B:140:0x0358  */
    /* JADX WARN: Code duplicated, block: B:141:0x035b  */
    /* JADX WARN: Code duplicated, block: B:143:0x035f  */
    /* JADX WARN: Code duplicated, block: B:144:0x0364  */
    /* JADX WARN: Code duplicated, block: B:147:0x036e  */
    /* JADX WARN: Code duplicated, block: B:148:0x0373  */
    /* JADX WARN: Code duplicated, block: B:150:0x0379  */
    /* JADX WARN: Code duplicated, block: B:151:0x0385  */
    /* JADX WARN: Code duplicated, block: B:152:0x0387  */
    /* JADX WARN: Code duplicated, block: B:154:0x0399  */
    /* JADX WARN: Code duplicated, block: B:156:0x039f  */
    /* JADX WARN: Code duplicated, block: B:157:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:161:0x03af  */
    /* JADX WARN: Code duplicated, block: B:162:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:164:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:165:0x03be  */
    /* JADX WARN: Code duplicated, block: B:167:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:169:0x03cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:171:0x01f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x019c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0112  */
    /* JADX WARN: Code duplicated, block: B:46:0x012b  */
    /* JADX WARN: Code duplicated, block: B:49:0x015e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0166  */
    /* JADX WARN: Code duplicated, block: B:53:0x017b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x017d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0189  */
    /* JADX WARN: Code duplicated, block: B:56:0x018f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0198 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x019a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x019f  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:68:0x01af  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:74:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:78:0x01de  */
    public zr5 g(rw4 rw4Var, boolean z) {
        zi6 zi6VarD;
        pq0 pq0VarO;
        Object next;
        ui6 ui6VarJ;
        ArrayList arrayList;
        int i;
        List listJ1;
        boolean zBooleanValue;
        boolean z2;
        zr5 zr5VarC;
        dc1 dc1VarI0;
        int size;
        zr5 zr5VarC2;
        pq0 pq0VarA;
        o92 o92VarE;
        zj6 zj6Var;
        s43 s43VarB;
        pq0 pq0VarA2;
        c62 c62VarG;
        s43 s43VarB2;
        ak0 ak0Var;
        c62 c62VarC;
        int size2;
        int i2;
        rw4 rw4VarA;
        int i3;
        pw4 pw4Var;
        tj6 tj6Var;
        ow4 ow4Var;
        int iOrdinal;
        yp6 yp6Var;
        int i4;
        rw4 rw4VarA2;
        Object jy5Var;
        xf1 xf1Var = (xf1) this.l;
        ri1 ri1Var = xf1Var.d;
        f91 f91Var = xf1Var.c;
        wf1 wf1Var = xf1Var.a;
        rw4Var.getClass();
        if (rw4Var.p()) {
            if (or8.a(xf1Var.b, rw4Var.s).c) {
                xf1Var.a.g.getClass();
            }
        } else if ((rw4Var.m & 128) == 128) {
            if (or8.a(xf1Var.b, rw4Var.v).c) {
                xf1Var.a.g.getClass();
            }
        }
        if (!rw4Var.p()) {
            int i5 = rw4Var.m;
            if ((i5 & 32) == 32) {
                pq0VarO = d(rw4Var.t);
                if (pq0VarO == null) {
                    xu1 xu1Var = xu1.a;
                    zi6VarD = xu1.d(vu1.y, String.valueOf(rw4Var.t), (String) this.n);
                }
            } else if ((i5 & 64) == 64) {
                String string = xf1Var.b.getString(rw4Var.u);
                Iterator it = c().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!qp2.o(((tj6) next).getName().b(), string));
                tj6 tj6Var2 = (tj6) next;
                if (tj6Var2 == null) {
                    xu1 xu1Var2 = xu1.a;
                    zi6VarD = xu1.d(vu1.z, string, f91Var.toString());
                } else {
                    pq0VarO = tj6Var2;
                }
            } else if ((i5 & 128) == 128) {
                pq0VarO = (pq0) ((el1) this.p).A(Integer.valueOf(rw4Var.v));
                if (pq0VarO == null) {
                    pq0VarO = o(this, rw4Var, rw4Var.v);
                }
            } else {
                xu1 xu1Var3 = xu1.a;
                zi6VarD = xu1.d(vu1.B, new String[0]);
            }
            boolean z3 = true;
            if (xu1.f(zi6VarD.A())) {
                xu1 xu1Var4 = xu1.a;
                return xu1.e(vu1.G, lq1.k, zi6VarD, (String[]) Arrays.copyOf(new String[]{zi6VarD.toString()}, 1));
            }
            yf1 yf1Var = new yf1(wf1Var.a, new h2((byte) 25, this, rw4Var, false));
            ui6VarJ = j(wf1Var.r, yf1Var);
            ArrayList arrayListI = i(rw4Var, this);
            arrayList = new ArrayList(js0.p0(arrayListI, 10));
            i = 0;
            for (Object obj : arrayListI) {
                i3 = i + 1;
                if (i >= 0) {
                    qp2.l0();
                    throw null;
                }
                pw4Var = (pw4) obj;
                List listG = zi6VarD.g();
                listG.getClass();
                tj6Var = (tj6) is0.G0(i, listG);
                ow4Var = pw4Var.m;
                if (ow4Var == ow4.STAR) {
                    ow4Var.getClass();
                    iOrdinal = ow4Var.ordinal();
                    if (iOrdinal != 0) {
                        yp6Var = yp6.n;
                    } else if (iOrdinal != 1) {
                        yp6Var = yp6.o;
                    } else {
                        if (iOrdinal != 2) {
                            if (iOrdinal != 3) {
                                bv1.p();
                                return null;
                            }
                            zu3.v("Only IN, OUT and INV are supported. Actual argument: ", ow4Var);
                            return null;
                        }
                        yp6Var = yp6.m;
                    }
                    i4 = pw4Var.l;
                    if ((i4 & 2) == 2) {
                        rw4VarA2 = pw4Var.n;
                    } else if ((i4 & 4) == 4) {
                        rw4VarA2 = ri1Var.a(pw4Var.o);
                    } else {
                        rw4VarA2 = null;
                    }
                    if (rw4VarA2 == null) {
                        jy5Var = new jy5(xu1.c(vu1.L, pw4Var.toString()));
                    } else {
                        jy5Var = new jy5(m(rw4VarA2), yp6Var);
                    }
                } else if (tj6Var == null) {
                    jy5Var = new iy5(wf1Var.b.f());
                } else {
                    jy5Var = new jy5(tj6Var);
                }
                arrayList.add(jy5Var);
                i = i3;
            }
            listJ1 = is0.j1(arrayList);
            pq0 pq0VarA3 = zi6VarD.A();
            if (z || !(pq0VarA3 instanceof vg1)) {
                zBooleanValue = d02.a.d(rw4Var.A).booleanValue();
                z2 = rw4Var.o;
                if (zBooleanValue) {
                    size = zi6VarD.g().size() - listJ1.size();
                    if (size == 0) {
                        zr5VarC2 = yo8.c(ui6VarJ, zi6VarD, listJ1, z2);
                        pq0VarA = zr5VarC2.o0().A();
                        if (pq0VarA == null && (pq0VarA instanceof uq3) && y23.J(pq0VarA)) {
                            int i6 = tf1.a;
                            d62 d62VarF = rf1.f(pq0VarA);
                            d62VarF.getClass();
                            o92VarE = xj8.e(d62VarF);
                        } else {
                            o92VarE = null;
                        }
                        if (qp2.o(o92VarE, k92.d) || (zj6Var = (zj6) is0.O0(xj8.g(zr5VarC2))) == null || (s43VarB = zj6Var.b()) == null) {
                            zr5VarC2 = null;
                        } else {
                            pq0VarA2 = s43VarB.o0().A();
                            if (pq0VarA2 != null) {
                                c62VarG = tf1.g(pq0VarA2);
                            } else {
                                c62VarG = null;
                            }
                            if (s43VarB.m0().size() == 1 && (qp2.o(c62VarG, ey5.g) || qp2.o(c62VarG, fj6.a))) {
                                s43VarB2 = ((zj6) is0.Z0(s43VarB.m0())).b();
                                s43VarB2.getClass();
                                if (f91Var instanceof ak0) {
                                    ak0Var = (ak0) f91Var;
                                } else {
                                    ak0Var = null;
                                }
                                if (ak0Var != null) {
                                    c62VarC = tf1.c(ak0Var);
                                } else {
                                    c62VarC = null;
                                }
                                if (qp2.o(c62VarC, v26.a)) {
                                    zr5VarC2 = a(zr5VarC2, s43VarB2);
                                } else {
                                    zr5VarC2 = a(zr5VarC2, s43VarB2);
                                }
                            }
                        }
                    } else if (size != 1 && (size2 = listJ1.size() - 1) >= 0) {
                        zi6 zi6VarM = zi6VarD.f().w(size2).m();
                        zi6VarM.getClass();
                        zr5VarC2 = yo8.c(ui6VarJ, zi6VarM, listJ1, z2);
                    } else {
                        zr5VarC2 = null;
                    }
                    if (zr5VarC2 == null) {
                        xu1 xu1Var5 = xu1.a;
                        zr5VarC = xu1.e(vu1.A, listJ1, zi6VarD, new String[0]);
                    } else {
                        zr5VarC = zr5VarC2;
                    }
                } else {
                    zr5VarC = yo8.c(ui6VarJ, zi6VarD, listJ1, z2);
                    if (d02.b.d(rw4Var.A).booleanValue()) {
                        dc1VarI0 = pm8.I0(zr5VarC, true);
                        if (dc1VarI0 == null) {
                            zu3.u("null DefinitelyNotNullType for '", zr5VarC);
                            return null;
                        }
                        zr5VarC = dc1VarI0;
                    }
                }
            } else {
                vg1 vg1Var = (vg1) pq0VarA3;
                pw5 pw5Var = new pw5((byte) 2);
                List listG2 = vg1Var.r.g();
                ArrayList arrayList2 = new ArrayList(js0.p0(listG2, 10));
                Iterator it2 = listG2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((tj6) it2.next()).s0());
                }
                o oVar = new o(null, vg1Var, listJ1, il3.X(is0.p1(arrayList2, listJ1)), (byte) 22);
                ui6.l.getClass();
                ui6 ui6Var = ui6.m;
                ui6Var.getClass();
                zr5 zr5VarE = pw5Var.e(oVar, ui6Var, false, 0, true);
                List list = wf1Var.r;
                ArrayList arrayListR0 = is0.R0(yf1Var, zr5VarE.getAnnotations());
                ui6 ui6VarJ2 = j(list, arrayListR0.isEmpty() ? pm8.m : new yn(arrayListR0, (byte) 0));
                if (!lk6.e(zr5VarE) && !rw4Var.o) {
                    z3 = false;
                }
                zr5VarC = zr5VarE.s0(z3).u0(ui6VarJ2);
            }
            i2 = rw4Var.m;
            if ((i2 & 1024) == 1024) {
                rw4VarA = rw4Var.y;
            } else if ((i2 & 2048) == 2048) {
                rw4VarA = ri1Var.a(rw4Var.z);
            } else {
                rw4VarA = null;
            }
            if (rw4VarA != null) {
                return kw7.d(zr5VarC, g(rw4VarA, false));
            }
            return zr5VarC;
        }
        pq0VarO = (pq0) ((el1) this.o).A(Integer.valueOf(rw4Var.s));
        if (pq0VarO == null) {
            pq0VarO = o(this, rw4Var, rw4Var.s);
        }
        zi6VarD = pq0VarO.m();
        zi6VarD.getClass();
        boolean z4 = true;
        if (xu1.f(zi6VarD.A())) {
            xu1 xu1Var6 = xu1.a;
            return xu1.e(vu1.G, lq1.k, zi6VarD, (String[]) Arrays.copyOf(new String[]{zi6VarD.toString()}, 1));
        }
        yf1 yf1Var2 = new yf1(wf1Var.a, new h2((byte) 25, this, rw4Var, false));
        ui6VarJ = j(wf1Var.r, yf1Var2);
        ArrayList arrayListI2 = i(rw4Var, this);
        arrayList = new ArrayList(js0.p0(arrayListI2, 10));
        i = 0;
        while (r10.hasNext()) {
            i3 = i + 1;
            if (i >= 0) {
                qp2.l0();
                throw null;
            }
            pw4Var = (pw4) obj;
            List listG3 = zi6VarD.g();
            listG3.getClass();
            tj6Var = (tj6) is0.G0(i, listG3);
            ow4Var = pw4Var.m;
            if (ow4Var == ow4.STAR) {
                ow4Var.getClass();
                iOrdinal = ow4Var.ordinal();
                if (iOrdinal != 0) {
                    yp6Var = yp6.n;
                } else if (iOrdinal != 1) {
                    yp6Var = yp6.o;
                } else {
                    if (iOrdinal != 2) {
                        if (iOrdinal != 3) {
                            bv1.p();
                            return null;
                        }
                        zu3.v("Only IN, OUT and INV are supported. Actual argument: ", ow4Var);
                        return null;
                    }
                    yp6Var = yp6.m;
                }
                i4 = pw4Var.l;
                if ((i4 & 2) == 2) {
                    rw4VarA2 = pw4Var.n;
                } else if ((i4 & 4) == 4) {
                    rw4VarA2 = ri1Var.a(pw4Var.o);
                } else {
                    rw4VarA2 = null;
                }
                if (rw4VarA2 == null) {
                    jy5Var = new jy5(xu1.c(vu1.L, pw4Var.toString()));
                } else {
                    jy5Var = new jy5(m(rw4VarA2), yp6Var);
                }
            } else if (tj6Var == null) {
                jy5Var = new iy5(wf1Var.b.f());
            } else {
                jy5Var = new jy5(tj6Var);
            }
            arrayList.add(jy5Var);
            i = i3;
        }
        listJ1 = is0.j1(arrayList);
        pq0 pq0VarA4 = zi6VarD.A();
        if (z) {
            zBooleanValue = d02.a.d(rw4Var.A).booleanValue();
            z2 = rw4Var.o;
            if (zBooleanValue) {
                size = zi6VarD.g().size() - listJ1.size();
                if (size == 0) {
                    zr5VarC2 = yo8.c(ui6VarJ, zi6VarD, listJ1, z2);
                    pq0VarA = zr5VarC2.o0().A();
                    if (pq0VarA == null) {
                        o92VarE = null;
                    } else {
                        o92VarE = null;
                    }
                    if (qp2.o(o92VarE, k92.d)) {
                        zr5VarC2 = null;
                    } else {
                        pq0VarA2 = s43VarB.o0().A();
                        if (pq0VarA2 != null) {
                            c62VarG = tf1.g(pq0VarA2);
                        } else {
                            c62VarG = null;
                        }
                        if (s43VarB.m0().size() == 1) {
                            s43VarB2 = ((zj6) is0.Z0(s43VarB.m0())).b();
                            s43VarB2.getClass();
                            if (f91Var instanceof ak0) {
                                ak0Var = (ak0) f91Var;
                            } else {
                                ak0Var = null;
                            }
                            if (ak0Var != null) {
                                c62VarC = tf1.c(ak0Var);
                            } else {
                                c62VarC = null;
                            }
                            if (qp2.o(c62VarC, v26.a)) {
                                zr5VarC2 = a(zr5VarC2, s43VarB2);
                            } else {
                                zr5VarC2 = a(zr5VarC2, s43VarB2);
                            }
                        }
                    }
                } else if (size != 1) {
                    zr5VarC2 = null;
                } else {
                    zi6 zi6VarM2 = zi6VarD.f().w(size2).m();
                    zi6VarM2.getClass();
                    zr5VarC2 = yo8.c(ui6VarJ, zi6VarM2, listJ1, z2);
                }
                if (zr5VarC2 == null) {
                    xu1 xu1Var7 = xu1.a;
                    zr5VarC = xu1.e(vu1.A, listJ1, zi6VarD, new String[0]);
                } else {
                    zr5VarC = zr5VarC2;
                }
            } else {
                zr5VarC = yo8.c(ui6VarJ, zi6VarD, listJ1, z2);
                if (d02.b.d(rw4Var.A).booleanValue()) {
                    dc1VarI0 = pm8.I0(zr5VarC, true);
                    if (dc1VarI0 == null) {
                        zu3.u("null DefinitelyNotNullType for '", zr5VarC);
                        return null;
                    }
                    zr5VarC = dc1VarI0;
                }
            }
        } else {
            zBooleanValue = d02.a.d(rw4Var.A).booleanValue();
            z2 = rw4Var.o;
            if (zBooleanValue) {
                size = zi6VarD.g().size() - listJ1.size();
                if (size == 0) {
                    zr5VarC2 = yo8.c(ui6VarJ, zi6VarD, listJ1, z2);
                    pq0VarA = zr5VarC2.o0().A();
                    if (pq0VarA == null) {
                        o92VarE = null;
                    } else {
                        o92VarE = null;
                    }
                    if (qp2.o(o92VarE, k92.d)) {
                        zr5VarC2 = null;
                    } else {
                        pq0VarA2 = s43VarB.o0().A();
                        if (pq0VarA2 != null) {
                            c62VarG = tf1.g(pq0VarA2);
                        } else {
                            c62VarG = null;
                        }
                        if (s43VarB.m0().size() == 1) {
                            s43VarB2 = ((zj6) is0.Z0(s43VarB.m0())).b();
                            s43VarB2.getClass();
                            if (f91Var instanceof ak0) {
                                ak0Var = (ak0) f91Var;
                            } else {
                                ak0Var = null;
                            }
                            if (ak0Var != null) {
                                c62VarC = tf1.c(ak0Var);
                            } else {
                                c62VarC = null;
                            }
                            if (qp2.o(c62VarC, v26.a)) {
                                zr5VarC2 = a(zr5VarC2, s43VarB2);
                            } else {
                                zr5VarC2 = a(zr5VarC2, s43VarB2);
                            }
                        }
                    }
                } else if (size != 1) {
                    zr5VarC2 = null;
                } else {
                    zi6 zi6VarM3 = zi6VarD.f().w(size2).m();
                    zi6VarM3.getClass();
                    zr5VarC2 = yo8.c(ui6VarJ, zi6VarM3, listJ1, z2);
                }
                if (zr5VarC2 == null) {
                    xu1 xu1Var8 = xu1.a;
                    zr5VarC = xu1.e(vu1.A, listJ1, zi6VarD, new String[0]);
                } else {
                    zr5VarC = zr5VarC2;
                }
            } else {
                zr5VarC = yo8.c(ui6VarJ, zi6VarD, listJ1, z2);
                if (d02.b.d(rw4Var.A).booleanValue()) {
                    dc1VarI0 = pm8.I0(zr5VarC, true);
                    if (dc1VarI0 == null) {
                        zu3.u("null DefinitelyNotNullType for '", zr5VarC);
                        return null;
                    }
                    zr5VarC = dc1VarI0;
                }
            }
        }
        i2 = rw4Var.m;
        if ((i2 & 1024) == 1024) {
            rw4VarA = rw4Var.y;
        } else if ((i2 & 2048) == 2048) {
            rw4VarA = ri1Var.a(rw4Var.z);
        } else {
            rw4VarA = null;
        }
        if (rw4VarA != null) {
            return kw7.d(zr5VarC, g(rw4VarA, false));
        }
        return zr5VarC;
    }

    @Override // com.aibrowser.runtime.k33
    public void h(cv3 cv3Var, Object obj) {
        rz0 rz0VarG0 = pm8.G0((yq3) ((lc) this.l).m, obj);
        if (rz0VarG0 == null) {
            rz0VarG0 = new yu1("Unsupported annotation argument: " + cv3Var);
        }
        ((HashMap) this.m).put(cv3Var, rz0VarG0);
    }

    @Override // com.aibrowser.runtime.k33
    public void k(cv3 cv3Var, dq0 dq0Var) {
        ((HashMap) this.m).put(cv3Var, new sy2(new qy2(dq0Var)));
    }

    @Override // com.aibrowser.runtime.k33
    public l33 l(cv3 cv3Var) {
        return new o((lc) this.l, cv3Var, this);
    }

    public s43 m(rw4 rw4Var) {
        rw4 rw4VarA;
        xf1 xf1Var = (xf1) this.l;
        rw4Var.getClass();
        if ((rw4Var.m & 2) != 2) {
            return g(rw4Var, true);
        }
        String string = xf1Var.b.getString(rw4Var.p);
        zr5 zr5VarG = g(rw4Var, true);
        ri1 ri1Var = xf1Var.d;
        int i = rw4Var.m;
        if ((i & 4) == 4) {
            rw4VarA = rw4Var.q;
        } else {
            rw4VarA = (i & 8) == 8 ? ri1Var.a(rw4Var.r) : null;
        }
        rw4VarA.getClass();
        return xf1Var.a.j.h(rw4Var, string, zr5VarG, g(rw4VarA, true));
    }

    @Override // com.aibrowser.runtime.k33
    public void n(cv3 cv3Var, aq0 aq0Var, cv3 cv3Var2) {
        ((HashMap) this.m).put(cv3Var, new bu1(aq0Var, cv3Var2));
    }

    public String toString() {
        switch (this.k) {
            case 2:
                String str = (String) this.q;
                zz zzVar = (zz) this.m;
                return str.concat(zzVar == null ? "" : ". Child of ".concat((String) zzVar.q));
            default:
                return super.toString();
        }
    }

    public /* synthetic */ zz(byte b) {
        this.k = b;
    }

    public zz(Context context, no3 no3Var, za5 za5Var, oz5 oz5Var, Executor executor, za5 za5Var2, jr0 jr0Var) {
        this.k = (byte) 3;
        this.l = context;
        this.m = no3Var;
        this.n = za5Var;
        this.o = oz5Var;
        this.p = executor;
        this.q = za5Var2;
        this.r = jr0Var;
    }

    public zz(lc lcVar, uq3 uq3Var, aq0 aq0Var, List list, qw5 qw5Var) {
        this.k = (byte) 1;
        this.n = lcVar;
        this.o = uq3Var;
        this.p = aq0Var;
        this.q = list;
        this.r = qw5Var;
        this.l = lcVar;
        this.m = new HashMap();
    }
}
