/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.executor;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u0004J\u0010\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/executor/ExecutorHelper;", "", "()V", "BID", "", "ID_DELIMIT", "TID", "buildExecutionId", "taskId", "buildId", "parseBuildId", "executionId", "parseTaskId", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
@SourceDebugExtension(value={"SMAP\nExecutorHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExecutorHelper.kt\ncom/facebook/business/cloudbridge/infra/solutions/executor/ExecutorHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,57:1\n1#2:58\n*E\n"})
public final class ExecutorHelper {
    @NotNull
    public static final ExecutorHelper INSTANCE = new ExecutorHelper();
    @NotNull
    private static final String TID = "TID=";
    @NotNull
    private static final String BID = "BID=";
    @NotNull
    private static final String ID_DELIMIT = "&";

    private ExecutorHelper() {
    }

    @NotNull
    public final String buildExecutionId(@NotNull String taskId, @NotNull String buildId) {
        Intrinsics.checkNotNullParameter((Object)taskId, (String)"taskId");
        Intrinsics.checkNotNullParameter((Object)buildId, (String)"buildId");
        return TID + taskId + "&BID=" + buildId;
    }

    @Nullable
    public final String parseTaskId(@NotNull String executionId) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)executionId, (String)"executionId");
        try {
            Object object2;
            String string;
            Object v0;
            Object object3;
            block5: {
                String[] stringArray = new String[]{ID_DELIMIT};
                List parts = StringsKt.split$default((CharSequence)executionId, (String[])stringArray, (boolean)false, (int)0, (int)6, null);
                object3 = parts;
                Iterator iterator = object3.iterator();
                while (iterator.hasNext()) {
                    Object t = iterator.next();
                    String it = (String)t;
                    boolean bl = false;
                    if (!StringsKt.startsWith$default((String)it, (String)TID, (boolean)false, (int)2, null)) continue;
                    v0 = t;
                    break block5;
                }
                v0 = null;
            }
            if ((string = (String)v0) != null && (string = StringsKt.substringAfter$default((String)string, (String)TID, null, (int)2, null)) != null) {
                Object it = object3 = string;
                boolean bl = false;
                object2 = ((CharSequence)it).length() > 0 ? object3 : null;
            } else {
                object2 = null;
            }
            object = object2;
        }
        catch (Exception e) {
            object = null;
        }
        return object;
    }

    @Nullable
    public final String parseBuildId(@NotNull String executionId) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)executionId, (String)"executionId");
        try {
            Object object2;
            String string;
            Object v0;
            Object object3;
            block5: {
                String[] stringArray = new String[]{ID_DELIMIT};
                List parts = StringsKt.split$default((CharSequence)executionId, (String[])stringArray, (boolean)false, (int)0, (int)6, null);
                object3 = parts;
                Iterator iterator = object3.iterator();
                while (iterator.hasNext()) {
                    Object t = iterator.next();
                    String it = (String)t;
                    boolean bl = false;
                    if (!StringsKt.startsWith$default((String)it, (String)BID, (boolean)false, (int)2, null)) continue;
                    v0 = t;
                    break block5;
                }
                v0 = null;
            }
            if ((string = (String)v0) != null && (string = StringsKt.substringAfter$default((String)string, (String)BID, null, (int)2, null)) != null) {
                Object it = object3 = string;
                boolean bl = false;
                object2 = ((CharSequence)it).length() > 0 ? object3 : null;
            } else {
                object2 = null;
            }
            object = object2;
        }
        catch (Exception e) {
            object = null;
        }
        return object;
    }
}

