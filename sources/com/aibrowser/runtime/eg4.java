package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class eg4 {
    public final kg4 a;
    public final ArrayList b;
    public final ArrayList c;
    public final LinkedHashMap d;
    public int e;
    public int f;
    public int g;
    public final rd0 h;
    public final rd0 i;
    public final LinkedHashMap j;
    public final oz5 k;

    public eg4(kg4 kg4Var) {
        this.a = kg4Var;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.c = arrayList;
        this.d = new LinkedHashMap();
        this.h = qp2.h(-1, 6, null);
        this.i = qp2.h(-1, 6, null);
        this.j = new LinkedHashMap();
        oz5 oz5Var = new oz5((byte) 20);
        oz5Var.K(ng3.k, kg3.b);
        this.k = oz5Var;
    }

    public final ch4 a(dt6 dt6Var) {
        Integer numValueOf;
        int iAbs;
        kg4 kg4Var = this.a;
        byte b = kg4Var.a;
        ArrayList arrayList = this.c;
        List listJ1 = is0.j1(arrayList);
        if (dt6Var != null) {
            int i = dt6Var.b;
            int i2 = dt6Var.e;
            int iB = b();
            int i3 = -this.e;
            int size = (arrayList.size() - 1) - this.e;
            int i4 = i3;
            while (i4 < i2) {
                iB += i4 > size ? b : ((zg4) arrayList.get(this.e + i4)).k.size();
                i4++;
            }
            if (i < 0) {
                iAbs = Math.abs(i) + (((zg4) arrayList.get(this.e + i2)).k.size() - 1);
            } else {
                iAbs = dt6Var.a;
                if (iAbs >= 0) {
                    iAbs = dt6Var.f;
                }
            }
            int i5 = iB + iAbs;
            if (i2 < i3) {
                i5 -= b;
            }
            numValueOf = Integer.valueOf(i5);
        } else {
            numValueOf = null;
        }
        return new ch4(listJ1, numValueOf, kg4Var, b());
    }

    public final int b() {
        if (this.a.c) {
            return this.f;
        }
        return 0;
    }

    public final int c() {
        Iterator it = this.c.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((zg4) it.next()).k.size();
        }
        return size;
    }

    public final boolean d(int i, ng3 ng3Var, zg4 zg4Var, Object obj) {
        ng3Var.getClass();
        zg4Var.getClass();
        int i2 = zg4Var.n;
        List list = zg4Var.k;
        int i3 = zg4Var.o;
        int iOrdinal = ng3Var.ordinal();
        LinkedHashMap linkedHashMap = this.d;
        ArrayList arrayList = this.b;
        ArrayList arrayList2 = this.c;
        if (iOrdinal == 0) {
            if (!arrayList2.isEmpty()) {
                lw.r("cannot receive multiple init calls");
                return false;
            }
            if (i != 0) {
                lw.r("init loadId must be the initial value, 0");
                return false;
            }
            arrayList.add(zg4Var);
            linkedHashMap.put(Integer.valueOf(zg4Var.hashCode()), obj);
            this.e = 0;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            this.g = i3;
            if (i2 == Integer.MIN_VALUE) {
                i2 = 0;
            }
            this.f = i2;
            return true;
        }
        LinkedHashMap linkedHashMap2 = this.j;
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                bv1.p();
                return false;
            }
            if (arrayList2.isEmpty()) {
                lw.r("should've received an init before append");
                return false;
            }
            if (i == 0) {
                arrayList.add(zg4Var);
                linkedHashMap.put(Integer.valueOf(zg4Var.hashCode()), obj);
                if (i3 == Integer.MIN_VALUE) {
                    int size = (this.a.c ? this.g : 0) - list.size();
                    i3 = size < 0 ? 0 : size;
                }
                this.g = i3 != Integer.MIN_VALUE ? i3 : 0;
                linkedHashMap2.remove(ng3.m);
                return true;
            }
        } else {
            if (arrayList2.isEmpty()) {
                lw.r("should've received an init before prepend");
                return false;
            }
            if (i == 0) {
                arrayList.add(0, zg4Var);
                linkedHashMap.put(Integer.valueOf(zg4Var.hashCode()), obj);
                this.e++;
                if (i2 == Integer.MIN_VALUE) {
                    int iB = b() - list.size();
                    i2 = iB < 0 ? 0 : iB;
                }
                this.f = i2 != Integer.MIN_VALUE ? i2 : 0;
                linkedHashMap2.remove(ng3.l);
                return true;
            }
        }
        return false;
    }

    public final af4 e(zg4 zg4Var, ng3 ng3Var) {
        int size;
        zg4Var.getClass();
        int iOrdinal = ng3Var.ordinal();
        if (iOrdinal == 0) {
            size = 0;
        } else if (iOrdinal == 1) {
            size = 0 - this.e;
        } else {
            if (iOrdinal != 2) {
                bv1.p();
                return null;
            }
            size = (this.c.size() - this.e) - 1;
        }
        List listV = qp2.V(new xf6(size, zg4Var.k));
        int iOrdinal2 = ng3Var.ordinal();
        kg4 kg4Var = this.a;
        oz5 oz5Var = this.k;
        if (iOrdinal2 == 0) {
            return new af4(ng3.k, listV, b(), kg4Var.c ? this.g : 0, oz5Var.M(), null);
        }
        if (iOrdinal2 == 1) {
            return new af4(ng3.l, listV, b(), -1, oz5Var.M(), null);
        }
        if (iOrdinal2 == 2) {
            return new af4(ng3.m, listV, -1, kg4Var.c ? this.g : 0, oz5Var.M(), null);
        }
        bv1.p();
        return null;
    }
}
