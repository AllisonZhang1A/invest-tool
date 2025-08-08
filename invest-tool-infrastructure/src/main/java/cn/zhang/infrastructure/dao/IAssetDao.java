package cn.zhang.infrastructure.dao;

import cn.zhang.infrastructure.dao.po.AssetHistoryPO;
import cn.zhang.infrastructure.dao.po.AssetPO;
import cn.zhang.types.enums.AssetType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 资产数据访问接口
 */
@Mapper
public interface IAssetDao {
    
    /**
     * 插入资产
     */
    void insert(AssetPO assetPO);
    
    /**
     * 更新资产
     */
    void update(AssetPO assetPO);
    
    /**
     * 删除资产
     */
    void deleteById(@Param("id") Long id);
    
    /**
     * 根据ID查询资产
     */
    AssetPO selectById(@Param("id") Long id);
    
    /**
     * 根据用户ID查询所有资产
     */
    List<AssetPO> selectByUserId(@Param("userId") Long userId);
    
    /**
     * 根据用户ID和类型查询资产
     */
    List<AssetPO> selectByUserIdAndType(@Param("userId") Long userId, @Param("type") String type);
    
    /**
     * 检查资产名称是否存在
     */
    int countByNameAndUserId(@Param("name") String name, @Param("userId") Long userId);
    
    /**
     * 计算用户总资产
     */
    BigDecimal sumAmountByUserId(@Param("userId") Long userId);
    
    /**
     * 插入资产历史记录
     */
    void insertHistory(AssetHistoryPO historyPO);
    
    /**
     * 查询资产历史记录
     */
    List<AssetHistoryPO> selectHistoryByAssetId(@Param("assetId") Long assetId, 
                                               @Param("startTime") LocalDateTime startTime,
                                               @Param("endTime") LocalDateTime endTime);
}
