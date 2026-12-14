package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class uf7 extends vf7 {
    public final byte[] m;

    public uf7(byte[] bArr) {
        this.k = 0;
        bArr.getClass();
        this.m = bArr;
    }

    @Override // com.aibrowser.runtime.vf7
    public byte a(int i) {
        return this.m[i];
    }

    @Override // com.aibrowser.runtime.vf7
    public byte b(int i) {
        return this.m[i];
    }

    @Override // com.aibrowser.runtime.vf7
    public int c() {
        return this.m.length;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof vf7) && c() == ((vf7) obj).c()) {
            if (c() == 0) {
                return true;
            }
            if (!(obj instanceof uf7)) {
                return obj.equals(this);
            }
            uf7 uf7Var = (uf7) obj;
            int i = this.k;
            int i2 = uf7Var.k;
            if (i == 0 || i2 == 0 || i == i2) {
                int iC = c();
                if (iC > uf7Var.c()) {
                    throw new IllegalArgumentException("Length too large: " + iC + c());
                }
                if (iC > uf7Var.c()) {
                    lw.n(ps4.g(iC, uf7Var.c(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = uf7Var.m;
                int i3 = 0;
                int i4 = 0;
                while (i3 < iC) {
                    if (this.m[i3] == bArr[i4]) {
                        i3++;
                        i4++;
                    }
                }
                return true;
            }
        }
        return false;
    }
}
