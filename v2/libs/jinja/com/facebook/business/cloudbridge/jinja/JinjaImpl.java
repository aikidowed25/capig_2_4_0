/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.jinja.Jinja
 *  com.hubspot.jinjava.Jinjava
 *  com.hubspot.jinjava.lib.filter.Filter
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.jinja;

import com.facebook.business.cloudbridge.jinja.DefaultValueFilter;
import com.facebook.business.cloudbridge.jinja.EpochToRfc3339Filter;
import com.facebook.business.cloudbridge.jinja.Hash256Filter;
import com.facebook.business.cloudbridge.jinja.Jinja;
import com.facebook.business.cloudbridge.jinja.JinjaImpl;
import com.facebook.business.cloudbridge.jinja.ListFilter;
import com.facebook.business.cloudbridge.jinja.ListHash256Filter;
import com.hubspot.jinjava.Jinjava;
import com.hubspot.jinjava.lib.filter.Filter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J2\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u001c\u0010\t\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000b\u0018\u00010\nH\u0002J.\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u001c\u0010\t\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000b\u0018\u00010\nH\u0016J(\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0007H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/jinja/JinjaImpl;", "Lcom/facebook/business/cloudbridge/jinja/Jinja;", "()V", "logger", "Lmu/KLogger;", "getContext", "", "", "", "contextList", "", "Lkotlin/Pair;", "render", "schema", "contextMap", "", "validateTemplateInput", "", "template", "Companion", "signals.cloudbridge.v2.libs.jinja.jar-java17"})
@SourceDebugExtension(value={"SMAP\nJinjaImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JinjaImpl.kt\ncom/facebook/business/cloudbridge/jinja/JinjaImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,90:1\n1863#2,2:91\n1863#2,2:93\n216#3,2:95\n*S KotlinDebug\n*F\n+ 1 JinjaImpl.kt\ncom/facebook/business/cloudbridge/jinja/JinjaImpl\n*L\n46#1:91,2\n60#1:93,2\n81#1:95,2\n*E\n"})
public final class JinjaImpl
implements Jinja {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    @NotNull
    private static final Jinjava jinjava = new Jinjava();
    @NotNull
    private static final Set<String> BLOCKED_TEMPLATE_PATTERNS;

    @Inject
    public JinjaImpl() {
        jinjava.registerFilter((Filter)new EpochToRfc3339Filter());
        jinjava.registerFilter((Filter)new DefaultValueFilter());
        jinjava.registerFilter((Filter)new Hash256Filter());
        jinjava.registerFilter((Filter)new ListFilter());
        jinjava.registerFilter((Filter)new ListHash256Filter());
    }

    private final void validateTemplateInput(String template) {
        this.logger.debug((Function0)validateTemplateInput.1.INSTANCE);
        Iterable $this$forEach$iv = BLOCKED_TEMPLATE_PATTERNS;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            String pattern = (String)element$iv;
            boolean bl = false;
            if (!StringsKt.contains((CharSequence)template, (CharSequence)pattern, (boolean)true)) continue;
            this.logger.warn((Function0)new Function0<Object>(pattern){
                final /* synthetic */ String $pattern;
                {
                    this.$pattern = $pattern;
                    super(0);
                }

                public final Object invoke() {
                    return "Blocked template injection attempt: template contains dangerous pattern '" + this.$pattern + "'";
                }
            });
            throw new SecurityException("Template contains blocked pattern for security: " + pattern);
        }
        this.logger.debug((Function0)validateTemplateInput.3.INSTANCE);
    }

    private final Map<String, Object> getContext(List<? extends Pair<String, ? extends Object>> contextList) {
        Map context;
        block1: {
            context = new LinkedHashMap();
            List<? extends Pair<String, ? extends Object>> list = contextList;
            if (list == null) break block1;
            Iterable $this$forEach$iv = list;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                Pair pair = (Pair)element$iv;
                boolean bl = false;
                String name = (String)pair.component1();
                Object obj = pair.component2();
                if (obj == null) continue;
                context.put(name, obj);
            }
        }
        return context;
    }

    @NotNull
    public String render(@NotNull String schema, @Nullable List<? extends Pair<String, ? extends Object>> contextList) {
        Intrinsics.checkNotNullParameter((Object)schema, (String)"schema");
        this.validateTemplateInput(schema);
        String string = jinjava.render(schema, this.getContext(contextList));
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"render(...)");
        return string;
    }

    @NotNull
    public String render(@NotNull String schema, @Nullable Map<String, ? extends Object> contextMap) {
        Intrinsics.checkNotNullParameter((Object)schema, (String)"schema");
        this.validateTemplateInput(schema);
        Map context = new LinkedHashMap();
        Map<String, ? extends Object> map = contextMap;
        if (map != null) {
            Map<String, ? extends Object> $this$forEach$iv = map;
            boolean $i$f$forEach = false;
            Iterator<Map.Entry<String, ? extends Object>> iterator = $this$forEach$iv.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry<String, ? extends Object> element$iv;
                Map.Entry<String, ? extends Object> entry = element$iv = iterator.next();
                boolean bl = false;
                String name = entry.getKey();
                Object obj = entry.getValue();
                if (obj == null) continue;
                context.put(name, obj);
            }
        }
        String string = jinjava.render(schema, context);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"render(...)");
        return string;
    }

    static {
        Object[] objectArray = new String[]{"____int3rpr3t3r____", "getClass", "forName", "newInstance", "getRuntime", "getDeclaringClass", "getClassLoader", "exec", "getMethod", "invoke"};
        BLOCKED_TEMPLATE_PATTERNS = SetsKt.setOf((Object[])objectArray);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/jinja/JinjaImpl$Companion;", "", "()V", "BLOCKED_TEMPLATE_PATTERNS", "", "", "jinjava", "Lcom/hubspot/jinjava/Jinjava;", "signals.cloudbridge.v2.libs.jinja.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

