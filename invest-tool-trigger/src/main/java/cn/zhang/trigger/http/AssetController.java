package cn.zhang.trigger.http;

import cn.zhang.api.dto.AssetDTO;
import cn.zhang.api.dto.AssetDistributionDTO;
import cn.zhang.api.dto.AssetRequestDTO;
import cn.zhang.api.response.Response;
import cn.zhang.application.service.AssetApplicationService;
import cn.zhang.types.enums.AssetType;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 资产控制器
 */
@RestController
@RequestMapping("/api/asset")
public class AssetController {
    
    @Resource
    private AssetApplicationService assetApplicationService;
    
    /**
     * 创建资产
     */
    @PostMapping("/create")
    public Response<AssetDTO> createAsset(@RequestBody AssetRequestDTO requestDTO, 
                                        @RequestParam(defaultValue = "1") Long userId) {
        try {
            AssetDTO assetDTO = assetApplicationService.createAsset(requestDTO, userId);
            return Response.success(assetDTO);
        } catch (Exception e) {
            return Response.fail(e.getMessage());
        }
    }
    
    /**
     * 更新资产
     */
    @PutMapping("/{assetId}")
    public Response<AssetDTO> updateAsset(@PathVariable Long assetId,
                                        @RequestBody AssetRequestDTO requestDTO,
                                        @RequestParam(defaultValue = "1") Long userId) {
        try {
            AssetDTO assetDTO = assetApplicationService.updateAsset(assetId, requestDTO, userId);
            return Response.success(assetDTO);
        } catch (Exception e) {
            return Response.fail(e.getMessage());
        }
    }
    
    /**
     * 删除资产
     */
    @DeleteMapping("/{assetId}")
    public Response<Void> deleteAsset(@PathVariable Long assetId,
                                    @RequestParam(defaultValue = "1") Long userId) {
        try {
            assetApplicationService.deleteAsset(assetId, userId);
            return Response.success();
        } catch (Exception e) {
            return Response.fail(e.getMessage());
        }
    }
    
    /**
     * 获取资产详情
     */
    @GetMapping("/{assetId}")
    public Response<AssetDTO> getAsset(@PathVariable Long assetId,
                                     @RequestParam(defaultValue = "1") Long userId) {
        try {
            AssetDTO assetDTO = assetApplicationService.getAsset(assetId, userId);
            return Response.success(assetDTO);
        } catch (Exception e) {
            return Response.fail(e.getMessage());
        }
    }
    
    /**
     * 获取用户所有资产
     */
    @GetMapping("/list")
    public Response<List<AssetDTO>> getUserAssets(@RequestParam(defaultValue = "1") Long userId) {
        try {
            List<AssetDTO> assets = assetApplicationService.getUserAssets(userId);
            return Response.success(assets);
        } catch (Exception e) {
            return Response.fail(e.getMessage());
        }
    }
    
    /**
     * 根据类型获取资产
     */
    @GetMapping("/list/type/{type}")
    public Response<List<AssetDTO>> getAssetsByType(@PathVariable String type,
                                                   @RequestParam(defaultValue = "1") Long userId) {
        try {
            AssetType assetType = AssetType.valueOf(type.toUpperCase());
            List<AssetDTO> assets = assetApplicationService.getAssetsByType(userId, assetType);
            return Response.success(assets);
        } catch (Exception e) {
            return Response.fail(e.getMessage());
        }
    }
    
    /**
     * 计算用户净资产
     */
    @GetMapping("/net-worth")
    public Response<BigDecimal> calculateUserNetWorth(@RequestParam(defaultValue = "1") Long userId) {
        try {
            BigDecimal netWorth = assetApplicationService.calculateUserNetWorth(userId);
            return Response.success(netWorth);
        } catch (Exception e) {
            return Response.fail(e.getMessage());
        }
    }
    
    /**
     * 获取资产分布
     */
    @GetMapping("/distribution")
    public Response<List<AssetDistributionDTO>> getAssetDistribution(@RequestParam(defaultValue = "1") Long userId) {
        try {
            List<AssetDistributionDTO> distribution = assetApplicationService.getAssetDistribution(userId);
            return Response.success(distribution);
        } catch (Exception e) {
            return Response.fail(e.getMessage());
        }
    }
    
    /**
     * 计算资产变化
     */
    @GetMapping("/change")
    public Response<AssetApplicationService.AssetChangeInfo> calculateAssetChange(
            @RequestParam(defaultValue = "1") Long userId,
            @RequestParam(required = false) String startTime,
            @RequestParam(required = false) String endTime) {
        try {
            LocalDateTime start = startTime != null ? LocalDateTime.parse(startTime) : LocalDateTime.now().minusDays(30);
            LocalDateTime end = endTime != null ? LocalDateTime.parse(endTime) : LocalDateTime.now();
            
            AssetApplicationService.AssetChangeInfo changeInfo = assetApplicationService.calculateAssetChange(userId, start, end);
            return Response.success(changeInfo);
        } catch (Exception e) {
            return Response.fail(e.getMessage());
        }
    }
    
    /**
     * 获取资产类型列表
     */
    @GetMapping("/types")
    public Response<AssetType[]> getAssetTypes() {
        try {
            AssetType[] types = AssetType.values();
            return Response.success(types);
        } catch (Exception e) {
            return Response.fail(e.getMessage());
        }
    }
}
