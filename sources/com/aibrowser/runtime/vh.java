package com.aibrowser.runtime;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vh implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ vh(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return qp2.A(((qt4) obj2).a(), ((qt4) obj).a());
            case 1:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i = 0; i < bArr.length; i++) {
                    byte b = bArr[i];
                    byte b2 = bArr2[i];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            case 2:
                return qp2.A(((dq2) obj).b, ((dq2) obj2).b);
            case 3:
                yn2 yn2Var = (yn2) obj;
                yn2 yn2Var2 = (yn2) obj2;
                return (yn2Var.l - yn2Var.k) - (yn2Var2.l - yn2Var2.k);
            case 4:
                i63 i63Var = (i63) obj;
                i63 i63Var2 = (i63) obj2;
                float f = i63Var.Q.p.O;
                float f2 = i63Var2.Q.p.O;
                return f == f2 ? qp2.A(i63Var.v(), i63Var2.v()) : Float.compare(f, f2);
            default:
                return qp2.A(((da3) obj).getIndex(), ((da3) obj2).getIndex());
        }
    }
}
