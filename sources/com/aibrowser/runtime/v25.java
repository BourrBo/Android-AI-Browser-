package com.aibrowser.runtime;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v25 implements rz2 {
    public final b73 k = hw2.t(fc3.k, new nz2(this, 12));

    public abstract r25 a();

    public final boolean equals(Object obj) {
        if (!(obj instanceof v25)) {
            return false;
        }
        v25 v25Var = (v25) obj;
        return qp2.o(a(), v25Var.a()) && getIndex() == v25Var.getIndex();
    }

    public boolean f() {
        return false;
    }

    @Override // com.aibrowser.runtime.dy2
    public List getAnnotations() {
        return (List) this.k.getValue();
    }

    public final int hashCode() {
        return Integer.hashCode(getIndex()) + (a().hashCode() * 31);
    }

    public final String toString() throws IOException {
        String strS;
        StringBuilder sb = new StringBuilder();
        int iOrdinal = h().ordinal();
        if (iOrdinal == 0) {
            sb.append("instance parameter");
        } else if (iOrdinal == 1) {
            sb.append("context parameter " + getName());
        } else if (iOrdinal == 2) {
            sb.append("extension receiver parameter");
        } else {
            if (iOrdinal != 3) {
                bv1.p();
                return null;
            }
            sb.append("parameter #" + getIndex() + ' ' + getName());
        }
        sb.append(" of ");
        r25 r25VarA = a();
        if (r25VarA instanceof yz2) {
            yz2 yz2Var = (yz2) r25VarA;
            StringBuilder sb2 = new StringBuilder();
            sr8.d(sb2, yz2Var);
            sb2.append(yz2Var instanceof jz2 ? "var " : "val ");
            sr8.g(sb2, yz2Var);
            sr8.f(sb2, yz2Var.getName());
            sb2.append(": ");
            sb2.append(sr8.u(yz2Var.k(), false));
            strS = sb2.toString();
        } else {
            if (!(r25VarA instanceof zy2)) {
                lw.i("Illegal callable: ", r25VarA);
                return null;
            }
            strS = sr8.s((zy2) r25VarA);
        }
        sb.append(strS);
        return sb.toString();
    }
}
