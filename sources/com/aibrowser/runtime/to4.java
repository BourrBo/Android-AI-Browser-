package com.aibrowser.runtime;

import android.os.Build;
import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class to4 {
    public final List a;
    public final bp2 b;
    public final int c;
    public final int d;
    public final int e;
    public int f;

    /* JADX WARN: Code duplicated, block: B:40:0x0079  */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x0089  */
    /* JADX WARN: Code duplicated, block: B:49:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x009c  */
    public to4(List list, bp2 bp2Var) {
        this.a = list;
        this.b = bp2Var;
        MotionEvent motionEventA = a();
        int i = 0;
        this.c = motionEventA != null ? motionEventA.getClassification() : 0;
        MotionEvent motionEventA2 = a();
        this.d = motionEventA2 != null ? motionEventA2.getButtonState() : 0;
        MotionEvent motionEventA3 = a();
        this.e = motionEventA3 != null ? motionEventA3.getMetaState() : 0;
        MotionEvent motionEventA4 = a();
        if (motionEventA4 != null) {
            int i2 = Build.VERSION.SDK_INT;
            boolean z = i2 >= 34 && motionEventA4.getClassification() == 3;
            boolean z2 = i2 >= 34 && motionEventA4.getClassification() == 5;
            int actionMasked = motionEventA4.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        switch (actionMasked) {
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                if (z) {
                                    i = 10;
                                } else if (z2) {
                                    i = 7;
                                } else if (!z2) {
                                    i = 1;
                                } else {
                                    i = 8;
                                }
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                if (z) {
                                    i = 12;
                                } else if (z2) {
                                    i = 9;
                                } else if (!z2) {
                                    i = 2;
                                } else {
                                    i = 8;
                                }
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                if (z) {
                                    i = 11;
                                } else if (!z2) {
                                    i = 3;
                                } else {
                                    i = 8;
                                }
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                i = 6;
                                break;
                            case lo8.a /* 9 */:
                                i = 4;
                                break;
                            case lo8.b /* 10 */:
                                i = 5;
                                break;
                        }
                    } else if (z) {
                        i = 11;
                    } else if (!z2) {
                        i = 8;
                    } else {
                        i = 3;
                    }
                } else if (z) {
                    i = 12;
                } else if (!z2 || z2) {
                    i = 2;
                } else {
                    i = 9;
                }
            } else if (z) {
                i = 10;
            } else if (!z2 || z2) {
                i = 1;
            } else {
                i = 7;
            }
        } else {
            int size = list.size();
            while (true) {
                if (i < size) {
                    ap4 ap4Var = (ap4) list.get(i);
                    if (qu2.n(ap4Var)) {
                        i = 2;
                    } else if (qu2.l(ap4Var)) {
                        i = 1;
                    } else {
                        i++;
                    }
                } else {
                    i = 3;
                }
            }
        }
        this.f = i;
    }

    public final MotionEvent a() {
        bp2 bp2Var = this.b;
        if (bp2Var != null) {
            return (MotionEvent) bp2Var.b.l;
        }
        return null;
    }
}
