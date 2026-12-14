package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fe2 {
    public final ArrayList a;

    public fe2() {
        this.a = new ArrayList(20);
    }

    public void a(Object obj) {
        this.a.add(obj);
    }

    public void b(String str, String str2) {
        str.getClass();
        str2.getClass();
        ki6.g(str);
        ki6.h(str2, str);
        ki6.a(this, str, str2);
    }

    public void c(String str) {
        int iL0 = j06.l0(str, ':', 1, 4);
        if (iL0 != -1) {
            ki6.a(this, str.substring(0, iL0), str.substring(iL0 + 1));
        } else if (str.charAt(0) == ':') {
            ki6.a(this, "", str.substring(1));
        } else {
            ki6.a(this, "", str);
        }
    }

    public void d(Object obj) {
        if (obj == null) {
            return;
        }
        boolean z = obj instanceof Object[];
        ArrayList arrayList = this.a;
        if (z) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(arrayList, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            arrayList.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        } else {
            if (!(obj instanceof Iterator)) {
                b35.c("Don't know how to spread ", obj.getClass());
                return;
            }
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        }
    }

    public String e(String str) {
        str.getClass();
        ArrayList arrayList = this.a;
        int size = arrayList.size() - 2;
        int iJ = vp2.j(size, 0, -2);
        if (iJ > size) {
            return null;
        }
        while (!str.equalsIgnoreCase((String) arrayList.get(size))) {
            if (size == iJ) {
                return null;
            }
            size -= 2;
        }
        return (String) arrayList.get(size + 1);
    }

    public void f(String str) {
        str.getClass();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            if (str.equalsIgnoreCase((String) arrayList.get(i))) {
                arrayList.remove(i);
                arrayList.remove(i);
                i -= 2;
            }
            i += 2;
        }
    }

    public fe2(int i) {
        this.a = new ArrayList(i);
    }
}
