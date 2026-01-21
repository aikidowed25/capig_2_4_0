/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.hubspot.jinjava.interpret.JinjavaInterpreter
 *  com.hubspot.jinjava.lib.filter.Filter
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.jinja;

import com.facebook.business.cloudbridge.jinja.UtilsKt;
import com.hubspot.jinjava.interpret.JinjavaInterpreter;
import com.hubspot.jinjava.lib.filter.Filter;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J9\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\n0\t\"\u0004\u0018\u00010\nH\u0016\u00a2\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\nH\u0016\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/jinja/ListHash256Filter;", "Lcom/hubspot/jinjava/lib/filter/Filter;", "()V", "filter", "", "value", "interpreter", "Lcom/hubspot/jinjava/interpret/JinjavaInterpreter;", "args", "", "", "(Ljava/lang/Object;Lcom/hubspot/jinjava/interpret/JinjavaInterpreter;[Ljava/lang/String;)Ljava/lang/Object;", "getName", "signals.cloudbridge.v2.libs.jinja.jar-java17"})
public final class ListHash256Filter
implements Filter {
    @NotNull
    public String getName() {
        return "hash256_list";
    }

    @NotNull
    public Object filter(@Nullable Object value, @Nullable JinjavaInterpreter interpreter, String ... args) {
        Intrinsics.checkNotNullParameter((Object)args, (String)"args");
        if (value == null) {
            return "[]";
        }
        Object list = "";
        if (value instanceof List) {
            list = (String)list + "[";
            Iterator iterator = ((Iterable)value).iterator();
            int n = 0;
            while (iterator.hasNext()) {
                int index = n++;
                Object item = iterator.next();
                list = (String)list + "\"" + UtilsKt.hash256(String.valueOf(item)) + "\"";
                if (index == CollectionsKt.getLastIndex((List)((List)value))) continue;
                list = (String)list + ",";
            }
            list = (String)list + "]";
        }
        if (((CharSequence)list).length() == 0) {
            list = "[]";
        }
        return list;
    }
}

