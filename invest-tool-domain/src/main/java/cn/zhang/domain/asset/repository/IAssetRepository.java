package cn.zhang.domain.asset.repository;

import cn.zhang.domain.asset.model.entity.Asset;
import cn.zhang.types.enums.AssetType;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 资产仓储接口
 */
public interface IAssetRepository {
    
    /**
     * 保存资产
     */
    void save(Asset asset);
    
    /**
     * 更新资产
     */
    void update(Asset asset);
    
    /**
     * 删除资产
     */
    void delete(Long assetId);
    
    /**
     * 根据ID查询资产
     */
    Asset findById(Long assetId);
    
    /**
     * 根据用户ID查询所有资产
     */
    List<Asset> findByUserId(Long userId);
    
    /**
     * 根据用户ID和类型查询资产
     */
    List<Asset> findByUserIdAndType(Long userId, AssetType type);
    
    /**
     * 检查资产名称是否存在
     */
    boolean existsByNameAndUserId(String name, Long userId);
    
    /**
     * 计算用户总资产
     */
    BigDecimal calculateTotalAssets(Long userId);
    
    /**
     * 获取资产历史记录
     */
    List<AssetHistory> getAssetHistory(Long assetId, LocalDateTime startTime, LocalDateTime endTime);
    
    /**
     * 保存资产历史记录
     */
    void saveAssetHistory(AssetHistory history);
    
    /**
     * 资产历史记录
     */
    class AssetHistory {
        private Long id;
        private Long assetId;
        private BigDecimal amount;
        private LocalDateTime recordTime;
        
        public AssetHistory(Long assetId, BigDecimal amount, LocalDateTime recordTime) {
            this.assetId = assetId;
            this.amount = amount;
            this.recordTime = recordTime;
        }
        
        // Getters and Setters
        public Long getId() {
            return id;
        }
        
        public void setId(Long id) {
            this.id = id;
        }
        
        public Long getAssetId() {
            return assetId;
        }
        
        public void setAssetId(Long assetId) {
            this.assetId = assetId;
        }
        
        public BigDecimal getAmount() {
            return amount;
        }
        
        public void setAmount(BigDecimal amount) {
            this.amount = amount;
        }
        
        public LocalDateTime getRecordTime() {
            return recordTime;
        }
        
        public void setRecordTime(LocalDateTime recordTime) {
            this.recordTime = recordTime;
        }
    }
}
