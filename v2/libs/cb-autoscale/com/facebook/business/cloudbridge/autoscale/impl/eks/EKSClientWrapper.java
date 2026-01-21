/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.ClusterAutoscaleService
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.DelayKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.services.autoscaling.AutoScalingClient
 *  software.amazon.awssdk.services.autoscaling.model.AutoScalingGroup
 *  software.amazon.awssdk.services.autoscaling.model.AutoScalingRequest
 *  software.amazon.awssdk.services.autoscaling.model.DescribeAutoScalingGroupsRequest
 *  software.amazon.awssdk.services.autoscaling.model.DescribeAutoScalingGroupsResponse
 *  software.amazon.awssdk.services.autoscaling.model.Instance
 *  software.amazon.awssdk.services.autoscaling.model.SetInstanceProtectionRequest
 *  software.amazon.awssdk.services.eks.EksClient
 *  software.amazon.awssdk.services.eks.model.AutoScalingGroup
 *  software.amazon.awssdk.services.eks.model.DescribeNodegroupRequest
 *  software.amazon.awssdk.services.eks.model.DescribeNodegroupResponse
 *  software.amazon.awssdk.services.eks.model.DescribeUpdateRequest
 *  software.amazon.awssdk.services.eks.model.ListNodegroupsRequest
 *  software.amazon.awssdk.services.eks.model.ListNodegroupsResponse
 *  software.amazon.awssdk.services.eks.model.Nodegroup
 *  software.amazon.awssdk.services.eks.model.NodegroupScalingConfig
 *  software.amazon.awssdk.services.eks.model.UpdateNodegroupConfigRequest
 *  software.amazon.awssdk.services.eks.model.UpdateNodegroupConfigResponse
 */
package com.facebook.business.cloudbridge.autoscale.impl.eks;

import com.facebook.business.cloudbridge.autoscale.ClusterAutoscaleService;
import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSClientWrapper;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.services.autoscaling.AutoScalingClient;
import software.amazon.awssdk.services.autoscaling.model.AutoScalingRequest;
import software.amazon.awssdk.services.autoscaling.model.DescribeAutoScalingGroupsRequest;
import software.amazon.awssdk.services.autoscaling.model.DescribeAutoScalingGroupsResponse;
import software.amazon.awssdk.services.autoscaling.model.Instance;
import software.amazon.awssdk.services.autoscaling.model.SetInstanceProtectionRequest;
import software.amazon.awssdk.services.eks.EksClient;
import software.amazon.awssdk.services.eks.model.AutoScalingGroup;
import software.amazon.awssdk.services.eks.model.DescribeNodegroupRequest;
import software.amazon.awssdk.services.eks.model.DescribeNodegroupResponse;
import software.amazon.awssdk.services.eks.model.DescribeUpdateRequest;
import software.amazon.awssdk.services.eks.model.ListNodegroupsRequest;
import software.amazon.awssdk.services.eks.model.ListNodegroupsResponse;
import software.amazon.awssdk.services.eks.model.Nodegroup;
import software.amazon.awssdk.services.eks.model.NodegroupScalingConfig;
import software.amazon.awssdk.services.eks.model.UpdateNodegroupConfigRequest;
import software.amazon.awssdk.services.eks.model.UpdateNodegroupConfigResponse;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 +2\u00020\u0001:\u0002+,B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\fH\u0002J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000eH\u0082@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u0013J\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\fH\u0082@\u00a2\u0006\u0002\u0010\u0013J \u0010\u001d\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u0013J\u0018\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\fH\u0002J\u0016\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\fH\u0082@\u00a2\u0006\u0002\u0010\u0013J&\u0010 \u001a\u00020!2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\fH\u0082@\u00a2\u0006\u0002\u0010$J\u0018\u0010%\u001a\u00020&2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u0019H\u0002J\u001e\u0010(\u001a\u00020!2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010'\u001a\u00020\u0019H\u0086@\u00a2\u0006\u0002\u0010)J\u0016\u0010*\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006-"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSClientWrapper;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "eksClient", "Lsoftware/amazon/awssdk/services/eks/EksClient;", "autoscalingClient", "Lsoftware/amazon/awssdk/services/autoscaling/AutoScalingClient;", "clusterAutoscaleService", "Lcom/facebook/business/cloudbridge/autoscale/ClusterAutoscaleService;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lsoftware/amazon/awssdk/services/eks/EksClient;Lsoftware/amazon/awssdk/services/autoscaling/AutoScalingClient;Lcom/facebook/business/cloudbridge/autoscale/ClusterAutoscaleService;)V", "getASGName", "", "nodeGroup", "Lsoftware/amazon/awssdk/services/eks/model/Nodegroup;", "(Lsoftware/amazon/awssdk/services/eks/model/Nodegroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentInstances", "", "clusterName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInstances", "", "Lsoftware/amazon/awssdk/services/autoscaling/model/Instance;", "autoscalingGroupName", "getInstancesCount", "", "nodegroup", "getMinAndMaxInstanceLimits", "getNodegroup", "getNodegroupList", "getNodegroupNames", "getScaleInProtectedInstancesCount", "getUpdateStatus", "", "nodegroupName", "updateId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateASG", "Lsoftware/amazon/awssdk/services/eks/model/UpdateNodegroupConfigResponse;", "maximumInstances", "updateMinAndMaxInstancesInASG", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateScaleInProtection", "Companion", "UpdateStatusParameters", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
@SourceDebugExtension(value={"SMAP\nEKSClientWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EKSClientWrapper.kt\ncom/facebook/business/cloudbridge/autoscale/impl/eks/EKSClientWrapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,250:1\n1#2:251\n1557#3:252\n1628#3,3:253\n1557#3:256\n1628#3,3:257\n1557#3:260\n1628#3,3:261\n1863#3,2:264\n*S KotlinDebug\n*F\n+ 1 EKSClientWrapper.kt\ncom/facebook/business/cloudbridge/autoscale/impl/eks/EKSClientWrapper\n*L\n57#1:252\n57#1:253,3\n103#1:256\n103#1:257,3\n121#1:260\n121#1:261,3\n128#1:264,2\n*E\n"})
public final class EKSClientWrapper {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final EksClient eksClient;
    @NotNull
    private final AutoScalingClient autoscalingClient;
    @NotNull
    private final ClusterAutoscaleService clusterAutoscaleService;
    public static final long UPDATE_ASG_TOTAL_WAIT_TIME = 60000L;
    public static final long UPDATE_ASG_WAIT_TIME_INTERVAL = 100L;
    private static final int MAXIMUM_INSTANCES_FOR_CAPIG = 3;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public EKSClientWrapper(@NotNull CloudBridgeScopes scopes, @NotNull EksClient eksClient, @NotNull AutoScalingClient autoscalingClient, @NotNull ClusterAutoscaleService clusterAutoscaleService) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)eksClient, (String)"eksClient");
        Intrinsics.checkNotNullParameter((Object)autoscalingClient, (String)"autoscalingClient");
        Intrinsics.checkNotNullParameter((Object)clusterAutoscaleService, (String)"clusterAutoscaleService");
        this.scopes = scopes;
        this.eksClient = eksClient;
        this.autoscalingClient = autoscalingClient;
        this.clusterAutoscaleService = clusterAutoscaleService;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getMinAndMaxInstanceLimits(@NotNull String var1_1, @NotNull Continuation<? super int[]> $completion) {
        if (!($completion instanceof getMinAndMaxInstanceLimits.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ EKSClientWrapper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getMinAndMaxInstanceLimits(null, (Continuation<? super int[]>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.getNodegroup((String)clusterName, (Continuation<? super Nodegroup>)$continuation);
                if (v0 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                if ((v1 = (nodeGroup = (Nodegroup)v0)) == null || (v1 = v1.scalingConfig()) == null) {
                    throw new NoSuchElementException("Minimum or maximum instances could not be found");
                }
                it = v1;
                $i$a$-let-EKSClientWrapper$getMinAndMaxInstanceLimits$2 = false;
                var6_9 = new int[2];
                v2 = it.minSize();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"minSize(...)");
                var6_9[0] = ((Number)v2).intValue();
                v3 = it.maxSize();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"maxSize(...)");
                var6_9[1] = ((Number)v3).intValue();
                return var6_9;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public final Object updateScaleInProtection(@NotNull String autoscalingGroupName, @NotNull Continuation<? super Integer> $completion) {
        void $this$mapTo$iv$iv;
        List<Instance> instances = this.getInstances(autoscalingGroupName);
        Iterable $this$map$iv = instances;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            Instance instance = (Instance)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(it.instanceId());
        }
        List instancesAsListOfString = (List)destination$iv$iv;
        AutoScalingRequest autoScalingRequest = SetInstanceProtectionRequest.builder().instanceIds((Collection)instancesAsListOfString).autoScalingGroupName(autoscalingGroupName).protectedFromScaleIn(Boxing.boxBoolean((boolean)true)).build();
        Intrinsics.checkNotNullExpressionValue((Object)autoScalingRequest, (String)"build(...)");
        SetInstanceProtectionRequest setInstanceProtectionRequest = (SetInstanceProtectionRequest)autoScalingRequest;
        this.autoscalingClient.setInstanceProtection(setInstanceProtectionRequest);
        return this.getScaleInProtectedInstancesCount(autoscalingGroupName, $completion);
    }

    private final Object getScaleInProtectedInstancesCount(String autoscalingGroupName, Continuation<? super Integer> $completion) {
        return this.scopes.runBlocking((Function0)new Function0<Integer>(this, autoscalingGroupName){
            final /* synthetic */ EKSClientWrapper this$0;
            final /* synthetic */ String $autoscalingGroupName;
            {
                this.this$0 = $receiver;
                this.$autoscalingGroupName = $autoscalingGroupName;
                super(0);
            }

            /*
             * WARNING - void declaration
             */
            public final Integer invoke() {
                void $this$filterTo$iv$iv;
                List instances = EKSClientWrapper.access$getInstances(this.this$0, this.$autoscalingGroupName);
                Iterable $this$filter$iv = instances;
                boolean $i$f$filter = false;
                Iterable iterable = $this$filter$iv;
                Collection destination$iv$iv = new ArrayList<E>();
                boolean $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    Instance it = (Instance)element$iv$iv;
                    boolean bl = false;
                    Boolean bl2 = it.protectedFromScaleIn();
                    Intrinsics.checkNotNullExpressionValue((Object)bl2, (String)"protectedFromScaleIn(...)");
                    if (!bl2.booleanValue()) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                List scaleInProtectedInstances = (List)destination$iv$iv;
                int scaleInProtectedInstancesCount = scaleInProtectedInstances.size();
                EKSClientWrapper.Companion.getLogger().info("Number of scale-in protected instances are: " + scaleInProtectedInstancesCount);
                return scaleInProtectedInstancesCount;
            }
        }, $completion);
    }

    private final List<Instance> getInstances(String autoscalingGroupName) {
        List list;
        software.amazon.awssdk.services.autoscaling.model.AutoScalingGroup autoscalingGroup;
        String[] stringArray = new String[]{autoscalingGroupName};
        AutoScalingRequest autoScalingRequest = DescribeAutoScalingGroupsRequest.builder().autoScalingGroupNames(stringArray).build();
        Intrinsics.checkNotNullExpressionValue((Object)autoScalingRequest, (String)"build(...)");
        DescribeAutoScalingGroupsRequest describeAutoScalingGroupsRequest = (DescribeAutoScalingGroupsRequest)autoScalingRequest;
        DescribeAutoScalingGroupsResponse describeAutoScalingGroupsResponse = this.autoscalingClient.describeAutoScalingGroups(describeAutoScalingGroupsRequest);
        Intrinsics.checkNotNullExpressionValue((Object)describeAutoScalingGroupsResponse, (String)"describeAutoScalingGroups(...)");
        DescribeAutoScalingGroupsResponse describeAutoScalingGroupsResult = describeAutoScalingGroupsResponse;
        software.amazon.awssdk.services.autoscaling.model.AutoScalingGroup autoScalingGroup = autoscalingGroup = describeAutoScalingGroupsResult.autoScalingGroups().isEmpty() ? null : (software.amazon.awssdk.services.autoscaling.model.AutoScalingGroup)describeAutoScalingGroupsResult.autoScalingGroups().get(0);
        List list2 = list = autoScalingGroup != null ? autoScalingGroup.instances() : null;
        if (list == null) {
            throw new NoSuchElementException("Autoscaling group instances are null");
        }
        return list;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getCurrentInstances(@NotNull String var1_1, @NotNull Continuation<? super int[]> $completion) {
        if (!($completion instanceof getCurrentInstances.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ EKSClientWrapper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getCurrentInstances(null, (Continuation<? super int[]>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.getNodegroupList((String)clusterName, (Continuation<? super List<Nodegroup>>)$continuation);
                if (v0 == var17_5) {
                    return var17_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (EKSClientWrapper)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                Intrinsics.checkNotNull((Object)v0);
                nodegroupList = (List)v0;
                $this$map$iv = CollectionsKt.filterNotNull((Iterable)nodegroupList);
                $i$f$map = false;
                var7_9 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var10_12 = $this$mapTo$iv$iv.iterator();
lbl30:
                // 2 sources

                while (var10_12.hasNext()) {
                    item$iv$iv = var10_12.next();
                    var12_14 = (Nodegroup)item$iv$iv;
                    var14_16 = destination$iv$iv;
                    $i$a$-map-EKSClientWrapper$getCurrentInstances$currentInstancesList$1 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = destination$iv$iv;
                    $continuation.L$2 = var10_12;
                    $continuation.L$3 = var14_16;
                    $continuation.label = 2;
                    v1 = this.getInstancesCount((Nodegroup)it, (Continuation<? super Integer>)$continuation);
                    if (v1 == var17_5) {
                        return var17_5;
                    }
                    ** GOTO lbl55
                }
                break;
            }
            case 2: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-EKSClientWrapper$getCurrentInstances$currentInstancesList$1 = false;
                var14_16 = (Collection)$continuation.L$3;
                var10_12 = (Iterator<T>)$continuation.L$2;
                destination$iv$iv = (Collection)$continuation.L$1;
                this = (EKSClientWrapper)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl55:
                // 2 sources

                var14_16.add(Boxing.boxInt((int)((Number)v1).intValue()));
                ** GOTO lbl30
            }
        }
        currentInstancesList = (List)destination$iv$iv;
        return CollectionsKt.toIntArray((Collection)currentInstancesList);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getInstancesCount(Nodegroup var1_1, Continuation<? super Integer> $completion) {
        if (!($completion instanceof getInstancesCount.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ EKSClientWrapper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return EKSClientWrapper.access$getInstancesCount(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.getASGName((Nodegroup)nodegroup, (Continuation<? super String>)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (EKSClientWrapper)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                asgName = (String)v0;
                return Boxing.boxInt((int)this.getInstances(asgName).size());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateMinAndMaxInstancesInASG(@NotNull String var1_1, int var2_2, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof updateMinAndMaxInstancesInASG.1)) ** GOTO lbl-1000
        var21_4 = $completion;
        if ((var21_4.label & -2147483648) != 0) {
            var21_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ EKSClientWrapper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateMinAndMaxInstancesInASG(null, 0, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var22_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.I$0 = maximumInstances;
                $continuation.label = 1;
                v0 = this.getNodegroupList((String)clusterName, (Continuation<? super List<Nodegroup>>)$continuation);
                if (v0 == var22_6) {
                    return var22_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                maximumInstances = $continuation.I$0;
                this = (EKSClientWrapper)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                Intrinsics.checkNotNull((Object)v0);
                nodegroupList = (List)v0;
                $this$map$iv = CollectionsKt.filterNotNull((Iterable)nodegroupList);
                $i$f$map = false;
                var8_10 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var13_18 = (Nodegroup)item$iv$iv;
                    var19_24 = destination$iv$iv;
                    $i$a$-map-EKSClientWrapper$updateMinAndMaxInstancesInASG$updateStatusParameterList$1 = false;
                    updateNodegroupConfigResponse = this.updateASG((Nodegroup)it, maximumInstances);
                    update = updateNodegroupConfigResponse.update();
                    v1 = var17_22 = update.id();
                    if (v1 == null) {
                        throw new NullPointerException("Update Id is null");
                    }
                    Intrinsics.checkNotNull((Object)v1);
                    updateId = var17_22;
                    v2 = it.clusterName();
                    Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"clusterName(...)");
                    v3 = it.nodegroupName();
                    Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"nodegroupName(...)");
                    var19_24.add(new UpdateStatusParameters(v2, v3, updateId));
                }
                updateStatusParameterList = (List)destination$iv$iv;
                $this$forEach$iv = updateStatusParameterList;
                $i$f$forEach = false;
                var8_10 = $this$forEach$iv.iterator();
lbl53:
                // 3 sources

                while (var8_10.hasNext()) {
                    element$iv = var8_10.next();
                    it = (UpdateStatusParameters)element$iv;
                    $i$a$-forEach-EKSClientWrapper$updateMinAndMaxInstancesInASG$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = var8_10;
                    $continuation.I$0 = maximumInstances;
                    $continuation.label = 2;
                    v4 = this.getUpdateStatus(it.getClusterName(), it.getNodegroupName(), it.getUpdateId(), (Continuation<? super Boolean>)$continuation);
                    if (v4 == var22_6) {
                        return var22_6;
                    }
                    ** GOTO lbl74
                }
                break;
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-EKSClientWrapper$updateMinAndMaxInstancesInASG$2 = false;
                maximumInstances = $continuation.I$0;
                var8_10 = (Iterator)$continuation.L$1;
                this = (EKSClientWrapper)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl74:
                // 2 sources

                if (!(updated = ((Boolean)v4).booleanValue())) {
                    return Boxing.boxBoolean((boolean)false);
                }
                $continuation.L$0 = this;
                $continuation.L$1 = var8_10;
                $continuation.I$0 = maximumInstances;
                $continuation.label = 3;
                v5 = this.clusterAutoscaleService.updateReplicas("capig", Boxing.boxInt((int)RangesKt.coerceAtMost((int)maximumInstances, (int)3)), null, null, null, null, (Continuation)$continuation);
                if (v5 == var22_6) {
                    return var22_6;
                }
                ** GOTO lbl92
            }
            case 3: {
                $i$f$forEach = false;
                $i$a$-forEach-EKSClientWrapper$updateMinAndMaxInstancesInASG$2 = false;
                maximumInstances = $continuation.I$0;
                var8_10 = (Iterator)$continuation.L$1;
                this = (EKSClientWrapper)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl92:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = var8_10;
                $continuation.I$0 = maximumInstances;
                $continuation.label = 4;
                v6 = this.clusterAutoscaleService.updateReplicas("nginx", Boxing.boxInt((int)maximumInstances), null, null, null, null, (Continuation)$continuation);
                if (v6 != var22_6) ** GOTO lbl53
                return var22_6;
            }
            case 4: {
                $i$f$forEach = false;
                $i$a$-forEach-EKSClientWrapper$updateMinAndMaxInstancesInASG$2 = false;
                maximumInstances = $continuation.I$0;
                var8_10 = (Iterator)$continuation.L$1;
                this = (EKSClientWrapper)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
                ** GOTO lbl53
            }
        }
        return Boxing.boxBoolean((boolean)true);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final UpdateNodegroupConfigResponse updateASG(Nodegroup nodegroup, int maximumInstances) {
        Integer desiredInstances = nodegroup.scalingConfig().desiredSize();
        Intrinsics.checkNotNull((Object)desiredInstances);
        if (desiredInstances > maximumInstances) {
            throw new UnsupportedOperationException("Cannot perform autoscale operation because desired instances are more than maximum instances. Desired instances: " + desiredInstances + ", Maximum Instances: " + maximumInstances);
        }
        UpdateNodegroupConfigRequest updateNodegroupConfigRequest = (UpdateNodegroupConfigRequest)UpdateNodegroupConfigRequest.builder().clusterName(nodegroup.clusterName()).nodegroupName(nodegroup.nodegroupName()).scalingConfig((NodegroupScalingConfig)nodegroup.scalingConfig().toBuilder().maxSize(Integer.valueOf(maximumInstances)).build()).build();
        UpdateNodegroupConfigResponse updateNodegroupConfigResponse = this.eksClient.updateNodegroupConfig(updateNodegroupConfigRequest);
        Intrinsics.checkNotNullExpressionValue((Object)updateNodegroupConfigResponse, (String)"updateNodegroupConfig(...)");
        return updateNodegroupConfigResponse;
    }

    /*
     * Unable to fully structure code
     */
    private final Object getUpdateStatus(String var1_1, String var2_2, String var3_3, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof getUpdateStatus.1)) ** GOTO lbl-1000
        var13_5 = $completion;
        if ((var13_5.label & -2147483648) != 0) {
            var13_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                long J$0;
                /* synthetic */ Object result;
                final /* synthetic */ EKSClientWrapper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return EKSClientWrapper.access$getUpdateStatus(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var14_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                status = "";
                describeUpdateRequest = (DescribeUpdateRequest)DescribeUpdateRequest.builder().name((String)clusterName).nodegroupName((String)nodegroupName).updateId((String)updateId).build();
                count = 600L;
lbl15:
                // 2 sources

                while (!StringsKt.equals((String)"SUCCESSFUL", (String)status, (boolean)true) && count > 0L) {
                    $continuation.L$0 = this;
                    $continuation.L$1 = describeUpdateRequest;
                    $continuation.J$0 = count;
                    $continuation.label = 1;
                    v0 = DelayKt.delay((long)100L, (Continuation)$continuation);
                    if (v0 == var14_7) {
                        return var14_7;
                    }
                    ** GOTO lbl31
                }
                break;
            }
            case 1: {
                count = $continuation.J$0;
                describeUpdateRequest = (DescribeUpdateRequest)$continuation.L$1;
                this = (EKSClientWrapper)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl31:
                // 2 sources

                describeUpdateResponse = this.eksClient.describeUpdate(describeUpdateRequest);
                Intrinsics.checkNotNullExpressionValue((Object)describeUpdateResponse.update().statusAsString(), (String)"statusAsString(...)");
                var10_12 = count;
                count = var10_12 + -1L;
                ** GOTO lbl15
            }
        }
        return Boxing.boxBoolean((boolean)StringsKt.equals((String)"SUCCESSFUL", (String)status, (boolean)true));
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object getNodegroup(String clusterName, Continuation<? super Nodegroup> $completion) {
        return this.scopes.runBlocking((Function0)new Function0<Nodegroup>(this, clusterName){
            final /* synthetic */ EKSClientWrapper this$0;
            final /* synthetic */ String $clusterName;
            {
                this.this$0 = $receiver;
                this.$clusterName = $clusterName;
                super(0);
            }

            public final Nodegroup invoke() {
                List nodeGroupNames;
                List list = nodeGroupNames = EKSClientWrapper.access$getNodegroupNames(this.this$0, this.$clusterName);
                String nodeGroupName = list != null ? (String)list.get(0) : null;
                DescribeNodegroupRequest describeNodegroupRequest = (DescribeNodegroupRequest)DescribeNodegroupRequest.builder().clusterName(this.$clusterName).nodegroupName(nodeGroupName).build();
                DescribeNodegroupResponse describeNodegroupResponse = EKSClientWrapper.access$getEksClient$p(this.this$0).describeNodegroup(describeNodegroupRequest);
                return describeNodegroupResponse.nodegroup();
            }
        }, $completion);
    }

    @Nullable
    public final Object getNodegroupList(@NotNull String clusterName, @NotNull Continuation<? super List<Nodegroup>> $completion) {
        return this.scopes.runBlocking((Function0)new Function0<List<? extends Nodegroup>>(this, clusterName){
            final /* synthetic */ EKSClientWrapper this$0;
            final /* synthetic */ String $clusterName;
            {
                this.this$0 = $receiver;
                this.$clusterName = $clusterName;
                super(0);
            }

            /*
             * WARNING - void declaration
             */
            public final List<Nodegroup> invoke() {
                List list;
                List nodeGroupNames;
                List list2 = nodeGroupNames = EKSClientWrapper.access$getNodegroupNames(this.this$0, this.$clusterName);
                if (list2 != null) {
                    void $this$mapTo$iv$iv;
                    void $this$map$iv;
                    Iterable iterable = list2;
                    String string = this.$clusterName;
                    EKSClientWrapper eKSClientWrapper = this.this$0;
                    boolean $i$f$map = false;
                    void var7_6 = $this$map$iv;
                    Collection destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    boolean $i$f$mapTo = false;
                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                        void it;
                        String string2 = (String)item$iv$iv;
                        Collection collection = destination$iv$iv;
                        boolean bl = false;
                        DescribeNodegroupRequest describeNodegroupRequest = (DescribeNodegroupRequest)DescribeNodegroupRequest.builder().clusterName(string).nodegroupName((String)it).build();
                        DescribeNodegroupResponse describeNodegroupResponse = EKSClientWrapper.access$getEksClient$p(eKSClientWrapper).describeNodegroup(describeNodegroupRequest);
                        collection.add(describeNodegroupResponse.nodegroup());
                    }
                    list = (List)destination$iv$iv;
                } else {
                    list = null;
                }
                List nodegroupList = list;
                return nodegroupList;
            }
        }, $completion);
    }

    private final List<String> getNodegroupNames(String clusterName) {
        ListNodegroupsRequest listNodegroupsRequest = (ListNodegroupsRequest)ListNodegroupsRequest.builder().clusterName(clusterName).build();
        ListNodegroupsResponse listNodegroupsResponse = this.eksClient.listNodegroups(listNodegroupsRequest);
        return listNodegroupsResponse.nodegroups();
    }

    @Nullable
    public final Object getASGName(@Nullable Nodegroup nodeGroup, @NotNull Continuation<? super String> $completion) {
        return this.scopes.runBlocking((Function0)new Function0<String>(nodeGroup){
            final /* synthetic */ Nodegroup $nodeGroup;
            {
                this.$nodeGroup = $nodeGroup;
                super(0);
            }

            public final String invoke() {
                String string;
                AutoScalingGroup eksAutoscalingGroup;
                Object object = this.$nodeGroup;
                AutoScalingGroup autoScalingGroup = eksAutoscalingGroup = object != null && (object = object.resources()) != null && (object = object.autoScalingGroups()) != null ? (AutoScalingGroup)object.get(0) : null;
                String string2 = string = autoScalingGroup != null ? autoScalingGroup.name() : null;
                if (string == null) {
                    throw new NoSuchElementException("Autoscaling group name is null");
                }
                return string;
            }
        }, $completion);
    }

    public static final /* synthetic */ Object access$getScaleInProtectedInstancesCount(EKSClientWrapper $this, String autoscalingGroupName, Continuation $completion) {
        return $this.getScaleInProtectedInstancesCount(autoscalingGroupName, (Continuation<? super Integer>)$completion);
    }

    public static final /* synthetic */ List access$getInstances(EKSClientWrapper $this, String autoscalingGroupName) {
        return $this.getInstances(autoscalingGroupName);
    }

    public static final /* synthetic */ Object access$getInstancesCount(EKSClientWrapper $this, Nodegroup nodegroup, Continuation $completion) {
        return $this.getInstancesCount(nodegroup, (Continuation<? super Integer>)$completion);
    }

    public static final /* synthetic */ Object access$getUpdateStatus(EKSClientWrapper $this, String clusterName, String nodegroupName, String updateId, Continuation $completion) {
        return $this.getUpdateStatus(clusterName, nodegroupName, updateId, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$getNodegroup(EKSClientWrapper $this, String clusterName, Continuation $completion) {
        return $this.getNodegroup(clusterName, (Continuation<? super Nodegroup>)$completion);
    }

    public static final /* synthetic */ List access$getNodegroupNames(EKSClientWrapper $this, String clusterName) {
        return $this.getNodegroupNames(clusterName);
    }

    public static final /* synthetic */ EksClient access$getEksClient$p(EKSClientWrapper $this) {
        return $this.eksClient;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSClientWrapper$Companion;", "", "()V", "MAXIMUM_INSTANCES_FOR_CAPIG", "", "UPDATE_ASG_TOTAL_WAIT_TIME", "", "UPDATE_ASG_WAIT_TIME_INTERVAL", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final KLogger getLogger() {
            return logger;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSClientWrapper$UpdateStatusParameters;", "", "clusterName", "", "nodegroupName", "updateId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getClusterName", "()Ljava/lang/String;", "getNodegroupName", "getUpdateId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
    public static final class UpdateStatusParameters {
        @NotNull
        private final String clusterName;
        @NotNull
        private final String nodegroupName;
        @NotNull
        private final String updateId;

        public UpdateStatusParameters(@NotNull String clusterName, @NotNull String nodegroupName, @NotNull String updateId) {
            Intrinsics.checkNotNullParameter((Object)clusterName, (String)"clusterName");
            Intrinsics.checkNotNullParameter((Object)nodegroupName, (String)"nodegroupName");
            Intrinsics.checkNotNullParameter((Object)updateId, (String)"updateId");
            this.clusterName = clusterName;
            this.nodegroupName = nodegroupName;
            this.updateId = updateId;
        }

        @NotNull
        public final String getClusterName() {
            return this.clusterName;
        }

        @NotNull
        public final String getNodegroupName() {
            return this.nodegroupName;
        }

        @NotNull
        public final String getUpdateId() {
            return this.updateId;
        }

        @NotNull
        public final String component1() {
            return this.clusterName;
        }

        @NotNull
        public final String component2() {
            return this.nodegroupName;
        }

        @NotNull
        public final String component3() {
            return this.updateId;
        }

        @NotNull
        public final UpdateStatusParameters copy(@NotNull String clusterName, @NotNull String nodegroupName, @NotNull String updateId) {
            Intrinsics.checkNotNullParameter((Object)clusterName, (String)"clusterName");
            Intrinsics.checkNotNullParameter((Object)nodegroupName, (String)"nodegroupName");
            Intrinsics.checkNotNullParameter((Object)updateId, (String)"updateId");
            return new UpdateStatusParameters(clusterName, nodegroupName, updateId);
        }

        public static /* synthetic */ UpdateStatusParameters copy$default(UpdateStatusParameters updateStatusParameters, String string, String string2, String string3, int n, Object object) {
            if ((n & 1) != 0) {
                string = updateStatusParameters.clusterName;
            }
            if ((n & 2) != 0) {
                string2 = updateStatusParameters.nodegroupName;
            }
            if ((n & 4) != 0) {
                string3 = updateStatusParameters.updateId;
            }
            return updateStatusParameters.copy(string, string2, string3);
        }

        @NotNull
        public String toString() {
            return "UpdateStatusParameters(clusterName=" + this.clusterName + ", nodegroupName=" + this.nodegroupName + ", updateId=" + this.updateId + ")";
        }

        public int hashCode() {
            int result = this.clusterName.hashCode();
            result = result * 31 + this.nodegroupName.hashCode();
            result = result * 31 + this.updateId.hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateStatusParameters)) {
                return false;
            }
            UpdateStatusParameters updateStatusParameters = (UpdateStatusParameters)other;
            if (!Intrinsics.areEqual((Object)this.clusterName, (Object)updateStatusParameters.clusterName)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.nodegroupName, (Object)updateStatusParameters.nodegroupName)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.updateId, (Object)updateStatusParameters.updateId);
        }
    }
}

