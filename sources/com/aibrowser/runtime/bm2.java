package com.aibrowser.runtime;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bm2 {
    public final /* synthetic */ byte a;
    public final kg2 b;
    public final kg2 c;
    public final kg2 d;
    public final kg2 e;
    public final Serializable f;

    /* JADX WARN: Multi-variable type inference failed */
    public bm2(bm2[] bm2VarArr) {
        final byte b = 0;
        this.a = (byte) 0;
        this.f = bm2VarArr;
        int length = bm2VarArr.length;
        final kg2[] kg2VarArr = new kg2[length];
        for (int i = 0; i < length; i++) {
            kg2VarArr[i] = ((bm2[]) this.f)[i].b();
        }
        final byte b2 = 1;
        this.b = new kg2(new o82() { // from class: com.aibrowser.runtime.kr6
            @Override // com.aibrowser.runtime.o82
            public final Object invoke(Object obj, Object obj2) {
                float fA;
                byte b3 = b2;
                kg2[] kg2VarArr2 = kg2VarArr;
                tm4 tm4Var = (tm4) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fA = tn7.a(tm4Var, false, kg2VarArr2, fFloatValue);
                        break;
                    default:
                        fA = tn7.a(tm4Var, true, kg2VarArr2, fFloatValue);
                        break;
                }
                return Float.valueOf(fA);
            }
        }, (byte) 1);
        int length2 = ((bm2[]) this.f).length;
        final kg2[] kg2VarArr2 = new kg2[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            kg2VarArr2[i2] = ((bm2[]) this.f)[i2].d();
        }
        this.c = new kg2(new o82() { // from class: com.aibrowser.runtime.jg2
            @Override // com.aibrowser.runtime.o82
            public final Object invoke(Object obj, Object obj2) {
                float fA;
                byte b3 = b2;
                kg2[] kg2VarArr3 = kg2VarArr2;
                tm4 tm4Var = (tm4) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fA = tn7.a(tm4Var, false, kg2VarArr3, fFloatValue);
                        break;
                    default:
                        fA = tn7.a(tm4Var, true, kg2VarArr3, fFloatValue);
                        break;
                }
                return Float.valueOf(fA);
            }
        }, (byte) 0);
        int length3 = ((bm2[]) this.f).length;
        final kg2[] kg2VarArr3 = new kg2[length3];
        for (int i3 = 0; i3 < length3; i3++) {
            kg2VarArr3[i3] = ((bm2[]) this.f)[i3].c();
        }
        this.d = new kg2(new o82() { // from class: com.aibrowser.runtime.kr6
            @Override // com.aibrowser.runtime.o82
            public final Object invoke(Object obj, Object obj2) {
                float fA;
                byte b3 = b;
                kg2[] kg2VarArr4 = kg2VarArr3;
                tm4 tm4Var = (tm4) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fA = tn7.a(tm4Var, false, kg2VarArr4, fFloatValue);
                        break;
                    default:
                        fA = tn7.a(tm4Var, true, kg2VarArr4, fFloatValue);
                        break;
                }
                return Float.valueOf(fA);
            }
        }, (byte) 1);
        int length4 = ((bm2[]) this.f).length;
        final kg2[] kg2VarArr4 = new kg2[length4];
        for (int i4 = 0; i4 < length4; i4++) {
            kg2VarArr4[i4] = ((bm2[]) this.f)[i4].a();
        }
        this.e = new kg2(new o82() { // from class: com.aibrowser.runtime.jg2
            @Override // com.aibrowser.runtime.o82
            public final Object invoke(Object obj, Object obj2) {
                float fA;
                byte b3 = b;
                kg2[] kg2VarArr5 = kg2VarArr4;
                tm4 tm4Var = (tm4) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fA = tn7.a(tm4Var, false, kg2VarArr5, fFloatValue);
                        break;
                    default:
                        fA = tn7.a(tm4Var, true, kg2VarArr5, fFloatValue);
                        break;
                }
                return Float.valueOf(fA);
            }
        }, (byte) 0);
    }

    public final kg2 a() {
        byte b = this.a;
        return this.e;
    }

    public final kg2 b() {
        byte b = this.a;
        return this.b;
    }

    public final kg2 c() {
        byte b = this.a;
        return this.d;
    }

    public final kg2 d() {
        byte b = this.a;
        return this.c;
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                return ix.S0((bm2[]) obj, null, "innermostOf(", ")", null, 57);
            default:
                return ps4.l("RectRulers(", (String) obj, ")");
        }
    }

    public bm2(String str) {
        this.a = (byte) 1;
        this.f = str;
        this.b = new kg2(null, (byte) 1);
        this.c = new kg2(null, (byte) 0);
        this.d = new kg2(null, (byte) 1);
        this.e = new kg2(null, (byte) 0);
    }
}
