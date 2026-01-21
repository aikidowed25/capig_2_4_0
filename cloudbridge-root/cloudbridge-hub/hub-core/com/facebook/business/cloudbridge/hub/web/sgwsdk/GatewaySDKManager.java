/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolution
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionVersion
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation$RESULT
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.sgwsdk;

import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.hub.web.sgwsdk.GatewaySDKInstallation;
import com.facebook.business.cloudbridge.hub.web.sgwsdk.GatewaySDKManager;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolution;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionVersion;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u000e\u0010\u0010\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\rJ\u000e\u0010\u0012\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\rJ\u000e\u0010\u0013\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/sgwsdk/GatewaySDKManager;", "", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "solutionsManager", "Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsManager;", "solutionsInstallation", "Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsInstallation;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsManager;Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsInstallation;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;)V", "getCurrentVersion", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInstallationResult", "Lcom/facebook/business/cloudbridge/hub/web/sgwsdk/GatewaySDKInstallation;", "isEnabled", "", "isInstalled", "startInstallation", "toSDKInstallationResult", "Lcom/facebook/business/cloudbridge/hub/web/sgwsdk/GatewaySDKInstallation$InstallationResult;", "solutionInstallationResult", "Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsInstallation$RESULT;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class GatewaySDKManager {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final AddonSolutionsManager solutionsManager;
    @NotNull
    private final AddonSolutionsInstallation solutionsInstallation;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private static final String SGWSDK_SOLUTION_ID = AddonSolution.SGWSDK.getSolutionId();
    @NotNull
    public static final String SGWSDK_SOLUTION_NAME = "Package Manager for SDK";

    @Inject
    public GatewaySDKManager(@NotNull ClusterMetadata clusterMetadata, @NotNull AddonSolutionsManager solutionsManager, @NotNull AddonSolutionsInstallation solutionsInstallation, @NotNull AHPConfigFeatures ahpConfigFeatures) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)solutionsManager, (String)"solutionsManager");
        Intrinsics.checkNotNullParameter((Object)solutionsInstallation, (String)"solutionsInstallation");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        this.clusterMetadata = clusterMetadata;
        this.solutionsManager = solutionsManager;
        this.solutionsInstallation = solutionsInstallation;
        this.ahpConfigFeatures = ahpConfigFeatures;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object isEnabled(@NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isEnabled.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ GatewaySDKManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.isEnabled((Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.ahpConfigFeatures.isSGWSDKPackageManagerEnabled((Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (GatewaySDKManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    return Boxing.boxBoolean((boolean)false);
                }
                var2_5 = this.clusterMetadata.getClusterType();
                switch (WhenMappings.$EnumSwitchMapping$0[var2_5.ordinal()]) {
                    case 1: 
                    case 2: {
                        v1 = true;
                        break;
                    }
                    default: {
                        v1 = false;
                    }
                }
                return Boxing.boxBoolean((boolean)v1);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object isInstalled(@NotNull Continuation<? super Boolean> $completion) {
        return this.solutionsManager.isSolutionInstalled(SGWSDK_SOLUTION_ID, $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getCurrentVersion(@NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getCurrentVersion.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ GatewaySDKManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getCurrentVersion((Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.solutionsManager.getSolutionCurrentVersion(GatewaySDKManager.SGWSDK_SOLUTION_ID, (Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                return ((AddonSolutionVersion)v0).getVersionNumber();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final GatewaySDKInstallation.InstallationResult toSDKInstallationResult(AddonSolutionsInstallation.RESULT solutionInstallationResult) {
        return switch (WhenMappings.$EnumSwitchMapping$1[solutionInstallationResult.ordinal()]) {
            case 1 -> GatewaySDKInstallation.InstallationResult.RUNNING;
            case 2 -> GatewaySDKInstallation.InstallationResult.COMPLETE;
            case 3 -> GatewaySDKInstallation.InstallationResult.TIMEOUT;
            default -> GatewaySDKInstallation.InstallationResult.ERROR;
        };
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getInstallationResult(@NotNull Continuation<? super GatewaySDKInstallation> $completion) {
        if (!($completion instanceof getInstallationResult.1)) ** GOTO lbl-1000
        var6_2 = $completion;
        if ((var6_2.label & -2147483648) != 0) {
            var6_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ GatewaySDKManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getInstallationResult((Continuation<? super GatewaySDKInstallation>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.solutionsInstallation.getInstallationResult(GatewaySDKManager.SGWSDK_SOLUTION_ID, (Continuation)$continuation);
                if (v0 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (GatewaySDKManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                v1 = installResult = (AddonSolutionsInstallation.RESULT)v0;
                if (v1 != null) {
                    result = v1;
                    $i$a$-let-GatewaySDKManager$getInstallationResult$2 = false;
                    v2 = new GatewaySDKInstallation(this.toSDKInstallationResult(result), null, 2, null);
                } else {
                    v2 = null;
                }
                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object startInstallation(@NotNull Continuation<? super GatewaySDKInstallation> $completion) {
        if (!($completion instanceof startInstallation.1)) ** GOTO lbl-1000
        var7_2 = $completion;
        if ((var7_2.label & -2147483648) != 0) {
            var7_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ GatewaySDKManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.startInstallation((Continuation<? super GatewaySDKInstallation>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_5 = this;
                $this$startInstallation_u24lambda_u241 = var2_5;
                $i$a$-runCatching-GatewaySDKManager$startInstallation$2 = false;
                $continuation.L$0 = $this$startInstallation_u24lambda_u241;
                $continuation.label = 1;
                v0 = $this$startInstallation_u24lambda_u241.isEnabled((Continuation<? super Boolean>)$continuation);
                ** if (v0 != var8_4) goto lbl23
lbl22:
                // 1 sources

                return var8_4;
lbl23:
                // 1 sources

                ** GOTO lbl31
            }
            case 1: {
                $i$a$-runCatching-GatewaySDKManager$startInstallation$2 = false;
                $this$startInstallation_u24lambda_u241 = (GatewaySDKManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl31:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    throw new UnsupportedOperationException("GatewaySDK is not enabled in the system");
                }
                $continuation.L$0 = $this$startInstallation_u24lambda_u241;
                $continuation.label = 2;
                v1 = $this$startInstallation_u24lambda_u241.solutionsInstallation.startInstallation(GatewaySDKManager.SGWSDK_SOLUTION_ID, "Package Manager for SDK", (Continuation)$continuation);
                ** if (v1 != var8_4) goto lbl38
lbl37:
                // 1 sources

                return var8_4;
lbl38:
                // 1 sources

                ** GOTO lbl46
            }
            case 2: {
                $i$a$-runCatching-GatewaySDKManager$startInstallation$2 = false;
                $this$startInstallation_u24lambda_u241 = (GatewaySDKManager)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl46:
                    // 2 sources

                    installResult = (AddonSolutionsInstallation.RESULT)v1;
                    $this$startInstallation_u24lambda_u241 = Result.constructor-impl((Object)new GatewaySDKInstallation(super.toSDKInstallationResult(installResult), null, 2, null));
                }
                catch (Throwable $i$a$-runCatching-GatewaySDKManager$startInstallation$2) {
                    $this$startInstallation_u24lambda_u241 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-GatewaySDKManager$startInstallation$2));
                }
                var2_5 = $this$startInstallation_u24lambda_u241;
                v2 = Result.exceptionOrNull-impl((Object)var2_5);
                if (v2 == null) {
                    v3 = var2_5;
                } else {
                    ex = v2;
                    $i$a$-getOrElse-GatewaySDKManager$startInstallation$3 = false;
                    v4 = ex.getMessage();
                    if (v4 == null) {
                        v4 = "Unknown Installation Error";
                    }
                    v3 = new GatewaySDKInstallation(GatewaySDKInstallation.InstallationResult.ERROR, v4);
                }
                return v3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/sgwsdk/GatewaySDKManager$Companion;", "", "()V", "SGWSDK_SOLUTION_ID", "", "getSGWSDK_SOLUTION_ID", "()Ljava/lang/String;", "SGWSDK_SOLUTION_NAME", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String getSGWSDK_SOLUTION_ID() {
            return SGWSDK_SOLUTION_ID;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] nArray = new int[ClusterType.values().length];
            try {
                nArray[ClusterType.AWS_EKS.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.CBDEV.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
            nArray = new int[AddonSolutionsInstallation.RESULT.values().length];
            try {
                nArray[AddonSolutionsInstallation.RESULT.RUNNING.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AddonSolutionsInstallation.RESULT.COMPLETE.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AddonSolutionsInstallation.RESULT.TIMEOUT.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$1 = nArray;
        }
    }
}

