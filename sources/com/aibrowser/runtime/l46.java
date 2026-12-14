package com.aibrowser.runtime;

import java.util.AbstractSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l46 {
    public final String a;
    public final Map b;
    public final Set c;
    public final Set d;

    public l46(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        abstractSet.getClass();
        this.a = str;
        this.b = map;
        this.c = abstractSet;
        this.d = abstractSet2;
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l46)) {
            return false;
        }
        l46 l46Var = (l46) obj;
        if (!this.a.equals(l46Var.a) || !this.b.equals(l46Var.b) || !this.c.equals(l46Var.c)) {
            return false;
        }
        Set set2 = this.d;
        if (set2 == null || (set = l46Var.d) == null) {
            return true;
        }
        return set2.equals(set);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb.append(this.a);
        sb.append("',\n            |    columns = {");
        sb.append(g58.c(is0.d1(this.b.values(), new j31((byte) 25))));
        sb.append("\n            |    foreignKeys = {");
        sb.append(g58.c(this.c));
        sb.append("\n            |    indices = {");
        Set set = this.d;
        sb.append(g58.c(set != null ? is0.d1(set, new j31((byte) 26)) : lq1.k));
        sb.append("\n            |}\n        ");
        return k06.O(sb.toString());
    }
}
