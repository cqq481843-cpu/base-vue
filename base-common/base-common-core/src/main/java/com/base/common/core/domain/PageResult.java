package com.base.common.core.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 分页数据载荷
 */
@Data
@NoArgsConstructor
@Schema(description = "分页数据结果")
public class PageResult<T> implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "总记录数")
    private long totalSize;

    @Schema(description = "当前页数据列表")
    private List<T> list;

    @Schema(description = "当前页码")
    private long pageNum;

    @Schema(description = "每页数量")
    private long pageSize;

    @Schema(description = "总页数")
    private long totalPages;

    @Schema(description = "是否有上一页")
    private boolean hasPrevious;

    @Schema(description = "是否有下一页")
    private boolean hasNext;

    public PageResult(long totalSize, List<T> list, long pageNum, long pageSize) {
        this.totalSize = totalSize;
        this.list = list == null ? Collections.emptyList() : list;
        this.pageNum = pageNum;
        this.pageSize = pageSize;

        // 总页数计算逻辑（向上取整算法）
        this.totalPages = pageSize > 0 ? (int) ((totalSize + pageSize - 1) / pageSize) : 0;

        // 计算上一页/下一页状态
        this.hasPrevious = this.pageNum > 1;
        this.hasNext = this.pageNum < this.totalPages;
    }

    /**
     * 构建空分页数据
     */
    public static <T> PageResult<T> empty(long pageNum, long pageSize) {
        return new PageResult<>(0L, Collections.emptyList(), pageNum, pageSize);
    }

    /**
     * 构建具有数据的分页返回
     */
    public static <T> PageResult<T> of(long total, List<T> list, long pageNum, long pageSize) {
        return new PageResult<>(total, list, pageNum, pageSize);
    }

    /**
     * 发现常用后，封装的一个方法
     * 支持 DO(数据库对象) 到 VO(视图对象) 的转换
     * 使用场景：return PageResult.of(...).convert(UserVO::fromDO);
     *
     * @param mapper 转换函数
     * @param <R>    目标类型
     * @return 转换后的 PageResult
     */
    public <R> PageResult<R> convert(Function<? super T, ? extends R> mapper) {
        List<R> convertedList = this.list.stream()
                .map(mapper)
                .collect(Collectors.toList());
        return new PageResult<>(this.totalSize, convertedList, this.pageNum, this.pageSize);
    }
}