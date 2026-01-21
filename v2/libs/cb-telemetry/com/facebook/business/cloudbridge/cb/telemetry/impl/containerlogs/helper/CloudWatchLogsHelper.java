/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  software.amazon.awssdk.services.cloudwatchlogs.CloudWatchLogsClient
 *  software.amazon.awssdk.services.cloudwatchlogs.model.DescribeLogStreamsRequest
 *  software.amazon.awssdk.services.cloudwatchlogs.model.DescribeLogStreamsResponse
 *  software.amazon.awssdk.services.cloudwatchlogs.model.GetLogEventsRequest
 *  software.amazon.awssdk.services.cloudwatchlogs.model.GetLogEventsResponse
 *  software.amazon.awssdk.services.cloudwatchlogs.model.LogStream
 *  software.amazon.awssdk.services.cloudwatchlogs.model.OutputLogEvent
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.containerlogs.helper;

import com.facebook.business.cloudbridge.cb.telemetry.impl.containerlogs.ServiceLogDetails;
import com.facebook.business.cloudbridge.cb.telemetry.impl.helpers.AppRunnerServiceDetails;
import com.facebook.business.cloudbridge.cb.telemetry.impl.helpers.ApprunnerServiceHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import software.amazon.awssdk.services.cloudwatchlogs.CloudWatchLogsClient;
import software.amazon.awssdk.services.cloudwatchlogs.model.DescribeLogStreamsRequest;
import software.amazon.awssdk.services.cloudwatchlogs.model.DescribeLogStreamsResponse;
import software.amazon.awssdk.services.cloudwatchlogs.model.GetLogEventsRequest;
import software.amazon.awssdk.services.cloudwatchlogs.model.GetLogEventsResponse;
import software.amazon.awssdk.services.cloudwatchlogs.model.LogStream;
import software.amazon.awssdk.services.cloudwatchlogs.model.OutputLogEvent;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0011\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/containerlogs/helper/CloudWatchLogsHelper;", "", "cloudWatchLogsClient", "Lsoftware/amazon/awssdk/services/cloudwatchlogs/CloudWatchLogsClient;", "(Lsoftware/amazon/awssdk/services/cloudwatchlogs/CloudWatchLogsClient;)V", "getCloudWatchLogs", "", "logGroupName", "logStreamFilterTerm", "getLogGroupName", "service", "getServiceLogDetails", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/containerlogs/ServiceLogDetails;", "serviceArn", "getStreamName", "Companion", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCloudwatchLogsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudwatchLogsHelper.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/containerlogs/helper/CloudWatchLogsHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1557#2:76\n1628#2,3:77\n1#3:80\n*S KotlinDebug\n*F\n+ 1 CloudwatchLogsHelper.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/containerlogs/helper/CloudWatchLogsHelper\n*L\n39#1:76\n39#1:77,3\n*E\n"})
public final class CloudWatchLogsHelper {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudWatchLogsClient cloudWatchLogsClient;
    @NotNull
    public static final String LOG_GROUP_PATH_TEMPLATE = "/aws/apprunner/%s/%s/application";

    @Inject
    public CloudWatchLogsHelper(@Named(value="Infra Core CloudWatchLogsClient") @NotNull CloudWatchLogsClient cloudWatchLogsClient) {
        Intrinsics.checkNotNullParameter((Object)cloudWatchLogsClient, (String)"cloudWatchLogsClient");
        this.cloudWatchLogsClient = cloudWatchLogsClient;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final String getCloudWatchLogs(@NotNull String logGroupName, @NotNull String logStreamFilterTerm) {
        Object object;
        Object $this$getCloudWatchLogs_u24lambda_u241;
        Intrinsics.checkNotNullParameter((Object)logGroupName, (String)"logGroupName");
        Intrinsics.checkNotNullParameter((Object)logStreamFilterTerm, (String)"logStreamFilterTerm");
        Object object2 = this;
        try {
            GetLogEventsRequest getLogEventsRequest;
            GetLogEventsResponse response;
            $this$getCloudWatchLogs_u24lambda_u241 = object2;
            boolean bl = false;
            String nextToken = null;
            List allLogEvents = new ArrayList();
            String logStreamName = super.getStreamName(logGroupName, logStreamFilterTerm);
            do {
                void $this$mapTo$iv$iv;
                void $this$map$iv;
                getLogEventsRequest = (GetLogEventsRequest)GetLogEventsRequest.builder().logGroupName(logGroupName).logStreamName(logStreamName).startFromHead(Boolean.valueOf(true)).nextToken(nextToken).build();
                response = ((CloudWatchLogsHelper)$this$getCloudWatchLogs_u24lambda_u241).cloudWatchLogsClient.getLogEvents(getLogEventsRequest);
                List list = response.events();
                Intrinsics.checkNotNullExpressionValue((Object)list, (String)"events(...)");
                Iterable iterable = list;
                List list2 = allLogEvents;
                boolean $i$f$map = false;
                void var14_15 = $this$map$iv;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                boolean $i$f$mapTo = false;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    void it;
                    OutputLogEvent outputLogEvent = (OutputLogEvent)item$iv$iv;
                    Collection collection = destination$iv$iv;
                    boolean bl2 = false;
                    collection.add(it.message());
                }
                list2.addAll((List)destination$iv$iv);
            } while ((nextToken = response.nextForwardToken()) != null && !Intrinsics.areEqual((Object)nextToken, (Object)getLogEventsRequest.nextToken()));
            $this$getCloudWatchLogs_u24lambda_u241 = Result.constructor-impl((Object)CollectionsKt.joinToString$default((Iterable)allLogEvents, (CharSequence)"\n", null, null, (int)0, null, null, (int)62, null));
        }
        catch (Throwable bl) {
            $this$getCloudWatchLogs_u24lambda_u241 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object2 = $this$getCloudWatchLogs_u24lambda_u241;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
        if (throwable == null) {
            object = object2;
        } else {
            Throwable err = throwable;
            boolean bl = false;
            object = String.valueOf(err.getMessage());
        }
        return (String)object;
    }

    private final String getStreamName(String logGroupName, String logStreamFilterTerm) {
        DescribeLogStreamsRequest describeRequest = (DescribeLogStreamsRequest)DescribeLogStreamsRequest.builder().logGroupName(logGroupName).build();
        DescribeLogStreamsResponse describeResponse = this.cloudWatchLogsClient.describeLogStreams(describeRequest);
        for (LogStream logStream : describeResponse.logStreams()) {
            String string = logStream.logStreamName();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"logStreamName(...)");
            if (!StringsKt.contains$default((CharSequence)string, (CharSequence)logStreamFilterTerm, (boolean)false, (int)2, null)) continue;
            String string2 = logStream.logStreamName();
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"logStreamName(...)");
            return string2;
        }
        return "";
    }

    @NotNull
    public final String getLogGroupName(@NotNull String service) {
        Intrinsics.checkNotNullParameter((Object)service, (String)"service");
        AppRunnerServiceDetails serviceDetails = ApprunnerServiceHelper.INSTANCE.getServiceDetails(service);
        String string = LOG_GROUP_PATH_TEMPLATE;
        Object[] objectArray = new Object[]{serviceDetails.getServiceName(), serviceDetails.getServiceId()};
        String string2 = String.format(string, Arrays.copyOf(objectArray, objectArray.length));
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"format(...)");
        String logGroupName = string2;
        return logGroupName;
    }

    @NotNull
    public final ServiceLogDetails getServiceLogDetails(@NotNull String serviceArn) {
        Intrinsics.checkNotNullParameter((Object)serviceArn, (String)"serviceArn");
        String serviceName = ApprunnerServiceHelper.INSTANCE.getServiceDetails(serviceArn).getServiceName();
        String logGroupName = this.getLogGroupName(serviceArn);
        return new ServiceLogDetails(serviceName, logGroupName);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/containerlogs/helper/CloudWatchLogsHelper$Companion;", "", "()V", "LOG_GROUP_PATH_TEMPLATE", "", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

