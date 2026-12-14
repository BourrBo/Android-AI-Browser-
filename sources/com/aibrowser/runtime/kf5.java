package com.aibrowser.runtime;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kf5 extends k1 {
    public final gy2 a;
    public final b73 b;
    public final Map c;
    public final LinkedHashMap d;

    public kf5(String str, gy2 gy2Var, gy2[] gy2VarArr, zz2[] zz2VarArr) {
        gy2Var.getClass();
        this.a = gy2Var;
        this.b = hw2.t(fc3.k, new m73(str, this, (byte) 9));
        if (gy2VarArr.length != zz2VarArr.length) {
            throw new IllegalArgumentException("All subclasses of sealed class " + gy2Var.C() + " should be marked @Serializable");
        }
        Map mapX = il3.X(ix.g1(gy2VarArr, zz2VarArr));
        this.c = mapX;
        Set<Map.Entry> setEntrySet = mapX.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : setEntrySet) {
            String strA = ((zz2) entry.getValue()).d().a();
            Object obj = linkedHashMap.get(strA);
            if (obj == null) {
                linkedHashMap.containsKey(strA);
            }
            Map.Entry entry2 = (Map.Entry) obj;
            if (entry2 != null) {
                StringBuilder sb = new StringBuilder("Multiple sealed subclasses of '");
                sb.append(this.a);
                sb.append("' have the same serial name '");
                sb.append(strA);
                sb.append("': '");
                sb.append(entry2.getKey());
                Object key = entry.getKey();
                sb.append("', '");
                sb.append(key);
                sb.append('\'');
                throw new IllegalStateException(sb.toString().toString());
            }
            linkedHashMap.put(strA, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(il3.T(linkedHashMap.size()));
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (zz2) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.d = linkedHashMap2;
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return (nn5) this.b.getValue();
    }

    @Override // com.aibrowser.runtime.k1
    public final zz2 e(he heVar, Object obj) {
        zz2 zz2Var;
        obj.getClass();
        zz2 zz2Var2 = (zz2) this.c.get(f35.a.b(obj.getClass()));
        if (zz2Var2 != null) {
            zz2Var = zz2Var2;
        } else {
            super.e(heVar, obj);
            zz2Var = null;
        }
        if (zz2Var != null) {
            return zz2Var;
        }
        return null;
    }

    @Override // com.aibrowser.runtime.k1
    public final zz2 f(kx0 kx0Var, String str) {
        zz2 zz2Var = (zz2) this.d.get(str);
        if (zz2Var != null) {
            return zz2Var;
        }
        super.f(kx0Var, str);
        return null;
    }

    @Override // com.aibrowser.runtime.k1
    public final gy2 g() {
        return this.a;
    }
}
