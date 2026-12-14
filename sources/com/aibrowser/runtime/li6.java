package com.aibrowser.runtime;

import android.graphics.Path;
import android.graphics.PointF;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class li6 {
    public final mi6 a;
    public final String b;
    public final String c;
    public final PointF g;
    public ArrayList j;
    public int k;
    public Path d = null;
    public int e = 0;
    public PointF f = null;
    public boolean h = false;
    public final ArrayList i = new ArrayList();

    public li6(mi6 mi6Var, String str, String str2) {
        this.g = null;
        this.a = mi6Var;
        this.b = str;
        this.c = str2;
        this.g = new PointF(0.0f, 0.0f);
    }

    public final Path a() {
        if (this.d == null) {
            c();
        }
        return this.d;
    }

    public final int b() {
        if (this.d == null) {
            c();
        }
        return this.e;
    }

    public final void c() {
        this.d = new Path();
        this.f = new PointF(0.0f, 0.0f);
        this.e = 0;
        new ki6(this, (byte) 0).f(this.j);
    }

    public final void d(Number number, Number number2) {
        PointF pointF = this.g;
        float fFloatValue = number.floatValue() + pointF.x;
        float fFloatValue2 = number2.floatValue() + pointF.y;
        if (this.d.isEmpty()) {
            Log.w("PdfBox-Android", "rlineTo without initial moveTo in font " + this.b + ", glyph " + this.c);
            this.d.moveTo(fFloatValue, fFloatValue2);
        } else {
            this.d.lineTo(fFloatValue, fFloatValue2);
        }
        pointF.set(fFloatValue, fFloatValue2);
    }

    public final void e(Number number, Number number2) {
        PointF pointF = this.g;
        float fFloatValue = number.floatValue() + pointF.x;
        float fFloatValue2 = number2.floatValue() + pointF.y;
        this.d.moveTo(fFloatValue, fFloatValue2);
        pointF.set(fFloatValue, fFloatValue2);
    }

    public final void f(Number number, Number number2, Number number3, Number number4, Number number5, Number number6) {
        PointF pointF = this.g;
        float fFloatValue = number.floatValue() + pointF.x;
        float fFloatValue2 = number2.floatValue() + pointF.y;
        float fFloatValue3 = number3.floatValue() + fFloatValue;
        float fFloatValue4 = number4.floatValue() + fFloatValue2;
        float fFloatValue5 = number5.floatValue() + fFloatValue3;
        float fFloatValue6 = number6.floatValue() + fFloatValue4;
        if (this.d.isEmpty()) {
            Log.w("PdfBox-Android", "rrcurveTo without initial moveTo in font " + this.b + ", glyph " + this.c);
            this.d.moveTo(fFloatValue5, fFloatValue6);
        } else {
            this.d.cubicTo(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, fFloatValue5, fFloatValue6);
        }
        pointF.set(fFloatValue5, fFloatValue6);
    }

    public final String toString() {
        return this.j.toString().replace("|", "\n").replace(",", " ");
    }
}
