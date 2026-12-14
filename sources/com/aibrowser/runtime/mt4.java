package com.aibrowser.runtime;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public enum mt4 {
    BOOLEAN("Boolean"),
    CHAR("Char"),
    BYTE("Byte"),
    SHORT("Short"),
    INT("Int"),
    FLOAT("Float"),
    LONG("Long"),
    DOUBLE(sb4.h0);

    public final cv3 k;
    public final cv3 l;
    public final b73 m;
    public final b73 n;
    public static final Set o = ix.f1(new mt4[]{CHAR, BYTE, SHORT, INT, FLOAT, LONG, DOUBLE});

    mt4(String str) {
        this.k = cv3.e(str);
        this.l = cv3.e(str.concat("Array"));
        lt4 lt4Var = new lt4(this, (byte) 0);
        fc3 fc3Var = fc3.k;
        this.m = hw2.t(fc3Var, lt4Var);
        this.n = hw2.t(fc3Var, new lt4(this, (byte) 1));
    }
}
