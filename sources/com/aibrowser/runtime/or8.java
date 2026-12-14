package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class or8 {
    public static kj8 a;

    public static final aq0 a(ev3 ev3Var, int i) {
        ev3Var.getClass();
        return sc8.a(ev3Var.a(i), ev3Var.b(i));
    }

    public static final cv3 b(ev3 ev3Var, int i) {
        ev3Var.getClass();
        return cv3.d(ev3Var.getString(i));
    }

    public static synchronized void c() {
        uq8 uq8Var = new uq8();
        synchronized (or8.class) {
            try {
                kj8 kj8Var = a;
                if (kj8Var == null) {
                    kj8Var = new kj8((byte) 2);
                    a = kj8Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
