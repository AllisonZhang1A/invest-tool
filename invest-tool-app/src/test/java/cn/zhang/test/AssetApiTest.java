package cn.zhang.test;

import cn.zhang.api.dto.AssetRequestDTO;
import cn.zhang.api.response.Response;
import cn.zhang.types.enums.AssetType;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import javax.annotation.Resource;
import java.math.BigDecimal;

/**
 * 资产API测试
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AssetApiTest {
    
    @LocalServerPort
    private int port;
    
    @Resource
    private TestRestTemplate restTemplate;
    
    @Test
    public void testCreateAsset() {
        String url = "http://localhost:" + port + "/api/asset/create";
        
        AssetRequestDTO requestDTO = new AssetRequestDTO();
        requestDTO.setName("测试资产");
        requestDTO.setAmount(new BigDecimal("10000.00"));
        requestDTO.setType(AssetType.CASH);
        requestDTO.setRemark("测试备注");
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        
        HttpEntity<AssetRequestDTO> request = new HttpEntity<>(requestDTO, headers);
        
        ResponseEntity<Response> response = restTemplate.postForEntity(url, request, Response.class);
        
        System.out.println("创建资产响应: " + response.getBody());
    }
    
    @Test
    public void testGetUserAssets() {
        String url = "http://localhost:" + port + "/api/asset/list?userId=1";
        
        ResponseEntity<Response> response = restTemplate.getForEntity(url, Response.class);
        
        System.out.println("获取用户资产响应: " + response.getBody());
    }
    
    @Test
    public void testGetNetWorth() {
        String url = "http://localhost:" + port + "/api/asset/net-worth?userId=1";
        
        ResponseEntity<Response> response = restTemplate.getForEntity(url, Response.class);
        
        System.out.println("获取净资产响应: " + response.getBody());
    }
    
    @Test
    public void testGetAssetDistribution() {
        String url = "http://localhost:" + port + "/api/asset/distribution?userId=1";
        
        ResponseEntity<Response> response = restTemplate.getForEntity(url, Response.class);
        
        System.out.println("获取资产分布响应: " + response.getBody());
    }
    
    @Test
    public void testGetAssetTypes() {
        String url = "http://localhost:" + port + "/api/asset/types";
        
        ResponseEntity<Response> response = restTemplate.getForEntity(url, Response.class);
        
        System.out.println("获取资产类型响应: " + response.getBody());
    }
}
