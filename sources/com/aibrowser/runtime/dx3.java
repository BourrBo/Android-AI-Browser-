package com.aibrowser.runtime;

import android.os.Bundle;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dx3 {
    public static final c60 b;
    public static final b60 c;
    public static final b60 d;
    public static final c60 e;
    public static final b60 f;
    public static final b60 g;
    public static final c60 h;
    public static final b60 i;
    public static final b60 j;
    public static final c60 k;
    public static final b60 l;
    public static final b60 m;
    public static final c60 n;
    public static final b60 o;
    public static final b60 p;
    public final boolean a;

    static {
        boolean z = false;
        b = new c60((byte) 2, z);
        boolean z2 = true;
        c = new b60((byte) 4, z2);
        d = new b60((byte) 5, z2);
        e = new c60((byte) 3, z);
        f = new b60((byte) 6, z2);
        g = new b60((byte) 7, z2);
        h = new c60((byte) 1, z);
        i = new b60((byte) 2, z2);
        j = new b60((byte) 3, z2);
        byte b2 = 0;
        k = new c60(b2, z);
        l = new b60(b2, z2);
        m = new b60((byte) 1, z2);
        n = new c60((byte) 4, z2);
        o = new b60((byte) 8, z2);
        p = new b60((byte) 9, z2);
    }

    public dx3(boolean z) {
        this.a = z;
    }

    public Object a(String str, Bundle bundle) {
        bundle.getClass();
        str.getClass();
        Object obj = bundle.get(str);
        if (obj instanceof List) {
            return (List) obj;
        }
        return null;
    }

    public abstract String b();

    public Object c(String str) {
        throw new UnsupportedOperationException("Parcelables don't support default values.");
    }

    public Object d(String str, Object obj) {
        return c(str);
    }

    public abstract void e(Bundle bundle, String str, Object obj);

    public String f(Object obj) {
        return String.valueOf(obj);
    }

    public final String toString() {
        return b();
    }
}
