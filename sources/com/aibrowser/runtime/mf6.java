package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mf6 {
    public final LinkedHashSet a;
    public final LinkedHashSet b;

    public mf6(LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2) {
        this.a = linkedHashSet;
        this.b = linkedHashSet2;
    }

    public static boolean b(String str, LinkedHashSet linkedHashSet) {
        if (!linkedHashSet.isEmpty()) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (str.equals(str2)) {
                    return true;
                }
                if (q06.U(str, "." + str2, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int a() {
        return this.b.size() + this.a.size();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mf6)) {
            return false;
        }
        mf6 mf6Var = (mf6) obj;
        return this.a.equals(mf6Var.a) && this.b.equals(mf6Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TrackerFilterList(blockedHosts=" + this.a + ", allowedHosts=" + this.b + ")";
    }
}
