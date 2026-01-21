/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.helpers;

import com.facebook.business.cloudbridge.cb.telemetry.impl.helpers.AppRunnerServiceDetails;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/helpers/ApprunnerServiceHelper;", "", "()V", "SERVICE_ID_DIMENSION", "", "SERVICE_NAME_DIMENSION", "getServiceDetails", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/helpers/AppRunnerServiceDetails;", "serviceArn", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\nApprunnerServiceHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApprunnerServiceHelper.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/helpers/ApprunnerServiceHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,25:1\n739#2,9:26\n37#3,2:35\n*S KotlinDebug\n*F\n+ 1 ApprunnerServiceHelper.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/helpers/ApprunnerServiceHelper\n*L\n16#1:26,9\n16#1:35,2\n*E\n"})
public final class ApprunnerServiceHelper {
    @NotNull
    public static final ApprunnerServiceHelper INSTANCE = new ApprunnerServiceHelper();
    @NotNull
    public static final String SERVICE_ID_DIMENSION = "ServiceID";
    @NotNull
    public static final String SERVICE_NAME_DIMENSION = "ServiceName";

    private ApprunnerServiceHelper() {
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final AppRunnerServiceDetails getServiceDetails(@NotNull String serviceArn) {
        Intrinsics.checkNotNullParameter((Object)serviceArn, (String)"serviceArn");
        String serviceName = "";
        String serviceId = "";
        String[] stringArray = new String[]{":"};
        List parts = StringsKt.split$default((CharSequence)serviceArn, (String[])stringArray, (boolean)false, (int)0, (int)6, null);
        if (parts.size() > 5) {
            void $this$toTypedArray$iv;
            List list;
            Collection $this$dropLastWhile$iv;
            Object object = (CharSequence)parts.get(5);
            Regex regex = new Regex("/");
            int n = 0;
            object = regex.split((CharSequence)object, n);
            boolean $i$f$dropLastWhile = false;
            if (!$this$dropLastWhile$iv.isEmpty()) {
                ListIterator iterator$iv = $this$dropLastWhile$iv.listIterator($this$dropLastWhile$iv.size());
                while (iterator$iv.hasPrevious()) {
                    String it = (String)iterator$iv.previous();
                    boolean bl = false;
                    if (((CharSequence)it).length() == 0) continue;
                    list = CollectionsKt.take((Iterable)$this$dropLastWhile$iv, (int)(iterator$iv.nextIndex() + 1));
                    break;
                }
            } else {
                list = CollectionsKt.emptyList();
            }
            $this$dropLastWhile$iv = list;
            boolean $i$f$toTypedArray = false;
            void thisCollection$iv = $this$toTypedArray$iv;
            String[] nameAndIdParts = thisCollection$iv.toArray(new String[0]);
            if (nameAndIdParts.length == 3) {
                serviceName = nameAndIdParts[1];
                serviceId = nameAndIdParts[2];
            }
        }
        return new AppRunnerServiceDetails(serviceName, serviceId);
    }
}

