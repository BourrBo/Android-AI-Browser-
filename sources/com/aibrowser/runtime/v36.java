package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v36 {
    public static final boolean a;
    public static final boolean b;
    public static final boolean c;

    static {
        Object a65Var;
        Object a65Var2;
        Object a65Var3;
        try {
            a65Var = System.getProperty("kotlin.reflect.jvm.useK1Implementation");
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        if (a65Var instanceof a65) {
            a65Var = null;
        }
        String str = (String) a65Var;
        boolean z = false;
        a = str != null && Boolean.parseBoolean(str);
        try {
            a65Var2 = System.getProperty("kotlin.reflect.jvm.newFakeOverridesImplementation");
        } catch (Throwable th2) {
            a65Var2 = new a65(th2);
        }
        if (a65Var2 instanceof a65) {
            a65Var2 = null;
        }
        String str2 = (String) a65Var2;
        b = str2 != null && Boolean.parseBoolean(str2);
        try {
            a65Var3 = System.getProperty("kotlin.reflect.jvm.loadMetadataDirectly");
        } catch (Throwable th3) {
            a65Var3 = new a65(th3);
        }
        String str3 = (String) (a65Var3 instanceof a65 ? null : a65Var3);
        if (str3 != null && Boolean.parseBoolean(str3)) {
            z = true;
        }
        c = z;
    }
}
