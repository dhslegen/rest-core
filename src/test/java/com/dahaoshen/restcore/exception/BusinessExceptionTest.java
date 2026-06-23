package com.dahaoshen.restcore.exception;

import com.dahaoshen.restcore.code.ResponseCode;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class BusinessExceptionTest {

    @Test
    void 默认码为FAIL() {
        BusinessException e = new BusinessException("出错了");
        assertThat(e.getCode()).isEqualTo(ResponseCode.FAIL.getCode());
        assertThat(e.getMessage()).isEqualTo("出错了");
    }

    @Test
    void 占位符格式化() {
        BusinessException e = new BusinessException("fid {}: {}", 42, "boom");
        assertThat(e.getMessage()).isEqualTo("fid 42: boom");
    }

    @Test
    void 由CodeMsg构建() {
        BusinessException e = new BusinessException(ResponseCode.NOT_FOUND);
        assertThat(e.getCode()).isEqualTo(404);
        assertThat(e.getMessage()).isEqualTo("请求资源不存在");
    }

    @Test
    void 指定码与消息() {
        BusinessException e = new BusinessException(403, "禁止");
        assertThat(e.getCode()).isEqualTo(403);
    }
}
