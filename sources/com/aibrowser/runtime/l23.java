package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l23 {
    public static final /* synthetic */ yz2[] q = {new au3(l23.class, "_hasSetter", "get_hasSetter()Z", 0), new au3(l23.class, "_hasGetter", "get_hasGetter()Z", 0)};
    public int a;
    public final String b;
    public final m23 c;
    public final m23 d;
    public final ArrayList e;
    public n23 f;
    public final ArrayList g;
    public final ArrayList h;
    public r23 i;
    public n23 j;
    public final ArrayList k;
    public final LinkedHashMap l;
    public final ArrayList m;
    public final ArrayList n;
    public final ArrayList o;
    public final ArrayList p;

    public l23(int i, int i2, int i3, String str) {
        int i4;
        str.getClass();
        this.a = i;
        this.b = str;
        a02 a02Var = d02.C;
        a02Var.getClass();
        zz1 zz1Var = new zz1(a02Var, 1);
        wz1 wz1Var = wz1.r;
        int i5 = zz1Var.b;
        if (i5 != 1 || (i4 = zz1Var.c) != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var, " was passed"));
            throw null;
        }
        a02 a02Var2 = d02.B;
        a02Var2.getClass();
        zz1 zz1Var2 = new zz1(a02Var2, 1);
        if (zz1Var2.b != 1 || zz1Var2.c != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var2, " was passed"));
            throw null;
        }
        int i6 = 1 << zz1Var2.a;
        m23 m23Var = new m23(i2);
        yz2[] yz2VarArr = q;
        yz2VarArr[1].getClass();
        wz1Var.G(this, Integer.valueOf(i6 | this.a));
        this.c = m23Var;
        yz2VarArr[0].getClass();
        this.d = ((((Number) wz1Var.get(this)).intValue() >>> zz1Var.a) & ((1 << i5) - 1)) == i4 ? new m23(i3) : null;
        this.e = new ArrayList(0);
        this.g = new ArrayList(0);
        new ArrayList(0);
        this.h = new ArrayList();
        this.k = new ArrayList(0);
        this.l = new LinkedHashMap(0);
        this.m = new ArrayList(0);
        this.n = new ArrayList(0);
        this.o = new ArrayList(0);
        qo3.a.getClass();
        List listA = po3.a();
        ArrayList arrayList = new ArrayList(js0.p0(listA, 10));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((vw2) ((qo3) it.next())).getClass();
            arrayList.add(new dx2());
        }
        this.p = arrayList;
    }
}
