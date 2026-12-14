package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class oc3 extends na4 {
    public static final vb2 l;
    public int h;
    public vc4 i;
    public sl3 j;
    public final WeakHashMap k = new WeakHashMap();

    static {
        try {
            InputStream inputStreamA = pp2.b() ? pp2.a("com/tom_roush/pdfbox/resources/glyphlist/additional.txt") : vb2.class.getResourceAsStream("/com/tom_roush/pdfbox/resources/glyphlist/additional.txt");
            l = new vb2(vb2.d, inputStreamA);
            inputStreamA.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public oc3() {
        a(new r30((byte) 2));
        a(new r30((byte) 3));
        a(new r30((byte) 4));
        a(new r30((byte) 6));
        a(new r30((byte) 15));
        a(new r30((byte) 11));
        a(new r30((byte) 10));
        a(new r30((byte) 9));
        a(new r30((byte) 12));
        a(new r30((byte) 7));
        a(new r30((byte) 8));
        a(new r30((byte) 14));
        a(new hr5((byte) 0));
        a(new hr5((byte) 1));
        a(new r30((byte) 26));
        a(new r30((byte) 21));
        a(new r30((byte) 27));
        a(new r30((byte) 28));
        a(new r30((byte) 29));
        a(new r30((byte) 25));
        a(new hr5((byte) 2));
        a(new hr5((byte) 3));
    }

    @Override // com.aibrowser.runtime.na4
    public void i(kc4 kc4Var) {
        this.h = kc4Var.k();
        vc4 vc4VarH = kc4Var.h();
        this.i = vc4VarH;
        if (vc4VarH.e() == 0.0f && this.i.f() == 0.0f) {
            this.j = null;
        } else {
            this.j = sl3.i(-this.i.e(), -this.i.f());
        }
        super.i(kc4Var);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0046  */
    @Override // com.aibrowser.runtime.na4
    public final void r(sl3 sl3Var, ya4 ya4Var, int i, zp6 zp6Var) {
        float fN;
        String str;
        sl3 sl3VarO;
        int size;
        int i2;
        int i3;
        int i4;
        float f;
        ci6 ci6Var;
        lb4 lb4VarG = g();
        sl3 sl3Var2 = lb4VarG.n;
        sd4 sd4Var = lb4VarG.s;
        float f2 = sd4Var.p;
        float f3 = sd4Var.m / 100.0f;
        sl3 sl3Var3 = this.b;
        float fV = zp6Var.a;
        boolean z = ya4Var.z();
        vh0 vh0Var = ya4Var.k;
        if (z) {
            fV = ya4Var.v(i) / 1000.0f;
            if (ya4Var instanceof vd4) {
                ci6Var = ((vd4) ya4Var).C;
            } else if (ya4Var instanceof wd4) {
                p94 p94Var = ((wd4) ya4Var).t;
                if (p94Var instanceof r94) {
                    ci6Var = ((r94) p94Var).t;
                } else {
                    ci6Var = null;
                }
            } else {
                ci6Var = null;
            }
            if (ci6Var != null && ci6Var.L() != 1000) {
                fV *= 1000.0f / ci6Var.L();
            }
        }
        sl3 sl3VarO2 = sl3.i(fV * f2 * f3, zp6Var.b * f2).o(sl3Var3).o(sl3Var2);
        float fK = sl3VarO2.k();
        float fL = sl3VarO2.l();
        float fK2 = fK - sl3Var.k();
        WeakHashMap weakHashMap = this.k;
        Float fValueOf = (Float) weakHashMap.get(vh0Var);
        if (fValueOf == null) {
            y60 y60VarE = ya4Var.e();
            float f4 = y60VarE.b;
            if (f4 < -32768.0f) {
                y60VarE.b = -(f4 + 65536.0f);
            }
            float fA = y60VarE.a() / 2.0f;
            za4 za4VarP = ya4Var.p();
            if (za4VarP != null) {
                vh0 vh0Var2 = za4VarP.k;
                float fC = za4VarP.c();
                if (Float.compare(fC, 0.0f) != 0 && (fC < fA || Float.compare(fA, 0.0f) == 0)) {
                    fA = fC;
                }
                f = 1000.0f;
                float fQ0 = vh0Var2.q0(ci0.F, 0.0f);
                float fQ1 = vh0Var2.q0(ci0.e1, 0.0f);
                if (fC > fQ0 && fQ0 > 0.0f && fQ1 < 0.0f) {
                    float f5 = (fQ0 - fQ1) / 2.0f;
                    if (f5 < fA || Float.compare(fA, 0.0f) == 0) {
                        fA = f5;
                    }
                }
            } else {
                f = 1000.0f;
            }
            fValueOf = Float.valueOf(ya4Var instanceof zd4 ? ya4Var.d().q(0.0f, fA).y : fA / f);
            weakHashMap.put(vh0Var, fValueOf);
        }
        float fH = sl3Var.h() * fValueOf.floatValue();
        float f6 = ya4Var instanceof zd4 ? ya4Var.d().k[0] : 0.001f;
        try {
            fN = ya4Var.r() * f6;
        } catch (Throwable th) {
            Log.w("PdfBox-Android", th.getMessage(), th);
            fN = 0.0f;
        }
        if (fN == 0.0f) {
            fN = ya4Var.n() * f6 * 0.8f;
        }
        if (fN == 0.0f) {
            fN = 1.0f;
        }
        float fG = sl3Var.g() * fN;
        String strE = ya4Var.E(i, l);
        if (strE != null) {
            str = strE;
        } else if (!(ya4Var instanceof dd4)) {
            return;
        } else {
            str = new String(new char[]{(char) i});
        }
        sl3 sl3Var4 = this.j;
        if (sl3Var4 == null) {
            sl3VarO = sl3Var;
        } else {
            sl3VarO = sl3Var.o(sl3Var4);
            fK -= this.i.e();
            fL -= this.i.f();
        }
        float f7 = fK;
        int i5 = this.h;
        xb6 xb6Var = new xb6(i5, this.i.i(), this.i.d(), sl3VarO, f7, fL, Math.abs(fH), fK2, Math.abs(fG), str, new int[]{i}, ya4Var, f2, (int) (sl3Var3.g() * f2));
        sa4 sa4Var = (sa4) this;
        boolean z2 = sa4Var.z;
        float f8 = xb6Var.g;
        float f9 = xb6Var.f;
        if (z2) {
            String str2 = xb6Var.p;
            HashMap map = sa4Var.H;
            TreeMap treeMap = (TreeMap) map.get(str2);
            if (treeMap == null) {
                treeMap = new TreeMap();
                map.put(str2, treeMap);
            }
            float fC2 = (xb6Var.c(i5) / str2.length()) / 3.0f;
            Iterator it = treeMap.subMap(Float.valueOf(f9 - fC2), Float.valueOf(f9 + fC2)).values().iterator();
            while (it.hasNext()) {
                if (!((TreeSet) it.next()).subSet(Float.valueOf(f8 - fC2), Float.valueOf(f8 + fC2)).isEmpty()) {
                    return;
                }
            }
            TreeSet treeSet = (TreeSet) treeMap.get(Float.valueOf(f9));
            if (treeSet == null) {
                treeSet = new TreeSet();
                treeMap.put(Float.valueOf(f9), treeSet);
            }
            treeSet.add(Float.valueOf(f8));
        }
        if (sa4Var.A) {
            i4 = -1;
            size = -1;
            i2 = -1;
            i3 = -1;
            for (int i6 = 0; i6 < sa4Var.F.size() && i4 == -1; i6++) {
                vc4 vc4Var = (vc4) sa4Var.F.get(i6);
                if (vc4Var == null) {
                    i4 = 0;
                } else if (vc4Var.c(f9, f8)) {
                    i4 = (i6 * 2) + 1;
                } else if ((f9 < vc4Var.e() || f8 < vc4Var.h()) && size == -1) {
                    size = i6 * 2;
                } else if (f9 < vc4Var.e() && i2 == -1) {
                    i2 = i6 * 2;
                } else if (f8 < vc4Var.h() && i3 == -1) {
                    i3 = i6 * 2;
                }
            }
        } else {
            size = -1;
            i2 = -1;
            i3 = -1;
            i4 = 0;
        }
        ArrayList arrayList = sa4Var.G;
        if (i4 != -1) {
            size = i4;
        } else if (size == -1) {
            size = i2 != -1 ? i2 : i3 != -1 ? i3 : arrayList.size() - 1;
        }
        List list = (List) arrayList.get(size);
        if (list.isEmpty()) {
            list.add(xb6Var);
            return;
        }
        xb6 xb6Var2 = (xb6) list.get(list.size() - 1);
        if (xb6Var.i() && xb6Var2.a(xb6Var)) {
            xb6Var2.j(xb6Var);
            return;
        }
        if (!xb6Var2.i() || !xb6Var.a(xb6Var2)) {
            list.add(xb6Var);
            return;
        }
        xb6Var.j(xb6Var2);
        list.remove(list.size() - 1);
        list.add(xb6Var);
    }
}
