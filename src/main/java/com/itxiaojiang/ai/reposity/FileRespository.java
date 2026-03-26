package com.itxiaojiang.ai.reposity;
import org.springframework.core.io.Resource;
public interface FileRespository {
  /*
  * 保存文件,还要记录chatId与文件的映射关系
     * @param chatId 会话id
     * @param resource 文件
     * @return 上传成功，返回true； 否则返回false
  */
  boolean save(String chatId,Resource resource);
  /*
  * 根据chatId获取文件
     * @param chatId 会话id
     * @return 文件
  */
  Resource getFile(String ChatId);
}
