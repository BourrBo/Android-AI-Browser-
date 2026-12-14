package com.aibrowser.runtime;

import java.lang.annotation.Annotation;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ol3 implements z72 {
    public final /* synthetic */ byte k;

    public /* synthetic */ ol3(zv3 zv3Var) {
        this.k = (byte) 3;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = 0;
        switch (this.k) {
            case 0:
                return pr3.a;
            case 1:
                return new lc5();
            case 2:
                ml2 ml2Var = new ml2((byte) 0);
                ml2Var.a(f35.a.b(kc5.class), new ov3(b));
                return ml2Var.b();
            case 3:
                return null;
            case 4:
                return new x14("com.aibrowser.core.navigation.OcrDestination", g24.INSTANCE, new Annotation[0]);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return new z74();
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new x14("com.aibrowser.core.navigation.PasswordsDestination", oj4.INSTANCE, new Annotation[0]);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return null;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                za1 za1Var = ui1.a;
                return qa1.m;
            case lo8.a /* 9 */:
                return new f75();
            case lo8.b /* 10 */:
                return new sb5(new LinkedHashMap());
            case 11:
                return null;
            case lo8.c /* 12 */:
                return vv.Companion.serializer();
            case 13:
                return ue6.Companion.serializer();
            case 14:
                return mr.Companion.serializer();
            case xb8.e /* 15 */:
                return new vw(e06.a, (byte) 2);
            case 16:
                return p11.Companion.serializer();
            case 17:
                return new ae2(e06.a, gt5.a, (byte) 1);
            case 18:
                return null;
            case 19:
                return new x14("com.aibrowser.core.navigation.SettingsDestination", oo5.INSTANCE, new Annotation[0]);
            case 20:
                return new gq5(null, null, null, null, 31);
            case 21:
                return new vk1(0.0f);
            case 22:
            case 23:
                return null;
            case 24:
                return dl6.a;
            case 25:
                return rb1.a();
            case 26:
                return new x14("com.aibrowser.core.navigation.TranslateDestination", ug6.INSTANCE, new Annotation[0]);
            default:
                return new zk6(null, null, null, null, null, 32767);
        }
    }

    public /* synthetic */ ol3(byte b) {
        this.k = b;
    }
}
