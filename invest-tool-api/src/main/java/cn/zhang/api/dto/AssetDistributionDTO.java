package cn.zhang.api.dto;

import java.math.BigDecimal;

import cn.zhang.types.enums.AssetType;
/**
 * 资产分布数据传输对象
 */
public class AssetDistributionDTO {
    
    private AssetType type;
    private BigDecimal amount;
    private BigDecimal percentage;
    
    public AssetDistributionDTO() {}
    
    public AssetDistributionDTO(AssetType type, BigDecimal amount, BigDecimal percentage) {
        this.type = type;
        this.amount = amount;
        this.percentage = percentage;
    }
    
    // Getters and Setters
    public AssetType getType() {
        return type;
    }
    
    public void setType(AssetType type) {
        this.type = type;
    }
    
    public BigDecimal getAmount() {
        return amount;
    }
    
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    
    public BigDecimal getPercentage() {
        return percentage;
    }
    
    public void setPercentage(BigDecimal percentage) {
        this.percentage = percentage;
    }
}
