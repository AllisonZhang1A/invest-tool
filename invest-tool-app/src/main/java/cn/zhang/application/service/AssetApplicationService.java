package cn.zhang.application.service;

import cn.zhang.api.dto.AssetDTO;
import cn.zhang.api.dto.AssetDistributionDTO;
import cn.zhang.api.dto.AssetRequestDTO;
import cn.zhang.domain.asset.model.aggregate.AssetAggregate;
import cn.zhang.domain.asset.model.entity.Asset;
import cn.zhang.domain.asset.service.AssetDomainService;
import cn.zhang.types.enums.AssetType;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 资产应用服务
 */
@Service
public class AssetApplicationService {
    
    @Resource
    private AssetDomainService assetDomainService;
    
    /**
     * 创建资产
     */
    public AssetDTO createAsset(AssetRequestDTO requestDTO, Long userId) {
        Asset asset = assetDomainService.createAsset(
                requestDTO.getName(),
                requestDTO.getAmount(),
                requestDTO.getType(),
                requestDTO.getRemark(),
                userId
        );
        
        return convertToDTO(asset);
    }
    
    /**
     * 更新资产
     */
    public AssetDTO updateAsset(Long assetId, AssetRequestDTO requestDTO, Long userId) {
        Asset asset = assetDomainService.updateAsset(
                assetId,
                requestDTO.getName(),
                requestDTO.getAmount(),
                requestDTO.getType(),
                requestDTO.getRemark(),
                userId
        );
        
        return convertToDTO(asset);
    }
    
    /**
     * 删除资产
     */
    public void deleteAsset(Long assetId, Long userId) {
        assetDomainService.deleteAsset(assetId, userId);
    }
    
    /**
     * 获取资产详情
     */
    public AssetDTO getAsset(Long assetId, Long userId) {
        Asset asset = assetDomainService.getUserAssets(userId).stream()
                .filter(a -> a.getId().equals(assetId))
                .findFirst()
                .orElse(null);
        
        return convertToDTO(asset);
    }
    
    /**
     * 获取用户所有资产
     */
    public List<AssetDTO> getUserAssets(Long userId) {
        List<Asset> assets = assetDomainService.getUserAssets(userId);
        return assets.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * 根据类型获取资产
     */
    public List<AssetDTO> getAssetsByType(Long userId, AssetType type) {
        AssetAggregate aggregate = assetDomainService.getUserAssetAggregate(userId);
        List<Asset> assets = aggregate.getAssetsByType(userId, type);
        return assets.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * 计算用户净资产
     */
    public BigDecimal calculateUserNetWorth(Long userId) {
        return assetDomainService.calculateUserNetWorth(userId);
    }
    
    /**
     * 获取资产分布
     */
    public List<AssetDistributionDTO> getAssetDistribution(Long userId) {
        List<AssetAggregate.AssetDistribution> distributions = assetDomainService.getAssetDistribution(userId);
        return distributions.stream()
                .map(this::convertToDistributionDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * 计算资产变化
     */
    public AssetChangeInfo calculateAssetChange(Long userId, LocalDateTime startTime, LocalDateTime endTime) {
        AssetAggregate.AssetChangeInfo changeInfo = assetDomainService.calculateAssetChange(userId, startTime, endTime);
        return new AssetChangeInfo(changeInfo.getChangeAmount(), changeInfo.getChangePercentage());
    }
    
    /**
     * 转换为DTO
     */
    private AssetDTO convertToDTO(Asset asset) {
        if (asset == null) {
            return null;
        }
        
        return new AssetDTO(
                asset.getId(),
                asset.getName(),
                asset.getAmount(),
                asset.getType(),
                asset.getRemark(),
                asset.getWeight(),
                asset.getChangePercentage(),
                asset.getCreateTime(),
                asset.getUpdateTime(),
                asset.getUserId()
        );
    }
    
    /**
     * 转换为分布DTO
     */
    private AssetDistributionDTO convertToDistributionDTO(AssetAggregate.AssetDistribution distribution) {
        return new AssetDistributionDTO(
                distribution.getType(),
                distribution.getAmount(),
                distribution.getPercentage()
        );
    }
    
    /**
     * 资产变化信息
     */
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
