package com.aibrowser.runtime;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class a15 implements InputConnection {
    public final sj3 a;
    public final boolean b;
    public final uc3 c;
    public final y96 d;
    public final as6 e;
    public int f;
    public bb6 g;
    public int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public boolean k = true;

    public a15(bb6 bb6Var, sj3 sj3Var, boolean z, uc3 uc3Var, y96 y96Var, as6 as6Var) {
        this.a = sj3Var;
        this.b = z;
        this.c = uc3Var;
        this.d = y96Var;
        this.e = as6Var;
        this.g = bb6Var;
    }

    public final void a(vo1 vo1Var) {
        this.f++;
        try {
            this.j.add(vo1Var);
        } finally {
            b();
        }
    }

    public final boolean b() {
        int i = this.f - 1;
        this.f = i;
        if (i == 0) {
            ArrayList arrayList = this.j;
            if (!arrayList.isEmpty()) {
                ((vc3) this.a.l).c.A(new ArrayList(arrayList));
                arrayList.clear();
            }
        }
        return this.f > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        this.f++;
        return true;
    }

    public final void c(int i) {
        sendKeyEvent(new KeyEvent(0, i));
        sendKeyEvent(new KeyEvent(1, i));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i) {
        boolean z = this.k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.j.clear();
        this.f = 0;
        this.k = false;
        ArrayList arrayList = ((vc3) this.a.l).j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (qp2.o(((WeakReference) arrayList.get(i)).get(), this)) {
                arrayList.remove(i);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z = this.k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        boolean z = this.k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z = this.k;
        return z ? this.b : z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i) {
        boolean z = this.k;
        if (z) {
            a(new pt0(i, String.valueOf(charSequence)));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new rc1(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new sc1(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new lz1());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i) {
        bb6 bb6Var = this.g;
        return TextUtils.getCapsMode(bb6Var.a.l, zb6.g(bb6Var.b), i);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i) {
        boolean z = (i & 1) != 0;
        this.i = z;
        if (z) {
            this.h = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return um7.f(this.g);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i) {
        if (zb6.d(this.g.b)) {
            return null;
        }
        return z68.b(this.g).l;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i, int i2) {
        return z68.c(this.g, i).l;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i, int i2) {
        return z68.d(this.g, i).l;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i) {
        boolean z = this.k;
        if (z) {
            z = false;
            switch (i) {
                case R.id.selectAll:
                    a(new io5(0, this.g.a.l.length()));
                    break;
                case R.id.cut:
                    c(277);
                    return false;
                case R.id.copy:
                    c(278);
                    return false;
                case R.id.paste:
                    c(279);
                    return false;
                default:
                    return false;
            }
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i) {
        int i2;
        boolean z = this.k;
        if (z) {
            z = true;
            if (i != 0) {
                switch (i) {
                    case 2:
                        i2 = 2;
                        break;
                    case 3:
                        i2 = 3;
                        break;
                    case 4:
                        i2 = 4;
                        break;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        i2 = 6;
                        break;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        i2 = 7;
                        break;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        i2 = 5;
                        break;
                    default:
                        Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i);
                        i2 = 1;
                        break;
                }
            } else {
                i2 = 1;
            }
            ((vc3) this.a.l).d.A(new lj2(i2));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, IntConsumer intConsumer) {
        an anVar;
        int i;
        qb6 qb6VarD;
        qb6 qb6VarD2;
        if (Build.VERSION.SDK_INT >= 34) {
            rm1 rm1Var = new rm1(this, (byte) 25);
            uc3 uc3Var = this.c;
            int iB = 3;
            if (uc3Var != null && (anVar = uc3Var.j) != null) {
                qb6 qb6VarD3 = uc3Var.d();
                if (anVar.equals(qb6VarD3 != null ? qb6VarD3.a.a.a : null)) {
                    boolean zQ = ig.q(handwritingGesture);
                    y96 y96Var = this.d;
                    if (zQ) {
                        SelectGesture selectGestureK = ig.k(handwritingGesture);
                        long jE = nk8.e(uc3Var, wm7.d(selectGestureK.getSelectionArea()), selectGestureK.getGranularity() != 1 ? 0 : 1);
                        if (zb6.d(jE)) {
                            iB = mk8.b(td2.m(selectGestureK), rm1Var);
                        } else {
                            rm1Var.A(new io5((int) (jE >> 32), (int) (jE & 4294967295L)));
                            if (y96Var != null) {
                                y96Var.e(true);
                            }
                            iB = 1;
                        }
                    } else if (td2.A(handwritingGesture)) {
                        DeleteGesture deleteGestureK = td2.k(handwritingGesture);
                        int i2 = deleteGestureK.getGranularity() != 1 ? 0 : 1;
                        long jE2 = nk8.e(uc3Var, wm7.d(deleteGestureK.getDeletionArea()), i2);
                        if (zb6.d(jE2)) {
                            iB = mk8.b(td2.m(deleteGestureK), rm1Var);
                        } else {
                            mk8.d(jE2, anVar, i2 == 1, rm1Var);
                            iB = 1;
                        }
                    } else if (td2.C(handwritingGesture)) {
                        SelectRangeGesture selectRangeGestureP = td2.p(handwritingGesture);
                        long jG = nk8.g(uc3Var, wm7.d(selectRangeGestureP.getSelectionStartArea()), wm7.d(selectRangeGestureP.getSelectionEndArea()), selectRangeGestureP.getGranularity() != 1 ? 0 : 1);
                        if (zb6.d(jG)) {
                            iB = mk8.b(td2.m(selectRangeGestureP), rm1Var);
                        } else {
                            rm1Var.A(new io5((int) (jG >> 32), (int) (jG & 4294967295L)));
                            if (y96Var != null) {
                                y96Var.e(true);
                            }
                            iB = 1;
                        }
                    } else if (td2.D(handwritingGesture)) {
                        DeleteRangeGesture deleteRangeGestureL = td2.l(handwritingGesture);
                        int i3 = deleteRangeGestureL.getGranularity() != 1 ? 0 : 1;
                        long jG2 = nk8.g(uc3Var, wm7.d(deleteRangeGestureL.getDeletionStartArea()), wm7.d(deleteRangeGestureL.getDeletionEndArea()), i3);
                        if (zb6.d(jG2)) {
                            iB = mk8.b(td2.m(deleteRangeGestureL), rm1Var);
                        } else {
                            mk8.d(jG2, anVar, i3 == 1, rm1Var);
                            iB = 1;
                        }
                    } else {
                        boolean zV = td2.v(handwritingGesture);
                        as6 as6Var = this.e;
                        if (zV) {
                            JoinOrSplitGesture joinOrSplitGestureN = td2.n(handwritingGesture);
                            if (as6Var == null) {
                                iB = mk8.b(td2.z(joinOrSplitGestureN), rm1Var);
                            } else {
                                long jN = nk8.n(joinOrSplitGestureN.getJoinOrSplitPoint());
                                qb6 qb6VarD4 = uc3Var.d();
                                int iC = qb6VarD4 != null ? nk8.c(qb6VarD4.a.b, jN, uc3Var.c(), as6Var) : -1;
                                if (iC == -1 || ((qb6VarD2 = uc3Var.d()) != null && nk8.i(qb6VarD2.a, iC))) {
                                    iB = mk8.b(td2.m(joinOrSplitGestureN), rm1Var);
                                } else {
                                    long jM = nk8.m(iC, anVar);
                                    if (zb6.d(jM)) {
                                        int i4 = (int) (jM >> 32);
                                        rm1Var.A(new vd2(new vo1[]{new io5(i4, i4), new pt0(1, " ")}));
                                    } else {
                                        mk8.d(jM, anVar, false, rm1Var);
                                    }
                                    iB = 1;
                                }
                            }
                        } else if (ig.v(handwritingGesture)) {
                            InsertGesture insertGestureJ = ig.j(handwritingGesture);
                            if (as6Var == null) {
                                iB = mk8.b(td2.z(insertGestureJ), rm1Var);
                            } else {
                                long jN2 = nk8.n(insertGestureJ.getInsertionPoint());
                                qb6 qb6VarD5 = uc3Var.d();
                                int iC2 = qb6VarD5 != null ? nk8.c(qb6VarD5.a.b, jN2, uc3Var.c(), as6Var) : -1;
                                if (iC2 == -1 || ((qb6VarD = uc3Var.d()) != null && nk8.i(qb6VarD.a, iC2))) {
                                    iB = mk8.b(td2.m(insertGestureJ), rm1Var);
                                } else {
                                    rm1Var.A(new vd2(new vo1[]{new io5(iC2, iC2), new pt0(1, insertGestureJ.getTextToInsert())}));
                                    iB = 1;
                                }
                            }
                        } else if (ig.x(handwritingGesture)) {
                            RemoveSpaceGesture removeSpaceGestureO = td2.o(handwritingGesture);
                            qb6 qb6VarD6 = uc3Var.d();
                            long jD = nk8.d(qb6VarD6 != null ? qb6VarD6.a : null, nk8.n(removeSpaceGestureO.getStartPoint()), nk8.n(removeSpaceGestureO.getEndPoint()), uc3Var.c(), as6Var);
                            if (zb6.d(jD)) {
                                iB = mk8.b(td2.m(removeSpaceGestureO), rm1Var);
                            } else {
                                k15 k15Var = new k15();
                                k15Var.k = -1;
                                k15 k15Var2 = new k15();
                                k15Var2.k = -1;
                                String strF = new m35("\\s+").f(fo2.C(jD, anVar), new ud2(k15Var, k15Var2, (byte) 1));
                                int i5 = k15Var.k;
                                if (i5 == -1 || (i = k15Var2.k) == -1) {
                                    iB = mk8.b(td2.m(removeSpaceGestureO), rm1Var);
                                } else {
                                    int i6 = (int) (jD >> 32);
                                    rm1Var.A(new vd2(new vo1[]{new io5(i6 + i5, i6 + i), new pt0(1, strF.substring(i5, strF.length() - (zb6.e(jD) - k15Var2.k)))}));
                                    iB = 1;
                                }
                            }
                        } else {
                            iB = 2;
                        }
                    }
                }
            }
            if (intConsumer == null) {
                return;
            }
            if (executor != null) {
                executor.execute(new mo(intConsumer, iB, (byte) 0));
            } else {
                intConsumer.accept(iB);
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z = this.k;
        if (z) {
            return true;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        uc3 uc3Var;
        an anVar;
        if (Build.VERSION.SDK_INT >= 34 && (uc3Var = this.c) != null && (anVar = uc3Var.j) != null) {
            qb6 qb6VarD = uc3Var.d();
            if (anVar.equals(qb6VarD != null ? qb6VarD.a.a.a : null)) {
                boolean zQ = ig.q(previewableHandwritingGesture);
                md2 md2Var = md2.k;
                y96 y96Var = this.d;
                if (zQ) {
                    SelectGesture selectGestureK = ig.k(previewableHandwritingGesture);
                    if (y96Var != null) {
                        long jE = nk8.e(uc3Var, wm7.d(selectGestureK.getSelectionArea()), selectGestureK.getGranularity() != 1 ? 0 : 1);
                        uc3 uc3Var2 = y96Var.d;
                        if (uc3Var2 != null) {
                            uc3Var2.f(jE);
                        }
                        uc3 uc3Var3 = y96Var.d;
                        if (uc3Var3 != null) {
                            uc3Var3.e(zb6.b);
                        }
                        if (!zb6.d(jE)) {
                            y96Var.u(false);
                            y96Var.r(md2Var);
                        }
                    }
                } else if (td2.A(previewableHandwritingGesture)) {
                    DeleteGesture deleteGestureK = td2.k(previewableHandwritingGesture);
                    if (y96Var != null) {
                        long jE2 = nk8.e(uc3Var, wm7.d(deleteGestureK.getDeletionArea()), deleteGestureK.getGranularity() != 1 ? 0 : 1);
                        uc3 uc3Var4 = y96Var.d;
                        if (uc3Var4 != null) {
                            uc3Var4.e(jE2);
                        }
                        uc3 uc3Var5 = y96Var.d;
                        if (uc3Var5 != null) {
                            uc3Var5.f(zb6.b);
                        }
                        if (!zb6.d(jE2)) {
                            y96Var.u(false);
                            y96Var.r(md2Var);
                        }
                    }
                } else if (td2.C(previewableHandwritingGesture)) {
                    SelectRangeGesture selectRangeGestureP = td2.p(previewableHandwritingGesture);
                    if (y96Var != null) {
                        long jG = nk8.g(uc3Var, wm7.d(selectRangeGestureP.getSelectionStartArea()), wm7.d(selectRangeGestureP.getSelectionEndArea()), selectRangeGestureP.getGranularity() != 1 ? 0 : 1);
                        uc3 uc3Var6 = y96Var.d;
                        if (uc3Var6 != null) {
                            uc3Var6.f(jG);
                        }
                        uc3 uc3Var7 = y96Var.d;
                        if (uc3Var7 != null) {
                            uc3Var7.e(zb6.b);
                        }
                        if (!zb6.d(jG)) {
                            y96Var.u(false);
                            y96Var.r(md2Var);
                        }
                    }
                } else if (td2.D(previewableHandwritingGesture)) {
                    DeleteRangeGesture deleteRangeGestureL = td2.l(previewableHandwritingGesture);
                    if (y96Var != null) {
                        long jG2 = nk8.g(uc3Var, wm7.d(deleteRangeGestureL.getDeletionStartArea()), wm7.d(deleteRangeGestureL.getDeletionEndArea()), deleteRangeGestureL.getGranularity() != 1 ? 0 : 1);
                        uc3 uc3Var8 = y96Var.d;
                        if (uc3Var8 != null) {
                            uc3Var8.e(jG2);
                        }
                        uc3 uc3Var9 = y96Var.d;
                        if (uc3Var9 != null) {
                            uc3Var9.f(zb6.b);
                        }
                        if (!zb6.d(jG2)) {
                            y96Var.u(false);
                            y96Var.r(md2Var);
                        }
                    }
                }
                if (cancellationSignal != null) {
                    cancellationSignal.setOnCancelListener(new tw0(y96Var, (byte) 1));
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0065 A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:44:0x005b, B:46:0x0065, B:48:0x006b, B:51:0x0071), top: B:57:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:48:0x006b A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:44:0x005b, B:46:0x0065, B:48:0x006b, B:51:0x0071), top: B:57:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:57:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        mc3 mc3Var;
        boolean z4 = this.k;
        if (!z4) {
            return z4;
        }
        boolean z5 = false;
        boolean z6 = (i & 1) != 0;
        boolean z7 = (i & 2) != 0;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            z2 = (i & 16) != 0;
            z3 = (i & 8) != 0;
            boolean z8 = (i & 4) != 0;
            if (i2 >= 34 && (i & 32) != 0) {
                z5 = true;
            }
            if (z2 || z3 || z8 || z5) {
                z = z5;
                z5 = z8;
            } else {
                if (i2 >= 34) {
                    z = true;
                    z5 = true;
                } else {
                    z = z5;
                    z5 = true;
                }
                z2 = z5;
            }
            mc3Var = ((vc3) this.a.l).m;
            synchronized (mc3Var.c) {
                try {
                    mc3Var.f = z2;
                    mc3Var.g = z3;
                    mc3Var.h = z5;
                    mc3Var.i = z;
                    if (z6) {
                        mc3Var.e = true;
                        if (mc3Var.j != null) {
                            mc3Var.a();
                        }
                    }
                    mc3Var.d = z7;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        z = false;
        z2 = true;
        z3 = z2;
        mc3Var = ((vc3) this.a.l).m;
        synchronized (mc3Var.c) {
            mc3Var.f = z2;
            mc3Var.g = z3;
            mc3Var.h = z5;
            mc3Var.i = z;
            if (z6) {
                mc3Var.e = true;
                if (mc3Var.j != null) {
                    mc3Var.a();
                }
            }
            mc3Var.d = z7;
            return true;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        ((BaseInputConnection) ((vc3) this.a.l).k.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i, int i2) {
        boolean z = this.k;
        if (z) {
            a(new eo5(i, i2));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i) {
        boolean z = this.k;
        if (z) {
            a(new fo5(i, String.valueOf(charSequence)));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i, int i2) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new io5(i, i2));
        return true;
    }
}
