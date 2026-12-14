package com.aibrowser.runtime;

import android.graphics.Path;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dg0 extends kg0 {
    public String p;
    public String q;
    public int r;
    public LinkedList s;
    public mi8 t;
    public final ConcurrentHashMap u;
    public final u95 v;

    public dg0() {
        new LinkedList();
        this.s = new LinkedList();
        this.u = new ConcurrentHashMap();
        this.v = new u95(this, (byte) 10);
    }

    public static int f(String str) {
        if (str.startsWith("\\")) {
            return Integer.parseInt(str.substring(1));
        }
        lw.n("Invalid selector");
        return 0;
    }

    @Override // com.aibrowser.runtime.e42
    public final List d() {
        return (List) this.l.get("FontMatrix");
    }

    @Override // com.aibrowser.runtime.kg0
    /* JADX INFO: renamed from: e */
    public final jh0 c(int i) {
        Integer numValueOf = Integer.valueOf(i);
        ConcurrentHashMap concurrentHashMap = this.u;
        jh0 jh0Var = (jh0) concurrentHashMap.get(numValueOf);
        if (jh0Var != null) {
            return jh0Var;
        }
        int iC = this.m.c(i);
        byte[][] bArr = this.n;
        byte[] bArr2 = bArr[iC];
        int iIntValue = 0;
        if (bArr2 == null) {
            bArr2 = bArr[0];
        }
        pf0 pf0Var = new pf0((byte) 5);
        pf0Var.l = 0;
        pf0Var.m = 0;
        pf0Var.n = null;
        Locale locale = Locale.US;
        String.format(locale, "%04x", Integer.valueOf(i));
        byte[][] bArr3 = this.o;
        int iA = this.t.a(iC);
        List listC = pf0Var.c(bArr2, bArr3, iA != -1 ? (byte[][]) ((Map) this.s.get(iA)).get("Subrs") : null, true);
        String str = this.k;
        int iA2 = this.t.a(iC);
        int iIntValue2 = 1000;
        if (iA2 != -1) {
            Map map = (Map) this.s.get(iA2);
            if (map.containsKey("defaultWidthX")) {
                iIntValue2 = ((Number) map.get("defaultWidthX")).intValue();
            }
        }
        int iA3 = this.t.a(iC);
        if (iA3 != -1) {
            Map map2 = (Map) this.s.get(iA3);
            if (map2.containsKey("nominalWidthX")) {
                iIntValue = ((Number) map2.get("nominalWidthX")).intValue();
            }
        }
        jh0 jh0Var2 = new jh0(this.v, str, String.format(locale, "%04x", Integer.valueOf(i)), iC, listC, iIntValue2, iIntValue);
        concurrentHashMap.put(Integer.valueOf(i), jh0Var2);
        return jh0Var2;
    }

    @Override // com.aibrowser.runtime.e42
    public final boolean m(String str) {
        return f(str) != 0;
    }

    @Override // com.aibrowser.runtime.e42
    public final float t(String str) {
        return c(f(str)).b();
    }

    @Override // com.aibrowser.runtime.e42
    public final Path w(String str) {
        return c(f(str)).a();
    }
}
