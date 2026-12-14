package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class d76 {
    public static final d76 b = new d76(0);
    public static final d76 c = new d76(1);
    public static final d76 d = new d76(2);
    public final int a;

    public d76(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d76) {
            return this.a == ((d76) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        int i = this.a;
        if (i == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i & 1) != 0) {
            arrayList.add(sb4.C0);
        }
        if ((i & 2) != 0) {
            arrayList.add(sb4.E0);
        }
        if (arrayList.size() != 1) {
            return ps4.l("TextDecoration[", bg3.a(arrayList, ", ", null, 62), "]");
        }
        return "TextDecoration." + arrayList.get(0);
    }
}
