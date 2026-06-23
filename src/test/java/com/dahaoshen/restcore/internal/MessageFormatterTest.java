package com.dahaoshen.restcore.internal;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class MessageFormatterTest {

    @Test
    void 占位符依次替换() {
        assertThat(MessageFormatter.format("a={}, b={}", 1, 2)).isEqualTo("a=1, b=2");
    }

    @Test
    void 参数不足保留占位符() {
        assertThat(MessageFormatter.format("a={}, b={}", 1)).isEqualTo("a=1, b={}");
    }

    @Test
    void 参数多于占位符忽略多余() {
        assertThat(MessageFormatter.format("a={}", 1, 2)).isEqualTo("a=1");
    }

    @Test
    void null参数渲染为null字符串() {
        assertThat(MessageFormatter.format("v={}", (Object) null)).isEqualTo("v=null");
    }

    @Test
    void 无参数返回原串() {
        assertThat(MessageFormatter.format("plain")).isEqualTo("plain");
        assertThat(MessageFormatter.format(null)).isNull();
    }
}
