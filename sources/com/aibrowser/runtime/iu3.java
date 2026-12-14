package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class iu3 extends jv5 {
    public static final int[] n = new int[0];
    public final k82 e;
    public final k82 f;
    public int g;
    public eu3 h;
    public ArrayList i;
    public pv5 j;
    public int[] k;
    public int l;
    public boolean m;

    public iu3(long j, pv5 pv5Var, k82 k82Var, k82 k82Var2) {
        super(j, pv5Var);
        this.e = k82Var;
        this.f = k82Var2;
        this.j = pv5.o;
        this.k = n;
        this.l = 1;
    }

    public final void A(long j) {
        synchronized (sv5.c) {
            this.j = this.j.f(j);
        }
    }

    public void B(eu3 eu3Var) {
        this.h = eu3Var;
    }

    public iu3 C(k82 k82Var, k82 k82Var2) {
        sx3 sx3Var;
        if (this.c) {
            ur4.a("Cannot use a disposed snapshot");
        }
        if (this.m && this.d < 0) {
            ur4.b("Unsupported operation on a disposed or applied snapshot");
        }
        A(g());
        Object obj = sv5.c;
        synchronized (obj) {
            long j = sv5.e;
            sv5.e = j + 1;
            sv5.d = sv5.d.f(j);
            pv5 pv5VarD = d();
            r(pv5VarD.f(j));
            sx3Var = new sx3(j, sv5.a(pv5VarD, g() + 1, j), sv5.i(k82Var, e(), true), sv5.j(k82Var2, i()), this);
        }
        if (this.m || this.c) {
            return sx3Var;
        }
        long jG = g();
        synchronized (obj) {
            long j2 = sv5.e;
            sv5.e = j2 + 1;
            s(j2);
            sv5.d = sv5.d.f(g());
        }
        r(sv5.a(d(), jG + 1, g()));
        return sx3Var;
    }

    @Override // com.aibrowser.runtime.jv5
    public final void b() {
        sv5.d = sv5.d.b(g()).a(this.j);
    }

    @Override // com.aibrowser.runtime.jv5
    public void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        synchronized (sv5.c) {
            o();
        }
        l();
    }

    @Override // com.aibrowser.runtime.jv5
    public int h() {
        return this.g;
    }

    @Override // com.aibrowser.runtime.jv5
    public k82 i() {
        return this.f;
    }

    @Override // com.aibrowser.runtime.jv5
    public void k() {
        this.l++;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x008e A[LOOP:0: B:18:0x0039->B:35:0x008e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x0091 A[EDGE_INSN: B:39:0x0091->B:36:0x0091 BREAK  A[LOOP:0: B:18:0x0039->B:35:0x008e], SYNTHETIC] */
    @Override // com.aibrowser.runtime.jv5
    public void l() {
        if (this.l <= 0) {
            ur4.a("no pending nested snapshots");
        }
        int i = this.l - 1;
        this.l = i;
        if (i != 0 || this.m) {
            return;
        }
        eu3 eu3VarX = x();
        if (eu3VarX != null) {
            if (this.m) {
                ur4.b("Unsupported operation on a snapshot that has been applied");
            }
            B(null);
            long jG = g();
            Object[] objArr = eu3VarX.b;
            long[] jArr = eu3VarX.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j = jArr[i2];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i2 != length) {
                            break;
                            break;
                        }
                        i2++;
                    } else {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j) < 128) {
                                for (dz5 dz5VarA = ((bz5) objArr[(i2 << 3) + i4]).a(); dz5VarA != null; dz5VarA = dz5VarA.b) {
                                    long j2 = dz5VarA.a;
                                    if (j2 == jG || is0.y0(this.j, Long.valueOf(j2))) {
                                        so5 so5Var = sv5.a;
                                        dz5VarA.a = 0L;
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i3 != 8) {
                            break;
                        } else if (i2 != length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        a();
    }

    @Override // com.aibrowser.runtime.jv5
    public void m() {
        if (this.m || this.c) {
            return;
        }
        v();
    }

    @Override // com.aibrowser.runtime.jv5
    public void n(bz5 bz5Var) {
        eu3 eu3VarX = x();
        if (eu3VarX == null) {
            eu3 eu3Var = hd5.a;
            eu3VarX = new eu3();
            B(eu3VarX);
        }
        eu3VarX.a(bz5Var);
    }

    @Override // com.aibrowser.runtime.jv5
    public final void p() {
        int length = this.k.length;
        for (int i = 0; i < length; i++) {
            sv5.t(this.k[i]);
        }
        o();
    }

    @Override // com.aibrowser.runtime.jv5
    public void t(int i) {
        this.g = i;
    }

    @Override // com.aibrowser.runtime.jv5
    public jv5 u(k82 k82Var) {
        tx3 tx3Var;
        if (this.c) {
            ur4.a("Cannot use a disposed snapshot");
        }
        if (this.m && this.d < 0) {
            ur4.b("Unsupported operation on a disposed or applied snapshot");
        }
        long jG = g();
        A(g());
        Object obj = sv5.c;
        synchronized (obj) {
            long j = sv5.e;
            sv5.e = j + 1;
            sv5.d = sv5.d.f(j);
            tx3Var = new tx3(j, sv5.a(d(), jG + 1, j), sv5.i(k82Var, e(), true), this);
        }
        if (this.m || this.c) {
            return tx3Var;
        }
        long jG2 = g();
        synchronized (obj) {
            long j2 = sv5.e;
            sv5.e = j2 + 1;
            s(j2);
            sv5.d = sv5.d.f(g());
        }
        r(sv5.a(d(), jG2 + 1, g()));
        return tx3Var;
    }

    public final void v() {
        A(g());
        if (this.m || this.c) {
            return;
        }
        long jG = g();
        synchronized (sv5.c) {
            long j = sv5.e;
            sv5.e = j + 1;
            s(j);
            sv5.d = sv5.d.f(g());
        }
        r(sv5.a(d(), jG + 1, g()));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x014a A[EDGE_INSN: B:101:0x014a->B:77:0x014a BREAK  A[LOOP:4: B:66:0x011b->B:76:0x0147], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0108 A[Catch: all -> 0x00fe, LOOP:2: B:48:0x00d6->B:60:0x0108, LOOP_END, TryCatch #1 {all -> 0x00fe, blocks: (B:43:0x00ba, B:45:0x00ca, B:48:0x00d6, B:50:0x00e2, B:52:0x00ec, B:54:0x00f2, B:57:0x0100, B:63:0x0111, B:66:0x011b, B:68:0x0125, B:70:0x012f, B:72:0x0135, B:73:0x013f, B:76:0x0147, B:77:0x014a, B:79:0x014e, B:81:0x0155, B:82:0x0161, B:60:0x0108), top: B:91:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:61:0x010b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0147 A[Catch: all -> 0x00fe, LOOP:4: B:66:0x011b->B:76:0x0147, LOOP_END, TryCatch #1 {all -> 0x00fe, blocks: (B:43:0x00ba, B:45:0x00ca, B:48:0x00d6, B:50:0x00e2, B:52:0x00ec, B:54:0x00f2, B:57:0x0100, B:63:0x0111, B:66:0x011b, B:68:0x0125, B:70:0x012f, B:72:0x0135, B:73:0x013f, B:76:0x0147, B:77:0x014a, B:79:0x014e, B:81:0x0155, B:82:0x0161, B:60:0x0108), top: B:91:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:96:0x010f A[EDGE_INSN: B:96:0x010f->B:62:0x010f BREAK  A[LOOP:2: B:48:0x00d6->B:60:0x0108], SYNTHETIC] */
    public hw2 w() {
        HashMap mapM;
        List list;
        eu3 eu3Var;
        long j;
        long j2;
        eu3 eu3VarX = x();
        if (eu3VarX != null) {
            long j3 = sv5.j.b;
            mapM = sv5.m(j3, this, sv5.d.b(j3));
        } else {
            mapM = null;
        }
        lq1 lq1Var = lq1.k;
        synchronized (sv5.c) {
            try {
                sv5.v(this);
                if (eu3VarX == null || eu3VarX.d == 0) {
                    b();
                    lb2 lb2Var = sv5.j;
                    eu3 eu3Var2 = lb2Var.h;
                    sv5.u(lb2Var, sv5.a);
                    if (eu3Var2 == null || !eu3Var2.h()) {
                        list = lq1Var;
                        eu3Var = null;
                    } else {
                        list = sv5.h;
                        eu3Var = eu3Var2;
                    }
                } else {
                    lb2 lb2Var2 = sv5.j;
                    hw2 hw2VarZ = z(sv5.e, eu3VarX, mapM, sv5.d.b(lb2Var2.b));
                    if (!hw2VarZ.equals(lv5.c)) {
                        return hw2VarZ;
                    }
                    b();
                    eu3Var = lb2Var2.h;
                    sv5.u(lb2Var2, sv5.a);
                    B(null);
                    lb2Var2.h = null;
                    list = sv5.h;
                }
                this.m = true;
                if (eu3Var != null) {
                    id5 id5Var = new id5(eu3Var);
                    if (!eu3Var.g()) {
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            ((o82) list.get(i)).invoke(id5Var, this);
                        }
                    }
                }
                if (eu3VarX != null && eu3VarX.h()) {
                    id5 id5Var2 = new id5(eu3VarX);
                    int size2 = list.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((o82) list.get(i2)).invoke(id5Var2, this);
                    }
                }
                synchronized (sv5.c) {
                    try {
                        p();
                        sv5.d();
                        if (eu3Var != null) {
                            Object[] objArr = eu3Var.b;
                            long[] jArr = eu3Var.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i3 = 0;
                                j = 128;
                                while (true) {
                                    long j4 = jArr[i3];
                                    j2 = 255;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i3 != length) {
                                            break;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                                        for (int i5 = 0; i5 < i4; i5++) {
                                            if ((j4 & 255) < 128) {
                                                sv5.p((bz5) objArr[(i3 << 3) + i5]);
                                            }
                                            j4 >>= 8;
                                        }
                                        if (i4 != 8) {
                                            break;
                                        }
                                        if (i3 != length) {
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                            } else {
                                j = 128;
                                j2 = 255;
                            }
                        } else {
                            j = 128;
                            j2 = 255;
                        }
                        if (eu3VarX != null) {
                            Object[] objArr2 = eu3VarX.b;
                            long[] jArr2 = eu3VarX.a;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i6 = 0;
                                while (true) {
                                    long j5 = jArr2[i6];
                                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i6 != length2) {
                                            break;
                                            break;
                                        }
                                        i6++;
                                    } else {
                                        int i7 = 8 - ((~(i6 - length2)) >>> 31);
                                        for (int i8 = 0; i8 < i7; i8++) {
                                            if ((j5 & j2) < j) {
                                                sv5.p((bz5) objArr2[(i6 << 3) + i8]);
                                            }
                                            j5 >>= 8;
                                        }
                                        if (i7 != 8) {
                                            break;
                                        }
                                        if (i6 != length2) {
                                            break;
                                        }
                                        i6++;
                                    }
                                }
                            }
                        }
                        ArrayList arrayList = this.i;
                        if (arrayList != null) {
                            int size3 = arrayList.size();
                            for (int i9 = 0; i9 < size3; i9++) {
                                sv5.p((bz5) arrayList.get(i9));
                            }
                        }
                        this.i = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return lv5.c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public eu3 x() {
        return this.h;
    }

    @Override // com.aibrowser.runtime.jv5
    /* JADX INFO: renamed from: y */
    public k82 e() {
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0171  */
    /* JADX WARN: Code duplicated, block: B:69:0x017b  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a7 A[LOOP:3: B:79:0x01a5->B:80:0x01a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:88:0x018e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final hw2 z(long j, eu3 eu3Var, HashMap map, pv5 pv5Var) {
        ArrayList arrayList;
        ArrayList arrayListT0;
        ArrayList arrayList2;
        int size;
        int i;
        ArrayList arrayList3;
        int size2;
        int i2;
        bz5 bz5Var;
        dz5 dz5Var;
        pv5 pv5Var2;
        Object[] objArr;
        long[] jArr;
        pv5 pv5Var3;
        Object[] objArr2;
        long[] jArr2;
        int i3;
        long j2;
        ArrayList arrayList4;
        dz5 dz5VarE;
        pv5 pv5VarE = d().f(g()).e(this.j);
        Object[] objArr3 = eu3Var.b;
        long[] jArr3 = eu3Var.a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i4 = 0;
            arrayList2 = null;
            arrayListT0 = null;
            while (true) {
                long j3 = jArr3[i4];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((j3 & 255) < 128) {
                            objArr2 = objArr3;
                            bz5 bz5Var2 = (bz5) objArr3[(i4 << 3) + i6];
                            jArr2 = jArr3;
                            dz5 dz5VarA = bz5Var2.a();
                            i3 = i6;
                            ArrayList arrayList5 = arrayList2;
                            dz5 dz5VarR = sv5.r(dz5VarA, j, pv5Var);
                            if (dz5VarR == null) {
                                arrayList4 = arrayListT0;
                                j2 = j3;
                            } else {
                                arrayList4 = arrayListT0;
                                j2 = j3;
                                dz5 dz5VarR2 = sv5.r(dz5VarA, g(), pv5VarE);
                                if (dz5VarR2 != null && dz5VarR2.a != 1 && !dz5VarR.equals(dz5VarR2)) {
                                    pv5Var3 = pv5VarE;
                                    dz5 dz5VarR3 = sv5.r(dz5VarA, g(), d());
                                    if (dz5VarR3 == null) {
                                        sv5.q();
                                        throw null;
                                    }
                                    if (map == null || (dz5VarE = (dz5) map.get(dz5VarR)) == null) {
                                        dz5VarE = bz5Var2.e(dz5VarR2, dz5VarR, dz5VarR3);
                                    }
                                    if (dz5VarE == null) {
                                        return new kv5(this);
                                    }
                                    if (!dz5VarE.equals(dz5VarR3)) {
                                        if (dz5VarE.equals(dz5VarR)) {
                                            ArrayList arrayList6 = arrayList5 == null ? new ArrayList() : arrayList5;
                                            arrayList6.add(new gh4(bz5Var2, dz5VarR.c(g())));
                                            arrayListT0 = arrayList4 == null ? new ArrayList() : arrayList4;
                                            arrayListT0.add(bz5Var2);
                                            arrayList2 = arrayList6;
                                        } else {
                                            arrayList2 = arrayList5 == null ? new ArrayList() : arrayList5;
                                            arrayList2.add(!dz5VarE.equals(dz5VarR2) ? new gh4(bz5Var2, dz5VarE) : new gh4(bz5Var2, dz5VarR2.c(g())));
                                        }
                                    }
                                    arrayListT0 = arrayList4;
                                }
                                arrayList2 = arrayList5;
                                arrayListT0 = arrayList4;
                            }
                            pv5Var3 = pv5VarE;
                            arrayList2 = arrayList5;
                            arrayListT0 = arrayList4;
                        } else {
                            pv5Var3 = pv5VarE;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i3 = i6;
                            j2 = j3;
                        }
                        j3 = j2 >> 8;
                        i6 = i3 + 1;
                        jArr3 = jArr2;
                        objArr3 = objArr2;
                        pv5VarE = pv5Var3;
                    }
                    pv5Var2 = pv5VarE;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i5 != 8) {
                        break;
                    }
                } else {
                    pv5Var2 = pv5VarE;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i4 != length) {
                    i4++;
                    jArr3 = jArr;
                    objArr3 = objArr;
                    pv5VarE = pv5Var2;
                } else {
                    arrayList = arrayList2;
                }
            }
            if (arrayList2 != null) {
                v();
                size2 = arrayList2.size();
                for (i2 = 0; i2 < size2; i2++) {
                    gh4 gh4Var = (gh4) arrayList2.get(i2);
                    bz5Var = (bz5) gh4Var.k;
                    dz5Var = (dz5) gh4Var.l;
                    dz5Var.a = j;
                    synchronized (sv5.c) {
                        dz5Var.b = bz5Var.a();
                        bz5Var.b(dz5Var);
                    }
                }
            }
            if (arrayListT0 != null) {
                size = arrayListT0.size();
                for (i = 0; i < size; i++) {
                    eu3Var.l((bz5) arrayListT0.get(i));
                }
                arrayList3 = this.i;
                if (arrayList3 != null) {
                    arrayListT0 = is0.T0(arrayList3, arrayListT0);
                }
                this.i = arrayListT0;
            }
            return lv5.c;
        }
        arrayList = null;
        arrayListT0 = null;
        arrayList2 = arrayList;
        if (arrayList2 != null) {
            v();
            size2 = arrayList2.size();
            while (i2 < size2) {
                gh4 gh4Var2 = (gh4) arrayList2.get(i2);
                bz5Var = (bz5) gh4Var2.k;
                dz5Var = (dz5) gh4Var2.l;
                dz5Var.a = j;
                synchronized (sv5.c) {
                    dz5Var.b = bz5Var.a();
                    bz5Var.b(dz5Var);
                }
            }
        }
        if (arrayListT0 != null) {
            size = arrayListT0.size();
            while (i < size) {
                eu3Var.l((bz5) arrayListT0.get(i));
            }
            arrayList3 = this.i;
            if (arrayList3 != null) {
                arrayListT0 = is0.T0(arrayList3, arrayListT0);
            }
            this.i = arrayListT0;
        }
        return lv5.c;
    }
}
