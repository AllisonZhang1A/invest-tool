package cn.zhang.types.enums;

/**
 * 资产类型枚举
 */
public enum AssetType {
    
    CASH("现金", "现金类资产"),
    INVESTMENTS("投资", "基金、股票等投资类资产"),
    CRYPTO("加密资产", "数字货币等加密资产"),
    PROPERTIES("不动产", "房产等不动产"),
    VEHICLES("交通工具", "汽车等交通工具"),
    OTHER_ASSETS("其他资产", "其他类型资产");
    
    private final String name;
    private final String description;
    
    AssetType(String name, String description) {
        this.name = name;
        this.description = description;
    }
    
    public String getName() {
        return name;
    }
    
    public String getDescription() {
        return description;
    }
}
