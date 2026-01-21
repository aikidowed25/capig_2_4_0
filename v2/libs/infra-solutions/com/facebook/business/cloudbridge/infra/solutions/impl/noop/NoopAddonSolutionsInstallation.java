/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation$DefaultImpls
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation$RESULT
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.impl.noop;

import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007J\u0018\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0096@\u00a2\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007J\u0016\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007J\u001e\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0011\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/impl/noop/NoopAddonSolutionsInstallation;", "Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsInstallation;", "()V", "clearInstallationResult", "", "solutionId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInstallationResult", "Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsInstallation$RESULT;", "getInstallations", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveInstallerLocation", "setInstallationComplete", "startInstallation", "solutionName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
public final class NoopAddonSolutionsInstallation
implements AddonSolutionsInstallation {
    @Inject
    public NoopAddonSolutionsInstallation() {
    }

    @Nullable
    public Object resolveInstallerLocation(@NotNull String solutionId, @NotNull Continuation<? super String> $completion) {
        return null;
    }

    @Nullable
    public Object getInstallationResult(@NotNull String solutionId, @NotNull Continuation<? super AddonSolutionsInstallation.RESULT> $completion) {
        return null;
    }

    @Nullable
    public Object clearInstallationResult(@NotNull String solutionId, @NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    @Nullable
    public Object setInstallationComplete(@NotNull String solutionId, @NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    @Nullable
    public Object startInstallation(@NotNull String solutionId, @NotNull String solutionName, @NotNull Continuation<? super AddonSolutionsInstallation.RESULT> $completion) {
        throw new UnsupportedOperationException("Install Addon Solution Not Supported");
    }

    @Nullable
    public Object getInstallations(@NotNull Continuation<? super List<String>> $completion) {
        return CollectionsKt.emptyList();
    }

    @Nullable
    public Object isSolutionInstallable(@NotNull String solutionId, @NotNull Continuation<? super Boolean> $completion) {
        return AddonSolutionsInstallation.DefaultImpls.isSolutionInstallable((AddonSolutionsInstallation)this, (String)solutionId, $completion);
    }
}

