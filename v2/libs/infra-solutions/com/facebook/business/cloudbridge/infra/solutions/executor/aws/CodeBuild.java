/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.regions.Region
 *  software.amazon.awssdk.services.cloudformation.CloudFormationClient
 *  software.amazon.awssdk.services.cloudformation.CloudFormationClientBuilder
 *  software.amazon.awssdk.services.codebuild.CodeBuildClient
 *  software.amazon.awssdk.services.codebuild.CodeBuildClientBuilder
 *  software.amazon.awssdk.services.codebuild.model.BatchGetBuildsRequest
 *  software.amazon.awssdk.services.codebuild.model.Build
 *  software.amazon.awssdk.services.codebuild.model.EnvironmentVariable
 *  software.amazon.awssdk.services.codebuild.model.Project
 *  software.amazon.awssdk.services.codebuild.model.ProjectArtifacts
 *  software.amazon.awssdk.services.codebuild.model.StartBuildRequest
 *  software.amazon.awssdk.services.codebuild.model.StartBuildResponse
 *  software.amazon.awssdk.services.codebuild.model.StatusType
 */
package com.facebook.business.cloudbridge.infra.solutions.executor.aws;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.executor.aws.CodeBuild;
import com.facebook.business.cloudbridge.infra.solutions.executor.aws.CodeBuildHelper;
import java.time.Duration;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.cloudformation.CloudFormationClient;
import software.amazon.awssdk.services.cloudformation.CloudFormationClientBuilder;
import software.amazon.awssdk.services.codebuild.CodeBuildClient;
import software.amazon.awssdk.services.codebuild.CodeBuildClientBuilder;
import software.amazon.awssdk.services.codebuild.model.BatchGetBuildsRequest;
import software.amazon.awssdk.services.codebuild.model.Build;
import software.amazon.awssdk.services.codebuild.model.EnvironmentVariable;
import software.amazon.awssdk.services.codebuild.model.Project;
import software.amazon.awssdk.services.codebuild.model.ProjectArtifacts;
import software.amazon.awssdk.services.codebuild.model.StartBuildRequest;
import software.amazon.awssdk.services.codebuild.model.StartBuildResponse;
import software.amazon.awssdk.services.codebuild.model.StatusType;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 #2\u00020\u0001:\u0001#B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0014\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u0016J\u0006\u0010\u001d\u001a\u00020\u001eJ\u001e\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010 \u001a\u00020!H\u0086@\u00a2\u0006\u0002\u0010\"R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006$"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/executor/aws/CodeBuild;", "", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "cloudFormationClient", "Lsoftware/amazon/awssdk/services/cloudformation/CloudFormationClient;", "getCloudFormationClient", "()Lsoftware/amazon/awssdk/services/cloudformation/CloudFormationClient;", "cloudFormationClient$delegate", "Lkotlin/Lazy;", "codeBuildClient", "Lsoftware/amazon/awssdk/services/codebuild/CodeBuildClient;", "getCodeBuildClient", "()Lsoftware/amazon/awssdk/services/codebuild/CodeBuildClient;", "codeBuildClient$delegate", "codeBuildProject", "Lsoftware/amazon/awssdk/services/codebuild/model/Project;", "getCodeBuildProject", "()Lsoftware/amazon/awssdk/services/codebuild/model/Project;", "codeBuildProject$delegate", "build", "", "environmentVariables", "", "Lsoftware/amazon/awssdk/services/codebuild/model/EnvironmentVariable;", "getBuildStatus", "Lsoftware/amazon/awssdk/services/codebuild/model/StatusType;", "buildId", "hasCodeBuildProject", "", "waitBuildComplete", "timeoutDuration", "Ljava/time/Duration;", "(Ljava/lang/String;Ljava/time/Duration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
public final class CodeBuild {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final Lazy cloudFormationClient$delegate;
    @NotNull
    private final Lazy codeBuildClient$delegate;
    @NotNull
    private final Lazy codeBuildProject$delegate;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    public CodeBuild(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.clusterMetadata = clusterMetadata;
        this.cloudFormationClient$delegate = LazyKt.lazy((Function0)((Function0)new Function0<CloudFormationClient>(this){
            final /* synthetic */ CodeBuild this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            public final CloudFormationClient invoke() {
                return (CloudFormationClient)((CloudFormationClientBuilder)CloudFormationClient.builder().region(Region.of((String)CodeBuild.access$getClusterMetadata$p(this.this$0).getClusterRegion()))).build();
            }
        }));
        this.codeBuildClient$delegate = LazyKt.lazy((Function0)((Function0)new Function0<CodeBuildClient>(this){
            final /* synthetic */ CodeBuild this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            public final CodeBuildClient invoke() {
                return (CodeBuildClient)((CodeBuildClientBuilder)CodeBuildClient.builder().region(Region.of((String)CodeBuild.access$getClusterMetadata$p(this.this$0).getClusterRegion()))).build();
            }
        }));
        this.codeBuildProject$delegate = LazyKt.lazy((Function0)((Function0)new Function0<Project>(this){
            final /* synthetic */ CodeBuild this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            public final Project invoke() {
                return CodeBuildHelper.INSTANCE.getCodeBuildProject(CodeBuild.access$getCloudFormationClient(this.this$0), CodeBuild.access$getCodeBuildClient(this.this$0), CodeBuild.access$getClusterMetadata$p(this.this$0).getMainStackName());
            }
        }));
    }

    private final CloudFormationClient getCloudFormationClient() {
        Lazy lazy = this.cloudFormationClient$delegate;
        Object object = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"getValue(...)");
        return (CloudFormationClient)object;
    }

    private final CodeBuildClient getCodeBuildClient() {
        Lazy lazy = this.codeBuildClient$delegate;
        Object object = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"getValue(...)");
        return (CodeBuildClient)object;
    }

    private final Project getCodeBuildProject() {
        Lazy lazy = this.codeBuildProject$delegate;
        return (Project)lazy.getValue();
    }

    public final boolean hasCodeBuildProject() {
        return this.getCodeBuildProject() != null;
    }

    @NotNull
    public final String build(@NotNull List<EnvironmentVariable> environmentVariables) {
        Object $this$build_u24lambda_u240;
        Intrinsics.checkNotNullParameter(environmentVariables, (String)"environmentVariables");
        Object object = this;
        try {
            $this$build_u24lambda_u240 = object;
            boolean bl = false;
            logger.info((Function0)build.1.1.INSTANCE);
            if (super.getCodeBuildProject() == null) {
                throw new Exception("No code build project available");
            }
            Project project = super.getCodeBuildProject();
            Intrinsics.checkNotNull((Object)project);
            String projectName = project.name();
            StartBuildRequest startBuildRequest = (StartBuildRequest)StartBuildRequest.builder().projectName(projectName).artifactsOverride((ProjectArtifacts)ProjectArtifacts.builder().type("NO_ARTIFACTS").build()).environmentVariablesOverride((Collection)environmentVariables).build();
            StartBuildResponse response = super.getCodeBuildClient().startBuild(startBuildRequest);
            String buildId = response.build().id();
            CharSequence charSequence = buildId;
            if (charSequence == null || charSequence.length() == 0) {
                throw new Exception("Build ID is missing in project " + projectName);
            }
            logger.info((Function0)new Function0<Object>(projectName, buildId){
                final /* synthetic */ String $projectName;
                final /* synthetic */ String $buildId;
                {
                    this.$projectName = $projectName;
                    this.$buildId = $buildId;
                    super(0);
                }

                public final Object invoke() {
                    return "Started CodeBuild build in project " + this.$projectName + " with build ID " + this.$buildId;
                }
            });
            Intrinsics.checkNotNull((Object)buildId);
            $this$build_u24lambda_u240 = Result.constructor-impl((Object)buildId);
        }
        catch (Throwable bl) {
            $this$build_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object = $this$build_u24lambda_u240;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object);
        if (throwable != null) {
            Throwable ex = throwable;
            boolean bl = false;
            logger.error(ex, (Function0)new Function0<Object>(ex){
                final /* synthetic */ Throwable $ex;
                {
                    this.$ex = $ex;
                    super(0);
                }

                public final Object invoke() {
                    return "Failed to start CodeBuild build: " + this.$ex.getMessage();
                }
            });
            throw new Exception("Failed to start build: " + ex.getMessage(), ex);
        }
        return (String)object;
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public final Object waitBuildComplete(@NotNull String var1_1, @NotNull Duration var2_2, @NotNull Continuation<? super StatusType> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 8[CASE]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Nullable
    public final StatusType getBuildStatus(@NotNull String buildId) {
        Object object;
        Object $this$getBuildStatus_u24lambda_u244;
        Intrinsics.checkNotNullParameter((Object)buildId, (String)"buildId");
        Object object2 = this;
        try {
            $this$getBuildStatus_u24lambda_u244 = object2;
            boolean bl = false;
            logger.info((Function0)getBuildStatus.1.1.INSTANCE);
            if (super.getCodeBuildProject() == null) {
                throw new Exception("No code build project available");
            }
            String[] stringArray = new String[]{buildId};
            List list = super.getCodeBuildClient().batchGetBuilds((BatchGetBuildsRequest)BatchGetBuildsRequest.builder().ids(stringArray).build()).builds();
            Intrinsics.checkNotNullExpressionValue((Object)list, (String)"builds(...)");
            Build build2 = (Build)CollectionsKt.firstOrNull((List)list);
            $this$getBuildStatus_u24lambda_u244 = Result.constructor-impl((Object)(build2 != null ? build2.buildStatus() : null));
        }
        catch (Throwable bl) {
            $this$getBuildStatus_u24lambda_u244 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object2 = $this$getBuildStatus_u24lambda_u244;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
        if (throwable == null) {
            object = object2;
        } else {
            Throwable e = throwable;
            boolean bl = false;
            logger.error(e, (Function0)new Function0<Object>(buildId){
                final /* synthetic */ String $buildId;
                {
                    this.$buildId = $buildId;
                    super(0);
                }

                public final Object invoke() {
                    return "Error occurred while fetching build with ID " + this.$buildId;
                }
            });
            object = null;
        }
        return (StatusType)object;
    }

    public static final /* synthetic */ ClusterMetadata access$getClusterMetadata$p(CodeBuild $this) {
        return $this.clusterMetadata;
    }

    public static final /* synthetic */ CloudFormationClient access$getCloudFormationClient(CodeBuild $this) {
        return $this.getCloudFormationClient();
    }

    public static final /* synthetic */ CodeBuildClient access$getCodeBuildClient(CodeBuild $this) {
        return $this.getCodeBuildClient();
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/executor/aws/CodeBuild$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[StatusType.values().length];
            try {
                nArray[StatusType.SUCCEEDED.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[StatusType.IN_PROGRESS.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

