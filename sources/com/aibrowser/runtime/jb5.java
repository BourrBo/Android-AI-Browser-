package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jb5 implements Iterable {
    public gb5 k;
    public gb5 l;
    public final WeakHashMap m = new WeakHashMap();
    public int n = 0;

    public final hb5 a() {
        hb5 hb5Var = new hb5(this);
        this.m.put(hb5Var, Boolean.FALSE);
        return hb5Var;
    }

    public final Object b(c24 c24Var, hg3 hg3Var) {
        gb5 gb5Var = this.k;
        while (gb5Var != null && !gb5Var.k.equals(c24Var)) {
            gb5Var = gb5Var.m;
        }
        if (gb5Var != null) {
            return gb5Var.l;
        }
        gb5 gb5Var2 = new gb5(c24Var, hg3Var);
        this.n++;
        gb5 gb5Var3 = this.l;
        if (gb5Var3 == null) {
            this.k = gb5Var2;
            this.l = gb5Var2;
            return null;
        }
        gb5Var3.m = gb5Var2;
        gb5Var2.n = gb5Var3;
        this.l = gb5Var2;
        return null;
    }

    public final Object c(c24 c24Var) {
        gb5 gb5Var = this.k;
        while (gb5Var != null && !gb5Var.k.equals(c24Var)) {
            gb5Var = gb5Var.m;
        }
        if (gb5Var == null) {
            return null;
        }
        this.n--;
        WeakHashMap weakHashMap = this.m;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((ib5) it.next()).a(gb5Var);
            }
        }
        gb5 gb5Var2 = gb5Var.n;
        gb5 gb5Var3 = gb5Var.m;
        if (gb5Var2 != null) {
            gb5Var2.m = gb5Var3;
        } else {
            this.k = gb5Var3;
        }
        gb5 gb5Var4 = gb5Var.m;
        if (gb5Var4 != null) {
            gb5Var4.n = gb5Var2;
        } else {
            this.l = gb5Var2;
        }
        gb5Var.m = null;
        gb5Var.n = null;
        return gb5Var.l;
    }

    public final boolean equals(Object obj) {
        fb5 fb5Var;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jb5)) {
            return false;
        }
        jb5 jb5Var = (jb5) obj;
        if (this.n != jb5Var.n) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = jb5Var.iterator();
        while (true) {
            fb5Var = (fb5) it;
            if (!fb5Var.hasNext()) {
                break;
            }
            fb5 fb5Var2 = (fb5) it2;
            if (!fb5Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) fb5Var.next();
            Object next = fb5Var2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (fb5Var.hasNext() || ((fb5) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            fb5 fb5Var = (fb5) it;
            if (!fb5Var.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) fb5Var.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        gb5 gb5Var = this.k;
        gb5 gb5Var2 = this.l;
        fb5 fb5Var = new fb5();
        fb5Var.k = gb5Var2;
        fb5Var.l = gb5Var;
        this.m.put(fb5Var, Boolean.FALSE);
        return fb5Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            fb5 fb5Var = (fb5) it;
            if (!fb5Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) fb5Var.next()).toString());
            if (fb5Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
