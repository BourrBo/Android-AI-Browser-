package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ud1 extends s25 {
    public final a35 m;
    public final a35 n;
    public final a35 o;
    public final a35 p;
    public final a35 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud1(fy2 fy2Var) {
        super(fy2Var);
        fy2Var.getClass();
        this.m = en7.a(null, new rd1(this, (byte) 0));
        this.n = en7.a(null, new rd1(this, (byte) 1));
        this.o = en7.a(null, new rd1(this, (byte) 2));
        this.p = en7.a(null, new sd1(this, fy2Var, (byte) 0));
        this.q = en7.a(null, new sd1(this, fy2Var, (byte) 1));
    }

    @Override // com.aibrowser.runtime.r25
    public final boolean Q() {
        return qp2.o(W().e(), gr2.a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0070  */
    public final ArrayList U(boolean z) {
        gh4 gh4Var;
        Collection collection;
        ck0 ck0VarW = W();
        ArrayList arrayList = new ArrayList();
        byte b = 1;
        if (z) {
            e73 e73VarH = uo6.h(this);
            if (e73VarH != null) {
                arrayList.add(new he1(this, arrayList.size(), qz2.k, new td1(e73VarH, (byte) 0)));
            }
            if (ck0VarW instanceof ug1) {
                ug1 ug1Var = (ug1) ck0VarW;
                gh4Var = new gh4(ug1Var.O, ug1Var.N.y);
            } else if (ck0VarW instanceof tg1) {
                tg1 tg1Var = (tg1) ck0VarW;
                gh4Var = new gh4(tg1Var.L, tg1Var.K.y);
            } else if (ck0VarW instanceof qu4) {
                su4 su4Var = ((qu4) ck0VarW).r;
                tg1 tg1Var2 = su4Var instanceof tg1 ? (tg1) su4Var : null;
                if (tg1Var2 != null) {
                    gh4Var = new gh4(tg1Var2.L, tg1Var2.K.y);
                } else {
                    gh4Var = null;
                }
            } else {
                gh4Var = null;
            }
            if (gh4Var == null) {
                collection = lq1.k;
            } else {
                ev3 ev3Var = (ev3) gh4Var.k;
                List list = (List) gh4Var.l;
                List listA0 = ck0VarW.a0();
                listA0.getClass();
                ArrayList arrayList2 = new ArrayList(js0.p0(listA0, 10));
                int i = 0;
                for (Object obj : listA0) {
                    int i2 = i + 1;
                    if (i < 0) {
                        qp2.l0();
                        throw null;
                    }
                    e73 e73Var = (e73) obj;
                    ArrayList arrayList3 = arrayList2;
                    arrayList3.add(new up6(ck0VarW, null, i, e73Var.getAnnotations(), cv3.d(ev3Var.getString(((zw4) list.get(i)).o)), e73Var.getType(), false, false, false, null, qw5.h));
                    arrayList2 = arrayList3;
                    i = i2;
                    ev3Var = ev3Var;
                    list = list;
                }
                collection = arrayList2;
            }
            int size = collection.size();
            for (int i3 = 0; i3 < size; i3++) {
                arrayList.add(new he1(this, arrayList.size(), qz2.l, new l11(collection, i3, b)));
            }
            e73 e73VarU = ck0VarW.U();
            if (e73VarU != null) {
                arrayList.add(new he1(this, arrayList.size(), qz2.m, new td1(e73VarU, (byte) 1)));
            }
        }
        int size2 = ck0VarW.K().size();
        for (int i4 = 0; i4 < size2; i4++) {
            arrayList.add(new he1(this, arrayList.size(), qz2.n, new l11(ck0VarW, i4, (byte) 2)));
        }
        if (t25.d(this) && (ck0VarW instanceof zq2) && arrayList.size() > 1) {
            ms0.r0(arrayList, new j31((byte) 12));
        }
        arrayList.trimToSize();
        return arrayList;
    }

    public abstract cf1 V();

    public abstract ck0 W();

    @Override // com.aibrowser.runtime.ey2
    public final k03 e() {
        uf1 uf1VarE = W().e();
        uf1VarE.getClass();
        c62 c62Var = uo6.a;
        if (uf1VarE.equals(vf1.e)) {
            return k03.k;
        }
        if (uf1VarE.equals(vf1.c)) {
            return k03.l;
        }
        if (uf1VarE.equals(vf1.d)) {
            return k03.m;
        }
        if (uf1VarE.equals(vf1.a) || uf1VarE.equals(vf1.b)) {
            return k03.n;
        }
        return null;
    }

    @Override // com.aibrowser.runtime.ey2
    public final List g() {
        Object objA = this.o.a();
        objA.getClass();
        return (List) objA;
    }

    @Override // com.aibrowser.runtime.dy2
    public final List getAnnotations() {
        Object objA = this.m.a();
        objA.getClass();
        return (List) objA;
    }

    @Override // com.aibrowser.runtime.ey2, com.aibrowser.runtime.d03
    public final List getTypeParameters() {
        Object objA = this.q.a();
        objA.getClass();
        return (List) objA;
    }

    @Override // com.aibrowser.runtime.ey2
    public final a03 k() {
        Object objA = this.p.a();
        objA.getClass();
        return (a03) objA;
    }

    @Override // com.aibrowser.runtime.r25
    public final eq3 n() {
        eq3 eq3Var = this.k.b;
        if (eq3Var != null) {
            return eq3Var;
        }
        fq3 fq3VarN = W().n();
        fq3VarN.getClass();
        int iOrdinal = fq3VarN.ordinal();
        if (iOrdinal == 0) {
            return eq3.FINAL;
        }
        if (iOrdinal == 1) {
            return eq3.SEALED;
        }
        if (iOrdinal == 2) {
            return eq3.OPEN;
        }
        if (iOrdinal == 3) {
            return eq3.ABSTRACT;
        }
        bv1.p();
        return null;
    }

    @Override // com.aibrowser.runtime.s25, com.aibrowser.runtime.r25
    public final List r() {
        Object objA = this.n.a();
        objA.getClass();
        return (List) objA;
    }
}
