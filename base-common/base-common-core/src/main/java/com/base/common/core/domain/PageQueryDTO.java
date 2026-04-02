package com.base.common.core.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.apache.commons.lang3.StringUtils;

import java.io.Serial;
import java.io.Serializable;

/**
 * 分页请求参数基类（支持查询关键字）
 */
@Data
@Schema(description = "分页请求参数")
@EqualsAndHashCode(callSuper = false)
public class PageQueryDTO implements Serializable {

    public static final String DEFAULT_SORT_ORDER = "DESC";

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "搜索关键字", example = "张三")
    @Size(max = 50, message = "搜索关键字长度不能超过 50 个字符")
    private String keyword;

    @Schema(description = "当前页码（默认1）", example = "1")
    @Min(value = 1, message = "页码不能小于1")
    private Integer pageNum = 1;

    @Schema(description = "每页数量（默认10）", example = "10")
    @Min(value = 1, message = "每页数量不能小于1")
    @Max(value = 100, message = "每页数量不能超过100")
    private Integer pageSize = 10;

    @Schema(description = "排序字段（默认不按字段排序）", example = "create_time")
    // 防SQL注入：只允许字母、数字、下划线和点
    @Pattern(regexp = "^[a-zA-Z0-9_.]+$", message = "排序字段格式不合法")
    private String sortField;

    @Schema(description = "排序方式（asc/默认desc）", example = "desc")
    // 防SQL注入：只允许 asc 或 desc（忽略大小写）
    @Pattern(regexp = "(?i)^(asc|desc)$", message = "排序方式只能是 asc 或 desc")
    private String sortOrder = DEFAULT_SORT_ORDER;

    /**
     * 规范化排序方式（统一返回全大写或全小写，方便后续 SQL 拼接）
     */
    public String getSortOrder() {
        if (StringUtils.isBlank(sortOrder)) {
            return null;
        }
        return sortOrder.toUpperCase();
    }

    /**
     * 获取去除首尾空格的搜索关键字
     * 若关键字为空或空白，则返回 null
     */
    public String getKeyword() {
        if (StringUtils.isBlank(keyword)) {
            return null;
        }
        return keyword.trim();
    }

    /**
     * 获取需要的偏移量
     */
    @Schema(hidden = true)
    public int getOffset() {
        return (pageNum - 1) * pageSize;
    }

    /**
     * 获取适用于 SQL LIKE 查询的转义关键字
     * 自动处理 %, _, \ 等特殊字符以防止 SQL 注入或匹配错误
     * @return 转义后的关键字，若原关键字为空则返回 null
     */
    @Schema(hidden = true)
    public String getLikeKeyword() {
        String cleanKeyword = getKeyword();
        if (cleanKeyword == null) {
            return null;
        }

        return cleanKeyword
                .replace("\\", "\\\\")
                .replace("%", "\\%")
                .replace("_", "\\_");
    }
}