package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s25 implements r25 {
    public final fy2 k;
    public final a35 l;

    public s25(fy2 fy2Var) {
        fy2Var.getClass();
        this.k = fy2Var;
        this.l = en7.a(null, new lf4(0, this, t25.class, "computeAbsentArguments", "computeAbsentArguments(Lkotlin/reflect/jvm/internal/ReflectKCallable;)[Ljava/lang/Object;", 1, (byte) 4));
    }

    public final Object T(Object... objArr) throws mi2 {
        try {
            return s().d(objArr);
        } catch (IllegalAccessException e) {
            throw new mi2(e);
        }
    }

    @Override // com.aibrowser.runtime.r25
    public List r() {
        return g();
    }

    @Override // com.aibrowser.runtime.ey2
    public final Object u(LinkedHashMap linkedHashMap) throws mi2 {
        Object objB;
        boolean z = false;
        if (t25.d(this)) {
            List<rz2> listG = g();
            ArrayList arrayList = new ArrayList(js0.p0(listG, 10));
            for (rz2 rz2Var : listG) {
                if (linkedHashMap.containsKey(rz2Var)) {
                    objB = linkedHashMap.get(rz2Var);
                    if (objB == null) {
                        bv1.f(41, rz2Var, "Annotation argument value cannot be null (");
                        return null;
                    }
                } else if (rz2Var.R()) {
                    objB = null;
                } else {
                    if (!rz2Var.E()) {
                        zu3.v("No argument provided for a required parameter: ", rz2Var);
                        return null;
                    }
                    objB = t25.b(rz2Var.getType());
                }
                arrayList.add(objB);
            }
            jk0 jk0VarY = y();
            if (jk0VarY == null) {
                bv1.y("This callable does not support a default call: ", this);
                return null;
            }
            try {
                return jk0VarY.d(arrayList.toArray(new Object[0]));
            } catch (IllegalAccessException e) {
                throw new mi2(e);
            }
        }
        List<rz2> listG2 = g();
        if (listG2.isEmpty()) {
            try {
                return s().d(i() ? new g11[]{null} : new g11[0]);
            } catch (IllegalAccessException e2) {
                throw new mi2(e2);
            }
        }
        int size = (i() ? 1 : 0) + listG2.size();
        Object[] objArr = (Object[]) ((Object[]) this.l.a()).clone();
        if (i()) {
            objArr[listG2.size()] = null;
        }
        int i = 0;
        for (rz2 rz2Var2 : listG2) {
            if (linkedHashMap.containsKey(rz2Var2)) {
                objArr[rz2Var2.getIndex()] = linkedHashMap.get(rz2Var2);
            } else if (rz2Var2.R()) {
                int i2 = (i / 32) + size;
                Object obj = objArr[i2];
                obj.getClass();
                objArr[i2] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i % 32)));
                z = true;
            } else if (!rz2Var2.E()) {
                zu3.v("No argument provided for a required parameter: ", rz2Var2);
                return null;
            }
            if (rz2Var2.h() == qz2.n || rz2Var2.h() == qz2.l) {
                i++;
            }
        }
        if (!z) {
            try {
                return s().d(Arrays.copyOf(objArr, size));
            } catch (IllegalAccessException e3) {
                throw new mi2(e3);
            }
        }
        jk0 jk0VarY2 = y();
        if (jk0VarY2 == null) {
            bv1.y("This callable does not support a default call: ", this);
            return null;
        }
        try {
            return jk0VarY2.d(objArr);
        } catch (IllegalAccessException e4) {
            throw new mi2(e4);
        }
    }
}
