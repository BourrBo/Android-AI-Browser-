package com.aibrowser.runtime;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Log;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class yv extends s64 {
    public xe4 b;
    public final /* synthetic */ byte c;

    @Override // com.aibrowser.runtime.s64
    public String b() {
        switch (this.c) {
            case 0:
                return "re";
            case 1:
                return "BI";
            case 2:
                return "W*";
            case 3:
                return "W";
            case 4:
                return "s";
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return "b*";
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return "b";
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return "h";
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return "c";
            case lo8.a /* 9 */:
                return "y";
            case lo8.b /* 10 */:
                return "v";
            case 11:
                return "Do";
            case lo8.c /* 12 */:
                return "n";
            case 13:
                return "B*";
            case 14:
                return "f*";
            case xb8.e /* 15 */:
                return "B";
            case 16:
                return "f";
            case 17:
                return "l";
            case 18:
                return "m";
            case 19:
                return "sh";
            default:
                return o94.l;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:24:0x0072  */
    /* JADX WARN: Code duplicated, block: B:25:0x007d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0084  */
    /* JADX WARN: Code duplicated, block: B:28:0x008a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0090  */
    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    /* JADX WARN: Code duplicated, block: B:31:0x009c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a2  */
    @Override // com.aibrowser.runtime.s64
    public final void c(p64 p64Var, List list) throws IOException {
        th0 th0VarD;
        xc4 xc4Var;
        vh0 vh0Var;
        int iR0;
        xc4 yc4Var;
        RectF rectFC;
        rh0 rh0Var;
        byte b = 1;
        byte b2 = 0;
        switch (this.c) {
            case 0:
                if (list.size() < 4) {
                    bv1.h(p64Var, list);
                    return;
                }
                if (s64.a(list)) {
                    ei0 ei0Var = (ei0) list.get(0);
                    ei0 ei0Var2 = (ei0) list.get(1);
                    ei0 ei0Var3 = (ei0) list.get(2);
                    ei0 ei0Var4 = (ei0) list.get(3);
                    float fF0 = ei0Var.f0();
                    float fF1 = ei0Var2.f0();
                    float fF2 = ei0Var3.f0() + fF0;
                    float fF3 = ei0Var4.f0() + fF1;
                    PointF pointFW = this.b.w(fF0, fF1);
                    PointF pointFW2 = this.b.w(fF2, fF1);
                    PointF pointFW3 = this.b.w(fF2, fF3);
                    PointF pointFW4 = this.b.w(fF0, fF3);
                    xe4 xe4Var = this.b;
                    xe4Var.o.moveTo(pointFW.x, pointFW.y);
                    xe4Var.o.lineTo(pointFW2.x, pointFW2.y);
                    xe4Var.o.lineTo(pointFW3.x, pointFW3.y);
                    xe4Var.o.lineTo(pointFW4.x, pointFW4.y);
                    xe4Var.o.close();
                    return;
                }
                return;
            case 1:
                byte[] bArr = p64Var.b;
                if (bArr == null || bArr.length == 0) {
                    return;
                }
                this.b.y(new qb4(p64Var.c, bArr, this.b.e));
                return;
            case 2:
                xe4 xe4Var2 = this.b;
                Path.FillType fillType = Path.FillType.EVEN_ODD;
                xe4Var2.getClass();
                return;
            case 3:
                xe4 xe4Var3 = this.b;
                Path.FillType fillType2 = Path.FillType.WINDING;
                xe4Var3.getClass();
                return;
            case 4:
                xe4 xe4Var4 = this.b;
                xe4Var4.getClass();
                xe4Var4.h(p64.a("h"), list);
                xe4 xe4Var5 = this.b;
                xe4Var5.getClass();
                xe4Var5.h(p64.a(o94.l), list);
                return;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                xe4 xe4Var6 = this.b;
                xe4Var6.getClass();
                xe4Var6.h(p64.a("h"), list);
                xe4 xe4Var7 = this.b;
                xe4Var7.getClass();
                xe4Var7.h(p64.a("B*"), list);
                return;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                xe4 xe4Var8 = this.b;
                xe4Var8.getClass();
                xe4Var8.h(p64.a("h"), list);
                xe4 xe4Var9 = this.b;
                xe4Var9.getClass();
                xe4Var9.h(p64.a("B"), list);
                return;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                xe4 xe4Var10 = this.b;
                if (xe4Var10.t == null) {
                    Log.w("PdfBox-Android", "ClosePath without initial MoveTo");
                    return;
                } else {
                    xe4Var10.o.close();
                    return;
                }
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                if (list.size() < 6) {
                    bv1.h(p64Var, list);
                    return;
                }
                if (s64.a(list)) {
                    ei0 ei0Var5 = (ei0) list.get(0);
                    ei0 ei0Var6 = (ei0) list.get(1);
                    ei0 ei0Var7 = (ei0) list.get(2);
                    ei0 ei0Var8 = (ei0) list.get(3);
                    ei0 ei0Var9 = (ei0) list.get(4);
                    ei0 ei0Var10 = (ei0) list.get(5);
                    PointF pointFW5 = this.b.w(ei0Var5.f0(), ei0Var6.f0());
                    PointF pointFW6 = this.b.w(ei0Var7.f0(), ei0Var8.f0());
                    PointF pointFW7 = this.b.w(ei0Var9.f0(), ei0Var10.f0());
                    xe4 xe4Var11 = this.b;
                    PointF pointF = xe4Var11.t;
                    if (pointF != null) {
                        float f = pointFW5.x;
                        float f2 = pointFW5.y;
                        float f3 = pointFW6.x;
                        float f4 = pointFW6.y;
                        float f5 = pointFW7.x;
                        float f6 = pointFW7.y;
                        pointF.set(f5, f6);
                        xe4Var11.o.cubicTo(f, f2, f3, f4, f5, f6);
                        return;
                    }
                    Log.w("PdfBox-Android", "curveTo (" + pointFW7.x + "," + pointFW7.y + ") without initial MoveTo");
                    xe4 xe4Var12 = this.b;
                    float f7 = pointFW7.x;
                    float f8 = pointFW7.y;
                    xe4Var12.t.set(f7, f8);
                    xe4Var12.o.moveTo(f7, f8);
                    return;
                }
                return;
            case lo8.a /* 9 */:
                if (list.size() < 4) {
                    bv1.h(p64Var, list);
                    return;
                }
                if (s64.a(list)) {
                    ei0 ei0Var11 = (ei0) list.get(0);
                    ei0 ei0Var12 = (ei0) list.get(1);
                    ei0 ei0Var13 = (ei0) list.get(2);
                    ei0 ei0Var14 = (ei0) list.get(3);
                    PointF pointFW8 = this.b.w(ei0Var11.f0(), ei0Var12.f0());
                    PointF pointFW9 = this.b.w(ei0Var13.f0(), ei0Var14.f0());
                    xe4 xe4Var13 = this.b;
                    float f9 = pointFW8.x;
                    float f10 = pointFW8.y;
                    float f11 = pointFW9.x;
                    float f12 = pointFW9.y;
                    xe4Var13.t.set(f11, f12);
                    xe4Var13.o.cubicTo(f9, f10, f11, f12, f11, f12);
                    return;
                }
                return;
            case lo8.b /* 10 */:
                if (list.size() < 4) {
                    bv1.h(p64Var, list);
                    return;
                }
                if (s64.a(list)) {
                    ei0 ei0Var15 = (ei0) list.get(0);
                    ei0 ei0Var16 = (ei0) list.get(1);
                    ei0 ei0Var17 = (ei0) list.get(2);
                    ei0 ei0Var18 = (ei0) list.get(3);
                    xe4 xe4Var14 = this.b;
                    PointF pointF2 = xe4Var14.t;
                    PointF pointFW10 = xe4Var14.w(ei0Var15.f0(), ei0Var16.f0());
                    PointF pointFW11 = this.b.w(ei0Var17.f0(), ei0Var18.f0());
                    if (pointF2 != null) {
                        xe4 xe4Var15 = this.b;
                        float f13 = pointF2.x;
                        float f14 = pointF2.y;
                        float f15 = pointFW10.x;
                        float f16 = pointFW10.y;
                        float f17 = pointFW11.x;
                        float f18 = pointFW11.y;
                        xe4Var15.t.set(f17, f18);
                        xe4Var15.o.cubicTo(f13, f14, f15, f16, f17, f18);
                        return;
                    }
                    Log.w("PdfBox-Android", "curveTo (" + pointFW11.x + "," + pointFW11.y + ") without initial MoveTo");
                    xe4 xe4Var16 = this.b;
                    float f19 = pointFW11.x;
                    float f20 = pointFW11.y;
                    xe4Var16.t.set(f19, f20);
                    xe4Var16.o.moveTo(f19, f20);
                    return;
                }
                return;
            case 11:
                if (list.isEmpty()) {
                    bv1.h(p64Var, list);
                    return;
                }
                th0 th0Var = (th0) list.get(0);
                if (th0Var instanceof ci0) {
                    ci0 ci0Var = (ci0) th0Var;
                    fe4 fe4VarK = this.b.e.k(ci0Var);
                    if (fe4VarK == null) {
                        throw new hp3("Missing XObject: " + ci0Var.k);
                    }
                    if (fe4VarK instanceof ob4) {
                        this.b.y((ob4) fe4VarK);
                        return;
                    }
                    if (fe4VarK instanceof bb4) {
                        try {
                            xe4 xe4Var17 = this.b;
                            int i = xe4Var17.g + 1;
                            xe4Var17.g = i;
                            if (i > 50) {
                                Log.e("PdfBox-Android", "recursion is too deep, skipping form XObject");
                            } else if (fe4VarK instanceof ud4) {
                                xe4Var17.t((ud4) fe4VarK);
                            } else {
                                xe4Var17.q((bb4) fe4VarK);
                            }
                            return;
                        } finally {
                            this.b.d();
                        }
                    }
                    return;
                }
                return;
            case lo8.c /* 12 */:
                this.b.o.reset();
                return;
            case 13:
                xe4 xe4Var18 = this.b;
                Path.FillType fillType3 = Path.FillType.EVEN_ODD;
                xe4Var18.getClass();
                Path path = new Path(xe4Var18.o);
                xe4Var18.A(fillType3);
                xe4Var18.o = path;
                xe4Var18.H();
                return;
            case 14:
                this.b.A(Path.FillType.EVEN_ODD);
                return;
            case xb8.e /* 15 */:
                xe4 xe4Var19 = this.b;
                Path.FillType fillType4 = Path.FillType.WINDING;
                xe4Var19.getClass();
                Path path2 = new Path(xe4Var19.o);
                xe4Var19.A(fillType4);
                xe4Var19.o = path2;
                xe4Var19.H();
                return;
            case 16:
                this.b.A(Path.FillType.WINDING);
                return;
            case 17:
                if (list.size() < 2) {
                    bv1.h(p64Var, list);
                    return;
                }
                th0 th0Var2 = (th0) list.get(0);
                if (th0Var2 instanceof ei0) {
                    th0 th0Var3 = (th0) list.get(1);
                    if (th0Var3 instanceof ei0) {
                        PointF pointFW12 = this.b.w(((ei0) th0Var2).f0(), ((ei0) th0Var3).f0());
                        xe4 xe4Var20 = this.b;
                        PointF pointF3 = xe4Var20.t;
                        float f21 = pointFW12.x;
                        if (pointF3 != null) {
                            float f22 = pointFW12.y;
                            pointF3.set(f21, f22);
                            xe4Var20.o.lineTo(f21, f22);
                            return;
                        }
                        Log.w("PdfBox-Android", "LineTo (" + f21 + "," + pointFW12.y + ") without initial MoveTo");
                        xe4 xe4Var21 = this.b;
                        float f23 = pointFW12.x;
                        float f24 = pointFW12.y;
                        xe4Var21.t.set(f23, f24);
                        xe4Var21.o.moveTo(f23, f24);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                if (list.size() < 2) {
                    bv1.h(p64Var, list);
                    return;
                }
                th0 th0Var4 = (th0) list.get(0);
                if (th0Var4 instanceof ei0) {
                    th0 th0Var5 = (th0) list.get(1);
                    if (th0Var5 instanceof ei0) {
                        PointF pointFW13 = this.b.w(((ei0) th0Var4).f0(), ((ei0) th0Var5).f0());
                        xe4 xe4Var22 = this.b;
                        float f25 = pointFW13.x;
                        float f26 = pointFW13.y;
                        xe4Var22.t.set(f25, f26);
                        xe4Var22.o.moveTo(f25, f26);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                if (list.isEmpty()) {
                    bv1.h(p64Var, list);
                    return;
                }
                xe4 xe4Var23 = this.b;
                ci0 ci0Var2 = (ci0) list.get(0);
                if (xe4Var23.D()) {
                    wc4 wc4Var = xe4Var23.e;
                    wc4Var.getClass();
                    ci0 ci0Var3 = ci0.y4;
                    fi0 fi0VarH = wc4Var.h(ci0Var3, ci0Var2);
                    lc lcVar = wc4Var.l;
                    xc4 xc4Var2 = null;
                    if (lcVar == null || fi0VarH == null) {
                        th0VarD = wc4Var.d(ci0Var3, ci0Var2);
                        if (th0VarD instanceof vh0) {
                            vh0Var = (vh0) th0VarD;
                            iR0 = vh0Var.r0(ci0.z4, null, 0);
                            switch (iR0) {
                                case 1:
                                    yc4Var = new yc4(vh0Var);
                                    break;
                                case 2:
                                    yc4Var = new yc4(vh0Var);
                                    break;
                                case 3:
                                    yc4Var = new zc4(vh0Var);
                                    break;
                                case 4:
                                    yc4Var = new ad4(vh0Var, (byte) 0);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    yc4Var = new ad4(vh0Var, (byte) 1);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    yc4Var = new bd4(vh0Var, b2);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    yc4Var = new bd4(vh0Var, b);
                                    break;
                                default:
                                    lw.u(ps4.h(iR0, "Error: Unknown shading type "));
                                    return;
                            }
                            xc4Var2 = yc4Var;
                        }
                        if (lcVar != null && fi0VarH != null) {
                            ((HashMap) lcVar.o).put(fi0VarH, new SoftReference(xc4Var2));
                        }
                        xc4Var = xc4Var2;
                    } else {
                        SoftReference softReference = (SoftReference) ((HashMap) lcVar.o).get(fi0VarH);
                        xc4Var = softReference != null ? (xc4) softReference.get() : null;
                        if (xc4Var == null) {
                            th0VarD = wc4Var.d(ci0Var3, ci0Var2);
                            if (th0VarD instanceof vh0) {
                                vh0Var = (vh0) th0VarD;
                                iR0 = vh0Var.r0(ci0.z4, null, 0);
                                switch (iR0) {
                                    case 1:
                                        yc4Var = new yc4(vh0Var);
                                        break;
                                    case 2:
                                        yc4Var = new yc4(vh0Var);
                                        break;
                                    case 3:
                                        yc4Var = new zc4(vh0Var);
                                        break;
                                    case 4:
                                        yc4Var = new ad4(vh0Var, (byte) 0);
                                        break;
                                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                                        yc4Var = new ad4(vh0Var, (byte) 1);
                                        break;
                                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                        yc4Var = new bd4(vh0Var, b2);
                                        break;
                                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                        yc4Var = new bd4(vh0Var, b);
                                        break;
                                    default:
                                        lw.u(ps4.h(iR0, "Error: Unknown shading type "));
                                        return;
                                }
                                xc4Var2 = yc4Var;
                            }
                            if (lcVar != null) {
                                ((HashMap) lcVar.o).put(fi0VarH, new SoftReference(xc4Var2));
                            }
                            xc4Var = xc4Var2;
                        }
                    }
                    if (xc4Var == null) {
                        Log.e("PdfBox-Android", "shading " + ci0Var2 + " does not exist in resources dictionary");
                        return;
                    }
                    sl3 sl3Var = xe4Var23.g().n;
                    if (xc4Var.l == null && (rh0Var = (rh0) xc4Var.k.l0(ci0.R)) != null) {
                        xc4Var.l = new vc4(rh0Var);
                    }
                    if (xc4Var.l == null && (rectFC = xc4Var.c(new g6(), sl3Var)) != null) {
                        rectFC.union((float) Math.floor(rectFC.left - 1.0f), (float) Math.floor(rectFC.top - 1.0f));
                        rectFC.union((float) Math.ceil(rectFC.right + 1.0f), (float) Math.ceil(rectFC.bottom + 1.0f));
                        return;
                    }
                    return;
                }
                return;
            default:
                this.b.H();
                return;
        }
    }

    @Override // com.aibrowser.runtime.s64
    public final void d(na4 na4Var) {
        this.a = na4Var;
        this.b = (xe4) na4Var;
    }
}
