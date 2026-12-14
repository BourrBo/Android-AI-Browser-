package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ks3 implements ml5 {
    public final jt3 a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final boolean e;
    public final qk5 f;
    public lt3 g;

    public ks3(jt3 jt3Var, ArrayList arrayList, int i, int i2, boolean z, qk5 qk5Var) {
        this.a = jt3Var;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = qk5Var;
        if (arrayList.size() > 1) {
            return;
        }
        ul2.c("MultiSelectionLayout requires an infoList size greater than 1, was " + arrayList.size() + ".");
    }

    @Override // com.aibrowser.runtime.ml5
    public final boolean a() {
        return this.e;
    }

    @Override // com.aibrowser.runtime.ml5
    public final jk5 b() {
        return this.e ? l() : i();
    }

    @Override // com.aibrowser.runtime.ml5
    public final int c() {
        return this.b.size();
    }

    @Override // com.aibrowser.runtime.ml5
    public final jk5 d(long j) {
        lt3 lt3Var = this.g;
        if (lt3Var == null) {
            lt3Var = new lt3();
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                jk5 jk5Var = (jk5) arrayList.get(i);
                long j2 = jk5Var.a;
                int iC = lt3Var.c(j2);
                Object[] objArr = lt3Var.c;
                Object obj = objArr[iC];
                lt3Var.b[iC] = j2;
                objArr[iC] = jk5Var;
            }
            this.g = lt3Var;
        }
        return (jk5) lt3Var.e(j);
    }

    @Override // com.aibrowser.runtime.ml5
    public final qk5 e() {
        return this.f;
    }

    @Override // com.aibrowser.runtime.ml5
    public final boolean f(ml5 ml5Var) {
        if (this.f != null && ml5Var != null && (ml5Var instanceof ks3)) {
            ks3 ks3Var = (ks3) ml5Var;
            ArrayList arrayList = ks3Var.b;
            if (this.e == ks3Var.e && this.c == ks3Var.c && this.d == ks3Var.d) {
                ArrayList arrayList2 = this.b;
                if (arrayList2.size() == arrayList.size()) {
                    int size = arrayList2.size();
                    for (int i = 0; i < size; i++) {
                        jk5 jk5Var = (jk5) arrayList2.get(i);
                        jk5 jk5Var2 = (jk5) arrayList.get(i);
                        if (jk5Var.a != jk5Var2.a || jk5Var.c != jk5Var2.c || jk5Var.d != jk5Var2.d) {
                            return true;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.aibrowser.runtime.ml5
    public final jk5 g() {
        return j() == q31.k ? i() : l();
    }

    @Override // com.aibrowser.runtime.ml5
    public final int h() {
        return this.d;
    }

    @Override // com.aibrowser.runtime.ml5
    public final jk5 i() {
        return (jk5) this.b.get(p(this.d, false));
    }

    @Override // com.aibrowser.runtime.ml5
    public final q31 j() {
        int i = this.c;
        int i2 = this.d;
        if (i < i2) {
            return q31.l;
        }
        if (i > i2) {
            return q31.k;
        }
        return ((jk5) this.b.get(i / 2)).b();
    }

    @Override // com.aibrowser.runtime.ml5
    public final lt3 k(qk5 qk5Var) {
        return au7.a(qk5Var, this.b, new hn2((byte) 28), new ik3(qk5Var, (byte) 26), new js3(qk5Var, (byte) 0));
    }

    @Override // com.aibrowser.runtime.ml5
    public final jk5 l() {
        return (jk5) this.b.get(p(this.c, true));
    }

    @Override // com.aibrowser.runtime.ml5
    public final int m() {
        return this.c;
    }

    @Override // com.aibrowser.runtime.ml5
    public final void n(pg2 pg2Var) {
        int iO = o(g().a);
        int iO2 = o((j() == q31.k ? l() : i()).a);
        int i = iO + 1;
        if (i >= iO2) {
            return;
        }
        while (i < iO2) {
            pg2Var.A(this.b.get(i));
            i++;
        }
    }

    public final int o(long j) {
        try {
            return this.a.c(j);
        } catch (NoSuchElementException e) {
            throw new IllegalStateException(gt2.j("Invalid selectableId: ", j), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int p(int i, boolean z) {
        int iOrdinal = j().ordinal();
        boolean z2 = z;
        if (iOrdinal == 0) {
            z2 = !z ? 1 : 0;
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                bv1.p();
                return 0;
            }
        }
        return (i - (!z2)) / 2;
    }

    public final String toString() {
        boolean z = true;
        float f = (this.c + 1) / 2.0f;
        float f2 = (this.d + 1) / 2.0f;
        q31 q31VarJ = j();
        StringBuilder sb = new StringBuilder("[\n\t");
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            jk5 jk5Var = (jk5) arrayList.get(i);
            if (z) {
                z = false;
            } else {
                sb.append(",\n\t");
            }
            i++;
            sb.append(i + " -> " + jk5Var);
        }
        sb.append("\n]");
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder("MultiSelectionLayout(isStartHandle=");
        sb2.append(this.e);
        sb2.append(", startPosition=");
        sb2.append(f);
        sb2.append(", endPosition=");
        sb2.append(f2);
        sb2.append(", crossed=");
        sb2.append(q31VarJ);
        sb2.append(", infos=");
        return ps4.n(sb2, string, ")");
    }
}
