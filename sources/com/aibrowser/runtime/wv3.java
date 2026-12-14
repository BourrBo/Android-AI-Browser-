package com.aibrowser.runtime;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class wv3 {
    public final lw3 a;
    public final o6 b;
    public fw3 c;
    public Bundle d;
    public Bundle[] e;
    public final uw f = new uw();
    public final xy5 g;
    public final xy5 h;
    public final mz4 i;
    public final LinkedHashMap j;
    public final LinkedHashMap k;
    public final LinkedHashMap l;
    public final LinkedHashMap m;
    public od3 n;
    public ln3 o;
    public final ArrayList p;
    public cd3 q;
    public final uv3 r;
    public final qx3 s;
    public final LinkedHashMap t;
    public k82 u;
    public rn3 v;
    public final LinkedHashMap w;
    public int x;
    public final ArrayList y;
    public final lq5 z;

    public wv3(lw3 lw3Var, o6 o6Var) {
        this.a = lw3Var;
        this.b = o6Var;
        lq1 lq1Var = lq1.k;
        this.g = rl3.m(lq1Var);
        xy5 xy5VarM = rl3.m(lq1Var);
        this.h = xy5VarM;
        this.i = qp2.q(xy5VarM);
        this.j = new LinkedHashMap();
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.m = new LinkedHashMap();
        this.p = new ArrayList();
        this.q = cd3.l;
        this.r = new uv3(this, (byte) 0);
        this.s = new qx3();
        this.t = new LinkedHashMap();
        this.w = new LinkedHashMap();
        this.y = new ArrayList();
        this.z = y75.h(2, kd0.l);
    }

    public static bw3 d(int i, bw3 bw3Var, bw3 bw3Var2, boolean z) {
        if (bw3Var.l.a == i && (bw3Var2 == null || (bw3Var.equals(bw3Var2) && qp2.o(bw3Var.m, bw3Var2.m)))) {
            return bw3Var;
        }
        fw3 fw3Var = bw3Var instanceof fw3 ? (fw3) bw3Var : null;
        if (fw3Var == null) {
            fw3Var = bw3Var.m;
            fw3Var.getClass();
        }
        return fw3Var.p.c(i, fw3Var, bw3Var2, z);
    }

    public static /* synthetic */ void m(wv3 wv3Var, pv3 pv3Var) {
        wv3Var.l(pv3Var, false, new uw());
    }

    public final void a(bw3 bw3Var, Bundle bundle, pv3 pv3Var, List list) {
        Bundle bundle2;
        lw3 lw3Var;
        pv3 pv3Var2;
        fw3 fw3Var;
        lw3 lw3Var2;
        Object objPrevious;
        Object objPrevious2;
        bw3 bw3Var2 = pv3Var.l;
        boolean z = bw3Var2 instanceof d12;
        uw uwVar = this.f;
        if (!z) {
            while (!uwVar.isEmpty() && (((pv3) uwVar.last()).l instanceof d12) && k(((pv3) uwVar.last()).l.l.a, true, false)) {
            }
        }
        uw<pv3> uwVar2 = new uw();
        boolean z2 = bw3Var instanceof fw3;
        lw3 lw3Var3 = this.a;
        Object obj = null;
        if (z2) {
            bw3 bw3Var3 = bw3Var2;
            while (true) {
                bw3Var3.getClass();
                fw3 fw3Var2 = bw3Var3.m;
                if (fw3Var2 != null) {
                    ListIterator listIterator = list.listIterator(list.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            objPrevious2 = null;
                            break;
                        }
                        objPrevious2 = listIterator.previous();
                    } while (!qp2.o(((pv3) objPrevious2).l, fw3Var2));
                    pv3 pv3Var3 = (pv3) objPrevious2;
                    if (pv3Var3 == null) {
                        lw3 lw3Var4 = lw3Var3;
                        cw cwVar = lw3Var4.c;
                        cd3 cd3VarG = g();
                        ln3 ln3Var = this.o;
                        String strA = rr8.a();
                        cd3VarG.getClass();
                        lw3Var = lw3Var4;
                        pv3Var3 = new pv3(cwVar, fw3Var2, bundle, cd3VarG, ln3Var, strA, null);
                        bundle2 = bundle;
                    } else {
                        bundle2 = bundle;
                        lw3Var = lw3Var3;
                    }
                    uwVar2.addFirst(pv3Var3);
                    if (!uwVar.isEmpty() && ((pv3) uwVar.last()).l == fw3Var2) {
                        m(this, (pv3) uwVar.last());
                    }
                } else {
                    bundle2 = bundle;
                    lw3Var = lw3Var3;
                }
                if (fw3Var2 == null || fw3Var2 == bw3Var) {
                    break;
                }
                bw3Var3 = fw3Var2;
                lw3Var3 = lw3Var;
            }
        } else {
            bundle2 = bundle;
            lw3Var = lw3Var3;
        }
        bw3 bw3Var4 = uwVar2.isEmpty() ? bw3Var2 : ((pv3) uwVar2.first()).l;
        while (bw3Var4 != null && c(bw3Var4.l.a, bw3Var4) != bw3Var4) {
            fw3 fw3Var3 = bw3Var4.m;
            if (fw3Var3 != null) {
                Bundle bundle3 = (bundle2 == null || !bundle2.isEmpty()) ? bundle2 : null;
                ListIterator listIterator2 = list.listIterator(list.size());
                do {
                    if (!listIterator2.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator2.previous();
                } while (!qp2.o(((pv3) objPrevious).l, fw3Var3));
                pv3 pv3Var4 = (pv3) objPrevious;
                if (pv3Var4 == null) {
                    lw3Var2 = lw3Var;
                    cw cwVar2 = lw3Var2.c;
                    Bundle bundleA = fw3Var3.a(bundle3);
                    cd3 cd3VarG2 = g();
                    ln3 ln3Var2 = this.o;
                    String strA2 = rr8.a();
                    cd3VarG2.getClass();
                    fw3Var = fw3Var3;
                    pv3Var4 = new pv3(cwVar2, fw3Var, bundleA, cd3VarG2, ln3Var2, strA2, null);
                } else {
                    fw3Var = fw3Var3;
                    lw3Var2 = lw3Var;
                }
                uwVar2.addFirst(pv3Var4);
            } else {
                fw3Var = fw3Var3;
                lw3Var2 = lw3Var;
            }
            lw3Var = lw3Var2;
            bw3Var4 = fw3Var;
        }
        lw3 lw3Var5 = lw3Var;
        if (!uwVar2.isEmpty()) {
            bw3Var2 = ((pv3) uwVar2.first()).l;
        }
        while (!uwVar.isEmpty() && (((pv3) uwVar.last()).l instanceof fw3)) {
            bw3 bw3Var5 = ((pv3) uwVar.last()).l;
            bw3Var5.getClass();
            if (qp2.z(((fw3) bw3Var5).p.b, bw3Var2.l.a) != null) {
                break;
            } else {
                m(this, (pv3) uwVar.last());
            }
        }
        pv3 pv3Var5 = (pv3) uwVar.f();
        if (pv3Var5 == null) {
            pv3Var5 = (pv3) uwVar2.f();
        }
        if (!qp2.o(pv3Var5 != null ? pv3Var5.l : null, this.c)) {
            ListIterator listIterator3 = list.listIterator(list.size());
            while (listIterator3.hasPrevious()) {
                Object objPrevious3 = listIterator3.previous();
                bw3 bw3Var6 = ((pv3) objPrevious3).l;
                fw3 fw3Var4 = this.c;
                fw3Var4.getClass();
                if (qp2.o(bw3Var6, fw3Var4)) {
                    obj = objPrevious3;
                    break;
                }
            }
            pv3 pv3Var6 = (pv3) obj;
            if (pv3Var6 == null) {
                cw cwVar3 = lw3Var5.c;
                fw3 fw3Var5 = this.c;
                fw3Var5.getClass();
                fw3 fw3Var6 = this.c;
                fw3Var6.getClass();
                Bundle bundleA2 = fw3Var6.a(bundle2);
                cd3 cd3VarG3 = g();
                ln3 ln3Var3 = this.o;
                String strA3 = rr8.a();
                cd3VarG3.getClass();
                pv3Var2 = new pv3(cwVar3, fw3Var5, bundleA2, cd3VarG3, ln3Var3, strA3, null);
            } else {
                pv3Var2 = pv3Var6;
            }
            uwVar2.addFirst(pv3Var2);
        }
        for (pv3 pv3Var7 : uwVar2) {
            Object obj2 = this.t.get(this.s.b(pv3Var7.l.k));
            if (obj2 == null) {
                zu3.e(ps4.l("NavigatorBackStack for ", bw3Var.k, " should already be created"));
                return;
            }
            ((tv3) obj2).a(pv3Var7);
        }
        uwVar.addAll(uwVar2);
        uwVar.addLast(pv3Var);
        for (pv3 pv3Var8 : is0.U0(uwVar2, pv3Var)) {
            fw3 fw3Var7 = pv3Var8.l.m;
            if (fw3Var7 != null) {
                i(pv3Var8, e(fw3Var7.l.a));
            }
        }
    }

    public final boolean b() {
        uw uwVar;
        while (true) {
            uwVar = this.f;
            if (uwVar.isEmpty() || !(((pv3) uwVar.last()).l instanceof fw3)) {
                break;
            }
            m(this, (pv3) uwVar.last());
        }
        pv3 pv3Var = (pv3) uwVar.h();
        ArrayList arrayList = this.y;
        if (pv3Var != null) {
            arrayList.add(pv3Var);
        }
        this.x++;
        q();
        int i = this.x - 1;
        this.x = i;
        if (i == 0) {
            ArrayList<pv3> arrayListK1 = is0.k1(arrayList);
            arrayList.clear();
            for (pv3 pv3Var2 : arrayListK1) {
                Iterator it = is0.j1(this.p).iterator();
                if (it.hasNext()) {
                    ps4.w(it.next());
                    bw3 bw3Var = pv3Var2.l;
                    pv3Var2.b();
                    throw null;
                }
                this.z.B(pv3Var2);
            }
            ArrayList arrayList2 = new ArrayList(uwVar);
            xy5 xy5Var = this.g;
            xy5Var.getClass();
            xy5Var.j(null, arrayList2);
            ArrayList arrayListN = n();
            xy5 xy5Var2 = this.h;
            xy5Var2.getClass();
            xy5Var2.j(null, arrayListN);
        }
        return pv3Var != null;
    }

    public final bw3 c(int i, bw3 bw3Var) {
        bw3 bw3Var2;
        fw3 fw3Var = this.c;
        if (fw3Var == null) {
            return null;
        }
        if (fw3Var.l.a == i) {
            if (bw3Var == null) {
                return fw3Var;
            }
            if (qp2.o(fw3Var, bw3Var) && bw3Var.m == null) {
                return this.c;
            }
        }
        pv3 pv3Var = (pv3) this.f.h();
        if (pv3Var == null || (bw3Var2 = pv3Var.l) == null) {
            bw3Var2 = this.c;
            bw3Var2.getClass();
        }
        return d(i, bw3Var2, bw3Var, false);
    }

    public final pv3 e(int i) {
        Object objPrevious;
        uw uwVar = this.f;
        ListIterator<E> listIterator = uwVar.listIterator(uwVar.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((pv3) objPrevious).l.l.a != i);
        pv3 pv3Var = (pv3) objPrevious;
        if (pv3Var != null) {
            return pv3Var;
        }
        lw.g("No destination with ID ", i, " is on the NavController's back stack. The current destination is ", f());
        return null;
    }

    public final bw3 f() {
        pv3 pv3Var = (pv3) this.f.h();
        if (pv3Var != null) {
            return pv3Var.l;
        }
        return null;
    }

    public final cd3 g() {
        return this.n == null ? cd3.m : this.q;
    }

    public final fw3 h() {
        bw3 bw3Var;
        pv3 pv3Var = (pv3) this.f.h();
        if (pv3Var == null || (bw3Var = pv3Var.l) == null) {
            bw3Var = this.c;
            bw3Var.getClass();
        }
        fw3 fw3Var = bw3Var instanceof fw3 ? (fw3) bw3Var : null;
        if (fw3Var != null) {
            return fw3Var;
        }
        fw3 fw3Var2 = bw3Var.m;
        fw3Var2.getClass();
        return fw3Var2;
    }

    public final void i(pv3 pv3Var, pv3 pv3Var2) {
        this.j.put(pv3Var, pv3Var2);
        LinkedHashMap linkedHashMap = this.k;
        if (linkedHashMap.get(pv3Var2) == null) {
            linkedHashMap.put(pv3Var2, new jy());
        }
        Object obj = linkedHashMap.get(pv3Var2);
        obj.getClass();
        ((jy) obj).a.incrementAndGet();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x01b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x019a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0200 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x01f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:? A[LOOP:7: B:71:0x01e3->B:120:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x011b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0128 A[LOOP:4: B:49:0x0120->B:51:0x0128, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x0179  */
    /* JADX WARN: Code duplicated, block: B:57:0x0185  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e9 A[Catch: all -> 0x01fe, TryCatch #0 {all -> 0x01fe, blocks: (B:70:0x01cd, B:71:0x01e3, B:73:0x01e9, B:75:0x01f9, B:79:0x0201), top: B:101:0x01cd }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0211  */
    public final void j(bw3 bw3Var, Bundle bundle, yw3 yw3Var) {
        boolean z;
        int iNextIndex;
        bw3 bw3Var2;
        uw<pv3> uwVar;
        px3 px3VarB;
        bw3 bw3Var3;
        tv3 tv3VarB;
        ListIterator listIterator;
        int iNextIndex2;
        fw3 fw3Var;
        bw3Var.getClass();
        Iterator it = this.t.values().iterator();
        while (it.hasNext()) {
            ((tv3) it.next()).d = true;
        }
        i15 i15Var = new i15();
        boolean zK = (yw3Var == null || yw3Var.a() == -1) ? false : k(yw3Var.a(), yw3Var.b(), yw3Var.d());
        Bundle bundleA = bw3Var.a(bundle);
        if (yw3Var != null && yw3Var.e() && this.l.containsKey(Integer.valueOf(bw3Var.l.a))) {
            i15Var.k = o(bw3Var.l.a, bundleA, yw3Var);
            z = false;
        } else {
            if (yw3Var == null || !yw3Var.c()) {
                z = false;
            } else {
                pv3 pv3Var = (pv3) this.f.h();
                uw uwVar2 = this.f;
                ListIterator listIterator2 = uwVar2.listIterator(uwVar2.a());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        if (((pv3) listIterator2.previous()).l == bw3Var) {
                            iNextIndex = listIterator2.nextIndex();
                            break;
                        }
                    } else {
                        iNextIndex = -1;
                        break;
                    }
                }
                if (iNextIndex == -1) {
                    z = false;
                } else if (bw3Var instanceof fw3) {
                    int i = fw3.q;
                    List listQ = hn5.Q(new eg6(hn5.L((fw3) bw3Var, new ov3((byte) 5)), new ov3((byte) 1)));
                    if (this.f.m - iNextIndex == listQ.size()) {
                        uw uwVar3 = this.f;
                        List listSubList = uwVar3.subList(iNextIndex, uwVar3.m);
                        ArrayList arrayList = new ArrayList(js0.p0(listSubList, 10));
                        Iterator it2 = listSubList.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(Integer.valueOf(((pv3) it2.next()).l.l.a));
                        }
                        if (arrayList.equals(listQ)) {
                            uwVar = new uw();
                            while (qp2.Q(this.f) >= iNextIndex) {
                                pv3 pv3Var2 = (pv3) ns0.v0(this.f);
                                p(pv3Var2);
                                pv3 pv3Var3 = new pv3(pv3Var2.k, pv3Var2.l, pv3Var2.l.a(bundle), pv3Var2.n, pv3Var2.o, pv3Var2.p, pv3Var2.q);
                                cd3 cd3Var = pv3Var2.n;
                                cd3Var.getClass();
                                pv3Var3.n = cd3Var;
                                cd3 cd3Var2 = pv3Var2.w;
                                cd3Var2.getClass();
                                pv3Var3.w = cd3Var2;
                                pv3Var3.c();
                                uwVar.addFirst(pv3Var3);
                            }
                            for (pv3 pv3Var4 : uwVar) {
                                fw3Var = pv3Var4.l.m;
                                if (fw3Var != null) {
                                    i(pv3Var4, e(fw3Var.l.a));
                                }
                                this.f.addLast(pv3Var4);
                            }
                            for (pv3 pv3Var5 : uwVar) {
                                px3VarB = this.s.b(pv3Var5.l.k);
                                bw3Var3 = pv3Var5.l;
                                if (bw3Var3 == null) {
                                    bw3Var3 = null;
                                }
                                if (bw3Var3 == null) {
                                    ur8.a(new ov3((byte) 8));
                                    px3VarB.c(bw3Var3);
                                    tv3VarB = px3VarB.b();
                                    synchronized (tv3VarB.a) {
                                        try {
                                            ArrayList arrayListK1 = is0.k1((Collection) tv3VarB.e.k.getValue());
                                            listIterator = arrayListK1.listIterator(arrayListK1.size());
                                            while (true) {
                                                if (listIterator.hasPrevious()) {
                                                    if (((pv3) listIterator.previous()).p.equals(pv3Var5.p)) {
                                                        iNextIndex2 = listIterator.nextIndex();
                                                        break;
                                                    }
                                                } else {
                                                    iNextIndex2 = -1;
                                                    break;
                                                }
                                            }
                                            arrayListK1.set(iNextIndex2, pv3Var5);
                                            tv3VarB.b.j(null, arrayListK1);
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                            }
                            z = true;
                        }
                    }
                    z = false;
                } else if (pv3Var == null || (bw3Var2 = pv3Var.l) == null || bw3Var.l.a != bw3Var2.l.a) {
                    z = false;
                } else {
                    uwVar = new uw();
                    while (qp2.Q(this.f) >= iNextIndex) {
                        pv3 pv3Var6 = (pv3) ns0.v0(this.f);
                        p(pv3Var6);
                        pv3 pv3Var7 = new pv3(pv3Var6.k, pv3Var6.l, pv3Var6.l.a(bundle), pv3Var6.n, pv3Var6.o, pv3Var6.p, pv3Var6.q);
                        cd3 cd3Var3 = pv3Var6.n;
                        cd3Var3.getClass();
                        pv3Var7.n = cd3Var3;
                        cd3 cd3Var4 = pv3Var6.w;
                        cd3Var4.getClass();
                        pv3Var7.w = cd3Var4;
                        pv3Var7.c();
                        uwVar.addFirst(pv3Var7);
                    }
                    while (r0.hasNext()) {
                        fw3Var = pv3Var4.l.m;
                        if (fw3Var != null) {
                            i(pv3Var4, e(fw3Var.l.a));
                        }
                        this.f.addLast(pv3Var4);
                    }
                    while (r0.hasNext()) {
                        px3VarB = this.s.b(pv3Var5.l.k);
                        bw3Var3 = pv3Var5.l;
                        if (bw3Var3 == null) {
                            bw3Var3 = null;
                        }
                        if (bw3Var3 == null) {
                            ur8.a(new ov3((byte) 8));
                            px3VarB.c(bw3Var3);
                            tv3VarB = px3VarB.b();
                            synchronized (tv3VarB.a) {
                                ArrayList arrayListK2 = is0.k1((Collection) tv3VarB.e.k.getValue());
                                listIterator = arrayListK2.listIterator(arrayListK2.size());
                                while (true) {
                                    if (listIterator.hasPrevious()) {
                                        if (((pv3) listIterator.previous()).p.equals(pv3Var5.p)) {
                                            iNextIndex2 = listIterator.nextIndex();
                                            break;
                                        }
                                    } else {
                                        iNextIndex2 = -1;
                                        break;
                                    }
                                }
                                arrayListK2.set(iNextIndex2, pv3Var5);
                                tv3VarB.b.j(null, arrayListK2);
                            }
                        }
                    }
                    z = true;
                }
            }
            if (!z) {
                cw cwVar = this.a.c;
                cd3 cd3VarG = g();
                ln3 ln3Var = this.o;
                String strA = rr8.a();
                cd3VarG.getClass();
                pv3 pv3Var8 = new pv3(cwVar, bw3Var, bundleA, cd3VarG, ln3Var, strA, null);
                px3 px3VarB2 = this.s.b(bw3Var.k);
                List listV = qp2.V(pv3Var8);
                this.u = new wb0(i15Var, this, bw3Var, bundleA, (byte) 10);
                px3VarB2.d(listV, yw3Var);
                this.u = null;
            }
        }
        this.b.a();
        Iterator it3 = this.t.values().iterator();
        while (it3.hasNext()) {
            ((tv3) it3.next()).d = false;
        }
        if (zK || i15Var.k || z) {
            b();
        } else {
            q();
        }
    }

    public final boolean k(int i, boolean z, boolean z2) {
        bw3 bw3Var;
        final wv3 wv3Var;
        boolean z3;
        ew3 ew3Var;
        uw uwVar = this.f;
        final byte b = 0;
        if (uwVar.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = is0.X0(uwVar).iterator();
        do {
            if (!it.hasNext()) {
                bw3Var = null;
                break;
            }
            bw3Var = ((pv3) it.next()).l;
            String str = bw3Var.k;
            ew3Var = bw3Var.l;
            px3 px3VarB = this.s.b(str);
            if (z || ew3Var.a != i) {
                arrayList.add(px3VarB);
            }
        } while (ew3Var.a != i);
        if (bw3Var == null) {
            int i2 = bw3.o;
            cq8.a("Ignoring popBackStack to destination " + hw2.k(this.a.c, i) + " as it was not found on the current back stack");
            return false;
        }
        i15 i15Var = new i15();
        uw uwVar2 = new uw();
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                wv3Var = this;
                z3 = z2;
                break;
            }
            px3 px3Var = (px3) it2.next();
            i15 i15Var2 = new i15();
            pv3 pv3Var = (pv3) uwVar.last();
            wv3Var = this;
            z3 = z2;
            rn3 rn3Var = new rn3(i15Var2, i15Var, wv3Var, z3, uwVar2);
            px3Var.getClass();
            pv3Var.getClass();
            wv3Var.v = rn3Var;
            px3Var.e(pv3Var, z3);
            wv3Var.v = null;
            if (!i15Var2.k) {
                break;
            }
            this = wv3Var;
            z2 = z3;
        }
        if (z3) {
            LinkedHashMap linkedHashMap = wv3Var.l;
            if (!z) {
                Iterator it3 = new nj1(hn5.L(bw3Var, new ov3((byte) 3)), new k82(wv3Var) { // from class: com.aibrowser.runtime.vv3
                    public final /* synthetic */ wv3 l;

                    {
                        this.l = wv3Var;
                    }

                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj) {
                        boolean zContainsKey;
                        byte b2 = b;
                        wv3 wv3Var2 = this.l;
                        bw3 bw3Var2 = (bw3) obj;
                        switch (b2) {
                            case 0:
                                bw3Var2.getClass();
                                zContainsKey = wv3Var2.l.containsKey(Integer.valueOf(bw3Var2.l.a));
                                break;
                            default:
                                bw3Var2.getClass();
                                zContainsKey = wv3Var2.l.containsKey(Integer.valueOf(bw3Var2.l.a));
                                break;
                        }
                        return Boolean.valueOf(!zContainsKey);
                    }
                }).iterator();
                while (true) {
                    ez1 ez1Var = (ez1) it3;
                    if (!ez1Var.hasNext()) {
                        break;
                    }
                    Integer numValueOf = Integer.valueOf(((bw3) ez1Var.next()).l.a);
                    sv3 sv3Var = (sv3) uwVar2.f();
                    linkedHashMap.put(numValueOf, sv3Var != null ? (String) sv3Var.a.c : null);
                }
            }
            if (!uwVar2.isEmpty()) {
                zg zgVar = ((sv3) uwVar2.first()).a;
                String str2 = (String) zgVar.c;
                final byte b2 = 1;
                Iterator it4 = new nj1(hn5.L(wv3Var.c(zgVar.b, null), new ov3((byte) 4)), new k82(wv3Var) { // from class: com.aibrowser.runtime.vv3
                    public final /* synthetic */ wv3 l;

                    {
                        this.l = wv3Var;
                    }

                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj) {
                        boolean zContainsKey;
                        byte b3 = b2;
                        wv3 wv3Var2 = this.l;
                        bw3 bw3Var2 = (bw3) obj;
                        switch (b3) {
                            case 0:
                                bw3Var2.getClass();
                                zContainsKey = wv3Var2.l.containsKey(Integer.valueOf(bw3Var2.l.a));
                                break;
                            default:
                                bw3Var2.getClass();
                                zContainsKey = wv3Var2.l.containsKey(Integer.valueOf(bw3Var2.l.a));
                                break;
                        }
                        return Boolean.valueOf(!zContainsKey);
                    }
                }).iterator();
                while (true) {
                    ez1 ez1Var2 = (ez1) it4;
                    if (!ez1Var2.hasNext()) {
                        break;
                    }
                    linkedHashMap.put(Integer.valueOf(((bw3) ez1Var2.next()).l.a), str2);
                }
                if (linkedHashMap.values().contains(str2)) {
                    wv3Var.m.put(str2, uwVar2);
                }
            }
        }
        wv3Var.b.a();
        return i15Var.k;
    }

    public final void l(pv3 pv3Var, boolean z, uw uwVar) {
        ln3 ln3Var;
        Set set;
        pv3Var.getClass();
        uw uwVar2 = this.f;
        pv3 pv3Var2 = (pv3) uwVar2.last();
        if (!qp2.o(pv3Var2, pv3Var)) {
            zu3.j("Attempted to pop ", pv3Var.l, ", which is not the top of the back stack (", pv3Var2.l, ")");
            return;
        }
        ns0.v0(uwVar2);
        tv3 tv3Var = (tv3) this.t.get(this.s.b(pv3Var2.l.k));
        boolean z2 = true;
        if ((tv3Var == null || (set = (Set) tv3Var.f.k.getValue()) == null || !set.contains(pv3Var2)) && !this.k.containsKey(pv3Var2)) {
            z2 = false;
        }
        cd3 cd3Var = pv3Var2.u.i;
        cd3 cd3Var2 = cd3.m;
        if (cd3Var.compareTo(cd3Var2) >= 0) {
            if (z) {
                pv3Var2.w = cd3Var2;
                pv3Var2.c();
                uwVar.addFirst(new sv3(pv3Var2));
            }
            if (z2) {
                pv3Var2.w = cd3Var2;
                pv3Var2.c();
            } else {
                pv3Var2.w = cd3.k;
                pv3Var2.c();
                p(pv3Var2);
            }
        }
        if (z || z2 || (ln3Var = this.o) == null) {
            return;
        }
        ln3Var.g(pv3Var2.p);
    }

    public final ArrayList n() {
        cd3 cd3Var;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.t.values().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            cd3Var = cd3.n;
            if (!zHasNext) {
                break;
            }
            Iterable iterable = (Iterable) ((tv3) it.next()).f.k.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                pv3 pv3Var = (pv3) obj;
                if (!arrayList.contains(pv3Var) && pv3Var.w.compareTo(cd3Var) < 0) {
                    arrayList2.add(obj);
                }
            }
            ns0.s0(arrayList, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : this.f) {
            pv3 pv3Var2 = (pv3) obj2;
            if (!arrayList.contains(pv3Var2) && pv3Var2.w.compareTo(cd3Var) >= 0) {
                arrayList3.add(obj2);
            }
        }
        ns0.s0(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (!(((pv3) obj3).l instanceof fw3)) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    public final boolean o(int i, Bundle bundle, yw3 yw3Var) {
        bw3 bw3Var;
        pv3 pv3Var;
        bw3 bw3Var2;
        Bundle bundle2;
        Integer numValueOf = Integer.valueOf(i);
        LinkedHashMap linkedHashMap = this.l;
        if (!linkedHashMap.containsKey(numValueOf)) {
            return false;
        }
        String str = (String) linkedHashMap.get(Integer.valueOf(i));
        Collection collectionValues = linkedHashMap.values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            if (qp2.o((String) it.next(), str)) {
                it.remove();
            }
        }
        uw<sv3> uwVar = (uw) pj6.Q(this.m).remove(str);
        cw cwVar = this.a.c;
        ArrayList arrayList = new ArrayList();
        pv3 pv3Var2 = (pv3) this.f.h();
        if ((pv3Var2 == null || (bw3Var = pv3Var2.l) == null) && (bw3Var = this.c) == null) {
            lw.r("You must call setGraph() before calling getGraph()");
            return false;
        }
        if (uwVar != null) {
            for (sv3 sv3Var : uwVar) {
                zg zgVar = sv3Var.a;
                zg zgVar2 = sv3Var.a;
                bw3 bw3VarD = d(zgVar.b, bw3Var, null, true);
                if (bw3VarD == null) {
                    int i2 = bw3.o;
                    zu3.p("Restore State failed: destination ", hw2.k(cwVar, zgVar2.b), " cannot be found from the current destination ", bw3Var);
                    return false;
                }
                cd3 cd3VarG = g();
                ln3 ln3Var = this.o;
                cwVar.getClass();
                cd3VarG.getClass();
                Bundle bundle3 = (Bundle) zgVar2.d;
                if (bundle3 != null) {
                    Context context = cwVar.a;
                    bundle3.setClassLoader(context != null ? context.getClassLoader() : null);
                    bundle2 = bundle3;
                } else {
                    bundle2 = null;
                }
                arrayList.add(new pv3(cwVar, bw3VarD, bundle2, cd3VarG, ln3Var, (String) zgVar2.c, (Bundle) zgVar2.e));
                bw3Var = bw3VarD;
            }
        }
        ArrayList<List> arrayList2 = new ArrayList();
        ArrayList<pv3> arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            if (!(((pv3) obj).l instanceof fw3)) {
                arrayList3.add(obj);
            }
        }
        for (pv3 pv3Var3 : arrayList3) {
            List list = (List) is0.O0(arrayList2);
            if (qp2.o((list == null || (pv3Var = (pv3) is0.N0(list)) == null || (bw3Var2 = pv3Var.l) == null) ? null : bw3Var2.k, pv3Var3.l.k)) {
                list.add(pv3Var3);
            } else {
                arrayList2.add(qp2.Y(pv3Var3));
            }
        }
        i15 i15Var = new i15();
        for (List list2 : arrayList2) {
            px3 px3VarB = this.s.b(((pv3) is0.D0(list2)).l.k);
            ArrayList arrayList4 = arrayList;
            this.u = new kg(i15Var, arrayList4, new k15(), this, bundle, (byte) 5);
            px3VarB.d(list2, yw3Var);
            this.u = null;
            arrayList = arrayList4;
        }
        return i15Var.k;
    }

    public final void p(pv3 pv3Var) {
        pv3Var.getClass();
        pv3 pv3Var2 = (pv3) this.j.remove(pv3Var);
        if (pv3Var2 == null) {
            return;
        }
        LinkedHashMap linkedHashMap = this.k;
        jy jyVar = (jy) linkedHashMap.get(pv3Var2);
        Integer numValueOf = jyVar != null ? Integer.valueOf(jyVar.a.decrementAndGet()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            tv3 tv3Var = (tv3) this.t.get(this.s.b(pv3Var2.l.k));
            if (tv3Var != null) {
                tv3Var.c(pv3Var2);
            }
            linkedHashMap.remove(pv3Var2);
        }
    }

    public final void q() {
        jy jyVar;
        Set set;
        ArrayList<pv3> arrayListK1 = is0.k1(this.f);
        if (arrayListK1.isEmpty()) {
            return;
        }
        ArrayList arrayListY = qp2.Y(((pv3) is0.N0(arrayListK1)).l);
        ArrayList arrayList = new ArrayList();
        if (is0.N0(arrayListY) instanceof d12) {
            Iterator it = is0.X0(arrayListK1).iterator();
            while (it.hasNext()) {
                bw3 bw3Var = ((pv3) it.next()).l;
                arrayList.add(bw3Var);
                if (!(bw3Var instanceof d12) && !(bw3Var instanceof fw3)) {
                    break;
                }
            }
        }
        HashMap map = new HashMap();
        for (pv3 pv3Var : is0.X0(arrayListK1)) {
            cd3 cd3Var = pv3Var.w;
            bw3 bw3Var2 = pv3Var.l;
            bw3 bw3Var3 = (bw3) is0.F0(arrayListY);
            cd3 cd3Var2 = cd3.o;
            cd3 cd3Var3 = cd3.n;
            if (bw3Var3 != null && bw3Var3.l.a == bw3Var2.l.a) {
                if (cd3Var != cd3Var2) {
                    tv3 tv3Var = (tv3) this.t.get(this.s.b(pv3Var.l.k));
                    if (qp2.o((tv3Var == null || (set = (Set) tv3Var.f.k.getValue()) == null) ? null : Boolean.valueOf(set.contains(pv3Var)), Boolean.TRUE) || ((jyVar = (jy) this.k.get(pv3Var)) != null && jyVar.a.get() == 0)) {
                        map.put(pv3Var, cd3Var3);
                    } else {
                        map.put(pv3Var, cd3Var2);
                    }
                }
                bw3 bw3Var4 = (bw3) is0.F0(arrayList);
                if (bw3Var4 != null && bw3Var4.l.a == bw3Var2.l.a) {
                    ns0.u0(arrayList);
                }
                ns0.u0(arrayListY);
                fw3 fw3Var = bw3Var2.m;
                if (fw3Var != null) {
                    arrayListY.add(fw3Var);
                }
            } else if (arrayList.isEmpty() || bw3Var2.l.a != ((bw3) is0.D0(arrayList)).l.a) {
                pv3Var.w = cd3.m;
                pv3Var.c();
            } else {
                bw3 bw3Var5 = (bw3) ns0.u0(arrayList);
                if (cd3Var == cd3Var2) {
                    pv3Var.w = cd3Var3;
                    pv3Var.c();
                } else if (cd3Var != cd3Var3) {
                    map.put(pv3Var, cd3Var3);
                }
                fw3 fw3Var2 = bw3Var5.m;
                if (fw3Var2 != null && !arrayList.contains(fw3Var2)) {
                    arrayList.add(fw3Var2);
                }
            }
        }
        for (pv3 pv3Var2 : arrayListK1) {
            cd3 cd3Var4 = (cd3) map.get(pv3Var2);
            if (cd3Var4 != null) {
                pv3Var2.getClass();
                pv3Var2.w = cd3Var4;
                pv3Var2.c();
            } else {
                pv3Var2.c();
            }
        }
    }
}
