package com.aibrowser.runtime;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public enum z23 {
    UNKNOWN(0),
    CLASS(1),
    FILE_FACADE(2),
    SYNTHETIC_CLASS(3),
    MULTIFILE_CLASS(4),
    MULTIFILE_CLASS_PART(5);

    public static final sr8 l = new sr8((byte) 25);
    public static final LinkedHashMap m;
    public final byte k;

    static {
        z23[] z23VarArrValues = values();
        int iT = il3.T(z23VarArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iT < 16 ? 16 : iT);
        for (z23 z23Var : z23VarArrValues) {
            linkedHashMap.put(Integer.valueOf(z23Var.k), z23Var);
        }
        m = linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    z23(int i) {
        this.k = i;
    }
}
