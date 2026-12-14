package com.aibrowser.runtime;

import android.net.Uri;
import android.os.Bundle;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ew3 {
    public int a;
    public Object b = new kg2[32];
    public Object c = new float[32];
    public Object d = new byte[32];
    public Object e;
    public Object f;

    public ew3() {
        eu3 eu3Var = hd5.a;
        this.e = new eu3();
        this.f = new eu3();
    }

    public aw3 a(String str) {
        zv3 zv3Var;
        str.getClass();
        o36 o36Var = (o36) this.f;
        if (o36Var == null || (zv3Var = (zv3) o36Var.getValue()) == null) {
            return null;
        }
        int i = bw3.o;
        Uri uri = Uri.parse("android-app://androidx.navigation/".concat(str));
        uri.getClass();
        Bundle bundleD = zv3Var.d(uri, (LinkedHashMap) this.d);
        if (bundleD == null) {
            return null;
        }
        return new aw3((bw3) this.b, bundleD, zv3Var.l, zv3Var.b(uri), false);
    }

    public void b(kg2 kg2Var) {
        int iP0 = ix.P0(kg2Var, (kg2[]) this.b);
        if (iP0 >= 0) {
            kg2[] kg2VarArr = (kg2[]) this.b;
            int i = iP0 + 1;
            ix.y0(kg2VarArr, kg2VarArr, iP0, i, this.a);
            kg2[] kg2VarArr2 = (kg2[]) this.b;
            int i2 = this.a;
            kg2VarArr2[i2 - 1] = null;
            float[] fArr = (float[]) this.c;
            System.arraycopy(fArr, i, fArr, iP0, i2 - i);
            byte[] bArr = (byte[]) this.d;
            ix.u0(iP0, i, this.a, bArr, bArr);
            this.a--;
        }
    }
}
