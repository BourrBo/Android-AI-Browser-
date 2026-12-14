package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l03 extends b46 {
    public final /* synthetic */ byte f;
    public Serializable g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l03(ci6 ci6Var, byte b) {
        super(ci6Var);
        this.f = b;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [com.aibrowser.runtime.vj8[], java.io.Serializable] */
    @Override // com.aibrowser.runtime.b46
    public final void a(ci6 ci6Var, y36 y36Var) throws IOException {
        int iH;
        switch (this.f) {
            case 0:
                int iJ = y36Var.J();
                if (iJ != 0) {
                    iJ = (iJ << 16) | y36Var.J();
                }
                if (iJ == 0) {
                    iH = y36Var.J();
                } else if (iJ == 1) {
                    iH = (int) y36Var.H();
                } else {
                    Log.d("PdfBox-Android", "Skipped kerning table due to an unsupported kerning table version: " + iJ);
                    iH = 0;
                }
                if (iH > 0) {
                    this.g = new vj8[iH];
                    for (int i = 0; i < iH; i++) {
                        vj8 vj8Var = new vj8((byte) 25);
                        if (iJ == 0) {
                            int iJ2 = y36Var.J();
                            if (iJ2 != 0) {
                                Log.i("PdfBox-Android", "Unsupported kerning sub-table version: " + iJ2);
                            } else {
                                int iJ3 = y36Var.J();
                                if (iJ3 < 6) {
                                    lw.u(ps4.i("Kerning sub-table too short, got ", iJ3, " bytes, expect 6 or more."));
                                    return;
                                }
                                int iJ4 = (y36Var.J() & 65280) >> 8;
                                if (iJ4 == 0) {
                                    int iJ5 = y36Var.J();
                                    y36Var.J();
                                    y36Var.J();
                                    y36Var.J();
                                    int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iJ5, 3);
                                    for (int i2 = 0; i2 < iJ5; i2++) {
                                        int iJ6 = y36Var.J();
                                        int iJ7 = y36Var.J();
                                        short sX = y36Var.x();
                                        int[] iArr2 = iArr[i2];
                                        iArr2[0] = iJ6;
                                        iArr2[1] = iJ7;
                                        iArr2[2] = sX;
                                    }
                                } else if (iJ4 == 2) {
                                    Log.i("PdfBox-Android", "Kerning subtable format 2 not yet supported.");
                                } else {
                                    Log.d("PdfBox-Android", "Skipped kerning subtable due to an unsupported kerning subtable version: " + iJ4);
                                }
                            }
                        } else {
                            if (iJ != 1) {
                                throw new IllegalStateException();
                            }
                            Log.i("PdfBox-Android", "Kerning subtable format 1 not yet supported.");
                        }
                        ((vj8[]) this.g)[i] = vj8Var;
                    }
                }
                this.d = true;
                return;
            default:
                y36Var.m();
                y36Var.x();
                int iJ8 = y36Var.J();
                this.g = new ConcurrentHashMap(iJ8);
                for (int i3 = 0; i3 < iJ8; i3++) {
                    ((ConcurrentHashMap) this.g).put(Integer.valueOf(y36Var.J()), Integer.valueOf(y36Var.x()));
                }
                this.d = true;
                return;
        }
    }
}
