package com.aibrowser.runtime;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jv4 extends na2 {
    public static final jv4 Q;
    public static final ix2 R = new ix2(8);
    public List A;
    public List B;
    public List C;
    public List D;
    public List E;
    public int F;
    public int G;
    public rw4 H;
    public int I;
    public List J;
    public xw4 K;
    public List L;
    public ex4 M;
    public List N;
    public byte O;
    public int P;
    public final wf0 l;
    public int m;
    public int n;
    public int o;
    public int p;
    public List q;
    public List r;
    public List s;
    public int t;
    public List u;
    public int v;
    public List w;
    public List x;
    public int y;
    public List z;

    static {
        jv4 jv4Var = new jv4();
        Q = jv4Var;
        jv4Var.p();
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v0 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public jv4(com.aibrowser.runtime.yr0 r22, com.aibrowser.runtime.nw1 r23) {
        /*
            Method dump skipped, instruction units count: 1618
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.jv4.<init>(com.aibrowser.runtime.yr0, com.aibrowser.runtime.nw1):void");
    }

    @Override // com.aibrowser.runtime.jo3
    public final d1 a() {
        return Q;
    }

    @Override // com.aibrowser.runtime.d1
    public final int b() {
        List list;
        List list2;
        List list3;
        List list4;
        List list5;
        int i = this.P;
        if (i != -1) {
            return i;
        }
        int iE = (this.m & 1) == 1 ? uq.e(1, this.n) : 0;
        int i2 = 0;
        int iF = 0;
        while (true) {
            int size = this.s.size();
            list = this.s;
            if (i2 >= size) {
                break;
            }
            iF += uq.f(((Integer) list.get(i2)).intValue());
            i2++;
        }
        int iG = iE + iF;
        if (!list.isEmpty()) {
            iG = iG + 1 + uq.f(iF);
        }
        this.t = iF;
        if ((this.m & 2) == 2) {
            iG += uq.e(3, this.o);
        }
        if ((this.m & 4) == 4) {
            iG += uq.e(4, this.p);
        }
        for (int i3 = 0; i3 < this.q.size(); i3++) {
            iG += uq.g(5, (d1) this.q.get(i3));
        }
        for (int i4 = 0; i4 < this.r.size(); i4++) {
            iG += uq.g(6, (d1) this.r.get(i4));
        }
        int i5 = 0;
        int iF2 = 0;
        while (true) {
            int size2 = this.u.size();
            list2 = this.u;
            if (i5 >= size2) {
                break;
            }
            iF2 += uq.f(((Integer) list2.get(i5)).intValue());
            i5++;
        }
        int iG2 = iG + iF2;
        if (!list2.isEmpty()) {
            iG2 = iG2 + 1 + uq.f(iF2);
        }
        this.v = iF2;
        for (int i6 = 0; i6 < this.z.size(); i6++) {
            iG2 += uq.g(8, (d1) this.z.get(i6));
        }
        for (int i7 = 0; i7 < this.A.size(); i7++) {
            iG2 += uq.g(9, (d1) this.A.get(i7));
        }
        for (int i8 = 0; i8 < this.B.size(); i8++) {
            iG2 += uq.g(10, (d1) this.B.get(i8));
        }
        for (int i9 = 0; i9 < this.C.size(); i9++) {
            iG2 += uq.g(11, (d1) this.C.get(i9));
        }
        for (int i10 = 0; i10 < this.D.size(); i10++) {
            iG2 += uq.g(13, (d1) this.D.get(i10));
        }
        int i11 = 0;
        int iF3 = 0;
        while (true) {
            int size3 = this.E.size();
            list3 = this.E;
            if (i11 >= size3) {
                break;
            }
            iF3 += uq.f(((Integer) list3.get(i11)).intValue());
            i11++;
        }
        int iG3 = iG2 + iF3;
        if (!list3.isEmpty()) {
            iG3 = iG3 + 2 + uq.f(iF3);
        }
        this.F = iF3;
        if ((this.m & 8) == 8) {
            iG3 += uq.e(17, this.G);
        }
        if ((this.m & 16) == 16) {
            iG3 += uq.g(18, this.H);
        }
        if ((this.m & 32) == 32) {
            iG3 += uq.e(19, this.I);
        }
        for (int i12 = 0; i12 < this.w.size(); i12++) {
            iG3 += uq.g(20, (d1) this.w.get(i12));
        }
        int i13 = 0;
        int iF4 = 0;
        while (true) {
            int size4 = this.x.size();
            list4 = this.x;
            if (i13 >= size4) {
                break;
            }
            iF4 += uq.f(((Integer) list4.get(i13)).intValue());
            i13++;
        }
        int iG4 = iG3 + iF4;
        if (!list4.isEmpty()) {
            iG4 = iG4 + 2 + uq.f(iF4);
        }
        this.y = iF4;
        for (int i14 = 0; i14 < this.J.size(); i14++) {
            iG4 += uq.g(25, (d1) this.J.get(i14));
        }
        if ((this.m & 64) == 64) {
            iG4 += uq.g(30, this.K);
        }
        int i15 = 0;
        int iF5 = 0;
        while (true) {
            int size5 = this.L.size();
            list5 = this.L;
            if (i15 >= size5) {
                break;
            }
            iF5 += uq.f(((Integer) list5.get(i15)).intValue());
            i15++;
        }
        int size6 = (list5.size() * 2) + iG4 + iF5;
        if ((this.m & 128) == 128) {
            size6 += uq.g(32, this.M);
        }
        for (int i16 = 0; i16 < this.N.size(); i16++) {
            size6 += uq.g(33, (d1) this.N.get(i16));
        }
        int size7 = this.l.size() + j() + size6;
        this.P = size7;
        return size7;
    }

    @Override // com.aibrowser.runtime.jo3
    public final boolean c() {
        byte b = this.O;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.m & 2) != 2) {
            this.O = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.q.size(); i++) {
            if (!((ww4) this.q.get(i)).c()) {
                this.O = (byte) 0;
                return false;
            }
        }
        for (int i2 = 0; i2 < this.r.size(); i2++) {
            if (!((rw4) this.r.get(i2)).c()) {
                this.O = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.w.size(); i3++) {
            if (!((rw4) this.w.get(i3)).c()) {
                this.O = (byte) 0;
                return false;
            }
        }
        for (int i4 = 0; i4 < this.z.size(); i4++) {
            if (!((mv4) this.z.get(i4)).c()) {
                this.O = (byte) 0;
                return false;
            }
        }
        for (int i5 = 0; i5 < this.A.size(); i5++) {
            if (!((zv4) this.A.get(i5)).c()) {
                this.O = (byte) 0;
                return false;
            }
        }
        for (int i6 = 0; i6 < this.B.size(); i6++) {
            if (!((gw4) this.B.get(i6)).c()) {
                this.O = (byte) 0;
                return false;
            }
        }
        for (int i7 = 0; i7 < this.C.size(); i7++) {
            if (!((tw4) this.C.get(i7)).c()) {
                this.O = (byte) 0;
                return false;
            }
        }
        for (int i8 = 0; i8 < this.D.size(); i8++) {
            if (!((uv4) this.D.get(i8)).c()) {
                this.O = (byte) 0;
                return false;
            }
        }
        if ((this.m & 16) == 16 && !this.H.c()) {
            this.O = (byte) 0;
            return false;
        }
        for (int i9 = 0; i9 < this.J.size(); i9++) {
            if (!((gv4) this.J.get(i9)).c()) {
                this.O = (byte) 0;
                return false;
            }
        }
        if ((this.m & 64) == 64 && !this.K.c()) {
            this.O = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.N.size(); i10++) {
            if (!((kv4) this.N.get(i10)).c()) {
                this.O = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.O = (byte) 1;
            return true;
        }
        this.O = (byte) 0;
        return false;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        hv4 hv4VarI = hv4.i();
        hv4VarI.k(this);
        return hv4VarI;
    }

    @Override // com.aibrowser.runtime.d1
    public final void f(uq uqVar) throws IOException {
        b();
        ba1 ba1Var = new ba1(this);
        if ((this.m & 1) == 1) {
            uqVar.z(1, this.n);
        }
        if (this.s.size() > 0) {
            uqVar.I(18);
            uqVar.I(this.t);
        }
        for (int i = 0; i < this.s.size(); i++) {
            uqVar.A(((Integer) this.s.get(i)).intValue());
        }
        if ((this.m & 2) == 2) {
            uqVar.z(3, this.o);
        }
        if ((this.m & 4) == 4) {
            uqVar.z(4, this.p);
        }
        for (int i2 = 0; i2 < this.q.size(); i2++) {
            uqVar.B(5, (d1) this.q.get(i2));
        }
        for (int i3 = 0; i3 < this.r.size(); i3++) {
            uqVar.B(6, (d1) this.r.get(i3));
        }
        if (this.u.size() > 0) {
            uqVar.I(58);
            uqVar.I(this.v);
        }
        for (int i4 = 0; i4 < this.u.size(); i4++) {
            uqVar.A(((Integer) this.u.get(i4)).intValue());
        }
        for (int i5 = 0; i5 < this.z.size(); i5++) {
            uqVar.B(8, (d1) this.z.get(i5));
        }
        for (int i6 = 0; i6 < this.A.size(); i6++) {
            uqVar.B(9, (d1) this.A.get(i6));
        }
        for (int i7 = 0; i7 < this.B.size(); i7++) {
            uqVar.B(10, (d1) this.B.get(i7));
        }
        for (int i8 = 0; i8 < this.C.size(); i8++) {
            uqVar.B(11, (d1) this.C.get(i8));
        }
        for (int i9 = 0; i9 < this.D.size(); i9++) {
            uqVar.B(13, (d1) this.D.get(i9));
        }
        if (this.E.size() > 0) {
            uqVar.I(130);
            uqVar.I(this.F);
        }
        for (int i10 = 0; i10 < this.E.size(); i10++) {
            uqVar.A(((Integer) this.E.get(i10)).intValue());
        }
        if ((this.m & 8) == 8) {
            uqVar.z(17, this.G);
        }
        if ((this.m & 16) == 16) {
            uqVar.B(18, this.H);
        }
        if ((this.m & 32) == 32) {
            uqVar.z(19, this.I);
        }
        for (int i11 = 0; i11 < this.w.size(); i11++) {
            uqVar.B(20, (d1) this.w.get(i11));
        }
        if (this.x.size() > 0) {
            uqVar.I(170);
            uqVar.I(this.y);
        }
        for (int i12 = 0; i12 < this.x.size(); i12++) {
            uqVar.A(((Integer) this.x.get(i12)).intValue());
        }
        for (int i13 = 0; i13 < this.J.size(); i13++) {
            uqVar.B(25, (d1) this.J.get(i13));
        }
        if ((this.m & 64) == 64) {
            uqVar.B(30, this.K);
        }
        for (int i14 = 0; i14 < this.L.size(); i14++) {
            uqVar.z(31, ((Integer) this.L.get(i14)).intValue());
        }
        if ((this.m & 128) == 128) {
            uqVar.B(32, this.M);
        }
        for (int i15 = 0; i15 < this.N.size(); i15++) {
            uqVar.B(33, (d1) this.N.get(i15));
        }
        ba1Var.E(19000, uqVar);
        uqVar.E(this.l);
    }

    public final void p() {
        this.n = 6;
        this.o = 0;
        this.p = 0;
        List list = Collections.EMPTY_LIST;
        this.q = list;
        this.r = list;
        this.s = list;
        this.u = list;
        this.w = list;
        this.x = list;
        this.z = list;
        this.A = list;
        this.B = list;
        this.C = list;
        this.D = list;
        this.E = list;
        this.G = 0;
        this.H = rw4.E;
        this.I = 0;
        this.J = list;
        this.K = xw4.q;
        this.L = list;
        this.M = ex4.o;
        this.N = list;
    }

    public jv4() {
        this.t = -1;
        this.v = -1;
        this.y = -1;
        this.F = -1;
        this.O = (byte) -1;
        this.P = -1;
        this.l = wf0.k;
    }

    public jv4(hv4 hv4Var) {
        super(hv4Var);
        this.t = -1;
        this.v = -1;
        this.y = -1;
        this.F = -1;
        this.O = (byte) -1;
        this.P = -1;
        this.l = hv4Var.k;
    }
}
