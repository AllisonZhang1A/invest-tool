package cn.zhang.types.enums;

/**
 * 响应码枚举
 */
public enum ResponseCode {
    
    SUCCESS("0000", "成功"),
    FAIL("0001", "失败"),
    PARAM_ERROR("0002", "参数错误"),
    SYSTEM_ERROR("0003", "系统错误"),
    
    // 资产管理相关响应码
    ASSET_NOT_FOUND("1001", "资产不存在"),
    ASSET_NAME_EXISTS("1002", "资产名称已存在"),
    ASSET_AMOUNT_INVALID("1003", "资产金额无效"),
    ASSET_TYPE_INVALID("1004", "资产类型无效"),
    ASSET_UPDATE_FAILED("1005", "资产更新失败"),
    ASSET_DELETE_FAILED("1006", "资产删除失败"),
    
    // 用户相关响应码
    USER_NOT_FOUND("2001", "用户不存在"),
    USER_LOGIN_FAILED("2002", "用户登录失败"),
    USER_REGISTER_FAILED("2003", "用户注册失败");
    
    private final String code;
    private final String info;
    
    ResponseCode(String code, String info) {
        this.code = code;
        this.info = info;
    }
    
    public String getCode() {
        return code;
    }
    
    public String getInfo() {
        return info;
    }
}
