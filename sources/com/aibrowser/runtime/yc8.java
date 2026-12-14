package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yc8 {
    public static final void a(uq3 uq3Var, LinkedHashSet linkedHashSet, um3 um3Var, boolean z) {
        for (f91 f91Var : ln7.a(um3Var, hf1.o, 2)) {
            if (f91Var instanceof uq3) {
                uq3 uq3VarT0 = (uq3) f91Var;
                if (uq3VarT0.C()) {
                    cv3 name = uq3VarT0.getName();
                    name.getClass();
                    pq0 pq0VarB = um3Var.b(name, ez3.n);
                    uq3VarT0 = pq0VarB instanceof uq3 ? (uq3) pq0VarB : pq0VarB instanceof vg1 ? ((vg1) pq0VarB).t0() : null;
                }
                if (uq3VarT0 != null) {
                    int i = rf1.a;
                    Iterator it = uq3VarT0.m().d().iterator();
                    while (it.hasNext()) {
                        if (rf1.n((s43) it.next(), uq3Var.s0())) {
                            linkedHashSet.add(uq3VarT0);
                            break;
                        }
                    }
                    if (z) {
                        um3 um3VarQ0 = uq3VarT0.q0();
                        um3VarQ0.getClass();
                        a(uq3Var, linkedHashSet, um3VarQ0, z);
                    }
                }
            }
        }
    }

    public static String b(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String strM;
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i2 >= length) {
                break;
            }
            Object obj = objArr[i2];
            if (obj == null) {
                strM = "null";
            } else {
                try {
                    strM = obj.toString();
                } catch (Exception e) {
                    String strL = ps4.l(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strL), (Throwable) e);
                    strM = ps4.m("<", strL, " threw ", e.getClass().getName(), ">");
                }
            }
            objArr[i2] = strM;
            i2++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length * 16));
        int i3 = 0;
        while (true) {
            length2 = objArr.length;
            if (i >= length2 || (iIndexOf = str.indexOf("%s", i3)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i3, iIndexOf);
            sb.append(objArr[i]);
            i++;
            i3 = iIndexOf + 2;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i < length2) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }
}
