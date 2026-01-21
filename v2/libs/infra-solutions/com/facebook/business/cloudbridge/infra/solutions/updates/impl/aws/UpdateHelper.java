/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.services.cloudformation.CloudFormationClient
 *  software.amazon.awssdk.services.cloudformation.model.DescribeStackResourcesRequest
 *  software.amazon.awssdk.services.cloudformation.model.DescribeStackResourcesResponse
 *  software.amazon.awssdk.services.cloudformation.model.StackResource
 *  software.amazon.awssdk.services.codebuild.CodeBuildClient
 *  software.amazon.awssdk.services.codebuild.model.BatchGetProjectsRequest
 *  software.amazon.awssdk.services.codebuild.model.BatchGetProjectsResponse
 *  software.amazon.awssdk.services.codebuild.model.Project
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.UpdateHelper;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.services.cloudformation.CloudFormationClient;
import software.amazon.awssdk.services.cloudformation.model.DescribeStackResourcesRequest;
import software.amazon.awssdk.services.cloudformation.model.DescribeStackResourcesResponse;
import software.amazon.awssdk.services.cloudformation.model.StackResource;
import software.amazon.awssdk.services.codebuild.CodeBuildClient;
import software.amazon.awssdk.services.codebuild.model.BatchGetProjectsRequest;
import software.amazon.awssdk.services.codebuild.model.BatchGetProjectsResponse;
import software.amazon.awssdk.services.codebuild.model.Project;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/UpdateHelper;", "", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "findCodeBuildProjectByStackName", "Lsoftware/amazon/awssdk/services/codebuild/model/Project;", "stackName", "", "cloudFormationClient", "Lsoftware/amazon/awssdk/services/cloudformation/CloudFormationClient;", "codeBuildClient", "Lsoftware/amazon/awssdk/services/codebuild/CodeBuildClient;", "getCodeBuildProject", "Companion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
@SourceDebugExtension(value={"SMAP\nUpdateHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdateHelper.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/UpdateHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,54:1\n295#2,2:55\n*S KotlinDebug\n*F\n+ 1 UpdateHelper.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/UpdateHelper\n*L\n40#1:55,2\n*E\n"})
public final class UpdateHelper {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public UpdateHelper(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.clusterMetadata = clusterMetadata;
    }

    @Nullable
    public final Project getCodeBuildProject(@NotNull CloudFormationClient cloudFormationClient2, @NotNull CodeBuildClient codeBuildClient2) {
        Intrinsics.checkNotNullParameter((Object)cloudFormationClient2, (String)"cloudFormationClient");
        Intrinsics.checkNotNullParameter((Object)codeBuildClient2, (String)"codeBuildClient");
        String stackName = this.clusterMetadata.getMainStackName();
        logger.info("Retrieving CodeBuild project for stack: " + stackName);
        return this.findCodeBuildProjectByStackName(stackName, cloudFormationClient2, codeBuildClient2);
    }

    /*
     * WARNING - void declaration
     */
    private final Project findCodeBuildProjectByStackName(String stackName, CloudFormationClient cloudFormationClient2, CodeBuildClient codeBuildClient2) {
        Object var4_4;
        try {
            String codeBuildProjectId;
            Object v1;
            block4: {
                void $this$firstOrNull$iv;
                DescribeStackResourcesResponse response = cloudFormationClient2.describeStackResources((DescribeStackResourcesRequest)DescribeStackResourcesRequest.builder().stackName(stackName).build());
                List list = response.stackResources();
                Intrinsics.checkNotNullExpressionValue((Object)list, (String)"stackResources(...)");
                Iterable iterable = list;
                boolean $i$f$firstOrNull = false;
                for (Object element$iv : $this$firstOrNull$iv) {
                    StackResource it = (StackResource)element$iv;
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)it.resourceType(), (Object)"AWS::CodeBuild::Project")) continue;
                    v1 = element$iv;
                    break block4;
                }
                v1 = null;
            }
            StackResource stackResource = v1;
            String string = codeBuildProjectId = stackResource != null ? stackResource.physicalResourceId() : null;
            if (codeBuildProjectId != null) {
                String it = codeBuildProjectId;
                boolean bl = false;
                String[] stringArray = new String[]{it};
                BatchGetProjectsResponse projectsResponse = codeBuildClient2.batchGetProjects((BatchGetProjectsRequest)BatchGetProjectsRequest.builder().names(stringArray).build());
                List list = projectsResponse.projects();
                Intrinsics.checkNotNullExpressionValue((Object)list, (String)"projects(...)");
                return (Project)CollectionsKt.firstOrNull((List)list);
            }
            var4_4 = null;
        }
        catch (Exception e) {
            logger.error("Error retrieving CodeBuild project for stack: " + stackName, (Throwable)e);
            var4_4 = null;
        }
        return var4_4;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/UpdateHelper$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

