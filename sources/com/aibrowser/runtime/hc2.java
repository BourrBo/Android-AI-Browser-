package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hc2 implements jn2 {
    public final String a;
    public final String b;

    public hc2(String str) {
        Object[] objArr = {str, 23};
        if (!(str.length() <= 23)) {
            throw new IllegalArgumentException(String.format("tag \"%s\" is longer than the %d character maximum", objArr));
        }
        this.a = str;
        this.b = null;
    }

    public static Integer c(ArrayList arrayList) throws IOException {
        Object objRemove = arrayList.remove(arrayList.size() - 1);
        if (objRemove instanceof Integer) {
            return (Integer) objRemove;
        }
        do0 do0Var = (do0) objRemove;
        int[] iArr = do0Var.a.a;
        if (iArr[0] == 12 && iArr[1] == 12) {
            return Integer.valueOf(((Integer) arrayList.remove(arrayList.size() - 1)).intValue() / ((Integer) arrayList.remove(arrayList.size() - 1)).intValue());
        }
        bv1.u("Unexpected char string command: ", do0Var.a);
        return null;
    }

    public void a(String str, String str2, Exception exc) {
        if (Log.isLoggable(this.a, 6)) {
            String str3 = this.b;
            if (str3 != null) {
                str2 = str3.concat(str2);
            }
            Log.e(str, str2, exc);
        }
    }

    public void b(byte[] bArr, ArrayList arrayList, ArrayList arrayList2) {
        Integer numValueOf;
        oa oaVar = new oa(bArr);
        while (oaVar.l < ((byte[]) oaVar.m).length) {
            int iN = oaVar.n();
            String str = this.a;
            String str2 = this.b;
            if (iN == 10) {
                Object objRemove = arrayList2.remove(arrayList2.size() - 1);
                if (objRemove instanceof Integer) {
                    Integer num = (Integer) objRemove;
                    if (num.intValue() < 0 || num.intValue() >= arrayList.size()) {
                        Log.w("PdfBox-Android", "CALLSUBR is ignored, operand: " + num + ", subrs.size(): " + arrayList.size() + " in glyph '" + str2 + "' of font " + str);
                        while (ps4.e(1, arrayList2) instanceof Integer) {
                            arrayList2.remove(arrayList2.size() - 1);
                        }
                    } else {
                        b((byte[]) arrayList.get(num.intValue()), arrayList, arrayList2);
                        Object obj = arrayList2.get(arrayList2.size() - 1);
                        if ((obj instanceof do0) && ((do0) obj).a.a[0] == 11) {
                            arrayList2.remove(arrayList2.size() - 1);
                        }
                    }
                } else {
                    Log.w("PdfBox-Android", "Parameter " + objRemove + " for CALLSUBR is ignored, integer expected in glyph '" + str2 + "' of font " + str);
                }
            } else if (iN == 12 && oaVar.f(0) == 16) {
                oaVar.j();
                Integer num2 = (Integer) arrayList2.remove(arrayList2.size() - 1);
                Integer num3 = (Integer) arrayList2.remove(arrayList2.size() - 1);
                ArrayDeque arrayDeque = new ArrayDeque();
                int iIntValue = num2.intValue();
                if (iIntValue == 0) {
                    arrayDeque.push(c(arrayList2));
                    arrayDeque.push(c(arrayList2));
                    arrayList2.remove(arrayList2.size() - 1);
                    arrayList2.add(0);
                    arrayList2.add(new do0(12, 16));
                } else if (iIntValue == 1) {
                    arrayList2.add(1);
                    arrayList2.add(new do0(12, 16));
                } else if (iIntValue != 3) {
                    for (int i = 0; i < num3.intValue(); i++) {
                        arrayDeque.push(c(arrayList2));
                    }
                } else {
                    arrayDeque.push(c(arrayList2));
                }
                while (oaVar.f(0) == 12 && oaVar.f(1) == 17) {
                    oaVar.j();
                    oaVar.j();
                    arrayList2.add(arrayDeque.pop());
                }
                if (arrayDeque.size() > 0) {
                    Log.w("PdfBox-Android", "Value left on the PostScript stack in glyph " + str2 + " of font " + str);
                }
            } else if (iN >= 0 && iN <= 31) {
                arrayList2.add(iN == 12 ? new do0(iN, oaVar.n()) : new do0(iN));
            } else {
                if (iN < 32 || iN > 255) {
                    zu3.m();
                    return;
                }
                if (iN >= 32 && iN <= 246) {
                    numValueOf = Integer.valueOf(iN - 139);
                } else if (iN >= 247 && iN <= 250) {
                    numValueOf = Integer.valueOf(((iN - 247) * 256) + oaVar.n() + 108);
                } else if (iN >= 251 && iN <= 254) {
                    numValueOf = Integer.valueOf((((-(iN - 251)) * 256) - oaVar.n()) - 108);
                } else {
                    if (iN != 255) {
                        zu3.m();
                        return;
                    }
                    numValueOf = Integer.valueOf(oaVar.l());
                }
                arrayList2.add(numValueOf);
            }
        }
    }

    @Override // com.aibrowser.runtime.jn2
    public en2 toInstant() {
        throw new h81(this.a + " when parsing an Instant from \"" + dn7.f(64, this.b) + '\"');
    }

    public /* synthetic */ hc2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
