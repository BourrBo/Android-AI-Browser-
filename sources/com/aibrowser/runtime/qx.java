package com.aibrowser.runtime;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qx implements xx1 {
    public final /* synthetic */ byte a;

    public /* synthetic */ qx(byte b) {
        this.a = b;
    }

    @Override // com.aibrowser.runtime.xx1
    public final yx1 a(Object obj, a74 a74Var, zz4 zz4Var) {
        switch (this.a) {
            case 0:
                vn6 vn6Var = (vn6) obj;
                Bitmap.Config[] configArr = dp6.a;
                if (qp2.o(vn6Var.c, "file") && qp2.o(is0.F0(ea8.g(vn6Var)), "android_asset")) {
                    return new rx(vn6Var, a74Var, (byte) 0);
                }
                return null;
            case 1:
                return new y40((Bitmap) obj);
            case 2:
                return new kf0((byte[]) obj, a74Var, (byte) 0);
            case 3:
                return new kf0((ByteBuffer) obj, a74Var, (byte) 1);
            case 4:
                vn6 vn6Var2 = (vn6) obj;
                if (qp2.o(vn6Var2.c, "content")) {
                    return new rx(vn6Var2, a74Var, (byte) 1);
                }
                return null;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                vn6 vn6Var3 = (vn6) obj;
                if (qp2.o(vn6Var3.c, "data")) {
                    return new rx(vn6Var3, a74Var, (byte) 2);
                }
                return null;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new kf0((Drawable) obj, a74Var, (byte) 2);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                vn6 vn6Var4 = (vn6) obj;
                String str = vn6Var4.c;
                if ((str != null && !str.equals("file")) || vn6Var4.e == null) {
                    return null;
                }
                Bitmap.Config[] configArr2 = dp6.a;
                if (qp2.o(vn6Var4.c, "file") && qp2.o(is0.F0(ea8.g(vn6Var4)), "android_asset")) {
                    return null;
                }
                return new rx(vn6Var4, a74Var, (byte) 3);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                vn6 vn6Var5 = (vn6) obj;
                if (qp2.o(vn6Var5.c, "jar:file")) {
                    return new rx(vn6Var5, a74Var, (byte) 4);
                }
                return null;
            default:
                vn6 vn6Var6 = (vn6) obj;
                if (qp2.o(vn6Var6.c, "android.resource")) {
                    return new rx(vn6Var6, a74Var, (byte) 5);
                }
                return null;
        }
    }
}
