package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yn implements wn {
    public final /* synthetic */ byte k;
    public final Object l;

    public yn(wn[] wnVarArr) {
        this.k = (byte) 1;
        this.l = ix.d1(wnVarArr);
    }

    @Override // com.aibrowser.runtime.wn
    public final jn H(c62 c62Var) {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                return v78.a(this, c62Var);
            case 1:
                c62Var.getClass();
                return (jn) hn5.I(hn5.O(new os0((List) obj, (byte) 0), new jx0(c62Var, (byte) 0)));
            default:
                c62Var.getClass();
                if (c62Var.equals((c62) obj)) {
                    return ws1.a;
                }
                return null;
        }
    }

    @Override // com.aibrowser.runtime.wn
    public final boolean J(c62 c62Var) {
        switch (this.k) {
            case 0:
                return v78.b(this, c62Var);
            case 1:
                c62Var.getClass();
                Iterator it = ((List) this.l).iterator();
                while (it.hasNext()) {
                    if (((wn) it.next()).J(c62Var)) {
                        return true;
                    }
                }
                return false;
            default:
                return v78.b(this, c62Var);
        }
    }

    @Override // com.aibrowser.runtime.wn
    public final boolean isEmpty() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                return ((List) obj).isEmpty();
            case 1:
                List list = (List) obj;
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (!((wn) it.next()).isEmpty()) {
                            return false;
                        }
                    }
                }
                return true;
            default:
                return false;
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                return ((List) obj).iterator();
            case 1:
                return new h02(new i02(new os0((List) obj, (byte) 0), th.D, ln5.r));
            default:
                return kq1.k;
        }
    }

    public String toString() {
        switch (this.k) {
            case 0:
                return ((List) this.l).toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ yn(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }
}
