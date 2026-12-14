package com.aibrowser.runtime;

import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fv3 implements ev3 {
    public final mw4 a;
    public final kw4 b;

    public fv3(mw4 mw4Var, kw4 kw4Var) {
        mw4Var.getClass();
        kw4Var.getClass();
        this.a = mw4Var;
        this.b = kw4Var;
    }

    @Override // com.aibrowser.runtime.ev3
    public final String a(int i) throws IOException {
        zh6 zh6VarC = c(i);
        List list = (List) zh6VarC.k;
        String strL0 = is0.L0((List) zh6VarC.l, ".", null, null, null, 62);
        if (list.isEmpty()) {
            return strL0;
        }
        return is0.L0(list, "/", null, null, null, 62) + '/' + strL0;
    }

    @Override // com.aibrowser.runtime.ev3
    public final boolean b(int i) {
        return ((Boolean) c(i).m).booleanValue();
    }

    public final zh6 c(int i) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z = false;
        while (i != -1) {
            jw4 jw4Var = (jw4) this.b.l.get(i);
            String str = (String) this.a.l.get(jw4Var.n);
            iw4 iw4Var = jw4Var.o;
            iw4Var.getClass();
            int iOrdinal = iw4Var.ordinal();
            if (iOrdinal == 0) {
                linkedList2.addFirst(str);
            } else if (iOrdinal == 1) {
                linkedList.addFirst(str);
            } else {
                if (iOrdinal != 2) {
                    bv1.p();
                    return null;
                }
                linkedList2.addFirst(str);
                z = true;
            }
            i = jw4Var.m;
        }
        return new zh6(linkedList, linkedList2, Boolean.valueOf(z));
    }

    @Override // com.aibrowser.runtime.ev3
    public final String getString(int i) {
        String str = (String) this.a.l.get(i);
        str.getClass();
        return str;
    }
}
