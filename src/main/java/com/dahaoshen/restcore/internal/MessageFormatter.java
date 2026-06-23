package com.dahaoshen.restcore.internal;

/**
 * 内建 {} 占位符格式化（替换 Hutool CharSequenceUtil.format，借鉴 slf4j 机制）。
 *
 * @author zhaowenhao
 * @since 2026-06-23
 */
public final class MessageFormatter {

    private MessageFormatter() {
    }

    /**
     * 依次用 args 替换 pattern 中的 {}；args 不足则保留剩余 {}，null 渲染为 "null"。
     *
     * @param pattern 含 {} 占位符的模板，可为 null
     * @param args    填充参数
     * @return 格式化结果，pattern 为 null 时返回 null
     */
    public static String format(String pattern, Object... args) {
        if (pattern == null) {
            return null;
        }
        if (args == null || args.length == 0) {
            return pattern;
        }
        StringBuilder sb = new StringBuilder(pattern.length() + 48);
        int argIndex = 0;
        int i = 0;
        while (i < pattern.length()) {
            int j = pattern.indexOf("{}", i);
            if (j == -1 || argIndex >= args.length) {
                sb.append(pattern, i, pattern.length());
                return sb.toString();
            }
            sb.append(pattern, i, j);
            sb.append(args[argIndex] == null ? "null" : String.valueOf(args[argIndex]));
            argIndex++;
            i = j + 2;
        }
        return sb.toString();
    }
}
