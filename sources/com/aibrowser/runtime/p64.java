package com.aibrowser.runtime;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class p64 {
    public static final ConcurrentHashMap d = new ConcurrentHashMap();
    public final String a;
    public byte[] b;
    public vh0 c;

    public p64(String str) {
        this.a = str;
        if (str.startsWith("/")) {
            lw.n(ps4.l("Operators are not allowed to start with / '", str, "'"));
            throw null;
        }
    }

    public static p64 a(String str) {
        if (str.equals("ID") || "BI".equals(str)) {
            return new p64(str);
        }
        ConcurrentHashMap concurrentHashMap = d;
        p64 p64Var = (p64) concurrentHashMap.get(str);
        return (p64Var == null && (p64Var = (p64) concurrentHashMap.putIfAbsent(str, new p64(str))) == null) ? (p64) concurrentHashMap.get(str) : p64Var;
    }

    public final String toString() {
        return ps4.n(new StringBuilder("PDFOperator{"), this.a, "}");
    }
}
