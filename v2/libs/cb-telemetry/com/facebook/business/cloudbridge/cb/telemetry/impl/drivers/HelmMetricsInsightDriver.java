/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.HelmReleaseModel
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.fasterxml.jackson.core.type.TypeReference
 *  com.fasterxml.jackson.databind.JsonNode
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  com.fasterxml.jackson.module.kotlin.ExtensionsKt
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.io.CloseableKt
 *  kotlin.io.TextStreamsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Charsets
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.drivers;

import com.facebook.business.cloudbridge.cb.telemetry.HelmReleaseModel;
import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.HelmMetricsInsightDriver;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.module.kotlin.ExtensionsKt;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0002J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\bH\u0086@\u00a2\u0006\u0002\u0010\u000bJ&\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u0006H\u0082@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/HelmMetricsInsightDriver;", "", "()V", "logger", "Lmu/KLogger;", "executeCommand", "", "command", "", "getAllHelmStatusMetric", "Lcom/facebook/business/cloudbridge/cb/telemetry/HelmReleaseModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHelmStatus", "releaseName", "namespace", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseHelmHistoryJson", "jsonOutput", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\nHelmMetricsInsightDriver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HelmMetricsInsightDriver.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/HelmMetricsInsightDriver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Extensions.kt\ncom/fasterxml/jackson/module/kotlin/ExtensionsKt\n*L\n1#1,70:1\n1368#2:71\n1454#2,5:72\n1611#2,9:80\n1863#2:89\n1864#2:91\n1620#2:92\n1#3:77\n1#3:90\n50#4:78\n43#4:79\n*S KotlinDebug\n*F\n+ 1 HelmMetricsInsightDriver.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/HelmMetricsInsightDriver\n*L\n17#1:71\n17#1:72,5\n58#1:80,9\n58#1:89\n58#1:91\n58#1:92\n58#1:90\n56#1:78\n56#1:79\n*E\n"})
public final class HelmMetricsInsightDriver {
    @NotNull
    private final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);

    @Inject
    public HelmMetricsInsightDriver() {
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getAllHelmStatusMetric(@NotNull Continuation<? super List<HelmReleaseModel>> $completion) {
        if (!($completion instanceof getAllHelmStatusMetric.1)) ** GOTO lbl-1000
        var12_2 = $completion;
        if ((var12_2.label & -2147483648) != 0) {
            var12_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ HelmMetricsInsightDriver this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAllHelmStatusMetric((Continuation<? super List<HelmReleaseModel>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var13_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_5 = new String[]{BuiltinSolution.HUB.getSolutionName(), BuiltinSolution.CAPIG.getSolutionName()};
                $this$flatMap$iv = CollectionsKt.listOf((Object[])var2_5);
                $i$f$flatMap = false;
                var4_7 = $this$flatMap$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$flatMapTo = false;
                var7_10 = $this$flatMapTo$iv$iv.iterator();
lbl19:
                // 2 sources

                while (var7_10.hasNext()) {
                    element$iv$iv = var7_10.next();
                    it = (String)element$iv$iv;
                    $i$a$-flatMap-HelmMetricsInsightDriver$getAllHelmStatusMetric$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = destination$iv$iv;
                    $continuation.L$2 = var7_10;
                    $continuation.label = 1;
                    v0 = HelmMetricsInsightDriver.getHelmStatus$default(this, it, null, (Continuation)$continuation, 2, null);
                    if (v0 == var13_4) {
                        return var13_4;
                    }
                    ** GOTO lbl41
                }
                break;
            }
            case 1: {
                $i$f$flatMap = false;
                $i$f$flatMapTo = false;
                $i$a$-flatMap-HelmMetricsInsightDriver$getAllHelmStatusMetric$2 = false;
                var7_10 = (Iterator<T>)$continuation.L$2;
                destination$iv$iv = (Collection)$continuation.L$1;
                this = (HelmMetricsInsightDriver)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl41:
                // 2 sources

                list$iv$iv = (List)v0;
                CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
                ** GOTO lbl19
            }
        }
        return (List)destination$iv$iv;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object getHelmStatus(String releaseName, String namespace, Continuation<? super List<HelmReleaseModel>> $completion) {
        Object object;
        Object object2;
        Object $this$getHelmStatus_u24lambda_u241;
        Object object3 = new String[]{"/usr/local/bin/helm", "history", releaseName, "--namespace", namespace, "-o", "json"};
        List command = CollectionsKt.listOf((Object[])object3);
        object3 = this;
        try {
            $this$getHelmStatus_u24lambda_u241 = (HelmMetricsInsightDriver)object3;
            boolean bl = false;
            $this$getHelmStatus_u24lambda_u241 = Result.constructor-impl((Object)super.executeCommand(command));
        }
        catch (Throwable bl) {
            $this$getHelmStatus_u24lambda_u241 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object3 = $this$getHelmStatus_u24lambda_u241;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object3);
        if (throwable != null) {
            $this$getHelmStatus_u24lambda_u241 = throwable;
            Object[] it = $this$getHelmStatus_u24lambda_u241;
            boolean bl = false;
            this.logger.error((Throwable)it, (Function0)new Function0<Object>(releaseName){
                final /* synthetic */ String $releaseName;
                {
                    this.$releaseName = $releaseName;
                    super(0);
                }

                public final Object invoke() {
                    return "Failed to retrieve Helm history for release '" + this.$releaseName + "'";
                }
            });
        }
        if (Result.isSuccess-impl((Object)object3)) {
            Object it;
            $this$getHelmStatus_u24lambda_u241 = object3;
            try {
                it = $this$getHelmStatus_u24lambda_u241;
                String it2 = (String)it;
                boolean bl = false;
                it = Result.constructor-impl(this.parseHelmHistoryJson(it2));
            }
            catch (Throwable throwable2) {
                it = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable2));
            }
            object2 = it;
        } else {
            object2 = Result.constructor-impl((Object)object3);
        }
        object3 = object2;
        Throwable throwable3 = Result.exceptionOrNull-impl((Object)object3);
        if (throwable3 == null) {
            object = object3;
        } else {
            Throwable it = throwable3;
            boolean bl = false;
            object = CollectionsKt.emptyList();
        }
        return object;
    }

    static /* synthetic */ Object getHelmStatus$default(HelmMetricsInsightDriver helmMetricsInsightDriver, String string, String string2, Continuation continuation, int n, Object object) {
        if ((n & 2) != 0) {
            string2 = "default";
        }
        return helmMetricsInsightDriver.getHelmStatus(string, string2, (Continuation<? super List<HelmReleaseModel>>)continuation);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final String executeCommand(List<String> command) {
        String string;
        Object object;
        Object $this$executeCommand_u24lambda_u245 = object = new ProcessBuilder(command).redirectErrorStream(true).start();
        int n = 0;
        ((Process)$this$executeCommand_u24lambda_u245).waitFor();
        InputStream inputStream = ((Process)object).getInputStream();
        Intrinsics.checkNotNullExpressionValue((Object)inputStream, (String)"getInputStream(...)");
        Closeable closeable = inputStream;
        object = Charsets.UTF_8;
        $this$executeCommand_u24lambda_u245 = new InputStreamReader((InputStream)closeable, (Charset)object);
        n = 8192;
        closeable = $this$executeCommand_u24lambda_u245 instanceof BufferedReader ? (BufferedReader)$this$executeCommand_u24lambda_u245 : new BufferedReader((Reader)$this$executeCommand_u24lambda_u245, n);
        object = null;
        try {
            BufferedReader it = (BufferedReader)closeable;
            boolean bl = false;
            string = TextStreamsKt.readText((Reader)it);
        }
        catch (Throwable throwable) {
            object = throwable;
            throw throwable;
        }
        finally {
            CloseableKt.closeFinally((Closeable)closeable, (Throwable)object);
        }
        return string;
    }

    /*
     * WARNING - void declaration
     */
    private final List<HelmReleaseModel> parseHelmHistoryJson(String jsonOutput) {
        Object object;
        Object $this$parseHelmHistoryJson_u24lambda_u248;
        Object object2 = this;
        try {
            void $this$mapNotNullTo$iv$iv;
            ObjectMapper objectMapper;
            $this$parseHelmHistoryJson_u24lambda_u248 = object2;
            boolean bl = false;
            ObjectMapper $this$readValue$iv = objectMapper = ExtensionsKt.jacksonObjectMapper();
            boolean $i$f$readValue = false;
            boolean $i$f$jacksonTypeRef22 = false;
            List jsonNodes = (List)$this$readValue$iv.readValue(jsonOutput, (TypeReference)new TypeReference<List<? extends JsonNode>>(){});
            Iterable $this$mapNotNull$iv = jsonNodes;
            boolean $i$f$mapNotNull = false;
            Iterable $i$f$jacksonTypeRef22 = $this$mapNotNull$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$mapNotNullTo = false;
            void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
            boolean $i$f$forEach = false;
            Iterator iterator = $this$forEach$iv$iv$iv.iterator();
            while (iterator.hasNext()) {
                HelmReleaseModel helmReleaseModel;
                String string;
                Object element$iv$iv$iv;
                Object element$iv$iv = element$iv$iv$iv = iterator.next();
                boolean bl2 = false;
                JsonNode node = (JsonNode)element$iv$iv;
                boolean bl3 = false;
                JsonNode jsonNode = node.get("chart");
                String string2 = string = jsonNode != null ? jsonNode.asText() : null;
                if (string2 == null) {
                    helmReleaseModel = null;
                } else {
                    String string3;
                    Intrinsics.checkNotNull((Object)string2);
                    String string4 = string;
                    JsonNode jsonNode2 = node.get("app_version");
                    String string5 = string = jsonNode2 != null ? jsonNode2.asText() : null;
                    if (string5 == null) {
                        string3 = "Unknown";
                    } else {
                        Intrinsics.checkNotNull((Object)string5);
                        string3 = string;
                    }
                    JsonNode jsonNode3 = node.get("status");
                    String string6 = string = jsonNode3 != null ? jsonNode3.asText() : null;
                    if (string6 == null) {
                        HelmReleaseModel helmReleaseModel2;
                        helmReleaseModel = helmReleaseModel2 = null;
                    } else {
                        String string7;
                        Intrinsics.checkNotNull((Object)string6);
                        String string8 = string;
                        JsonNode jsonNode4 = node.get("description");
                        String string9 = string = jsonNode4 != null ? jsonNode4.asText() : null;
                        if (string9 == null) {
                            string7 = "";
                        } else {
                            Intrinsics.checkNotNull((Object)string9);
                            string7 = string;
                        }
                        String string10 = string7;
                        String string11 = string8;
                        String string12 = string3;
                        String string13 = string4;
                        helmReleaseModel = new HelmReleaseModel(string13, string12, string11, string10);
                    }
                }
                if (helmReleaseModel == null) continue;
                HelmReleaseModel it$iv$iv = helmReleaseModel;
                boolean bl4 = false;
                destination$iv$iv.add(it$iv$iv);
            }
            $this$parseHelmHistoryJson_u24lambda_u248 = Result.constructor-impl((Object)((List)destination$iv$iv));
        }
        catch (Throwable bl) {
            $this$parseHelmHistoryJson_u24lambda_u248 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object2 = $this$parseHelmHistoryJson_u24lambda_u248;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
        if (throwable != null) {
            Object it = $this$parseHelmHistoryJson_u24lambda_u248 = throwable;
            boolean bl = false;
            this.logger.error((Throwable)it, (Function0)parseHelmHistoryJson.2.1.INSTANCE);
        }
        Throwable throwable2 = Result.exceptionOrNull-impl((Object)object2);
        if (throwable2 == null) {
            object = object2;
        } else {
            Throwable it = throwable2;
            boolean bl = false;
            object = CollectionsKt.emptyList();
        }
        return (List)object;
    }

    public static final /* synthetic */ Object access$getHelmStatus(HelmMetricsInsightDriver $this, String releaseName, String namespace, Continuation $completion) {
        return $this.getHelmStatus(releaseName, namespace, (Continuation<? super List<HelmReleaseModel>>)$completion);
    }
}

