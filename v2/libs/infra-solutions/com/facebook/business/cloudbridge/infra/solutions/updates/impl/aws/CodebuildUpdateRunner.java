/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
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
 *  software.amazon.awssdk.services.codebuild.CodeBuildClient
 *  software.amazon.awssdk.services.codebuild.model.EnvironmentVariable
 *  software.amazon.awssdk.services.codebuild.model.ProjectArtifacts
 *  software.amazon.awssdk.services.codebuild.model.StartBuildRequest
 *  software.amazon.awssdk.services.codebuild.model.StartBuildResponse
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.CodeBuildEnvironmentVariables;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.CodebuildUpdateRunner;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import software.amazon.awssdk.services.codebuild.CodeBuildClient;
import software.amazon.awssdk.services.codebuild.model.EnvironmentVariable;
import software.amazon.awssdk.services.codebuild.model.ProjectArtifacts;
import software.amazon.awssdk.services.codebuild.model.StartBuildRequest;
import software.amazon.awssdk.services.codebuild.model.StartBuildResponse;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J.\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082D\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/CodebuildUpdateRunner;", "", "environmentVariables", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/CodeBuildEnvironmentVariables;", "(Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/CodeBuildEnvironmentVariables;)V", "projectName", "", "updateRunnerType", "runUpdate", "", "solution", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "targetVersion", "codebuildProjectName", "codeBuildClient", "Lsoftware/amazon/awssdk/services/codebuild/CodeBuildClient;", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Ljava/lang/String;Ljava/lang/String;Lsoftware/amazon/awssdk/services/codebuild/CodeBuildClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
public final class CodebuildUpdateRunner {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CodeBuildEnvironmentVariables environmentVariables;
    @NotNull
    private final String projectName;
    @NotNull
    private final String updateRunnerType;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public CodebuildUpdateRunner(@NotNull CodeBuildEnvironmentVariables environmentVariables) {
        Intrinsics.checkNotNullParameter((Object)environmentVariables, (String)"environmentVariables");
        this.environmentVariables = environmentVariables;
        this.projectName = "InfraManagement";
        this.updateRunnerType = "Codebuild";
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object runUpdate(@NotNull BuiltinSolution var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull CodeBuildClient var4_4, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof runUpdate.1)) ** GOTO lbl-1000
        var10_6 = $completion;
        if ((var10_6.label & -2147483648) != 0) {
            var10_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CodebuildUpdateRunner this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.runUpdate(null, null, null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                CodebuildUpdateRunner.logger.info((Function0)runUpdate.2.INSTANCE);
                $continuation.L$0 = codebuildProjectName;
                $continuation.L$1 = codeBuildClient;
                $continuation.label = 1;
                v0 = this.environmentVariables.getEnvironmentVariables(var1_1, var2_2, this.updateRunnerType, (Continuation<? super List<EnvironmentVariable>>)$continuation);
                if (v0 == var11_8) {
                    return var11_8;
                }
                ** GOTO lbl25
            }
            case 1: {
                codeBuildClient = (CodeBuildClient)$continuation.L$1;
                codebuildProjectName = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                environmentVariablesOverride = (List)v0;
                startBuildRequest = (StartBuildRequest)StartBuildRequest.builder().projectName(codebuildProjectName).artifactsOverride((ProjectArtifacts)ProjectArtifacts.builder().type("NO_ARTIFACTS").build()).environmentVariablesOverride((Collection)environmentVariablesOverride).build();
                Intrinsics.checkNotNull((Object)startBuildRequest, (String)"null cannot be cast to non-null type software.amazon.awssdk.services.codebuild.model.StartBuildRequest");
                response = codeBuildClient.startBuild(startBuildRequest);
                CodebuildUpdateRunner.logger.info((Function0)new Function0<Object>(codebuildProjectName, response){
                    final /* synthetic */ String $codebuildProjectName;
                    final /* synthetic */ StartBuildResponse $response;
                    {
                        this.$codebuildProjectName = $codebuildProjectName;
                        this.$response = $response;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Started CodeBuild project " + this.$codebuildProjectName + " with build ID " + this.$response.build().id();
                    }
                });
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/CodebuildUpdateRunner$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

