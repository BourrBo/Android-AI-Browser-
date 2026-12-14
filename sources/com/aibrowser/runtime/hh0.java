package com.aibrowser.runtime;

import android.graphics.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hh0 extends kg0 implements xq1 {
    public gg0 q;
    public final LinkedHashMap p = new LinkedHashMap();
    public final ConcurrentHashMap r = new ConcurrentHashMap();
    public final u95 s = new u95(this, (byte) 11);

    @Override // com.aibrowser.runtime.xq1
    public final v2 a() {
        return this.q;
    }

    @Override // com.aibrowser.runtime.kg0
    public final pi6 c(int i) {
        return f(i, "GID+" + i);
    }

    @Override // com.aibrowser.runtime.e42
    public final List d() {
        return (List) this.l.get("FontMatrix");
    }

    public final li6 e(String str) {
        eg0 eg0Var = this.m;
        if (eg0Var.a) {
            lw.r("Not a Type 1-equivalent font");
            return null;
        }
        Integer num = (Integer) eg0Var.d.get(str);
        return f(this.m.d(num == null ? 0 : num.intValue()), str);
    }

    public final pi6 f(int i, String str) {
        Integer numValueOf = Integer.valueOf(i);
        ConcurrentHashMap concurrentHashMap = this.r;
        pi6 pi6Var = (pi6) concurrentHashMap.get(numValueOf);
        if (pi6Var != null) {
            return pi6Var;
        }
        byte[][] bArr = this.n;
        byte[] bArr2 = i < bArr.length ? bArr[i] : null;
        if (bArr2 == null) {
            bArr2 = bArr[0];
        }
        pf0 pf0Var = new pf0((byte) 5);
        pf0Var.l = 0;
        pf0Var.m = 0;
        pf0Var.n = null;
        byte[][] bArr3 = this.o;
        LinkedHashMap linkedHashMap = this.p;
        List listC = pf0Var.c(bArr2, bArr3, (byte[][]) linkedHashMap.get("Subrs"), true);
        String str2 = this.k;
        LinkedHashMap linkedHashMap2 = this.l;
        Object obj = linkedHashMap2.get("defaultWidthX");
        if (obj == null) {
            obj = linkedHashMap.get("defaultWidthX");
        }
        Number number = (Number) obj;
        int iIntValue = number == null ? 1000 : number.intValue();
        Object obj2 = linkedHashMap2.get("nominalWidthX");
        if (obj2 == null) {
            obj2 = linkedHashMap.get("nominalWidthX");
        }
        Number number2 = (Number) obj2;
        pi6 pi6Var2 = new pi6(this.s, str2, str, i, listC, iIntValue, number2 != null ? number2.intValue() : 0);
        concurrentHashMap.put(Integer.valueOf(i), pi6Var2);
        return pi6Var2;
    }

    @Override // com.aibrowser.runtime.e42
    public final boolean m(String str) {
        eg0 eg0Var = this.m;
        if (eg0Var.a) {
            lw.r("Not a Type 1-equivalent font");
            return false;
        }
        Integer num = (Integer) eg0Var.d.get(str);
        return this.m.d(num == null ? 0 : num.intValue()) != 0;
    }

    @Override // com.aibrowser.runtime.e42
    public final float t(String str) {
        return e(str).b();
    }

    @Override // com.aibrowser.runtime.e42
    public final Path w(String str) {
        return e(str).a();
    }
}
