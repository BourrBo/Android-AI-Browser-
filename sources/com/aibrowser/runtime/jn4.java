package com.aibrowser.runtime;

import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jn4 {
    public static volatile dc a;
    public static final Logger b;

    static {
        try {
            for (Map.Entry entry : pg.b.entrySet()) {
                pg.a((String) entry.getKey(), (String) entry.getValue());
            }
        } catch (RuntimeException e) {
            System.err.println("Possibly running android unit test without robolectric");
            e.printStackTrace();
        } catch (UnsatisfiedLinkError e2) {
            System.err.println("Possibly running android unit test without robolectric");
            e2.printStackTrace();
        }
        a = new dc();
        b = Logger.getLogger(r34.class.getName());
    }

    public final String toString() {
        return getClass().getSimpleName();
    }
}
