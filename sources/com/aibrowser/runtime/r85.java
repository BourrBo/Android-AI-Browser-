package com.aibrowser.runtime;

import com.aibrowser.core.database.AiBrowserDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r85 extends x26 implements k82 {
    public List k;
    public List l;
    public List m;
    public List n;
    public List o;
    public ArrayList p;
    public byte q;
    public final /* synthetic */ ln3 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r85(ln3 ln3Var, g11 g11Var) {
        super(1, g11Var);
        this.r = ln3Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return ((r85) create((g11) obj)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new r85(this.r, g11Var);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00b0 A[LOOP:6: B:17:0x00aa->B:19:0x00b0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:27:0x00fa A[LOOP:5: B:25:0x00f4->B:27:0x00fa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x012d A[PHI: r2 r3 r4
  0x012d: PHI (r2v19 java.lang.Object) = (r2v16 java.lang.Object), (r2v26 java.lang.Object) binds: [B:29:0x0129, B:10:0x0068] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r3v4 java.util.List) = (r3v21 java.util.List), (r3v6 java.util.List) binds: [B:29:0x0129, B:10:0x0068] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r4v6 java.util.List) = (r4v4 java.util.List), (r4v8 java.util.List) binds: [B:29:0x0129, B:10:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x0142 A[LOOP:4: B:32:0x013c->B:34:0x0142, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x0189  */
    /* JADX WARN: Code duplicated, block: B:42:0x01a6 A[LOOP:3: B:40:0x01a0->B:42:0x01a6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x0208  */
    /* JADX WARN: Code duplicated, block: B:50:0x0220 A[LOOP:2: B:48:0x021a->B:50:0x0220, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x0257  */
    /* JADX WARN: Code duplicated, block: B:58:0x0275 A[LOOP:1: B:56:0x026f->B:58:0x0275, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:66:0x02f0 A[LOOP:0: B:64:0x02ea->B:66:0x02f0, LOOP_END] */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        Object objC;
        ArrayList arrayList;
        Object objC2;
        List list;
        ArrayList arrayList2;
        Object objC3;
        List list2;
        ArrayList arrayList3;
        Object objB;
        List list3;
        List list4;
        List list5;
        ArrayList arrayList4;
        Iterator it;
        AiBrowserDatabase aiBrowserDatabase;
        Object objC4;
        List list6;
        List list7;
        ArrayList arrayList5;
        Object objC5;
        List list8;
        List list9;
        List list10;
        List list11;
        ArrayList arrayList6;
        Iterator it2;
        Object objC6;
        List list12;
        List list13;
        ArrayList arrayList7;
        List list14;
        List list15;
        ArrayList arrayList8;
        Iterator it3;
        List list16;
        AiBrowserDatabase aiBrowserDatabase2 = (AiBrowserDatabase) this.r.l;
        byte b = this.q;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                et2.M(obj);
                r50 r50VarO = aiBrowserDatabase2.o();
                this.q = (byte) 1;
                objC = le8.c(this, new o20((byte) 3), r50VarO.a, true, false);
                if (objC != e31Var) {
                    Iterable<s50> iterable = (Iterable) objC;
                    arrayList = new ArrayList(js0.p0(iterable, 10));
                    for (s50 s50Var : iterable) {
                        arrayList.add(new mq4(s50Var.b, s50Var.c, s50Var.d, s50Var.e));
                    }
                    xe2 xe2VarQ = aiBrowserDatabase2.q();
                    this.k = arrayList;
                    this.q = (byte) 2;
                    objC2 = le8.c(this, new vm0((byte) 22), xe2VarQ.a, true, false);
                    if (objC2 != e31Var) {
                        list = arrayList;
                        Iterable<ze2> iterable2 = (Iterable) objC2;
                        arrayList2 = new ArrayList(js0.p0(iterable2, 10));
                        for (ze2 ze2Var : iterable2) {
                            arrayList2.add(new uq4(ze2Var.b, ze2Var.c, ze2Var.d, ze2Var.e));
                        }
                        g46 g46VarZ = aiBrowserDatabase2.z();
                        this.k = list;
                        this.l = arrayList2;
                        this.q = (byte) 3;
                        objC3 = le8.c(this, new xn5((byte) 12), g46VarZ.a, true, false);
                        list2 = arrayList2;
                        if (objC3 != e31Var) {
                            Iterable<h46> iterable3 = (Iterable) objC3;
                            arrayList3 = new ArrayList(js0.p0(iterable3, 10));
                            for (h46 h46Var : iterable3) {
                                String str = h46Var.a;
                                String str2 = h46Var.b;
                                arrayList3.add(new jr4(h46Var.d, h46Var.c, h46Var.e, str, str2));
                            }
                            e46 e46VarY = aiBrowserDatabase2.y();
                            this.k = list;
                            this.l = list2;
                            this.m = arrayList3;
                            this.q = (byte) 4;
                            objB = ke8.b(this, new xn5((byte) 11), e46VarY.a, true, false);
                            if (objB != e31Var) {
                                List list17 = list;
                                list3 = list2;
                                list4 = arrayList3;
                                list5 = list17;
                                Iterable iterable4 = (Iterable) objB;
                                arrayList4 = new ArrayList(js0.p0(iterable4, 10));
                                it = iterable4.iterator();
                                while (it.hasNext()) {
                                    f46 f46Var = (f46) it.next();
                                    arrayList4.add(new gr4(f46Var.a, f46Var.b, f46Var.c, f46Var.d, f46Var.e, f46Var.f, f46Var.g, f46Var.h, f46Var.i));
                                    it = it;
                                    aiBrowserDatabase2 = aiBrowserDatabase2;
                                }
                                aiBrowserDatabase = aiBrowserDatabase2;
                                wg5 wg5VarW = aiBrowserDatabase.w();
                                this.k = list5;
                                this.l = list3;
                                this.m = list4;
                                this.n = arrayList4;
                                this.q = (byte) 5;
                                objC4 = le8.c(this, new uc5((byte) 11), wg5VarW.a, true, false);
                                if (objC4 != e31Var) {
                                    list6 = arrayList4;
                                    list7 = list3;
                                    Iterable<xg5> iterable5 = (Iterable) objC4;
                                    arrayList5 = new ArrayList(js0.p0(iterable5, 10));
                                    for (xg5 xg5Var : iterable5) {
                                        arrayList5.add(new ar4(xg5Var.b, xg5Var.c));
                                    }
                                    cj5 cj5VarX = aiBrowserDatabase.x();
                                    this.k = list5;
                                    this.l = list7;
                                    this.m = list4;
                                    this.n = list6;
                                    this.o = arrayList5;
                                    this.q = (byte) 6;
                                    objC5 = le8.c(this, new uc5((byte) 19), cj5VarX.a, true, false);
                                    if (objC5 != e31Var) {
                                        List list18 = list4;
                                        list8 = list6;
                                        list9 = arrayList5;
                                        list10 = list7;
                                        list11 = list18;
                                        Iterable iterable6 = (Iterable) objC5;
                                        arrayList6 = new ArrayList(js0.p0(iterable6, 10));
                                        for (it2 = iterable6.iterator(); it2.hasNext(); it2 = it2) {
                                            ej5 ej5Var = (ej5) it2.next();
                                            arrayList6.add(new dr4(ej5Var.a, ej5Var.b, ej5Var.c, ej5Var.d, ej5Var.e, ej5Var.f, ej5Var.g, ej5Var.h, ej5Var.i));
                                        }
                                        bu6 bu6VarA = aiBrowserDatabase.A();
                                        this.k = list5;
                                        this.l = list10;
                                        this.m = list11;
                                        this.n = list8;
                                        this.o = list9;
                                        this.p = arrayList6;
                                        this.q = (byte) 7;
                                        objC6 = le8.c(this, new ak6((byte) 29), bu6VarA.a, true, false);
                                        if (objC6 != e31Var) {
                                            List list19 = list10;
                                            list12 = list8;
                                            list13 = list19;
                                            arrayList7 = arrayList6;
                                            list14 = list9;
                                            list15 = list5;
                                            Iterable iterable7 = (Iterable) objC6;
                                            arrayList8 = new ArrayList(js0.p0(iterable7, 10));
                                            it3 = iterable7.iterator();
                                            list16 = list13;
                                            while (it3.hasNext()) {
                                                fu6 fu6Var = (fu6) it3.next();
                                                arrayList8.add(new mr4(fu6Var.a, fu6Var.b, fu6Var.c, fu6Var.d, fu6Var.e, fu6Var.f, fu6Var.g, fu6Var.h, fu6Var.i, fu6Var.j));
                                                it3 = it3;
                                                list15 = list15;
                                                list16 = list16;
                                            }
                                            return new qq4(list15, list16, list11, list12, list14, arrayList7, arrayList8);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return e31Var;
            case 1:
                et2.M(obj);
                objC = obj;
                Iterable<s50> iterable8 = (Iterable) objC;
                arrayList = new ArrayList(js0.p0(iterable8, 10));
                while (r2.hasNext()) {
                    arrayList.add(new mq4(s50Var.b, s50Var.c, s50Var.d, s50Var.e));
                }
                xe2 xe2VarQ2 = aiBrowserDatabase2.q();
                this.k = arrayList;
                this.q = (byte) 2;
                objC2 = le8.c(this, new vm0((byte) 22), xe2VarQ2.a, true, false);
                if (objC2 != e31Var) {
                    list = arrayList;
                    Iterable<ze2> iterable9 = (Iterable) objC2;
                    arrayList2 = new ArrayList(js0.p0(iterable9, 10));
                    while (r2.hasNext()) {
                        arrayList2.add(new uq4(ze2Var.b, ze2Var.c, ze2Var.d, ze2Var.e));
                    }
                    g46 g46VarZ2 = aiBrowserDatabase2.z();
                    this.k = list;
                    this.l = arrayList2;
                    this.q = (byte) 3;
                    objC3 = le8.c(this, new xn5((byte) 12), g46VarZ2.a, true, false);
                    list2 = arrayList2;
                    if (objC3 != e31Var) {
                        Iterable<h46> iterable10 = (Iterable) objC3;
                        arrayList3 = new ArrayList(js0.p0(iterable10, 10));
                        while (r2.hasNext()) {
                            String str3 = h46Var.a;
                            String str4 = h46Var.b;
                            arrayList3.add(new jr4(h46Var.d, h46Var.c, h46Var.e, str3, str4));
                        }
                        e46 e46VarY2 = aiBrowserDatabase2.y();
                        this.k = list;
                        this.l = list2;
                        this.m = arrayList3;
                        this.q = (byte) 4;
                        objB = ke8.b(this, new xn5((byte) 11), e46VarY2.a, true, false);
                        if (objB != e31Var) {
                            List list110 = list;
                            list3 = list2;
                            list4 = arrayList3;
                            list5 = list110;
                            Iterable iterable11 = (Iterable) objB;
                            arrayList4 = new ArrayList(js0.p0(iterable11, 10));
                            it = iterable11.iterator();
                            while (it.hasNext()) {
                                f46 f46Var2 = (f46) it.next();
                                arrayList4.add(new gr4(f46Var2.a, f46Var2.b, f46Var2.c, f46Var2.d, f46Var2.e, f46Var2.f, f46Var2.g, f46Var2.h, f46Var2.i));
                                it = it;
                                aiBrowserDatabase2 = aiBrowserDatabase2;
                            }
                            aiBrowserDatabase = aiBrowserDatabase2;
                            wg5 wg5VarW2 = aiBrowserDatabase.w();
                            this.k = list5;
                            this.l = list3;
                            this.m = list4;
                            this.n = arrayList4;
                            this.q = (byte) 5;
                            objC4 = le8.c(this, new uc5((byte) 11), wg5VarW2.a, true, false);
                            if (objC4 != e31Var) {
                                list6 = arrayList4;
                                list7 = list3;
                                Iterable<xg5> iterable12 = (Iterable) objC4;
                                arrayList5 = new ArrayList(js0.p0(iterable12, 10));
                                while (r1.hasNext()) {
                                    arrayList5.add(new ar4(xg5Var.b, xg5Var.c));
                                }
                                cj5 cj5VarX2 = aiBrowserDatabase.x();
                                this.k = list5;
                                this.l = list7;
                                this.m = list4;
                                this.n = list6;
                                this.o = arrayList5;
                                this.q = (byte) 6;
                                objC5 = le8.c(this, new uc5((byte) 19), cj5VarX2.a, true, false);
                                if (objC5 != e31Var) {
                                    List list111 = list4;
                                    list8 = list6;
                                    list9 = arrayList5;
                                    list10 = list7;
                                    list11 = list111;
                                    Iterable iterable13 = (Iterable) objC5;
                                    arrayList6 = new ArrayList(js0.p0(iterable13, 10));
                                    while (it2.hasNext()) {
                                        ej5 ej5Var2 = (ej5) it2.next();
                                        arrayList6.add(new dr4(ej5Var2.a, ej5Var2.b, ej5Var2.c, ej5Var2.d, ej5Var2.e, ej5Var2.f, ej5Var2.g, ej5Var2.h, ej5Var2.i));
                                    }
                                    bu6 bu6VarA2 = aiBrowserDatabase.A();
                                    this.k = list5;
                                    this.l = list10;
                                    this.m = list11;
                                    this.n = list8;
                                    this.o = list9;
                                    this.p = arrayList6;
                                    this.q = (byte) 7;
                                    objC6 = le8.c(this, new ak6((byte) 29), bu6VarA2.a, true, false);
                                    if (objC6 != e31Var) {
                                        List list112 = list10;
                                        list12 = list8;
                                        list13 = list112;
                                        arrayList7 = arrayList6;
                                        list14 = list9;
                                        list15 = list5;
                                        Iterable iterable14 = (Iterable) objC6;
                                        arrayList8 = new ArrayList(js0.p0(iterable14, 10));
                                        it3 = iterable14.iterator();
                                        list16 = list13;
                                        while (it3.hasNext()) {
                                            fu6 fu6Var2 = (fu6) it3.next();
                                            arrayList8.add(new mr4(fu6Var2.a, fu6Var2.b, fu6Var2.c, fu6Var2.d, fu6Var2.e, fu6Var2.f, fu6Var2.g, fu6Var2.h, fu6Var2.i, fu6Var2.j));
                                            it3 = it3;
                                            list15 = list15;
                                            list16 = list16;
                                        }
                                        return new qq4(list15, list16, list11, list12, list14, arrayList7, arrayList8);
                                    }
                                }
                            }
                        }
                    }
                }
                return e31Var;
            case 2:
                List list20 = this.k;
                et2.M(obj);
                list = list20;
                objC2 = obj;
                Iterable<ze2> iterable15 = (Iterable) objC2;
                arrayList2 = new ArrayList(js0.p0(iterable15, 10));
                while (r2.hasNext()) {
                    arrayList2.add(new uq4(ze2Var.b, ze2Var.c, ze2Var.d, ze2Var.e));
                }
                g46 g46VarZ3 = aiBrowserDatabase2.z();
                this.k = list;
                this.l = arrayList2;
                this.q = (byte) 3;
                objC3 = le8.c(this, new xn5((byte) 12), g46VarZ3.a, true, false);
                list2 = arrayList2;
                if (objC3 != e31Var) {
                    Iterable<h46> iterable16 = (Iterable) objC3;
                    arrayList3 = new ArrayList(js0.p0(iterable16, 10));
                    while (r2.hasNext()) {
                        String str5 = h46Var.a;
                        String str6 = h46Var.b;
                        arrayList3.add(new jr4(h46Var.d, h46Var.c, h46Var.e, str5, str6));
                    }
                    e46 e46VarY3 = aiBrowserDatabase2.y();
                    this.k = list;
                    this.l = list2;
                    this.m = arrayList3;
                    this.q = (byte) 4;
                    objB = ke8.b(this, new xn5((byte) 11), e46VarY3.a, true, false);
                    if (objB != e31Var) {
                        List list113 = list;
                        list3 = list2;
                        list4 = arrayList3;
                        list5 = list113;
                        Iterable iterable17 = (Iterable) objB;
                        arrayList4 = new ArrayList(js0.p0(iterable17, 10));
                        it = iterable17.iterator();
                        while (it.hasNext()) {
                            f46 f46Var3 = (f46) it.next();
                            arrayList4.add(new gr4(f46Var3.a, f46Var3.b, f46Var3.c, f46Var3.d, f46Var3.e, f46Var3.f, f46Var3.g, f46Var3.h, f46Var3.i));
                            it = it;
                            aiBrowserDatabase2 = aiBrowserDatabase2;
                        }
                        aiBrowserDatabase = aiBrowserDatabase2;
                        wg5 wg5VarW3 = aiBrowserDatabase.w();
                        this.k = list5;
                        this.l = list3;
                        this.m = list4;
                        this.n = arrayList4;
                        this.q = (byte) 5;
                        objC4 = le8.c(this, new uc5((byte) 11), wg5VarW3.a, true, false);
                        if (objC4 != e31Var) {
                            list6 = arrayList4;
                            list7 = list3;
                            Iterable<xg5> iterable18 = (Iterable) objC4;
                            arrayList5 = new ArrayList(js0.p0(iterable18, 10));
                            while (r1.hasNext()) {
                                arrayList5.add(new ar4(xg5Var.b, xg5Var.c));
                            }
                            cj5 cj5VarX3 = aiBrowserDatabase.x();
                            this.k = list5;
                            this.l = list7;
                            this.m = list4;
                            this.n = list6;
                            this.o = arrayList5;
                            this.q = (byte) 6;
                            objC5 = le8.c(this, new uc5((byte) 19), cj5VarX3.a, true, false);
                            if (objC5 != e31Var) {
                                List list114 = list4;
                                list8 = list6;
                                list9 = arrayList5;
                                list10 = list7;
                                list11 = list114;
                                Iterable iterable19 = (Iterable) objC5;
                                arrayList6 = new ArrayList(js0.p0(iterable19, 10));
                                while (it2.hasNext()) {
                                    ej5 ej5Var3 = (ej5) it2.next();
                                    arrayList6.add(new dr4(ej5Var3.a, ej5Var3.b, ej5Var3.c, ej5Var3.d, ej5Var3.e, ej5Var3.f, ej5Var3.g, ej5Var3.h, ej5Var3.i));
                                }
                                bu6 bu6VarA3 = aiBrowserDatabase.A();
                                this.k = list5;
                                this.l = list10;
                                this.m = list11;
                                this.n = list8;
                                this.o = list9;
                                this.p = arrayList6;
                                this.q = (byte) 7;
                                objC6 = le8.c(this, new ak6((byte) 29), bu6VarA3.a, true, false);
                                if (objC6 != e31Var) {
                                    List list115 = list10;
                                    list12 = list8;
                                    list13 = list115;
                                    arrayList7 = arrayList6;
                                    list14 = list9;
                                    list15 = list5;
                                    Iterable iterable110 = (Iterable) objC6;
                                    arrayList8 = new ArrayList(js0.p0(iterable110, 10));
                                    it3 = iterable110.iterator();
                                    list16 = list13;
                                    while (it3.hasNext()) {
                                        fu6 fu6Var3 = (fu6) it3.next();
                                        arrayList8.add(new mr4(fu6Var3.a, fu6Var3.b, fu6Var3.c, fu6Var3.d, fu6Var3.e, fu6Var3.f, fu6Var3.g, fu6Var3.h, fu6Var3.i, fu6Var3.j));
                                        it3 = it3;
                                        list15 = list15;
                                        list16 = list16;
                                    }
                                    return new qq4(list15, list16, list11, list12, list14, arrayList7, arrayList8);
                                }
                            }
                        }
                    }
                }
                return e31Var;
            case 3:
                List list21 = this.l;
                list = this.k;
                et2.M(obj);
                list2 = list21;
                objC3 = obj;
                Iterable<h46> iterable111 = (Iterable) objC3;
                arrayList3 = new ArrayList(js0.p0(iterable111, 10));
                while (r2.hasNext()) {
                    String str7 = h46Var.a;
                    String str8 = h46Var.b;
                    arrayList3.add(new jr4(h46Var.d, h46Var.c, h46Var.e, str7, str8));
                }
                e46 e46VarY4 = aiBrowserDatabase2.y();
                this.k = list;
                this.l = list2;
                this.m = arrayList3;
                this.q = (byte) 4;
                objB = ke8.b(this, new xn5((byte) 11), e46VarY4.a, true, false);
                if (objB != e31Var) {
                    List list116 = list;
                    list3 = list2;
                    list4 = arrayList3;
                    list5 = list116;
                    Iterable iterable112 = (Iterable) objB;
                    arrayList4 = new ArrayList(js0.p0(iterable112, 10));
                    it = iterable112.iterator();
                    while (it.hasNext()) {
                        f46 f46Var4 = (f46) it.next();
                        arrayList4.add(new gr4(f46Var4.a, f46Var4.b, f46Var4.c, f46Var4.d, f46Var4.e, f46Var4.f, f46Var4.g, f46Var4.h, f46Var4.i));
                        it = it;
                        aiBrowserDatabase2 = aiBrowserDatabase2;
                    }
                    aiBrowserDatabase = aiBrowserDatabase2;
                    wg5 wg5VarW4 = aiBrowserDatabase.w();
                    this.k = list5;
                    this.l = list3;
                    this.m = list4;
                    this.n = arrayList4;
                    this.q = (byte) 5;
                    objC4 = le8.c(this, new uc5((byte) 11), wg5VarW4.a, true, false);
                    if (objC4 != e31Var) {
                        list6 = arrayList4;
                        list7 = list3;
                        Iterable<xg5> iterable113 = (Iterable) objC4;
                        arrayList5 = new ArrayList(js0.p0(iterable113, 10));
                        while (r1.hasNext()) {
                            arrayList5.add(new ar4(xg5Var.b, xg5Var.c));
                        }
                        cj5 cj5VarX4 = aiBrowserDatabase.x();
                        this.k = list5;
                        this.l = list7;
                        this.m = list4;
                        this.n = list6;
                        this.o = arrayList5;
                        this.q = (byte) 6;
                        objC5 = le8.c(this, new uc5((byte) 19), cj5VarX4.a, true, false);
                        if (objC5 != e31Var) {
                            List list117 = list4;
                            list8 = list6;
                            list9 = arrayList5;
                            list10 = list7;
                            list11 = list117;
                            Iterable iterable114 = (Iterable) objC5;
                            arrayList6 = new ArrayList(js0.p0(iterable114, 10));
                            while (it2.hasNext()) {
                                ej5 ej5Var4 = (ej5) it2.next();
                                arrayList6.add(new dr4(ej5Var4.a, ej5Var4.b, ej5Var4.c, ej5Var4.d, ej5Var4.e, ej5Var4.f, ej5Var4.g, ej5Var4.h, ej5Var4.i));
                            }
                            bu6 bu6VarA4 = aiBrowserDatabase.A();
                            this.k = list5;
                            this.l = list10;
                            this.m = list11;
                            this.n = list8;
                            this.o = list9;
                            this.p = arrayList6;
                            this.q = (byte) 7;
                            objC6 = le8.c(this, new ak6((byte) 29), bu6VarA4.a, true, false);
                            if (objC6 != e31Var) {
                                List list118 = list10;
                                list12 = list8;
                                list13 = list118;
                                arrayList7 = arrayList6;
                                list14 = list9;
                                list15 = list5;
                                Iterable iterable115 = (Iterable) objC6;
                                arrayList8 = new ArrayList(js0.p0(iterable115, 10));
                                it3 = iterable115.iterator();
                                list16 = list13;
                                while (it3.hasNext()) {
                                    fu6 fu6Var4 = (fu6) it3.next();
                                    arrayList8.add(new mr4(fu6Var4.a, fu6Var4.b, fu6Var4.c, fu6Var4.d, fu6Var4.e, fu6Var4.f, fu6Var4.g, fu6Var4.h, fu6Var4.i, fu6Var4.j));
                                    it3 = it3;
                                    list15 = list15;
                                    list16 = list16;
                                }
                                return new qq4(list15, list16, list11, list12, list14, arrayList7, arrayList8);
                            }
                        }
                    }
                }
                return e31Var;
            case 4:
                List list22 = this.m;
                List list23 = this.l;
                list5 = this.k;
                et2.M(obj);
                list4 = list22;
                objB = obj;
                list3 = list23;
                Iterable iterable116 = (Iterable) objB;
                arrayList4 = new ArrayList(js0.p0(iterable116, 10));
                it = iterable116.iterator();
                while (it.hasNext()) {
                    f46 f46Var5 = (f46) it.next();
                    arrayList4.add(new gr4(f46Var5.a, f46Var5.b, f46Var5.c, f46Var5.d, f46Var5.e, f46Var5.f, f46Var5.g, f46Var5.h, f46Var5.i));
                    it = it;
                    aiBrowserDatabase2 = aiBrowserDatabase2;
                }
                aiBrowserDatabase = aiBrowserDatabase2;
                wg5 wg5VarW5 = aiBrowserDatabase.w();
                this.k = list5;
                this.l = list3;
                this.m = list4;
                this.n = arrayList4;
                this.q = (byte) 5;
                objC4 = le8.c(this, new uc5((byte) 11), wg5VarW5.a, true, false);
                if (objC4 != e31Var) {
                    list6 = arrayList4;
                    list7 = list3;
                    Iterable<xg5> iterable117 = (Iterable) objC4;
                    arrayList5 = new ArrayList(js0.p0(iterable117, 10));
                    while (r1.hasNext()) {
                        arrayList5.add(new ar4(xg5Var.b, xg5Var.c));
                    }
                    cj5 cj5VarX5 = aiBrowserDatabase.x();
                    this.k = list5;
                    this.l = list7;
                    this.m = list4;
                    this.n = list6;
                    this.o = arrayList5;
                    this.q = (byte) 6;
                    objC5 = le8.c(this, new uc5((byte) 19), cj5VarX5.a, true, false);
                    if (objC5 != e31Var) {
                        List list119 = list4;
                        list8 = list6;
                        list9 = arrayList5;
                        list10 = list7;
                        list11 = list119;
                        Iterable iterable118 = (Iterable) objC5;
                        arrayList6 = new ArrayList(js0.p0(iterable118, 10));
                        while (it2.hasNext()) {
                            ej5 ej5Var5 = (ej5) it2.next();
                            arrayList6.add(new dr4(ej5Var5.a, ej5Var5.b, ej5Var5.c, ej5Var5.d, ej5Var5.e, ej5Var5.f, ej5Var5.g, ej5Var5.h, ej5Var5.i));
                        }
                        bu6 bu6VarA5 = aiBrowserDatabase.A();
                        this.k = list5;
                        this.l = list10;
                        this.m = list11;
                        this.n = list8;
                        this.o = list9;
                        this.p = arrayList6;
                        this.q = (byte) 7;
                        objC6 = le8.c(this, new ak6((byte) 29), bu6VarA5.a, true, false);
                        if (objC6 != e31Var) {
                            List list1110 = list10;
                            list12 = list8;
                            list13 = list1110;
                            arrayList7 = arrayList6;
                            list14 = list9;
                            list15 = list5;
                            Iterable iterable119 = (Iterable) objC6;
                            arrayList8 = new ArrayList(js0.p0(iterable119, 10));
                            it3 = iterable119.iterator();
                            list16 = list13;
                            while (it3.hasNext()) {
                                fu6 fu6Var5 = (fu6) it3.next();
                                arrayList8.add(new mr4(fu6Var5.a, fu6Var5.b, fu6Var5.c, fu6Var5.d, fu6Var5.e, fu6Var5.f, fu6Var5.g, fu6Var5.h, fu6Var5.i, fu6Var5.j));
                                it3 = it3;
                                list15 = list15;
                                list16 = list16;
                            }
                            return new qq4(list15, list16, list11, list12, list14, arrayList7, arrayList8);
                        }
                    }
                }
                return e31Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                list6 = this.n;
                list4 = this.m;
                List list24 = this.l;
                list5 = this.k;
                et2.M(obj);
                aiBrowserDatabase = aiBrowserDatabase2;
                objC4 = obj;
                list7 = list24;
                Iterable<xg5> iterable1110 = (Iterable) objC4;
                arrayList5 = new ArrayList(js0.p0(iterable1110, 10));
                while (r1.hasNext()) {
                    arrayList5.add(new ar4(xg5Var.b, xg5Var.c));
                }
                cj5 cj5VarX6 = aiBrowserDatabase.x();
                this.k = list5;
                this.l = list7;
                this.m = list4;
                this.n = list6;
                this.o = arrayList5;
                this.q = (byte) 6;
                objC5 = le8.c(this, new uc5((byte) 19), cj5VarX6.a, true, false);
                if (objC5 != e31Var) {
                    List list1111 = list4;
                    list8 = list6;
                    list9 = arrayList5;
                    list10 = list7;
                    list11 = list1111;
                    Iterable iterable1111 = (Iterable) objC5;
                    arrayList6 = new ArrayList(js0.p0(iterable1111, 10));
                    while (it2.hasNext()) {
                        ej5 ej5Var6 = (ej5) it2.next();
                        arrayList6.add(new dr4(ej5Var6.a, ej5Var6.b, ej5Var6.c, ej5Var6.d, ej5Var6.e, ej5Var6.f, ej5Var6.g, ej5Var6.h, ej5Var6.i));
                    }
                    bu6 bu6VarA6 = aiBrowserDatabase.A();
                    this.k = list5;
                    this.l = list10;
                    this.m = list11;
                    this.n = list8;
                    this.o = list9;
                    this.p = arrayList6;
                    this.q = (byte) 7;
                    objC6 = le8.c(this, new ak6((byte) 29), bu6VarA6.a, true, false);
                    if (objC6 != e31Var) {
                        List list1112 = list10;
                        list12 = list8;
                        list13 = list1112;
                        arrayList7 = arrayList6;
                        list14 = list9;
                        list15 = list5;
                        Iterable iterable1112 = (Iterable) objC6;
                        arrayList8 = new ArrayList(js0.p0(iterable1112, 10));
                        it3 = iterable1112.iterator();
                        list16 = list13;
                        while (it3.hasNext()) {
                            fu6 fu6Var6 = (fu6) it3.next();
                            arrayList8.add(new mr4(fu6Var6.a, fu6Var6.b, fu6Var6.c, fu6Var6.d, fu6Var6.e, fu6Var6.f, fu6Var6.g, fu6Var6.h, fu6Var6.i, fu6Var6.j));
                            it3 = it3;
                            list15 = list15;
                            list16 = list16;
                        }
                        return new qq4(list15, list16, list11, list12, list14, arrayList7, arrayList8);
                    }
                }
                return e31Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                list9 = this.o;
                list8 = this.n;
                list11 = this.m;
                List list25 = this.l;
                List list26 = this.k;
                et2.M(obj);
                aiBrowserDatabase = aiBrowserDatabase2;
                list10 = list25;
                list5 = list26;
                objC5 = obj;
                Iterable iterable1113 = (Iterable) objC5;
                arrayList6 = new ArrayList(js0.p0(iterable1113, 10));
                while (it2.hasNext()) {
                    ej5 ej5Var7 = (ej5) it2.next();
                    arrayList6.add(new dr4(ej5Var7.a, ej5Var7.b, ej5Var7.c, ej5Var7.d, ej5Var7.e, ej5Var7.f, ej5Var7.g, ej5Var7.h, ej5Var7.i));
                }
                bu6 bu6VarA7 = aiBrowserDatabase.A();
                this.k = list5;
                this.l = list10;
                this.m = list11;
                this.n = list8;
                this.o = list9;
                this.p = arrayList6;
                this.q = (byte) 7;
                objC6 = le8.c(this, new ak6((byte) 29), bu6VarA7.a, true, false);
                if (objC6 != e31Var) {
                    List list1113 = list10;
                    list12 = list8;
                    list13 = list1113;
                    arrayList7 = arrayList6;
                    list14 = list9;
                    list15 = list5;
                    Iterable iterable1114 = (Iterable) objC6;
                    arrayList8 = new ArrayList(js0.p0(iterable1114, 10));
                    it3 = iterable1114.iterator();
                    list16 = list13;
                    while (it3.hasNext()) {
                        fu6 fu6Var7 = (fu6) it3.next();
                        arrayList8.add(new mr4(fu6Var7.a, fu6Var7.b, fu6Var7.c, fu6Var7.d, fu6Var7.e, fu6Var7.f, fu6Var7.g, fu6Var7.h, fu6Var7.i, fu6Var7.j));
                        it3 = it3;
                        list15 = list15;
                        list16 = list16;
                    }
                    return new qq4(list15, list16, list11, list12, list14, arrayList7, arrayList8);
                }
                return e31Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ArrayList arrayList9 = this.p;
                List list27 = this.o;
                List list28 = this.n;
                list11 = this.m;
                List list29 = this.l;
                List list30 = this.k;
                et2.M(obj);
                list12 = list28;
                list13 = list29;
                arrayList7 = arrayList9;
                list14 = list27;
                list15 = list30;
                objC6 = obj;
                Iterable iterable1115 = (Iterable) objC6;
                arrayList8 = new ArrayList(js0.p0(iterable1115, 10));
                it3 = iterable1115.iterator();
                list16 = list13;
                while (it3.hasNext()) {
                    fu6 fu6Var8 = (fu6) it3.next();
                    arrayList8.add(new mr4(fu6Var8.a, fu6Var8.b, fu6Var8.c, fu6Var8.d, fu6Var8.e, fu6Var8.f, fu6Var8.g, fu6Var8.h, fu6Var8.i, fu6Var8.j));
                    it3 = it3;
                    list15 = list15;
                    list16 = list16;
                }
                return new qq4(list15, list16, list11, list12, list14, arrayList7, arrayList8);
            default:
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
