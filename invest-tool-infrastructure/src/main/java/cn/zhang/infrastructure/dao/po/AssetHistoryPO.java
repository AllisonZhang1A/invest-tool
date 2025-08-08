package cn.zhang.infrastructure.dao.po;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 资产历史记录持久化对象
 */
public class AssetHistoryPO {
    
    private Long id;
    private Long assetId;
    private BigDecimal amount;
    private LocalDateTime recordTime;
    
    public AssetHistoryPO() {}
    
    public AssetHistoryPO(Long id, Long assetId, BigDecimal amount, LocalDateTime recordTime) {
        this.id = id;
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
