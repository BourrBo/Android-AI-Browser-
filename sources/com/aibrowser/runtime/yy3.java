package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yy3 {
    public static final xy3 a;
    public static final xy3 b;

    static {
        lx4 lx4Var = lx4.c;
        xy3 xy3Var = null;
        try {
            xy3Var = (xy3) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = xy3Var;
        b = new xy3();
    }
}
