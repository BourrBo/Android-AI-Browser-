package com.aibrowser.runtime;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ae2 extends h0 {
    public final zz2 a;
    public final zz2 b;
    public final /* synthetic */ byte c;
    public final zd2 d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ae2(zz2 zz2Var, zz2 zz2Var2, byte b) {
        this(zz2Var, zz2Var2, (char) 0);
        this.c = b;
        zz2Var.getClass();
        zz2Var2.getClass();
        switch (b) {
            case 1:
                this(zz2Var, zz2Var2, (char) 0);
                nn5 nn5VarD = zz2Var.d();
                nn5 nn5VarD2 = zz2Var2.d();
                nn5VarD.getClass();
                nn5VarD2.getClass();
                this.d = new zd2("kotlin.collections.LinkedHashMap", nn5VarD, nn5VarD2);
                break;
            default:
                nn5 nn5VarD3 = zz2Var.d();
                nn5 nn5VarD4 = zz2Var2.d();
                nn5VarD3.getClass();
                nn5VarD4.getClass();
                this.d = new zd2("kotlin.collections.HashMap", nn5VarD3, nn5VarD4);
                break;
        }
    }

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        h(obj);
        nn5 nn5VarD = d();
        nn5VarD.getClass();
        he heVarK = heVar.k(nn5VarD);
        Iterator itG = g(obj);
        int i = 0;
        while (itG.hasNext()) {
            Map.Entry entry = (Map.Entry) itG.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            heVarK.P(d(), i, this.a, key);
            i += 2;
            heVarK.P(d(), i2, this.b, value);
        }
        heVarK.V(nn5VarD);
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        byte b = this.c;
        return this.d;
    }

    @Override // com.aibrowser.runtime.h0
    public final Object e() {
        switch (this.c) {
            case 0:
                return new HashMap();
            default:
                return new LinkedHashMap();
        }
    }

    @Override // com.aibrowser.runtime.h0
    public final int f(Object obj) {
        int size;
        switch (this.c) {
            case 0:
                HashMap map = (HashMap) obj;
                map.getClass();
                size = map.size();
                break;
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
                linkedHashMap.getClass();
                size = linkedHashMap.size();
                break;
        }
        return size * 2;
    }

    @Override // com.aibrowser.runtime.h0
    public final Iterator g(Object obj) {
        switch (this.c) {
            case 0:
                Map map = (Map) obj;
                map.getClass();
                return map.entrySet().iterator();
            default:
                Map map2 = (Map) obj;
                map2.getClass();
                return map2.entrySet().iterator();
        }
    }

    @Override // com.aibrowser.runtime.h0
    public final int h(Object obj) {
        switch (this.c) {
            case 0:
                Map map = (Map) obj;
                map.getClass();
                return map.size();
            default:
                Map map2 = (Map) obj;
                map2.getClass();
                return map2.size();
        }
    }

    @Override // com.aibrowser.runtime.h0
    public final void j(kx0 kx0Var, int i, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        Object objO = kx0Var.o(d(), i, this.a, null);
        int iL = kx0Var.l(d());
        if (iL != i + 1) {
            lw.e(ps4.g(i, iL, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            return;
        }
        boolean zContainsKey = map.containsKey(objO);
        zz2 zz2Var = this.b;
        map.put(objO, (!zContainsKey || (zz2Var.d().h() instanceof it4)) ? kx0Var.o(d(), iL, zz2Var, null) : kx0Var.o(d(), iL, zz2Var, il3.S(objO, map)));
    }

    @Override // com.aibrowser.runtime.h0
    public final Object k(Object obj) {
        switch (this.c) {
            case 0:
                throw null;
            default:
                throw null;
        }
    }

    @Override // com.aibrowser.runtime.h0
    public final Object l(Object obj) {
        switch (this.c) {
            case 0:
                HashMap map = (HashMap) obj;
                map.getClass();
                return map;
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
                linkedHashMap.getClass();
                return linkedHashMap;
        }
    }

    public ae2(zz2 zz2Var, zz2 zz2Var2, char c) {
        this.a = zz2Var;
        this.b = zz2Var2;
    }
}
