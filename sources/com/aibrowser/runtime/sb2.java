package com.aibrowser.runtime;

import android.util.Log;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sb2 extends rb2 {
    public final int[] b;
    public final byte[] c;
    public final short[] d;
    public final short[] e;
    public final int f;

    public sb2(short s, y36 y36Var, short s2) throws EOFException {
        int iG;
        int iG2;
        super(s);
        if (s == 0) {
            this.f = 0;
            return;
        }
        int[] iArrL = y36Var.L(s);
        this.b = iArrL;
        int i = iArrL[s - 1];
        if (s == 1 && i == 65535) {
            this.f = 0;
            return;
        }
        int i2 = i + 1;
        this.f = i2;
        byte[] bArr = new byte[i2];
        this.c = bArr;
        this.d = new short[i2];
        this.e = new short[i2];
        int iJ = y36Var.J();
        int[] iArr = new int[iJ];
        for (int i3 = 0; i3 < iJ; i3++) {
            iArr[i3] = y36Var.read();
        }
        int i4 = 0;
        loop1: while (i4 < i2) {
            byte bG = (byte) y36Var.G();
            bArr[i4] = bG;
            if ((bG & 8) != 0) {
                int iG3 = y36Var.G();
                for (int i5 = 1; i5 <= iG3; i5++) {
                    int i6 = i4 + i5;
                    if (i6 >= i2) {
                        Log.e("PdfBox-Android", "repeat count (" + iG3 + ") higher than remaining space");
                        break loop1;
                    }
                    bArr[i6] = bArr[i4];
                }
                i4 += iG3;
            }
            i4++;
        }
        int i7 = this.f;
        byte[] bArr2 = this.c;
        for (int i8 = 0; i8 < i7; i8++) {
            byte b = bArr2[i8];
            if ((b & 16) != 0) {
                if ((b & 2) != 0) {
                    iG2 = s2 + ((short) y36Var.G());
                    s2 = (short) iG2;
                }
            } else if ((b & 2) != 0) {
                iG2 = s2 - ((short) y36Var.G());
                s2 = (short) iG2;
            } else {
                s2 = (short) (y36Var.x() + s2);
            }
            this.d[i8] = s2;
        }
        short sX = 0;
        for (int i9 = 0; i9 < i7; i9++) {
            byte b2 = bArr2[i9];
            if ((b2 & 32) != 0) {
                if ((b2 & 4) != 0) {
                    iG = sX + ((short) y36Var.G());
                    sX = (short) iG;
                }
            } else if ((b2 & 4) != 0) {
                iG = sX - ((short) y36Var.G());
                sX = (short) iG;
            } else {
                sX = (short) (y36Var.x() + sX);
            }
            this.e[i9] = sX;
        }
    }

    @Override // com.aibrowser.runtime.rb2
    public final int b(int i) {
        return this.b[i];
    }

    @Override // com.aibrowser.runtime.rb2
    public final byte c(int i) {
        return this.c[i];
    }

    @Override // com.aibrowser.runtime.rb2
    public final int d() {
        return this.f;
    }

    @Override // com.aibrowser.runtime.rb2
    public final short e(int i) {
        return this.d[i];
    }

    @Override // com.aibrowser.runtime.rb2
    public final short f(int i) {
        return this.e[i];
    }

    @Override // com.aibrowser.runtime.rb2
    public final boolean g() {
        return false;
    }

    public sb2() {
        super((short) 0);
        this.f = 0;
    }
}
