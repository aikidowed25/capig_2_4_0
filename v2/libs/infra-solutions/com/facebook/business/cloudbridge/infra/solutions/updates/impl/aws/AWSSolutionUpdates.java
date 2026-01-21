/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  com.facebook.business.cloudbridge.infra.solutions.SolutionsList
 *  com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates$Result
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.regions.Region
 *  software.amazon.awssdk.services.cloudformation.CloudFormationClient
 *  software.amazon.awssdk.services.cloudformation.CloudFormationClientBuilder
 *  software.amazon.awssdk.services.codebuild.CodeBuildClient
 *  software.amazon.awssdk.services.codebuild.CodeBuildClientBuilder
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.SolutionsList;
import com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.SolutionUpdatesBase;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.AWSSolutionUpdates;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.CodebuildUpdateRunner;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.LongRunningJobUpdateRunner;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.UpdateHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.cloudformation.CloudFormationClient;
import software.amazon.awssdk.services.cloudformation.CloudFormationClientBuilder;
import software.amazon.awssdk.services.codebuild.CodeBuildClient;
import software.amazon.awssdk.services.codebuild.CodeBuildClientBuilder;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 #2\u00020\u0001:\u0001#BG\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0002\u0010\u0012J&\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020!H\u0096@\u00a2\u0006\u0002\u0010\"R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/AWSSolutionUpdates;", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/SolutionUpdatesBase;", "solutionVersionsResolver", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionsResolver;", "builtinSolutionsManager", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;", "automaticUpdateManager", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/AutomaticUpdateManager;", "solutionsList", "Lcom/facebook/business/cloudbridge/infra/solutions/SolutionsList;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "codebuildUpdateRunner", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/CodebuildUpdateRunner;", "longRunningJobUpdateRunner", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/LongRunningJobUpdateRunner;", "updateHelper", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/UpdateHelper;", "(Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionsResolver;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;Lcom/facebook/business/cloudbridge/infra/solutions/updates/AutomaticUpdateManager;Lcom/facebook/business/cloudbridge/infra/solutions/SolutionsList;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/CodebuildUpdateRunner;Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/LongRunningJobUpdateRunner;Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/UpdateHelper;)V", "cloudFormationClient", "Lsoftware/amazon/awssdk/services/cloudformation/CloudFormationClient;", "codeBuildClient", "Lsoftware/amazon/awssdk/services/codebuild/CodeBuildClient;", "region", "Lsoftware/amazon/awssdk/regions/Region;", "regionName", "", "runUpdate", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionUpdates$Result;", "solution", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "versionNumber", "isAutomaticUpdate", "", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAWSSolutionUpdates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AWSSolutionUpdates.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/AWSSolutionUpdates\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n1#2:73\n*E\n"})
public final class AWSSolutionUpdates
extends SolutionUpdatesBase {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CodebuildUpdateRunner codebuildUpdateRunner;
    @NotNull
    private final LongRunningJobUpdateRunner longRunningJobUpdateRunner;
    @NotNull
    private final UpdateHelper updateHelper;
    @NotNull
    private final String regionName;
    @NotNull
    private final Region region;
    @NotNull
    private final CloudFormationClient cloudFormationClient;
    @NotNull
    private final CodeBuildClient codeBuildClient;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public AWSSolutionUpdates(@NotNull SolutionVersionsResolver solutionVersionsResolver, @NotNull BuiltinSolutionsManager builtinSolutionsManager, @NotNull AutomaticUpdateManager automaticUpdateManager, @NotNull SolutionsList solutionsList, @NotNull ClusterMetadata clusterMetadata, @NotNull CodebuildUpdateRunner codebuildUpdateRunner, @NotNull LongRunningJobUpdateRunner longRunningJobUpdateRunner, @NotNull UpdateHelper updateHelper) {
        Intrinsics.checkNotNullParameter((Object)solutionVersionsResolver, (String)"solutionVersionsResolver");
        Intrinsics.checkNotNullParameter((Object)builtinSolutionsManager, (String)"builtinSolutionsManager");
        Intrinsics.checkNotNullParameter((Object)automaticUpdateManager, (String)"automaticUpdateManager");
        Intrinsics.checkNotNullParameter((Object)solutionsList, (String)"solutionsList");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)codebuildUpdateRunner, (String)"codebuildUpdateRunner");
        Intrinsics.checkNotNullParameter((Object)longRunningJobUpdateRunner, (String)"longRunningJobUpdateRunner");
        Intrinsics.checkNotNullParameter((Object)updateHelper, (String)"updateHelper");
        super(solutionVersionsResolver, builtinSolutionsManager, automaticUpdateManager, solutionsList);
        this.codebuildUpdateRunner = codebuildUpdateRunner;
        this.longRunningJobUpdateRunner = longRunningJobUpdateRunner;
        this.updateHelper = updateHelper;
        this.regionName = clusterMetadata.getClusterRegion();
        Region region = Region.of((String)this.regionName);
        Intrinsics.checkNotNullExpressionValue((Object)region, (String)"of(...)");
        this.region = region;
        Object object = ((CloudFormationClientBuilder)CloudFormationClient.builder().region(this.region)).build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        this.cloudFormationClient = (CloudFormationClient)object;
        Object object2 = ((CodeBuildClientBuilder)CodeBuildClient.builder().region(this.region)).build();
        Intrinsics.checkNotNullExpressionValue((Object)object2, (String)"build(...)");
        this.codeBuildClient = (CodeBuildClient)object2;
    }

    /*
     * Exception decompiling
     */
    @Override
    @Nullable
    public Object runUpdate(@NotNull BuiltinSolution var1_1, @NotNull String var2_2, boolean var3_3, @NotNull Continuation<? super SolutionUpdates.Result> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [5[CASE], 3[SWITCH]], but top level block is 1[TRYBLOCK]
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

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/AWSSolutionUpdates$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

