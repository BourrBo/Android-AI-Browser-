package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class ci3 {
    public static final String d;
    public static final uh3 e;
    public final xr5 a;
    public final pm8 b;
    public final String c;

    static {
        String canonicalName = ci3.class.getCanonicalName();
        canonicalName.getClass();
        int iR0 = j06.r0(canonicalName, ".", 0, 6);
        d = iR0 == -1 ? "" : canonicalName.substring(0, iR0);
        e = new uh3("NO_LOCKS", zs8.o);
    }

    public ci3(String str) {
        this(str, new u95((Object) new ReentrantLock(), (byte) 18));
    }

    public static void e(AssertionError assertionError) {
        StackTraceElement[] stackTrace = assertionError.getStackTrace();
        int length = stackTrace.length;
        int i = 0;
        while (i < length) {
            if (!stackTrace[i].getClassName().startsWith(d)) {
                List listSubList = Arrays.asList(stackTrace).subList(i, length);
                assertionError.setStackTrace((StackTraceElement[]) listSubList.toArray(new StackTraceElement[listSubList.size()]));
            }
            i++;
        }
        i = -1;
        List listSubList2 = Arrays.asList(stackTrace).subList(i, length);
        assertionError.setStackTrace((StackTraceElement[]) listSubList2.toArray(new StackTraceElement[listSubList2.size()]));
    }

    public final ai3 a(z72 z72Var) {
        return new ai3(this, z72Var);
    }

    public final xh3 b(k82 k82Var) {
        return new xh3(this, new ConcurrentHashMap(3, 1.0f, 2), k82Var, (byte) 1);
    }

    public final el1 c(k82 k82Var) {
        return new el1(this, new ConcurrentHashMap(3, 1.0f, 2), k82Var, (byte) 1);
    }

    public qh0 d(String str, Object obj) {
        String str2;
        StringBuilder sb = new StringBuilder("Recursion detected ");
        sb.append(str);
        if (obj == null) {
            str2 = "";
        } else {
            str2 = "on input: " + obj;
        }
        sb.append(str2);
        sb.append(" under ");
        sb.append(this);
        AssertionError assertionError = new AssertionError(sb.toString());
        e(assertionError);
        throw assertionError;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(" (");
        return ps4.n(sb, this.c, ")");
    }

    public ci3(String str, xr5 xr5Var) {
        pm8 pm8Var = pm8.r;
        this.a = xr5Var;
        this.b = pm8Var;
        this.c = str;
    }
}
