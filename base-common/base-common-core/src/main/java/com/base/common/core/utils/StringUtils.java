package com.base.common.core.utils;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.lang.Validator;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.text.AntPathMatcher;
import cn.hutool.core.text.StrPool;
import cn.hutool.core.util.*;
import cn.hutool.extra.emoji.EmojiUtil;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 字符串工具类扩展，提供空值处理、类型转换、安全过滤及格式化等功能。
 */
@SuppressWarnings("ALL")
public class StringUtils extends StrUtil {

    private StringUtils() {
        throw new UnsupportedOperationException("工具类不允许实例化");
    }

    public static final String NULL_STR = "null";

    // SQL 注入检测正则，匹配常见危险关键字
    private static final String SQL_REGEX = "('s*|or\\s+s*|;\\s*|drop\\s|grant\\s|set\\s|collate\\s|drop\\s|alter\\s|call\\s|declare\\s|create\\s|drop\\s|select\\s|truncate\\s|insert\\s|delete\\s|update\\s)";

    private static final AntPathMatcher ANT_PATH_MATCHER = new AntPathMatcher();

    /**
     * 如果值为 null 则返回默认值，否则返回原值。
     */
    public static <T> T nvl(T value, T defaultValue) {
        return value != null ? value : defaultValue;
    }

    /**
     * 判断字符串是否为空、"null" 或 "undefined"（忽略大小写）。
     */
    public static boolean isNullOrUndefined(String str) {
        return isBlank(str) || NULL_STR.equalsIgnoreCase(str) || "undefined".equalsIgnoreCase(str);
    }

    /**
     * 判断字符串是否包含有效文本（非空白）。
     */
    public static boolean hasText(String str) {
        return isNotBlank(str);
    }

    /**
     * 去除字符串两端空白，若为 null 则返回空串。
     */
    public static String trim(String str) {
        return StrUtil.trimToEmpty(str);
    }

    /**
     * 判断对象是否为 null。
     */
    public static boolean isNull(Object object) {
        return ObjectUtil.isNull(object);
    }

    /**
     * 判断对象是否不为 null。
     */
    public static boolean isNotNull(Object object) {
        return !isNull(object);
    }

    /**
     * 判断对象是否为数组类型。
     */
    public static boolean isArray(Object object) {
        return ArrayUtil.isArray(object);
    }

    /**
     * 判断集合是否为空。
     */
    public static boolean isEmpty(Collection<?> coll) {
        return CollUtil.isEmpty(coll);
    }

    /**
     * 判断集合是否不为空。
     */
    public static boolean isNotEmpty(Collection<?> coll) {
        return !isEmpty(coll);
    }

    /**
     * 判断 Map 是否为空。
     */
    public static boolean isEmpty(Map<?, ?> map) {
        return MapUtil.isEmpty(map);
    }

    /**
     * 判断 Map 是否不为空。
     */
    public static boolean isNotEmpty(Map<?, ?> map) {
        return !isEmpty(map);
    }

    /**
     * 判断对象数组是否为空。
     */
    public static boolean isEmpty(Object[] objects) {
        return ArrayUtil.isEmpty(objects);
    }

    /**
     * 判断对象数组是否不为空。
     */
    public static boolean isNotEmpty(Object[] objects) {
        return !isEmpty(objects);
    }

    /**
     * 强制类型转换。
     */
    @SuppressWarnings("unchecked")
    public static <T> T cast(Object obj) {
        return (T) obj;
    }

    /**
     * 将分隔符分割的字符串转换为 Long 列表，空串返回空列表。
     */
    public static List<Long> splitToLong(String str, String separator) {
        if (isBlank(str)) {
            return Collections.emptyList();
        }
        return split(str, separator).stream()
                .map(Convert::toLong)
                .collect(Collectors.toList());
    }

    /**
     * 将分隔符分割的字符串转换为 Integer 列表，空串返回空列表。
     */
    public static List<Integer> splitToInt(String str, String separator) {
        if (isBlank(str)) {
            return Collections.emptyList();
        }
        return split(str, separator).stream()
                .map(Convert::toInt)
                .collect(Collectors.toList());
    }

    /**
     * 将集合元素用逗号连接成字符串。
     */
    public static String joinComma(Collection<?> coll) {
        return CollUtil.join(coll, StrPool.COMMA);
    }

    /**
     * 格式化字符串模板，若参数为空或模板为空则直接返回模板。
     */
    public static String format(String template, Object... params) {
        if (ArrayUtil.isEmpty(params) || isEmpty(template)) {
            return template;
        }
        return StrUtil.format(template, params);
    }

    /**
     * 将字符串转换为下划线命名格式。
     */
    public static String toUnderScoreCase(String str) {
        return toUnderlineCase(str);
    }

    /**
     * 将字符串转换为首字母大写的驼峰命名格式。
     */
    public static String convertToCamelCase(String name) {
        return StrUtil.upperFirst(StrUtil.toCamelCase(name));
    }

    /**
     * 左侧填充字符串：若长度不足则补字符，若超长则截取末尾，若为 null 则全补字符。
     */
    public static String padl(final String str, final int size, final char padChar) {
        if (str == null) {
            return StrUtil.repeat(padChar, size);
        }
        int len = str.length();
        if (len > size) {
            return str.substring(len - size);
        } else if (len < size) {
            return StrUtil.padPre(str, size, padChar);
        }
        return str;
    }

    /**
     * 左侧填充数字字符串，使用 '0' 补齐至指定长度。
     */
    public static String padl(final Number num, final int size) {
        return padl(num.toString(), size, '0');
    }

    /**
     * 提取最后一个闭合标签之间的内容，若未找到或参数无效则返回 "null"。
     */
    public static String substringBetweenLast(final String str, final String open, final String close) {
        if (isBlank(str) || isBlank(open) || isBlank(close)) {
            return NULL_STR;
        }
        final int start = str.indexOf(open);
        if (start != INDEX_NOT_FOUND) {
            final int end = str.lastIndexOf(close);
            if (end != INDEX_NOT_FOUND && end > start) {
                return str.substring(start + open.length(), end);
            }
        }
        return NULL_STR;
    }

    /**
     * 判断链接是否为 HTTP 或 HTTPS 协议。
     */
    public static boolean isHttp(String link) {
        return startWithAny(link, "http://", "https://");
    }

    /**
     * 忽略大小写判断字符串是否在给定字符串数组中。
     */
    public static boolean inStringIgnoreCase(String str, String... strs) {
        if (str != null && strs != null) {
            for (String s : strs) {
                if (str.equalsIgnoreCase(trim(s))) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * 判断集合中是否包含数组中的任意一个字符串。
     */
    public static boolean containsAny(Collection<String> collection, String... array) {
        if (isEmpty(collection) || isEmpty(array)) {
            return false;
        }
        for (String str : array) {
            if (collection.contains(str)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 使用 Ant 路径匹配器判断 URL 是否匹配指定模式。
     */
    public static boolean isMatch(String pattern, String url) {
        return ANT_PATH_MATCHER.match(pattern, url);
    }

    /**
     * 判断字符串是否匹配任一给定的路径模式列表。
     */
    public static boolean matches(String str, List<String> patterns) {
        if (isBlank(str) || CollUtil.isEmpty(patterns)) {
            return false;
        }
        for (String pattern : patterns) {
            if (isMatch(pattern, str)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 检查字符串是否包含 SQL 注入风险关键字，若包含则抛出异常。
     */
    public static void checkSqlInjection(String value) {
        if (isBlank(value)) {
            return;
        }
        if (ReUtil.contains(SQL_REGEX, value.toLowerCase())) {
            throw new IllegalArgumentException("参数包含非法字符，已拦截潜在的 SQL 注入风险：" + value);
        }
    }

    /**
     * 清理 XSS 攻击字符，转义 HTML 标签及危险脚本。
     */
    public static String cleanXss(String value) {
        if (isBlank(value)) {
            return value;
        }
        return value.replaceAll("<", "&lt;")
                .replaceAll(">", "&gt;")
                .replaceAll("\\(", "&#40;")
                .replaceAll("\\)", "&#41;")
                .replaceAll("'", "&#39;")
                .replaceAll("eval\\((.*)\\)", "")
                .replaceAll("[\\\"\\\'][\\s]*javascript:(.*)[\\\"\\\']", "\"\"");
    }

    /**
     * 脱敏手机号，仅保留部分数字。
     */
    public static String maskMobile(String mobile) {
        if (isBlank(mobile) || !Validator.isMobile(mobile)) {
            return mobile;
        }
        return DesensitizedUtil.mobilePhone(mobile);
    }

    /**
     * 脱敏身份证号，保留前 3 位和后 4 位。
     */
    public static String maskIdCard(String idCard) {
        if (isBlank(idCard)) {
            return "";
        }
        return DesensitizedUtil.idCardNum(idCard, 3, 4);
    }

    /**
     * 限制日志字符串长度，超长时截断并附加原始长度信息。
     */
    public static String limitLog(String str, int maxLen) {
        if (str == null) {
            return "null";
        }
        if (str.length() <= maxLen) {
            return str;
        }
        return str.substring(0, maxLen) + "...(len=" + str.length() + ")";
    }

    /**
     * 判断字符串是否包含 Emoji 表情。
     */
    public static boolean hasEmoji(String str) {
        return EmojiUtil.containsEmoji(str);
    }

    /**
     * 移除字符串中的所有 Emoji 表情。
     */
    public static String removeEmoji(String str) {
        return EmojiUtil.removeAllEmojis(str);
    }
}