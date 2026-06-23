# rest-core

REST 项目通用核心：`Result` 响应包装 + `CodeMsg`/`ResponseCode` 编码 + `BusinessException`。

为 REST 项目与配套代码生成器提供**稳定、不与具体项目耦合**的包名（`com.dahaoshen.restcore`）。
仅依赖 Lombok（编译期）与 Jackson（optional，仅 `@JsonIgnore`），无 Spring、无 Hutool 运行时依赖。

## 引入

```xml
<dependency>
    <groupId>com.dahaoshen</groupId>
    <artifactId>rest-core</artifactId>
    <version>1.0.0</version>
</dependency>
```

## 用法

### 统一响应 Result

```java
Result<User> ok = Result.ok(user);          // code=0
Result<Void> fail = Result.fail("操作失败");  // code=1
Result<Void> nf = Result.fail(ResponseCode.NOT_FOUND);

if (ok.isSuccess()) { ... }
User u = ok.getCheckedData();   // 失败则抛 BusinessException
```

### 错误码 CodeMsg / ResponseCode

内置通用码 `SUCCESS(0)`/`FAIL(1)` + HTTP 语义码 `400/401/403/404/405/500`。
业务码自行实现 `CodeMsg` 扩展：

```java
public enum OrderCode implements CodeMsg {
    STOCK_NOT_ENOUGH(600001, "库存不足");
    // ... getCode()/getMsg()
}
```

### 业务异常 BusinessException

```java
throw new BusinessException("订单 {} 不存在", orderId);   // {} 占位符
throw new BusinessException(ResponseCode.FORBIDDEN);
throw new BusinessException(600001, "库存不足");
```

## License

Apache-2.0
