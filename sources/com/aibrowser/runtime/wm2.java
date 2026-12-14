package com.aibrowser.runtime;

import android.graphics.Matrix;
import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wm2 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ int l;
    public final /* synthetic */ int m;
    public final /* synthetic */ Object n;

    public /* synthetic */ wm2(Object obj, int i, int i2, byte b) {
        this.k = b;
        this.n = obj;
        this.l = i;
        this.m = i2;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        int i = this.m;
        int i2 = this.l;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                tm4.f((tm4) obj, (um4) obj2, i2, i);
                break;
            default:
                gh ghVar = (gh) obj2;
                ih4 ih4Var = (ih4) obj;
                bh bhVar = ih4Var.a;
                int iD = ih4Var.d(i2);
                int iD2 = ih4Var.d(i);
                CharSequence charSequence = bhVar.e;
                if (iD < 0 || iD > iD2 || iD2 > charSequence.length()) {
                    int length = charSequence.length();
                    StringBuilder sbQ = ps4.q("start(", iD, ") or end(", iD2, ") is out of range [0..");
                    sbQ.append(length);
                    sbQ.append("], or start > end!");
                    sl2.a(sbQ.toString());
                }
                Path path = new Path();
                nb6 nb6Var = bhVar.d;
                nb6Var.f.getSelectionPath(iD, iD2, path);
                int i3 = nb6Var.h;
                if (i3 != 0 && !path.isEmpty()) {
                    path.offset(0.0f, i3);
                }
                gh ghVar2 = new gh(path);
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(ih4Var.f)) & 4294967295L);
                Matrix matrix = ghVar2.d;
                if (matrix == null) {
                    ghVar2.d = new Matrix();
                } else {
                    matrix.reset();
                }
                Matrix matrix2 = ghVar2.d;
                matrix2.getClass();
                matrix2.setTranslate(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)));
                Matrix matrix3 = ghVar2.d;
                matrix3.getClass();
                path.transform(matrix3);
                gh.a(ghVar, ghVar2);
                break;
        }
        return nm6Var;
    }
}
