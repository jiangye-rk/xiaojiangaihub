package com.itxiaojiang.ai;

import com.itxiaojiang.ai.util.VectorDistanceUtils;
import org.junit.jupiter.api.Test;
import org.springframework.ai.openai.OpenAiEmbeddingModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;

@SpringBootTest
class AiDemoApplicationTests {

    @Autowired
    private OpenAiEmbeddingModel embeddingModel;

    @Test
    public void testEmbedding() {
        String query = "global conflicts";
        String[] texts = new String[]{
                "哈马斯称加沙下阶段停火谈判仍在进行 以方尚未做出承诺",
                "土耳其、芬兰、瑞典与北约代表将继续就瑞典\"入约\"问题进行谈判",
                "日本航空基地水井中检测出有机氟化物超标",
                "国家游泳中心（水立方）：恢复游泳、嬉水乐园等水上项目运营",
                "我国首次在空间站开展舱外辐射生物学暴露实验",
        };

        float[] queryVector = embeddingModel.embed(query);
        List<float[]> textVectors = embeddingModel.embed(Arrays.asList(texts));

        System.out.println("\n========== 向量相似度测试结果 ==========");
        System.out.println("查询文本: " + query);
        System.out.println("\n【欧氏距离】（越小越相似）");
        System.out.println("与自身: 0.0");
        for (int i = 0; i < texts.length; i++) {
            double distance = VectorDistanceUtils.euclideanDistance(queryVector, textVectors.get(i));
            System.out.printf("[%d] %.4f - %s%n", i + 1, distance, texts[i]);
        }

        System.out.println("\n【余弦相似度】（越接近1越相似）");
        System.out.println("与自身: 1.0");
        for (int i = 0; i < texts.length; i++) {
            double similarity = VectorDistanceUtils.cosineDistance(queryVector, textVectors.get(i));
            System.out.printf("[%d] %.4f - %s%n", i + 1, similarity, texts[i]);
        }
        System.out.println("\n========== 测试完成 ==========\n");
    }
}
