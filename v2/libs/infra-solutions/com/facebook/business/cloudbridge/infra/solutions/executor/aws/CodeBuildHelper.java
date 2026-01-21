/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.fasterxml.jackson.module.kotlin.ExtensionsKt
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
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
 *  software.amazon.awssdk.services.codebuild.model.EnvironmentVariable
 *  software.amazon.awssdk.services.codebuild.model.EnvironmentVariable$Builder
 *  software.amazon.awssdk.services.codebuild.model.EnvironmentVariableType
 *  software.amazon.awssdk.services.codebuild.model.Project
 */
package com.facebook.business.cloudbridge.infra.solutions.executor.aws;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.executor.aws.CodeBuildHelper;
import com.fasterxml.jackson.module.kotlin.ExtensionsKt;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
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
import software.amazon.awssdk.services.codebuild.model.EnvironmentVariable;
import software.amazon.awssdk.services.codebuild.model.EnvironmentVariableType;
import software.amazon.awssdk.services.codebuild.model.Project;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\"\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J \u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bJL\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\b2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00152\u0006\u0010\u0016\u001a\u00020\b2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/executor/aws/CodeBuildHelper;", "", "()V", "logger", "Lmu/KLogger;", "findCodeBuildProjectByStackName", "Lsoftware/amazon/awssdk/services/codebuild/model/Project;", "stackName", "", "cloudFormationClient", "Lsoftware/amazon/awssdk/services/cloudformation/CloudFormationClient;", "codeBuildClient", "Lsoftware/amazon/awssdk/services/codebuild/CodeBuildClient;", "getCodeBuildProject", "getEnvironmentVariables", "", "Lsoftware/amazon/awssdk/services/codebuild/model/EnvironmentVariable;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "scriptUrl", "scriptParams", "", "taskId", "customAttributes", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCodebuildHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CodebuildHelper.kt\ncom/facebook/business/cloudbridge/infra/solutions/executor/aws/CodeBuildHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,164:1\n295#2,2:165\n216#3,2:167\n*S KotlinDebug\n*F\n+ 1 CodebuildHelper.kt\ncom/facebook/business/cloudbridge/infra/solutions/executor/aws/CodeBuildHelper\n*L\n57#1:165,2\n151#1:167,2\n*E\n"})
public final class CodeBuildHelper {
    @NotNull
    public static final CodeBuildHelper INSTANCE = new CodeBuildHelper();
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);

    private CodeBuildHelper() {
    }

    @Nullable
    public final Project getCodeBuildProject(@NotNull CloudFormationClient cloudFormationClient2, @NotNull CodeBuildClient codeBuildClient2, @NotNull String stackName) {
        Intrinsics.checkNotNullParameter((Object)cloudFormationClient2, (String)"cloudFormationClient");
        Intrinsics.checkNotNullParameter((Object)codeBuildClient2, (String)"codeBuildClient");
        Intrinsics.checkNotNullParameter((Object)stackName, (String)"stackName");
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

    @NotNull
    public final List<EnvironmentVariable> getEnvironmentVariables(@NotNull ClusterMetadata clusterMetadata, @NotNull String scriptUrl, @NotNull Map<String, String> scriptParams, @NotNull String taskId, @NotNull Map<String, ? extends Object> customAttributes) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)scriptUrl, (String)"scriptUrl");
        Intrinsics.checkNotNullParameter(scriptParams, (String)"scriptParams");
        Intrinsics.checkNotNullParameter((Object)taskId, (String)"taskId");
        Intrinsics.checkNotNullParameter(customAttributes, (String)"customAttributes");
        Object[] objectArray = new EnvironmentVariable[7];
        Intrinsics.checkNotNullExpressionValue((Object)EnvironmentVariable.builder().name("UPDATE_RUNNER_TYPE").value("Codebuild").type(EnvironmentVariableType.PLAINTEXT).build(), (String)"build(...)");
        Intrinsics.checkNotNullExpressionValue((Object)EnvironmentVariable.builder().name("TASK_ID").value(taskId).type(EnvironmentVariableType.PLAINTEXT).build(), (String)"build(...)");
        Intrinsics.checkNotNullExpressionValue((Object)EnvironmentVariable.builder().name("CLUSTER_REGION").value(clusterMetadata.getClusterRegion()).type(EnvironmentVariableType.PLAINTEXT).build(), (String)"build(...)");
        Intrinsics.checkNotNullExpressionValue((Object)EnvironmentVariable.builder().name("CLUSTER_NAME").value(clusterMetadata.getClusterName()).type(EnvironmentVariableType.PLAINTEXT).build(), (String)"build(...)");
        Intrinsics.checkNotNullExpressionValue((Object)EnvironmentVariable.builder().name("BUILD_TYPE").value(clusterMetadata.getBuildType().getValue()).type(EnvironmentVariableType.PLAINTEXT).build(), (String)"build(...)");
        Intrinsics.checkNotNullExpressionValue((Object)EnvironmentVariable.builder().name("INSTANCE_ID").value(clusterMetadata.getInstanceId()).type(EnvironmentVariableType.PLAINTEXT).build(), (String)"build(...)");
        Intrinsics.checkNotNullExpressionValue((Object)EnvironmentVariable.builder().name("SCRIPT_NAME").value(scriptUrl).type(EnvironmentVariableType.PLAINTEXT).build(), (String)"build(...)");
        List environmentVariables = CollectionsKt.mutableListOf((Object[])objectArray);
        if (!scriptParams.isEmpty()) {
            String scriptParamsJson = ExtensionsKt.jacksonObjectMapper().writeValueAsString(scriptParams);
            Object object = EnvironmentVariable.builder().name("SCRIPT_PARAMS").value(scriptParamsJson).type(EnvironmentVariableType.PLAINTEXT).build();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
            environmentVariables.add(object);
        }
        Map<String, ? extends Object> $this$forEach$iv = customAttributes;
        boolean $i$f$forEach = false;
        Iterator<Map.Entry<String, ? extends Object>> iterator = $this$forEach$iv.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, ? extends Object> element$iv;
            Map.Entry<String, ? extends Object> entry = element$iv = iterator.next();
            boolean bl = false;
            String key = entry.getKey();
            Object value = entry.getValue();
            EnvironmentVariable.Builder builder = EnvironmentVariable.builder();
            String string = key.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toUpperCase(...)");
            Object object = builder.name(string).value(value.toString()).type(EnvironmentVariableType.PLAINTEXT).build();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
            environmentVariables.add(object);
        }
        return environmentVariables;
    }
}

