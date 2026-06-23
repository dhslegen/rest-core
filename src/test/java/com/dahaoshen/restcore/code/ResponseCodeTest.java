package com.dahaoshen.restcore.code;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ResponseCodeTest {

    @Test
    void 码值契约() {
        assertThat(ResponseCode.SUCCESS.getCode()).isEqualTo(0);
        assertThat(ResponseCode.FAIL.getCode()).isEqualTo(1);
        assertThat(ResponseCode.NOT_FOUND.getCode()).isEqualTo(404);
        assertThat(ResponseCode.SERVER_ERROR.getMsg()).isEqualTo("服务器内部错误");
    }

    @Test
    void 实现CodeMsg() {
        CodeMsg cm = ResponseCode.BAD_REQUEST;
        assertThat(cm.getCode()).isEqualTo(400);
    }
}
