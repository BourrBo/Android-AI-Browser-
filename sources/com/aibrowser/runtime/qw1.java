package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qw1 {
    public static final pw1 a = new pw1();
    public static final pw1 b;

    static {
        lx4 lx4Var = lx4.c;
        pw1 pw1Var = null;
        try {
            pw1Var = (pw1) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = pw1Var;
    }
}
