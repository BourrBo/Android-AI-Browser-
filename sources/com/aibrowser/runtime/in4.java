package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class in4 {
    public static final rg a;
    public static final vj8 b;
    public static final zs8 c;

    static {
        String property = System.getProperty("java.vm.name");
        property.getClass();
        if (property.equals("RoboVM")) {
            a = null;
            b = new vj8((byte) 29);
            c = new zs8((byte) 17);
        } else if (property.equals("Dalvik")) {
            a = new rg((byte) 0);
            b = new e35((byte) 0);
            c = new fe0((byte) 17);
        } else {
            a = null;
            b = new e35((byte) 1);
            c = new fe0((byte) 17);
        }
    }
}
