/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.databind.JsonNode
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  kotlin.Metadata
 *  kotlin.io.CloseableKt
 *  kotlin.io.TextStreamsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.infra.core.impl.cloudrun;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.Closeable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/cloudrun/OllamaParser;", "", "()V", "mapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "parse", "", "content", "Ljava/io/InputStream;", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nOllamaParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OllamaParser.kt\ncom/facebook/business/cloudbridge/infra/core/impl/cloudrun/OllamaParser\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,35:1\n1#2:36\n*E\n"})
public final class OllamaParser {
    @NotNull
    private final ObjectMapper mapper = new ObjectMapper();

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @NotNull
    public final String parse(@NotNull InputStream content) {
        String string;
        Intrinsics.checkNotNullParameter((Object)content, (String)"content");
        Closeable closeable = new InputStreamReader(content, StandardCharsets.UTF_8);
        Throwable throwable = null;
        try {
            InputStreamReader it = (InputStreamReader)closeable;
            boolean bl = false;
            string = TextStreamsKt.readText((Reader)it);
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            CloseableKt.closeFinally((Closeable)closeable, (Throwable)throwable);
        }
        String contentString = string;
        JsonNode jsonNode = this.mapper.readTree(contentString);
        if (jsonNode.get("done") == null || jsonNode.get("response") == null) {
            throw new Exception("Error parsing Ollama response: " + content + ". Incomplete payload. " + jsonNode + ", " + contentString);
        }
        if (!jsonNode.get("done").asBoolean()) {
            throw new Exception("Error parsing Ollama response: " + content + ". Response is not complete");
        }
        String string2 = jsonNode.get("response").asText();
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"asText(...)");
        return string2;
    }
}

