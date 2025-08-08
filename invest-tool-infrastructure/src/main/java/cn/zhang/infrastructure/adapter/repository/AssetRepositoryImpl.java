package cn.zhang.infrastructure.adapter.repository;

import cn.zhang.domain.asset.model.entity.Asset;
import cn.zhang.domain.asset.repository.IAssetRepository;
import cn.zhang.infrastructure.dao.IAssetDao;
import cn.zhang.infrastructure.dao.po.AssetHistoryPO;
import cn.zhang.infrastructure.dao.po.AssetPO;
import cn.zhang.types.enums.AssetType;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 资产仓储实现
 */
@Repository
public class AssetRepositoryImpl implements IAssetRepository {
    
    @Resource
    private IAssetDao assetDao;
    
    @Override
    public void save(Asset asset) {
        AssetPO assetPO = convertToPO(asset);
        assetDao.insert(assetPO);
        asset.setId(assetPO.getId());
    }
    
    @Override
    public void update(Asset asset) {
        AssetPO assetPO = convertToPO(asset);
        assetDao.update(assetPO);
    }
    
    @Override
    public void delete(Long assetId) {
        assetDao.deleteById(assetId);
    }
    
    @Override
    public Asset findById(Long assetId) {
        AssetPO assetPO = assetDao.selectById(assetId);
        return convertToEntity(assetPO);
    }
    
    @Override
    public List<Asset> findByUserId(Long userId) {
        List<AssetPO> assetPOList = assetDao.selectByUserId(userId);
        return assetPOList.stream()
                .map(this::convertToEntity)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Asset> findByUserIdAndType(Long userId, AssetType type) {
        List<AssetPO> assetPOList = assetDao.selectByUserIdAndType(userId, type.name());
        return assetPOList.stream()
                .map(this::convertToEntity)
                .collect(Collectors.toList());
    }
    
    @Override
    public boolean existsByNameAndUserId(String name, Long userId) {
        int count = assetDao.countByNameAndUserId(name, userId);
        return count > 0;
    }
    
    @Override
    public BigDecimal calculateTotalAssets(Long userId) {
        BigDecimal total = assetDao.sumAmountByUserId(userId);
        return total != null ? total : BigDecimal.ZERO;
    }
    
    @Override
    public List<AssetHistory> getAssetHistory(Long assetId, LocalDateTime startTime, LocalDateTime endTime) {
        List<AssetHistoryPO> historyPOList = assetDao.selectHistoryByAssetId(assetId, startTime, endTime);
        return historyPOList.stream()
                .map(this::convertToHistory)
                .collect(Collectors.toList());
    }
    
    @Override
    public void saveAssetHistory(AssetHistory history) {
        AssetHistoryPO historyPO = convertToHistoryPO(history);
        assetDao.insertHistory(historyPO);
        history.setId(historyPO.getId());
    }
    
    /**
     * 转换为持久化对象
     */
    private AssetPO convertToPO(Asset asset) {
        if (asset == null) {
            return null;
        }
        
        AssetPO assetPO = new AssetPO();
        assetPO.setId(asset.getId());
        assetPO.setName(asset.getName());
        assetPO.setAmount(asset.getAmount());
        assetPO.setAssetType(asset.getType());
        assetPO.setRemark(asset.getRemark());
        assetPO.setWeight(asset.getWeight());
        assetPO.setChangePercentage(asset.getChangePercentage());
        assetPO.setCreateTime(asset.getCreateTime());
        assetPO.setUpdateTime(asset.getUpdateTime());
        assetPO.setUserId(asset.getUserId());
        
        return assetPO;
    }
    
    /**
     * 转换为实体对象
     */
    private Asset convertToEntity(AssetPO assetPO) {
        if (assetPO == null) {
            return null;
        }
        
        Asset asset = new Asset();
        asset.setId(assetPO.getId());
        asset.setName(assetPO.getName());
        asset.setAmount(assetPO.getAmount());
        asset.setType(assetPO.getAssetType());
        asset.setRemark(assetPO.getRemark());
        asset.setWeight(assetPO.getWeight());
        asset.setChangePercentage(assetPO.getChangePercentage());
        asset.setCreateTime(assetPO.getCreateTime());
        asset.setUpdateTime(assetPO.getUpdateTime());
        asset.setUserId(assetPO.getUserId());
        
        return asset;
    }
    
    /**
     * 转换为历史记录对象
     */
    private AssetHistory convertToHistory(AssetHistoryPO historyPO) {
        if (historyPO == null) {
            return null;
        }
        
        return new AssetHistory(historyPO.getAssetId(), historyPO.getAmount(), historyPO.getRecordTime());
    }
    
    /**
     * 转换为历史记录持久化对象
     */
    private AssetHistoryPO convertToHistoryPO(AssetHistory history) {
        if (history == null) {
            return null;
        }
        
        AssetHistoryPO historyPO = new AssetHistoryPO();
        historyPO.setId(history.getId());
        historyPO.setAssetId(history.getAssetId());
        historyPO.setAmount(history.getAmount());
        historyPO.setRecordTime(history.getRecordTime());
        
        return historyPO;
    }
}
