package cn.zhang.infrastructure.dao.po;

import cn.zhang.types.enums.AssetType;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 资产持久化对象
 */
public class AssetPO {
    
    private Long id;
    private String name;
    private BigDecimal amount;
    private String type;
    private String remark;
    private BigDecimal weight;
    private BigDecimal changePercentage;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Long userId;
    
    public AssetPO() {}
    
    public AssetPO(Long id, String name, BigDecimal amount, String type, String remark, 
                   BigDecimal weight, BigDecimal changePercentage, LocalDateTime createTime, 
                   LocalDateTime updateTime, Long userId) {
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.type = type;
        this.remark = remark;
        this.weight = weight;
        this.changePercentage = changePercentage;
        this.createTime = createTime;
        this.updateTime = updateTime;
        this.userId = userId;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public BigDecimal getAmount() {
        return amount;
    }
    
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public AssetType getAssetType() {
        return AssetType.valueOf(type);
    }
    
    public void setAssetType(AssetType assetType) {
        this.type = assetType.name();
    }
    
    public String getRemark() {
        return remark;
    }
    
    public void setRemark(String remark) {
        this.remark = remark;
    }
    
    public BigDecimal getWeight() {
        return weight;
    }
    
    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }
    
    public BigDecimal getChangePercentage() {
        return changePercentage;
    }
    
    public void setChangePercentage(BigDecimal changePercentage) {
        this.changePercentage = changePercentage;
    }
    
    public LocalDateTime getCreateTime() {
        return createTime;
    }
    
    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }
    
    public LocalDateTime getUpdateTime() {
        return updateTime;
    }
    
    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }
    
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
