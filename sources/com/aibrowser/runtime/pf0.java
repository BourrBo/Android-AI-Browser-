package com.aibrowser.runtime;

import android.content.IntentSender;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pf0 implements dw {
    public final /* synthetic */ byte k;
    public int l;
    public int m;
    public Object n;

    public pf0(int i, int i2, byte b) {
        this.k = b;
        switch (b) {
            case 1:
                this.n = null;
                this.l = i;
                int i3 = i2 & 7;
                this.m = i3 == 0 ? 8 : i3;
                break;
            default:
                this.n = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i2, i);
                this.l = i;
                this.m = i2;
                break;
        }
    }

    public static Number f(int i, oa oaVar) {
        if (i == 28) {
            return Integer.valueOf((short) oaVar.o());
        }
        if (i >= 32 && i <= 246) {
            return Integer.valueOf(i - 139);
        }
        if (i >= 247 && i <= 250) {
            return Integer.valueOf(((i - 247) * 256) + oaVar.n() + 108);
        }
        if (i >= 251 && i <= 254) {
            return Integer.valueOf((((-(i - 251)) * 256) - oaVar.n()) - 108);
        }
        if (i != 255) {
            zu3.m();
            return null;
        }
        return Double.valueOf(((double) ((short) oaVar.o())) + (((double) oaVar.o()) / 65535.0d));
    }

    public lo2 a() {
        return new lo2((IntentSender) this.n, null, this.l, this.m);
    }

    public byte b(int i, int i2) {
        return ((byte[][]) this.n)[i2][i];
    }

    public List c(byte[] bArr, byte[][] bArr2, byte[][] bArr3, boolean z) {
        if (z) {
            this.l = 0;
            this.m = 0;
            this.n = new ArrayList();
        }
        oa oaVar = new oa(bArr);
        boolean z2 = bArr3 != null && bArr3.length > 0;
        boolean z3 = bArr2 != null && bArr2.length > 0;
        while (oaVar.l < ((byte[]) oaVar.m).length) {
            int iN = oaVar.n();
            int i = 32768;
            if (iN == 10 && z2) {
                ArrayList arrayList = (ArrayList) this.n;
                Integer num = (Integer) arrayList.remove(arrayList.size() - 1);
                int length = bArr3.length;
                if (length < 1240) {
                    i = 107;
                } else if (length < 33900) {
                    i = 1131;
                }
                int iIntValue = num.intValue() + i;
                if (iIntValue < bArr3.length) {
                    c(bArr3[iIntValue], bArr2, bArr3, false);
                    Object objE = ps4.e(1, (ArrayList) this.n);
                    if ((objE instanceof do0) && ((do0) objE).a.a[0] == 11) {
                        ArrayList arrayList2 = (ArrayList) this.n;
                        arrayList2.remove(arrayList2.size() - 1);
                    }
                }
            } else if (iN == 29 && z3) {
                ArrayList arrayList3 = (ArrayList) this.n;
                Integer num2 = (Integer) arrayList3.remove(arrayList3.size() - 1);
                int length2 = bArr2.length;
                if (length2 < 1240) {
                    i = 107;
                } else if (length2 < 33900) {
                    i = 1131;
                }
                int iIntValue2 = num2.intValue() + i;
                if (iIntValue2 < bArr2.length) {
                    c(bArr2[iIntValue2], bArr2, bArr3, false);
                    Object objE2 = ps4.e(1, (ArrayList) this.n);
                    if ((objE2 instanceof do0) && ((do0) objE2).a.a[0] == 11) {
                        ArrayList arrayList4 = (ArrayList) this.n;
                        arrayList4.remove(arrayList4.size() - 1);
                    }
                }
            } else if (iN >= 0 && iN <= 27) {
                ((ArrayList) this.n).add(e(iN, oaVar));
            } else if (iN == 28) {
                ((ArrayList) this.n).add(f(iN, oaVar));
            } else if (iN >= 29 && iN <= 31) {
                ((ArrayList) this.n).add(e(iN, oaVar));
            } else {
                if (iN < 32 || iN > 255) {
                    zu3.m();
                    return null;
                }
                ((ArrayList) this.n).add(f(iN, oaVar));
            }
        }
        return (ArrayList) this.n;
    }

    public ArrayList d() {
        ArrayList arrayList = new ArrayList();
        int size = ((ArrayList) this.n).size();
        while (true) {
            size--;
            if (size <= -1) {
                break;
            }
            Object obj = ((ArrayList) this.n).get(size);
            if (!(obj instanceof Number)) {
                break;
            }
            arrayList.add(0, (Number) obj);
        }
        return arrayList;
    }

    public do0 e(int i, oa oaVar) {
        if (i == 1 || i == 18) {
            this.l = (d().size() / 2) + this.l;
        } else if (i == 3 || i == 19 || i == 20 || i == 23) {
            this.m = (d().size() / 2) + this.m;
        }
        if (i == 12) {
            return new do0(i, oaVar.n());
        }
        if (i != 19 && i != 20) {
            return new do0(i);
        }
        int i2 = this.l + this.m;
        int i3 = i2 / 8;
        if (i2 % 8 > 0) {
            i3++;
        }
        int i4 = i3 + 1;
        int[] iArr = new int[i4];
        iArr[0] = i;
        for (int i5 = 1; i5 < i4; i5++) {
            iArr[i5] = oaVar.n();
        }
        do0 do0Var = new do0();
        co0 co0Var = new co0();
        co0Var.a = iArr;
        do0Var.a = co0Var;
        return do0Var;
    }

    public void g(int i, int i2, int i3) {
        ((byte[][]) this.n)[i2][i] = (byte) i3;
    }

    public void h(int i, int i2) {
        this.m = i;
        this.l = i2;
    }

    @Override // com.aibrowser.runtime.dw
    public Object i() {
        return ((dw) this.n).i();
    }

    @Override // com.aibrowser.runtime.dw
    public void j(int i, Object obj) {
        ((dw) this.n).j(i + (this.m == 0 ? this.l : 0), obj);
    }

    public void k(byte[] bArr) {
        int[] iArr = (int[]) this.n;
        this.l = 0;
        this.m = 0;
        if (bArr.length < 1 || bArr.length > 32) {
            lw.n("number of bytes must be between 1 and 32");
            return;
        }
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = i;
        }
        int length = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int i4 = bArr[length];
            if (i4 < 0) {
                i4 += 256;
            }
            int i5 = iArr[i3];
            i2 = ((i4 + i5) + i2) % 256;
            iArr[i3] = iArr[i2];
            iArr[i2] = i5;
            length = (length + 1) % bArr.length;
        }
    }

    @Override // com.aibrowser.runtime.dw
    public void l(Object obj) {
        this.m++;
        ((dw) this.n).l(obj);
    }

    @Override // com.aibrowser.runtime.dw
    public void m() {
        ((dw) this.n).m();
    }

    @Override // com.aibrowser.runtime.dw
    public void n(int i, int i2, int i3) {
        int i4 = this.m == 0 ? this.l : 0;
        ((dw) this.n).n(i + i4, i2 + i4, i3);
    }

    @Override // com.aibrowser.runtime.dw
    public void o(int i, int i2) {
        ((dw) this.n).o(i + (this.m == 0 ? this.l : 0), i2);
    }

    @Override // com.aibrowser.runtime.dw
    public void p(o82 o82Var, Object obj) {
        ((dw) this.n).p(o82Var, obj);
    }

    @Override // com.aibrowser.runtime.dw
    public void q() {
        if (this.m <= 0) {
            ix0.a("OffsetApplier up called with no corresponding down");
        }
        this.m--;
        ((dw) this.n).q();
    }

    @Override // com.aibrowser.runtime.dw
    public void r(int i, Object obj) {
        ((dw) this.n).r(i + (this.m == 0 ? this.l : 0), obj);
    }

    public void t(byte b, OutputStream outputStream) throws IOException {
        int i = (this.l + 1) % 256;
        this.l = i;
        int[] iArr = (int[]) this.n;
        int i2 = iArr[i];
        int i3 = (this.m + i2) % 256;
        this.m = i3;
        iArr[i] = iArr[i3];
        iArr[i3] = i2;
        outputStream.write(((byte) iArr[(iArr[i] + i2) % 256]) ^ b);
    }

    public String toString() {
        switch (this.k) {
            case 0:
                int i = this.l;
                int i2 = this.m;
                StringBuilder sb = new StringBuilder((i * 2 * i2) + 2);
                for (int i3 = 0; i3 < i2; i3++) {
                    byte[] bArr = ((byte[][]) this.n)[i3];
                    for (int i4 = 0; i4 < i; i4++) {
                        byte b = bArr[i4];
                        if (b == 0) {
                            sb.append(" 0");
                        } else if (b != 1) {
                            sb.append("  ");
                        } else {
                            sb.append(" 1");
                        }
                    }
                    sb.append('\n');
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public pf0(IntentSender intentSender) {
        this.k = (byte) 2;
        intentSender.getClass();
        this.n = intentSender;
    }

    public pf0(dw dwVar, int i) {
        this.k = (byte) 3;
        this.n = dwVar;
        this.l = i;
    }

    public pf0(byte b) {
        this.k = b;
        switch (b) {
            case 4:
                this.n = new int[256];
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                break;
            default:
                this.n = new pf0[256];
                this.l = 0;
                this.m = 0;
                break;
        }
    }
}
