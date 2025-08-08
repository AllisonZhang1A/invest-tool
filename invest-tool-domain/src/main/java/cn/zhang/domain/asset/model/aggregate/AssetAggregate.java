package cn.zhang.domain.asset.model.aggregate;

import cn.zhang.domain.asset.model.entity.Asset;
import cn.zhang.types.enums.AssetType;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 资产聚合根
 */
public class AssetAggregate {
    
    private List<Asset> assets;
    
    public AssetAggregate(List<Asset> assets) {
        this.assets = assets;
    }
    
    /**
     * 添加资产
     */
    public void addAsset(Asset asset) {
        // 检查资产名称是否重复
        boolean exists = assets.stream()
                .anyMatch(existingAsset -> existingAsset.getName().equals(asset.getName()) 
                        && existingAsset.getUserId().equals(asset.getUserId()));
        
        if (exists) {
            throw new RuntimeException("资产名称已存在");
        }
        
        assets.add(asset);
    }
    
    /**
     * 更新资产
     */
    public void updateAsset(Long assetId, String name, BigDecimal amount, AssetType type, String remark) {
        Asset asset = findAssetById(assetId);
        if (asset == null) {
            throw new RuntimeException("资产不存在");
        }
        
        // 检查名称是否与其他资产重复
        boolean nameExists = assets.stream()
                .anyMatch(existingAsset -> existingAsset.getId().equals(assetId) == false
                        && existingAsset.getName().equals(name)
                        && existingAsset.getUserId().equals(asset.getUserId()));
        
        if (nameExists) {
            throw new RuntimeException("资产名称已存在");
        }
        
        BigDecimal previousAmount = asset.getAmount();
        asset.updateAsset(name, amount, type, remark);
        asset.calculateChangePercentage(previousAmount);
    }
    
    /**
     * 删除资产
     */
    public void deleteAsset(Long assetId) {
        Asset asset = findAssetById(assetId);
        if (asset == null) {
            throw new RuntimeException("资产不存在");
        }
        
        assets.remove(asset);
    }
    
    /**
     * 根据ID查找资产
     */
    public Asset findAssetById(Long assetId) {
        return assets.stream()
                .filter(asset -> asset.getId().equals(assetId))
                .findFirst()
                .orElse(null);
    }
    
    /**
     * 根据用户ID获取所有资产
     */
    public List<Asset> getAssetsByUserId(Long userId) {
        return assets.stream()
                .filter(asset -> asset.getUserId().equals(userId))
                .collect(Collectors.toList());
    }
    
    /**
     * 根据类型获取资产
     */
    public List<Asset> getAssetsByType(Long userId, AssetType type) {
        return assets.stream()
                .filter(asset -> asset.getUserId().equals(userId) && asset.getType().equals(type))
                .collect(Collectors.toList());
    }
    
    /**
     * 计算总资产
     */
    public BigDecimal calculateTotalAssets(Long userId) {
        return assets.stream()
                .filter(asset -> asset.getUserId().equals(userId))
                .map(Asset::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    /**
     * 计算净资产（总资产）
     */
    public BigDecimal calculateNetWorth(Long userId) {
        return calculateTotalAssets(userId);
    }
    
    /**
     * 计算资产变化
     */
    public AssetChangeInfo calculateAssetChange(Long userId, LocalDateTime startTime, LocalDateTime endTime) {
        // 这里可以扩展实现历史变化计算
        BigDecimal currentTotal = calculateTotalAssets(userId);
        BigDecimal previousTotal = BigDecimal.ZERO; // 这里需要从历史记录中获取
        
        BigDecimal changeAmount = currentTotal.subtract(previousTotal);
        BigDecimal changePercentage = BigDecimal.ZERO;
        
        if (previousTotal.compareTo(BigDecimal.ZERO) != 0) {
            changePercentage = changeAmount.divide(previousTotal, 4, BigDecimal.ROUND_HALF_UP)
                    .multiply(new BigDecimal("100"));
        }
        
        return new AssetChangeInfo(changeAmount, changePercentage);
    }
    
    /**
     * 获取资产分布统计
     */
    public List<AssetDistribution> getAssetDistribution(Long userId) {
        BigDecimal total = calculateTotalAssets(userId);
        
        return assets.stream()
                .filter(asset -> asset.getUserId().equals(userId))
                .collect(Collectors.groupingBy(Asset::getType))
                .entrySet().stream()
                .map(entry -> {
                    BigDecimal typeTotal = entry.getValue().stream()
                            .map(Asset::getAmount)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    
                    BigDecimal percentage = total.compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ZERO :
                            typeTotal.divide(total, 4, BigDecimal.ROUND_HALF_UP)
                                    .multiply(new BigDecimal("100"));
                    
                    return new AssetDistribution(entry.getKey(), typeTotal, percentage);
                })
                .collect(Collectors.toList());
    }
    
    // 内部类
    public static class AssetChangeInfo {
        private BigDecimal changeAmount;
        private BigDecimal changePercentage;
        
        public AssetChangeInfo(BigDecimal changeAmount, BigDecimal changePercentage) {
            this.changeAmount = changeAmount;
            this.changePercentage = changePercentage;
        }
        
        public BigDecimal getChangeAmount() {
            return changeAmount;
        }
        
        public BigDecimal getChangePercentage() {
            return changePercentage;
        }
    }
    
    public static class AssetDistribution {
        private AssetType type;
        private BigDecimal amount;
        private BigDecimal percentage;
        
        public AssetDistribution(AssetType type, BigDecimal amount, BigDecimal percentage) {
            this.type = type;
            this.amount = amount;
            this.percentage = percentage;
        }
        
        public AssetType getType() {
            return type;
        }
        
        public BigDecimal getAmount() {
            return amount;
        }
        
        public BigDecimal getPercentage() {
            return percentage;
        }
    }
    
    // Getters and Setters
    public List<Asset> getAssets() {
        return assets;
    }
    
    public void setAssets(List<Asset> assets) {
        this.assets = assets;
    }
}
