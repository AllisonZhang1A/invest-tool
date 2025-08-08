package cn.zhang.api.dto;

import cn.zhang.types.enums.AssetType;
import java.math.BigDecimal;

/**
 * 资产请求数据传输对象
 */
public class AssetRequestDTO {
    
    private String name;
    private BigDecimal amount;
    private AssetType type;
    private String remark;
    private BigDecimal weight;
    
    public AssetRequestDTO() {}
    
    public AssetRequestDTO(String name, BigDecimal amount, AssetType type, String remark, BigDecimal weight) {
        this.name = name;
        this.amount = amount;
        this.type = type;
        this.remark = remark;
        this.weight = weight;
    }
    
    // Getters and Setters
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
}
