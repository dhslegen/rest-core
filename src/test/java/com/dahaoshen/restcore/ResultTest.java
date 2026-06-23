package com.dahaoshen.restcore;

import com.dahaoshen.restcore.exception.BusinessException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ResultTest {

    @Test
    void ok携带数据() {
        Result<String> r = Result.ok("hi");
        assertThat(r.getCode()).isEqualTo(0);
        assertThat(r.getData()).isEqualTo("hi");
        assertThat(r.isSuccess()).isTrue();
    }

    @Test
    void fail与isError() {
        Result<Object> r = Result.fail("坏了");
        assertThat(r.isError()).isTrue();
        assertThat(r.getCode()).isEqualTo(1);
    }

    @Test
    void check失败抛BusinessException() {
        Result<Object> r = Result.fail(404, "没找到");
        assertThatThrownBy(r::check).isInstanceOf(BusinessException.class)
                .hasMessage("没找到");
    }

    @Test
    void getCheckedData成功返回数据() {
        assertThat(Result.ok("v").getCheckedData()).isEqualTo("v");
    }
}
