package cn.zhang.domain.asset.service;

import cn.zhang.domain.asset.model.aggregate.AssetAggregate;
import cn.zhang.domain.asset.model.entity.Asset;
import cn.zhang.domain.asset.repository.IAssetRepository;
import cn.zhang.types.enums.AssetType;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 资产领域服务
 */
@Service
public class AssetDomainService {
    
    @Resource
    private IAssetRepository assetRepository;
    
    /**
     * 创建资产
     */
    public Asset createAsset(String name, BigDecimal amount, AssetType type, String remark, Long userId) {
        // 验证资产名称是否重复
        if (assetRepository.existsByNameAndUserId(name, userId)) {
            throw new RuntimeException("资产名称已存在");
        }
        
        // 验证金额
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("资产金额无效");
        }
        
        // 创建资产
        Asset asset = new Asset(name, amount, type, remark, userId);
        assetRepository.save(asset);
        
        // 保存历史记录
        assetRepository.saveAssetHistory(new IAssetRepository.AssetHistory(
                asset.getId(), amount, LocalDateTime.now()));
        
        return asset;
    }
    
    /**
     * 更新资产
     */
    public Asset updateAsset(Long assetId, String name, BigDecimal amount, AssetType type, String remark, Long userId) {
        Asset asset = assetRepository.findById(assetId);
        if (asset == null) {
            throw new RuntimeException("资产不存在");
        }
        
        if (!asset.getUserId().equals(userId)) {
            throw new RuntimeException("无权操作此资产");
        }
        
        // 验证名称是否与其他资产重复
        if (!name.equals(asset.getName()) && assetRepository.existsByNameAndUserId(name, userId)) {
            throw new RuntimeException("资产名称已存在");
        }
        
        // 验证金额
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("资产金额无效");
        }
        
        // 更新资产
        BigDecimal previousAmount = asset.getAmount();
        asset.updateAsset(name, amount, type, remark);
        asset.calculateChangePercentage(previousAmount);
        assetRepository.update(asset);
        
        // 保存历史记录
        assetRepository.saveAssetHistory(new IAssetRepository.AssetHistory(
                assetId, amount, LocalDateTime.now()));
        
        return asset;
    }
    
    /**
     * 删除资产
     */
    public void deleteAsset(Long assetId, Long userId) {
        Asset asset = assetRepository.findById(assetId);
        if (asset == null) {
            throw new RuntimeException("资产不存在");
        }
        
        if (!asset.getUserId().equals(userId)) {
            throw new RuntimeException("无权操作此资产");
        }
        
        assetRepository.delete(assetId);
    }
    
    /**
     * 获取用户资产列表
     */
    public List<Asset> getUserAssets(Long userId) {
        return assetRepository.findByUserId(userId);
    }
    
    /**
     * 获取用户资产聚合
     */
    public AssetAggregate getUserAssetAggregate(Long userId) {
        List<Asset> assets = assetRepository.findByUserId(userId);
        return new AssetAggregate(assets);
    }
    
    /**
     * 计算用户净资产
     */
    public BigDecimal calculateUserNetWorth(Long userId) {
        return assetRepository.calculateTotalAssets(userId);
    }
    
    /**
     * 获取资产分布
     */
    public List<AssetAggregate.AssetDistribution> getAssetDistribution(Long userId) {
        AssetAggregate aggregate = getUserAssetAggregate(userId);
        return aggregate.getAssetDistribution(userId);
    }
    
    /**
     * 计算资产变化
     */
    public AssetAggregate.AssetChangeInfo calculateAssetChange(Long userId, LocalDateTime startTime, LocalDateTime endTime) {
        AssetAggregate aggregate = getUserAssetAggregate(userId);
        return aggregate.calculateAssetChange(userId, startTime, endTime);
    }
    
    /**
     * 获取资产历史趋势
     */
    public List<AssetTrendData> getAssetTrend(Long userId, LocalDateTime startTime, LocalDateTime endTime) {
        // 这里可以实现获取资产历史趋势的逻辑
        // 暂时返回空列表，后续可以扩展
        return List.of();
    }
    
    /**
     * 资产趋势数据
     */
    public static class AssetTrendData {
        private LocalDateTime date;
        private BigDecimal totalAmount;
        private BigDecimal changeAmount;
        private BigDecimal changePercentage;
        
        public AssetTrendData(LocalDateTime date, BigDecimal totalAmount, BigDecimal changeAmount, BigDecimal changePercentage) {
            this.date = date;
            this.totalAmount = totalAmount;
            this.changeAmount = changeAmount;
            this.changePercentage = changePercentage;
        }
        
        // Getters and Setters
        public LocalDateTime getDate() {
            return date;
        }
        
        public void setDate(LocalDateTime date) {
            this.date = date;
        }
        
        public BigDecimal getTotalAmount() {
            return totalAmount;
        }
        
        public void setTotalAmount(BigDecimal totalAmount) {
            this.totalAmount = totalAmount;
        }
        
        public BigDecimal getChangeAmount() {
            return changeAmount;
        }
        
        public void setChangeAmount(BigDecimal changeAmount) {
            this.changeAmount = changeAmount;
        }
        
        public BigDecimal getChangePercentage() {
            return changePercentage;
        }
        
        public void setChangePercentage(BigDecimal changePercentage) {
            this.changePercentage = changePercentage;
        }
    }
}
