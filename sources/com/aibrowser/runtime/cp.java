package com.aibrowser.runtime;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cp {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public cp(Context context, eh0 eh0Var) {
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        int i = ((ActivityManager) applicationContext.getSystemService(ActivityManager.class)).isLowRamDevice() ? 2 : 4;
        this.b = eh0Var;
        this.a = i;
        this.c = context.getApplicationContext();
        this.d = new LinkedHashMap(i, 0.75f, true);
        xy5 xy5VarM = rl3.m(0);
        this.e = xy5VarM;
        this.f = qp2.q(xy5VarM);
    }

    public void a() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((wy0) this.d) != null) {
                wy0 wy0Var = (wy0) this.f;
                if (wy0Var == null) {
                    wy0Var = new wy0();
                    this.f = wy0Var;
                }
                wy0Var.c = null;
                wy0Var.b = false;
                wy0Var.d = null;
                wy0Var.a = false;
                WeakHashMap weakHashMap = xr6.a;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    wy0Var.b = true;
                    wy0Var.c = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = view.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    wy0Var.a = true;
                    wy0Var.d = backgroundTintMode;
                }
                if (wy0Var.b || wy0Var.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = yp.b;
                    m55.i(background, wy0Var, drawableState);
                    return;
                }
            }
            wy0 wy0Var2 = (wy0) this.e;
            if (wy0Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = yp.b;
                m55.i(background, wy0Var2, drawableState2);
            } else {
                wy0 wy0Var3 = (wy0) this.d;
                if (wy0Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = yp.b;
                    m55.i(background, wy0Var3, drawableState3);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e A[Catch: all -> 0x002c, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x002c, blocks: (B:12:0x0028, B:33:0x008f, B:29:0x007e), top: B:49:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x008e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x008c -> B:33:0x008f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00a0 -> B:41:0x00a1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.io.Serializable b(java.util.List r7, com.aibrowser.runtime.h11 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.aibrowser.runtime.o90
            if (r0 == 0) goto L13
            r0 = r8
            com.aibrowser.runtime.o90 r0 = (com.aibrowser.runtime.o90) r0
            int r1 = r0.p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.p = r1
            goto L18
        L13:
            com.aibrowser.runtime.o90 r0 = new com.aibrowser.runtime.o90
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.n
            int r1 = r0.p
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2e
            java.util.Iterator r7 = r0.m
            java.util.List r1 = r0.l
            java.util.List r4 = r0.k
            com.aibrowser.runtime.et2.M(r8)     // Catch: java.lang.Throwable -> L2c
            goto L8f
        L2c:
            r8 = move-exception
            goto L92
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r6)
            return r3
        L34:
            com.aibrowser.runtime.et2.M(r8)
            com.aibrowser.runtime.df3 r8 = com.aibrowser.runtime.qp2.F()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r7 = r7.iterator()
        L44:
            boolean r4 = r7.hasNext()
            if (r4 == 0) goto L59
            java.lang.Object r4 = r7.next()
            r5 = r4
            com.aibrowser.runtime.wc0 r5 = (com.aibrowser.runtime.wc0) r5
            boolean r5 = r5.g
            if (r5 != 0) goto L44
            r1.add(r4)
            goto L44
        L59:
            r7 = 4
            java.util.List r7 = com.aibrowser.runtime.is0.e1(r1, r7)
            java.util.Iterator r7 = r7.iterator()
            r1 = r8
            r4 = r1
        L64:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto Lb2
            java.lang.Object r8 = r7.next()
            com.aibrowser.runtime.wc0 r8 = (com.aibrowser.runtime.wc0) r8
            java.lang.Object r5 = r6.d
            java.util.LinkedHashMap r5 = (java.util.LinkedHashMap) r5
            java.lang.String r8 = r8.a
            java.lang.Object r8 = r5.get(r8)
            com.aibrowser.runtime.uk r8 = (com.aibrowser.runtime.uk) r8
            if (r8 == 0) goto La0
            r0.k = r4     // Catch: java.lang.Throwable -> L2c
            r0.l = r1     // Catch: java.lang.Throwable -> L2c
            r0.m = r7     // Catch: java.lang.Throwable -> L2c
            r0.p = r2     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r8 = r8.i(r0)     // Catch: java.lang.Throwable -> L2c
            com.aibrowser.runtime.e31 r5 = com.aibrowser.runtime.e31.k
            if (r8 != r5) goto L8f
            return r5
        L8f:
            com.aibrowser.runtime.gz4 r8 = (com.aibrowser.runtime.gz4) r8     // Catch: java.lang.Throwable -> L2c
            goto L98
        L92:
            com.aibrowser.runtime.a65 r5 = new com.aibrowser.runtime.a65
            r5.<init>(r8)
            r8 = r5
        L98:
            boolean r5 = r8 instanceof com.aibrowser.runtime.a65
            if (r5 == 0) goto L9d
            r8 = r3
        L9d:
            com.aibrowser.runtime.gz4 r8 = (com.aibrowser.runtime.gz4) r8
            goto La1
        La0:
            r8 = r3
        La1:
            if (r8 == 0) goto L64
            java.lang.String r5 = r8.c
            if (r5 == 0) goto L64
            boolean r5 = com.aibrowser.runtime.j06.o0(r5)
            r5 = r5 ^ r2
            if (r5 != r2) goto L64
            r1.add(r8)
            goto L64
        Lb2:
            com.aibrowser.runtime.df3 r6 = com.aibrowser.runtime.qp2.t(r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.cp.b(java.util.List, com.aibrowser.runtime.h11):java.io.Serializable");
    }

    public ColorStateList c() {
        wy0 wy0Var = (wy0) this.e;
        if (wy0Var != null) {
            return (ColorStateList) wy0Var.c;
        }
        return null;
    }

    public PorterDuff.Mode d() {
        wy0 wy0Var = (wy0) this.e;
        if (wy0Var != null) {
            return (PorterDuff.Mode) wy0Var.d;
        }
        return null;
    }

    public void e(AttributeSet attributeSet, int i) {
        ColorStateList colorStateListG;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = jy4.y;
        os5 os5VarJ = os5.j(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) os5VarJ.b;
        View view2 = (View) this.b;
        Context context2 = view2.getContext();
        TypedArray typedArray2 = (TypedArray) os5VarJ.b;
        WeakHashMap weakHashMap = xr6.a;
        ur6.b(view2, context2, iArr, attributeSet, typedArray2, i, 0);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                yp ypVar = (yp) this.c;
                Context context3 = view.getContext();
                int i2 = this.a;
                synchronized (ypVar) {
                    colorStateListG = ypVar.a.g(context3, i2);
                }
                if (colorStateListG != null) {
                    i(colorStateListG);
                }
            }
            if (typedArray.hasValue(1)) {
                view.setBackgroundTintList(os5VarJ.c(1));
            }
            if (typedArray.hasValue(2)) {
                view.setBackgroundTintMode(jn1.b(typedArray.getInt(2, -1), null));
            }
            os5VarJ.l();
        } catch (Throwable th) {
            os5VarJ.l();
            throw th;
        }
    }

    public void f() {
        this.a = -1;
        i(null);
        a();
    }

    public void g(int i) {
        ColorStateList colorStateListG;
        this.a = i;
        yp ypVar = (yp) this.c;
        if (ypVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (ypVar) {
                colorStateListG = ypVar.a.g(context, i);
            }
        } else {
            colorStateListG = null;
        }
        i(colorStateListG);
        a();
    }

    public void h(String str) {
        str.getClass();
        uk ukVar = (uk) ((LinkedHashMap) this.d).remove(str);
        if (ukVar != null) {
            ukVar.d();
        }
    }

    public void i(ColorStateList colorStateList) {
        if (colorStateList != null) {
            wy0 wy0Var = (wy0) this.d;
            if (wy0Var == null) {
                wy0Var = new wy0();
                this.d = wy0Var;
            }
            wy0Var.c = colorStateList;
            wy0Var.b = true;
        } else {
            this.d = null;
        }
        a();
    }

    public void j(ColorStateList colorStateList) {
        wy0 wy0Var = (wy0) this.e;
        if (wy0Var == null) {
            wy0Var = new wy0();
            this.e = wy0Var;
        }
        wy0Var.c = colorStateList;
        wy0Var.b = true;
        a();
    }

    public void k(PorterDuff.Mode mode) {
        wy0 wy0Var = (wy0) this.e;
        if (wy0Var == null) {
            wy0Var = new wy0();
            this.e = wy0Var;
        }
        wy0Var.d = mode;
        wy0Var.a = true;
        a();
    }

    public void l(String str) {
        Object next;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.d;
        while (linkedHashMap.size() > this.a) {
            Set setKeySet = linkedHashMap.keySet();
            setKeySet.getClass();
            Iterator it = setKeySet.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (qp2.o((String) next, str));
            String str2 = (String) next;
            if (str2 == null) {
                return;
            } else {
                h(str2);
            }
        }
    }

    public cp(View view) {
        this.a = -1;
        this.b = view;
        this.c = yp.a();
    }

    public cp(p56 p56Var) {
        p56Var.getClass();
        this.b = p56Var;
        this.e = jh2.a;
        this.f = g12.a;
    }
}
