package cn.zhang.domain.asset.model.entity;

import cn.zhang.types.enums.AssetType;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 资产实体
 */
public class Asset {
    
    private Long id;
    private String name;
    private BigDecimal amount;
    private AssetType type;
    private String remark;
    private BigDecimal weight;
    private BigDecimal changePercentage;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Long userId;
    
    public Asset() {}
    
    public Asset(String name, BigDecimal amount, AssetType type, String remark, Long userId) {
        this.name = name;
        this.amount = amount;
        this.type = type;
        this.remark = remark;
        this.userId = userId;
        this.createTime = LocalDateTime.now();
        this.updateTime = LocalDateTime.now();
    }
    
    /**
     * 计算资产变化百分比
     */
    public void calculateChangePercentage(BigDecimal previousAmount) {
        if (previousAmount != null && previousAmount.compareTo(BigDecimal.ZERO) != 0) {
            this.changePercentage = this.amount.subtract(previousAmount)
                    .divide(previousAmount, 4, BigDecimal.ROUND_HALF_UP)
                    .multiply(new BigDecimal("100"));
        }
    }
    
    /**
     * 更新资产信息
     */
    public void updateAsset(String name, BigDecimal amount, AssetType type, String remark) {
        this.name = name;
        this.amount = amount;
        this.type = type;
        this.remark = remark;
        this.updateTime = LocalDateTime.now();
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
    
    public AssetType getType() {
        return type;
    }
    
    public void setType(AssetType type) {
        this.type = type;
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
