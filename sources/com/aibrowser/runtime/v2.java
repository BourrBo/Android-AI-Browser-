package com.aibrowser.runtime;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MenuItem;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v2 {
    public Object a;
    public Object b;

    public v2(String str, Rect rect, List list, String str2, Matrix matrix) {
        this.a = str;
        Rect rect2 = new Rect(rect);
        if (matrix != null) {
            RectF rectF = new RectF(rect2);
            matrix.mapRect(rectF);
            rect2.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        }
        int size = list.size();
        Point[] pointArr = new Point[size];
        for (int i = 0; i < list.size(); i++) {
            pointArr[i] = new Point((Point) list.get(i));
        }
        if (matrix != null) {
            float[] fArr = new float[size + size];
            for (int i2 = 0; i2 < size; i2++) {
                Point point = pointArr[i2];
                int i3 = i2 + i2;
                fArr[i3] = point.x;
                fArr[i3 + 1] = point.y;
            }
            matrix.mapPoints(fArr);
            for (int i4 = 0; i4 < size; i4++) {
                int i5 = i4 + i4;
                pointArr[i4].set((int) fArr[i5], (int) fArr[i5 + 1]);
            }
        }
        this.b = str2;
    }

    public void c(int i, String str) {
        ((HashMap) this.a).put(Integer.valueOf(i), str);
        ((HashMap) this.b).put(str, Integer.valueOf(i));
    }

    public void d() {
        tp tpVar = (tp) this.a;
        if (tpVar != null) {
            try {
                ((wp) this.b).u.unregisterReceiver(tpVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter e();

    public abstract int[] f(int i);

    public abstract int g();

    public MenuItem h(MenuItem menuItem) {
        if (!(menuItem instanceof e26)) {
            return menuItem;
        }
        e26 e26Var = (e26) menuItem;
        tr5 tr5Var = (tr5) this.b;
        if (tr5Var == null) {
            tr5Var = new tr5(0);
            this.b = tr5Var;
        }
        MenuItem menuItem2 = (MenuItem) tr5Var.get(e26Var);
        if (menuItem2 != null) {
            return menuItem2;
        }
        qn3 qn3Var = new qn3((Context) this.a, e26Var);
        ((tr5) this.b).put(e26Var, qn3Var);
        return qn3Var;
    }

    public int[] i(int i, int i2) {
        if (i < 0 || i2 < 0 || i == i2) {
            return null;
        }
        int[] iArr = (int[]) this.b;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }

    public String j() {
        String str = (String) this.a;
        if (str != null) {
            return str;
        }
        qp2.m0("text");
        throw null;
    }

    public void k(String str) {
        this.a = str;
    }

    public abstract void l();

    public abstract int[] m(int i);

    public void n() {
        d();
        IntentFilter intentFilterE = e();
        if (intentFilterE.countActions() == 0) {
            return;
        }
        tp tpVar = (tp) this.a;
        if (tpVar == null) {
            tpVar = new tp(this);
            this.a = tpVar;
        }
        ((wp) this.b).u.registerReceiver(tpVar, intentFilterE);
    }

    public v2(Context context) {
        this.a = context;
    }

    public v2(byte b) {
        switch (b) {
            case 3:
                this.a = new HashMap(250);
                this.b = new HashMap(250);
                break;
            default:
                this.b = new int[2];
                break;
        }
    }

    public v2(wp wpVar) {
        this.b = wpVar;
    }
}
