package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gf3 {
    public static final ff3 a;
    public static final ff3 b;

    static {
        lx4 lx4Var = lx4.c;
        ff3 ff3Var = null;
        try {
            ff3Var = (ff3) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = ff3Var;
        b = new ff3();
    }
}
