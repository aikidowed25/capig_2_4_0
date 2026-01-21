/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.facebook.business.cloudbridge.infra.solutions.updates.JobExecuteUpdateService
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.io.ByteStreamsKt
 *  kotlin.io.CloseableKt
 *  kotlin.io.TextStreamsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Charsets
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws;

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.infra.solutions.updates.JobExecuteUpdateService;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.JobExecuteUpdateImp;
import io.vertx.core.json.JsonObject;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.URI;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@CoverageIgnore(reason="Cloud Dependency")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J&\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\r0\fH\u0002J\u0016\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0010\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/JobExecuteUpdateImp;", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/JobExecuteUpdateService;", "()V", "downloadFile", "", "fileUrl", "", "targetPath", "Ljava/nio/file/Path;", "executePythonScript", "scriptPath", "envVars", "", "", "run", "environmentVariables", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
@SourceDebugExtension(value={"SMAP\nJobExecuteUpdateImp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobExecuteUpdateImp.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/JobExecuteUpdateImp\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,54:1\n1#2:55\n216#3,2:56\n*S KotlinDebug\n*F\n+ 1 JobExecuteUpdateImp.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/JobExecuteUpdateImp\n*L\n40#1:56,2\n*E\n"})
public final class JobExecuteUpdateImp
implements JobExecuteUpdateService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public JobExecuteUpdateImp() {
    }

    @Nullable
    public Object run(@NotNull String environmentVariables, @NotNull Continuation<? super Unit> $completion) {
        String fileUrl = "https://conversions-api-gateway-release-production.s3.us-west-2.amazonaws.com/infra-lifecycle/scripts/infra_management_code_build_init.py";
        Path targetPath = Paths.get("/tmp/trigger_update_init.py", new String[0]);
        logger.info((Function0)run.2.INSTANCE);
        Intrinsics.checkNotNull((Object)targetPath);
        this.downloadFile(fileUrl, targetPath);
        logger.info((Function0)run.3.INSTANCE);
        Map envVarsMap = new JsonObject(environmentVariables).getMap();
        String string = ((Object)targetPath).toString();
        Intrinsics.checkNotNull((Object)envVarsMap);
        this.executePythonScript(string, envVarsMap);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final void downloadFile(String fileUrl, Path targetPath) {
        Closeable closeable = new URI(fileUrl).toURL().openStream();
        Throwable throwable = null;
        try {
            long l;
            InputStream inputStream = (InputStream)closeable;
            boolean bl = false;
            OpenOption[] openOptionArray = new OpenOption[]{};
            OutputStream outputStream = Files.newOutputStream(targetPath, Arrays.copyOf(openOptionArray, openOptionArray.length));
            Intrinsics.checkNotNullExpressionValue((Object)outputStream, (String)"newOutputStream(...)");
            Closeable closeable2 = outputStream;
            Throwable throwable2 = null;
            try {
                OutputStream outputStream2 = (OutputStream)closeable2;
                boolean bl2 = false;
                Intrinsics.checkNotNull((Object)inputStream);
                l = ByteStreamsKt.copyTo$default((InputStream)inputStream, (OutputStream)outputStream2, (int)0, (int)2, null);
            }
            catch (Throwable throwable3) {
                throwable2 = throwable3;
                throw throwable3;
            }
            finally {
                CloseableKt.closeFinally((Closeable)closeable2, (Throwable)throwable2);
            }
            long l2 = l;
        }
        catch (Throwable throwable4) {
            throwable = throwable4;
            throw throwable4;
        }
        finally {
            CloseableKt.closeFinally((Closeable)closeable, (Throwable)throwable);
        }
    }

    private final void executePythonScript(String scriptPath, Map<String, ? extends Object> envVars) {
        try {
            String[] stringArray = new String[]{"python3", scriptPath};
            ProcessBuilder processBuilder = new ProcessBuilder(stringArray);
            Map<String, String> environment = processBuilder.environment();
            Map<String, ? extends Object> $this$forEach$iv = envVars;
            boolean $i$f$forEach22 = false;
            Object object = $this$forEach$iv.entrySet().iterator();
            while (object.hasNext()) {
                Map.Entry<String, ? extends Object> element$iv;
                Map.Entry<String, ? extends Object> entry = element$iv = object.next();
                boolean bl = false;
                String key = entry.getKey();
                Object value = entry.getValue();
                Intrinsics.checkNotNull(environment);
                environment.put(key, String.valueOf(value));
            }
            Process process = processBuilder.start();
            InputStream inputStream = process.getInputStream();
            Intrinsics.checkNotNullExpressionValue((Object)inputStream, (String)"getInputStream(...)");
            InputStream $i$f$forEach22 = inputStream;
            object = Charsets.UTF_8;
            Object object2 = new InputStreamReader($i$f$forEach22, (Charset)object);
            int n = 8192;
            TextStreamsKt.readText((Reader)(object2 instanceof BufferedReader ? (BufferedReader)object2 : new BufferedReader((Reader)object2, n)));
            InputStream inputStream2 = process.getErrorStream();
            Intrinsics.checkNotNullExpressionValue((Object)inputStream2, (String)"getErrorStream(...)");
            object = inputStream2;
            object2 = Charsets.UTF_8;
            Reader reader = new InputStreamReader((InputStream)object, (Charset)object2);
            int n2 = 8192;
            String errorOutput = TextStreamsKt.readText((Reader)(reader instanceof BufferedReader ? (BufferedReader)reader : new BufferedReader(reader, n2)));
            if (((CharSequence)errorOutput).length() > 0) {
                logger.error((Function0)new Function0<Object>(errorOutput){
                    final /* synthetic */ String $errorOutput;
                    {
                        this.$errorOutput = $errorOutput;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Error during script execution: " + this.$errorOutput;
                    }
                });
            }
            int exitCode = process.waitFor();
            logger.info((Function0)new Function0<Object>(exitCode){
                final /* synthetic */ int $exitCode;
                {
                    this.$exitCode = $exitCode;
                    super(0);
                }

                public final Object invoke() {
                    return "Script executed with exit code: " + this.$exitCode;
                }
            });
        }
        catch (Exception e) {
            logger.error((Function0)new Function0<Object>(e){
                final /* synthetic */ Exception $e;
                {
                    this.$e = $e;
                    super(0);
                }

                public final Object invoke() {
                    return "An error occurred while executing the Python script: " + this.$e.getMessage();
                }
            });
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/JobExecuteUpdateImp$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

