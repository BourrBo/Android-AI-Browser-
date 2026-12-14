package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.aibrowser.runtime.d14;
import com.aibrowser.runtime.es8;
import com.aibrowser.runtime.gj7;
import com.aibrowser.runtime.lo8;
import com.aibrowser.runtime.ps4;
import com.aibrowser.runtime.qs4;
import com.aibrowser.runtime.t1;
import com.aibrowser.runtime.uy0;
import com.aibrowser.runtime.xb8;
import com.aibrowser.runtime.xr7;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class Status extends t1 implements ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new gj7(2);
    public final int k;
    public final String l;
    public final PendingIntent m;
    public final uy0 n;

    public Status(int i, String str, PendingIntent pendingIntent, uy0 uy0Var) {
        this.k = i;
        this.l = str;
        this.m = pendingIntent;
        this.n = uy0Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.k == status.k && es8.a(this.l, status.l) && es8.a(this.m, status.m) && es8.a(this.n, status.n);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.k), this.l, this.m, this.n});
    }

    public final String toString() {
        d14 d14Var = new d14(this, (byte) 1);
        String strH = this.l;
        if (strH == null) {
            int i = this.k;
            switch (i) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    strH = "SUCCESS_CACHE";
                    break;
                case 0:
                    strH = "SUCCESS";
                    break;
                case 1:
                case lo8.a /* 9 */:
                case 11:
                case lo8.c /* 12 */:
                default:
                    strH = ps4.h(i, "unknown status code: ");
                    break;
                case 2:
                    strH = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    strH = "SERVICE_DISABLED";
                    break;
                case 4:
                    strH = "SIGN_IN_REQUIRED";
                    break;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    strH = "INVALID_ACCOUNT";
                    break;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    strH = "RESOLUTION_REQUIRED";
                    break;
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                    strH = "NETWORK_ERROR";
                    break;
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    strH = "INTERNAL_ERROR";
                    break;
                case lo8.b /* 10 */:
                    strH = "DEVELOPER_ERROR";
                    break;
                case 13:
                    strH = "ERROR";
                    break;
                case 14:
                    strH = "INTERRUPTED";
                    break;
                case xb8.e /* 15 */:
                    strH = "TIMEOUT";
                    break;
                case 16:
                    strH = "CANCELED";
                    break;
                case 17:
                    strH = "API_NOT_CONNECTED";
                    break;
                case 18:
                    strH = "DEAD_CLIENT";
                    break;
                case 19:
                    strH = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    strH = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    strH = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    strH = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        d14Var.b0("statusCode", strH);
        d14Var.b0("resolution", this.m);
        return d14Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.g(parcel, 1, 4);
        parcel.writeInt(this.k);
        xr7.b(parcel, 2, this.l);
        xr7.a(parcel, 3, this.m, i);
        xr7.a(parcel, 4, this.n, i);
        xr7.f(parcel, iE);
    }
}
