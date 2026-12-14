package com.aibrowser.runtime;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ns4 extends ra2 {
    private static final ns4 DEFAULT_INSTANCE;
    private static volatile oi4 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private so2 strings_ = mx4.a();

    static {
        ns4 ns4Var = new ns4();
        DEFAULT_INSTANCE = ns4Var;
        ra2.j(ns4.class, ns4Var);
    }

    public static ns4 n() {
        return DEFAULT_INSTANCE;
    }

    public static ms4 p() {
        return (ms4) ((ka2) DEFAULT_INSTANCE.c(5));
    }

    @Override // com.aibrowser.runtime.ra2
    public final Object c(int i) {
        oi4 la2Var;
        switch (ps4.x(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new wy4(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new ns4();
            case 4:
                return new ms4();
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return DEFAULT_INSTANCE;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                oi4 oi4Var = PARSER;
                if (oi4Var != null) {
                    return oi4Var;
                }
                synchronized (ns4.class) {
                    try {
                        la2Var = PARSER;
                        if (la2Var == null) {
                            la2Var = new la2();
                            PARSER = la2Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return la2Var;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final void m(Iterable iterable) {
        mx4 mx4Var = (mx4) this.strings_;
        if (!mx4Var.e()) {
            int size = mx4Var.size();
            this.strings_ = mx4Var.g(size == 0 ? 10 : size * 2);
        }
        RandomAccess randomAccess = this.strings_;
        Charset charset = uo2.a;
        if (iterable instanceof dc3) {
            List listD = ((dc3) iterable).d();
            ps4.w(randomAccess);
            ((mx4) randomAccess).getClass();
            Iterator it = listD.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                if (next instanceof uf0) {
                    throw null;
                }
                if (!(next instanceof byte[])) {
                    throw null;
                }
                byte[] bArr = (byte[]) next;
                uf0.c(bArr, 0, bArr.length);
                throw null;
            }
            return;
        }
        if (iterable instanceof jt4) {
            ((mx4) randomAccess).addAll((Collection) iterable);
            return;
        }
        if ((randomAccess instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) randomAccess).ensureCapacity(((Collection) iterable).size() + ((mx4) randomAccess).size());
        }
        mx4 mx4Var2 = (mx4) randomAccess;
        int size2 = mx4Var2.size();
        for (Object obj : iterable) {
            if (obj == null) {
                String str = "Element at index " + (mx4Var2.size() - size2) + " is null.";
                for (int size3 = mx4Var2.size() - 1; size3 >= size2; size3--) {
                    mx4Var2.remove(size3);
                }
                zu3.f(str);
                return;
            }
            mx4Var2.add(obj);
        }
    }

    public final so2 o() {
        return this.strings_;
    }
}
