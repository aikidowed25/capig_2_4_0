/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.services.codebuild.model.EnvironmentVariable
 *  software.amazon.awssdk.services.codebuild.model.EnvironmentVariable$Builder
 *  software.amazon.awssdk.services.codebuild.model.EnvironmentVariableType
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws;

import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.UpdateException;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.UpdateVersion;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.VersionResolver;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.CodeBuildEnvironmentVariables;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.services.codebuild.model.EnvironmentVariable;
import software.amazon.awssdk.services.codebuild.model.EnvironmentVariableType;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ,\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\u0013J\b\u0010\u0014\u001a\u00020\u0011H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/CodeBuildEnvironmentVariables;", "", "versionResolver", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/VersionResolver;", "builtinSolutionsManager", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "aHPConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "(Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/VersionResolver;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;)V", "getEnvironmentVariables", "", "Lsoftware/amazon/awssdk/services/codebuild/model/EnvironmentVariable;", "solution", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "targetVersion", "", "updateRunnerType", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTaskId", "Companion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
public final class CodeBuildEnvironmentVariables {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final VersionResolver versionResolver;
    @NotNull
    private final BuiltinSolutionsManager builtinSolutionsManager;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final AHPConfigFeatures aHPConfigFeatures;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public CodeBuildEnvironmentVariables(@NotNull VersionResolver versionResolver, @NotNull BuiltinSolutionsManager builtinSolutionsManager, @NotNull ClusterMetadata clusterMetadata, @NotNull AHPConfigFeatures aHPConfigFeatures) {
        Intrinsics.checkNotNullParameter((Object)versionResolver, (String)"versionResolver");
        Intrinsics.checkNotNullParameter((Object)builtinSolutionsManager, (String)"builtinSolutionsManager");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)aHPConfigFeatures, (String)"aHPConfigFeatures");
        this.versionResolver = versionResolver;
        this.builtinSolutionsManager = builtinSolutionsManager;
        this.clusterMetadata = clusterMetadata;
        this.aHPConfigFeatures = aHPConfigFeatures;
    }

    private final String getTaskId() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String currentDateTime = LocalDateTime.now().format(formatter);
        return "unique-task-id-" + currentDateTime;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final Object getEnvironmentVariables(@NotNull BuiltinSolution var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super List<EnvironmentVariable>> $completion) {
        if (!($completion instanceof getEnvironmentVariables.1)) ** GOTO lbl-1000
        var13_5 = $completion;
        if ((var13_5.label & -2147483648) != 0) {
            var13_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ CodeBuildEnvironmentVariables this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getEnvironmentVariables(null, null, null, (Continuation<? super List<EnvironmentVariable>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = solution;
                $continuation.L$2 = targetVersion;
                $continuation.L$3 = updateRunnerType;
                $continuation.label = 1;
                v0 = this.builtinSolutionsManager.getSolutionCurrentVersion(solution, (Continuation)$continuation);
                if (v0 == var14_7) {
                    return var14_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                updateRunnerType = (String)$continuation.L$3;
                targetVersion = (String)$continuation.L$2;
                solution = (BuiltinSolution)$continuation.L$1;
                this = (CodeBuildEnvironmentVariables)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                baseVersion = (BuiltinSolutionVersion)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = solution;
                $continuation.L$2 = targetVersion;
                $continuation.L$3 = updateRunnerType;
                $continuation.L$4 = baseVersion;
                $continuation.label = 2;
                v1 = VersionResolver.getUpdateVersion$default(this.versionResolver, solution, baseVersion.getVersionNumber(), false, (Continuation)$continuation, 4, null);
                if (v1 == var14_7) {
                    return var14_7;
                }
                ** GOTO lbl47
            }
            case 2: {
                baseVersion = (BuiltinSolutionVersion)$continuation.L$4;
                updateRunnerType = (String)$continuation.L$3;
                targetVersion = (String)$continuation.L$2;
                solution = (BuiltinSolution)$continuation.L$1;
                this = (CodeBuildEnvironmentVariables)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl47:
                // 2 sources

                if ((v2 = (UpdateVersion)CollectionsKt.firstOrNull((List)((List)v1))) == null) {
                    v2 = VersionResolver.Companion.getEMPTY_UPDATE_VERSION();
                }
                updateVersion = v2;
                CodeBuildEnvironmentVariables.logger.info((Function0)new Function0<Object>(solution, baseVersion, updateVersion){
                    final /* synthetic */ BuiltinSolution $solution;
                    final /* synthetic */ BuiltinSolutionVersion $baseVersion;
                    final /* synthetic */ UpdateVersion $updateVersion;
                    {
                        this.$solution = $solution;
                        this.$baseVersion = $baseVersion;
                        this.$updateVersion = $updateVersion;
                        super(0);
                    }

                    public final Object invoke() {
                        return "solution " + this.$solution.getSolutionName() + ": current_version=" + this.$baseVersion + ", update_version=" + this.$updateVersion.getVersion();
                    }
                });
                if (updateVersion.isEmpty()) {
                    throw new UpdateException("No applicable update");
                }
                if (!Intrinsics.areEqual((Object)updateVersion.getVersion(), (Object)targetVersion)) {
                    throw new UpdateException("Update version is not available");
                }
                if (((CharSequence)updateVersion.getLocation()).length() == 0) {
                    throw new UpdateException("Invalid update plan");
                }
                var7_10 = new EnvironmentVariable[6];
                var7_10[0] = EnvironmentVariable.builder().name("SCRIPT_NAME").value(updateVersion.getLocation()).type(EnvironmentVariableType.PLAINTEXT).build();
                var7_10[1] = EnvironmentVariable.builder().name("TASK_ID").value(this.getTaskId()).type(EnvironmentVariableType.PLAINTEXT).build();
                var7_10[2] = EnvironmentVariable.builder().name("CLUSTER_REGION").value(this.clusterMetadata.getClusterRegion()).type(EnvironmentVariableType.PLAINTEXT).build();
                var7_10[3] = EnvironmentVariable.builder().name("CLUSTER_NAME").value(this.clusterMetadata.getClusterName()).type(EnvironmentVariableType.PLAINTEXT).build();
                var7_10[4] = EnvironmentVariable.builder().name("UPDATE_RUNNER_TYPE").value(updateRunnerType).type(EnvironmentVariableType.PLAINTEXT).build();
                var10_11 = EnvironmentVariable.builder().name("IS_SGW_INSTANCE");
                var9_12 = 5;
                var8_13 /* !! */  = var7_10;
                $continuation.L$0 = var7_10;
                $continuation.L$1 = var8_13 /* !! */ ;
                $continuation.L$2 = var10_11;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.I$0 = var9_12;
                $continuation.label = 3;
                v3 = this.aHPConfigFeatures.isSignalsGatewayPlatform((Continuation)$continuation);
                if (v3 == var14_7) {
                    return var14_7;
                }
                ** GOTO lbl84
            }
            case 3: {
                var9_12 = $continuation.I$0;
                var10_11 = (EnvironmentVariable.Builder)$continuation.L$2;
                var8_13 /* !! */  = (EnvironmentVariable[])$continuation.L$1;
                var7_10 = (EnvironmentVariable[])$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl84:
                // 2 sources

                var11_14 = v3;
                var8_13 /* !! */ [var9_12] = var10_11.value(String.valueOf((Boolean)var11_14)).type(EnvironmentVariableType.PLAINTEXT).build();
                return CollectionsKt.listOf((Object[])var7_10);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/CodeBuildEnvironmentVariables$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

