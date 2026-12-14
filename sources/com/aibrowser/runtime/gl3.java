package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gl3 {
    public static final fl3 a;
    public static final fl3 b;

    static {
        lx4 lx4Var = lx4.c;
        fl3 fl3Var = null;
        try {
            fl3Var = (fl3) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = fl3Var;
        b = new fl3();
    }
}
