package com.aibrowser.runtime;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class jv2 extends u0 {
    public final yu2 f;
    public final nn5 g;
    public int h;
    public boolean i;

    public jv2(nt2 nt2Var, yu2 yu2Var, String str, int i) {
        super(nt2Var, (i & 4) != 0 ? null : str);
        this.f = yu2Var;
        this.g = null;
    }

    @Override // com.aibrowser.runtime.u0
    public eu2 F(String str) {
        str.getClass();
        return (eu2) il3.S(str, T());
    }

    @Override // com.aibrowser.runtime.u0
    public String R(nn5 nn5Var, int i) {
        nn5Var.getClass();
        nt2 nt2Var = this.c;
        b91.I(nt2Var, nn5Var);
        String strF = nn5Var.f(i);
        if (this.e.f && !T().k.keySet().contains(strF)) {
            d45 d45VarA = um8.a(nt2Var);
            es3 es3Var = b91.d;
            f8 f8Var = new f8(nn5Var, nt2Var, (byte) 29);
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) d45VarA.l;
            Map map = (Map) concurrentHashMap.get(nn5Var);
            Object obj = null;
            Object objA = map != null ? map.get(es3Var) : null;
            if (objA == null) {
                objA = null;
            }
            if (objA == null) {
                objA = f8Var.a();
                Object concurrentHashMap2 = concurrentHashMap.get(nn5Var);
                if (concurrentHashMap2 == null) {
                    concurrentHashMap2 = new ConcurrentHashMap(2);
                    concurrentHashMap.put(nn5Var, concurrentHashMap2);
                }
                ((Map) concurrentHashMap2).put(es3Var, objA);
            }
            Map map2 = (Map) objA;
            for (Object obj2 : T().k.keySet()) {
                Integer num = (Integer) map2.get((String) obj2);
                if (num != null && num.intValue() == i) {
                    obj = obj2;
                    break;
                }
            }
            String str = (String) obj;
            if (str != null) {
                return str;
            }
        }
        return strF;
    }

    @Override // com.aibrowser.runtime.u0
    /* JADX INFO: renamed from: Y */
    public yu2 T() {
        return this.f;
    }

    @Override // com.aibrowser.runtime.u0, com.aibrowser.runtime.t91
    public final kx0 a(nn5 nn5Var) {
        nn5Var.getClass();
        nn5 nn5Var2 = this.g;
        if (nn5Var != nn5Var2) {
            return super.a(nn5Var);
        }
        eu2 eu2VarG = G();
        String strA = nn5Var2.a();
        boolean z = eu2VarG instanceof yu2;
        nt2 nt2Var = this.c;
        if (z) {
            return new jv2(nt2Var, (yu2) eu2VarG, this.d, nn5Var2);
        }
        StringBuilder sb = new StringBuilder("Expected ");
        g35 g35Var = f35.a;
        sb.append(g35Var.b(yu2.class).C());
        sb.append(", but had ");
        sb.append(g35Var.b(eu2VarG.getClass()).C());
        throw new cu2(qm8.f(-1, ps4.n(sb, " as the serialized body of ", strA), V(), null, nt2Var.a.h ? qm8.i(-1, eu2VarG.toString()).toString() : null));
    }

    @Override // com.aibrowser.runtime.kx0
    public int l(nn5 nn5Var) {
        nn5Var.getClass();
        while (this.h < nn5Var.e()) {
            int i = this.h;
            this.h = i + 1;
            String strS = S(nn5Var, i);
            int i2 = this.h - 1;
            this.i = false;
            if (!T().containsKey(strS)) {
                boolean z = (this.c.a.c || nn5Var.k(i2) || !nn5Var.i(i2).c()) ? false : true;
                this.i = z;
                if (z) {
                }
            }
            return i2;
        }
        return -1;
    }

    @Override // com.aibrowser.runtime.u0, com.aibrowser.runtime.t91
    public final boolean q() {
        return !this.i && super.q();
    }

    @Override // com.aibrowser.runtime.u0, com.aibrowser.runtime.kx0
    public void r(nn5 nn5Var) {
        Set setC;
        nn5Var.getClass();
        nt2 nt2Var = this.c;
        if (b91.E(nt2Var, nn5Var) || (nn5Var.h() instanceof mp4)) {
            return;
        }
        b91.I(nt2Var, nn5Var);
        if (this.e.f) {
            Set setM = he.m(nn5Var);
            d45 d45Var = nt2Var.c;
            es3 es3Var = b91.d;
            Map map = (Map) ((ConcurrentHashMap) d45Var.l).get(nn5Var);
            Object obj = map != null ? map.get(es3Var) : null;
            if (obj == null) {
                obj = null;
            }
            Map map2 = (Map) obj;
            Set setKeySet = map2 != null ? map2.keySet() : null;
            if (setKeySet == null) {
                setKeySet = sq1.k;
            }
            setC = ko5.C(setM, setKeySet);
        } else {
            setC = he.m(nn5Var);
        }
        for (String str : T().k.keySet()) {
            if (!setC.contains(str) && !qp2.o(str, this.d)) {
                throw new cu2(qm8.f(-1, ps4.f('\'', "Encountered an unknown key '", str), V(), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.", nt2Var.a.h ? qm8.i(-1, T().toString()).toString() : null));
            }
        }
    }

    public jv2(nt2 nt2Var, yu2 yu2Var, String str, nn5 nn5Var) {
        super(nt2Var, str);
        this.f = yu2Var;
        this.g = nn5Var;
    }
}
