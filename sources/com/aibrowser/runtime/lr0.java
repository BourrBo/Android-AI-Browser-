package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lr0 implements zd0, t21, yv5, d42, ow, qw, n31, eu4, dv0 {
    public static final oe A;
    public static final oe B;
    public static final oe C;
    public static final lr0 D;
    public static final /* synthetic */ lr0 G;
    public static final rk5 J;
    public static final rk5 K;
    public static final rk5 L;
    public static final rk5 M;
    public static final rk5 N;
    public final /* synthetic */ byte k;
    public static final x30 l = new x30(-1.0f, -1.0f);
    public static final x30 m = new x30(0.0f, -1.0f);
    public static final x30 n = new x30(1.0f, -1.0f);
    public static final x30 o = new x30(-1.0f, 0.0f);
    public static final x30 p = new x30(0.0f, 0.0f);
    public static final x30 q = new x30(1.0f, 0.0f);
    public static final x30 r = new x30(-1.0f, 1.0f);
    public static final x30 s = new x30(0.0f, 1.0f);
    public static final x30 t = new x30(1.0f, 1.0f);
    public static final w30 u = new w30(-1.0f);
    public static final w30 v = new w30(0.0f);
    public static final w30 w = new w30(1.0f);
    public static final v30 x = new v30(-1.0f);
    public static final v30 y = new v30(0.0f);
    public static final v30 z = new v30(1.0f);
    public static final p53 E = p53.k;
    public static final zc1 F = new zc1(1.0f, 1.0f);
    public static final lr0 H = new lr0(5);
    public static final /* synthetic */ lr0 I = new lr0(6);
    public static final zu3 O = new zu3();

    static {
        byte b = 0;
        A = new oe(b);
        byte b2 = 1;
        B = new oe(b2);
        byte b3 = 2;
        C = new oe(b3);
        byte b4 = 3;
        D = new lr0(b4);
        byte b5 = 4;
        G = new lr0(b5);
        J = new rk5(b);
        K = new rk5(b2);
        L = new rk5(b3);
        M = new rk5(b4);
        N = new rk5(b5);
    }

    public /* synthetic */ lr0(byte b) {
        this.k = b;
    }

    public static ArrayList c(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((nx4) obj) != nx4.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(js0.p0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((nx4) it.next()).toString());
        }
        return arrayList2;
    }

    public static byte[] e(List list) {
        id0 id0Var = new id0();
        for (String str : c(list)) {
            id0Var.l0(str.length());
            id0Var.q0(str);
        }
        return id0Var.J();
    }

    @Override // com.aibrowser.runtime.zd0
    public wc1 a() {
        return F;
    }

    @Override // com.aibrowser.runtime.ow, com.aibrowser.runtime.qw
    public float b() {
        return 0.0f;
    }

    @Override // com.aibrowser.runtime.ow
    public void c0(wc1 wc1Var, int i, int[] iArr, p53 p53Var, int[] iArr2) {
        if (p53Var == p53.k) {
            ds3.b0(i, iArr, iArr2, false);
        } else {
            ds3.b0(i, iArr, iArr2, true);
        }
    }

    @Override // com.aibrowser.runtime.qw
    public void g(int i, cm3 cm3Var, int[] iArr, int[] iArr2) {
        ds3.b0(i, iArr, iArr2, false);
    }

    @Override // com.aibrowser.runtime.zd0
    public p53 getLayoutDirection() {
        return E;
    }

    @Override // com.aibrowser.runtime.zd0
    public long h() {
        return 9205357640488583168L;
    }

    @Override // com.aibrowser.runtime.yv5
    public boolean j(Object obj, Object obj2) {
        return false;
    }

    @Override // com.aibrowser.runtime.dv0
    public Object k(x55 x55Var) {
        switch (this.k) {
            case 23:
                return new d45(x55Var.N(c45.class));
            case 24:
                or8.c();
                return new wz7((byte) 0);
            default:
                return new dm8((tn8) x55Var.y(tn8.class), (uv1) x55Var.y(uv1.class));
        }
    }

    public String toString() {
        switch (this.k) {
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return "NeverEqualPolicy";
            case lo8.b /* 10 */:
                return "Arrangement#SpaceBetween";
            case lo8.c /* 12 */:
                return "CompositionErrorContext";
            case 18:
                int iHashCode = hashCode();
                rl3.u(16);
                String string = Integer.toString(iHashCode, 16);
                string.getClass();
                return ps4.m("CreationExtras.Key@", string, "<", f35.a.b(jc5.class).C(), ">");
            case 20:
                return "ReusedSlotId";
            case 22:
                int iHashCode2 = hashCode();
                rl3.u(16);
                String string2 = Integer.toString(iHashCode2, 16);
                string2.getClass();
                return ps4.m("CreationExtras.Key@", string2, "<", f35.a.b(String.class).C(), ">");
            default:
                return super.toString();
        }
    }

    @Override // com.aibrowser.runtime.eu4
    public void d() {
    }

    @Override // com.aibrowser.runtime.eu4
    public void f(int i, Object obj) {
    }
}
