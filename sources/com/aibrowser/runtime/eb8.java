package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class eb8 {
    public static final m73 a(k0 k0Var, rd3 rd3Var) {
        if (rd3Var.i.compareTo(cd3.k) <= 0) {
            zu3.j("Cannot configure ", k0Var, " to disposeComposition at Lifecycle ON_DESTROY: ", rd3Var, "is already destroyed");
            return null;
        }
        kc kcVar = new kc(k0Var, (byte) 4);
        rd3Var.a(kcVar);
        return new m73(rd3Var, kcVar, (byte) 27);
    }

    public static final uy3 b(t55 t55Var) {
        wd0 wd0VarW;
        int i = t55Var.n;
        long j = t55Var.v;
        long j2 = t55Var.w;
        he2 he2Var = t55Var.p;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = he2Var.iterator();
        while (true) {
            x0 x0Var = (x0) it;
            if (!x0Var.hasNext()) {
                break;
            }
            gh4 gh4Var = (gh4) x0Var.next();
            String str = (String) gh4Var.k;
            String str2 = (String) gh4Var.l;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Object arrayList = linkedHashMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(lowerCase, arrayList);
            }
            ((List) arrayList).add(str2);
        }
        sy3 sy3Var = new sy3(il3.Y(linkedHashMap));
        v55 v55Var = t55Var.q;
        return new uy3(i, j, j2, sy3Var, (v55Var == null || (wd0VarW = v55Var.W()) == null) ? null : new vw5(wd0VarW), t55Var);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0071  */
    /* JADX WARN: Code duplicated, block: B:26:0x008d A[LOOP:1: B:24:0x0087->B:26:0x008d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final t45 c(ty3 ty3Var, h11 h11Var) {
        yj0 yj0Var;
        rr rrVar;
        String str;
        rr rrVar2;
        ty3 ty3Var2;
        u45 u45Var;
        ArrayList arrayList;
        String str2;
        if (h11Var instanceof yj0) {
            yj0Var = (yj0) h11Var;
            int i = yj0Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                yj0Var.l = i - Integer.MIN_VALUE;
            } else {
                yj0Var = new yj0(h11Var);
            }
        } else {
            yj0Var = new yj0(h11Var);
        }
        Object obj = yj0Var.k;
        int i2 = yj0Var.l;
        rr rrVar3 = null;
        if (i2 != 0) {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
            xf0 xf0Var = (xf0) obj;
            if (xf0Var != null) {
                int i3 = w45.a;
                u45Var = new u45(xf0Var);
                ty3Var2 = null;
                rrVar2 = null;
                str = null;
            } else {
                ty3Var = null;
                rrVar = null;
                rrVar2 = null;
                str = null;
            }
            rrVar3.i(str, u45Var);
            sy3 sy3Var = ty3Var2.c;
            arrayList = new ArrayList(20);
            for (Map.Entry entry : sy3Var.a.entrySet()) {
                str2 = (String) entry.getKey();
                for (String str3 : (List) entry.getValue()) {
                    str2.getClass();
                    str3.getClass();
                    ki6.g(str2);
                    arrayList.add(str2);
                    arrayList.add(j06.K0(str3).toString());
                }
            }
            he2 he2Var = new he2((String[]) arrayList.toArray(new String[0]));
            rrVar2.getClass();
            rrVar2.n = ki6.d(he2Var);
            return new t45(rrVar2);
        }
        et2.M(obj);
        rrVar = new rr((byte) 6);
        rrVar.j(ty3Var.a);
        str = ty3Var.b;
        rrVar2 = rrVar;
        rr rrVar4 = rrVar;
        ty3Var2 = ty3Var;
        u45Var = null;
        rrVar3 = rrVar4;
        rrVar3.i(str, u45Var);
        sy3 sy3Var2 = ty3Var2.c;
        arrayList = new ArrayList(20);
        while (r5.hasNext()) {
            str2 = (String) entry.getKey();
            while (r1.hasNext()) {
                str2.getClass();
                str3.getClass();
                ki6.g(str2);
                arrayList.add(str2);
                arrayList.add(j06.K0(str3).toString());
            }
        }
        he2 he2Var2 = new he2((String[]) arrayList.toArray(new String[0]));
        rrVar2.getClass();
        rrVar2.n = ki6.d(he2Var2);
        return new t45(rrVar2);
    }
}
