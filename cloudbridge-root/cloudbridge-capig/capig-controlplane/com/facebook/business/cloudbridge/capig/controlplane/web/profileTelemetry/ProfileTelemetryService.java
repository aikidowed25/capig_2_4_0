/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.activeTelemetry.TelemetryMessage
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.io.FilesKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$BooleanRef
 *  kotlin.jvm.internal.Ref$IntRef
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Charsets
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.profileTelemetry;

import com.facebook.business.cloudbridge.capig.controlplane.web.profileTelemetry.ProfileTelemetryPayload;
import com.facebook.business.cloudbridge.capig.controlplane.web.profileTelemetry.ProfileTelemetryService;
import com.facebook.business.cloudbridge.commons.activeTelemetry.TelemetryMessage;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher;
import io.vertx.core.json.JsonObject;
import java.io.File;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\fJ&\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0010J\u001e\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\fJ.\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/profileTelemetry/ProfileTelemetryService;", "", "telemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/web/TelemetryPublisher;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/telemetry/web/TelemetryPublisher;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "getProfileData", "", "resourceType", "", "profileDuration", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processProfileData", "filePath", "sessionID", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "profile", "component", "sendChunk", "chunk", "profileTimeStamp", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nProfileTelemetryService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileTelemetryService.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/profileTelemetry/ProfileTelemetryService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,151:1\n1557#2:152\n1628#2,3:153\n*S KotlinDebug\n*F\n+ 1 ProfileTelemetryService.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/profileTelemetry/ProfileTelemetryService\n*L\n56#1:152\n56#1:153,3\n*E\n"})
public final class ProfileTelemetryService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final TelemetryPublisher telemetryPublisher;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private static String COMPONENT = "";
    @NotNull
    public static final String SYSTEM = "CAPIG-PERF-PROFILE";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    public static final String ASYNC_PROFILER_PATH = "/async-profiler/bin/asprof";
    @NotNull
    public static final String PROFILER_OUTPUT_BASE_PATH = "/tmp";
    public static final int MAX_SIZE = 500000;
    @NotNull
    private static final List<String> RESOURCES;

    @Inject
    public ProfileTelemetryService(@NotNull TelemetryPublisher telemetryPublisher, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)telemetryPublisher, (String)"telemetryPublisher");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.telemetryPublisher = telemetryPublisher;
        this.clusterMetadata = clusterMetadata;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object profile(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof profile.1)) ** GOTO lbl-1000
        var16_4 = $completion;
        if ((var16_4.label & -2147483648) != 0) {
            var16_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                /* synthetic */ Object result;
                final /* synthetic */ ProfileTelemetryService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.profile(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                ProfileTelemetryService.COMPONENT = component;
                $this$map$iv = ProfileTelemetryService.RESOURCES;
                $i$f$map = false;
                var6_9 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var9_12 = $this$mapTo$iv$iv.iterator();
lbl20:
                // 2 sources

                while (var9_12.hasNext()) {
                    item$iv$iv = var9_12.next();
                    var11_14 = (String)item$iv$iv;
                    var14_18 = destination$iv$iv;
                    $i$a$-map-ProfileTelemetryService$profile$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = profileDuration;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = var9_12;
                    $continuation.L$4 = resource;
                    $continuation.L$5 = var14_18;
                    $continuation.label = 1;
                    v0 = this.getProfileData(resource, profileDuration, (Continuation<? super Unit>)$continuation);
                    ** if (v0 != var17_6) goto lbl37
lbl36:
                    // 1 sources

                    return var17_6;
lbl37:
                    // 1 sources

                    ** GOTO lbl53
                }
                break;
            }
            case 1: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-ProfileTelemetryService$profile$2 = false;
                var14_18 = (Collection)$continuation.L$5;
                resource = (String)$continuation.L$4;
                var9_12 = (Iterator<T>)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                profileDuration = (String)$continuation.L$1;
                this = (ProfileTelemetryService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl53:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)Instant.now().toString(), (String)"toString(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = profileDuration;
                $continuation.L$2 = destination$iv$iv;
                $continuation.L$3 = var9_12;
                $continuation.L$4 = resource;
                $continuation.L$5 = var14_18;
                $continuation.label = 2;
                v1 = this.processProfileData("/tmp/" + resource + ".txt", resource, sessionID, (Continuation<? super Unit>)$continuation);
                ** if (v1 != var17_6) goto lbl64
lbl63:
                // 1 sources

                return var17_6;
lbl64:
                // 1 sources

                ** GOTO lbl83
            }
            case 2: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-ProfileTelemetryService$profile$2 = false;
                var14_18 = (Collection)$continuation.L$5;
                resource = (String)$continuation.L$4;
                var9_12 = (Iterator)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                profileDuration = (String)$continuation.L$1;
                this = (ProfileTelemetryService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
                }
                catch (Exception e) {
                    ProfileTelemetryService.logger.error((Throwable)e, (Function0)new Function0<Object>(resource, e){
                        final /* synthetic */ String $resource;
                        final /* synthetic */ Exception $e;
                        {
                            this.$resource = $resource;
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Error processing for " + this.$resource + "  " + this.$e.getMessage();
                        }
                    });
                }
lbl83:
                // 3 sources

                var14_18.add(Unit.INSTANCE);
                ** GOTO lbl20
            }
        }
        (List)destination$iv$iv;
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object getProfileData(@NotNull String resourceType, @NotNull String profileDuration, @NotNull Continuation<? super Unit> $completion) {
        String command = Intrinsics.areEqual((Object)resourceType, (Object)"alloclive") ? "/async-profiler/bin/asprof -d " + profileDuration + " -e alloc --live -o collapsed -f /tmp/" + resourceType + ".txt -t 1" : "/async-profiler/bin/asprof -d " + profileDuration + " -e " + resourceType + " -o collapsed -f /tmp/" + resourceType + ".txt -t 1";
        String[] stringArray = new String[]{"/bin/sh", "-c", command};
        ProcessBuilder processBuilder = new ProcessBuilder(stringArray);
        processBuilder.redirectErrorStream(true);
        Process process = processBuilder.start();
        process.waitFor();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Nullable
    public final Object processProfileData(@NotNull String filePath, @NotNull String resourceType, @NotNull String sessionID, @NotNull Continuation<? super Unit> $completion) {
        File file = new File(filePath);
        StringBuilder singleChunk = new StringBuilder();
        Ref.IntRef currentChunkSize = new Ref.IntRef();
        Ref.BooleanRef is_finished = new Ref.BooleanRef();
        is_finished.element = true;
        try {
            FilesKt.forEachLine$default((File)file, null, (Function1)((Function1)new Function1<String, Unit>(currentChunkSize, singleChunk, is_finished, this, resourceType, sessionID){
                final /* synthetic */ Ref.IntRef $currentChunkSize;
                final /* synthetic */ StringBuilder $singleChunk;
                final /* synthetic */ Ref.BooleanRef $is_finished;
                final /* synthetic */ ProfileTelemetryService this$0;
                final /* synthetic */ String $resourceType;
                final /* synthetic */ String $sessionID;
                {
                    this.$currentChunkSize = $currentChunkSize;
                    this.$singleChunk = $singleChunk;
                    this.$is_finished = $is_finished;
                    this.this$0 = $receiver;
                    this.$resourceType = $resourceType;
                    this.$sessionID = $sessionID;
                    super(1);
                }

                public final void invoke(String line) {
                    Intrinsics.checkNotNullParameter((Object)line, (String)"line");
                    StringBuilder temp = new StringBuilder(line);
                    int n = this.$currentChunkSize.element;
                    String string = line;
                    byte[] byArray = string.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
                    if (n + byArray.length >= 500000) {
                        String profileTimeStamp = LocalDateTime.now(ZoneOffset.UTC).format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'")).toString();
                        BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, this.$singleChunk, this.$resourceType, this.$sessionID, profileTimeStamp, null){
                            int label;
                            final /* synthetic */ ProfileTelemetryService this$0;
                            final /* synthetic */ StringBuilder $singleChunk;
                            final /* synthetic */ String $resourceType;
                            final /* synthetic */ String $sessionID;
                            final /* synthetic */ String $profileTimeStamp;
                            {
                                this.this$0 = $receiver;
                                this.$singleChunk = $singleChunk;
                                this.$resourceType = $resourceType;
                                this.$sessionID = $sessionID;
                                this.$profileTimeStamp = $profileTimeStamp;
                                super(2, $completion);
                            }

                            /*
                             * WARNING - void declaration
                             * Enabled force condition propagation
                             * Lifted jumps to return sites
                             */
                            public final Object invokeSuspend(Object object) {
                                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        String string = this.$singleChunk.toString();
                                        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
                                        this.label = 1;
                                        Object object3 = this.this$0.sendChunk(string, this.$resourceType, this.$sessionID, this.$profileTimeStamp, (Continuation<? super Unit>)((Continuation)this));
                                        if (object3 != object2) return Unit.INSTANCE;
                                        return object2;
                                    }
                                    case 1: {
                                        void $result;
                                        ResultKt.throwOnFailure((Object)$result);
                                        Object object3 = $result;
                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)1, null);
                        this.$currentChunkSize.element = 0;
                        StringsKt.clear((StringBuilder)this.$singleChunk);
                        this.$is_finished.element = false;
                    }
                    Intrinsics.checkNotNullExpressionValue((Object)temp.append('\n'), (String)"append(...)");
                    this.$singleChunk.append((CharSequence)temp);
                    this.$currentChunkSize.element += temp.length();
                    this.$is_finished.element = true;
                }
            }), (int)1, null);
            if (is_finished.element) {
                String profileTimeStamp = LocalDateTime.now(ZoneOffset.UTC).format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'")).toString();
                BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, singleChunk, resourceType, sessionID, profileTimeStamp, null){
                    int label;
                    final /* synthetic */ ProfileTelemetryService this$0;
                    final /* synthetic */ StringBuilder $singleChunk;
                    final /* synthetic */ String $resourceType;
                    final /* synthetic */ String $sessionID;
                    final /* synthetic */ String $profileTimeStamp;
                    {
                        this.this$0 = $receiver;
                        this.$singleChunk = $singleChunk;
                        this.$resourceType = $resourceType;
                        this.$sessionID = $sessionID;
                        this.$profileTimeStamp = $profileTimeStamp;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object object) {
                        Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)object);
                                String string = this.$singleChunk.toString();
                                Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
                                this.label = 1;
                                Object object3 = this.this$0.sendChunk(string, this.$resourceType, this.$sessionID, this.$profileTimeStamp, (Continuation<? super Unit>)((Continuation)this));
                                if (object3 != object2) return Unit.INSTANCE;
                                return object2;
                            }
                            case 1: {
                                void $result;
                                ResultKt.throwOnFailure((Object)$result);
                                Object object3 = $result;
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (int)1, null);
            }
        }
        catch (Exception e) {
            throw e;
        }
        finally {
            file.delete();
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object sendChunk(@NotNull String chunk, @NotNull String resourceType, @NotNull String sessionID, @NotNull String profileTimeStamp, @NotNull Continuation<? super Unit> $completion) {
        TelemetryMessage msg = new TelemetryMessage(SYSTEM, ProfileTelemetryService.Companion.getSYSTEM_VERSION(), String.valueOf(Instant.now().getEpochSecond()), ProfileTelemetryService.Companion.getPAYLOAD_VERSION(), CollectionsKt.emptyList(), (Object)new ProfileTelemetryPayload(sessionID, ProfileTelemetryService.Companion.getPROCESS_NAME(), ProfileTelemetryService.Companion.getSYSTEM_VERSION(), this.clusterMetadata.getInstanceId(), profileTimeStamp, resourceType, chunk));
        JsonObject jsonObject = JsonObject.mapFrom((Object)msg);
        Intrinsics.checkNotNullExpressionValue((Object)jsonObject, (String)"mapFrom(...)");
        Object object = this.telemetryPublisher.publish(jsonObject, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    static {
        Object[] objectArray = new String[]{"ctimer", "alloc", "alloclive"};
        RESOURCES = CollectionsKt.listOf((Object[])objectArray);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\nR\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\nR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/profileTelemetry/ProfileTelemetryService$Companion;", "", "()V", "ASYNC_PROFILER_PATH", "", "COMPONENT", "MAX_SIZE", "", "PAYLOAD_VERSION", "getPAYLOAD_VERSION", "()Ljava/lang/String;", "PROCESS_NAME", "getPROCESS_NAME", "PROFILER_OUTPUT_BASE_PATH", "RESOURCES", "", "SYSTEM", "SYSTEM_VERSION", "getSYSTEM_VERSION", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        private final String getSYSTEM_VERSION() {
            return COMPONENT + "-perf-profile";
        }

        private final String getPAYLOAD_VERSION() {
            return COMPONENT + "-payload-v1";
        }

        private final String getPROCESS_NAME() {
            return COMPONENT + ".main";
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

